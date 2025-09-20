package mobi.androapp.lambanoshop.c8874;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.HashMap;
import java.util.Map;

public class ChordLibraryActivity extends AppCompatActivity {

    private Spinner chordSpinner;
    private Button showChordButton;
    private TextView chordNameDisplay;
    private TextView chordFingeringText;
    private ImageView chordDiagram;
    private TextView chordNotesText;
    private TextView chordDescriptionText;

    private Map<String, ChordInfo> chordDatabase;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chord_library);

        // Set up action bar
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Chord Library");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        initializeViews();
        setupChordDatabase();
        setupSpinner();
        setupClickListeners();
    }

    private void initializeViews() {
        chordSpinner = findViewById(R.id.chord_spinner);
        showChordButton = findViewById(R.id.show_chord_button);
        chordNameDisplay = findViewById(R.id.chord_name_display);
        chordFingeringText = findViewById(R.id.chord_fingering_text);
        chordDiagram = findViewById(R.id.chord_diagram);
        chordNotesText = findViewById(R.id.chord_notes_text);
        chordDescriptionText = findViewById(R.id.chord_description_text);
    }

    private void setupChordDatabase() {
        chordDatabase = new HashMap<>();

        chordDatabase.put("C Major", new ChordInfo(
                "C Major",
                "0-1-0-2-3-0",
                "C - E - G",
                "The C major chord is one of the most fundamental chords in music. It's often the first chord beginners learn."
        ));

        chordDatabase.put("D Major", new ChordInfo(
                "D Major",
                "x-x-0-2-3-2",
                "D - F# - A",
                "D major is a bright, happy sounding chord commonly used in folk and country music."
        ));

        chordDatabase.put("E Major", new ChordInfo(
                "E Major",
                "0-2-2-1-0-0",
                "E - G# - B",
                "E major is a powerful chord that uses open strings effectively. Great for rock and blues."
        ));

        chordDatabase.put("F Major", new ChordInfo(
                "F Major",
                "1-3-3-2-1-1",
                "F - A - C",
                "F major uses a barre chord technique. It can be challenging for beginners but is essential to learn."
        ));

        chordDatabase.put("G Major", new ChordInfo(
                "G Major",
                "3-2-0-0-3-3",
                "G - B - D",
                "G major is another fundamental chord with a rich, full sound. Very common in many genres."
        ));

        chordDatabase.put("A Major", new ChordInfo(
                "A Major",
                "x-0-2-2-2-0",
                "A - C# - E",
                "A major is easy to play and has a bright, cheerful sound. Great for strumming patterns."
        ));

        chordDatabase.put("B Major", new ChordInfo(
                "B Major",
                "x-2-4-4-4-2",
                "B - D# - F#",
                "B major is a barre chord that provides a strong, full sound but requires good finger strength."
        ));

        chordDatabase.put("A minor", new ChordInfo(
                "A minor",
                "x-0-2-2-1-0",
                "A - C - E",
    }