package id.ac.unp.ft.informatika.psb.uasfirebase;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class formLogin extends AppCompatActivity {

    private DatabaseReference database;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_form_login);

        database = FirebaseDatabase.getInstance().getReference("users");

        EditText etNim = findViewById(R.id.etNim);
        Button btnLogin = findViewById(R.id.btnLogin);
        Button btnRegister = findViewById(R.id.btnRegister);


        btnLogin.setOnClickListener(v -> {
            String nim = etNim.getText().toString().trim();

            if (nim.isEmpty()) {
                Toast.makeText(formLogin.this, "Masukkan NIM", Toast.LENGTH_SHORT).show();
            } else {
                // Cek apakah NIM ada di database
                database.child(nim).addListenerForSingleValueEvent(new ValueEventListener() {
                    @Override
                    public void onDataChange(DataSnapshot snapshot) {
                        if (snapshot.exists()) {
                            String nama = snapshot.child("nama").getValue(String.class);
                            Toast.makeText(formLogin.this, "Login berhasil. Selamat datang " + nama, Toast.LENGTH_SHORT).show();
                            // Bisa lanjut ke dashboard atau activity lain
                            startActivity(new Intent(formLogin.this, Dashboard.class));
                            finish();
                        } else {
                            Toast.makeText(formLogin.this, "NIM tidak terdaftar", Toast.LENGTH_SHORT).show();
                        }
                    }

                    @Override
                    public void onCancelled(DatabaseError error) {
                        Toast.makeText(formLogin.this, "Terjadi kesalahan: " + error.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                });
            }
        });

        // Tambahkan listener untuk tombol Register
        btnRegister.setOnClickListener(v -> {
            startActivity(new Intent(formLogin.this, formRegister.class));
        });
    }
}
