package ta;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f9446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z0 f9447b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ja.l f9448c;
    public final Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Throwable f9449e;

    public i(Object obj, z0 z0Var, ja.l lVar, Object obj2, Throwable th) {
        this.f9446a = obj;
        this.f9447b = z0Var;
        this.f9448c = lVar;
        this.d = obj2;
        this.f9449e = th;
    }

    public static i a(i iVar, z0 z0Var, CancellationException cancellationException, int i7) {
        Object obj = iVar.f9446a;
        if ((i7 & 2) != 0) {
            z0Var = iVar.f9447b;
        }
        z0 z0Var2 = z0Var;
        ja.l lVar = iVar.f9448c;
        Object obj2 = iVar.d;
        Throwable th = cancellationException;
        if ((i7 & 16) != 0) {
            th = iVar.f9449e;
        }
        iVar.getClass();
        return new i(obj, z0Var2, lVar, obj2, th);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return ka.i.a(this.f9446a, iVar.f9446a) && ka.i.a(this.f9447b, iVar.f9447b) && ka.i.a(this.f9448c, iVar.f9448c) && ka.i.a(this.d, iVar.d) && ka.i.a(this.f9449e, iVar.f9449e);
    }

    public final int hashCode() {
        Object obj = this.f9446a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        z0 z0Var = this.f9447b;
        int iHashCode2 = (iHashCode + (z0Var == null ? 0 : z0Var.hashCode())) * 31;
        ja.l lVar = this.f9448c;
        int iHashCode3 = (iHashCode2 + (lVar == null ? 0 : lVar.hashCode())) * 31;
        Object obj2 = this.d;
        int iHashCode4 = (iHashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.f9449e;
        return iHashCode4 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.f9446a + ", cancelHandler=" + this.f9447b + ", onCancellation=" + this.f9448c + ", idempotentResume=" + this.d + ", cancelCause=" + this.f9449e + ')';
    }

    public /* synthetic */ i(Object obj, z0 z0Var, ja.l lVar, CancellationException cancellationException, int i7) {
        this(obj, (i7 & 2) != 0 ? null : z0Var, (i7 & 4) != 0 ? null : lVar, (Object) null, (i7 & 16) != 0 ? null : cancellationException);
    }
}
