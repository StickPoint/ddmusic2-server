package com.ghost.yu.ddmusic.common.context;

import com.ghost.yu.ddmusic.common.model.event.BaseEvent;
import org.noear.solon.Solon;
import org.noear.solon.core.event.EventBus;

/**
 * @author wuchen
 */
public class SolonContext {

    /**
     * 获取bean
     * @param clazz bean类型
     * @return bean
     * @param <T> bean类型
     */
    public static <T> T getBean(Class<T> clazz) {
        return Solon.context().getBean(clazz);
    }

    /**
     * 获取bean
     * @param beanName bean名称
     * @return bean
     * @param <T> bean类型
     */
    public static <T> T getBean(String beanName) {
        return Solon.context().getBean(beanName);
    }

    /**
     * 发送事件
     * @param event  事件
     */
    public static void publishEvent(BaseEvent event) {
        EventBus.publish(event);
    }

}
