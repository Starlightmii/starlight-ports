package kotlinx.coroutines.flow.internal;

/* JADX INFO: loaded from: classes2.dex */
public final class m implements kotlin.coroutines.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.coroutines.i f11105a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Throwable f11106b;

    public m(kotlin.coroutines.i iVar, Throwable th) {
        this.f11105a = iVar;
        this.f11106b = th;
    }

    @Override // kotlin.coroutines.i
    public final Object fold(Object obj, sf.c cVar) {
        return this.f11105a.fold(obj, cVar);
    }

    @Override // kotlin.coroutines.i
    public final kotlin.coroutines.g get(kotlin.coroutines.h hVar) {
        return this.f11105a.get(hVar);
    }

    @Override // kotlin.coroutines.i
    public final kotlin.coroutines.i minusKey(kotlin.coroutines.h hVar) {
        return this.f11105a.minusKey(hVar);
    }

    @Override // kotlin.coroutines.i
    public final kotlin.coroutines.i plus(kotlin.coroutines.i iVar) {
        return this.f11105a.plus(iVar);
    }
}
