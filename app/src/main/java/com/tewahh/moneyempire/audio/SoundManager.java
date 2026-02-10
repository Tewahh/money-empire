package com.moneyempire.app.audio;

import android.content.Context;
import android.media.MediaPlayer;
import com.moneyempire.app.R;

public class SoundManager {

    private static MediaPlayer music;

    public static void playMusic(Context context) {
        music = MediaPlayer.create(context, R.raw.background_music);
        music.setLooping(true);
        music.start();
    }

    public static void stopMusic() {
        if (music != null) music.stop();
    }
}
