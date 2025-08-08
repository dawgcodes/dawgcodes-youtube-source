package com.dawgcodes.lavaplayer;

public class Main {
    public static void main(String[] args) {
        String youtubeUrl = "https://www.youtube.com/watch?v=dQw4w9WgXcQ";
        String videoId = YoutubeUtil.extractVideoId(youtubeUrl);
        System.out.println("Extrahierte Video-ID: " + videoId);

        YoutubeVideoInfoFetcher fetcher = new YoutubeVideoInfoFetcher();
        try {
            YoutubeVideoInfo info = fetcher.fetch(videoId);
            System.out.println("Titel: " + info.getTitle());
            System.out.println("Uploader: " + info.getAuthor());
            System.out.println("Länge (Sek.): " + info.getLengthSeconds());
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Fehler beim Laden der Video-Infos");
        }
    }
}
