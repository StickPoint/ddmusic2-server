package com.ghost.yu.ddmusic.controller;

import com.ghost.yu.ddmusic.common.model.resp.HttpResponse;
import com.ghost.yu.ddmusic.common.model.resp.PageData;
import com.ghost.yu.ddmusic.common.model.vo.DdMusicVO;
import com.ghost.yu.ddmusic.core.facade.MusicFacade;
import org.noear.solon.annotation.Controller;
import org.noear.solon.annotation.Inject;
import org.noear.solon.annotation.Mapping;
import org.noear.solon.annotation.Param;
import org.noear.solon.core.handle.MethodType;

/**
 * 顶点音乐-音乐接口
 * @author fntp
 * @date 2025/9/25
 */
@Controller
@Mapping("/music")
public class MusicController {

    @Inject
    private MusicFacade musicFacade;

    @Mapping(value = "/search", method = MethodType.GET)
    public HttpResponse<PageData<DdMusicVO>> searchMusic(@Param("platform") Integer platform, @Param("name") String name) {
        return HttpResponse.data(musicFacade.searchMusic(platform, name));
    }


}
