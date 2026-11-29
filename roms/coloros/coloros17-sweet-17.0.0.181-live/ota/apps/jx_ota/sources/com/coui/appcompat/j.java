package com.coui.appcompat;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.BlendMode;
import android.graphics.BlendModeColorFilter;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.util.Log;
import android.view.View;
import com.coui.appcompat.effect.R$styleable;
import com.oplus.os.OplusBuild;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {
    public static int D0 = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f3775a = new h(0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h f3777b = new h(1, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f);
    public static final h c = new h(2, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f);
    public static final h d = new h(1, 0.2f, 2.2f, 0.1f, 1.0f, 1.15f);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final h f3780e = new h(1, 0.09f, 2.2f, 0.003f, 0.3f, 1.15f);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final h f3782f = new h(1, 0.2f, 2.0f, 0.1f, 1.0f, 1.0f);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final h f3784g = new h(1, 0.06f, 2.0f, 0.03f, 0.3f, 1.0f);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final h f3786h = new h(1, 0.25f, 2.5f, 0.1f, 1.0f, 1.0f);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final h f3788i = new h(1, 0.075f, 2.5f, 0.03f, 0.3f, 1.0f);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final h f3790j = new h(1, 0.2f, 2.2f, 0.15f, 1.0f, 1.0f);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final h f3792k = new h(1, 0.06f, 2.2f, 0.045f, 0.3f, 1.0f);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final h f3794l = new h(1, 0.2f, 2.3f, 0.1f, 1.0f, 1.0f);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final h f3796m = new h(1, 0.075f, 2.5f, 0.03f, 0.3f, 1.0f);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final h f3797n = new h(1, 0.6f, 2.5f, 0.15f, 1.0f, 1.15f);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final h f3799o = new h(1, 0.024f, 2.5f, 0.03f, 0.3f, 1.15f);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final h f3801p = new h(2, 0.2f, 1.9f, 0.15f, 1.0f, 1.0f);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final h f3803q = new h(2, 0.06f, 1.9f, 0.045f, 0.3f, 1.0f);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final h f3805r = new h(2, 0.25f, 2.5f, 0.3f, 1.0f, 1.0f);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final h f3806s = new h(2, 0.075f, 2.5f, 0.09f, 0.3f, 2.0f);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final h f3807t = new h(2, 0.5f, 2.0f, 0.01f, 1.0f, 1.15f);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final h f3808u = new h(2, 0.8f, 1.8f, 0.1f, 0.0f, 1.0f);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final h f3810v = new h(2, 0.28f, 2.5f, 0.01f, 0.0f, 1.0f);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final h f3811w = new h(1, 0.4f, 2.8f, 0.1f, 1.0f, 1.0f);
    public static final h x = new h(1, 0.12f, 2.8f, 0.03f, 0.3f, 1.0f);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final h f3813y = new h(1, 0.5f, 2.8f, 0.1f, 1.0f, 1.0f);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final h f3814z = new h(1, 0.15f, 2.8f, 0.03f, 0.3f, 1.0f);
    public static final h A = new h(1, 0.5f, 2.8f, 0.05f, 1.0f, 1.0f);
    public static final h B = new h(1, 0.15f, 2.8f, 0.015f, 0.3f, 1.0f);
    public static final h C = new h(1, 0.3f, 2.5f, 0.04f, 0.0f, 1.0f);
    public static final h D = new h(1, 0.3f, 2.5f, 0.04f, 0.0f, 1.0f);
    public static final h E = new h(1, 0.8f, 3.0f, 0.05f, 0.0f, 1.0f);
    public static final h F = new h(1, 0.24f, 3.0f, 0.05f, 0.0f, 1.0f);
    public static final h G = new h(1, 0.5f, 3.0f, 0.01f, 0.0f, 1.0f);
    public static final h H = new h(1, 0.15f, 3.0f, 0.01f, 0.0f, 1.0f);
    public static final h I = new h(1, 0.8f, 1.8f, 0.1f, 0.0f, 1.0f);
    public static final h J = new h(1, 0.18f, 2.5f, 0.01f, 0.0f, 1.0f);
    public static final h K = new h(1, 0.8f, 1.8f, 0.05f, 0.0f, 1.0f);
    public static final h L = new h(1, 0.45f, 2.5f, 0.15f, 0.0f, 1.0f);
    public static final h M = new h(1, 0.8f, 2.0f, 0.1f, 0.0f, 1.0f);
    public static final h N = new h(1, 0.8f, 2.3f, 0.1f, 0.0f, 1.0f);
    public static final h O = new h(1, 0.24f, 2.3f, 0.03f, 0.0f, 1.0f);
    public static final h P = new h(1, 0.6f, 2.2f, 0.01f, 1.0f, 1.0f);
    public static final h Q = new h(1, 0.18f, 2.2f, 0.003f, 0.3f, 1.0f);
    public static final h R = new h(1, 0.6f, 2.0f, 0.02f, 1.0f, 1.0f);
    public static final h S = new h(1, 0.18f, 2.0f, 0.006f, 0.3f, 1.0f);
    public static final h T = new h(1, 0.8f, 2.5f, 0.03f, 1.0f, 1.0f);
    public static final h U = new h(1, 0.24f, 2.5f, 0.009f, 0.3f, 1.0f);
    public static final h V = new h(1, 0.6f, 2.2f, 0.1f, 1.0f, 1.0f);
    public static final h W = new h(1, 0.18f, 2.2f, 0.03f, 0.3f, 1.0f);
    public static final h X = new h(1, 0.8f, 2.5f, 0.03f, 1.0f, 1.0f);
    public static final h Y = new h(1, 0.24f, 2.5f, 0.09f, 0.3f, 1.0f);
    public static final h Z = new h(1, 0.8f, 2.5f, 0.05f, 1.0f, 1.0f);

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final h f3776a0 = new h(1, 0.18f, 2.5f, 0.015f, 0.3f, 1.0f);

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final h f3778b0 = new h(1, 0.5f, 2.5f, 0.05f, 1.0f, 1.0f);

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final h f3779c0 = new h(2, 0.6f, 1.9f, 0.1f, 1.0f, 1.0f);
    public static final h d0 = new h(2, 0.18f, 1.9f, 0.03f, 0.3f, 1.0f);

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final h f3781e0 = new h(2, 0.25f, 2.5f, 0.3f, 1.0f, 1.0f);

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final h f3783f0 = new h(2, 0.12f, 2.5f, 0.09f, 0.3f, 2.0f);

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final h f3785g0 = new h(2, 0.15f, 1.8f, 0.01f, 0.0f, 1.0f);

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final h f3787h0 = new h(1, 0.6f, 2.8f, 0.08f, 1.0f, 0.8f);

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final h f3789i0 = new h(1, 0.18f, 2.8f, 0.024f, 0.3f, 0.8f);

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final h f3791j0 = new h(1, 0.5f, 2.8f, 0.05f, 1.0f, 1.0f);

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final h f3793k0 = new h(1, 0.15f, 2.8f, 0.015f, 0.3f, 1.0f);

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static final h f3795l0 = new h(1, 0.5f, 2.8f, 0.05f, 1.0f, 1.0f);
    public static final h m0 = new h(1, 0.15f, 2.8f, 0.015f, 0.3f, 1.0f);

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final h f3798n0 = new h(1, 0.25f, 2.5f, 0.06f, 0.0f, 1.0f);

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static final h f3800o0 = new h(1, 0.05f, 2.5f, 0.06f, 0.0f, 1.0f);

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final h f3802p0 = new h(1, 0.1f, 3.0f, 0.01f, 0.0f, 1.0f);

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public static final h f3804q0 = new h(1, 0.03f, 3.0f, 0.01f, 0.0f, 1.0f);
    public static final h r0 = new h(1, 0.15f, 3.0f, 0.01f, 0.0f, 1.0f);
    public static final h s0 = new h(1, 0.045f, 3.0f, 0.01f, 0.0f, 1.0f);
    public static final h t0 = new h(1, 0.15f, 1.8f, 0.01f, 0.0f, 1.0f);

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public static final h f3809u0 = new h(1, 0.15f, 1.8f, 0.02f, 0.0f, 1.0f);
    public static final h v0 = new h(1, 0.1f, 2.5f, 0.03f, 0.0f, 1.0f);
    public static final h w0 = new h(1, 0.15f, 2.0f, 0.01f, 0.0f, 1.0f);

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public static final h f3812x0 = new h(1, 0.15f, 2.3f, 0.01f, 0.0f, 1.0f);
    public static final h y0 = new h(1, 0.045f, 2.3f, 0.003f, 0.0f, 1.0f);

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public static final h f3815z0 = new h(1, 0.25f, 1.8f, 0.03f, 0.0f, 1.0f);
    public static final h A0 = new h(1, 0.08f, 1.8f, 0.01f, 0.0f, 1.0f);
    public static final h B0 = new h(1, 0.25f, 1.8f, 0.03f, 0.0f, 1.0f);
    public static final h C0 = new h(1, 0.08f, 1.8f, 0.01f, 0.0f, 1.0f);

    public static final boolean a(int i9, int i10) {
        int i11;
        int i12 = D0;
        if (i12 == -1) {
            try {
                i12 = OplusBuild.VERSION.SDK_VERSION;
            } catch (Throwable th) {
                String message = th.getMessage();
                if (message != null) {
                    Log.e("COUIEffectVersionUtil", "getOSVersionCode error: ".concat(message));
                }
                i12 = 0;
            }
            D0 = i12;
        }
        if (i12 <= i9) {
            if (i12 != i9) {
                return false;
            }
            try {
                i11 = OplusBuild.VERSION.SDK_SUB_VERSION;
            } catch (Throwable th2) {
                String message2 = th2.getMessage();
                if (message2 != null) {
                    Log.e("COUIEffectVersionUtil", "getSDKSubVersion error: ".concat(message2));
                }
                i11 = 0;
            }
            if (i11 < i10) {
                return false;
            }
        }
        return true;
    }

    public static b b(Context context, COUIMaterialBlurEffect$BlurEffectType type) {
        kotlin.jvm.internal.j.g(context, "context");
        kotlin.jvm.internal.j.g(type, "type");
        switch (c.$EnumSwitchMapping$0[type.ordinal()]) {
            case 1:
                return d(context) ? d.f3459m : d.c;
            case 2:
                return d(context) ? d.f3460n : d.d;
            case 3:
                return d(context) ? d.f3461o : d.f3451e;
            case 4:
                return d.f3453g;
            case 5:
                return d(context) ? d.f3462p : d.f3452f;
            case 6:
                return d(context) ? d.f3463q : d.f3454h;
            case 7:
                return d(context) ? d.f3464r : d.f3455i;
            case 8:
                return d(context) ? d.f3465s : d.f3456j;
            case 9:
                return d(context) ? d.f3467u : d.f3458l;
            case 10:
                return d(context) ? d.f3466t : d.f3457k;
            case 11:
                return d.f3450b;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static h c(Context context, COUIMaterialStrokeEffect$StrokeEffectType type) {
        kotlin.jvm.internal.j.g(context, "context");
        kotlin.jvm.internal.j.g(type, "type");
        switch (i.$EnumSwitchMapping$0[type.ordinal()]) {
            case 1:
                return d(context) ? P : d;
            case 2:
                return d(context) ? Q : f3780e;
            case 3:
                return d(context) ? R : f3782f;
            case 4:
                return d(context) ? S : f3784g;
            case 5:
                return d(context) ? T : f3786h;
            case 6:
                return d(context) ? U : f3788i;
            case 7:
                return d(context) ? V : f3790j;
            case 8:
                return d(context) ? W : f3792k;
            case 9:
                return d(context) ? X : f3794l;
            case 10:
                return d(context) ? Y : f3796m;
            case 11:
                return d(context) ? Z : f3797n;
            case 12:
                return d(context) ? f3776a0 : f3799o;
            case 13:
                return d(context) ? f3779c0 : f3801p;
            case 14:
                return d(context) ? d0 : f3803q;
            case 15:
                return d(context) ? f3781e0 : f3805r;
            case 16:
                return d(context) ? f3783f0 : f3806s;
            case 17:
                return f3778b0;
            case 18:
                return f3807t;
            case 19:
                return d(context) ? f3785g0 : f3808u;
            case 20:
                return f3810v;
            case 21:
                return d(context) ? f3787h0 : f3811w;
            case 22:
                return d(context) ? f3789i0 : x;
            case 23:
                return d(context) ? f3791j0 : f3813y;
            case 24:
                return d(context) ? f3793k0 : f3814z;
            case 25:
                return d(context) ? f3795l0 : A;
            case 26:
                return d(context) ? m0 : B;
            case 27:
                return d(context) ? f3798n0 : C;
            case 28:
                return d(context) ? f3800o0 : D;
            case 29:
                return d(context) ? f3802p0 : E;
            case 30:
                return d(context) ? f3804q0 : F;
            case 31:
                return d(context) ? r0 : G;
            case 32:
                return d(context) ? s0 : H;
            case 33:
                return d(context) ? t0 : I;
            case 34:
                return J;
            case 35:
                return d(context) ? f3809u0 : K;
            case 36:
                return d(context) ? v0 : L;
            case 37:
                return d(context) ? w0 : M;
            case 38:
                return d(context) ? f3812x0 : N;
            case 39:
                return d(context) ? y0 : O;
            case 40:
                return f3815z0;
            case 41:
                return A0;
            case 42:
                return B0;
            case 43:
                return C0;
            case 44:
                return f3775a;
            case 45:
                return f3777b;
            case 46:
                return c;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static final boolean d(Context context) {
        String str;
        boolean z10 = false;
        if (context == null || context.getTheme() == null) {
            boolean z11 = e.f3513a;
            if (e.f3513a) {
                Log.e("COUIMaterialEffect", "isCOUIDarkThemeOrNightMode: context/theme null -> false");
            }
            return false;
        }
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(R$styleable.COUIEffectDarkMode);
        kotlin.jvm.internal.j.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        boolean z12 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIEffectDarkMode_isCOUIDarkTheme, false);
        boolean z13 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIEffectDarkMode_isCOUILightTheme, false);
        typedArrayObtainStyledAttributes.recycle();
        boolean z14 = (context.getResources().getConfiguration().uiMode & 48) == 32;
        if (z12) {
            z10 = true;
        } else if (!z13) {
            z10 = z14;
        }
        boolean z15 = e.f3513a;
        if (e.f3513a) {
            if (z12) {
                str = "isCOUIDarkTheme";
            } else {
                str = z13 ? "isCOUILightTheme" : "uiModeNight";
            }
            Log.d("COUIMaterialEffect", "isCOUIDarkThemeOrNightMode: " + z10 + " (" + str + ") dark=" + z12 + " light=" + z13 + " night=" + z14 + " ctx=" + context.getClass().getSimpleName());
        }
        return z10;
    }

    public static final boolean e() {
        return a(40, 2);
    }

    public static boolean f(Context context, a aVar) {
        return aVar.f3181a == 0.0f && aVar.a(context) == 0 && aVar.b(context) == 0;
    }

    public static void g(View view, float f3, int i9, BlendMode blendModeLayer1, int i10, BlendMode blendModeLayer2) {
        kotlin.jvm.internal.j.g(view, "view");
        kotlin.jvm.internal.j.g(blendModeLayer1, "blendModeLayer1");
        kotlin.jvm.internal.j.g(blendModeLayer2, "blendModeLayer2");
        if (e.a()) {
            RenderEffect renderEffectCreateBlurEffect = RenderEffect.createBlurEffect(f3, f3, Shader.TileMode.MIRROR);
            kotlin.jvm.internal.j.f(renderEffectCreateBlurEffect, "createBlurEffect(...)");
            RenderEffect renderEffectCreateColorFilterEffect = RenderEffect.createColorFilterEffect(new BlendModeColorFilter(i9, blendModeLayer1), renderEffectCreateBlurEffect);
            kotlin.jvm.internal.j.f(renderEffectCreateColorFilterEffect, "createColorFilterEffect(...)");
            RenderEffect renderEffectCreateColorFilterEffect2 = RenderEffect.createColorFilterEffect(new BlendModeColorFilter(i10, blendModeLayer2), renderEffectCreateColorFilterEffect);
            kotlin.jvm.internal.j.f(renderEffectCreateColorFilterEffect2, "createColorFilterEffect(...)");
            e.d(renderEffectCreateColorFilterEffect2, view);
        }
    }

    public static void h(View view, a params) {
        kotlin.jvm.internal.j.g(view, "view");
        kotlin.jvm.internal.j.g(params, "params");
        Context context = view.getContext();
        kotlin.jvm.internal.j.f(context, "getContext(...)");
        if (f(context, params)) {
            e.d(null, view);
            return;
        }
        kotlin.jvm.internal.j.f(view.getContext(), "getContext(...)");
        int iA = params.a(view.getContext());
        int iB = params.b(view.getContext());
        g(view, params.f3181a, iA, params.f3182b, iB, params.c);
    }
}
