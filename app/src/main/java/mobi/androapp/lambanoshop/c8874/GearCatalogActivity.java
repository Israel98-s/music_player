package mobi.androapp.lambanoshop.c8874;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.Arrays;

public class GearCatalogActivity extends AppCompatActivity {

    private ListView gearListView;
    private ArrayList<String> gearItems;
    private ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gear_catalog);

        // Set up action bar
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Gear Catalog");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        gearListView = findViewById(R.id.gear_list_view);

        // Initialize gear items
        gearItems = new ArrayList<>(Arrays.asList(
                "🎸 Electric Guitars",
                "🎸 Acoustic Guitars",
                "🎸 Bass Guitars",
                "🥁 Drum Kits",
                "🥁 Electronic Drums",
                "🎹 Digital Pianos",
                "🎹 Synthesizers",
                "🎹 MIDI Controllers",
                "🎤 Dynamic Microphones",
                "🎤 Condenser Microphones",
                "🎧 Studio Headphones",
                "🎧 Monitoring Speakers",
                "🔊 Audio Interfaces",
                "🔊 Mixing Consoles",
                "🎛️ Effects Pedals",
                "🎛️ Amplifiers",
                "🔌 Audio Cables",
                "🔌 Power Supplies",
                "📻 Wireless Systems",
                "📻 Recording Equipment"
        ));

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, gearItems);
        gearListView.setAdapter(adapter);

        gearListView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                String selectedItem = gearItems.get(position);
                Intent intent = new Intent(GearCatalogActivity.this, GearDetailActivity.class);
                intent.putExtra("gear_name", selectedItem);
                intent.putExtra("gear_position", position);
                startActivity(intent);
            }
        });
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}