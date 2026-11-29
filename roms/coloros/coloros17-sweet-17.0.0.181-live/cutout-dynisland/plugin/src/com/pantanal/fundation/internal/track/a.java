package com.pantanal.fundation.internal.track;

import android.content.Context;
import com.oplus.systemui.plugins.r8.C0687xl;
import com.oplus.systemui.plugins.r8.C0730z8;
import com.oplus.systemui.plugins.r8.I5;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.r8.M5;
import com.oplus.systemui.plugins.r8.N7;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final C0730z8 f = new C0730z8(26);
    public static a g;
    public Context b;
    public final ConcurrentHashMap a = new ConcurrentHashMap();
    public final InterfaceC0206ge c = kotlin.a.b(new Function0<ConcurrentHashMap<String, M5>>() { // from class: com.pantanal.fundation.internal.track.TrackEventManager$cardLoadEventMap$2
        @Override // kotlin.jvm.functions.Function0
        public final ConcurrentHashMap<String, M5> invoke() {
            return new ConcurrentHashMap<>();
        }
    });
    public final InterfaceC0206ge d = kotlin.a.b(new Function0<ConcurrentHashMap<Integer, I5>>() { // from class: com.pantanal.fundation.internal.track.TrackEventManager$cardConfigEventMap$2
        @Override // kotlin.jvm.functions.Function0
        public final ConcurrentHashMap<Integer, I5> invoke() {
            return new ConcurrentHashMap<>();
        }
    });
    public final InterfaceC0206ge e = kotlin.a.b(new Function0<ConcurrentHashMap<Integer, C0687xl>>() { // from class: com.pantanal.fundation.internal.track.TrackEventManager$serviceDecisionTrackEventMap$2
        @Override // kotlin.jvm.functions.Function0
        public final ConcurrentHashMap<Integer, C0687xl> invoke() {
            return new ConcurrentHashMap<>();
        }
    });

    public final I5 a(final int i) {
        Object objComputeIfAbsent = ((ConcurrentHashMap) this.d.getValue()).computeIfAbsent(Integer.valueOf(i), new N7(3, new Function1<Integer, I5>() { // from class: com.pantanal.fundation.internal.track.TrackEventManager$getCardConfigEvent$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final I5 invoke(Integer num) {
                Integer it = num;
                Intrinsics.checkNotNullParameter(it, "it");
                return new I5(i);
            }
        }));
        Intrinsics.checkNotNullExpressionValue(objComputeIfAbsent, "entranceType: Int\n    ):…t(entranceType)\n        }");
        return (I5) objComputeIfAbsent;
    }

    public final M5 b(final int i, final int i2, final int i3, final String str, final int i4, final int i5) {
        Object objComputeIfAbsent = c().computeIfAbsent(i + "&" + i3 + "&" + i4, new N7(1, new Function1<String, M5>() { // from class: com.pantanal.fundation.internal.track.TrackEventManager$getCardLoadEvent$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final M5 invoke(String str2) {
                String it = str2;
                Intrinsics.checkNotNullParameter(it, "it");
                return new M5(i, i2, i3, str, i5, i4);
            }
        }));
        Intrinsics.checkNotNullExpressionValue(objComputeIfAbsent, "cardType: Int,\n        c…      )\n                }");
        return (M5) objComputeIfAbsent;
    }

    public final ConcurrentHashMap c() {
        return (ConcurrentHashMap) this.c.getValue();
    }

    public final C0687xl d(final int i) {
        Object objComputeIfAbsent = ((ConcurrentHashMap) this.e.getValue()).computeIfAbsent(Integer.valueOf(i), new N7(2, new Function1<Integer, C0687xl>() { // from class: com.pantanal.fundation.internal.track.TrackEventManager$getServiceDecisionEvent$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final C0687xl invoke(Integer num) {
                Integer it = num;
                Intrinsics.checkNotNullParameter(it, "it");
                return new C0687xl(i);
            }
        }));
        Intrinsics.checkNotNullExpressionValue(objComputeIfAbsent, "entranceType: Int\n    ):…t(entranceType)\n        }");
        return (C0687xl) objComputeIfAbsent;
    }
}
