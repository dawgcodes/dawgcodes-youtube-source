package com.dawgcodes.lavaplayer;

import java.util.regex.*;

public class YoutubeUtil {
    public static String extractVideoId(String url) {
        Pattern pattern = Pattern.compile("v=([a-zA-Z0-9_-]{11})");
        Matcher matcher = pattern.matcher(url);
        if (matcher.find()) {
            return matcher.group(1);
        }
        if (url.length() == 11) {
            return url;
        }
        return null;
    }
}
