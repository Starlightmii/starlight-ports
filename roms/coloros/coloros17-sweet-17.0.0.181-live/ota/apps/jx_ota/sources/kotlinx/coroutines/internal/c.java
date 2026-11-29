package kotlinx.coroutines.internal;

import kotlinx.coroutines.y;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlin.coroutines.i f11157a;

    public c(kotlin.coroutines.i iVar) {
        this.f11157a = iVar;
    }

    @Override // kotlinx.coroutines.y
    public final kotlin.coroutines.i g() {
        return this.f11157a;
    }

    public final String toString() {
        return "CoroutineScope(coroutineContext=" + this.f11157a + ')';
    }
}
