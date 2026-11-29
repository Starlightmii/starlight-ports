package com.heytap.log.util;

import android.graphics.BlendMode;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.View;
import com.coui.appcompat.COUIMaterialStrokeEffect$StrokeEffectType;
import com.coui.appcompat.shadowedge.IShadowEdgeEffect$EdgeStyle;
import com.coui.appcompat.shadowedge.IShadowEdgeEffect$ShadowStyle;
import com.coui.appcompat.shadowedge.agsl.ShadowEdge$CornerType;
import com.coui.appcompat.vibrateutil.VibrateUtils;
import com.heytap.log.Logger;
import com.oplus.seedling.sdk.seedling.SeedlingUIData;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.r8.AbstractC0423o8;
import com.oplus.systemui.plugins.r8.AbstractC0614v4;
import com.oplus.systemui.plugins.r8.Al;
import com.oplus.systemui.plugins.r8.Bl;
import com.oplus.systemui.plugins.r8.C0670x4;
import com.oplus.systemui.plugins.r8.C0730z8;
import com.oplus.systemui.plugins.r8.Ic;
import com.oplus.systemui.plugins.r8.Nb;
import com.oplus.systemui.plugins.r8.Y4;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import pantanal.annotaions.EntranceTypeKt;

/* JADX INFO: loaded from: classes.dex */
public final class e {
    public boolean a;
    public Object b;
    public Object c;

    public e(View target) {
        Intrinsics.checkNotNullParameter(target, "target");
        this.b = target;
        this.a = true;
        com.oplus.systemui.plugins.seedling.capsule.a aVar = new com.oplus.systemui.plugins.seedling.capsule.a(2, this);
        this.c = aVar;
        target.addOnLayoutChangeListener(aVar);
    }

    public void a(int i, String str, String str2) {
        boolean z = this.a;
        Logger logger = (Logger) this.b;
        if ((logger == null || logger.h || z) && !TextUtils.isEmpty(str2)) {
            if (TextUtils.isEmpty(str)) {
                str = "";
            }
            if (!TextUtils.isEmpty(str2) && str2.contains("http") && z && !logger.h) {
                str2 = c.l(str2);
            }
            if (str.contains("NearX-HLog_")) {
                str = str.replace("NearX-HLog_", "");
            }
            String strB = com.heytap.log.a.B("HLog-", str);
            if (strB.length() > 22) {
                strB = strB.substring(0, 22);
            }
            String strK = com.heytap.log.a.k(new StringBuilder("["), (String) this.c, "]", str2);
            if (i == 1) {
                Log.v(strB, strK);
                return;
            }
            if (i == 2) {
                Log.d(strB, strK);
                return;
            }
            if (i == 3) {
                Log.i(strB, strK);
            } else if (i == 4) {
                Log.w(strB, strK);
            } else {
                if (i != 5) {
                    return;
                }
                Log.e(strB, strK);
            }
        }
    }

    public void b(boolean z, boolean z2) {
        C0670x4 c0670x4;
        View view = (View) this.b;
        if (!z) {
            if (view.getForeground() instanceof Y4) {
                view.setForeground(null);
                return;
            }
            return;
        }
        this.a = z2;
        COUIMaterialStrokeEffect$StrokeEffectType type = z2 ? COUIMaterialStrokeEffect$StrokeEffectType.b : COUIMaterialStrokeEffect$StrokeEffectType.c;
        ContextThemeWrapper context = new ContextThemeWrapper(view.getContext(), R.style.Theme_COUI_Main_Dark);
        boolean z3 = AbstractC0614v4.a;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(type, "type");
        switch (type.ordinal()) {
            case 0:
                c0670x4 = AbstractC0423o8.b;
                break;
            case 1:
                c0670x4 = AbstractC0423o8.c;
                break;
            case 2:
                c0670x4 = AbstractC0423o8.d;
                break;
            case 3:
                c0670x4 = !AbstractC0423o8.C(context) ? AbstractC0423o8.e : AbstractC0423o8.O;
                break;
            case 4:
                c0670x4 = !AbstractC0423o8.C(context) ? AbstractC0423o8.f : AbstractC0423o8.P;
                break;
            case 5:
                c0670x4 = !AbstractC0423o8.C(context) ? AbstractC0423o8.g : AbstractC0423o8.Q;
                break;
            case 6:
                c0670x4 = !AbstractC0423o8.C(context) ? AbstractC0423o8.h : AbstractC0423o8.R;
                break;
            case 7:
                c0670x4 = !AbstractC0423o8.C(context) ? AbstractC0423o8.i : AbstractC0423o8.S;
                break;
            case 8:
                c0670x4 = !AbstractC0423o8.C(context) ? AbstractC0423o8.j : AbstractC0423o8.T;
                break;
            case 9:
                c0670x4 = !AbstractC0423o8.C(context) ? AbstractC0423o8.k : AbstractC0423o8.U;
                break;
            case 10:
                c0670x4 = !AbstractC0423o8.C(context) ? AbstractC0423o8.l : AbstractC0423o8.V;
                break;
            case SeedlingUIData.REMIND_LEVEL_STRONG_SHORT /* 11 */:
                c0670x4 = !AbstractC0423o8.C(context) ? AbstractC0423o8.m : AbstractC0423o8.W;
                break;
            case SeedlingUIData.REMIND_LEVEL_STRONG_LONG /* 12 */:
                c0670x4 = !AbstractC0423o8.C(context) ? AbstractC0423o8.n : AbstractC0423o8.X;
                break;
            case SeedlingUIData.REMIND_LEVEL_STRONG_ALWAYS /* 13 */:
                c0670x4 = !AbstractC0423o8.C(context) ? AbstractC0423o8.o : AbstractC0423o8.Y;
                break;
            case 14:
                c0670x4 = !AbstractC0423o8.C(context) ? AbstractC0423o8.p : AbstractC0423o8.Z;
                break;
            case 15:
                c0670x4 = AbstractC0423o8.a0;
                break;
            case 16:
                c0670x4 = !AbstractC0423o8.C(context) ? AbstractC0423o8.J : AbstractC0423o8.s0;
                break;
            case 17:
                c0670x4 = AbstractC0423o8.K;
                break;
            case 18:
                c0670x4 = !AbstractC0423o8.C(context) ? AbstractC0423o8.L : AbstractC0423o8.t0;
                break;
            case 19:
                c0670x4 = !AbstractC0423o8.C(context) ? AbstractC0423o8.M : AbstractC0423o8.u0;
                break;
            case EntranceTypeKt.ENTRANCE_HOST_ID_STATUS_BAR /* 20 */:
                c0670x4 = !AbstractC0423o8.C(context) ? AbstractC0423o8.N : AbstractC0423o8.v0;
                break;
            case 21:
                c0670x4 = !AbstractC0423o8.C(context) ? AbstractC0423o8.q : AbstractC0423o8.b0;
                break;
            case 22:
                c0670x4 = !AbstractC0423o8.C(context) ? AbstractC0423o8.r : AbstractC0423o8.c0;
                break;
            case 23:
                c0670x4 = !AbstractC0423o8.C(context) ? AbstractC0423o8.s : AbstractC0423o8.d0;
                break;
            case 24:
                c0670x4 = !AbstractC0423o8.C(context) ? AbstractC0423o8.t : AbstractC0423o8.e0;
                break;
            case VibrateUtils.MIN_VIBRATOR_TIME /* 25 */:
                c0670x4 = AbstractC0423o8.u;
                break;
            case 26:
                c0670x4 = !AbstractC0423o8.C(context) ? AbstractC0423o8.v : AbstractC0423o8.f0;
                break;
            case 27:
                c0670x4 = AbstractC0423o8.w;
                break;
            case 28:
                c0670x4 = !AbstractC0423o8.C(context) ? AbstractC0423o8.x : AbstractC0423o8.g0;
                break;
            case 29:
                c0670x4 = !AbstractC0423o8.C(context) ? AbstractC0423o8.y : AbstractC0423o8.h0;
                break;
            case EntranceTypeKt.ENTRANCE_HOST_ID_NOTIFICATION /* 30 */:
                c0670x4 = !AbstractC0423o8.C(context) ? AbstractC0423o8.z : AbstractC0423o8.i0;
                break;
            case 31:
                c0670x4 = !AbstractC0423o8.C(context) ? AbstractC0423o8.A : AbstractC0423o8.j0;
                break;
            case 32:
                c0670x4 = !AbstractC0423o8.C(context) ? AbstractC0423o8.B : AbstractC0423o8.k0;
                break;
            case 33:
                c0670x4 = !AbstractC0423o8.C(context) ? AbstractC0423o8.C : AbstractC0423o8.l0;
                break;
            case 34:
                c0670x4 = !AbstractC0423o8.C(context) ? AbstractC0423o8.D : AbstractC0423o8.m0;
                break;
            case 35:
                c0670x4 = !AbstractC0423o8.C(context) ? AbstractC0423o8.E : AbstractC0423o8.n0;
                break;
            case 36:
                c0670x4 = !AbstractC0423o8.C(context) ? AbstractC0423o8.F : AbstractC0423o8.o0;
                break;
            case 37:
                c0670x4 = !AbstractC0423o8.C(context) ? AbstractC0423o8.G : AbstractC0423o8.p0;
                break;
            case 38:
                c0670x4 = !AbstractC0423o8.C(context) ? AbstractC0423o8.H : AbstractC0423o8.q0;
                break;
            case 39:
                c0670x4 = !AbstractC0423o8.C(context) ? AbstractC0423o8.I : AbstractC0423o8.r0;
                break;
            case EntranceTypeKt.ENTRANCE_HOST_ID_AOD /* 40 */:
                c0670x4 = AbstractC0423o8.w0;
                break;
            case 41:
                c0670x4 = AbstractC0423o8.x0;
                break;
            case 42:
                c0670x4 = AbstractC0423o8.y0;
                break;
            case 43:
                c0670x4 = AbstractC0423o8.z0;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        Pair pair = this.a ? new Pair(IShadowEdgeEffect$EdgeStyle.c, IShadowEdgeEffect$ShadowStyle.c) : new Pair(IShadowEdgeEffect$EdgeStyle.b, IShadowEdgeEffect$ShadowStyle.b);
        IShadowEdgeEffect$EdgeStyle style = (IShadowEdgeEffect$EdgeStyle) pair.a();
        IShadowEdgeEffect$ShadowStyle style2 = (IShadowEdgeEffect$ShadowStyle) pair.b();
        Y4 y4 = new Y4();
        Bl bl = y4.b;
        if (bl != null) {
            bl.e = true;
            bl.i = true;
        }
        y4.invalidateSelf();
        if (bl != null) {
            bl.c = true;
            bl.h = true;
        }
        y4.invalidateSelf();
        Intrinsics.checkNotNullParameter(style, "style");
        if (bl != null) {
            Intrinsics.checkNotNullParameter(style, "style");
            if (bl.p != style) {
                bl.p = style;
                bl.r = Nb.a(style);
                bl.i = true;
            }
        }
        y4.invalidateSelf();
        Intrinsics.checkNotNullParameter(style2, "style");
        if (bl != null) {
            Intrinsics.checkNotNullParameter(style2, "style");
            if (bl.o != style2) {
                bl.o = style2;
                bl.q = Ic.a(style2);
                bl.h = true;
            }
        }
        y4.invalidateSelf();
        if (bl != null) {
            bl.k = c0670x4.b;
            bl.i = true;
        }
        y4.invalidateSelf();
        if (bl != null) {
            bl.i = true;
        }
        y4.invalidateSelf();
        if (bl != null) {
            bl.j = c0670x4.c;
            bl.i = true;
        }
        y4.invalidateSelf();
        if (bl != null) {
            float[] fArr = bl.m;
            fArr[0] = c0670x4.d;
            fArr[1] = c0670x4.e;
            bl.h = true;
        }
        y4.invalidateSelf();
        if (bl != null) {
            bl.l = c0670x4.f;
            bl.h = true;
        }
        y4.invalidateSelf();
        if (bl != null) {
            String[] strArr = Al.a;
            ShadowEdge$CornerType shadowEdge$CornerType = ShadowEdge$CornerType.b;
            if (bl.a != shadowEdge$CornerType) {
                bl.a = shadowEdge$CornerType;
                bl.b = C0730z8.d(shadowEdge$CornerType);
                bl.g = true;
                bl.h = true;
                bl.i = true;
            }
        }
        y4.invalidateSelf();
        int iMin = Math.min(view.getWidth(), view.getHeight());
        y4.a(iMin > 0 ? iMin / 2.0f : 0.0f);
        if (bl != null) {
            bl.s[10] = 2.0f;
            bl.g = true;
        }
        y4.invalidateSelf();
        BlendMode blendMode = BlendMode.SRC_OVER;
        Intrinsics.checkNotNullParameter(blendMode, "blendMode");
        y4.c = blendMode;
        view.setForeground(y4);
        c();
    }

    public void c() {
        View view = (View) this.b;
        int width = view.getWidth();
        int height = view.getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        Drawable foreground = view.getForeground();
        Y4 y4 = foreground instanceof Y4 ? (Y4) foreground : null;
        if (y4 == null) {
            return;
        }
        y4.setBounds(0, 0, width, height);
        if (this.a) {
            float fMin = Math.min(width, height);
            Bl bl = y4.b;
            if (bl != null) {
                float[] fArr = bl.s;
                fArr[4] = fMin;
                fArr[5] = fMin;
                bl.g = true;
                bl.h = true;
                bl.i = true;
            }
            y4.invalidateSelf();
            y4.a(fMin / 2.0f);
            return;
        }
        float f = width;
        float f2 = height;
        Bl bl2 = y4.b;
        if (bl2 != null) {
            float[] fArr2 = bl2.s;
            fArr2[4] = f;
            fArr2[5] = f2;
            bl2.g = true;
            bl2.h = true;
            bl2.i = true;
        }
        y4.invalidateSelf();
        y4.a(Math.min(width, height) / 2.0f);
    }
}
