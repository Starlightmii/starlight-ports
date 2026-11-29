package kotlinx.coroutines.flow;

import kotlinx.coroutines.channels.BufferOverflow;

/* JADX INFO: loaded from: classes2.dex */
public final class d2 implements o2, f, kotlinx.coroutines.flow.internal.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p2 f11074a;

    public d2(p2 p2Var) {
        this.f11074a = p2Var;
    }

    @Override // kotlinx.coroutines.flow.internal.o
    public final f a(kotlin.coroutines.i iVar, int i9, BufferOverflow bufferOverflow) {
        if (((i9 < 0 || i9 >= 2) && i9 != -2) || bufferOverflow != BufferOverflow.DROP_OLDEST) {
            return ((i9 == 0 || i9 == -3) && bufferOverflow == BufferOverflow.SUSPEND) ? this : new kotlinx.coroutines.flow.internal.g(this, iVar, i9, bufferOverflow);
        }
        return this;
    }

    @Override // kotlinx.coroutines.flow.f
    public final Object collect(g gVar, kotlin.coroutines.c cVar) {
        return this.f11074a.collect(gVar, cVar);
    }

    @Override // kotlinx.coroutines.flow.o2
    public final Object getValue() {
        return this.f11074a.getValue();
    }
}
