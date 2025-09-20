package mobi.androapp.lambanoshop.c8874;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Set up click listeners for each feature
        LinearLayout btnGearCatalog = findViewById(R.id.btn_gear_catalog);
        LinearLayout btnMusicPlayer = findViewById(R.id.btn_music_player);
        LinearLayout btnTuner = findViewById(R.id.btn_tuner);
        LinearLayout btnMetronome = findViewById(R.id.btn_metronome);
        LinearLayout btnChordLibrary = findViewById(R.id.btn_chord_library);

        btnGearCatalog.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, GearCatalogActivity.class);
                startActivity(intent);
            }
        });

        btnMusicPlayer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, MusicPlayerActivity.class);
                startActivity(intent);
            }
        });

        btnTuner.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, TunerActivity.class);
                startActivity(intent);
            }
        });

        btnMetronome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, MetronomeActivity.class);
                startActivity(intent);
            }
        });

        btnChordLibrary.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, ChordLibraryActivity.class);
                startActivity(intent);
            }
        });
    }
}