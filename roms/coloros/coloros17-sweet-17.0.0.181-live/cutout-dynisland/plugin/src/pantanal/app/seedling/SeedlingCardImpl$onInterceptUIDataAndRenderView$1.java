package pantanal.app.seedling;

import com.oplus.systemui.plugins.r8.AbstractC0212gk;
import com.oplus.systemui.plugins.r8.InterfaceC0172f8;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import pantanal.app.bean.PantanalUIData;

/* JADX INFO: loaded from: classes2.dex */
@DebugMetadata(c = "pantanal.app.seedling.SeedlingCardImpl$onInterceptUIDataAndRenderView$1", f = "SeedlingCardImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class SeedlingCardImpl$onInterceptUIDataAndRenderView$1 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
    final /* synthetic */ PantanalUIData $cardUIData;
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SeedlingCardImpl$onInterceptUIDataAndRenderView$1(b bVar, PantanalUIData pantanalUIData, Continuation continuation) {
        super(2, continuation);
        this.this$0 = bVar;
        this.$cardUIData = pantanalUIData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SeedlingCardImpl$onInterceptUIDataAndRenderView$1(this.this$0, this.$cardUIData, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
        return ((SeedlingCardImpl$onInterceptUIDataAndRenderView$1) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.b.b(obj);
        AbstractC0212gk.a("panta:sdk:SeedlingCardImpl.handleReceiveUIData " + this.this$0.g);
        this.this$0.f(this.$cardUIData);
        AbstractC0212gk.b();
        return Unit.a;
    }
}
