package com.oplus.drs.track.impl;

import a8.e;
import com.oplus.drs.track.StdId;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d;
import kotlin.n;
import kotlinx.coroutines.y;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/y;", "Lkotlin/n;", "<anonymous>", "(Lkotlinx/coroutines/y;)V"}, k = 3, mv = {1, 7, 1})
@nf.c(c = "com.oplus.drs.track.impl.BaseTrackImpl$getStdId$1", f = "BaseTrackImpl.kt", l = {}, m = "invokeSuspend")
final class BaseTrackImpl$getStdId$1 extends SuspendLambda implements sf.c {
    final /* synthetic */ sf.b $callback;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseTrackImpl$getStdId$1(sf.b bVar, kotlin.coroutines.c<? super BaseTrackImpl$getStdId$1> cVar) {
        super(2, cVar);
        this.$callback = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<n> create(Object obj, kotlin.coroutines.c<?> cVar) {
        BaseTrackImpl$getStdId$1 baseTrackImpl$getStdId$1 = new BaseTrackImpl$getStdId$1(this.$callback, cVar);
        baseTrackImpl$getStdId$1.L$0 = obj;
        return baseTrackImpl$getStdId$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM48constructorimpl;
        Object objM48constructorimpl2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        d.b(obj);
        try {
            objM48constructorimpl = Result.m48constructorimpl(com.oplus.drs.rom.sdk.comm.util.c.e(e.s()));
        } catch (Throwable th) {
            objM48constructorimpl = Result.m48constructorimpl(d.a(th));
        }
        if (Result.m53isFailureimpl(objM48constructorimpl)) {
            objM48constructorimpl = null;
        }
        String str = (String) objM48constructorimpl;
        try {
            objM48constructorimpl2 = Result.m48constructorimpl(com.oplus.drs.rom.sdk.comm.util.c.h(e.s()));
        } catch (Throwable th2) {
            objM48constructorimpl2 = Result.m48constructorimpl(d.a(th2));
        }
        this.$callback.invoke(new StdId(str, (String) (Result.m53isFailureimpl(objM48constructorimpl2) ? null : objM48constructorimpl2)));
        return n.f10928a;
    }

    @Override // sf.c
    public final Object invoke(y yVar, kotlin.coroutines.c<? super n> cVar) {
        return ((BaseTrackImpl$getStdId$1) create(yVar, cVar)).invokeSuspend(n.f10928a);
    }
}
