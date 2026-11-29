package androidx.window.area;

import android.app.Activity;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d;
import kotlin.n;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.y;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/y;", "Lkotlin/n;", "<anonymous>", "(Lkotlinx/coroutines/y;)V"}, k = 3, mv = {1, 8, 0})
@nf.c(c = "androidx.window.area.WindowAreaControllerImpl$presentContentOnWindowArea$2", f = "WindowAreaControllerImpl.kt", l = {252}, m = "invokeSuspend")
final class WindowAreaControllerImpl$presentContentOnWindowArea$2 extends SuspendLambda implements sf.c {
    final /* synthetic */ Activity $activity;
    final /* synthetic */ Executor $executor;
    final /* synthetic */ WindowAreaPresentationSessionCallback $windowAreaPresentationSessionCallback;
    int label;
    final /* synthetic */ WindowAreaControllerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WindowAreaControllerImpl$presentContentOnWindowArea$2(WindowAreaControllerImpl windowAreaControllerImpl, Activity activity, Executor executor, WindowAreaPresentationSessionCallback windowAreaPresentationSessionCallback, kotlin.coroutines.c<? super WindowAreaControllerImpl$presentContentOnWindowArea$2> cVar) {
        super(2, cVar);
        this.this$0 = windowAreaControllerImpl;
        this.$activity = activity;
        this.$executor = executor;
        this.$windowAreaPresentationSessionCallback = windowAreaPresentationSessionCallback;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<n> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new WindowAreaControllerImpl$presentContentOnWindowArea$2(this.this$0, this.$activity, this.$executor, this.$windowAreaPresentationSessionCallback, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i9 = this.label;
        if (i9 == 0) {
            d.b(obj);
            WindowAreaControllerImpl windowAreaControllerImpl = this.this$0;
            windowAreaControllerImpl.getClass();
            kotlinx.coroutines.flow.b bVar = new kotlinx.coroutines.flow.b(new WindowAreaControllerImpl$windowAreaInfos$1(windowAreaControllerImpl, null), EmptyCoroutineContext.INSTANCE, -2, BufferOverflow.SUSPEND);
            this.label = 1;
            if (h.d(bVar, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            d.b(obj);
        }
        WindowAreaControllerImpl windowAreaControllerImpl2 = this.this$0;
        Activity activity = this.$activity;
        Executor executor = this.$executor;
        WindowAreaPresentationSessionCallback windowAreaPresentationSessionCallback = this.$windowAreaPresentationSessionCallback;
        String str = WindowAreaControllerImpl.f2425b;
        windowAreaControllerImpl2.e(activity, executor, windowAreaPresentationSessionCallback);
        return n.f10928a;
    }

    @Override // sf.c
    public final Object invoke(y yVar, kotlin.coroutines.c<? super n> cVar) {
        return ((WindowAreaControllerImpl$presentContentOnWindowArea$2) create(yVar, cVar)).invokeSuspend(n.f10928a);
    }
}
