package androidx.fragment.app;

import android.util.Log;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class o implements androidx.lifecycle.m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f1716a;

    public o(q qVar) {
        this.f1716a = qVar;
    }

    @Override // androidx.lifecycle.m0
    public final void onChanged(Object obj) {
        if (((androidx.lifecycle.y) obj) != null) {
            q qVar = this.f1716a;
            if (qVar.f1727f0) {
                View viewV = qVar.V();
                if (viewV.getParent() != null) {
                    throw new IllegalStateException("DialogFragment can not be attached to a container view");
                }
                if (qVar.f1731j0 != null) {
                    if (Log.isLoggable("FragmentManager", 3)) {
                        Log.d("FragmentManager", "DialogFragment " + this + " setting the content view on " + qVar.f1731j0);
                    }
                    qVar.f1731j0.setContentView(viewV);
                }
            }
        }
    }
}
