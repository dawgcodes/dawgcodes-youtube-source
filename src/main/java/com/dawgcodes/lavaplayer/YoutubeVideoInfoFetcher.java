package com.dawgcodes.lavaplayer;

import com.google.gson.*;

import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

public class YoutubeVideoInfoFetcher {

    public YoutubeVideoInfo fetch(String videoId) throws IOException {
        String url = "https://www.youtube.com/get_video_info?video_id=" + videoId + "&el=embedded&hl=en";
        String response = httpGet(url);

        Map<String, String> params = parseQueryString(response);
        String playerResponseJson = params.get("player_response");
        if (playerResponseJson == null) {
            throw new IOException("Kein player_response Parameter gefunden");
        }

        JsonObject playerResponse = JsonParser.parseString(playerResponseJson).getAsJsonObject();
        JsonObject videoDetails = playerResponse.getAsJsonObject("videoDetails");
        if (videoDetails == null) {
            throw new IOException("Keine VideoDetails gefunden");
        }

        String title = videoDetails.get("title").getAsString();
        String author = videoDetails.get("author").getAsString();
        long lengthSeconds = videoDetails.get("lengthSeconds").getAsLong();

        return new YoutubeVideoInfo(videoId, title, author, lengthSeconds);
    }

    private String httpGet(String urlString) throws IOException {
        URL url = new URL(urlString);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestProperty("User-Agent", "Mozilla/5.0");
        try (BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream(), StandardCharsets.UTF_8))) {
            StringBuilder content = new StringBuilder();
            String inputLine;
            while ((inputLine = in.readLine()) != null) {
                content.append(inputLine);
            }
            return content.toString();
        }
    }

    private Map<String, String> parseQueryString(String qs) {
        Map<String, String> map = new HashMap<>();
        for (String param : qs.split("&")) {
            String[] pair = param.split("=", 2);
            if (pair.length == 2) {
                try {
                    map.put(URLDecoder.decode(pair[0], "UTF-8"), URLDecoder.decode(pair[1], "UTF-8"));
                } catch (UnsupportedEncodingException e) {
                    e.printStackTrace();
                }
            }
        }
        return map;
    }
}
