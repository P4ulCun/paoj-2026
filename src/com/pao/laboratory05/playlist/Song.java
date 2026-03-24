package com.pao.laboratory05.playlist;

public record Song(String title, String song, int durationSeconds) implements Comparable<Song> {
    @Override
    public int compareTo(Song song) {
        return this.title.compareTo(song.title);
    }
}
