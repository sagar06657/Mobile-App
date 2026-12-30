package np.com.thapamagarsagar.FirstApp;

import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

import np.com.thapamagarsagar.FirstApp.Fragment.BaseFragment;
import np.com.thapamagarsagar.FirstApp.Fragment.LowerFragment;
import np.com.thapamagarsagar.FirstApp.Fragment.UpperFragment;

public class BaseActivity extends AppCompatActivity {

    Button btfirst, btsecond, btthird;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_base);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btfirst = findViewById(R.id.bt1);
        btsecond = findViewById(R.id.bt2);
        btthird = findViewById(R.id.bt3);

        // Display BaseFragment when BaseActivity starts
        if (savedInstanceState == null) {
            loadFragment(new BaseFragment());
        }

        // Button 1 -> BaseFragment
        btfirst.setOnClickListener(v -> loadFragment(new BaseFragment()));

        // Button 2 -> UpperFragment
        btsecond.setOnClickListener(v -> loadFragment(new UpperFragment()));

        // Button 3 -> LowerFragment
        btthird.setOnClickListener(v -> loadFragment(new LowerFragment()));
    }

    private void loadFragment(Fragment fragment) {
        FragmentManager fragmentManager = getSupportFragmentManager();
        fragmentManager.beginTransaction()
                .replace(R.id.frag_container, fragment)
                .commit();
    }
}