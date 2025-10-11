package com.ghost.yu.ddmusic.common.utils;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ghost.yu.ddmusic.common.context.SolonContext;
import io.github.linpeilie.Converter;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/**
 * Bean转换工具类
 * @author wuchen
 * @date 2025/7/9
 */
public class BeanUtils {

    /**
     * 转换 对象
     * @param source 原对象
     * @param targetClass 目标对象
     * @return 目标对象
     * @param <T> 原对象泛型
     * @param <S> 目标对象泛型
     */
    public static <T,S> S convert(T source, Class<S> targetClass) {
        return SolonContext.getBean(Converter.class).convert(source, targetClass);
    }

    /**
     * 批量转换
     * @param source 原对象
     * @param targetClass 目标对象
     * @return 目标对象集合
     * @param <T> 原对象泛型
     * @param <S> 目标对象泛型
     */
    public static <T,S> List<S> convertList(List<T> source, Class<S> targetClass) {
        return SolonContext.getBean(Converter.class).convert(source, targetClass);
    }

    /**
     * Map 转换为对象
     * @param map 原对象
     * @param targetClass 目标对象
     * @return 目标对象
     * @param <T> 目标对象泛型
     */
    public static <T> T mapToObj(Map<String, Object> map, Class<T> targetClass) {
        return SolonContext.getBean(Converter.class).convert(map, targetClass);
    }

    public static <T,S> Page<T> convertPage(Page<S> sysUserPage, Class<T> targetClass) {
        Page<T> page = new Page<>(sysUserPage.getCurrent(), sysUserPage.getSize());
        page.setRecords(convertList(sysUserPage.getRecords(), targetClass));
        page.setCurrent(sysUserPage.getCurrent());
        page.setSize(sysUserPage.getSize());
        return page;
    }

    /**
     * 提取对象列表中的 id 字段值
     * @param objectList 对象列表
     * @return id 列表（Long 类型）
     */
    public static List<Long> convert2IdList(List<?> objectList) {
        if (objectList == null || objectList.isEmpty()) {
            return Collections.emptyList();
        }

        List<Long> ids = new ArrayList<>();

        for (Object obj : objectList) {
            if (obj == null) {
                continue;
            }
            try {
                Field field = obj.getClass().getDeclaredField("id");
                field.setAccessible(true);
                Object value = field.get(obj);
                if (value instanceof Number) {
                    ids.add(((Number) value).longValue());
                }
            } catch (NoSuchFieldException e) {
                // 没有 id 字段则跳过
            } catch (IllegalAccessException e) {
                throw new RuntimeException("无法访问 id 字段: " + e.getMessage(), e);
            }
        }
        return ids;
    }
}
