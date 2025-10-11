package com.ghost.yu.ddmusic.core.facade.impl;

import com.ghost.yu.ddmusic.common.model.dto.MetingMusicDTO;
import com.ghost.yu.ddmusic.common.model.enums.MusicPlatformEnum;
import com.ghost.yu.ddmusic.common.model.resp.PageData;
import com.ghost.yu.ddmusic.common.model.vo.DdMusicVO;
import com.ghost.yu.ddmusic.core.facade.MusicFacade;
import com.ghost.yu.ddmusic.core.rpc.CenGuiGuiClient;
import com.ghost.yu.ddmusic.core.rpc.IarcClient;
import lombok.extern.slf4j.Slf4j;
import org.noear.nami.annotation.NamiClient;
import org.noear.solon.annotation.Component;

import java.util.List;
import java.util.Objects;

/**
 * @author fntp
 * @date 2025/9/25
 */
@Component
@Slf4j
public class MusicFacadeImpl implements MusicFacade {

    @NamiClient
    private CenGuiGuiClient cenGuiGuiClient;

    @NamiClient
    private IarcClient iarcClient;

    /**
     * 搜索音乐
     *
     * @param platformId 音乐平台
     * @param name       音乐名称
     * @return 音乐列表
     */
    @Override
    public PageData<DdMusicVO> searchMusic(Integer platformId, String name) {
        log.info("搜索音乐：{}，平台ID：{}", name, platformId);
        PageData<DdMusicVO> result = new PageData<>();
        MusicPlatformEnum musicPlatform = MusicPlatformEnum.getById(platformId);
        if (Objects.isNull(musicPlatform)) {
            log.warn("无效的音乐平台ID: {}", platformId);
            return result;
        }

        List<MetingMusicDTO.MusicInfo> searchResult = null;

        // 尝试第一个客户端
        try {
            searchResult = cenGuiGuiClient.getMusic(musicPlatform.getCode(), "search", name);
        } catch (Exception e) {
            log.error("cenGuiGuiClient 调用失败，平台: {}, 名称: {}", musicPlatform.getCode(), name, e);
        }

        if (searchResult != null && !searchResult.isEmpty()) {
            result = buildPageData(searchResult);
            return result;
        }

        // 尝试第二个客户端
        //try {
        //    searchResult = iarcClient.getMusic(musicPlatform.getCode(), "search", name);
        //} catch (Exception e) {
        //    log.error("iarcClient 调用失败，平台: {}, 名称: {}", musicPlatform.getCode(), name, e);
        //}

        //if (searchResult != null && searchResult.getData() != null) {
        //    result = buildPageData(searchResult.getData());
        //    return result;
        //}

        log.warn("未找到音乐数据，平台: {}, 名称: {}", musicPlatform.getCode(), name);
        return result;
    }

    /**
     * 构建分页数据
     *
     * @param dataList 数据列表
     * @return 分页数据
     */
    private PageData<DdMusicVO> buildPageData(List<MetingMusicDTO.MusicInfo> dataList) {
        List<DdMusicVO> ddMusicVOList = dataList.stream().map(item -> {
            DdMusicVO ddMusicVO = new DdMusicVO();
            ddMusicVO.setId(item.getId());
            ddMusicVO.setName(item.getName());
            ddMusicVO.setArtist(item.getArtist());
            ddMusicVO.setAlbumPic(item.getPic());
            ddMusicVO.setUrl(item.getUrl());
            ddMusicVO.setLrc(item.getLrc());
            return ddMusicVO;
        }).toList();

        PageData<DdMusicVO> result = new PageData<>();
        result.setList(ddMusicVOList);
        result.setTotal(ddMusicVOList.size());
        return result;
    }
}
