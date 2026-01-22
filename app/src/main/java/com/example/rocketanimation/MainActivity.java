package com.example.rocketanimation;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.os.Bundle;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.CycleInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        
        Animation animactionBlink = AnimationUtils.loadAnimation(this, R.anim.blink_animation);

        ImageView redFire = findViewById(R.id.red_fire);
        ImageView orangeFire = findViewById(R.id.orange_fire);
        ImageView yellowFire = findViewById(R.id.yellow_fire);

        redFire.startAnimation(animactionBlink);
        orangeFire.startAnimation(animactionBlink);
        yellowFire.startAnimation(animactionBlink);

        FrameLayout rocket = findViewById(R.id.rocket_container);

        if (rocket != null) {
            // 1. MOVIMIENTO VERTICAL (Sube y baja)
            ObjectAnimator ty = ObjectAnimator.ofFloat(rocket, "translationY", 0f, -900f);
            ty.setDuration(4000);
            ty.setRepeatCount(ValueAnimator.INFINITE);
            ty.setRepeatMode(ValueAnimator.REVERSE); // Al llegar arriba, baja suavemente
            ty.setInterpolator(new AccelerateDecelerateInterpolator());

            // 2. SERPENTEO (Movimiento lateral en ondas)
            // El CycleInterpolator hace que la animación vaya y vuelva en forma de onda
            ObjectAnimator tx = ObjectAnimator.ofFloat(rocket, "translationX", 0f, 150f);
            tx.setDuration(10000);
            tx.setInterpolator(new CycleInterpolator(1)); // 1 ciclo completo (izquierda-derecha-centro)
            tx.setRepeatCount(ValueAnimator.INFINITE);

            // 3. ROTACIÓN DINÁMICA (Se inclina según el serpenteno)
            ObjectAnimator rot = ObjectAnimator.ofFloat(rocket, "rotation", -15f, 15f);
            rot.setDuration(4000);
            rot.setInterpolator(new CycleInterpolator(1));
            rot.setRepeatCount(ValueAnimator.INFINITE);

            // 4. EJECUCIÓN SIMULTÁNEA
            AnimatorSet snakeAnimation = new AnimatorSet();
            snakeAnimation.playTogether(ty, tx, rot);
            snakeAnimation.start();

        }
    }
}