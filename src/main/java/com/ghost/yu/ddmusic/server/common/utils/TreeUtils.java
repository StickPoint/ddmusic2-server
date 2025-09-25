package com.ghost.yu.ddmusic.server.common.utils;

import com.ghost.yu.common.model.node.TreeNode;
import com.ghost.yu.common.model.vo.AdminResourceVO;
import com.ghost.yu.common.model.vo.AdminRolePermissionsVO;
import lombok.experimental.UtilityClass;
import org.apache.commons.lang3.tuple.Pair;

import java.util.*;
import java.util.stream.Collectors;

/**
 * @author wuchen
 * @date 2025/6/29
 */
@UtilityClass
public class TreeUtils {
    public static <I, T extends TreeNode<T, I>> List<T> convertTree(List<T> list, I parentId) {
        if (list == null) {
            return new ArrayList<>();
        } else {
            List<T> temp = new ArrayList<>();

            for(int i = 0; i < list.size(); ++i) {
                T item = (T)(list.get(i));
                if (Objects.equals(item.takeParentId(), parentId)) {
                    List<T> children = convertTree(list, item.takeId());
                    item.setChild(children);
                    temp.add(item);
                }
            }

            return temp;
        }
    }

    /**
     * 角色权限转换
     * @param list resource视图对象
     * @return 角色权限视图对象
     */
    public static List<AdminRolePermissionsVO.RoleResourceItemVO> convertRoleResource(List<AdminResourceVO> list) {

        if (list == null || list.isEmpty()) {
            return Collections.emptyList();
        }
        // 1. 把所有数据放进 Map，方便 id -> 对象的快速查找
        Map<Long, AdminRolePermissionsVO.RoleResourceItemVO> idMap = list.stream()
                .collect(Collectors.toMap(
                        AdminResourceVO::getId,
                        r -> new AdminRolePermissionsVO.RoleResourceItemVO(
                                r.getTitle(),
                                r.getId(),
                                true,
                                true,
                                new ArrayList<>())
                ));
        // 2. BFS 构建树结构
        List<AdminRolePermissionsVO.RoleResourceItemVO> roots = new ArrayList<>();
        Queue<AdminResourceVO> queue = new LinkedList<>(list);
        while (!queue.isEmpty()) {
            AdminResourceVO current = queue.poll();
            AdminRolePermissionsVO.RoleResourceItemVO currentNode = idMap.get(current.getId());
            if (current.getParentId() == 0) {
                // 顶级节点
                roots.add(currentNode);
            } else {
                // 子节点挂载到父节点
                AdminRolePermissionsVO.RoleResourceItemVO parentNode = idMap.get(current.getParentId());
                if (parentNode != null) {
                    parentNode.getChildren().add(currentNode);
                }
            }
        }
        return roots;
    }

    /**
     * 角色权限转换：父节点仅在所有子节点都选中时才 checked=true
     */
    public static List<AdminRolePermissionsVO.RoleResourceItemVO> convertRoleResource(
            List<AdminResourceVO> currentResourceList,
            List<AdminResourceVO> allResourceList) {

        if (allResourceList == null || allResourceList.isEmpty()) {
            return Collections.emptyList();
        }

        // 仅以实际勾选的 ID 集合为准（建议你的持久化层只存叶子 ID）
        Set<Long> currentIds = (currentResourceList == null)
                ? Collections.emptySet()
                : currentResourceList.stream().map(AdminResourceVO::getId).collect(Collectors.toSet());

        // 1) 先建节点映射（保持插入顺序，前端展示更稳定）
        Map<Long, AdminRolePermissionsVO.RoleResourceItemVO> nodeMap = allResourceList.stream()
                .collect(Collectors.toMap(
                        AdminResourceVO::getId,
                        r -> {
                            AdminRolePermissionsVO.RoleResourceItemVO n =
                                    new AdminRolePermissionsVO.RoleResourceItemVO(
                                            r.getTitle(),
                                            r.getId(),
                                            true,                        // spread
                                            false,                       // checked：先默认 false，之后回溯计算
                                            new ArrayList<>()
                                    );
                            return n;
                        },
                        (a, b) -> a,
                        LinkedHashMap::new
                ));

        // 2) 组装父子关系并找根
        List<AdminRolePermissionsVO.RoleResourceItemVO> roots = new ArrayList<>();
        for (AdminResourceVO r : allResourceList) {
            AdminRolePermissionsVO.RoleResourceItemVO node = nodeMap.get(r.getId());
            Long pid = r.getParentId();
            if (pid == null || pid == 0L || !nodeMap.containsKey(pid)) {
                roots.add(node);
            } else {
                nodeMap.get(pid).getChildren().add(node);
            }
        }

        // 3) 后序 DFS：叶子按 currentIds，父节点仅当“所有子节点都勾选”才勾选
        for (AdminRolePermissionsVO.RoleResourceItemVO root : roots) {
            postComputeChecked(root, currentIds);
        }

        return roots;
    }

    private static boolean postComputeChecked(AdminRolePermissionsVO.RoleResourceItemVO node, Set<Long> currentIds) {
        List<AdminRolePermissionsVO.RoleResourceItemVO> children = node.getChildren();
        if (children == null || children.isEmpty()) {
            boolean leafChecked = currentIds.contains(node.getId());
            node.setChecked(leafChecked);
            return leafChecked;
        }
        boolean allChildrenChecked = true;
        for (AdminRolePermissionsVO.RoleResourceItemVO c : children) {
            if (!postComputeChecked(c, currentIds)) {
                allChildrenChecked = false;
            }
        }
        // 非叶：只有当所有子节点 checked 才为 true；否则为 false（Layui 会显示半选）
        node.setChecked(allChildrenChecked);
        return allChildrenChecked;
    }


    /**
     * 树形权限数据转回扁平列表
     * @param tree 树形 RoleResourceItemVO 列表
     * @param parentId 父节点 ID（顶级传 0）
     * @param onlyChecked 是否只导出 checked = true 的节点
     * @return 扁平的 AdminResourceVO 列表
     */
    public static List<AdminResourceVO> convertBackToResourceList(List<AdminRolePermissionsVO.RoleResourceItemVO> tree, long parentId, boolean onlyChecked) {

        List<AdminResourceVO> flatList = new ArrayList<>();
        if (tree == null || tree.isEmpty()) {
            return flatList;
        }

        // BFS 队列，存节点及父ID
        Queue<Pair<AdminRolePermissionsVO.RoleResourceItemVO, Long>> queue = new LinkedList<>();
        for (AdminRolePermissionsVO.RoleResourceItemVO root : tree) {
            queue.add(Pair.of(root, parentId));
        }

        while (!queue.isEmpty()) {
            Pair<AdminRolePermissionsVO.RoleResourceItemVO, Long> pair = queue.poll();
            AdminRolePermissionsVO.RoleResourceItemVO current = pair.getLeft();
            long pId = pair.getRight();

            // 过滤：如果只要 checked=true 的，并且当前节点不选中，跳过
            if (onlyChecked && (current.getChecked() == null || !current.getChecked())) {
                continue;
            }

            // 转成 AdminResourceVO（这里只保留常用字段）
            AdminResourceVO resource = new AdminResourceVO();
            resource.setId(current.getId());
            resource.setTitle(current.getTitle());
            resource.setParentId(pId);
            flatList.add(resource);

            // 子节点入队
            if (current.getChildren() != null && !current.getChildren().isEmpty()) {
                for (AdminRolePermissionsVO.RoleResourceItemVO child : current.getChildren()) {
                    queue.add(Pair.of(child, current.getId()));
                }
            }
        }

        return flatList;
    }
}
