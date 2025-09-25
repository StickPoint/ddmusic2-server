package com.ghost.yu.ddmusic.server.common.config.mybatis;

import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.reflection.MetaObject;

/**
 * @author wuchen
 * 2022/4/17 created
 */
@Slf4j
@SuppressWarnings("all")
public class MetaObjectHandlerImpl implements MetaObjectHandler {

    public MetaObjectHandlerImpl() {
        log.info("MetaObjectHandlerImpl Init Successfully With Solon, Wrote By WuChen");
    }

    @Override
    public void insertFill(MetaObject metaObject) {
        // 默认更新字段

    }

    @Override
    public void updateFill(MetaObject metaObject) {

    }
}
