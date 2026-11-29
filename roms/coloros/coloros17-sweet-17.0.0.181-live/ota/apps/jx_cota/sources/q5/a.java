package q5;

import android.content.res.Configuration;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.widget.TextView;
import pa.d;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float[] f8422a = {0.9f, 1.0f, 1.15f, 1.35f, 1.6f};

    public static void a(TextPaint textPaint) {
        if (textPaint != null) {
            if (d.l() < 12) {
                textPaint.setFakeBoldText(true);
            } else {
                textPaint.setTypeface(Typeface.create("sans-serif-medium", 0));
            }
        }
    }

    public static void b(TextView textView, int i7) {
        float textSize = textView.getTextSize();
        Configuration configuration = textView.getResources().getConfiguration();
        textView.getResources().getDisplayMetrics();
        float f2 = configuration.fontScale;
        int i10 = configuration.densityDpi;
        if (i10 == 300 || i10 == 296 || configuration.smallestScreenWidthDp <= 210) {
            f2 = 1.0f;
        }
        textView.setTextSize(0, c(textSize, f2, i7));
    }

    public static float c(float f2, float f10, int i7) {
        if (i7 < 2) {
            return f2;
        }
        if (i7 > 5) {
            i7 = 5;
        }
        float fRound = Math.round(f2 / f10);
        if (i7 == 2) {
            return f10 < 1.15f ? fRound * 1.0f : fRound * 1.15f;
        }
        if (i7 != 3) {
            float f11 = f8422a[i7 - 1];
            return f10 > f11 ? fRound * f11 : fRound * f10;
        }
        if (f10 < 1.15f) {
            return fRound * 1.0f;
        }
        return f10 < 1.6f ? fRound * 1.15f : fRound * 1.35f;
    }

    public static int d(TextView textView, int i7, int i10) {
        if (i10 < 0 || i7 <= i10) {
            w4.a.b("COUIChangeTextUtil", "Illegal width or padding!");
            return 0;
        }
        if (textView == null) {
            return 0;
        }
        return StaticLayout.Builder.obtain(textView.getText(), 0, textView.getText().length(), textView.getPaint(), i7 - i10).setAlignment(Layout.Alignment.ALIGN_CENTER).setLineSpacing(textView.getLineSpacingExtra(), textView.getLineSpacingMultiplier()).setIncludePad(textView.getIncludeFontPadding()).setBreakStrategy(textView.getBreakStrategy()).build().getLineCount();
    }
}
