package ra;

import ja.p;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class h implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8712b;

    public /* synthetic */ h(int i7, Object obj) {
        this.f8711a = i7;
        this.f8712b = obj;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [ca.h, ja.p] */
    @Override // ra.d
    public final Iterator iterator() {
        switch (this.f8711a) {
            case 0:
                ?? r5 = (ca.h) this.f8712b;
                e eVar = new e();
                eVar.f8710c = x1.j.c(eVar, eVar, r5);
                return eVar;
            case 1:
                return (Iterator) this.f8712b;
            default:
                return ((List) this.f8712b).iterator();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public h(p pVar) {
        this.f8711a = 0;
        this.f8712b = (ca.h) pVar;
    }
}
