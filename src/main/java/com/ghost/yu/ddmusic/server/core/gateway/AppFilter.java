package com.ghost.yu.ddmusic.server.core.gateway;

import lombok.extern.slf4j.Slf4j;
import org.noear.solon.annotation.Component;
import org.noear.solon.core.handle.Context;
import org.noear.solon.core.handle.Filter;
import org.noear.solon.core.handle.FilterChain;

/**
 * @author wuchen
 * @date 2025/6/28
 */
@Component
@Slf4j
public class AppFilter implements Filter {

    @Override
    public void doFilter(Context ctx, FilterChain chain) throws Throwable {
        //ContextPathFilter 就是类似原理实现的
        //if("/favicon.ico".equals(ctx.pathNew())){
        //    log.info("favicon.ico");
        //}
        chain.doFilter(ctx);
    }
}
