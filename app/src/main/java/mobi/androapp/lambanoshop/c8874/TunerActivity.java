package mobi.androapp.lambanoshop.c8874;

import android.Manifest;
import android.content.pm.PackageManager;
import android.media.AudioFormat;
import android.media.AudioRecord;
import android.media.MediaRecorder;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

public class TunerActivity extends AppCompatActivity {

    private static final int REQUEST_RECORD_AUDIO_PERMISSION = 200;
    private static final int SAMPLE_RATE = 44100;
    private static final int BUFFER_SIZE = AudioRecord.getMinBufferSize(SAMPLE_RATE,
            AudioFormat.CHANNEL_IN_MONO, AudioFormat.ENCODING_PCM_16BIT);

    private Button startButton;
    private Button stopButton;
    private TextView noteText;
    private TextView frequencyText;
    private TextView tuningStatus;
    private ProgressBar tuningProgress;

    private AudioRecord audioRecord;
    private boolean isRecording = false;
    private Handler handler = new Handler();

    // Note frequencies (in Hz)
    private static final double[] NOTE_FREQUENCIES = {
            82.41,   // E2 (low E string)
            110.00,  // A2 (A string)
            146.83,  // D3 (D string)
            196.00,  // G3 (G string)
            246.94,  // B3 (B string)
            329.63   // E4 (high E string)
    };

    private static final String[] NOTE_NAMES = {
            "E (Low)", "A", "D", "G", "B", "E (High)"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tuner);

        // Set up action bar
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Guitar Tuner");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        initializeViews();
        checkAudioPermission();
        setupClickListeners();
    }

    private void initializeViews() {
        startButton = findViewById(R.id.start_button);
        stopButton = findViewById(R.id.stop_button);
        noteText = findViewById(R.id.note_text);
        frequencyText = findViewById(R.id.frequency_text);
        tuningStatus = findViewById(R.id.tuning_status);
        tuningProgress = findViewById(R.id.tuning_progress);

        stopButton.setEnabled(false);
    }

    private void checkAudioPermission() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.RECORD_AUDIO)
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.RECORD_AUDIO},
                    REQUEST_RECORD_AUDIO_PERMISSION);
        }
    }

    private void setupClickListeners() {
        startButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startTuner();
            }
        });

        stopButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                stopTuner();
            }
        });
    }

    private void startTuner() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.RECORD_AUDIO)
                == PackageManager.PERMISSION_GRANTED) {

            startButton.setEnabled(false);
            stopButton.setEnabled(true);
            isRecording = true;

            // Simulate tuner functionality with mock data
            simulateTunerReading();

            tuningStatus.setText("Listening...");
            tuningStatus.setTextColor(getResources().getColor(android.R.color.holo_orange_dark));
        } else {
            tuningStatus.setText("Microphone permission required");
            tuningStatus.setTextColor(getResources().getColor(android.R.color.holo_red_dark));
        }
    }

    private void stopTuner() {
        isRecording = false;
        startButton.setEnabled(true);
        stopButton.setEnabled(false);

        noteText.setText("--");
        frequencyText.setText("0 Hz");
        tuningStatus.setText("Tuner stopped");
        tuningStatus.setTextColor(getResources().getColor(android.R.color.darker_gray));
        tuningProgress.setProgress(50);
    }

    private void simulateTunerReading() {
        // Simulate tuner readings for demonstration
        handler.postDelayed(new Runnable() {
            int counter = 0;
            @Override
            public void run() {
                if (isRecording) {
                    // Cycle through different notes for demo
                    int noteIndex = (counter / 3) % NOTE_NAMES.length;
                    double baseFreq = NOTE_FREQUENCIES[noteIndex];

                    // Add some variation to simulate real tuning
                    double variation = (Math.random() - 0.5) * 10; // ±5 Hz variation
                    double currentFreq = baseFreq + variation;

                    noteText.setText(NOTE_NAMES[noteIndex]);
                    frequencyText.setText(String.format("%.1f Hz", currentFreq));

                    // Calculate tuning accuracy
                    double difference = Math.abs(currentFreq - baseFreq);
                    if (difference < 2) {
                        tuningStatus.setText("In Tune!");
                        tuningStatus.setTextColor(getResources().getColor(android.R.color.holo_green_dark));
                        tuningProgress.setProgress(50);
                    } else if (currentFreq > baseFreq) {
                        tuningStatus.setText("Too High");
                        tuningStatus.setTextColor(getResources().getColor(android.R.color.holo_red_dark));
                        tuningProgress.setProgress((int)(50 + (difference * 2)));
                    } else {
                        tuningStatus.setText("Too Low");
                        tuningStatus.setTextColor(getResources().getColor(android.R.color.holo_red_dark));
                        tuningProgress.setProgress((int)(50 - (difference * 2)));
                    }

                    counter++;
                    handler.postDelayed(this, 500); // Update every 500ms
                }
            }
        }, 100);
    }

    @Override
    public boolean onSupportNavigateUp() {
        stopTuner();
        finish();
        return true;
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        stopTuner();
    }
}