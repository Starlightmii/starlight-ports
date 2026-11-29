package b3;

import a8.e;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;
import com.coui.appcompat.buttonBar.COUIButtonBarLayout;
import com.coui.appcompat.dialog.widget.COUIAlertDialogMaxLinearLayout;
import com.coui.appcompat.effect.R$bool;
import com.coui.appcompat.g;
import com.coui.appcompat.k;
import com.coui.appcompat.uiutil.AnimLevel;
import com.oplus.graphics.OplusBlurParam;
import com.oplus.view.ViewRootManager;
import com.support.appcompat.R$color;

/* JADX INFO: loaded from: classes.dex */
public final class a implements k {
    public com.google.android.material.appbar.a B;
    public Drawable D;
    public Drawable E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View f2592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f2593b;
    public boolean c;
    public final Context d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ViewRootManager f2594e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f2595f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f2596g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f2597h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f2598i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2599j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f2600p;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final boolean f2605v;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float[] f2601r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float[] f2602s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float[] f2603t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float[] f2604u = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f2606w = false;
    public boolean x = false;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f2607y = -1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f2608z = false;
    public int A = -1;
    public boolean C = false;

    public a(Context context) {
        this.d = context;
        this.f2605v = e.F(context);
    }

    public final void a() {
        float[] fArr;
        float[] fArr2;
        boolean z10 = this.f2605v;
        if (this.c) {
            e2.a.d("BackgroundBlurBuilder", "applyBlurBackground");
            if (!this.x) {
                boolean z11 = g.f3601a;
                g.g(16, this.d);
                g.a(this);
                this.x = true;
            }
            if (this.f2593b == null) {
                throw new IllegalStateException("Must setTargetView before applyBlurBackground");
            }
            if (this.f2594e == null) {
                if (this.f2592a != null) {
                    this.f2594e = new ViewRootManager(this.f2592a);
                } else {
                    this.f2594e = new ViewRootManager(this.f2593b);
                }
            }
            Drawable backgroundBlurDrawable = this.f2594e.getBackgroundBlurDrawable();
            if (backgroundBlurDrawable != null) {
                this.D = backgroundBlurDrawable;
                if (this.f2593b.getBackground() != backgroundBlurDrawable) {
                    this.E = this.f2593b.getBackground();
                }
                backgroundBlurDrawable.setAlpha((int) (this.f2593b.getAlpha() * 255.0f));
                if (!this.C || e()) {
                    this.f2593b.setBackground(backgroundBlurDrawable);
                }
            }
            if (this.f2594e != null) {
                OplusBlurParam oplusBlurParam = new OplusBlurParam();
                oplusBlurParam.setBlurType(2);
                if (this.f2607y == -1) {
                    this.f2607y = z10 ? 2 : 3;
                }
                if (z10) {
                    fArr = this.f2602s;
                    fArr2 = this.f2604u;
                } else {
                    fArr = this.f2601r;
                    fArr2 = this.f2603t;
                }
                oplusBlurParam.setMaterialParams(this.f2607y, fArr, fArr2);
                if (o9.e.C()) {
                    oplusBlurParam.setSmoothCornerWeight(this.f2600p);
                    e2.a.d("BackgroundBlurBuilder", "Current version supports roundCorner when using blur");
                    if (s4.a.g(38, 41)) {
                        oplusBlurParam.setSmoothCornerType(1);
                    }
                }
                this.f2594e.setBlurParams(oplusBlurParam);
                this.f2594e.setBlurRadius(e() ? this.f2599j : 0);
                ViewRootManager viewRootManager = this.f2594e;
                if (viewRootManager != null) {
                    viewRootManager.setCornerRadius(this.f2595f, this.f2596g, this.f2597h, this.f2598i);
                }
            }
            c("ApplyBlurBackground");
            f();
        }
    }

    public final void b() {
        if (this.x) {
            g.h(this);
            this.x = false;
        }
        View view = this.f2593b;
        if (view != null && this.D != null && view.getBackground() == this.D) {
            if (this.C) {
                this.f2593b.setBackground(this.E);
            } else {
                this.f2593b.setBackground(null);
            }
        }
        this.f2594e = null;
        this.D = null;
        this.E = null;
        e2.a.d("BackgroundBlurBuilder", "release");
    }

    public final void c(String str) {
        if (this.f2594e == null || this.f2593b == null) {
            e2.a.f("BackgroundBlurBuilder", "setBlurEnable skipped: mViewRootManager or mTargetView is null, tag:".concat(str));
            return;
        }
        boolean zE = e();
        int i9 = R$color.coui_list_dialog_background_color_above_blur;
        Context context = this.d;
        int color = context.getColor(i9);
        if (this.A == -1) {
            if (this.f2605v) {
                this.A = context.getColor(R$color.coui_list_dialog_background_color_no_blur_night);
            } else {
                this.A = context.getColor(R$color.coui_list_dialog_background_color_no_blur_light);
            }
        }
        if (!zE) {
            color = this.A;
        }
        this.f2594e.setColor(color);
        if (this.C && zE && this.D != null) {
            Drawable background = this.f2593b.getBackground();
            Drawable drawable = this.D;
            if (background != drawable) {
                drawable.setAlpha((int) (this.f2593b.getAlpha() * 255.0f));
                this.f2593b.setBackground(this.D);
            }
        }
        this.f2594e.setBlurRadius(e() ? this.f2599j : 0);
        if (this.C && !zE && this.D != null && this.f2593b.getBackground() == this.D) {
            this.f2593b.setBackground(this.E);
        }
        this.f2593b.invalidate();
        e2.a.d("BackgroundBlurBuilder", "setBlurEnable mLastBlurState = " + this.f2606w + ",tag:" + str);
    }

    public final void d(boolean z10, AnimLevel animLevel) {
        Context context = this.d;
        boolean zB = g.b(context) & context.getResources().getBoolean(R$bool.coui_blur_enable);
        if (s4.a.g(34, 2) && d.b(animLevel) && zB) {
            this.c = z10;
            if (z10 && !this.x) {
                g.g(16, this.d);
                g.a(this);
                this.x = true;
            }
        } else {
            Log.e("BackgroundBlurBuilder", "Machines below V do not support setting blurred backgrounds or current animLevel is too low or is in third party theme");
            this.c = false;
        }
        f();
    }

    public final boolean e() {
        return this.c && this.f2606w;
    }

    public final void f() {
        boolean zE = e();
        if (this.f2608z != zE) {
            this.f2608z = zE;
            com.google.android.material.appbar.a aVar = this.B;
            if (aVar != null) {
                ((w1.e) aVar.f5283b).U.getClass();
                COUIAlertDialogMaxLinearLayout cOUIAlertDialogMaxLinearLayout = (COUIAlertDialogMaxLinearLayout) aVar.c;
                if (cOUIAlertDialogMaxLinearLayout != null) {
                    cOUIAlertDialogMaxLinearLayout.setBlurBackgroundWindow(zE);
                }
                View view = (View) aVar.d;
                if (view instanceof COUIButtonBarLayout) {
                    ((COUIButtonBarLayout) view).setBlurBackgroundWindow(zE);
                }
            }
        }
    }

    @Override // com.coui.appcompat.k
    public final CharSequence onDump() {
        return "BackgroundBlurBuilder: blurEnabled=" + this.f2606w;
    }

    @Override // com.coui.appcompat.k
    public final void onMaterialStateChange(int i9, boolean z10) {
        if (i9 != 16 || this.f2606w == z10) {
            return;
        }
        this.f2606w = z10;
        c("MaterialStateManager");
        f();
    }
}
