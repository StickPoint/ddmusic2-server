package com.ghost.yu.ddmusic.server.common.model.node;
import java.util.List;
/**
 * @author wuchen
 * @date 2025/7/23
 */
public interface TreeNode<T, I> {
    I takeId();

    I takeParentId();

    void setChild(List<T> var1);
}