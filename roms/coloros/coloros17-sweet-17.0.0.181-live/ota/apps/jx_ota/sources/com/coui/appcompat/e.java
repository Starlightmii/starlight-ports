package com.coui.appcompat;

import android.animation.ArgbEvaluator;
import android.content.Context;
import android.graphics.RenderEffect;
import android.util.Log;
import android.view.View;
import com.oplus.view.OplusViewBackgroundRenderEffect;
import com.oplus.view.material.OplusMaterialCornerParams;
import com.oplus.view.material.OplusMaterialEdgeParams;
import com.oplus.view.material.OplusMaterialShadowParams;
import com.oplus.view.material.OplusMaterialUtil;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f3513a = Log.isLoggable("COUIMaterialEffect", 3);

    public static final boolean a() {
        return j.a(33, 34) && !g.e();
    }

    public static final void b(View view) {
        if (j.e()) {
            ArgbEvaluator argbEvaluator = d.f3449a;
            d(null, view);
        } else if (f3513a) {
            Log.w("COUIMaterialEffect", "Material version check failed!");
        }
    }

    public static final h c(Context context, COUIMaterialStrokeEffect$StrokeEffectType type) {
        kotlin.jvm.internal.j.g(context, "context");
        kotlin.jvm.internal.j.g(type, "type");
        return j.c(context, type);
    }

    public static final void d(RenderEffect renderEffect, View view) {
        String message;
        String message2;
        boolean z10 = f3513a;
        if (view == null || !a()) {
            return;
        }
        try {
            OplusViewBackgroundRenderEffect.setBackgroundRenderEffect(renderEffect, view);
        } catch (NoClassDefFoundError e3) {
            if (!z10 || (message2 = e3.getMessage()) == null) {
                return;
            }
            Log.e("COUIMaterialEffect", message2);
        } catch (NoSuchMethodError e10) {
            if (!z10 || (message = e10.getMessage()) == null) {
                return;
            }
            Log.e("COUIMaterialEffect", message);
        }
    }

    public static final void e(View view, OplusMaterialCornerParams oplusMaterialCornerParams) {
        String message;
        String message2;
        kotlin.jvm.internal.j.g(view, "view");
        boolean zE = j.e();
        boolean z10 = f3513a;
        if (!zE) {
            if (z10) {
                Log.w("COUIMaterialEffect", "Material version check failed!");
                return;
            }
            return;
        }
        try {
            OplusMaterialUtil.setCornerParams(view, oplusMaterialCornerParams);
        } catch (NoClassDefFoundError e3) {
            if (!z10 || (message2 = e3.getMessage()) == null) {
                return;
            }
            Log.e("COUIMaterialEffect", message2);
        } catch (NoSuchMethodError e10) {
            if (!z10 || (message = e10.getMessage()) == null) {
                return;
            }
            Log.e("COUIMaterialEffect", message);
        }
    }

    public static final void f(View view, float f3) {
        if (!j.a(40, 12) || view == null) {
            return;
        }
        OplusMaterialUtil.setOutlineCausticShadowParams(view, f3, 0.6f, 0.6f, 18.0f, 0.45f, 0.6f);
    }

    public static final void g(View view, a params) {
        kotlin.jvm.internal.j.g(view, "view");
        kotlin.jvm.internal.j.g(params, "params");
        if (j.e()) {
            ArgbEvaluator argbEvaluator = d.f3449a;
            j.h(view, params);
        } else if (f3513a) {
            Log.w("COUIMaterialEffect", "Material version check failed!");
        }
    }

    public static final void h(View view, COUIMaterialBlurEffect$BlurEffectType params) {
        kotlin.jvm.internal.j.g(view, "view");
        kotlin.jvm.internal.j.g(params, "params");
        if (!j.e()) {
            if (f3513a) {
                Log.w("COUIMaterialEffect", "Material version check failed!");
            }
        } else {
            ArgbEvaluator argbEvaluator = d.f3449a;
            Context context = view.getContext();
            kotlin.jvm.internal.j.f(context, "getContext(...)");
            j.h(view, j.b(context, params));
        }
    }

    public static final void i(View view, COUIMaterialStrokeEffect$StrokeEffectType type) {
        String message;
        String message2;
        kotlin.jvm.internal.j.g(view, "view");
        kotlin.jvm.internal.j.g(type, "type");
        boolean zE = j.e();
        boolean z10 = f3513a;
        if (!zE) {
            if (z10) {
                Log.w("COUIMaterialEffect", "Material version check failed!");
                return;
            }
            return;
        }
        if (j.e()) {
            try {
                Context context = view.getContext();
                kotlin.jvm.internal.j.f(context, "getContext(...)");
                h hVarC = j.c(context, type);
                OplusMaterialUtil.setEdgeParams(view, new OplusMaterialEdgeParams(hVarC.f3622a, hVarC.a(context), hVarC.f3623b, 0.0f));
                Context context2 = view.getContext();
                kotlin.jvm.internal.j.f(context2, "getContext(...)");
                h hVarC2 = j.c(context2, type);
                OplusMaterialUtil.setShadowParams(view, new OplusMaterialShadowParams(hVarC2.f3622a, hVarC2.f3625f, hVarC2.d, hVarC2.f3624e));
            } catch (NoClassDefFoundError e3) {
                if (!z10 || (message2 = e3.getMessage()) == null) {
                    return;
                }
                Log.e("COUIMaterialEffect", message2);
            } catch (NoSuchMethodError e10) {
                if (!z10 || (message = e10.getMessage()) == null) {
                    return;
                }
                Log.e("COUIMaterialEffect", message);
            }
        }
    }
}
