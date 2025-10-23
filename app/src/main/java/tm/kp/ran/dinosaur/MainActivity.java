package tm.kp.ran.dinosaur;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;

import tm.kp.ran.dinosaur.databinding.ActivityMainBinding;


public class MainActivity extends AppCompatActivity {

    ActivityMainBinding am;
    DBhplr db;

    SharedPreferences sp;
    SharedPreferences.Editor ed;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        am = DataBindingUtil.setContentView(this, R.layout.activity_main);

        db= new DBhplr(this);

        sp = getSharedPreferences("userdetails", MODE_PRIVATE);
        ed = sp.edit();



        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        am.signupbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this,SignUpScreen.class));
            }
        });
        
       am.signinbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String mobile = am.editTextText.getText().toString();
                String password = am.editTextTextPassword.getText().toString();

                String pwfromdb =  db.retrivepassword(mobile);

                if (pwfromdb.equals(password)){


                    Toast.makeText(MainActivity.this, "Login Successful", Toast.LENGTH_SHORT).show();

                    ed.putString("mobile", mobile);
                    ed.commit();

                    startActivity(new Intent(MainActivity.this, ProfilePage.class));

                }





            }
        });

    }
}