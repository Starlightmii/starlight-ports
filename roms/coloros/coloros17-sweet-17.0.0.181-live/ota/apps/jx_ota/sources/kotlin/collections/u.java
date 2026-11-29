package kotlin.collections;

import java.util.Iterator;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;

/* JADX INFO: loaded from: classes2.dex */
public final class u implements kotlin.sequences.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10875a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f10876b;

    public /* synthetic */ u(Object obj, int i9) {
        this.f10875a = i9;
        this.f10876b = obj;
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [kotlin.coroutines.jvm.internal.RestrictedSuspendLambda, sf.c] */
    @Override // kotlin.sequences.j
    public final Iterator iterator() {
        switch (this.f10875a) {
            case 0:
                return ((Iterable) this.f10876b).iterator();
            case 1:
                return new kotlin.io.c(this);
            case 2:
                ?? r1 = (RestrictedSuspendLambda) this.f10876b;
                kotlin.sequences.k kVar = new kotlin.sequences.k();
                kVar.d = v6.a.n(r1, kVar, kVar);
                return kVar;
            default:
                return (Iterator) this.f10876b;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public u(sf.c cVar) {
        this.f10875a = 2;
        this.f10876b = (RestrictedSuspendLambda) cVar;
    }
}
