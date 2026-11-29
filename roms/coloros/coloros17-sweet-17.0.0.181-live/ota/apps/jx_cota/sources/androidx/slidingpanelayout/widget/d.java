package androidx.slidingpanelayout.widget;

import android.app.Activity;
import ja.p;
import ta.r;

/* JADX INFO: loaded from: classes.dex */
public final class d extends ca.i implements p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2135b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f2136c;
    public final /* synthetic */ Activity d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar, Activity activity, aa.f fVar) {
        super(fVar);
        this.f2136c = eVar;
        this.d = activity;
    }

    @Override // ca.a
    public final aa.f create(Object obj, aa.f fVar) {
        return new d(this.f2136c, this.d, fVar);
    }

    @Override // ja.p
    public final Object invoke(Object obj, Object obj2) {
        return ((d) create((r) obj, (aa.f) obj2)).invokeSuspend(w9.k.f10214a);
    }

    @Override // ca.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        ba.a aVar = ba.a.f2642a;
        int i7 = this.f2135b;
        if (i7 == 0) {
            ra.i.n(obj);
            e eVar = this.f2136c;
            wa.d dVar = new wa.d(new q8.b(2, eVar.f2137a.a(this.d), eVar));
            a aVar2 = new a(eVar);
            this.f2135b = 1;
            if (dVar.collect(aVar2, this) == aVar) {
                return aVar;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ra.i.n(obj);
        }
        return w9.k.f10214a;
    }
}
