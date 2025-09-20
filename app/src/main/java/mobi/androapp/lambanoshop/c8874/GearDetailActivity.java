package mobi.androapp.lambanoshop.c8874;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class GearDetailActivity extends AppCompatActivity {

    private TextView gearNameText;
    private TextView gearDescriptionText;
    private TextView gearSpecsText;
    private TextView gearPriceText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gear_detail);

        // Set up action bar
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Gear Details");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        gearNameText = findViewById(R.id.gear_name_text);
        gearDescriptionText = findViewById(R.id.gear_description_text);
        gearSpecsText = findViewById(R.id.gear_specs_text);
        gearPriceText = findViewById(R.id.gear_price_text);

        // Get data from intent
        String gearName = getIntent().getStringExtra("gear_name");
        int position = getIntent().getIntExtra("gear_position", 0);

        gearNameText.setText(gearName);

        // Set content based on gear type
        setGearDetails(position);
    }

    private void setGearDetails(int position) {
        String description, specs, priceRange;

        switch (position) {
            case 0: // Electric Guitars
                description = "Electric guitars use electromagnetic pickups to convert string vibrations into electrical signals. Perfect for rock, jazz, blues, and many other genres.";
                specs = "• 6-string configuration\n• Solid body construction\n• Humbucker/Single-coil pickups\n• 22-24 frets\n• Various scale lengths";
                priceRange = "$200 - $5,000+";
                break;
            case 1: // Acoustic Guitars
                description = "Acoustic guitars produce sound naturally through their hollow body resonance. Ideal for folk, country, singer-songwriter, and unplugged performances.";
                specs = "• 6-string steel or nylon strings\n• Hollow body with sound hole\n• Various body sizes (Dreadnought, Concert, etc.)\n• 20-22 frets\n• Different wood combinations";
                priceRange = "$150 - $8,000+";
                break;
            case 2: // Bass Guitars
                description = "Bass guitars provide the low-end foundation in most musical ensembles. Available in 4, 5, or 6-string configurations.";
                specs = "• 4-6 string configurations\n• Longer scale length (34\")\n• Thicker strings for lower pitch\n• Active or passive electronics\n• Fretted or fretless options";
                priceRange = "$300 - $4,000+";
                break;
            case 3: // Drum Kits
                description = "Acoustic drum kits are the heart of rhythm in many musical styles. Complete kits include kick, snare, toms, and cymbals.";
                specs = "• 3-7 piece configurations\n• Wood shells (birch, maple, mahogany)\n• Hardware and stands included\n• Various sizes available\n• Cymbals may be sold separately";
                priceRange = "$400 - $6,000+";
                break;
            case 4: // Electronic Drums
                description = "Electronic drum kits offer versatility with multiple sounds, practice features, and recording capabilities in a compact format.";
                specs = "• Mesh or rubber pad surfaces\n• Built-in sound module\n• MIDI connectivity\n• Headphone practice capability\n• Multiple kit sounds and effects";
                priceRange = "$500 - $3,500+";
                break;
            case 5: // Digital Pianos
                description = "Digital pianos provide authentic piano experience with weighted keys and high-quality piano samples.";
                specs = "• 88 weighted keys\n• Multiple piano voices\n• Built-in speakers\n• Recording capabilities\n• MIDI/USB connectivity";
                priceRange = "$600 - $4,000+";
                break;
            default:
                description = "Professional musical equipment designed for performance and recording applications.";
                specs = "• High-quality construction\n• Professional features\n• Reliable performance\n• Industry-standard connectivity";
                priceRange = "$100 - $2,000+";
                break;
        }

        gearDescriptionText.setText(description);
        gearSpecsText.setText(specs);
        gearPriceText.setText(priceRange);
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}