package np.com.thapamagarsagar.FirstApp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import np.com.thapamagarsagar.FirstApp.Adaptor.ItemAdaptor;
import np.com.thapamagarsagar.FirstApp.Model.Item;

public class HomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_home);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Intent i = getIntent();
        String rcmsg = i.getStringExtra("Name");
        Toast.makeText(HomeActivity.this, "Welcome", Toast.LENGTH_SHORT).show();

        TextView tvName = findViewById(R.id.tvName);
        tvName.setText(rcmsg);

        RecyclerView recyclerView = findViewById(R.id.lvIntern);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Prepare data array
        Item[] items = {
                new Item("Everest Base Camp", "12-15", "TravelMate", "4"),
                new Item("Mardi Himal View Point", "5-7", "Sunrise Trekking Group", "6"),
                new Item("Annapurna Circuit", "14-18", "Himalayan Trails", "5"),
                new Item("Langtang Valley Trek", "7-9", "Alpine Adventures", "4"),
                new Item("Manaslu Circuit", "13-16", "Peak Expedition Co.", "5"),
                new Item("Ghorepani Poon Hill", "4-5", "Summit Treks", "6"),
                new Item("Upper Mustang Trek", "10-12", "Highland Wanderers", "3"),
                new Item("Gokyo Lakes Trek", "12-14", "Sherpa Guide Services", "4"),
                new Item("Kanchenjunga Base Camp", "18-22", "Wilderness Expeditions", "3"),
                new Item("ABC (Annapurna Base Camp)", "8-10", "Horizon Trekkers", "5")
        };

        // Create adapter and attach it to the RecyclerView
        ItemAdaptor adapter = new ItemAdaptor(items);
        recyclerView.setAdapter(adapter);
    }
}
