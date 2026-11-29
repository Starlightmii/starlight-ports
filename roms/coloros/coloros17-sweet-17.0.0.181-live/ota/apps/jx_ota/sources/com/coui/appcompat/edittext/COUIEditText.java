package com.coui.appcompat.edittext;

import a2.h;
import a2.l;
import a2.m;
import a2.n;
import a2.o;
import a2.p;
import a2.q;
import a2.r;
import a2.s;
import a2.t;
import a2.u;
import a2.v;
import a2.w;
import a8.e;
import android.R;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.Layout;
import android.text.Selection;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.core.view.e0;
import androidx.core.view.f0;
import androidx.core.view.h0;
import androidx.core.view.t0;
import com.coui.appcompat.animation.c;
import com.support.appcompat.R$attr;
import com.support.appcompat.R$dimen;
import com.support.appcompat.R$string;
import com.support.appcompat.R$style;
import com.support.appcompat.R$styleable;
import java.util.Locale;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class COUIEditText extends AppCompatEditText {

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public static final /* synthetic */ int f3547x0 = 0;
    public int A;
    public final float B;
    public final float C;
    public final float D;
    public final float E;
    public final int F;
    public final int G;
    public int H;
    public final RectF I;
    public ColorStateList J;
    public ColorStateList K;
    public int L;
    public int M;
    public int N;
    public int O;
    public boolean P;
    public boolean Q;
    public ValueAnimator R;
    public ValueAnimator S;
    public ValueAnimator T;
    public boolean U;
    public boolean V;
    public boolean W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final Paint f3548a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final Paint f3549b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final Paint f3550c0;
    public final Paint d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final l f3551e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final TextPaint f3552e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.coui.appcompat.animation.b f3553f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public int f3554f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.coui.appcompat.animation.b f3555g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public float f3556g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f3557h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final int f3558h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Drawable f3559i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final int f3560i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Drawable f3561j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final int f3562j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public int f3563k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public int f3564l0;
    public boolean m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public boolean f3565n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public String f3566o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f3567p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public int f3568p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public View.OnFocusChangeListener f3569q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f3570r;
    public View.OnTouchListener r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f3571s;
    public boolean s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final p f3572t;
    public boolean t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final String f3573u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public final w f3574u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public h f3575v;
    public final n v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f3576w;
    public final n w0;
    public CharSequence x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public GradientDrawable f3577y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int f3578z;

    public static class COUISavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<COUISavedState> CREATOR = new b();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f3579a;

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i9) {
            super.writeToParcel(parcel, i9);
            parcel.writeString(this.f3579a);
        }
    }

    public COUIEditText(Context context) {
        this(context, null);
    }

    private int getBoundsTop() {
        int i9 = this.A;
        if (i9 == 1) {
            return this.f3560i0;
        }
        if (i9 == 2 || i9 == 3) {
            return (int) (this.f3551e.e() / 2.0f);
        }
        return 0;
    }

    private Drawable getBoxBackground() {
        int i9 = this.A;
        if (i9 == 1 || i9 == 2) {
            return this.f3577y;
        }
        return null;
    }

    private float[] getCornerRadiiAsArray() {
        float f3 = this.C;
        float f10 = this.B;
        float f11 = this.E;
        float f12 = this.D;
        return new float[]{f3, f3, f10, f10, f11, f11, f12, f12};
    }

    private int getModePaddingTop() {
        int i9 = this.A;
        l lVar = this.f3551e;
        if (i9 == 1) {
            return this.f3560i0 + ((int) lVar.f()) + this.f3562j0;
        }
        if (i9 == 2 || i9 == 3) {
            return this.f3558h0 + ((int) (lVar.e() / 2.0f));
        }
        return 0;
    }

    private void setHintInternal(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.x)) {
            return;
        }
        boolean zEquals = Locale.getDefault().getLanguage().equals("my");
        l lVar = this.f3551e;
        if (zEquals) {
            this.x = charSequence;
            super.setHint(charSequence);
            lVar.r(null);
            return;
        }
        this.x = charSequence;
        lVar.r(charSequence);
        if (!this.P) {
            f();
        }
        w wVar = this.f3574u0;
        if (wVar != null) {
            wVar.f116b.r(lVar.f95u);
        }
        setContentDescription(charSequence);
    }

    public final void a(float f3) {
        l lVar = this.f3551e;
        if (lVar.f82h == f3) {
            return;
        }
        if (this.R == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.R = valueAnimator;
            valueAnimator.setInterpolator(this.f3553f);
            this.R.setDuration(200L);
            this.R.addUpdateListener(new o(this, 2));
        }
        this.R.setFloatValues(lVar.f82h, f3);
        this.R.start();
    }

    public final void b() {
        int i9;
        if (this.f3577y == null) {
            return;
        }
        if (this.A == 2 && this.M == 0) {
            this.M = this.K.getColorForState(getDrawableState(), this.K.getDefaultColor());
        }
        int i10 = this.F;
        if (i10 > -1 && (i9 = this.H) != 0) {
            this.f3577y.setStroke(i10, i9);
        }
        this.f3577y.setCornerRadii(getCornerRadiiAsArray());
        invalidate();
    }

    public final boolean c() {
        return this.f3576w && !TextUtils.isEmpty(this.x) && (this.f3577y instanceof m);
    }

    public final boolean d() {
        if (!this.f3570r) {
            return false;
        }
        String string = getText().toString();
        return !(string == null ? false : TextUtils.isEmpty(string)) && hasFocus();
    }

    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        p pVar;
        if (d() && (pVar = this.f3572t) != null && pVar.dispatchHoverEvent(motionEvent)) {
            return true;
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        if (getMaxLines() < 2 && this.f3565n0) {
            if (isFocused()) {
                if (this.m0) {
                    setText(this.f3566o0);
                    setSelection(this.f3568p0 >= getSelectionEnd() ? getSelectionEnd() : this.f3568p0);
                }
                this.m0 = false;
            } else if (this.f3552e0.measureText(String.valueOf(getText())) > getWidth() && !this.m0) {
                this.f3566o0 = String.valueOf(getText());
                this.m0 = true;
                setText(TextUtils.ellipsize(getText(), this.f3552e0, getWidth(), TextUtils.TruncateAt.END));
                if (this.V) {
                    setErrorState(true);
                }
            }
        }
        if (getHintTextColors() != this.J) {
            h(false, false);
        }
        int iSave = canvas.save();
        canvas.translate(getScrollX(), getScrollY());
        if (this.f3576w || getText().length() == 0) {
            this.f3551e.c(canvas);
        } else {
            canvas.drawText(" ", 0.0f, 0.0f, this.d0);
        }
        GradientDrawable gradientDrawable = this.f3577y;
        w wVar = this.f3574u0;
        if (gradientDrawable != null && this.A == 2) {
            if (getScrollX() != 0) {
                j();
            }
            if (wVar.f124l) {
                GradientDrawable gradientDrawable2 = this.f3577y;
                int i9 = this.H;
                wVar.f119g.setBounds(gradientDrawable2.getBounds());
                if (gradientDrawable2 instanceof m) {
                    m mVar = wVar.f119g;
                    RectF rectF = ((m) gradientDrawable2).f101b;
                    mVar.getClass();
                    mVar.a(rectF.left, rectF.top, rectF.right, rectF.bottom);
                }
                wVar.f119g.setStroke(wVar.f118f, w.a(i9, wVar.f117e, wVar.f128p));
                wVar.f119g.draw(canvas);
            } else {
                this.f3577y.draw(canvas);
            }
        }
        if (this.A == 1) {
            int height = getHeight();
            this.f3548a0.setAlpha(this.f3554f0);
            if (isEnabled()) {
                if (wVar.f124l) {
                    int width = getWidth();
                    int width2 = (int) (this.f3556g0 * getWidth());
                    Paint paint = this.f3549b0;
                    Paint paint2 = this.f3548a0;
                    wVar.f121i.setColor(w.a(paint.getColor(), wVar.f117e, wVar.f128p));
                    float f3 = height;
                    canvas.drawRect(0.0f, height - wVar.f118f, width, f3, wVar.f121i);
                    wVar.f121i.setColor(w.a(paint2.getColor(), wVar.f117e, wVar.f128p));
                    canvas.drawRect(0.0f, height - wVar.f118f, width2, f3, wVar.f121i);
                } else {
                    if (!this.t0) {
                        canvas.drawRect(0.0f, height - this.F, getWidth(), height, this.f3549b0);
                    }
                    if (hasFocus()) {
                        canvas.drawRect(0.0f, height - this.G, this.f3556g0 * getWidth(), height, this.f3548a0);
                    }
                }
            } else if (!this.t0) {
                canvas.drawRect(0.0f, height - this.F, getWidth(), height, this.f3550c0);
            }
        }
        canvas.restoreToCount(iSave);
        super.draw(canvas);
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00d8  */
    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        boolean zQ;
        com.coui.appcompat.animation.b bVar = this.f3555g;
        if (this.U) {
            return;
        }
        this.U = true;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        if (this.f3576w) {
            WeakHashMap weakHashMap = t0.f1408a;
            h(h0.c(this) && isEnabled(), false);
        } else {
            h(false, false);
        }
        if (this.A == 1) {
            if (!isEnabled()) {
                this.f3556g0 = 0.0f;
            } else if (hasFocus()) {
                if (!this.W) {
                    if (this.S == null) {
                        ValueAnimator valueAnimator = new ValueAnimator();
                        this.S = valueAnimator;
                        valueAnimator.setInterpolator(bVar);
                        this.S.setDuration(250L);
                        this.S.addUpdateListener(new o(this, 0));
                    }
                    this.f3554f0 = 255;
                    this.S.setFloatValues(0.0f, 1.0f);
                    ValueAnimator valueAnimator2 = this.T;
                    if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                        this.T.cancel();
                    }
                    this.S.start();
                    this.W = true;
                }
            } else if (this.W) {
                if (this.T == null) {
                    ValueAnimator valueAnimator3 = new ValueAnimator();
                    this.T = valueAnimator3;
                    valueAnimator3.setInterpolator(bVar);
                    this.T.setDuration(250L);
                    this.T.addUpdateListener(new o(this, 1));
                }
                this.T.setIntValues(255, 0);
                this.T.start();
                this.W = false;
            }
        }
        if (this.f3576w) {
            j();
            k();
            l lVar = this.f3551e;
            if (lVar != null) {
                zQ = lVar.q(drawableState);
                this.f3574u0.f116b.q(drawableState);
            } else {
                zQ = false;
            }
        } else {
            zQ = false;
        }
        if (zQ) {
            invalidate();
        }
        this.U = false;
    }

    public final void e() {
        int i9 = this.A;
        if (i9 == 0) {
            this.f3577y = null;
        } else if (i9 == 2 && this.f3576w && !(this.f3577y instanceof m)) {
            this.f3577y = new m();
        } else if (this.f3577y == null) {
            this.f3577y = new GradientDrawable();
        }
        j();
    }

    public final void f() {
        if (c()) {
            RectF rectF = this.I;
            this.f3551e.d(rectF);
            float f3 = rectF.left;
            float f10 = this.f3578z;
            rectF.left = f3 - f10;
            rectF.top -= f10;
            rectF.right += f10;
            rectF.bottom += f10;
            m mVar = (m) this.f3577y;
            mVar.getClass();
            mVar.a(rectF.left, rectF.top, rectF.right, rectF.bottom);
        }
    }

    public final void g(boolean z10) {
        boolean zIsEmpty = TextUtils.isEmpty(getText().toString());
        n nVar = this.v0;
        if (zIsEmpty) {
            if ((getGravity() & 7) == 1) {
                setPaddingRelative(0, getPaddingTop(), getPaddingEnd(), getPaddingBottom());
            }
            if (this.f3571s) {
                setCompoundDrawablesRelative(null, null, null, null);
            } else {
                post(nVar);
            }
            this.f3571s = false;
            return;
        }
        if (!z10) {
            if (this.f3571s) {
                if ((getGravity() & 7) == 1) {
                    setPaddingRelative(0, getPaddingTop(), getPaddingEnd(), getPaddingBottom());
                }
                post(nVar);
                this.f3571s = false;
                return;
            }
            return;
        }
        if (this.f3559i == null || this.f3571s) {
            return;
        }
        if ((getGravity() & 7) == 1) {
            setPaddingRelative(getCompoundDrawablePadding() + this.f3563k0, getPaddingTop(), getPaddingEnd(), getPaddingBottom());
        }
        if (this.f3570r && this.s0) {
            post(this.w0);
        }
        this.f3571s = true;
    }

    public Rect getBackgroundRect() {
        int i9 = this.A;
        if ((i9 == 1 || i9 == 2 || i9 == 3) && getBoxBackground() != null) {
            getBoxBackground().getBounds();
        }
        return null;
    }

    public int getBoxStrokeColor() {
        return this.M;
    }

    public String getCouiEditTexttNoEllipsisText() {
        return this.m0 ? this.f3566o0 : String.valueOf(getText());
    }

    public int getDeleteButtonLeft() {
        Drawable drawable = this.f3559i;
        return ((getRight() - getLeft()) - getPaddingRight()) - (drawable != null ? drawable.getIntrinsicWidth() : 0);
    }

    public int getDeleteIconWidth() {
        return this.f3563k0;
    }

    @Override // android.widget.TextView
    public CharSequence getHint() {
        if (this.f3576w) {
            return this.x;
        }
        return null;
    }

    public int getLabelMarginTop() {
        if (this.f3576w) {
            return (int) (this.f3551e.e() / 2.0f);
        }
        return 0;
    }

    public s getTextDeleteListener() {
        return null;
    }

    public final void h(boolean z10, boolean z11) {
        ColorStateList colorStateList;
        boolean zIsEnabled = isEnabled();
        boolean zIsEmpty = TextUtils.isEmpty(getText());
        ColorStateList colorStateList2 = this.J;
        l lVar = this.f3551e;
        if (colorStateList2 != null) {
            this.J = getHintTextColors();
            if (lVar != null) {
                lVar.k(this.K);
                lVar.n(this.J);
            }
        }
        if (lVar != null) {
            if (!zIsEnabled) {
                lVar.k(ColorStateList.valueOf(this.N));
                lVar.n(ColorStateList.valueOf(this.N));
            } else if (hasFocus() && (colorStateList = this.K) != null) {
                lVar.k(colorStateList);
            }
        }
        if (!zIsEmpty || (isEnabled() && hasFocus())) {
            if (z11 || this.P) {
                ValueAnimator valueAnimator = this.R;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    this.R.cancel();
                }
                if (z10 && this.Q) {
                    a(1.0f);
                } else {
                    lVar.o(1.0f);
                }
                this.P = false;
                if (c()) {
                    f();
                }
            }
        } else if ((z11 || !this.P) && this.f3576w) {
            if (this.f3577y != null) {
                Log.d("COUIEditText", "mBoxBackground: " + this.f3577y.getBounds());
            }
            ValueAnimator valueAnimator2 = this.R;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.R.cancel();
            }
            if (z10 && this.Q) {
                a(0.0f);
            } else {
                lVar.o(0.0f);
            }
            if (c() && !((m) this.f3577y).f101b.isEmpty() && c()) {
                ((m) this.f3577y).a(0.0f, 0.0f, 0.0f, 0.0f);
            }
            this.P = true;
        }
        w wVar = this.f3574u0;
        if (wVar == null || lVar == null) {
            return;
        }
        ColorStateList colorStateList3 = lVar.f88n;
        wVar.f120h = lVar.f87m;
        l lVar2 = wVar.f116b;
        lVar2.k(colorStateList3);
        lVar2.n(wVar.f120h);
    }

    public final void i() {
        int modePaddingTop = getModePaddingTop();
        int paddingRight = getLayoutDirection() == 1 ? getPaddingRight() : getPaddingLeft();
        int paddingLeft = getLayoutDirection() == 1 ? getPaddingLeft() : getPaddingRight();
        int paddingBottom = getPaddingBottom();
        WeakHashMap weakHashMap = t0.f1408a;
        f0.k(this, paddingRight, modePaddingTop, paddingLeft, paddingBottom);
    }

    public final void j() {
        if (this.A == 0 || this.f3577y == null || getRight() == 0) {
            return;
        }
        this.f3577y.setBounds(0, getBoundsTop(), getWidth(), getHeight());
        b();
    }

    public final void k() {
        int i9;
        if (this.f3577y == null || (i9 = this.A) == 0 || i9 != 2) {
            return;
        }
        if (!isEnabled()) {
            this.H = this.N;
        } else if (hasFocus()) {
            this.H = this.M;
        } else {
            this.H = this.L;
        }
        b();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        AnimatorSet animatorSet;
        super.onDetachedFromWindow();
        w wVar = this.f3574u0;
        if (wVar != null && (animatorSet = wVar.f123k) != null) {
            if (animatorSet.isStarted()) {
                wVar.f123k.cancel();
            }
            for (Animator animator : wVar.f123k.getChildAnimations()) {
                if (animator instanceof ValueAnimator) {
                    ((ValueAnimator) animator).removeAllUpdateListeners();
                }
                animator.removeAllListeners();
            }
            wVar.f123k.removeAllListeners();
        }
        ValueAnimator valueAnimator = this.R;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.R.removeAllListeners();
            this.R.removeAllUpdateListeners();
            this.R = null;
        }
        ValueAnimator valueAnimator2 = this.S;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
            this.S.removeAllListeners();
            this.S.removeAllUpdateListeners();
            this.S = null;
        }
        ValueAnimator valueAnimator3 = this.T;
        if (valueAnimator3 != null) {
            valueAnimator3.cancel();
            this.T.removeAllListeners();
            this.T.removeAllUpdateListeners();
            this.T = null;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        float f3;
        float f10;
        super.onDraw(canvas);
        w wVar = this.f3574u0;
        if (wVar.f126n && wVar.f124l) {
            int iSave = canvas.save();
            if (wVar.b()) {
                canvas.translate(-wVar.f129q, 0.0f);
            } else {
                canvas.translate(wVar.f129q, 0.0f);
            }
            COUIEditText cOUIEditText = wVar.f115a;
            int compoundPaddingStart = cOUIEditText.getCompoundPaddingStart();
            int compoundPaddingEnd = cOUIEditText.getCompoundPaddingEnd();
            int width = cOUIEditText.getWidth();
            int i9 = width - compoundPaddingEnd;
            int i10 = i9 - compoundPaddingStart;
            float x = cOUIEditText.getX() + i9 + cOUIEditText.getScrollX();
            float f11 = i10;
            float scrollX = (wVar.f131s - cOUIEditText.getScrollX()) - f11;
            Rect rect = w.f114u;
            cOUIEditText.getLineBounds(0, rect);
            int iSave2 = canvas.save();
            if (wVar.b()) {
                canvas.translate(compoundPaddingEnd, rect.top);
            } else {
                canvas.translate(compoundPaddingStart, rect.top);
            }
            int iSave3 = canvas.save();
            if (cOUIEditText.getBottom() - cOUIEditText.getTop() == wVar.f132t && wVar.f131s > f11) {
                if (wVar.b()) {
                    canvas.clipRect(cOUIEditText.getScrollX() + i10, 0.0f, cOUIEditText.getScrollX(), wVar.f132t);
                } else {
                    canvas.translate(-scrollX, 0.0f);
                    canvas.clipRect(cOUIEditText.getScrollX(), 0.0f, x, wVar.f132t);
                }
            }
            Layout layout = cOUIEditText.getLayout();
            layout.getPaint().setColor(wVar.c.getDefaultColor());
            layout.draw(canvas);
            canvas.restoreToCount(iSave3);
            canvas.restoreToCount(iSave2);
            switch (cOUIEditText.getTextAlignment()) {
                case 1:
                    int gravity = cOUIEditText.getGravity() & 8388615;
                    if (gravity == 1) {
                        alignment = Layout.Alignment.ALIGN_CENTER;
                    } else if (gravity == 3) {
                        alignment = !wVar.b() ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE;
                    } else if (gravity == 5) {
                        alignment = !wVar.b() ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
                    } else if (gravity != 8388611 && gravity == 8388613) {
                        alignment = Layout.Alignment.ALIGN_OPPOSITE;
                    } else {
                        alignment = Layout.Alignment.ALIGN_NORMAL;
                    }
                    break;
                case 2:
                    alignment = Layout.Alignment.ALIGN_NORMAL;
                    break;
                case 3:
                    alignment = Layout.Alignment.ALIGN_OPPOSITE;
                    break;
                case 4:
                    alignment = Layout.Alignment.ALIGN_CENTER;
                    break;
                case 5:
                    alignment = Layout.Alignment.ALIGN_NORMAL;
                    break;
                case 6:
                    alignment = Layout.Alignment.ALIGN_OPPOSITE;
                    break;
                default:
                    alignment = Layout.Alignment.ALIGN_NORMAL;
                    break;
            }
            wVar.f122j.setColor(Color.argb((int) (wVar.f130r * 255.0f), Color.red(wVar.f117e), Color.green(wVar.f117e), Color.blue(wVar.f117e)));
            Layout.Alignment alignment3 = Layout.Alignment.ALIGN_NORMAL;
            if ((alignment != alignment3 || wVar.b()) && (!(alignment == (alignment2 = Layout.Alignment.ALIGN_OPPOSITE) && wVar.b()) && (!(alignment == alignment3 && wVar.b()) && (alignment != alignment2 || wVar.b())))) {
                float f12 = ((compoundPaddingStart + width) - compoundPaddingEnd) / 2.0f;
                float f13 = wVar.f131s;
                f3 = f12 - (f13 / 2.0f);
                f10 = f13 + f3;
            } else {
                f3 = compoundPaddingStart;
                f10 = f3;
            }
            canvas.drawRect(f3, rect.top, f10, rect.bottom, wVar.f122j);
            canvas.restoreToCount(iSave);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z10, int i9, Rect rect) {
        super.onFocusChanged(z10, i9, rect);
        if (this.f3570r) {
            g(z10);
        }
        View.OnFocusChangeListener onFocusChangeListener = this.f3569q0;
        if (onFocusChangeListener != null) {
            onFocusChangeListener.onFocusChange(this, z10);
        }
    }

    @Override // android.widget.TextView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i9, KeyEvent keyEvent) {
        if (!this.f3570r || i9 != 67) {
            return super.onKeyDown(i9, keyEvent);
        }
        super.onKeyDown(i9, keyEvent);
        return true;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z10, int i9, int i10, int i11, int i12) {
        int paddingTop;
        super.onLayout(z10, i9, i10, i11, i12);
        if (this.f3577y != null) {
            j();
        }
        if (this.f3576w) {
            i();
        }
        int compoundPaddingLeft = getCompoundPaddingLeft();
        int width = getWidth() - getCompoundPaddingRight();
        int i13 = this.A;
        int labelMarginTop = 0;
        if (i13 != 1) {
            if (i13 != 2 && i13 != 3) {
                paddingTop = getPaddingTop();
            } else if (getBoxBackground() != null) {
                labelMarginTop = getBoxBackground().getBounds().top - getLabelMarginTop();
            }
            int compoundPaddingTop = getCompoundPaddingTop();
            int height = getHeight() - getCompoundPaddingBottom();
            l lVar = this.f3551e;
            lVar.m(compoundPaddingLeft, compoundPaddingTop, width, height);
            lVar.j(compoundPaddingLeft, paddingTop, width, getHeight() - getCompoundPaddingBottom());
            lVar.i();
            if (c() && !this.P) {
                f();
            }
            w wVar = this.f3574u0;
            wVar.getClass();
            Rect rect = lVar.f78b;
            int i14 = rect.left;
            int i15 = rect.top;
            int i16 = rect.right;
            int i17 = rect.bottom;
            l lVar2 = wVar.f116b;
            lVar2.m(i14, i15, i16, i17);
            Rect rect2 = lVar.c;
            lVar2.j(rect2.left, rect2.top, rect2.right, rect2.bottom);
            lVar2.i();
        }
        if (getBoxBackground() != null) {
            labelMarginTop = getBoxBackground().getBounds().top;
        }
        paddingTop = labelMarginTop;
        int compoundPaddingTop2 = getCompoundPaddingTop();
        int height2 = getHeight() - getCompoundPaddingBottom();
        l lVar3 = this.f3551e;
        lVar3.m(compoundPaddingLeft, compoundPaddingTop2, width, height2);
        lVar3.j(compoundPaddingLeft, paddingTop, width, getHeight() - getCompoundPaddingBottom());
        lVar3.i();
        if (c()) {
            f();
        }
        w wVar2 = this.f3574u0;
        wVar2.getClass();
        Rect rect3 = lVar3.f78b;
        int i18 = rect3.left;
        int i19 = rect3.top;
        int i110 = rect3.right;
        int i111 = rect3.bottom;
        l lVar4 = wVar2.f116b;
        lVar4.m(i18, i19, i110, i111);
        Rect rect4 = lVar3.c;
        lVar4.j(rect4.left, rect4.top, rect4.right, rect4.bottom);
        lVar4.i();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i9, int i10) {
        super.onMeasure(i9, i10);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        String str;
        if (getMaxLines() < 2 && this.f3565n0 && (parcelable instanceof COUISavedState) && (str = ((COUISavedState) parcelable).f3579a) != null) {
            setText(str);
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        if (getMaxLines() >= 2 || !this.f3565n0 || isFocused()) {
            return parcelableOnSaveInstanceState;
        }
        COUISavedState cOUISavedState = new COUISavedState(parcelableOnSaveInstanceState);
        cOUISavedState.f3579a = getCouiEditTexttNoEllipsisText();
        return cOUISavedState;
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.s0 && this.f3570r && !TextUtils.isEmpty(getText()) && hasFocus()) {
            Rect rect = new Rect();
            int compoundPaddingLeft = getLayoutDirection() == 1 ? (getCompoundPaddingLeft() - this.f3563k0) - getCompoundDrawablePadding() : (getWidth() - getCompoundPaddingRight()) + getCompoundDrawablePadding();
            int i9 = this.f3563k0 + compoundPaddingLeft;
            int compoundPaddingTop = getCompoundPaddingTop() + ((((getHeight() - getCompoundPaddingTop()) - getCompoundPaddingBottom()) - this.f3563k0) / 2);
            rect.set(compoundPaddingLeft, compoundPaddingTop, i9, this.f3563k0 + compoundPaddingTop);
            boolean zContains = rect.contains((int) motionEvent.getX(), (int) motionEvent.getY());
            if (this.f3571s && zContains) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    this.f3567p = true;
                    return true;
                }
                if (action != 1) {
                    if (action == 2 && this.f3567p) {
                        return true;
                    }
                } else if (this.f3567p) {
                    Editable text = getText();
                    text.delete(0, text.length());
                    this.f3567p = false;
                    return true;
                }
            }
        }
        View.OnTouchListener onTouchListener = this.r0;
        if (onTouchListener != null) {
            onTouchListener.onTouch(this, motionEvent);
        }
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        this.f3568p0 = getSelectionEnd();
        return zOnTouchEvent;
    }

    public void setBoxBackgroundMode(int i9) {
        if (i9 == this.A) {
            return;
        }
        this.A = i9;
        e();
    }

    public void setBoxStrokeColor(int i9) {
        if (this.M != i9) {
            this.M = i9;
            this.f3548a0.setColor(i9);
            k();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        if (drawable3 != null) {
            drawable3.getBounds().width();
        }
    }

    public void setCouiEditTexttNoEllipsisText(String str) {
        this.f3566o0 = str;
        setText(str);
    }

    public void setCustomEditTextOnTouchListener(View.OnTouchListener onTouchListener) {
        this.r0 = onTouchListener;
    }

    public void setDefaultStrokeColor(int i9) {
        if (this.L != i9) {
            this.L = i9;
            this.f3549b0.setColor(i9);
            k();
        }
    }

    public void setDisabledStrokeColor(int i9) {
        if (this.N != i9) {
            this.N = i9;
            this.f3550c0.setColor(i9);
            k();
        }
    }

    public void setEditFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.f3569q0 = onFocusChangeListener;
    }

    public void setEditTextColor(int i9) {
        setTextColor(i9);
        this.f3574u0.c = getTextColors();
    }

    public void setEditTextDeleteIconNormal(Drawable drawable) {
        if (drawable != null) {
            this.f3559i = drawable;
            this.f3563k0 = drawable.getIntrinsicWidth();
            int intrinsicHeight = this.f3559i.getIntrinsicHeight();
            this.f3564l0 = intrinsicHeight;
            this.f3559i.setBounds(0, 0, this.f3563k0, intrinsicHeight);
            invalidate();
        }
    }

    public void setEditTextDeleteIconPressed(Drawable drawable) {
        if (drawable != null) {
            this.f3561j = drawable;
            drawable.setBounds(0, 0, this.f3563k0, this.f3564l0);
            invalidate();
        }
    }

    public void setEditTextErrorColor(int i9) {
        if (i9 != this.O) {
            this.O = i9;
            this.f3574u0.f117e = i9;
            invalidate();
        }
    }

    public void setErrorState(boolean z10) {
        this.V = z10;
        this.f3574u0.c(z10, true, true);
    }

    public void setFastDeletable(boolean z10) {
        if (this.f3570r != z10) {
            this.f3570r = z10;
            if (z10 && this.f3575v == null) {
                h hVar = new h(this, 1);
                this.f3575v = hVar;
                addTextChangedListener(hVar);
            }
        }
    }

    public void setHintEnabled(boolean z10) {
        if (z10 != this.f3576w) {
            this.f3576w = z10;
            if (!z10) {
                if (!TextUtils.isEmpty(this.x) && TextUtils.isEmpty(getHint())) {
                    setHint(this.x);
                }
                setHintInternal(null);
                return;
            }
            CharSequence hint = getHint();
            if (TextUtils.isEmpty(hint)) {
                return;
            }
            if (TextUtils.isEmpty(this.x)) {
                setTopHint(hint);
            }
            setHint((CharSequence) null);
        }
    }

    public void setInputConnectionListener(q qVar) {
    }

    public void setIsEllipsisEnabled(boolean z10) {
        this.f3565n0 = z10;
    }

    public void setJustShowFocusLine(boolean z10) {
        this.t0 = z10;
    }

    public void setOnTextDeletedListener(s sVar) {
    }

    public void setShowDeleteIcon(boolean z10) {
        this.s0 = z10;
    }

    @Override // android.widget.EditText, android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
        Selection.setSelection(getText(), length());
    }

    public void setTextDeletedListener(r rVar) {
    }

    public void setTopHint(CharSequence charSequence) {
        setHintInternal(charSequence);
    }

    public void setmHintAnimationEnabled(boolean z10) {
        this.Q = z10;
    }

    public COUIEditText(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.editTextStyle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @SuppressLint({"WrongConstant"})
    public COUIEditText(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        int i10 = 2;
        l lVar = new l(this);
        this.f3551e = lVar;
        int i11 = 0;
        this.f3567p = false;
        this.f3570r = false;
        this.f3571s = false;
        this.f3573u = null;
        this.f3575v = null;
        int i12 = 1;
        this.F = 1;
        this.G = 3;
        this.I = new RectF();
        this.m0 = false;
        this.f3565n0 = false;
        this.f3566o0 = "";
        this.f3568p0 = 0;
        this.s0 = true;
        this.t0 = false;
        this.v0 = new n(this, 0);
        this.w0 = new n(this, 1);
        if (attributeSet != null) {
            this.f3557h = attributeSet.getStyleAttribute();
        }
        if (this.f3557h == 0) {
            this.f3557h = i9;
        }
        int[] iArr = R$styleable.COUIEditText;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i9, 0);
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIEditText_quickDelete, false);
        this.O = typedArrayObtainStyledAttributes.getColor(R$styleable.COUIEditText_couiEditTextErrorColor, e.v(R$attr.couiColorErrorTextBg, context));
        this.f3559i = typedArrayObtainStyledAttributes.getDrawable(R$styleable.COUIEditText_couiEditTextDeleteIconNormal);
        this.f3561j = typedArrayObtainStyledAttributes.getDrawable(R$styleable.COUIEditText_couiEditTextDeleteIconPressed);
        this.f3565n0 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIEditText_couiEditTextIsEllipsis, true);
        int i13 = typedArrayObtainStyledAttributes.getInt(R$styleable.COUIEditText_couiEditTextHintLines, 1);
        lVar.G = Math.min(3, Math.max(1, i13));
        typedArrayObtainStyledAttributes.recycle();
        setFastDeletable(z10);
        Drawable drawable = this.f3559i;
        if (drawable != null) {
            this.f3563k0 = drawable.getIntrinsicWidth();
            int intrinsicHeight = this.f3559i.getIntrinsicHeight();
            this.f3564l0 = intrinsicHeight;
            this.f3559i.setBounds(0, 0, this.f3563k0, intrinsicHeight);
        }
        Drawable drawable2 = this.f3561j;
        if (drawable2 != null) {
            drawable2.setBounds(0, 0, this.f3563k0, this.f3564l0);
        }
        float dimensionPixelSize = context.getResources().getDimensionPixelSize(R$dimen.coui_edit_text_hint_start_padding);
        if (dimensionPixelSize > 0.0f) {
            lVar.F = dimensionPixelSize;
        }
        p pVar = new p(this, this);
        this.f3572t = pVar;
        t0.j(this, pVar);
        e0.s(this, 1);
        this.f3573u = context.getString(R$string.coui_slide_delete);
        pVar.invalidateRoot();
        w wVar = new w(this, i13);
        this.f3574u0 = wVar;
        lVar.E = new c();
        lVar.i();
        lVar.D = new c();
        lVar.i();
        lVar.l(8388659);
        this.f3553f = new com.coui.appcompat.animation.b(2);
        this.f3555g = new com.coui.appcompat.animation.b(1);
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr, i9, R$style.Widget_COUI_EditText_HintAnim_Line);
        this.f3576w = typedArrayObtainStyledAttributes2.getBoolean(R$styleable.COUIEditText_couiHintEnabled, false);
        setTopHint(typedArrayObtainStyledAttributes2.getText(R$styleable.COUIEditText_android_hint));
        if (this.f3576w) {
            this.Q = typedArrayObtainStyledAttributes2.getBoolean(R$styleable.COUIEditText_couiHintAnimationEnabled, true);
        }
        this.f3558h0 = typedArrayObtainStyledAttributes2.getDimensionPixelOffset(R$styleable.COUIEditText_rectModePaddingTop, 0);
        float dimension = typedArrayObtainStyledAttributes2.getDimension(R$styleable.COUIEditText_cornerRadius, 0.0f);
        this.B = dimension;
        this.C = dimension;
        this.D = dimension;
        this.E = dimension;
        this.M = typedArrayObtainStyledAttributes2.getColor(R$styleable.COUIEditText_couiStrokeColor, e.w(context, R$attr.couiColorPrimary, 0));
        this.F = typedArrayObtainStyledAttributes2.getDimensionPixelSize(R$styleable.COUIEditText_couiStrokeWidth, 0);
        this.G = typedArrayObtainStyledAttributes2.getDimensionPixelSize(R$styleable.COUIEditText_couiFocusStrokeWidth, this.G);
        context.getResources().getDimensionPixelOffset(R$dimen.coui_textinput_line_padding);
        if (this.f3576w) {
            this.f3578z = context.getResources().getDimensionPixelOffset(R$dimen.coui_textinput_label_cutout_padding);
            this.f3560i0 = context.getResources().getDimensionPixelOffset(R$dimen.coui_textinput_line_padding_top);
            this.f3562j0 = context.getResources().getDimensionPixelOffset(R$dimen.coui_textinput_line_padding_middle);
        }
        int i14 = typedArrayObtainStyledAttributes2.getInt(R$styleable.COUIEditText_couiBackgroundMode, 0);
        setBoxBackgroundMode(i14);
        if (this.A != 0) {
            setBackgroundDrawable(null);
        }
        int i15 = R$styleable.COUIEditText_android_textColorHint;
        if (typedArrayObtainStyledAttributes2.hasValue(i15)) {
            ColorStateList colorStateList = typedArrayObtainStyledAttributes2.getColorStateList(i15);
            this.J = colorStateList;
            this.K = colorStateList;
        }
        this.L = typedArrayObtainStyledAttributes2.getColor(R$styleable.COUIEditText_couiDefaultStrokeColor, 0);
        this.N = typedArrayObtainStyledAttributes2.getColor(R$styleable.COUIEditText_couiDisabledStrokeColor, 0);
        String string = typedArrayObtainStyledAttributes2.getString(R$styleable.COUIEditText_couiEditTextNoEllipsisText);
        this.f3566o0 = string;
        setText(string);
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes2.getDimensionPixelSize(R$styleable.COUIEditText_collapsedTextSize, 0);
        ColorStateList colorStateList2 = typedArrayObtainStyledAttributes2.getColorStateList(R$styleable.COUIEditText_collapsedTextColor);
        lVar.f88n = colorStateList2;
        float f3 = dimensionPixelSize2;
        lVar.f86l = f3;
        lVar.i();
        this.K = lVar.f88n;
        h(false, false);
        l lVar2 = wVar.f116b;
        lVar2.f88n = colorStateList2;
        lVar2.f86l = f3;
        lVar2.i();
        if (i14 == 2) {
            Typeface.create("sans-serif-medium", 0);
            v2.a.a(lVar.f79e);
            v2.a.a(lVar.f80f);
            lVar.i();
        }
        typedArrayObtainStyledAttributes2.recycle();
        this.d0 = new Paint();
        TextPaint textPaint = new TextPaint();
        this.f3552e0 = textPaint;
        textPaint.setTextSize(getTextSize());
        Paint paint = new Paint();
        this.f3549b0 = paint;
        paint.setColor(this.L);
        Paint paint2 = new Paint();
        this.f3550c0 = paint2;
        paint2.setColor(this.N);
        Paint paint3 = new Paint();
        this.f3548a0 = paint3;
        paint3.setColor(this.M);
        e();
        float textSize = getTextSize();
        if (lVar.f85k != textSize) {
            lVar.f85k = textSize;
            lVar.i();
        }
        int gravity = getGravity();
        lVar.l((gravity & (-113)) | 48);
        if (lVar.f83i != gravity) {
            lVar.f83i = gravity;
            lVar.i();
        }
        if (this.J == null) {
            this.J = getHintTextColors();
        }
        boolean zEquals = Locale.getDefault().getLanguage().equals("my");
        if (!zEquals) {
            setHint(this.f3576w ? null : "");
        }
        if (TextUtils.isEmpty(this.x) && !zEquals) {
            setTopHint(getHint());
            setHint(this.f3576w ? null : "");
        }
        h(false, true);
        if (this.f3576w) {
            i();
        }
        int i16 = this.O;
        int i17 = this.G;
        int i18 = this.A;
        float[] cornerRadiiAsArray = getCornerRadiiAsArray();
        wVar.c = getTextColors();
        wVar.d = getHighlightColor();
        wVar.f117e = i16;
        wVar.f118f = i17;
        if (i18 == 2) {
            Typeface.create("sans-serif-medium", 0);
            v2.a.a(lVar2.f79e);
            v2.a.a(lVar2.f80f);
            lVar2.i();
        }
        float f10 = lVar.f85k;
        if (lVar2.f85k != f10) {
            lVar2.f85k = f10;
            lVar2.i();
        }
        lVar2.l(lVar.f84j);
        int i19 = lVar.f83i;
        if (lVar2.f83i != i19) {
            lVar2.f83i = i19;
            lVar2.i();
        }
        m mVar = new m();
        wVar.f119g = mVar;
        mVar.setCornerRadii(cornerRadiiAsArray);
        wVar.f121i = new Paint();
        wVar.f122j = new Paint();
        float dimension2 = getResources().getDimension(R$dimen.coui_edit_text_shake_amplitude);
        com.coui.appcompat.animation.b bVar = new com.coui.appcompat.animation.b(0);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(bVar);
        valueAnimatorOfFloat.setDuration(217L);
        valueAnimatorOfFloat.addUpdateListener(new t(wVar, i11));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, dimension2);
        valueAnimatorOfFloat2.setInterpolator(new v());
        valueAnimatorOfFloat2.setDuration(450L);
        valueAnimatorOfFloat2.addUpdateListener(new t(wVar, i12));
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 0.3f);
        valueAnimatorOfFloat3.setInterpolator(bVar);
        valueAnimatorOfFloat3.setDuration(133L);
        valueAnimatorOfFloat3.setStartDelay(80L);
        valueAnimatorOfFloat3.addUpdateListener(new t(wVar, i10));
        AnimatorSet animatorSet = new AnimatorSet();
        wVar.f123k = animatorSet;
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2, valueAnimatorOfFloat3);
        wVar.f123k.addListener(new u(wVar, i11));
        addTextChangedListener(new h(wVar, i10));
        lVar2.r(lVar.f95u);
        ColorStateList colorStateList3 = lVar.f88n;
        wVar.f120h = lVar.f87m;
        lVar2.k(colorStateList3);
        lVar2.n(wVar.f120h);
    }
}
