package u3;

import android.animation.ArgbEvaluator;
import android.content.Context;
import android.util.Log;
import android.view.View;
import com.coui.appcompat.searchview.SearchBarBackgroundView;
import com.oplus.view.material.OplusMaterialBaseParams;
import com.oplus.view.material.OplusMaterialCornerParams;
import com.oplus.view.material.OplusMaterialUtil;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f9587a = Log.isLoggable("COUIMaterialEffect", 3);

    public static final void a(SearchBarBackgroundView searchBarBackgroundView, OplusMaterialBaseParams oplusMaterialBaseParams) {
        String message;
        String message2;
        ka.i.e(oplusMaterialBaseParams, com.heytap.mcssdk.constant.b.D);
        boolean zC = k.c();
        boolean z10 = f9587a;
        if (!zC) {
            if (z10) {
                Log.w("COUIMaterialEffect", "Material version check failed!");
                return;
            }
            return;
        }
        try {
            OplusMaterialUtil.setBaseParams(searchBarBackgroundView, oplusMaterialBaseParams);
        } catch (NoClassDefFoundError e10) {
            if (!z10 || (message2 = e10.getMessage()) == null) {
                return;
            }
            Log.e("COUIMaterialEffect", message2);
        } catch (NoSuchMethodError e11) {
            if (!z10 || (message = e11.getMessage()) == null) {
                return;
            }
            Log.e("COUIMaterialEffect", message);
        }
    }

    public static final void b(View view, OplusMaterialCornerParams oplusMaterialCornerParams) {
        String message;
        String message2;
        ka.i.e(view, "view");
        ka.i.e(oplusMaterialCornerParams, com.heytap.mcssdk.constant.b.D);
        boolean zC = k.c();
        boolean z10 = f9587a;
        if (!zC) {
            if (z10) {
                Log.w("COUIMaterialEffect", "Material version check failed!");
                return;
            }
            return;
        }
        try {
            OplusMaterialUtil.setCornerParams(view, oplusMaterialCornerParams);
        } catch (NoClassDefFoundError e10) {
            if (!z10 || (message2 = e10.getMessage()) == null) {
                return;
            }
            Log.e("COUIMaterialEffect", message2);
        } catch (NoSuchMethodError e11) {
            if (!z10 || (message = e11.getMessage()) == null) {
                return;
            }
            Log.e("COUIMaterialEffect", message);
        }
    }

    public static final void c(View view, c cVar) {
        ka.i.e(view, "view");
        if (!k.c()) {
            if (f9587a) {
                Log.w("COUIMaterialEffect", "Material version check failed!");
            }
        } else {
            ArgbEvaluator argbEvaluator = d.f9576a;
            Context context = view.getContext();
            ka.i.d(context, "getContext(...)");
            k.h(view, k.b(context, cVar));
        }
    }

    public static final void d(View view, j jVar) {
        ka.i.e(view, "view");
        if (k.c()) {
            i.g(view, jVar);
        } else if (f9587a) {
            Log.w("COUIMaterialEffect", "Material version check failed!");
        }
    }
}
