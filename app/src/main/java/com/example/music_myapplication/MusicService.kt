package com.example.music_myapplication

import android.app.Service
import android.content.Intent
import android.media.MediaPlayer

class MusicService: Service()
{
    lateinit var mediaPlayer: MediaPlayer
    override fun onBind(intent: Intent?): IBinder {
        TODO("Not yet implemented")
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        if (!this::mediaPlayer.isInitialized)
            mediaPlayer = MediaPlayer.create()
        return super.onStartCommand(intent, flags, startId)
    }

    override fun onDestroy() {
        super.onDestroy()
    }
}