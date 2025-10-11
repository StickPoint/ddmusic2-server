package com.ghost.yu.ddmusic.common.config;

/**
 * @author wuchen
 */
public interface IConfig {

    String getConfig(String key);

    String getConfig(String key, String defaultValue);

}
