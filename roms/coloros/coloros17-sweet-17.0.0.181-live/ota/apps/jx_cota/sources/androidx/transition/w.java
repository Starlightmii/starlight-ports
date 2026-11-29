package androidx.transition;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class w extends v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l.b f2208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x f2209b;

    public w(x xVar, l.b bVar) {
        this.f2209b = xVar;
        this.f2208a = bVar;
    }

    @Override // androidx.transition.t
    public final void e(u uVar) {
        ((ArrayList) this.f2208a.getOrDefault(this.f2209b.f2211b, null)).remove(uVar);
        uVar.removeListener(this);
    }
}
