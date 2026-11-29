package v5;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import com.coui.appcompat.effect.R$bool;
import com.oplus.graphics.OplusBlurParam;
import com.oplus.view.ViewRootManager;
import com.support.appcompat.R$color;
import ra.i;
import x1.j;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f9822b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f9823c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f9824e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ViewRootManager f9825f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public WindowManager f9826g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public org.apache.commons.compress.archivers.d f9827h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f9828i;
    public float j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f9829k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f9830l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f9831m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f9832n;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final boolean f9837s;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public b f9844z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n0.a f9821a = new n0.a(this, new Handler(Looper.getMainLooper()));

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float[] f9833o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float[] f9834p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float[] f9835q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float[] f9836r = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f9838t = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f9839u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f9840v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f9841w = -1;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f9842x = false;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f9843y = -1;

    public c(Context context) {
        this.f9824e = context;
        this.f9837s = j.j(context) || x1.d.v(context);
    }

    public final void a() {
        if (this.d) {
            if (this.f9840v) {
                h();
                f("updateBlurState");
                return;
            }
            w4.a.c("BackgroundBlurBuilder", "applyBlurBackground");
            this.f9824e.getContentResolver().registerContentObserver(Settings.System.getUriFor("system_material_blur_enable"), false, this.f9821a);
            if (this.f9827h == null) {
                this.f9827h = new org.apache.commons.compress.archivers.d(20, this);
            }
            this.f9826g.addCrossWindowBlurEnabledListener(this.f9827h);
            if (this.f9823c == null) {
                throw new IllegalStateException("Must setTargetView before applyBlurBackground");
            }
            if (this.f9825f == null) {
                if (this.f9822b != null) {
                    this.f9825f = new ViewRootManager(this.f9822b);
                } else {
                    this.f9825f = new ViewRootManager(this.f9823c);
                }
            }
            Drawable backgroundBlurDrawable = this.f9825f.getBackgroundBlurDrawable();
            if (backgroundBlurDrawable != null) {
                backgroundBlurDrawable.setAlpha((int) (this.f9823c.getAlpha() * 255.0f));
                this.f9823c.setBackground(backgroundBlurDrawable);
            }
            h();
            f("ApplyBlurBackground");
            this.f9840v = true;
        }
    }

    public final OplusBlurParam b() {
        float[] fArr;
        float[] fArr2;
        OplusBlurParam oplusBlurParam = new OplusBlurParam();
        oplusBlurParam.setBlurType(2);
        if (this.f9841w == -1) {
            this.f9841w = this.f9837s ? 2 : 3;
        }
        if (this.f9837s) {
            fArr = this.f9834p;
            fArr2 = this.f9836r;
        } else {
            fArr = this.f9833o;
            fArr2 = this.f9835q;
        }
        oplusBlurParam.setMaterialParams(this.f9841w, fArr, fArr2);
        if (i.i()) {
            oplusBlurParam.setSmoothCornerWeight(this.f9832n);
            w4.a.c("BackgroundBlurBuilder", "Current version supports roundCorner when using blur");
            if (pa.d.a(38, 41)) {
                oplusBlurParam.setSmoothCornerType(1);
            }
        }
        return oplusBlurParam;
    }

    public final void c() {
        if (!this.d || this.f9825f == null) {
            return;
        }
        this.f9825f.setBlurParams(b());
        this.f9825f.setBlurRadius(this.f9831m);
        d();
        View view = this.f9823c;
        if (view != null) {
            view.invalidate();
        }
    }

    public final void d() {
        ViewRootManager viewRootManager = this.f9825f;
        if (viewRootManager != null) {
            viewRootManager.setCornerRadius(this.f9828i, this.j, this.f9829k, this.f9830l);
        }
    }

    public final void e() {
        WindowManager windowManager;
        org.apache.commons.compress.archivers.d dVar = this.f9827h;
        if (dVar != null && (windowManager = this.f9826g) != null) {
            windowManager.removeCrossWindowBlurEnabledListener(dVar);
        }
        this.f9824e.getContentResolver().unregisterContentObserver(this.f9821a);
        View view = this.f9823c;
        if (view != null && this.f9825f != null && view.getBackground() == this.f9825f.getBackgroundBlurDrawable()) {
            this.f9823c.setBackground(null);
        }
        this.f9825f = null;
        this.f9840v = false;
        w4.a.c("BackgroundBlurBuilder", "release");
    }

    public final void f(String str) {
        if (this.f9825f == null || this.f9823c == null) {
            w4.a.e("BackgroundBlurBuilder", "setBlurEnable skipped: mViewRootManager or mTargetView is null, tag:".concat(str));
            return;
        }
        int i7 = R$color.coui_list_dialog_background_color_above_blur;
        Context context = this.f9824e;
        int color = context.getColor(i7);
        if (this.f9843y == -1) {
            if (this.f9837s) {
                this.f9843y = context.getColor(R$color.coui_list_dialog_background_color_no_blur_night);
            } else {
                this.f9843y = context.getColor(R$color.coui_list_dialog_background_color_no_blur_light);
            }
        }
        ViewRootManager viewRootManager = this.f9825f;
        if (!this.f9838t || !this.f9839u) {
            color = this.f9843y;
        }
        viewRootManager.setColor(color);
        this.f9823c.invalidate();
        w4.a.c("BackgroundBlurBuilder", "setBlurEnable mLastBlurState = " + this.f9838t + ",mWindowBlurEnable = " + this.f9839u + ",tag:" + str);
    }

    public final void g(boolean z10, a aVar) {
        Context context = this.f9824e;
        boolean z11 = context.getResources().getBoolean(R$bool.coui_blur_enable);
        if (pa.d.a(34, 2) && f.c(aVar) && z11) {
            this.d = z10;
            if (z10) {
                this.f9838t = Settings.System.getInt(this.f9824e.getContentResolver(), "system_material_blur_enable", 0) == 1;
                WindowManager windowManager = (WindowManager) context.getSystemService("window");
                this.f9826g = windowManager;
                this.f9839u = windowManager.isCrossWindowBlurEnabled();
            }
        } else {
            Log.e("BackgroundBlurBuilder", "Machines below V do not support setting blurred backgrounds or current animLevel is too low or is in third party theme");
            this.d = false;
        }
        i();
    }

    public final void h() {
        if (this.f9825f == null) {
            return;
        }
        this.f9825f.setBlurParams(b());
        this.f9825f.setBlurRadius(this.f9831m);
        d();
    }

    public final void i() {
        boolean z10 = this.d && this.f9838t && this.f9839u;
        if (this.f9842x != z10) {
            this.f9842x = z10;
            b bVar = this.f9844z;
            if (bVar != null) {
                bVar.onBlurryStateChanged(z10);
            }
        }
    }
}
