package com.ghost.yu.ddmusic.common.config;


import org.noear.nami.NamiBuilder;
import org.noear.nami.NamiConfiguration;
import org.noear.nami.annotation.NamiClient;
import org.noear.nami.coder.fastjson.FastjsonDecoder;
import org.noear.nami.coder.fastjson.FastjsonEncoder;
import org.noear.solon.annotation.Managed;

/**
 * @author fntp
 */
@Managed
public class NamiConfig implements NamiConfiguration {
    @Override
    public void config(NamiClient client, NamiBuilder builder) {
        builder.encoder(new FastjsonEncoder())
                .decoder(new FastjsonDecoder());
    }
}
