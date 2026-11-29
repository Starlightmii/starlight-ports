package pantanal.decision.statistics;

import com.oplus.systemui.plugins.r8.InterfaceC0172f8;
import com.oplus.systemui.plugins.r8.Ze;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import pantanal.decision.StatisticsBean;

/* JADX INFO: loaded from: classes.dex */
@DebugMetadata(c = "pantanal.decision.statistics.StatisticsManager$reportStatistics$1", f = "StatisticsManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class StatisticsManager$reportStatistics$1 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $entryType;
    final /* synthetic */ StatisticsBean $statisticsBean;
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StatisticsManager$reportStatistics$1(long j, a aVar, StatisticsBean statisticsBean, Continuation continuation) {
        super(2, continuation);
        this.$entryType = j;
        this.this$0 = aVar;
        this.$statisticsBean = statisticsBean;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new StatisticsManager$reportStatistics$1(this.$entryType, this.this$0, this.$statisticsBean, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
        return ((StatisticsManager$reportStatistics$1) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Type inference failed for: r4v6, types: [com.oplus.systemui.plugins.r8.ge, java.lang.Object] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        b.b(obj);
        com.pantanal.server.content.sdk.a.c.j();
        long j = this.$entryType;
        com.pantanal.server.content.dot.StatisticsBean statisticsBean = a.a(this.this$0, this.$statisticsBean);
        Intrinsics.checkNotNullParameter(statisticsBean, "statisticsBean");
        Ze.e("StaticSdk", "reportStatistics");
        ((com.pantanal.server.content.dot.a) com.pantanal.server.content.dot.a.c.getValue()).a(j, statisticsBean);
        return Unit.a;
    }
}
