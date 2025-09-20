package mobi.androapp.lambanoshop.c8874;

import android.media.ToneGenerator;
import android.media.AudioManager;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MetronomeActivity extends AppCompatActivity {

    private Button playButton;
    private Button stopButton;
    private SeekBar bpmSeekBar;
    private TextView bpmText;
    private TextView statusText;
    private TextView beatIndicator;

    private Handler handler = new Handler();
    private ToneGenerator toneGenerator;
    private boolean isPlaying = false;
    private int currentBpm = 120;
    private int beatCount = 0;
    private Runnable metronomeRunnable;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_metronome);

        // Set up action bar
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Metronome");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        initializeViews();
        setupClickListeners();
        initializeToneGenerator();
    }

    private void initializeViews() {
        playButton = findViewById(R.id.play_button);
        stopButton = findViewById(R.id.stop_button);
        bpmSeekBar = findViewById(R.id.bpm_seekbar);
        bpmText = findViewById(R.id.bpm_text);
        statusText = findViewById(R.id.status_text);
        beatIndicator = findViewById(R.id.beat_indicator);

        stopButton.setEnabled(false);

        // Set up BPM SeekBar
        bpmSeekBar.setMax(100); // 60-160 BPM range
        bpmSeekBar.setProgress(60); // 120 BPM default
        updateBpmText();

        bpmSeekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                currentBpm = 60 + progress; // 60-160 BPM range
                updateBpmText();
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {}

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {}
        });
    }

    private void setupClickListeners() {
        playButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startMetronome();
            }
        });

        stopButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                stopMetronome();
            }
        });
    }

    private void initializeToneGenerator() {
        toneGenerator = new ToneGenerator(AudioManager.STREAM_MUSIC, 80);
    }

    private void updateBpmText() {
        bpmText.setText(currentBpm + " BPM");
    }

    private void startMetronome() {
        if (!isPlaying) {
            isPlaying = true;
            beatCount = 0;

            playButton.setEnabled(false);
            stopButton.setEnabled(true);
            bpmSeekBar.setEnabled(false);

            statusText.setText("Playing");
            statusText.setTextColor(getResources().getColor(android.R.color.holo_green_dark));

            // Calculate interval between beats in milliseconds
            int interval = 60000 / currentBpm;

            metronomeRunnable = new Runnable() {
                @Override
                public void run() {
                    if (isPlaying) {
                        playBeat();
                        handler.postDelayed(this, interval);
                    }
                }
            };

            handler.post(metronomeRunnable);
        }
    }

    private void stopMetronome() {
        isPlaying = false;

        playButton.setEnabled(true);
        stopButton.setEnabled(false);
        bpmSeekBar.setEnabled(true);

        statusText.setText("Stopped");
        statusText.setTextColor(getResources().getColor(android.R.color.darker_gray));

        beatIndicator.setText("●");
        beatIndicator.setTextColor(getResources().getColor(android.R.color.darker_gray));

        if (metronomeRunnable != null) {
            handler.removeCallbacks(metronomeRunnable);
        }
    }

    private void playBeat() {
        beatCount++;

        // Play different tones for downbeat vs regular beats
        if (beatCount % 4 == 1) {
            // Downbeat (higher pitch)
            toneGenerator.startTone(ToneGenerator.TONE_CDMA_ALERT_CALL_GUARD, 100);
            beatIndicator.setText("◉");
            beatIndicator.setTextColor(getResources().getColor(android.R.color.holo_red_dark));
        } else {
            // Regular beat (lower pitch)
            toneGenerator.startTone(ToneGenerator.TONE_CDMA_PIP, 100);
            beatIndicator.setText("●");
            beatIndicator.setTextColor(getResources().getColor(android.R.color.holo_blue_dark));
        }

        // Reset beat indicator after a short delay
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                if (isPlaying) {
                    beatIndicator.setText("○");
                    beatIndicator.setTextColor(getResources().getColor(android.R.color.darker_gray));
                }
            }
        }, 100);
    }

    @Override
    public boolean onSupportNavigateUp() {
        stopMetronome();
        finish();
        return true;
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        stopMetronome();
        if (toneGenerator != null) {
            toneGenerator.release();
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        stopMetronome();
    }
}