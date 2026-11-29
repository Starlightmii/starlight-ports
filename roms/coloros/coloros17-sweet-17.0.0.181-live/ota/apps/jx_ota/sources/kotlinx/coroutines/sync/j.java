package kotlinx.coroutines.sync;

import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlinx.coroutines.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class j extends q {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AtomicReferenceArray f11251e;

    public j(long j2, j jVar, int i9) {
        super(j2, jVar, i9);
        this.f11251e = new AtomicReferenceArray(i.f11250f);
    }

    @Override // kotlinx.coroutines.internal.q
    public final int g() {
        return i.f11250f;
    }

    @Override // kotlinx.coroutines.internal.q
    public final void h(int i9, kotlin.coroutines.i iVar) {
        this.f11251e.set(i9, i.f11249e);
        i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.c + ", hashCode=" + hashCode() + ']';
    }
}
