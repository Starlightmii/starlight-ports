package pantanal.decision.statistics;

import com.oplus.systemui.plugins.r8.I6;
import com.oplus.systemui.plugins.r8.InterfaceC0172f8;
import com.oplus.systemui.plugins.r8.Ze;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import pantanal.decision.StatisticsBean;

/* JADX INFO: loaded from: classes2.dex */
@DebugMetadata(c = "pantanal.decision.statistics.StatisticsManager$reportStatistics$2", f = "StatisticsManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class StatisticsManager$reportStatistics$2 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $entryType;
    final /* synthetic */ List<StatisticsBean> $statisticsList;
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StatisticsManager$reportStatistics$2(long j, List list, a aVar, Continuation continuation) {
        super(2, continuation);
        this.$entryType = j;
        this.$statisticsList = list;
        this.this$0 = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new StatisticsManager$reportStatistics$2(this.$entryType, this.$statisticsList, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
        return ((StatisticsManager$reportStatistics$2) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Type inference failed for: r4v5, types: [com.oplus.systemui.plugins.r8.ge, java.lang.Object] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        b.b(obj);
        com.pantanal.server.content.sdk.a.c.j();
        long j = this.$entryType;
        List<StatisticsBean> list = this.$statisticsList;
        a aVar = this.this$0;
        ArrayList statisticsList = new ArrayList(I6.W(list));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            statisticsList.add(a.a(aVar, (StatisticsBean) it.next()));
        }
        Intrinsics.checkNotNullParameter(statisticsList, "statisticsList");
        Ze.e("StaticSdk", "reportStatistics");
        ((com.pantanal.server.content.dot.a) com.pantanal.server.content.dot.a.c.getValue()).b(j, statisticsList);
        return Unit.a;
    }
}
