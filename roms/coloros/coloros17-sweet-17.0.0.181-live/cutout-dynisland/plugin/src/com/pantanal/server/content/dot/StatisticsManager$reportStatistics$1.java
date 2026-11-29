package com.pantanal.server.content.dot;

import com.oplus.systemui.plugins.r8.AbstractC0324kl;
import com.oplus.systemui.plugins.r8.InterfaceC0172f8;
import com.oplus.systemui.plugins.r8.Nm;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@DebugMetadata(c = "com.pantanal.server.content.dot.StatisticsManager$reportStatistics$1", f = "StatisticsManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class StatisticsManager$reportStatistics$1 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $entryType;
    final /* synthetic */ StatisticsBean $statisticsBean;
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StatisticsManager$reportStatistics$1(a aVar, long j, StatisticsBean statisticsBean, Continuation continuation) {
        super(2, continuation);
        this.this$0 = aVar;
        this.$entryType = j;
        this.$statisticsBean = statisticsBean;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new StatisticsManager$reportStatistics$1(this.this$0, this.$entryType, this.$statisticsBean, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
        return ((StatisticsManager$reportStatistics$1) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        b.b(obj);
        Nm nm = (Nm) this.this$0.b.getValue();
        long j = this.$entryType;
        StatisticsBean statisticsBean = this.$statisticsBean;
        nm.getClass();
        Intrinsics.checkNotNullParameter(statisticsBean, "statisticsBean");
        Nm.b(j, AbstractC0324kl.B(statisticsBean));
        return Unit.a;
    }
}
