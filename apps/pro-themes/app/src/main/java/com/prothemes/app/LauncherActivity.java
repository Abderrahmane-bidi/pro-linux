package com.prothemes.app;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.GridLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class LauncherActivity extends Activity {
    private int dp(float value) {
        return (int)(value * getResources().getDisplayMetrics().density + 0.5f);
    }

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(Color.rgb(4, 15, 35));
        getWindow().setNavigationBarColor(Color.rgb(4, 15, 35));

        LinearLayout page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setPadding(dp(18), dp(24), dp(18), dp(12));
        page.setBackground(new GradientDrawable(
            GradientDrawable.Orientation.TL_BR,
            new int[]{Color.rgb(4, 15, 35), Color.rgb(7, 39, 78), Color.rgb(3, 10, 25)}
        ));

        TextView brand = new TextView(this);
        brand.setText("PRO  •  HOME");
        brand.setTextColor(Color.WHITE);
        brand.setTextSize(26);
        brand.setTypeface(null, 1);
        brand.setGravity(Gravity.CENTER);
        page.addView(brand, new LinearLayout.LayoutParams(-1, dp(48)));

        TextView tagline = new TextView(this);
        tagline.setText("POWER  •  SPEED  •  FREEDOM");
        tagline.setTextColor(Color.rgb(105, 190, 255));
        tagline.setTextSize(11);
        tagline.setGravity(Gravity.CENTER);
        page.addView(tagline, new LinearLayout.LayoutParams(-1, dp(28)));

        TextView section = new TextView(this);
        section.setText("تطبيقاتك");
        section.setTextColor(Color.WHITE);
        section.setTextSize(17);
        section.setTypeface(null, 1);
        section.setPadding(0, dp(14), 0, dp(10));
        page.addView(section);

        ScrollView scroll = new ScrollView(this);
        GridLayout grid = new GridLayout(this);
        grid.setColumnCount(4);
        grid.setAlignmentMode(GridLayout.ALIGN_BOUNDS);
        grid.setUseDefaultMargins(false);

        Intent query = new Intent(Intent.ACTION_MAIN);
        query.addCategory(Intent.CATEGORY_LAUNCHER);
        PackageManager pm = getPackageManager();
        List<ResolveInfo> apps = pm.queryIntentActivities(query, 0);
        Collections.sort(apps, new Comparator<ResolveInfo>() {
            @Override public int compare(ResolveInfo a, ResolveInfo b) {
                return a.loadLabel(pm).toString().compareToIgnoreCase(b.loadLabel(pm).toString());
            }
        });

        for (ResolveInfo info : apps) {
            final Intent launch = new Intent(Intent.ACTION_MAIN);
            launch.addCategory(Intent.CATEGORY_LAUNCHER);
            launch.setClassName(info.activityInfo.packageName, info.activityInfo.name);
            launch.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);

            LinearLayout tile = new LinearLayout(this);
            tile.setOrientation(LinearLayout.VERTICAL);
            tile.setGravity(Gravity.CENTER);
            tile.setPadding(dp(3), dp(10), dp(3), dp(8));
            GradientDrawable tileBg = new GradientDrawable();
            tileBg.setColor(0x332D8CFF);
            tileBg.setCornerRadius(dp(16));
            tileBg.setStroke(dp(1), 0x554BAAFF);
            tile.setBackground(tileBg);

            ImageView icon = new ImageView(this);
            icon.setImageDrawable(info.loadIcon(pm));
            icon.setScaleType(ImageView.ScaleType.FIT_CENTER);
            GradientDrawable iconFrame = new GradientDrawable();
            iconFrame.setShape(GradientDrawable.OVAL);
            iconFrame.setColor(0x553C9EFF);
            icon.setBackground(iconFrame);
            icon.setPadding(dp(8), dp(8), dp(8), dp(8));
            LinearLayout.LayoutParams ip = new LinearLayout.LayoutParams(dp(48), dp(48));
            tile.addView(icon, ip);

            TextView label = new TextView(this);
            label.setText(info.loadLabel(pm));
            label.setTextColor(Color.WHITE);
            label.setTextSize(10);
            label.setGravity(Gravity.CENTER);
            label.setMaxLines(2);
            label.setPadding(0, dp(6), 0, 0);
            tile.addView(label, new LinearLayout.LayoutParams(-1, dp(34)));

            tile.setOnClickListener(v -> {
                try { startActivity(launch); }
                catch (Exception e) { }
            });

            GridLayout.LayoutParams gp = new GridLayout.LayoutParams();
            gp.width = 0;
            gp.height = dp(102);
            gp.columnSpec = GridLayout.spec(GridLayout.UNDEFINED, 1f);
            gp.setMargins(dp(4), dp(4), dp(4), dp(4));
            grid.addView(tile, gp);
        }

        scroll.addView(grid);
        LinearLayout.LayoutParams sp = new LinearLayout.LayoutParams(-1, 0);
        sp.weight = 1;
        page.addView(scroll, sp);

        TextView settings = new TextView(this);
        settings.setText("⚙  إعدادات PRO THEMES");
        settings.setTextColor(Color.WHITE);
        settings.setTextSize(14);
        settings.setGravity(Gravity.CENTER);
        settings.setBackground(roundBlue());
        settings.setOnClickListener(v -> startActivity(new Intent(this, MainActivity.class)));
        LinearLayout.LayoutParams bp = new LinearLayout.LayoutParams(-1, dp(50));
        bp.setMargins(0, dp(10), 0, 0);
        page.addView(settings, bp);

        setContentView(page);
    }

    private GradientDrawable roundBlue() {
        GradientDrawable d = new GradientDrawable();
        d.setColor(Color.rgb(0, 112, 220));
        d.setCornerRadius(dp(16));
        return d;
    }
}
