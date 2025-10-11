package com.ghost.yu.ddmusic.common.model.vo;

import lombok.Data;

/**
 * 基础音乐视图对象
 * @author fntp
 * @date 2025/10/11
 */
@Data
@SuppressWarnings("unused")
public class DdMusicVO {

    /**
     * 音乐id
     */
    private String id;

    /**
     * 音乐名称
     */
    private String name;

    /**
     * 音乐艺术家
     */
    private String artist;

    /**
     * 音乐专辑名称
     */
    private String albumName;

    /**
     * 专辑封面图片
     */
    private String albumPic;

    /**
     * 音乐播放地址url
     */
    private String url;

    /**
     * 音乐歌词地址
     */
    private String lrc;

}
