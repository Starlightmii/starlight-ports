package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public abstract class ng {
    public static WeakHashMap a;

    static {
        new AtomicInteger(1);
        a = null;
        new WeakHashMap();
    }

    public static tg a(View view) {
        if (a == null) {
            a = new WeakHashMap();
        }
        tg tgVar = (tg) a.get(view);
        if (tgVar != null) {
            return tgVar;
        }
        tg tgVar2 = new tg();
        tgVar2.a = new WeakReference(view);
        a.put(view, tgVar2);
        return tgVar2;
    }

    public static void b(ViewGroup viewGroup, d0 d0Var) {
        if (d0Var == null && (viewGroup.getAccessibilityDelegate() instanceof c0)) {
            d0Var = new d0();
        }
        viewGroup.setAccessibilityDelegate(d0Var == null ? null : d0Var.b);
    }
}
