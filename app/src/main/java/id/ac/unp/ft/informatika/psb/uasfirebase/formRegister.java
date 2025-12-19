package id.ac.unp.ft.informatika.psb.uasfirebase;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.HashMap;

public class formRegister extends AppCompatActivity {

    private DatabaseReference database;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_form_register);

        database = FirebaseDatabase.getInstance().getReference("users"); // node users

        EditText etNim = findViewById(R.id.etNim);
        EditText etNama = findViewById(R.id.etNama);
        Button btnLogin = findViewById(R.id.btnLogin);

        btnLogin.setOnClickListener(v -> {
            String nim = etNim.getText().toString().trim();
            String nama = etNama.getText().toString().trim();

            if (nim.isEmpty() || nama.isEmpty()) {
                Toast.makeText(formRegister.this, "NIM dan Nama harus diisi", Toast.LENGTH_SHORT).show();
            } else {
                // Simpan ke Realtime Database
                HashMap<String, String> userData = new HashMap<>();
                userData.put("nim", nim);
                userData.put("nama", nama);

                database.child(nim).setValue(userData)
                        .addOnSuccessListener(unused -> {
                            Toast.makeText(formRegister.this, "Register berhasil", Toast.LENGTH_SHORT).show();
                            startActivity(new Intent(formRegister.this, formLogin.class));
                            finish();
                        })
                        .addOnFailureListener(e -> {
                            Toast.makeText(formRegister.this, "Gagal menyimpan data: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                        });
            }
        });
    }
}
