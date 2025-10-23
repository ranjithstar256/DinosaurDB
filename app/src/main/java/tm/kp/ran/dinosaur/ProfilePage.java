package tm.kp.ran.dinosaur;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.databinding.DataBindingUtil;

import tm.kp.ran.dinosaur.databinding.ActivityProfilePageBinding;

public class ProfilePage extends AppCompatActivity {

    DBhplr db;

    SharedPreferences sp;
    SharedPreferences.Editor ed;

    String mob;

    ActivityProfilePageBinding ap;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        ap = DataBindingUtil.setContentView(this, R.layout.activity_profile_page);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        sp = getSharedPreferences("userdetails", MODE_PRIVATE);
        ed = sp.edit();

        db = new DBhplr(this);

       mob =  sp.getString("mobile", "0000");

      String data = db.retrivedata(mob);

      ap.tvdetails.setText(data);

      ap.button4.setOnClickListener(new View.OnClickListener() {
          @Override
          public void onClick(View v) {
              startActivity(new Intent(ProfilePage.this, MainActivity.class));
          }
      });
    }
}