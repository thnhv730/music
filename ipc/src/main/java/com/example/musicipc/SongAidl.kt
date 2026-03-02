package com.example.musicipc

import android.os.Parcel
import android.os.Parcelable

data class SongAidl(
    val id: Long,
    val title: String,
    val artist: String,
    val album: String,
    val durationMs: Long,
    val contentUri: String,
    val albumId: Long
) : Parcelable {
    constructor(p: Parcel) : this(
        id = p.readLong(),
        title = p.readString().orEmpty(),
        artist = p.readString().orEmpty(),
        album = p.readString().orEmpty(),
        durationMs = p.readLong(),
        contentUri = p.readString().orEmpty(),
        albumId = p.readLong()
    )

    override fun writeToParcel(p0: Parcel, p1: Int) {
        p0.writeLong(id)
        p0.writeString(title)
        p0.writeString(artist)
        p0.writeString(album)
        p0.writeLong(durationMs)
        p0.writeString(contentUri)
        p0.writeLong(albumId)
    }

    override fun describeContents(): Int {
        return 0
    }

    companion object CREATOR : Parcelable.Creator<SongAidl> {
        override fun createFromParcel(p0: Parcel): SongAidl {
            return SongAidl(p0)
        }

        override fun newArray(p0: Int): Array<out SongAidl?> {
            return arrayOfNulls(p0)
        }
    }
}