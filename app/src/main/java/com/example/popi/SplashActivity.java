package com.example.popi;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

public class SplashActivity extends AppCompatActivity {

    private LinearLayout logoLayout;
    private TextView oText;
    private RelativeLayout welcomeLayout;
    private Button btnParent, btnKader;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        // Inisialisasi View dari XML
        logoLayout = findViewById(R.id.logo_layout);
        oText = findViewById(R.id.o_text);
        welcomeLayout = findViewById(R.id.welcome_layout);
        btnParent = findViewById(R.id.parent_button);
        btnKader = findViewById(R.id.kader_button);

        // Sembunyikan ActionBar untuk tampilan full screen seperti di gambar
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        // 1. Load Animasi Scale (Membesar)
        Animation scaleAnimation = AnimationUtils.loadAnimation(this, R.anim.scale_up);

        // Mulai animasi pada huruf 'O'
        oText.startAnimation(scaleAnimation);

        // 2. Set Listener untuk mendeteksi kapan animasi selesai
        scaleAnimation.setAnimationListener(new Animation.AnimationListener() {
            @Override
            public void onAnimationStart(Animation animation) {
                // Animasi dimulai
            }

            @Override
            public void onAnimationEnd(Animation animation) {
                // Saat huruf 'O' sudah menutupi layar (Splash 2 selesai):
                // Sembunyikan Logo POPI (Splash 1)
                logoLayout.setVisibility(View.GONE);

                // Tampilkan Layout Selamat Datang (Splash 2 & 3)
                welcomeLayout.setVisibility(View.VISIBLE);

                // Tambahkan animasi fade-in halus agar transisi tidak kaku
                Animation fadeIn = AnimationUtils.loadAnimation(SplashActivity.this, android.R.anim.fade_in);
                welcomeLayout.startAnimation(fadeIn);
            }

            @Override
            public void onAnimationRepeat(Animation animation) {
            }
        });

        // 3. Logika Klik Tombol
        btnParent.setOnClickListener(v -> {
            // Pindah ke MainActivity untuk Mode Orang Tua
            moveNext();
        });

        btnKader.setOnClickListener(v -> {
            // Pindah ke MainActivity untuk Mode Kader
            moveNext();
        });
    }

    private void moveNext() {
        Intent intent = new Intent(SplashActivity.this, MainActivity.class);
        startActivity(intent);
        finish(); // Menutup SplashActivity agar tidak bisa kembali dengan tombol back
    }
}