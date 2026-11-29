package ba;

import aa.f;
import aa.k;
import ja.p;
import ka.r;
import ra.i;

/* JADX INFO: loaded from: classes.dex */
public final class c extends ca.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p f2648b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f2649c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(f fVar, k kVar, p pVar, f fVar2) {
        super(fVar, kVar);
        this.f2648b = pVar;
        this.f2649c = fVar2;
    }

    @Override // ca.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i7 = this.f2647a;
        if (i7 != 0) {
            if (i7 != 1) {
                throw new IllegalStateException("This coroutine had already completed");
            }
            this.f2647a = 2;
            i.n(obj);
            return obj;
        }
        this.f2647a = 1;
        i.n(obj);
        p pVar = this.f2648b;
        ka.i.c(pVar, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1>, kotlin.Any?>");
        r.b(2, pVar);
        return pVar.invoke(this.f2649c, this);
    }
}
