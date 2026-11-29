package wa;

import ka.o;
import ra.i;
import w9.k;

/* JADX INFO: loaded from: classes.dex */
public final class c implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f10221a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f10222b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f10223c;

    public c(d dVar, o oVar, f fVar) {
        this.f10221a = dVar;
        this.f10222b = oVar;
        this.f10223c = fVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // wa.f
    public final Object emit(Object obj, aa.f fVar) throws Throwable {
        b bVar;
        if (fVar instanceof b) {
            bVar = (b) fVar;
            int i7 = bVar.f10220c;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                bVar.f10220c = i7 - Integer.MIN_VALUE;
            } else {
                bVar = new b(this, fVar);
            }
        } else {
            bVar = new b(this, fVar);
        }
        Object obj2 = bVar.f10218a;
        ba.a aVar = ba.a.f2642a;
        int i10 = bVar.f10220c;
        k kVar = k.f10214a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i.n(obj2);
            return kVar;
        }
        i.n(obj2);
        this.f10221a.getClass();
        o oVar = this.f10222b;
        Object obj3 = oVar.f6748a;
        if (obj3 == xa.c.f10721a || !ka.i.a(obj3, obj)) {
            oVar.f6748a = obj;
            bVar.f10220c = 1;
            if (this.f10223c.emit(obj, bVar) == aVar) {
                return aVar;
            }
        }
        return kVar;
    }
}
