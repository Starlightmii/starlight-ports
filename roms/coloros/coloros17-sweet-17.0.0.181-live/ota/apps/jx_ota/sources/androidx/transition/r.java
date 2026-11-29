package androidx.transition;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class r extends q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k.b f2320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s f2321b;

    public r(s sVar, k.b bVar) {
        this.f2321b = sVar;
        this.f2320a = bVar;
    }

    @Override // androidx.transition.o
    public final void e(p pVar) {
        ((ArrayList) this.f2320a.getOrDefault(this.f2321b.f2323b, null)).remove(pVar);
        pVar.removeListener(this);
    }
}
