package pantanal.decision;

import com.oplus.pantanal.log.common.ILog;
import com.oplus.systemui.plugins.r8.G8;
import com.oplus.systemui.plugins.r8.InterfaceC0172f8;
import com.oplus.systemui.plugins.r8.Oh;
import com.oplus.utrace.lib.SdkConfigData;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes2.dex */
@DebugMetadata(c = "pantanal.decision.MultiInstanceDecisionAdapter$registerMultiInstanceObserverToStaticSdk$staticObserver$1$3", f = "MultiInstanceDecisionAdapter.kt", i = {}, l = {151}, m = "invokeSuspend", n = {}, s = {})
public final class MultiInstanceDecisionAdapter$registerMultiInstanceObserverToStaticSdk$staticObserver$1$3 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $methodName;
    int label;
    final /* synthetic */ MultiInstanceDecisionAdapter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiInstanceDecisionAdapter$registerMultiInstanceObserverToStaticSdk$staticObserver$1$3(String str, MultiInstanceDecisionAdapter multiInstanceDecisionAdapter, Continuation<? super MultiInstanceDecisionAdapter$registerMultiInstanceObserverToStaticSdk$staticObserver$1$3> continuation) {
        super(2, continuation);
        this.$methodName = str;
        this.this$0 = multiInstanceDecisionAdapter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MultiInstanceDecisionAdapter$registerMultiInstanceObserverToStaticSdk$staticObserver$1$3(this.$methodName, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
        return ((MultiInstanceDecisionAdapter$registerMultiInstanceObserverToStaticSdk$staticObserver$1$3) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                b.b(obj);
                this.label = 1;
                if (G8.a(SdkConfigData.TraceCacheMetrics.DEFAULT_DB_DELAY_SEND, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                b.b(obj);
            }
            ILog.DefaultImpls.i$default(Oh.b, MultiInstanceDecisionAdapter.TAG, this.$methodName + ", start unbind ums client", false, null, false, 0, false, null, 252, null);
            BindClientHelper bindClientHelper = this.this$0.bindClientHelper;
            if (bindClientHelper != null) {
                bindClientHelper.unbindUmsClient(this.this$0.context);
            }
        } catch (CancellationException unused) {
            ILog.DefaultImpls.i$default(Oh.b, MultiInstanceDecisionAdapter.TAG, "has canceled unbind job!", false, null, false, 0, false, null, 252, null);
        } finally {
            this.this$0.unbindJob = null;
        }
        return Unit.a;
    }
}
