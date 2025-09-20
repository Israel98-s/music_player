package mobi.androapp.lambanoshop.c8874;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class MusicPlayerActivity extends AppCompatActivity {

    private ImageButton playPauseBtn;
    private ImageButton previousBtn;
    private ImageButton nextBtn;
    private ImageButton shuffleBtn;
    private ImageButton repeatBtn;
    private SeekBar seekBar;
    private TextView currentTimeText;
    private TextView totalTimeText;
    private TextView songTitle;
    private TextView artistName;
    private ImageView albumArt;
    private ListView playlistView;

    private MediaPlayer mediaPlayer;
    private Handler handler = new Handler();
    private boolean isPlaying = false;
    private boolean isShuffleOn = false;
    private boolean isRepeatOn = false;
    private int currentPosition = 0;

    private ArrayList<PlaylistAdapter.Song> playlist;
    private PlaylistAdapter playlistAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_music_player);

        // Set up action bar
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Music Player");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        // ✅ Call initializers inside onCreate
        initializeViews();
        setupPlaylist();
        setupClickListeners();
        loadCurrentSong();
    }

    @Override
    public boolean onSupportNavigateUp() {
        stopMusic();
        finish();
        return true;
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        stopMusic();
        if (mediaPlayer != null) {
            mediaPlayer.release();
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        // Don’t pause music when activity goes to background
    }

    private void initializeViews() {
        playPauseBtn = findViewById(R.id.play_pause_btn);
        previousBtn = findViewById(R.id.previous_btn);
        nextBtn = findViewById(R.id.next_btn);
        shuffleBtn = findViewById(R.id.shuffle_btn);
        repeatBtn = findViewById(R.id.repeat_btn);
        seekBar = findViewById(R.id.seek_bar);
        currentTimeText = findViewById(R.id.current_time_text);
        totalTimeText = findViewById(R.id.total_time_text);
        songTitle = findViewById(R.id.song_title);
        artistName = findViewById(R.id.artist_name);
        albumArt = findViewById(R.id.album_art);
        playlistView = findViewById(R.id.playlist_view);
    }

    private void setupPlaylist() {
        playlist = new ArrayList<>();

        // Demo songs
        playlist.add(new PlaylistAdapter.Song("Acoustic Dreams", "Guitar Masters", "3:24", R.drawable.album_art_1));
        playlist.add(new PlaylistAdapter.Song("Electric Soul", "Rock Legends", "4:12", R.drawable.album_art_2));
        playlist.add(new PlaylistAdapter.Song("Jazz Nights", "Smooth Collective", "5:03", R.drawable.album_art_3));
        playlist.add(new PlaylistAdapter.Song("Classical Harmony", "Orchestra Elite", "6:45", R.drawable.album_art_4));

        playlistAdapter = new PlaylistAdapter(this, playlist);
        playlistView.setAdapter(playlistAdapter);

        playlistView.setOnItemClickListener((parent, view, position, id) -> {
            currentPosition = position;
            loadCurrentSong();
            if (isPlaying) {
                stopMusic();
            }
            playMusic();
        });
    }

    private void setupClickListeners() {
        playPauseBtn.setOnClickListener(v -> togglePlayPause());

        previousBtn.setOnClickListener(v -> {
            currentPosition = currentPosition > 0 ? currentPosition - 1 : playlist.size() - 1;
            loadCurrentSong();
            if (isPlaying) playMusic();
        });

        nextBtn.setOnClickListener(v -> {
            currentPosition = (currentPosition + 1) % playlist.size();
            loadCurrentSong();
            if (isPlaying) playMusic();
        });

        shuffleBtn.setOnClickListener(v -> toggleShuffle());
        repeatBtn.setOnClickListener(v -> toggleRepeat());

        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                if (fromUser && mediaPlayer != null) {
                    mediaPlayer.seekTo(progress * 1000);
                }
            }

            @Override public void onStartTrackingTouch(SeekBar seekBar) {}
            @Override public void onStopTrackingTouch(SeekBar seekBar) {}
        });
    }

    private void loadCurrentSong() {
        if (currentPosition >= 0 && currentPosition < playlist.size()) {
            PlaylistAdapter.Song currentSong = playlist.get(currentPosition);
            songTitle.setText(currentSong.getTitle());
            artistName.setText(currentSong.getArtist());
            albumArt.setImageResource(currentSong.getAlbumArt());

            String[] timeParts = currentSong.getDuration().split(":");
            int minutes = Integer.parseInt(timeParts[0]);
            int seconds = Integer.parseInt(timeParts[1]);
            int totalSeconds = minutes * 60 + seconds;

            seekBar.setMax(totalSeconds);
            totalTimeText.setText(currentSong.getDuration());
            currentTimeText.setText("0:00");

            playlistAdapter.setCurrentPosition(currentPosition);
            playlistAdapter.notifyDataSetChanged();
        }
    }

    private void togglePlayPause() {
        if (isPlaying) {
            pauseMusic();
        } else {
            playMusic();
        }
    }

    private void playMusic() {
        isPlaying = true;
        playPauseBtn.setImageResource(R.drawable.ic_pause);
        updateSeekBar();
    }

    private void pauseMusic() {
        isPlaying = false;
        playPauseBtn.setImageResource(R.drawable.ic_play);
        handler.removeCallbacks(updateSeekBarRunnable);
    }

    private void stopMusic() {
        isPlaying = false;
        playPauseBtn.setImageResource(R.drawable.ic_play);
        handler.removeCallbacks(updateSeekBarRunnable);
        seekBar.setProgress(0);
        currentTimeText.setText("0:00");
    }

    private Runnable updateSeekBarRunnable = new Runnable() {
        @Override
        public void run() {
            if (isPlaying) {
                int currentProgress = seekBar.getProgress() + 1;
                if (currentProgress >= seekBar.getMax()) {
                    if (isRepeatOn) {
                        seekBar.setProgress(0);
                        currentTimeText.setText("0:00");
                    } else {
                        currentPosition = (currentPosition + 1) % playlist.size();
                        loadCurrentSong();
                    }
                } else {
                    seekBar.setProgress(currentProgress);
                    currentTimeText.setText(formatTime(currentProgress));
                }
                handler.postDelayed(this, 1000);
            }
        }
    };

    private void updateSeekBar() {
        handler.post(updateSeekBarRunnable);
    }

    private void toggleShuffle() {
        isShuffleOn = !isShuffleOn;
        shuffleBtn.setColorFilter(isShuffleOn ?
                getResources().getColor(R.color.accent_color) :
                getResources().getColor(R.color.inactive_color));
    }

    private void toggleRepeat() {
        isRepeatOn = !isRepeatOn;
        repeatBtn.setColorFilter(isRepeatOn ?
                getResources().getColor(R.color.accent_color) :
                getResources().getColor(R.color.inactive_color));
    }

    private String formatTime(int seconds) {
        return String.format("%d:%02d", seconds / 60, seconds % 60);
    }
}
