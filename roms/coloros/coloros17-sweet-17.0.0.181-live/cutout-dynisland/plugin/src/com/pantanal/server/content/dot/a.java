package com.pantanal.server.content.dot;

import com.oplus.systemui.plugins.r8.AbstractC0200g8;
import com.oplus.systemui.plugins.r8.Cm;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.r8.Nm;
import com.oplus.systemui.plugins.r8.R8;
import com.pantanal.server.content.utils.c;
import java.util.ArrayList;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final Object c = kotlin.a.a(LazyThreadSafetyMode.b, new Function0<a>() { // from class: com.pantanal.server.content.dot.StatisticsManager$Companion$sInstance$2
        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a();
        }
    });
    public Cm a;
    public final InterfaceC0206ge b = kotlin.a.b(new Function0<Nm>() { // from class: com.pantanal.server.content.dot.StatisticsManager$statisticsDao$2
        @Override // kotlin.jvm.functions.Function0
        public final Nm invoke() {
            return new Nm();
        }
    });

    public final void a(long j, StatisticsBean statisticsBean) {
        Intrinsics.checkNotNullParameter(statisticsBean, "statisticsBean");
        InterfaceC0206ge interfaceC0206ge = c.a;
        Intrinsics.checkNotNullParameter(R8.a, "<this>");
        this.a = kotlinx.coroutines.a.d(AbstractC0200g8.a(c.a()), null, new StatisticsManager$reportStatistics$1(this, j, statisticsBean, null), 3);
    }

    public final void b(long j, ArrayList statisticsList) {
        Intrinsics.checkNotNullParameter(statisticsList, "statisticsList");
        InterfaceC0206ge interfaceC0206ge = c.a;
        Intrinsics.checkNotNullParameter(R8.a, "<this>");
        this.a = kotlinx.coroutines.a.d(AbstractC0200g8.a(c.a()), null, new StatisticsManager$reportStatistics$2(this, j, statisticsList, null), 3);
    }
}
