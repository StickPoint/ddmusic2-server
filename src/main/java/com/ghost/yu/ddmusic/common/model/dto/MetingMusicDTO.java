package com.ghost.yu.ddmusic.common.model.dto;

import lombok.Data;

import java.util.List;

/**
 * @author fntp
 * @date 2025/10/11
 */
@Data
@SuppressWarnings("unused")
public class MetingMusicDTO {
    /**
     * 返回结果
     */
    private List<MusicInfo> data;

    /**
     * 音乐信息实体类
     */
    @Data
    public static class MusicInfo {
        private String name;
        private String id;
        private String server;
        private String artist;
        private String url;
        private String pic;
        private String lrc;
    }
}
