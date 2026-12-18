package com.prothemes.app;

import android.app.Activity;
import android.app.WallpaperManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {
    private int selected = 0;
    private final int[][] palettes = {
        {Color.rgb(4,18,42), Color.rgb(0,145,255), Color.rgb(5,55,110)},
        {Color.rgb(8,12,28), Color.rgb(0,220,210), Color.rgb(15,70,100)},
        {Color.rgb(20,10,45), Color.rgb(135,75,255), Color.rgb(35,30,100)}
    };
    private TextView preview;
    private LinearLayout root;

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(22), dp(28), dp(22), dp(20));
        root.setBackgroundColor(Color.rgb(5,14,30));

        TextView brand = new TextView(this);
        brand.setText("PRO THEMES");
        brand.setTextColor(Color.WHITE);
        brand.setTextSize(28);
        brand.setGravity(Gravity.CENTER);
        brand.setTypeface(null, 1);
        root.addView(brand, params(-1, dp(52)));

        TextView subtitle = new TextView(this);
        subtitle.setText("POWER  •  SPEED  •  FREEDOM\nRealme C51 Edition");
        subtitle.setTextColor(Color.rgb(130,195,255));
        subtitle.setTextSize(13);
        subtitle.setGravity(Gravity.CENTER);
        root.addView(subtitle, params(-1, dp(55)));

        preview = new TextView(this);
        preview.setText("PRO\n\n12:45\n\nPower • Speed • Freedom");
        preview.setTextColor(Color.WHITE);
        preview.setTextSize(23);
        preview.setGravity(Gravity.CENTER);
        preview.setBackground(makePreview(0));
        LinearLayout.LayoutParams pp = params(-1, 0);
        pp.weight = 1;
        pp.setMargins(0, dp(16), 0, dp(18));
        root.addView(preview, pp);

        TextView choose = new TextView(this);
        choose.setText("اختر مظهر PRO");
        choose.setTextColor(Color.WHITE);
        choose.setTextSize(17);
        choose.setGravity(Gravity.CENTER);
        root.addView(choose, params(-1, dp(40)));

        String[] names = {"PRO BLUE", "NEON CYAN", "PURPLE NIGHT"};
        for (int i=0;i<names.length;i++) {
            final int index=i;
            Button b = new Button(this);
            b.setText(names[i]);
            b.setTextColor(Color.WHITE);
            b.setAllCaps(false);
            b.setBackgroundTintList(android.content.res.ColorStateList.valueOf(palettes[i][1]));
            LinearLayout.LayoutParams bp = params(-1, dp(52));
            bp.setMargins(0, dp(5), 0, dp(5));
            root.addView(b, bp);
            b.setOnClickListener(v -> {
                selected=index;
                preview.setBackground(makePreview(index));
                Toast.makeText(this, names[index]+" selected", Toast.LENGTH_SHORT).show();
            });
        }

        Button apply = new Button(this);
        apply.setText("تعيين كخلفية");
        apply.setTextColor(Color.WHITE);
        apply.setAllCaps(false);
        apply.setBackgroundTintList(android.content.res.ColorStateList.valueOf(Color.rgb(0,110,210)));
        LinearLayout.LayoutParams ap = params(-1, dp(54));
        ap.setMargins(0, dp(12), 0, 0);
        root.addView(apply, ap);
        apply.setOnClickListener(v -> applyWallpaper());

        Button launcher = new Button(this);
        launcher.setText("فتح PRO Launcher");
        launcher.setTextColor(Color.WHITE);
        launcher.setAllCaps(false);
        launcher.setBackgroundTintList(android.content.res.ColorStateList.valueOf(Color.rgb(0,145,255)));
        LinearLayout.LayoutParams lp = params(-1, dp(52));
        lp.setMargins(0, dp(10), 0, 0);
        root.addView(launcher, lp);
        launcher.setOnClickListener(v -> startActivity(new android.content.Intent(this, LauncherActivity.class)));

        TextView note = new TextView(this);
        note.setText("PRO Launcher يضيف شاشة رئيسية مستقلة بأيقونات التطبيقات داخل إطارات PRO. يمكنك اختياره كشاشة رئيسية افتراضية.");
        note.setTextColor(Color.LTGRAY);
        note.setTextSize(11);
        note.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams np=params(-1, dp(52));
        np.setMargins(0, dp(8), 0, 0);
        root.addView(note,np);
        setContentView(root);
    }

    private GradientDrawable makePreview(int index) {
        GradientDrawable drawable = new GradientDrawable(
            GradientDrawable.Orientation.TL_BR,
            new int[]{palettes[index][0], palettes[index][1], palettes[index][2]}
        );
        drawable.setCornerRadius(dp(18));
        return drawable;
    }

    private void applyWallpaper() {
        try {
            int width = getResources().getDisplayMetrics().widthPixels;
            int height = getResources().getDisplayMetrics().heightPixels * 2;
            Bitmap bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmap);
            Paint paint = new Paint(3);
            paint.setShader(new LinearGradient(0,0,width,height,palettes[selected][0],palettes[selected][2],Shader.TileMode.CLAMP));
            canvas.drawRect(0,0,width,height,paint);
            paint.setShader(null);
            paint.setColor(palettes[selected][1]);
            canvas.drawCircle(width*0.78f,height*0.22f,width*0.28f,paint);
            paint.setColor(0x55FFFFFF);
            canvas.drawCircle(width*0.78f,height*0.22f,width*0.20f,paint);
            paint.setColor(Color.WHITE);
            paint.setTextAlign(Paint.Align.CENTER);
            paint.setTypeface(android.graphics.Typeface.create("sans-serif", android.graphics.Typeface.BOLD));
            paint.setTextSize(width*0.12f);
            canvas.drawText("PRO",width/2f,height*0.55f,paint);
            paint.setTextSize(width*0.035f);
            canvas.drawText("POWER  •  SPEED  •  FREEDOM",width/2f,height*0.59f,paint);
            WallpaperManager.getInstance(this).setBitmap(bitmap);
            bitmap.recycle();
            Toast.makeText(this,"تم تعيين خلفية PRO بنجاح",Toast.LENGTH_LONG).show();
        } catch (Exception e) {
            Toast.makeText(this,"تعذر تعيين الخلفية: "+e.getMessage(),Toast.LENGTH_LONG).show();
        }
    }
    private LinearLayout.LayoutParams params(int width,int height) { return new LinearLayout.LayoutParams(width,height); }
    private int dp(int value) { return (int)(value*getResources().getDisplayMetrics().density+0.5f); }
}
