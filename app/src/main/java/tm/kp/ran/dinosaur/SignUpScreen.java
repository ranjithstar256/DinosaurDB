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

import tm.kp.ran.dinosaur.databinding.ActivitySignUpScreenBinding;

public class SignUpScreen extends AppCompatActivity {

    ActivitySignUpScreenBinding as;
    DBhplr db;
    SharedPreferences sp;
    SharedPreferences.Editor ed;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        as = DataBindingUtil.setContentView(this, R.layout.activity_sign_up_screen);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        db = new DBhplr(this);
        sp = getSharedPreferences("userdetails", MODE_PRIVATE);
        ed = sp.edit();

        as.button3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String name = as.editTextText2.getText().toString();
                String mobile = as.editTextText3.getText().toString();
                String location = as.editTextText4.getText().toString();
                String email = as.editTextTextEmailAddress.getText().toString();
                String password = as.editTextTextPassword2.getText().toString();
                db.savedata( mobile,name,email,location, password);
                ed.putString("mobile", mobile);
                ed.commit();
                Toast.makeText(SignUpScreen.this, "Sign up success!!", Toast.LENGTH_SHORT).show();

                startActivity(new Intent(SignUpScreen.this, ProfilePage.class));
                finish();
            }
        });
    }
}