package com.example.videoviewdemo;

import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.MediaController;
import android.widget.Toast;
import android.widget.VideoView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    VideoView videoView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        videoView = findViewById(R.id.videoView);
        Button btnLocal = findViewById(R.id.btnLocal);
        Button btnOnline = findViewById(R.id.btnOnline);
        Button btnPlay = findViewById(R.id.btnPlay);
        Button btnPause = findViewById(R.id.btnPause);
        Button btnSeek = findViewById(R.id.btnSeek);

        // Add MediaController for playback controls
        MediaController mediaController = new MediaController(this);
        mediaController.setAnchorView(videoView);
        videoView.setMediaController(mediaController);

        // Playback events
        videoView.setOnPreparedListener(mp -> Log.d("VideoView", "Video is ready to play"));
        videoView.setOnCompletionListener(mp -> {
            Log.d("VideoView", "Video playback completed");
            Toast.makeText(MainActivity.this, "Playback Finished", Toast.LENGTH_SHORT).show();
        });

        // 1. Local video stored in res/raw/sample_video.mp4
        btnLocal.setOnClickListener(v -> {
            int rawId = getResources().getIdentifier("sample_video", "raw", getPackageName());
            if (rawId == 0) {
                Toast.makeText(this, "Add sample_video.mp4 to res/raw first", Toast.LENGTH_LONG).show();
                return;
            }
            String videoPath = "android.resource://" + getPackageName() + "/" + rawId;
            videoView.setVideoURI(Uri.parse(videoPath));
            videoView.start();
        });

        // 2. Online video
        btnOnline.setOnClickListener(v -> {
            String videoUrl = "https://www.w3schools.com/html/mov_bbb.mp4"; // replace with a valid URL
            videoView.setVideoURI(Uri.parse(videoUrl));
            videoView.start();
        });

        // 3. Play / Pause
        btnPlay.setOnClickListener(v -> {
            if (!videoView.isPlaying()) {
                videoView.start();
            }
        });
        btnPause.setOnClickListener(v -> {
            if (videoView.isPlaying()) {
                videoView.pause();
            }
        });

        // 4. Seek to 5 seconds
        btnSeek.setOnClickListener(v -> {
            videoView.seekTo(5000);
            int position = videoView.getCurrentPosition();
            Log.d("VideoView", "Current Position: " + position);
        });
    }
}
