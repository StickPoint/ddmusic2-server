package com.ghost.yu.ddmusic.server.common.utils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * @author wuchen
 */
public class DateUtils {

    static final DateTimeFormatter FORMATTER_FRONT = DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss");
    static final DateTimeFormatter FORMATTER_YMDHMS = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public static String formatFrontDate(LocalDateTime localDateTime) {
        return FORMATTER_FRONT.format(localDateTime);
    }

    public static String formatYmdhms(LocalDateTime localDateTime) {
        return FORMATTER_YMDHMS.format(localDateTime);
    }

}
