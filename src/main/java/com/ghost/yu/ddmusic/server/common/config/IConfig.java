package com.ghost.yu.ddmusic.server.common.config;

/**
 * @author wuchen
 */
public interface IConfig {

    String getConfig(String key);

    String getConfig(String key, String defaultValue);

}
