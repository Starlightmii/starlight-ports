package kotlin.coroutines;

import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f10885a;

    public a(h hVar) {
        this.f10885a = hVar;
    }

    @Override // kotlin.coroutines.i
    public final Object fold(Object obj, sf.c operation) {
        j.g(operation, "operation");
        return operation.invoke(obj, this);
    }

    @Override // kotlin.coroutines.i
    public g get(h hVar) {
        return f.a(this, hVar);
    }

    @Override // kotlin.coroutines.g
    public final h getKey() {
        return this.f10885a;
    }

    @Override // kotlin.coroutines.i
    public i minusKey(h hVar) {
        return f.b(this, hVar);
    }

    @Override // kotlin.coroutines.i
    public final i plus(i iVar) {
        return f.c(iVar, this);
    }
}
