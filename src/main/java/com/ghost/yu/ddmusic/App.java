package com.ghost.yu.ddmusic;

import org.noear.solon.Solon;
import org.noear.solon.annotation.SolonMain;

@SolonMain
public class App {
    public static void main(String[] args) {
        try {
            Solon.start(App.class, args);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}