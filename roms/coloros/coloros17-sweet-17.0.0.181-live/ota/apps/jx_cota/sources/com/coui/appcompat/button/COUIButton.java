package com.coui.appcompat.button;

import android.R;
import android.animation.ArgbEvaluator;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import androidx.appcompat.R$attr;
import androidx.appcompat.widget.AppCompatButton;
import b4.p;
import b4.q;
import b4.t;
import com.oplus.graphics.OplusOutlineAdapter;
import com.oplus.view.material.OplusMaterialCornerParams;
import com.support.appcompat.R$color;
import com.support.appcompat.R$dimen;
import com.support.appcompat.R$styleable;
import h4.g;
import h4.h;
import h5.a;
import i0.o0;
import java.util.ArrayList;
import java.util.WeakHashMap;
import ka.i;
import l5.b;
import l5.c;
import l5.d;
import u3.e;
import u3.f;
import u3.j;
import u3.k;
import u3.l;

/* JADX INFO: loaded from: classes.dex */
public class COUIButton extends AppCompatButton implements l {
    public static final /* synthetic */ int T = 0;
    public float A;
    public final float B;
    public int C;
    public final int D;
    public final int E;
    public int F;
    public int G;
    public final Rect H;
    public final RectF I;
    public final RectF J;
    public boolean K;
    public final boolean L;
    public String M;
    public String N;
    public final int O;
    public boolean P;
    public OplusOutlineAdapter Q;
    public final Rect R;
    public final float S;
    public final p d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f3026e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Path f3027f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Path f3028g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f3029h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final c f3030i;
    public final l5.a j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final d f3031k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final b f3032l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public k5.d f3033m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f3034n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f3035o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f3036p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f3037q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f3038r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f3039s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f3040t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f3041u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f3042v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Paint f3043w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f3044x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f3045y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public float f3046z;

    public COUIButton(Context context) {
        this(context, null);
    }

    public static void a(COUIButton cOUIButton, CharSequence charSequence, TextView.BufferType bufferType) {
        String string = charSequence.toString();
        cOUIButton.getPaddingStart();
        cOUIButton.getPaddingRight();
        int paddingStart = (cOUIButton.F - cOUIButton.getPaddingStart()) - cOUIButton.getPaddingRight();
        cOUIButton.getPaddingBottom();
        cOUIButton.getPaddingTop();
        Context context = cOUIButton.getContext();
        String str = cOUIButton.N;
        int currentTextColor = cOUIButton.getCurrentTextColor();
        TextPaint paint = cOUIButton.getPaint();
        WeakHashMap weakHashMap = o0.f6329a;
        boolean z10 = cOUIButton.getLayoutDirection() == 1;
        g gVar = new g();
        gVar.f6195a = string;
        gVar.f6196b = str;
        gVar.f6201h = z10;
        TextPaint textPaint = new TextPaint(paint);
        gVar.f6197c = textPaint;
        float f2 = context.getResources().getConfiguration().fontScale;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R$dimen.coui_btn_desc_text_size);
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R$dimen.coui_btn_desc_sub_text_size);
        int iC = (int) q5.a.c(dimensionPixelSize, f2, 2);
        int iC2 = (int) q5.a.c(dimensionPixelSize2, f2, 2);
        textPaint.setTextSize(iC);
        textPaint.setColor(currentTextColor);
        TextPaint textPaint2 = new TextPaint(textPaint);
        gVar.d = textPaint2;
        textPaint2.setTextSize(iC2);
        gVar.d.setColor(currentTextColor);
        gVar.f6199f = (int) gVar.d.measureText(gVar.f6196b);
        gVar.f6198e = (int) textPaint.measureText(gVar.f6195a);
        gVar.f6200g = context.getResources().getDimensionPixelSize(R$dimen.coui_btn_desc_top_margin);
        if (gVar.f6199f > paddingStart) {
            String strA = g.a(gVar.f6196b, paddingStart, gVar.d);
            gVar.f6196b = strA;
            gVar.f6199f = (int) gVar.d.measureText(strA);
        }
        if (gVar.f6198e > paddingStart) {
            String strA2 = g.a(gVar.f6195a, paddingStart, textPaint);
            gVar.f6195a = strA2;
            gVar.f6198e = (int) textPaint.measureText(strA2);
        }
        SpannableString spannableString = new SpannableString("  ");
        spannableString.setSpan(gVar, spannableString.length() - 1, spannableString.length(), 33);
        super.setText(spannableString, bufferType);
    }

    private int getAnimatorColor() {
        if (!isEnabled()) {
            return this.f3045y;
        }
        l5.a aVar = this.j;
        return a0.d.c(a0.d.c(aVar.f6954e.f6995c, a0.d.c(aVar.d.f6995c, aVar.f6953c.f6995c)), this.f3044x);
    }

    private h4.b getButtonTypeFromStyle() {
        h4.b bVar = h4.b.d;
        int i7 = this.E;
        if (i7 <= 0) {
            return bVar;
        }
        if (i7 == 1) {
            return h4.b.f6186a;
        }
        if (i7 != 2) {
            return i7 != 3 ? bVar : h4.b.f6188c;
        }
        return h4.b.f6187b;
    }

    private void setSpotLightEffectAttrs(boolean z10) {
        k5.d dVar;
        if (this.f3033m != null) {
            int width = getWidth();
            int height = getHeight();
            if (this.f3037q && (dVar = this.f3033m) != null) {
                dVar.setBounds(0, 0, width, height);
            }
            if (z10) {
                this.f3033m.e(getContext(), k5.b.f6544a);
            } else {
                this.f3033m.e(getContext(), k5.b.f6545b);
            }
        }
    }

    public final void b() {
        int i7 = this.f3034n;
        boolean z10 = false;
        if (i7 == 0) {
            this.f3038r = false;
        } else if (i7 != 1) {
            if (this.f3035o && getButtonTypeFromStyle() != h4.b.d) {
                z10 = true;
            }
            this.f3038r = z10;
        } else {
            this.f3038r = true;
        }
        boolean z11 = this.f3038r;
        this.f3037q = z11;
        if (z11 && this.f3033m == null) {
            k5.d dVar = new k5.d();
            this.f3033m = dVar;
            dVar.setCallback(this);
        }
        if (this.f3038r) {
            c(isEnabled());
        }
    }

    public final void c(boolean z10) {
        if (this.D == 0 || getWidth() == 0 || getHeight() == 0) {
            return;
        }
        int iOrdinal = getButtonTypeFromStyle().ordinal();
        if (iOrdinal == 0) {
            d(z10);
        } else if (iOrdinal == 1) {
            e(z10);
        } else {
            if (iOrdinal != 2) {
                return;
            }
            f(z10);
        }
    }

    public final void d(boolean z10) {
        t4.a aVar;
        boolean z11 = e.f9587a;
        if (k.c()) {
            if (!this.f3039s) {
                t4.b bVar = z10 ? t4.b.f9375a : t4.b.f9376b;
                t4.a aVar2 = t4.c.f9378a;
                Context context = getContext();
                i.d(context, "getContext(...)");
                int iOrdinal = bVar.ordinal();
                if (iOrdinal == 0) {
                    aVar = t4.c.f9378a;
                } else if (iOrdinal == 1) {
                    aVar = x1.d.v(context) ? t4.c.f9382f : t4.c.f9379b;
                } else if (iOrdinal == 2) {
                    aVar = x1.d.v(context) ? t4.c.f9383g : t4.c.f9380c;
                } else if (iOrdinal == 3) {
                    aVar = x1.d.v(context) ? t4.c.f9384h : t4.c.d;
                } else {
                    if (iOrdinal != 4) {
                        throw new a1.c();
                    }
                    aVar = x1.d.v(context) ? t4.c.f9385i : t4.c.f9381e;
                }
                i.e(aVar, com.heytap.mcssdk.constant.b.D);
                if (k.c()) {
                    ArgbEvaluator argbEvaluator = u3.d.f9576a;
                    k.h(this, aVar);
                } else if (e.f9587a) {
                    Log.w("COUIMaterialEffect", "Material version check failed!");
                }
            }
            if (this.f3036p && !this.f3039s) {
                e.b(this, new OplusMaterialCornerParams(getHeight() / 2.0f, 1.0f));
                e.d(this, z10 ? j.d : j.f9615e);
            }
            setSpotLightEffectAttrs(true);
        }
    }

    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        if (isEnabled() && motionEvent.getActionMasked() == 9) {
            this.j.f7001a.j(R.attr.state_hovered, true);
        }
        if (motionEvent.getActionMasked() == 10) {
            this.j.f7001a.j(R.attr.state_hovered, false);
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        this.d.m(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        b5.b.a(this.f3027f, this.I, getDrawableRadius());
        super.draw(canvas);
        if (!this.f3037q || this.f3033m == null) {
            return;
        }
        canvas.translate(getScrollX(), getScrollY());
        this.f3033m.draw(canvas);
        canvas.translate(-getScrollX(), -getScrollY());
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        l5.a aVar = this.j;
        if (aVar != null) {
            aVar.setState(getDrawableState());
        }
        d dVar = this.f3031k;
        if (dVar != null) {
            dVar.setState(getDrawableState());
        }
    }

    public final void e(boolean z10) {
        boolean z11 = e.f9587a;
        if (k.c()) {
            if (!this.f3039s) {
                e.c(this, u3.c.f9574c);
            }
            if (this.f3036p && !this.f3039s) {
                e.b(this, new OplusMaterialCornerParams(getHeight() / 2.0f, 1.0f));
                e.d(this, z10 ? j.f9616f : j.f9617g);
            }
            setSpotLightEffectAttrs(false);
        }
    }

    public final void f(boolean z10) {
        boolean z11 = e.f9587a;
        if (k.c()) {
            if (!this.f3039s) {
                e.c(this, u3.c.d);
            }
            if (this.f3036p && !this.f3039s) {
                e.b(this, new OplusMaterialCornerParams(getHeight() / 2.0f, 1.0f));
                e.d(this, z10 ? j.f9616f : j.f9617g);
            }
            setSpotLightEffectAttrs(false);
        }
    }

    public final float g(RectF rectF) {
        if (this.f3046z < 0.0f && j()) {
            return rectF.height() / 2.0f;
        }
        float f2 = this.f3046z;
        return f2 < 0.0f ? (rectF.height() / 2.0f) - this.B : f2;
    }

    public String getDescText() {
        return this.N;
    }

    public int getDrawableColor() {
        return this.f3044x;
    }

    public float getDrawableRadius() {
        float f2 = this.f3046z;
        Rect rect = this.H;
        if (f2 < 0.0f && j()) {
            return rect.height() / 2.0f;
        }
        float f10 = this.f3046z;
        return f10 < 0.0f ? (rect.height() / 2.0f) - this.B : f10;
    }

    public int getMeasureMaxHeight() {
        return this.G;
    }

    public int getMeasureMaxWidth() {
        return this.F;
    }

    public int getRoundType() {
        return this.f3042v;
    }

    @Override // android.view.View
    public int getSolidColor() {
        return (this.f3040t && this.f3041u == 1) ? getAnimatorColor() : super.getSolidColor();
    }

    public float getStrokeWidth() {
        return this.A;
    }

    @Override // android.widget.TextView
    public CharSequence getText() {
        return h() ? this.M : super.getText();
    }

    public final boolean h() {
        return (!this.L || TextUtils.isEmpty(this.M) || TextUtils.isEmpty(this.N)) ? false : true;
    }

    public final void i(h4.c cVar, h hVar) {
        this.f3034n = cVar.f6192a;
        if (this.f3039s) {
            boolean zV = x1.d.v(getContext());
            if (hVar != null) {
                a aVar = this.f3026e;
                h5.d dVar = aVar.f6208b;
                if (dVar != null) {
                    dVar.d = true;
                    dVar.f6228g = true;
                }
                aVar.invalidateSelf();
                h5.d dVar2 = aVar.f6208b;
                if (dVar2 != null) {
                    dVar2.f6225c = true;
                    dVar2.f6227f = true;
                }
                aVar.invalidateSelf();
                aVar.d(h5.b.f6210a);
                aVar.l(h5.c.f6213a);
                aVar.h(hVar.f6203b);
                aVar.i();
                aVar.j(hVar.f6204c);
                aVar.e(hVar.d, hVar.f6205e);
                aVar.f(hVar.f6206f);
                aVar.g(zV);
                aVar.c();
                aVar.m(2.0f);
                aVar.k(hVar.f6202a);
            }
            b();
        }
    }

    @Override // android.widget.TextView, android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        super.invalidateDrawable(drawable);
        invalidate();
    }

    public final boolean j() {
        return ra.i.b() == 1 && this.f3042v == 0;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        k5.d dVar;
        super.onAttachedToWindow();
        f.a(this);
        if (this.f3038r && this.f3039s) {
            this.f3026e.setCallback(this);
        }
        if (!this.f3037q || this.f3033m == null) {
            return;
        }
        int width = getWidth();
        int height = getHeight();
        if (this.f3037q && (dVar = this.f3033m) != null) {
            dVar.setBounds(0, 0, width, height);
        }
        this.f3033m.setCallback(this);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.f3038r) {
            c(isEnabled());
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        k5.d dVar;
        super.onDetachedFromWindow();
        f.f(this);
        p pVar = this.d;
        ArrayList arrayList = pVar.f10751a;
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            b4.f fVar = (b4.f) obj;
            if (fVar != null) {
                fVar.e(false);
            }
        }
        q qVar = pVar.f2596i;
        qVar.b();
        qVar.f2601b = 0.0f;
        qVar.f2602c = 0.0f;
        qVar.d = -1;
        pVar.f2595h.d();
        View view = pVar.j;
        if (view != null) {
            view.setScaleX(1.0f);
            pVar.j.setScaleY(1.0f);
            pVar.j.setTranslationX(0.0f);
            pVar.j.setTranslationY(0.0f);
        }
        if (p.f2594n) {
            Log.d("TouchMotionAnimator", "reset: animator state reset");
        }
        if (this.f3038r && this.f3039s) {
            this.f3026e.setCallback(null);
        }
        if (!this.f3037q || (dVar = this.f3033m) == null) {
            return;
        }
        dVar.setCallback(null);
        this.f3033m.a();
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        if (!this.f3038r || this.f3039s) {
            if (this.f3040t) {
                int iSave = canvas.save();
                canvas.translate(getScrollX(), getScrollY());
                Paint paint = this.f3043w;
                paint.setStyle(Paint.Style.FILL);
                paint.setAntiAlias(true);
                if (this.f3041u == 1) {
                    paint.setColor(isEnabled() ? this.f3044x : this.f3045y);
                } else {
                    paint.setColor(0);
                }
                int i7 = this.f3042v;
                RectF rectF = this.J;
                float f2 = this.B;
                if (i7 == 1) {
                    float drawableRadius = getDrawableRadius();
                    canvas.drawRoundRect(this.I, drawableRadius, drawableRadius, paint);
                    if (this.f3041u != 1) {
                        float fG = (g(rectF) + f2) - this.A;
                        paint.setColor(isEnabled() ? this.C : this.f3045y);
                        paint.setStrokeWidth(this.A);
                        paint.setStyle(Paint.Style.STROKE);
                        canvas.drawRoundRect(rectF, fG, fG, paint);
                    }
                } else if (ra.i.b() == 1) {
                    canvas.drawRect(this.H, paint);
                    if (this.f3041u == 0) {
                        canvas.save();
                        Path path = this.f3028g;
                        b5.b.c(path, rectF, g(rectF), this.S, true, true);
                        canvas.clipOutPath(path);
                        canvas.drawColor(isEnabled() ? this.C : this.f3045y);
                        canvas.restore();
                    }
                } else {
                    canvas.drawPath(this.f3027f, paint);
                    if (this.f3041u != 1) {
                        paint.setColor(isEnabled() ? this.C : this.f3045y);
                        paint.setStrokeWidth(this.A);
                        paint.setStyle(Paint.Style.STROKE);
                        y8.c cVar = b5.a.f2621a;
                        float fG2 = (g(rectF) + f2) - this.A;
                        Path path2 = (Path) cVar.f10811b;
                        b5.b.a(path2, rectF, fG2);
                        canvas.drawPath(path2, paint);
                    }
                }
                canvas.restoreToCount(iSave);
            }
            if (!this.f3039s) {
                int iSave2 = canvas.save();
                canvas.translate(getScrollX(), getScrollY());
                this.j.draw(canvas);
                this.f3031k.draw(canvas);
                canvas.restoreToCount(iSave2);
            }
        }
        super.onDraw(canvas);
        if (this.f3038r && this.f3039s) {
            this.f3026e.draw(canvas);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z10, int i7, Rect rect) {
        super.onFocusChanged(z10, i7, rect);
        if (z10) {
            this.f3031k.f7001a.j(R.attr.state_focused, true);
            this.j.f7001a.j(R.attr.state_focused, true);
        } else {
            this.f3031k.f7001a.j(R.attr.state_focused, false);
            this.j.f7001a.j(R.attr.state_focused, false);
        }
        ViewParent parent = getParent();
        if (this.f3041u == 1 && (parent instanceof ViewGroup) && !((ViewGroup) parent).getClipChildren()) {
            w4.a.e("COUIButton", "Button parent view should set clip children false to make drawing focused stroke effect works.");
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView, android.view.View
    public final void onLayout(boolean z10, int i7, int i10, int i11, int i12) {
        super.onLayout(z10, i7, i10, i11, i12);
        int width = getWidth();
        Rect rect = this.H;
        rect.right = width;
        rect.bottom = getHeight();
        this.I.set(rect);
        boolean zJ = j();
        RectF rectF = this.J;
        if (zJ) {
            float f2 = rect.top;
            float f10 = this.A;
            rectF.top = f2 + f10;
            rectF.left = rect.left + f10;
            rectF.right = rect.right - f10;
            rectF.bottom = rect.bottom - f10;
            return;
        }
        float f11 = rect.top;
        float f12 = this.A;
        rectF.top = (f12 / 2.0f) + f11;
        rectF.left = (f12 / 2.0f) + rect.left;
        rectF.right = rect.right - (f12 / 2.0f);
        rectF.bottom = rect.bottom - (f12 / 2.0f);
    }

    @Override // u3.l
    public final void onMaterialStateChange(int i7, boolean z10) {
        if (i7 == 1) {
            this.f3036p = z10;
        } else if (i7 == 2) {
            this.f3035o = z10;
        }
        b();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0032  */
    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i7, int i10) {
        int iMakeMeasureSpec;
        this.F = View.MeasureSpec.getSize(i7);
        this.G = View.MeasureSpec.getSize(i10);
        View.MeasureSpec.getMode(i10);
        int mode = View.MeasureSpec.getMode(i7);
        if (!this.P || mode == 0 || getLayoutParams() == null) {
            iMakeMeasureSpec = 0;
        } else {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            int i11 = this.F;
            int i12 = this.O;
            if (i11 > i12) {
                layoutParams.width = i12;
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i12, 1073741824);
            } else {
                iMakeMeasureSpec = 0;
            }
        }
        if (iMakeMeasureSpec != 0) {
            i7 = iMakeMeasureSpec;
        }
        super.onMeasure(i7, i10);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i7, int i10, int i11, int i12) {
        k5.d dVar;
        super.onSizeChanged(i7, i10, i11, i12);
        if (h()) {
            setText(this.M);
        }
        this.d.n(i7, i10);
        if (this.f3038r && this.f3039s) {
            float height = getHeight() / 2.0f;
            a aVar = this.f3026e;
            aVar.a(height);
            aVar.setBounds(0, 0, i7, i10);
        }
        if (this.f3038r) {
            if (this.f3037q && (dVar = this.f3033m) != null) {
                dVar.setBounds(0, 0, i7, i10);
            }
            if (i7 <= 0 || i10 <= 0) {
                return;
            }
            c(isEnabled());
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        k5.d dVar;
        if (this.f3037q && (dVar = this.f3033m) != null) {
            dVar.b(motionEvent);
        }
        if (isEnabled() && this.f3040t) {
            int action = motionEvent.getAction();
            if (action == 0) {
                if (this.K) {
                    performHapticFeedback(302);
                }
                this.j.f();
                this.f3030i.e(true);
            } else if (action == 1 || action == 3) {
                if (this.K) {
                    performHapticFeedback(302);
                }
                this.j.e();
                this.f3030i.e(false);
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setAnimEnable(boolean z10) {
        this.f3040t = z10;
    }

    public void setAnimType(int i7) {
        this.f3041u = i7;
        if (i7 == 1 || i7 == 0) {
            l5.a aVar = this.j;
            aVar.f7001a.f6990f = true;
            aVar.f6960l = 0;
            this.f3031k.f7001a.f6990f = true;
            this.f3032l.f6968a.f6990f = false;
        } else if (i7 == 2) {
            l5.a aVar2 = this.j;
            aVar2.f7001a.f6990f = true;
            aVar2.f6960l = 1;
            d dVar = this.f3031k;
            dVar.f7001a.f6990f = false;
            dVar.d.a(0.0f, false);
            this.f3032l.f6968a.f6990f = false;
        }
        b5.b.a(this.f3027f, this.I, getDrawableRadius());
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        c cVar = this.f3030i;
        if (cVar == null) {
            super.setBackground(drawable);
        } else if (drawable == null) {
            cVar.f(new ColorDrawable(0));
        } else {
            cVar.f(drawable);
        }
    }

    public void setDescText(String str) {
        this.N = str;
        if (h()) {
            setText(getText());
        }
    }

    public void setDisabledColor(int i7) {
        this.f3045y = i7;
    }

    public void setDrawableColor(int i7) {
        this.f3044x = i7;
    }

    public void setDrawableRadius(int i7) {
        this.f3046z = i7;
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z10) {
        if (z10 != isEnabled() && h()) {
            setText(this.M);
        }
        if (this.f3038r) {
            c(z10);
        }
        p pVar = this.d;
        if (pVar != null) {
            pVar.r(z10);
            pVar.p(z10);
            pVar.q(z10);
        }
        if (this.f3037q) {
            this.f3033m.c(z10);
        }
        super.setEnabled(z10);
    }

    public void setIsDrawableMaterialEffect(boolean z10) {
        this.f3039s = z10;
    }

    public void setIsNeedVibrate(boolean z10) {
        this.K = z10;
    }

    public void setLimitHeight(boolean z10) {
    }

    public void setMaxBrightness(int i7) {
    }

    @Override // android.widget.TextView
    public void setMinHeight(int i7) {
        int dimensionPixelSize;
        if (h() && i7 < (dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.coui_btn_large_height_min))) {
            i7 = dimensionPixelSize;
        }
        super.setMinHeight(i7);
    }

    public void setNeedLimitMaxWidth(boolean z10) {
        this.P = z10;
    }

    public void setOnSizeChangeListener(i4.a aVar) {
    }

    public void setOnTextChangeListener(i4.b bVar) {
    }

    public void setRoundType(int i7) {
        if (i7 != 0 && i7 != 1) {
            throw new IllegalArgumentException(okio.a.f(i7, "Invalid roundType"));
        }
        if (this.f3042v != i7) {
            this.f3042v = i7;
            invalidate();
        }
    }

    public void setScaleEnable(boolean z10) {
        this.f3029h = z10;
        c cVar = this.f3030i;
        if (cVar != null) {
            if (z10) {
                cVar.c(this);
                return;
            }
            cVar.f6977b = false;
            y4.a aVar = cVar.f6978c;
            if (aVar != null) {
                aVar.d = null;
            }
        }
    }

    public void setStrokeColor(int i7) {
        this.C = i7;
    }

    public void setStrokeWidth(float f2) {
        this.A = f2;
    }

    @Override // android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        if (!this.L || TextUtils.isEmpty(charSequence) || TextUtils.isEmpty(this.N)) {
            super.setText(charSequence, bufferType);
        } else {
            post(new androidx.emoji2.text.j(this, charSequence, bufferType, 4));
        }
        this.M = charSequence == null ? null : charSequence.toString();
    }

    public void setUseMaterialEffectAttr(h4.c cVar) {
        i(cVar, null);
    }

    public COUIButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.buttonStyle);
    }

    public COUIButton(Context context, AttributeSet attributeSet, int i7) {
        int iD;
        boolean z10;
        super(context, attributeSet, i7);
        this.f3026e = new a();
        Path path = new Path();
        this.f3027f = path;
        this.f3028g = new Path();
        this.f3029h = true;
        this.f3034n = -1;
        this.f3035o = false;
        this.f3036p = false;
        this.f3037q = false;
        this.f3038r = false;
        this.f3039s = false;
        this.f3043w = new Paint(1);
        this.f3046z = 21.0f;
        this.E = 0;
        this.H = new Rect();
        this.I = new RectF();
        this.J = new RectF();
        this.P = false;
        this.R = new Rect();
        if (attributeSet != null && attributeSet.getStyleAttribute() != 0) {
            this.D = attributeSet.getStyleAttribute();
        } else {
            this.D = i7;
        }
        setForceDarkAllowed(false);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIButton, i7, 0);
        this.f3040t = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIButton_animEnable, false);
        this.f3041u = typedArrayObtainStyledAttributes.getInteger(R$styleable.COUIButton_animType, 1);
        this.f3042v = typedArrayObtainStyledAttributes.getInteger(R$styleable.COUIButton_couiRoundType, 0);
        this.K = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIButton_needVibrate, true);
        this.f3029h = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIButton_scaleEnable, this.f3029h);
        this.E = typedArrayObtainStyledAttributes.getInteger(R$styleable.COUIButton_buttonType, 0);
        int iOrdinal = getButtonTypeFromStyle().ordinal();
        if (iOrdinal == 0) {
            iD = x1.j.d(context, com.support.appcompat.R$attr.couiColorLabelTheme);
        } else if (iOrdinal != 1) {
            iD = iOrdinal != 2 ? 0 : x1.j.d(context, R$color.coui_button_translate_color_lightOS);
        } else {
            iD = x1.j.d(context, com.support.appcompat.R$attr.couiColorContainer8);
        }
        this.f3034n = typedArrayObtainStyledAttributes.getInteger(R$styleable.COUIButton_useMaterialEffect, -1);
        this.f3039s = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIButton_drawableMaterialEffect, false);
        if (this.f3040t) {
            typedArrayObtainStyledAttributes.getFloat(R$styleable.COUIButton_brightness, 0.8f);
            this.f3046z = typedArrayObtainStyledAttributes.getDimension(R$styleable.COUIButton_drawableRadius, -1.0f);
            Context context2 = getContext();
            int i10 = com.support.appcompat.R$attr.couiColorDisable;
            TypedArray typedArrayObtainStyledAttributes2 = context2.getTheme().obtainStyledAttributes(new int[]{i10});
            int resourceId = typedArrayObtainStyledAttributes2.getResourceId(0, 0);
            typedArrayObtainStyledAttributes2.recycle();
            int i11 = R$styleable.COUIButton_disabledColor;
            int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(i11, 0);
            if (resourceId != 0 && resourceId == resourceId2) {
                this.f3045y = x1.j.d(getContext(), i10);
            } else {
                this.f3045y = typedArrayObtainStyledAttributes.getColor(i11, 0);
            }
            this.f3044x = iD == 0 ? typedArrayObtainStyledAttributes.getColor(R$styleable.COUIButton_drawableColor, 0) : iD;
            this.C = typedArrayObtainStyledAttributes.getColor(R$styleable.COUIButton_strokeColor, 0);
            typedArrayObtainStyledAttributes.getInteger(R$styleable.COUIButton_pressColor, 0);
            z10 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIButton_closeLimitTextSize, false);
            if (this.f3041u == 1) {
                setBackgroundDrawable(null);
            }
        } else {
            z10 = false;
        }
        this.A = typedArrayObtainStyledAttributes.getDimension(R$styleable.COUIButton_strokeWidth, context.getResources().getDimension(R$dimen.coui_bordless_btn_stroke_width));
        this.O = getResources().getDimensionPixelSize(R$dimen.coui_single_larger_btn_width);
        boolean z11 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIButton_isDescType, false);
        this.L = z11;
        if (z11 && !TextUtils.isEmpty(getText())) {
            this.N = typedArrayObtainStyledAttributes.getString(R$styleable.COUIButton_descText);
            this.M = getText().toString();
            if (h()) {
                boolean z12 = this.L;
                String str = this.N;
                if (z12 && !TextUtils.isEmpty(getText()) && !TextUtils.isEmpty(str)) {
                    this.L = true;
                    this.N = str;
                    int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.coui_btn_desc_padding_horizontal);
                    int dimensionPixelSize2 = getResources().getDimensionPixelSize(R$dimen.coui_btn_desc_padding_vertical);
                    setPaddingRelative(dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize, dimensionPixelSize2);
                    setGravity(17);
                    float f2 = getResources().getConfiguration().fontScale;
                    float dimensionPixelSize3 = getResources().getDimensionPixelSize(R$dimen.coui_btn_desc_height_min);
                    int i12 = (int) (f2 < 1.15f ? dimensionPixelSize3 * 1.0f : dimensionPixelSize3 * 1.15f);
                    setMinHeight(i12);
                    setMinimumHeight(i12);
                    setMinWidth(0);
                    setMinimumWidth(0);
                    requestLayout();
                    setText(getText());
                }
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        this.B = getResources().getDimension(R$dimen.coui_button_radius_offset);
        if (!z10) {
            q5.a.b(this, 4);
        }
        context.getResources().getDimension(R$dimen.default_focus_stroke_radius);
        Drawable background = getBackground();
        l5.a aVar = new l5.a(context, 0);
        this.j = aVar;
        aVar.f6964p = path;
        aVar.setCallback(this);
        d dVar = new d(context);
        this.f3031k = dVar;
        dVar.f6982f = path;
        dVar.setCallback(this);
        b bVar = new b(context);
        this.f3032l = bVar;
        bVar.f6974h = 1;
        bVar.setRadius(-1);
        this.f3032l.j = path;
        this.f3030i = new c(new Drawable[]{background == null ? new ColorDrawable(0) : background, this.f3032l});
        setScaleEnable(false);
        super.setBackground(this.f3030i);
        setAnimType(this.f3041u);
        if (j()) {
            setOutlineProvider(new h4.a(this));
            setClipToOutline(true);
            v5.f.a(this);
            this.S = x1.j.g(getContext(), com.support.appcompat.R$attr.couiRoundCornerXXLWeight);
        }
        p pVar = new p(context);
        this.d = pVar;
        pVar.p(isEnabled());
        pVar.r(isEnabled());
        pVar.q(isEnabled());
        pVar.a(new t(1, this));
    }
}
