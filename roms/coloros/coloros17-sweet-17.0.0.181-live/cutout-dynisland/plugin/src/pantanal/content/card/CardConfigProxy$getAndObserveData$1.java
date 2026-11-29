package pantanal.content.card;

import com.oplus.pantanal.log.common.ILog;
import com.oplus.systemui.plugins.r8.I5;
import com.oplus.systemui.plugins.r8.InterfaceC0172f8;
import com.oplus.systemui.plugins.r8.Oh;
import kotlin.Result;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes2.dex */
@DebugMetadata(c = "pantanal.content.card.CardConfigProxy$getAndObserveData$1", f = "CardConfigProxy.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class CardConfigProxy$getAndObserveData$1 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $requestUniqueKey;
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardConfigProxy$getAndObserveData$1(String str, a aVar, Continuation continuation) {
        super(2, continuation);
        this.$requestUniqueKey = str;
        this.this$0 = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new CardConfigProxy$getAndObserveData$1(this.$requestUniqueKey, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
        return ((CardConfigProxy$getAndObserveData$1) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objA;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        b.b(obj);
        String str = this.$requestUniqueKey;
        a aVar = this.this$0;
        try {
            ILog.DefaultImpls.i$default(Oh.b, "CardConfigProxy", str + ",getAndObserveData Try get and observe data.", false, null, false, 0, false, null, 252, null);
            I5 i5A = com.pantanal.fundation.internal.track.a.f.i().a(aVar.a.getEntranceType());
            if (!i5A.c.isEmpty()) {
                i5A.h(20);
                i5A.f();
            }
            a.a(aVar, str);
            aVar.e(str);
            objA = Unit.a;
        } catch (Throwable th) {
            objA = b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            ILog.DefaultImpls.i$default(Oh.b, "CardConfigProxy", com.heytap.log.a.B("getAndObserveData error:", thA.getMessage()), false, null, false, 0, false, null, 252, null);
        }
        return Unit.a;
    }
}
