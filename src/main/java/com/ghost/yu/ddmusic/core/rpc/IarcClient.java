package com.ghost.yu.ddmusic.core.rpc;

import com.ghost.yu.ddmusic.common.config.NamiConfig;
import com.ghost.yu.ddmusic.common.model.dto.MetingMusicDTO;
import org.noear.nami.annotation.NamiClient;
import org.noear.nami.annotation.NamiMapping;
import org.noear.solon.annotation.Param;

/**
 * https://music.leonus.cn/
 * https://v.iarc.top
 * @author fntp
 * @date 2025/9/25
 */
@NamiClient(url="https://v.iarc.top", configuration = NamiConfig.class)
public interface IarcClient {

    /**
     * 获取音乐
     * @param server netease - 网易云音乐(默认) tencent - QQ音乐 migu-咪咕音乐 kugou-酷狗音乐
     * @param type
     * @param name
     * @return
     */
    @NamiMapping("GET /")
    MetingMusicDTO getMusic(@Param("server")String server, @Param("type")String type, @Param("id") String name);

    /**
     * 获取音乐详细信息
     *
     * @param server 音乐平台类型：
     *               netease - 网易云音乐(默认)
     *               tencent - QQ音乐
     *               migu - 咪咕音乐
     *               kugou - 酷狗音乐
     * @param type 请求类型：
     *           search - 搜索作者/歌名
     *           name - 歌曲名
     *           artist - 歌手
     *           url - 链接
     *           pic - 封面
     *           lrc - 歌词
     *           song - 单曲
     *           playlist - 歌单
     *           album - 唱片
     * @param name 查询参数，根据type不同含义不同：
     *           当type为search时，表示搜索关键词
     *           当type为name时，表示歌曲名称
     *           当type为artist时，表示歌手名称
     *           其他类型时，表示对应的id值
     * @return 音乐信息对象，包含歌曲的基本信息和播放链接等
     */
    @NamiMapping("GET /")
    MetingMusicDTO.MusicInfo getMusicInfo(@Param("server")String server, @Param("type")String type, @Param("id") String name);

}
