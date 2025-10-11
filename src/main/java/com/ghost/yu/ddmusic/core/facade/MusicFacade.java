package com.ghost.yu.ddmusic.core.facade;

import com.ghost.yu.ddmusic.common.model.resp.PageData;
import com.ghost.yu.ddmusic.common.model.vo.DdMusicVO;

/**
 * 音乐服务-业务编排层
 * @author fntp
 * @date 2025/9/25
 */
public interface MusicFacade {

     /**
     * 搜索音乐
     * @param platform 音乐平台
     * @param name 音乐名称
     * @return 音乐列表
     */
    PageData<DdMusicVO> searchMusic(Integer platform, String name);
}
