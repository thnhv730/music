package com.example.musicipc;

import com.example.musicipc.SongAidl;

interface ISongService {
    List<SongAidl> getAllSongs();
    SongAidl getSongById(long id);
}