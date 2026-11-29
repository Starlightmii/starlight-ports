package com.oplus.systemui.plugins.common.track;

import android.content.Context;
import com.oplus.drs.statistics.OplusTrack;
import com.oplus.seedling.sdk.statistics.StatisticsTrackUtil;
import com.oplus.systemui.plugins.common.util.o;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Function0 {
    public final /* synthetic */ int b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;

    public /* synthetic */ b(int i, Context context, String str, String str2, String str3) {
        this.b = i;
        this.c = str;
        this.d = str2;
        this.e = str3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        OplusTrack oplusTrack;
        if (Intrinsics.areEqual("seeding_error", "seeding_error")) {
            SimpleDateFormat simpleDateFormat = com.oplus.systemui.plugins.common.util.i.a;
            HashMap map = new HashMap();
            map.put("error", String.valueOf(this.b));
            String str = this.c;
            if (str == null) {
                str = "";
            }
            map.put("errorCode", str);
            String str2 = this.d;
            if (str2 == null) {
                str2 = "";
            }
            map.put(StatisticsTrackUtil.KEY_SERVICE_ID, str2);
            map.put("extra", "");
            map.put("milestone", "");
            map.put("timestamp", String.valueOf(System.currentTimeMillis()));
            String str3 = this.e;
            map.put("reason", str3 != null ? str3 : "");
            o.d("Track", "SeedlingStatisticUtil", "collectSeedingError: " + map, null, 8);
            Context context = com.oplus.systemui.plugins.common.util.i.b;
            if (context != null && (oplusTrack = com.oplus.systemui.plugins.common.util.i.c) != null) {
                oplusTrack.onCommon(context, "20082", "seeding_error", map);
            }
        }
        return Unit.a;
    }
}
