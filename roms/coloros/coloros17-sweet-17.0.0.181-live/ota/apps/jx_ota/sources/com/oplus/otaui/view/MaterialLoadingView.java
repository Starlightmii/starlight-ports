package com.oplus.otaui.view;

import android.content.Context;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.view.b;
import com.coui.appcompat.e;
import com.coui.appcompat.g;
import com.coui.appcompat.j;
import com.coui.appcompat.k;
import com.coui.appcompat.progressbar.COUICompProgressIndicator;
import com.coui.appcompat.shadowedge.IShadowEdgeEffect$EdgeStyle;
import com.coui.appcompat.shadowedge.IShadowEdgeEffect$ShadowStyle;
import com.oplus.ota.R;
import com.oplus.view.material.OplusMaterialCornerParams;
import n8.h;
import o2.a;
import u4.d;

/* JADX INFO: loaded from: classes2.dex */
public class MaterialLoadingView extends FrameLayout implements k {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final /* synthetic */ int f8305s = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f8306a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f8307b;
    public int c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f8308e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f8309f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f8310g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f8311h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Path f8312i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final RectF f8313j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f8314p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final float f8315r;

    public MaterialLoadingView(Context context) {
        this(context, null);
    }

    public static boolean c() {
        return (d() && g.f3615q) ? false : true;
    }

    public static boolean d() {
        boolean z10 = e.f3513a;
        if (j.e()) {
            return true;
        }
        return g.f();
    }

    private int getFallbackCornerRadiusDp() {
        return this.c == 0 ? 20 : 24;
    }

    public final void a() {
        if (this.c != 0 && !c()) {
            this.f8307b = true;
            if (this.c == 1) {
                g(true);
                f(true);
            }
            e();
            invalidate();
            return;
        }
        this.f8307b = false;
        this.d = false;
        if (d()) {
            g(false);
            f(false);
        }
        e();
        invalidate();
    }

    public final void b() {
        if (d()) {
            e.e(this, (!this.d || this.c == 0 || this.f8314p <= 0.0f) ? null : new OplusMaterialCornerParams(this.f8314p, 2.85f));
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        RectF rectF = this.f8313j;
        boolean zIsEmpty = rectF.isEmpty();
        Path path = this.f8312i;
        if (zIsEmpty) {
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            path.reset();
            d.J(path, rectF, this.f8314p, 2.85f);
        }
        canvas.save();
        canvas.clipPath(path);
        super.draw(canvas);
        canvas.restore();
        if (!this.f8307b || this.c == 0 || c()) {
            return;
        }
        this.f8306a.draw(canvas);
    }

    public final void e() {
        float fE = (this.c == 0 || c()) ? n8.g.E(getContext(), getFallbackCornerRadiusDp()) : this.f8315r;
        if (Float.compare(this.f8314p, fE) == 0) {
            return;
        }
        this.f8314p = fE;
        this.f8306a.a(fE);
        RectF rectF = this.f8313j;
        if (!rectF.isEmpty()) {
            Path path = this.f8312i;
            path.reset();
            d.J(path, rectF, this.f8314p, 2.85f);
        }
        b();
        invalidate();
    }

    public final void f(boolean z10) {
        boolean z11 = false;
        if (!d() || c()) {
            this.d = false;
            if (d()) {
                e.b(this);
                return;
            }
            return;
        }
        if (z10 && this.c != 0) {
            z11 = true;
        }
        this.d = z11;
        if (z11) {
            b();
        } else {
            e.b(this);
            b();
        }
    }

    public final void g(boolean z10) {
        boolean z11 = false;
        if (!d() || c()) {
            this.f8307b = false;
            return;
        }
        if (z10 && this.c != 0) {
            z11 = true;
        }
        this.f8307b = z11;
    }

    public final void h() {
        if (this.f8310g >= 255) {
            super.setBackgroundColor(this.f8309f);
        } else {
            super.setBackgroundColor(0);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        g.a(this);
        this.f8306a.setCallback(this);
        COUICompProgressIndicator cOUICompProgressIndicator = (COUICompProgressIndicator) findViewById(R.id.coui_loading);
        if (cOUICompProgressIndicator != null) {
            cOUICompProgressIndicator.post(new b(cOUICompProgressIndicator, 28));
        }
        a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        g.h(this);
        this.f8306a.setCallback(null);
        this.f8311h = null;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        boolean z10 = this.f8308e;
        if (!z10 || !z10 || this.c == 0 || c()) {
            if (this.f8308e) {
                canvas.drawColor(Color.argb(128, 0, 0, 0));
            } else {
                int i9 = this.f8309f;
                canvas.drawColor(Color.argb(this.f8310g, Color.red(i9), Color.green(i9), Color.blue(i9)));
            }
        }
        super.onDraw(canvas);
    }

    @Override // com.coui.appcompat.k
    public final CharSequence onDump() {
        return toString();
    }

    @Override // com.coui.appcompat.k
    public final void onMaterialStateChange(int i9, boolean z10) {
        if (this.c == 0) {
            return;
        }
        if (c()) {
            this.f8307b = false;
            this.d = false;
            if (d()) {
                g(false);
                f(false);
            }
            e();
            invalidate();
            return;
        }
        boolean z11 = this.c == 1 || z10;
        if (i9 == 1) {
            g(z11);
        } else if (i9 == 2) {
            f(z11);
        }
        e();
        invalidate();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i9, int i10, int i11, int i12) {
        super.onSizeChanged(i9, i10, i11, i12);
        RectF rectF = this.f8313j;
        rectF.set(0.0f, 0.0f, i9, i10);
        Path path = this.f8312i;
        path.reset();
        d.J(path, rectF, this.f8314p, 2.85f);
        this.f8306a.setBounds(0, 0, i9, i10);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i9) {
        this.f8308e = false;
        this.f8309f = i9;
        h();
        invalidate();
    }

    public void setMaterialEnabled(int i9) {
        if (i9 < -1 || i9 > 1 || this.c == i9) {
            return;
        }
        this.c = i9;
        a();
        if (this.c != 0) {
            return;
        }
        e();
        TextView textView = (TextView) findViewById(R.id.tv_check_update_message);
        COUICompProgressIndicator cOUICompProgressIndicator = (COUICompProgressIndicator) findViewById(R.id.coui_loading);
        boolean zW0 = n8.g.W0(getContext());
        int color = Color.parseColor(zW0 ? "#333333" : "#FFFFFF");
        int i10 = zW0 ? 128 : 255;
        this.f8308e = false;
        this.f8309f = Color.rgb(Color.red(color), Color.green(color), Color.blue(color));
        this.f8310g = Math.max(0, Math.min(255, i10));
        h();
        invalidate();
        if (textView != null) {
            textView.setTextColor(r.g.b(((FrameLayout) this).mContext));
        }
        if (cOUICompProgressIndicator != null) {
            String string = zW0 ? getContext().getString(R.string.coui_lottie_loading_large_dark_json) : getContext().getString(R.string.coui_lottie_loading_large_light_json);
            if (string == null || string.equals(this.f8311h)) {
                return;
            }
            cOUICompProgressIndicator.post(new androidx.emoji2.text.k(this, 17, cOUICompProgressIndicator, string));
        }
    }

    public MaterialLoadingView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MaterialLoadingView(Context context, AttributeSet attributeSet, int i9) {
        String string;
        super(context, attributeSet, i9, 0);
        a aVar = new a();
        this.f8306a = aVar;
        this.f8307b = true;
        this.c = -1;
        this.d = false;
        this.f8308e = false;
        this.f8309f = 0;
        this.f8310g = 255;
        this.f8312i = new Path();
        this.f8313j = new RectF();
        setClickable(false);
        setFocusable(false);
        setWillNotDraw(false);
        float fS = o9.e.s(getContext(), n8.g.E(getContext(), 31));
        this.f8315r = fS;
        this.f8314p = fS;
        aVar.a(fS);
        aVar.l(BlendMode.SRC_OVER);
        aVar.b();
        aVar.o(2.85f);
        aVar.i(0.45f);
        aVar.k(0.24f * getResources().getDisplayMetrics().density);
        aVar.e(IShadowEdgeEffect$EdgeStyle.EDGE_STYLE_2);
        aVar.n(IShadowEdgeEffect$ShadowStyle.SHADOW_STYLE_2);
        aVar.h(false);
        aVar.f(0.18f, 0.51f);
        aVar.g(0.59f);
        e.g(this, new com.coui.appcompat.b(20.0f, "#802F2F2F", BlendMode.LUMINOSITY, "#B32E2E2E", BlendMode.OVERLAY));
        LayoutInflater.from(context).inflate(R.layout.view_material_loading_bar, (ViewGroup) this, true);
        TextView textView = (TextView) findViewById(R.id.tv_check_update_message);
        COUICompProgressIndicator cOUICompProgressIndicator = (COUICompProgressIndicator) findViewById(R.id.coui_loading);
        if (textView != null) {
            textView.setText(R.string.checking_for_update_no_tail);
            if (!h.M()) {
                if (n8.g.W0(context)) {
                    textView.setTextColor(Color.parseColor("#FFFFFF"));
                } else {
                    textView.setTextColor(Color.parseColor("#000000"));
                }
                textView.setForceDarkAllowed(true);
            }
        }
        if (cOUICompProgressIndicator != null) {
            cOUICompProgressIndicator.post(new b(cOUICompProgressIndicator, 28));
            if (h.M() && (string = context.getString(R.string.coui_lottie_loading_large_dark_json)) != null && !string.equals(this.f8311h)) {
                cOUICompProgressIndicator.post(new androidx.emoji2.text.k(this, 17, cOUICompProgressIndicator, string));
            }
        }
        e();
    }
}
