package u3;

import android.content.Context;
import android.graphics.BlendMode;
import android.graphics.BlendModeColorFilter;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.util.Log;
import android.view.View;
import com.oplus.os.OplusBuild;
import com.oplus.view.OplusViewBackgroundRenderEffect;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {
    public static int D = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f9619a = new g(1, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g f9620b = new g(1, 0.2f, 2.0f, 0.4f, 0.2f, 1.0f);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final g f9621c = new g(1, 0.06f, 2.0f, 0.12f, 0.2f, 1.0f);
    public static final g d = new g(1, 0.1f, 2.0f, 0.1f, 0.2f, 1.0f);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final g f9622e = new g(1, 0.03f, 2.0f, 0.03f, 0.2f, 1.0f);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final g f9623f = new g(1, 0.2f, 2.0f, 0.6f, 0.2f, 1.0f);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final g f9624g = new g(1, 0.06f, 2.0f, 0.18f, 0.2f, 1.0f);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final g f9625h = new g(2, 0.2f, 2.0f, 0.1f, 0.2f, 1.0f);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final g f9626i = new g(2, 0.06f, 2.0f, 0.03f, 0.2f, 1.0f);
    public static final g j = new g(2, 0.4f, 2.0f, 0.6f, 1.0f, 2.0f);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final g f9627k = new g(2, 0.12f, 2.0f, 0.18f, 1.0f, 2.0f);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final g f9628l = new g(1, 0.4f, 2.0f, 0.2f, 0.2f, 1.0f);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final g f9629m = new g(1, 0.12f, 2.0f, 0.06f, 0.2f, 1.0f);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final g f9630n = new g(1, 0.4f, 2.0f, 0.1f, 0.2f, 1.0f);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final g f9631o = new g(1, 0.12f, 2.0f, 0.03f, 0.2f, 1.0f);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final g f9632p = new g(1, 0.6f, 2.0f, 0.4f, 0.2f, 1.0f);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final g f9633q = new g(1, 0.18f, 2.0f, 0.12f, 0.2f, 1.0f);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final g f9634r = new g(1, 0.6f, 2.0f, 0.2f, 0.2f, 1.0f);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final g f9635s = new g(1, 0.18f, 2.0f, 0.06f, 0.2f, 1.0f);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final g f9636t = new g(1, 0.6f, 2.0f, 0.6f, 0.2f, 1.0f);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final g f9637u = new g(1, 0.18f, 2.0f, 0.18f, 0.2f, 1.0f);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final g f9638v = new g(2, 0.6f, 2.0f, 0.1f, 0.2f, 1.0f);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final g f9639w = new g(2, 0.18f, 2.0f, 0.03f, 0.2f, 1.0f);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final g f9640x = new g(2, 0.4f, 2.0f, 0.6f, 1.0f, 2.0f);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final g f9641y = new g(2, 0.12f, 2.0f, 0.18f, 1.0f, 2.0f);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final g f9642z = new g(1, 0.4f, 2.0f, 0.2f, 0.2f, 1.0f);
    public static final g A = new g(1, 0.12f, 2.0f, 0.06f, 0.2f, 1.0f);
    public static final g B = new g(1, 0.4f, 2.0f, 0.1f, 0.2f, 1.0f);
    public static final g C = new g(1, 0.12f, 2.0f, 0.03f, 0.2f, 1.0f);

    public static final boolean a(int i7, int i10) {
        int i11 = D;
        if (i11 == -1) {
            try {
                i11 = OplusBuild.VERSION.SDK_VERSION;
            } catch (NoClassDefFoundError e10) {
                String message = e10.getMessage();
                if (message != null) {
                    Log.e("COUIEffectVersionUtil", message);
                }
                i11 = 0;
            }
            D = i11;
        }
        return i11 > i7 || (i11 == i7 && OplusBuild.VERSION.SDK_SUB_VERSION >= i10);
    }

    public static b b(Context context, c cVar) {
        ka.i.e(context, "context");
        switch (cVar.ordinal()) {
            case 0:
                return d.f9577b;
            case 1:
                return d(context) ? d.f9583i : d.f9578c;
            case 2:
                return d(context) ? d.j : d.d;
            case 3:
                return d(context) ? d.f9584k : d.f9579e;
            case 4:
                return d(context) ? d.f9585l : d.f9580f;
            case 5:
                return d(context) ? d.f9586m : d.f9581g;
            case 6:
                return d.f9582h;
            default:
                throw new a1.c();
        }
    }

    public static final boolean c() {
        return a(40, 2);
    }

    public static boolean d(Context context) {
        return 32 == (context.getResources().getConfiguration().uiMode & 48);
    }

    public static boolean e(Context context, a aVar) {
        return aVar.f9565a == 0.0f && aVar.a(context) == 0 && aVar.b(context) == 0;
    }

    public static void f(View view, RenderEffect renderEffect) {
        String message;
        String message2;
        try {
            OplusViewBackgroundRenderEffect.setBackgroundRenderEffect(renderEffect, view);
        } catch (NoClassDefFoundError e10) {
            if (!e.f9587a || (message2 = e10.getMessage()) == null) {
                return;
            }
            Log.e("COUIMaterialBlurEffect", message2);
        } catch (NoSuchMethodError e11) {
            if (!e.f9587a || (message = e11.getMessage()) == null) {
                return;
            }
            Log.e("COUIMaterialBlurEffect", message);
        }
    }

    public static void g(View view, float f2, int i7, BlendMode blendMode, int i10, BlendMode blendMode2) {
        ka.i.e(view, "view");
        ka.i.e(blendMode, "blendModeLayer1");
        ka.i.e(blendMode2, "blendModeLayer2");
        if (a(33, 34)) {
            RenderEffect renderEffectCreateBlurEffect = RenderEffect.createBlurEffect(f2, f2, Shader.TileMode.MIRROR);
            ka.i.d(renderEffectCreateBlurEffect, "createBlurEffect(...)");
            RenderEffect renderEffectCreateColorFilterEffect = RenderEffect.createColorFilterEffect(new BlendModeColorFilter(i7, blendMode), renderEffectCreateBlurEffect);
            ka.i.d(renderEffectCreateColorFilterEffect, "createColorFilterEffect(...)");
            RenderEffect renderEffectCreateColorFilterEffect2 = RenderEffect.createColorFilterEffect(new BlendModeColorFilter(i10, blendMode2), renderEffectCreateColorFilterEffect);
            ka.i.d(renderEffectCreateColorFilterEffect2, "createColorFilterEffect(...)");
            f(view, renderEffectCreateColorFilterEffect2);
        }
    }

    public static void h(View view, a aVar) {
        ka.i.e(view, "view");
        ka.i.e(aVar, com.heytap.mcssdk.constant.b.D);
        Context context = view.getContext();
        ka.i.d(context, "getContext(...)");
        if (e(context, aVar) && a(33, 34)) {
            f(view, null);
            return;
        }
        ka.i.d(view.getContext(), "getContext(...)");
        int iA = aVar.a(view.getContext());
        int iB = aVar.b(view.getContext());
        g(view, aVar.f9565a, iA, aVar.f9566b, iB, aVar.f9567c);
    }
}
