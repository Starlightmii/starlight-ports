package a2;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import com.coui.appcompat.edittext.COUIEditText;
import com.coui.appcompat.edittext.COUIInputView;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final Rect f114u = new Rect();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final COUIEditText f115a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l f116b;
    public ColorStateList c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f117e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f118f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public m f119g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ColorStateList f120h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Paint f121i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Paint f122j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public AnimatorSet f123k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f124l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ArrayList f125m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f126n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f127o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f128p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f129q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f130r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f131s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f132t;

    public w(COUIEditText cOUIEditText, int i9) {
        this.f115a = cOUIEditText;
        l lVar = new l(cOUIEditText);
        this.f116b = lVar;
        lVar.G = Math.min(3, Math.max(1, i9));
        lVar.E = new com.coui.appcompat.animation.c();
        lVar.i();
        lVar.D = new com.coui.appcompat.animation.c();
        lVar.i();
        lVar.l(8388659);
    }

    public static int a(int i9, int i10, float f3) {
        if (f3 <= 0.0f) {
            return i9;
        }
        if (f3 >= 1.0f) {
            return i10;
        }
        float f10 = 1.0f - f3;
        int iAlpha = (int) ((Color.alpha(i10) * f3) + (Color.alpha(i9) * f10));
        int iRed = (int) ((Color.red(i10) * f3) + (Color.red(i9) * f10));
        int iGreen = (int) ((Color.green(i10) * f3) + (Color.green(i9) * f10));
        int iBlue = (int) ((Color.blue(i10) * f3) + (Color.blue(i9) * f10));
        if (iAlpha > 255) {
            iAlpha = 255;
        }
        if (iRed > 255) {
            iRed = 255;
        }
        if (iGreen > 255) {
            iGreen = 255;
        }
        if (iBlue > 255) {
            iBlue = 255;
        }
        return Color.argb(iAlpha, iRed, iGreen, iBlue);
    }

    public final boolean b() {
        return this.f115a.getLayoutDirection() == 1;
    }

    public final void c(boolean z10, boolean z11, boolean z12) {
        int i9 = 1;
        int i10 = 0;
        if (this.f124l == z10) {
            return;
        }
        this.f124l = z10;
        if (this.f125m != null) {
            for (int i11 = 0; i11 < this.f125m.size(); i11++) {
                COUIInputView cOUIInputView = ((b0) this.f125m.get(i11)).f44a;
                cOUIInputView.f3583f.setSelectAllOnFocus(z10);
                com.coui.appcompat.animation.b bVar = cOUIInputView.f3594w;
                if (z10) {
                    ValueAnimator valueAnimator = cOUIInputView.f3593v;
                    if (valueAnimator != null && valueAnimator.isRunning()) {
                        cOUIInputView.f3593v.cancel();
                    }
                    cOUIInputView.f3590s.setVisibility(0);
                    if (cOUIInputView.f3592u == null) {
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        cOUIInputView.f3592u = valueAnimatorOfFloat;
                        valueAnimatorOfFloat.setDuration(217L).setInterpolator(bVar);
                        cOUIInputView.f3592u.addUpdateListener(new e0(cOUIInputView, i10));
                    }
                    if (cOUIInputView.f3592u.isStarted()) {
                        cOUIInputView.f3592u.cancel();
                    }
                    cOUIInputView.f3592u.start();
                } else {
                    ValueAnimator valueAnimator2 = cOUIInputView.f3592u;
                    if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                        cOUIInputView.f3592u.cancel();
                    }
                    if (cOUIInputView.f3593v == null) {
                        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
                        cOUIInputView.f3593v = valueAnimatorOfFloat2;
                        valueAnimatorOfFloat2.setDuration(283L).setInterpolator(bVar);
                        cOUIInputView.f3593v.addUpdateListener(new e0(cOUIInputView, i9));
                        cOUIInputView.f3593v.addListener(new y(cOUIInputView, i10));
                    }
                    if (cOUIInputView.f3593v.isStarted()) {
                        cOUIInputView.f3593v.cancel();
                    }
                    cOUIInputView.f3593v.start();
                }
            }
        }
        if (!z11) {
            if (!z10) {
                d(false, false, z12);
                return;
            }
            this.f128p = 1.0f;
            this.f129q = 0.0f;
            this.f130r = 0.0f;
            d(true, false, z12);
            return;
        }
        if (!z10) {
            if (this.f123k.isStarted()) {
                this.f123k.cancel();
            }
            d(false, false, z12);
            return;
        }
        if (this.f123k.isStarted()) {
            this.f123k.cancel();
        }
        COUIEditText cOUIEditText = this.f115a;
        cOUIEditText.setTextColor(0);
        cOUIEditText.setHighlightColor(0);
        this.f128p = 0.0f;
        this.f129q = 0.0f;
        this.f130r = 0.0f;
        this.f126n = true;
        this.f127o = cOUIEditText.isFocused();
        this.f123k.start();
    }

    public final void d(boolean z10, boolean z11, boolean z12) {
        this.f126n = false;
        COUIEditText cOUIEditText = this.f115a;
        if (!z10) {
            cOUIEditText.setTextColor(this.c);
            cOUIEditText.setHighlightColor(this.d);
            return;
        }
        if (z11) {
            cOUIEditText.setTextColor(this.c);
        }
        cOUIEditText.setHighlightColor(Color.argb((int) 76.5f, Color.red(this.f117e), Color.green(this.f117e), Color.blue(this.f117e)));
        if (z12) {
            cOUIEditText.setSelection(0, cOUIEditText.getText().length());
        }
    }
}
