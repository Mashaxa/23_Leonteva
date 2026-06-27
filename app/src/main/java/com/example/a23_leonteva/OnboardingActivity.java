package com.example.a23_leonteva;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;
import java.util.ArrayList;
import java.util.List;

public class OnboardingActivity extends AppCompatActivity {

    private ViewPager2 viewPager;
    private TextView tvSkip;
    private LinearLayout dotsContainer;
    private List<ImageView> dots = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_onboarding);

        viewPager = findViewById(R.id.viewPager);
        tvSkip = findViewById(R.id.tvSkip);
        dotsContainer = findViewById(R.id.dotsContainer);

        dots.add(findViewById(R.id.dot1));
        dots.add(findViewById(R.id.dot2));
        dots.add(findViewById(R.id.dot3));

        // Данные слайдов (замените названия картинок, если экспортировали под другими именами)
        List<OnboardingItem> items = new ArrayList<>();
        items.add(new OnboardingItem(R.drawable.ic_onboard_1, "Анализы", "Экспресс сбор и получение проб"));
        items.add(new OnboardingItem(R.drawable.ic_onboard_2, "Уведомления", "Вы быстро узнаете о результатах"));
        items.add(new OnboardingItem(R.drawable.ic_onboard_3, "Мониторинг", "Наши врачи всегда наблюдают за вашими показателями здоровья"));

        OnboardingAdapter adapter = new OnboardingAdapter(items);
        viewPager.setAdapter(adapter);

        // Обработчик нажатия на "Пропустить/Завершить"
        tvSkip.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(OnboardingActivity.this, LoginActivity.class));
                finish();
            }
        });

        // Слушатель смены слайда
        viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);

                // Меняем текст: на последнем слайде пишем "Завершить"
                if (position == items.size() - 1) {
                    tvSkip.setText("Завершить");
                } else {
                    tvSkip.setText("Пропустить");
                }

                // Обновляем точки-индикаторы
                for (int i = 0; i < dots.size(); i++) {
                    if (i == position) {
                        dots.get(i).setImageResource(R.drawable.ic_dot_active);
                    } else {
                        dots.get(i).setImageResource(R.drawable.ic_dot_inactive);
                    }
                }
            }
        });
    }
}