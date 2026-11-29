package pantanal.decision.statistics;

import com.oplus.systemui.plugins.r8.AbstractC0200g8;
import com.pantanal.server.content.dot.StatisticsBean;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.c;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final Object a = kotlin.a.a(LazyThreadSafetyMode.b, new Function0<a>() { // from class: pantanal.decision.statistics.StatisticsManager$Companion$sInstance$2
        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a();
        }
    });

    public static final StatisticsBean a(a aVar, pantanal.decision.StatisticsBean statisticsBean) {
        aVar.getClass();
        return new StatisticsBean(statisticsBean.getExposeId(), statisticsBean.getServiceId(), statisticsBean.getTimestamp(), statisticsBean.getEventCode(), statisticsBean.getCardType(), statisticsBean.getExposeDuration(), statisticsBean.getFinalRank(), statisticsBean.getExtras());
    }

    public final void b(long j, List statisticsList) {
        Intrinsics.checkNotNullParameter(statisticsList, "statisticsList");
        kotlinx.coroutines.a.d(AbstractC0200g8.a((c) com.pantanal.fundation.internal.thread.a.b.getValue()), null, new StatisticsManager$reportStatistics$2(j, statisticsList, this, null), 3);
    }

    public final void c(long j, pantanal.decision.StatisticsBean statisticsBean) {
        Intrinsics.checkNotNullParameter(statisticsBean, "statisticsBean");
        kotlinx.coroutines.a.d(AbstractC0200g8.a((c) com.pantanal.fundation.internal.thread.a.b.getValue()), null, new StatisticsManager$reportStatistics$1(j, this, statisticsBean, null), 3);
    }
}
