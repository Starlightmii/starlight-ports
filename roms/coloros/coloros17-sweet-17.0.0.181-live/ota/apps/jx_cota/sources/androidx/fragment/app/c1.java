package androidx.fragment.app;

import android.transition.Transition;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class c1 implements Transition.TransitionListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f1494a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f1495b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1496c;
    public final /* synthetic */ ArrayList d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e1 f1497e;

    public c1(e1 e1Var, Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2) {
        this.f1497e = e1Var;
        this.f1494a = obj;
        this.f1495b = arrayList;
        this.f1496c = obj2;
        this.d = arrayList2;
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionCancel(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionEnd(Transition transition) {
        transition.removeListener(this);
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionPause(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionResume(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionStart(Transition transition) {
        e1 e1Var = this.f1497e;
        Object obj = this.f1494a;
        if (obj != null) {
            e1Var.t(obj, this.f1495b, null);
        }
        Object obj2 = this.f1496c;
        if (obj2 != null) {
            e1Var.t(obj2, this.d, null);
        }
    }
}
