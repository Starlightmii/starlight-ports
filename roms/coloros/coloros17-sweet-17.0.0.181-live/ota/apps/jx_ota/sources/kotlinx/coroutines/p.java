package kotlinx.coroutines;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f11199a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f11200b;
    public final sf.d c;
    public final Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Throwable f11201e;

    public p(Object obj, f fVar, sf.d dVar, Object obj2, Throwable th) {
        this.f11199a = obj;
        this.f11200b = fVar;
        this.c = dVar;
        this.d = obj2;
        this.f11201e = th;
    }

    public static p a(p pVar, f fVar, CancellationException cancellationException, int i9) {
        Object obj = pVar.f11199a;
        if ((i9 & 2) != 0) {
            fVar = pVar.f11200b;
        }
        f fVar2 = fVar;
        sf.d dVar = pVar.c;
        Object obj2 = pVar.d;
        Throwable th = cancellationException;
        if ((i9 & 16) != 0) {
            th = pVar.f11201e;
        }
        pVar.getClass();
        return new p(obj, fVar2, dVar, obj2, th);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return kotlin.jvm.internal.j.b(this.f11199a, pVar.f11199a) && kotlin.jvm.internal.j.b(this.f11200b, pVar.f11200b) && kotlin.jvm.internal.j.b(this.c, pVar.c) && kotlin.jvm.internal.j.b(this.d, pVar.d) && kotlin.jvm.internal.j.b(this.f11201e, pVar.f11201e);
    }

    public final int hashCode() {
        Object obj = this.f11199a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        f fVar = this.f11200b;
        int iHashCode2 = (iHashCode + (fVar == null ? 0 : fVar.hashCode())) * 31;
        sf.d dVar = this.c;
        int iHashCode3 = (iHashCode2 + (dVar == null ? 0 : dVar.hashCode())) * 31;
        Object obj2 = this.d;
        int iHashCode4 = (iHashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.f11201e;
        return iHashCode4 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.f11199a + ", cancelHandler=" + this.f11200b + ", onCancellation=" + this.c + ", idempotentResume=" + this.d + ", cancelCause=" + this.f11201e + ')';
    }

    public /* synthetic */ p(Object obj, f fVar, sf.d dVar, CancellationException cancellationException, int i9) {
        this(obj, (i9 & 2) != 0 ? null : fVar, (i9 & 4) != 0 ? null : dVar, (Object) null, (i9 & 16) != 0 ? null : cancellationException);
    }
}
