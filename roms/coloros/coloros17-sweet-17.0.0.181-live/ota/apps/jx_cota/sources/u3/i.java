package u3;

import android.content.Context;
import android.util.Log;
import android.view.View;
import com.oplus.view.material.OplusMaterialEdgeParams;
import com.oplus.view.material.OplusMaterialShadowParams;
import com.oplus.view.material.OplusMaterialUtil;

/* JADX INFO: loaded from: classes.dex */
public abstract class i {
    public static float a(float f2, float f10, float f11) {
        return okio.a.c(f10, f2, f11, f2);
    }

    public static OplusMaterialEdgeParams b(Context context, g gVar) {
        return new OplusMaterialEdgeParams(gVar.f9605a, gVar.a(context), gVar.f9606b, 0.0f);
    }

    public static OplusMaterialShadowParams c(g gVar) {
        return new OplusMaterialShadowParams(gVar.f9605a, gVar.f9609f, gVar.d, gVar.f9608e);
    }

    public static g d(Context context, j jVar) {
        ka.i.e(context, "context");
        switch (jVar.ordinal()) {
            case 0:
                return k.f9619a;
            case 1:
                return e(context) ? k.f9632p : k.f9620b;
            case 2:
                return e(context) ? k.f9633q : k.f9621c;
            case 3:
                return e(context) ? k.f9634r : k.d;
            case 4:
                return e(context) ? k.f9635s : k.f9622e;
            case 5:
                return e(context) ? k.f9636t : k.f9623f;
            case 6:
                return e(context) ? k.f9637u : k.f9624g;
            case 7:
                return e(context) ? k.f9638v : k.f9625h;
            case 8:
                return e(context) ? k.f9639w : k.f9626i;
            case 9:
                return e(context) ? k.f9640x : k.j;
            case 10:
                return e(context) ? k.f9641y : k.f9627k;
            case 11:
                return e(context) ? k.f9642z : k.f9628l;
            case 12:
                return e(context) ? k.A : k.f9629m;
            case 13:
                return e(context) ? k.B : k.f9630n;
            case 14:
                return e(context) ? k.C : k.f9631o;
            default:
                throw new a1.c();
        }
    }

    public static boolean e(Context context) {
        return 32 == (context.getResources().getConfiguration().uiMode & 48);
    }

    public static void f(View view, g gVar, g gVar2, float f2) {
        String message;
        String message2;
        ka.i.e(view, "view");
        if (k.c()) {
            Context context = view.getContext();
            float fA = a(gVar.f9606b, gVar2.f9606b, f2);
            ka.i.b(context);
            float fA2 = a(gVar.a(context), gVar2.a(context), f2);
            float fA3 = a(0.0f, 0.0f, f2);
            float fA4 = a(gVar.d, gVar2.d, f2);
            float fA5 = a(gVar.f9608e, gVar2.f9608e, f2);
            float fA6 = a(gVar.f9609f, gVar2.f9609f, f2);
            Context context2 = view.getContext();
            ka.i.d(context2, "getContext(...)");
            h hVar = new h(context2, gVar);
            hVar.a(gVar.f9605a, fA, fA2, fA3, fA4, fA5, fA6);
            try {
                OplusMaterialUtil.setEdgeParams(view, hVar.f9610a);
                OplusMaterialUtil.setShadowParams(view, hVar.f9611b);
            } catch (NoClassDefFoundError e10) {
                if (!e.f9587a || (message2 = e10.getMessage()) == null) {
                    return;
                }
                Log.e("COUIMaterialEffect", message2);
            } catch (NoSuchMethodError e11) {
                if (!e.f9587a || (message = e11.getMessage()) == null) {
                    return;
                }
                Log.e("COUIMaterialEffect", message);
            }
        }
    }

    public static void g(View view, j jVar) {
        String message;
        String message2;
        ka.i.e(view, "view");
        if (k.c()) {
            try {
                Context context = view.getContext();
                ka.i.d(context, "getContext(...)");
                OplusMaterialUtil.setEdgeParams(view, b(context, d(context, jVar)));
                Context context2 = view.getContext();
                ka.i.d(context2, "getContext(...)");
                OplusMaterialUtil.setShadowParams(view, c(d(context2, jVar)));
            } catch (NoClassDefFoundError e10) {
                if (!e.f9587a || (message2 = e10.getMessage()) == null) {
                    return;
                }
                Log.e("COUIMaterialEffect", message2);
            } catch (NoSuchMethodError e11) {
                if (!e.f9587a || (message = e11.getMessage()) == null) {
                    return;
                }
                Log.e("COUIMaterialEffect", message);
            }
        }
    }
}
