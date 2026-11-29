package kotlinx.coroutines;

/* JADX INFO: loaded from: classes2.dex */
public final class s1 implements kotlin.coroutines.g, kotlin.coroutines.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s1 f11211a = new s1();

    @Override // kotlin.coroutines.i
    public final Object fold(Object obj, sf.c operation) {
        kotlin.jvm.internal.j.g(operation, "operation");
        return operation.invoke(obj, this);
    }

    @Override // kotlin.coroutines.i
    public final kotlin.coroutines.g get(kotlin.coroutines.h hVar) {
        return kotlin.coroutines.f.a(this, hVar);
    }

    @Override // kotlin.coroutines.g
    public final kotlin.coroutines.h getKey() {
        return this;
    }

    @Override // kotlin.coroutines.i
    public final kotlin.coroutines.i minusKey(kotlin.coroutines.h hVar) {
        return kotlin.coroutines.f.b(this, hVar);
    }

    @Override // kotlin.coroutines.i
    public final kotlin.coroutines.i plus(kotlin.coroutines.i iVar) {
        return kotlin.coroutines.f.c(iVar, this);
    }
}
