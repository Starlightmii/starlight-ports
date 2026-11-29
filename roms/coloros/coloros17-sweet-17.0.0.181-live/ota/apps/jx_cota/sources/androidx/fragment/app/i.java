package androidx.fragment.app;

import android.graphics.Rect;
import android.util.Log;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1530a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1531b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1532c;

    public i(g1 g1Var, View view, Rect rect) {
        this.f1531b = view;
        this.f1532c = rect;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1530a) {
            case 0:
                g1.g((View) this.f1531b, (Rect) this.f1532c);
                break;
            default:
                ((l) this.f1531b).a();
                if (p0.G(2)) {
                    Log.v("FragmentManager", "Transition for operation " + ((k1) this.f1532c) + "has completed");
                }
                break;
        }
    }

    public i(l lVar, k1 k1Var) {
        this.f1531b = lVar;
        this.f1532c = k1Var;
    }
}
