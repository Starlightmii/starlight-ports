package ba;

import aa.f;
import ca.g;
import ja.p;
import ka.r;
import ra.i;

/* JADX INFO: loaded from: classes.dex */
public final class b extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2644a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p f2645b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f2646c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(f fVar, f fVar2, p pVar) {
        super(fVar);
        this.f2645b = pVar;
        this.f2646c = fVar2;
    }

    @Override // ca.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i7 = this.f2644a;
        if (i7 != 0) {
            if (i7 != 1) {
                throw new IllegalStateException("This coroutine had already completed");
            }
            this.f2644a = 2;
            i.n(obj);
            return obj;
        }
        this.f2644a = 1;
        i.n(obj);
        p pVar = this.f2645b;
        ka.i.c(pVar, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1>, kotlin.Any?>");
        r.b(2, pVar);
        return pVar.invoke(this.f2646c, this);
    }
}
