package kotlinx.coroutines.flow.internal;

/* JADX INFO: loaded from: classes2.dex */
public final class v implements kotlin.coroutines.c, nf.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlin.coroutines.c f11113a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kotlin.coroutines.i f11114b;

    public v(kotlin.coroutines.c cVar, kotlin.coroutines.i iVar) {
        this.f11113a = cVar;
        this.f11114b = iVar;
    }

    @Override // nf.b
    public final nf.b getCallerFrame() {
        kotlin.coroutines.c cVar = this.f11113a;
        if (cVar instanceof nf.b) {
            return (nf.b) cVar;
        }
        return null;
    }

    @Override // kotlin.coroutines.c
    public final kotlin.coroutines.i getContext() {
        return this.f11114b;
    }

    @Override // kotlin.coroutines.c
    public final void resumeWith(Object obj) {
        this.f11113a.resumeWith(obj);
    }
}
