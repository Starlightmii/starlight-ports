package androidx.fragment.app;

import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e1 f1654a = new e1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g1 f1655b;

    static {
        g1 g1Var = null;
        try {
            g1Var = (g1) androidx.transition.n.class.getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        f1655b = g1Var;
    }

    public static void a(ArrayList arrayList, int i7) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((View) arrayList.get(size)).setVisibility(i7);
        }
    }
}
