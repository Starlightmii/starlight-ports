package s4;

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
public final class s {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final Rect f8943u = new Rect();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final COUIEditText f8944a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f8945b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ColorStateList f8946c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8947e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f8948f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public j f8949g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ColorStateList f8950h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Paint f8951i;
    public Paint j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public AnimatorSet f8952k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f8953l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ArrayList f8954m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f8955n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f8956o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f8957p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f8958q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f8959r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f8960s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f8961t;

    public s(COUIEditText cOUIEditText, int i7) {
        this.f8944a = cOUIEditText;
        i iVar = new i(cOUIEditText);
        this.f8945b = iVar;
        iVar.G = Math.min(3, Math.max(1, i7));
        iVar.E = new x3.c();
        iVar.f();
        iVar.D = new x3.c();
        iVar.f();
        if (iVar.j != 8388659) {
            iVar.j = 8388659;
            iVar.f();
        }
    }

    public static int a(int i7, int i10, float f2) {
        if (f2 <= 0.0f) {
            return i7;
        }
        if (f2 >= 1.0f) {
            return i10;
        }
        float f10 = 1.0f - f2;
        int iAlpha = (int) ((Color.alpha(i10) * f2) + (Color.alpha(i7) * f10));
        int iRed = (int) ((Color.red(i10) * f2) + (Color.red(i7) * f10));
        int iGreen = (int) ((Color.green(i10) * f2) + (Color.green(i7) * f10));
        int iBlue = (int) ((Color.blue(i10) * f2) + (Color.blue(i7) * f10));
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
        return this.f8944a.getLayoutDirection() == 1;
    }

    public final void c(boolean z10, boolean z11, boolean z12) {
        int i7 = 0;
        int i10 = 1;
        if (this.f8953l == z10) {
            return;
        }
        this.f8953l = z10;
        if (this.f8954m != null) {
            for (int i11 = 0; i11 < this.f8954m.size(); i11++) {
                COUIInputView cOUIInputView = ((u) this.f8954m.get(i11)).f8964a;
                cOUIInputView.f3283f.setSelectAllOnFocus(z10);
                x3.b bVar = cOUIInputView.f3293q;
                if (z10) {
                    ValueAnimator valueAnimator = cOUIInputView.f3292p;
                    if (valueAnimator != null && valueAnimator.isRunning()) {
                        cOUIInputView.f3292p.cancel();
                    }
                    cOUIInputView.f3289m.setVisibility(0);
                    if (cOUIInputView.f3291o == null) {
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        cOUIInputView.f3291o = valueAnimatorOfFloat;
                        valueAnimatorOfFloat.setDuration(217L).setInterpolator(bVar);
                        cOUIInputView.f3291o.addUpdateListener(new v(cOUIInputView, i7));
                    }
                    if (cOUIInputView.f3291o.isStarted()) {
                        cOUIInputView.f3291o.cancel();
                    }
                    cOUIInputView.f3291o.start();
                } else {
                    ValueAnimator valueAnimator2 = cOUIInputView.f3291o;
                    if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                        cOUIInputView.f3291o.cancel();
                    }
                    if (cOUIInputView.f3292p == null) {
                        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
                        cOUIInputView.f3292p = valueAnimatorOfFloat2;
                        valueAnimatorOfFloat2.setDuration(283L).setInterpolator(bVar);
                        cOUIInputView.f3292p.addUpdateListener(new v(cOUIInputView, i10));
                        cOUIInputView.f3292p.addListener(new androidx.appcompat.widget.d(11, cOUIInputView));
                    }
                    if (cOUIInputView.f3292p.isStarted()) {
                        cOUIInputView.f3292p.cancel();
                    }
                    cOUIInputView.f3292p.start();
                }
            }
        }
        if (!z11) {
            if (!z10) {
                d(false, false, z12);
                return;
            }
            this.f8957p = 1.0f;
            this.f8958q = 0.0f;
            this.f8959r = 0.0f;
            d(true, false, z12);
            return;
        }
        if (!z10) {
            if (this.f8952k.isStarted()) {
                this.f8952k.cancel();
            }
            d(false, false, z12);
            return;
        }
        if (this.f8952k.isStarted()) {
            this.f8952k.cancel();
        }
        COUIEditText cOUIEditText = this.f8944a;
        cOUIEditText.setTextColor(0);
        cOUIEditText.setHighlightColor(0);
        this.f8957p = 0.0f;
        this.f8958q = 0.0f;
        this.f8959r = 0.0f;
        this.f8955n = true;
        this.f8956o = cOUIEditText.isFocused();
        this.f8952k.start();
    }

    public final void d(boolean z10, boolean z11, boolean z12) {
        this.f8955n = false;
        COUIEditText cOUIEditText = this.f8944a;
        if (!z10) {
            cOUIEditText.setTextColor(this.f8946c);
            cOUIEditText.setHighlightColor(this.d);
            return;
        }
        if (z11) {
            cOUIEditText.setTextColor(this.f8946c);
        }
        cOUIEditText.setHighlightColor(Color.argb((int) 76.5f, Color.red(this.f8947e), Color.green(this.f8947e), Color.blue(this.f8947e)));
        if (z12) {
            cOUIEditText.setSelection(0, cOUIEditText.getText().length());
        }
    }
}
