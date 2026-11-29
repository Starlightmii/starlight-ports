package androidx.transition;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class l extends v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f2197a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f2198b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2199c;
    public final /* synthetic */ ArrayList d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n f2200e;

    public l(n nVar, Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2) {
        this.f2200e = nVar;
        this.f2197a = obj;
        this.f2198b = arrayList;
        this.f2199c = obj2;
        this.d = arrayList2;
    }

    @Override // androidx.transition.v, androidx.transition.t
    public final void b(u uVar) {
        n nVar = this.f2200e;
        Object obj = this.f2197a;
        if (obj != null) {
            nVar.t(obj, this.f2198b, null);
        }
        Object obj2 = this.f2199c;
        if (obj2 != null) {
            nVar.t(obj2, this.d, null);
        }
    }

    @Override // androidx.transition.t
    public final void e(u uVar) {
        uVar.removeListener(this);
    }
}
