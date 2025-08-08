package com.dawgcodes.lavaplayer;

import com.sedmelluq.discord.lavaplayer.source.AudioSourceManager;
import com.sedmelluq.discord.lavaplayer.track.AudioItem;
import com.sedmelluq.discord.lavaplayer.tools.FriendlyException;

public class RewrittenYoutubeSourceManager implements AudioSourceManager {

    @Override
    public String getSourceName() {
        return "rewritten-youtube";
    }

    @Override
    public AudioItem loadItem(String identifier) throws FriendlyException {
        return null;
    }

    @Override
    public void shutdown() {
        // Ressourcen freigeben wenn nötig
    }

    @Override
    public boolean isTrackEncodable(com.sedmelluq.discord.lavaplayer.track.AudioTrack track) {
        return false;
    }

    @Override
    public void encodeTrack(com.sedmelluq.discord.lavaplayer.track.AudioTrack track, com.sedmelluq.discord.lavaplayer.container.playback.MutableAudioFrame frame, java.nio.ByteBuffer buffer) {}

    @Override
    public com.sedmelluq.discord.lavaplayer.track.AudioTrack decodeTrack(java.nio.ByteBuffer buffer) {
        return null;
    }
}
