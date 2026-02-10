package com.tewahh.moneyempire.audio;

import android.content.Context;
import android.media.MediaPlayer;
import com.tewahh.moneyempire.R;
import android.media.ToneGenerator;
import android.media.AudioManager;


public class SoundManager {

    private MediaPlayer music;

    public void startMusic(Context context) {
        if (music == null) {
            music = MediaPlayer.create(context, R.raw.background_music);
            music.setLooping(true);
        }
        music.start();
    }

    public void stopMusic() {
        if (music != null) {
            music.stop();
            music.release();
            music = null;
        }
    }

    public static void playClick(Context context) {
        MediaPlayer click = MediaPlayer.create(context, R.raw.click);
        click.setOnCompletionListener(MediaPlayer::release);
        click.start();
    }
}
