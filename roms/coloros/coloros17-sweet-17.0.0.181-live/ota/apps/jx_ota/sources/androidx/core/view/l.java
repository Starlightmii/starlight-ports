package androidx.core.view;

import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.Lifecycle$State;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l implements androidx.lifecycle.w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1393b;
    public final /* synthetic */ Object c;

    public /* synthetic */ l(int i9, Object obj, Object obj2) {
        this.f1392a = i9;
        this.f1393b = obj;
        this.c = obj2;
    }

    @Override // androidx.lifecycle.w
    public final void onStateChanged(androidx.lifecycle.y yVar, Lifecycle$Event lifecycle$Event) {
        switch (this.f1392a) {
            case 0:
                o oVar = (o) this.f1393b;
                oVar.getClass();
                Lifecycle$State lifecycle$State = (Lifecycle$State) this.c;
                Lifecycle$Event lifecycle$EventUpTo = Lifecycle$Event.upTo(lifecycle$State);
                Runnable runnable = oVar.f1402a;
                CopyOnWriteArrayList copyOnWriteArrayList = oVar.f1403b;
                if (lifecycle$Event == lifecycle$EventUpTo) {
                    copyOnWriteArrayList.add(null);
                    runnable.run();
                    return;
                } else if (lifecycle$Event == Lifecycle$Event.ON_DESTROY) {
                    oVar.a();
                    return;
                } else {
                    if (lifecycle$Event == Lifecycle$Event.downFrom(lifecycle$State)) {
                        copyOnWriteArrayList.remove((Object) null);
                        runnable.run();
                        return;
                    }
                    return;
                }
            default:
                androidx.lifecycle.s this$0 = (androidx.lifecycle.s) this.f1393b;
                kotlin.jvm.internal.j.g(this$0, "this$0");
                kotlinx.coroutines.w0 w0Var = (kotlinx.coroutines.w0) this.c;
                if (((androidx.lifecycle.b0) yVar.getLifecycle()).c == Lifecycle$State.DESTROYED) {
                    w0Var.b(null);
                    this$0.a();
                    return;
                }
                int iCompareTo = ((androidx.lifecycle.b0) yVar.getLifecycle()).c.compareTo(this$0.f1852b);
                androidx.lifecycle.h hVar = this$0.c;
                if (iCompareTo < 0) {
                    hVar.f1833a = true;
                    return;
                } else {
                    if (hVar.f1833a) {
                        if (hVar.f1834b) {
                            throw new IllegalStateException("Cannot resume a finished dispatcher");
                        }
                        hVar.f1833a = false;
                        hVar.a();
                        return;
                    }
                    return;
                }
        }
    }
}
