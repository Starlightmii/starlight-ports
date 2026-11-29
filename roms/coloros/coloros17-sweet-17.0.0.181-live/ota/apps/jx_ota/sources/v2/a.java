package v2;

import android.content.res.Configuration;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float[] f13344a = {0.9f, 1.0f, 1.15f, 1.35f, 1.6f};

    public static void a(TextPaint textPaint) {
        if (textPaint != null) {
            if (s4.a.t() < 12) {
                textPaint.setFakeBoldText(true);
            } else {
                textPaint.setTypeface(Typeface.create("sans-serif-medium", 0));
            }
        }
    }

    public static void b(TextView textView, int i9) {
        float textSize = textView.getTextSize();
        Configuration configuration = textView.getResources().getConfiguration();
        textView.getResources().getDisplayMetrics();
        float f3 = configuration.fontScale;
        int i10 = configuration.densityDpi;
        if (i10 == 300 || i10 == 296 || configuration.smallestScreenWidthDp <= 210) {
            f3 = 1.0f;
        }
        textView.setTextSize(0, c(textSize, f3, i9));
    }

    public static float c(float f3, float f10, int i9) {
        if (i9 < 2) {
            return f3;
        }
        if (i9 > 5) {
            i9 = 5;
        }
        float fRound = Math.round(f3 / f10);
        if (i9 == 2) {
            return f10 < 1.15f ? fRound * 1.0f : fRound * 1.15f;
        }
        if (i9 != 3) {
            float f11 = f13344a[i9 - 1];
            return f10 > f11 ? fRound * f11 : fRound * f10;
        }
        if (f10 < 1.15f) {
            return fRound * 1.0f;
        }
        return f10 < 1.6f ? fRound * 1.15f : fRound * 1.35f;
    }

    public static int d(TextView textView, int i9, int i10) {
        if (i10 < 0 || i9 <= i10) {
            e2.a.c("COUIChangeTextUtil", "Illegal width or padding!");
            return 0;
        }
        if (textView == null) {
            return 0;
        }
        return StaticLayout.Builder.obtain(textView.getText(), 0, textView.getText().length(), textView.getPaint(), i9 - i10).setAlignment(Layout.Alignment.ALIGN_CENTER).setLineSpacing(textView.getLineSpacingExtra(), textView.getLineSpacingMultiplier()).setIncludePad(textView.getIncludeFontPadding()).setBreakStrategy(textView.getBreakStrategy()).build().getLineCount();
    }
}
