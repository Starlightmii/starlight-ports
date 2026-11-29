package com.oplus.drs.track.routing.remote;

import com.oplus.drs.rom.sdk.comm.e;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d;
import kotlin.jvm.internal.j;
import kotlin.n;
import kotlinx.coroutines.y;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/y;", "Lkotlin/n;", "<anonymous>", "(Lkotlinx/coroutines/y;)V"}, k = 3, mv = {1, 7, 1})
@nf.c(c = "com.oplus.drs.track.routing.remote.RemoteTrackApiImpl$registerLifecycleObserver$action$1$1$onStateChanged$1", f = "RemoteTrackApiImpl.kt", l = {}, m = "invokeSuspend")
final class RemoteTrackApiImpl$registerLifecycleObserver$action$1$1$onStateChanged$1 extends SuspendLambda implements sf.c {
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RemoteTrackApiImpl$registerLifecycleObserver$action$1$1$onStateChanged$1(c cVar, kotlin.coroutines.c<? super RemoteTrackApiImpl$registerLifecycleObserver$action$1$1$onStateChanged$1> cVar2) {
        super(2, cVar2);
        this.this$0 = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<n> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new RemoteTrackApiImpl$registerLifecycleObserver$action$1$1$onStateChanged$1(this.this$0, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        d.b(obj);
        try {
            e eVar = this.this$0.f7882p;
            if (eVar != null) {
                eVar.b();
                return n.f10928a;
            }
            j.n("drsTrack");
            throw null;
        } catch (Exception e3) {
            com.oplus.drs.rom.sdk.comm.log.c.c("DRSTrackImpl", "background upload failed", e3, new Object[0]);
        }
    }

    @Override // sf.c
    public final Object invoke(y yVar, kotlin.coroutines.c<? super n> cVar) {
        return ((RemoteTrackApiImpl$registerLifecycleObserver$action$1$1$onStateChanged$1) create(yVar, cVar)).invokeSuspend(n.f10928a);
    }
}
