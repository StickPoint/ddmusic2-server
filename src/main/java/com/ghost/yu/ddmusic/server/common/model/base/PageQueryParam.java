package com.ghost.yu.ddmusic.server.common.model.base;

import lombok.Data;

/**
 * @author wuchen
 * @date 2025/7/27
 */
@Data
public abstract class PageQueryParam {
    /**
     * 页码
     */
    private Integer pageNum = 1;
    /**
     * 每页显示数量
     */
    private Integer pageSize = 20;
    /**
     * 1--创建时间-升序
     * 2--创建时间-降序
     * 3--更新时间-升序
     * 4--更新时间-降序
     */
    private Integer orderBy;

}
