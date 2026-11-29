package com.oplus.systemui.plugins.r8;

import android.database.Cursor;
import android.net.Uri;
import android.util.ArrayMap;
import com.oplus.seedling.sdk.statistics.StatisticsTrackUtil;
import com.oplus.utrace.lib.HLogConst;
import com.pantanal.server.content.upkmanage.config.SeedlingConfig;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.i7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0255i7 extends AbstractC0510rc {
    public static final Uri h = Uri.parse("content://com.oplus.pantanal.ums.statictis/widget_info");

    public final SeedlingConfig E(Cursor cursor) {
        Object objA;
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        C0248i0 c0248i0 = new C0248i0(cursor);
        String strH = c0248i0.h(StatisticsTrackUtil.KEY_SERVICE_ID);
        String str = "";
        String str2 = strH == null ? "" : strH;
        String strH2 = c0248i0.h("name");
        String str3 = strH2 == null ? "" : strH2;
        String strH3 = c0248i0.h("desc");
        String str4 = strH3 == null ? "" : strH3;
        String strH4 = c0248i0.h("preview");
        String str5 = strH4 == null ? "" : strH4;
        String strH5 = c0248i0.h("packageName");
        String str6 = strH5 == null ? "" : strH5;
        Integer numD = c0248i0.d("displayArea");
        int iIntValue = numD == null ? -1 : numD.intValue();
        Integer numD2 = c0248i0.d(HLogConst.KEY_SIZE);
        SeedlingConfig seedlingConfig = new SeedlingConfig(str2, str3, str4, str5, str6, iIntValue, numD2 == null ? 1000 : numD2.intValue(), new ArrayMap());
        Ze.e("ConfigDao", "query from ums,seedlingConfig info,serviceId=" + seedlingConfig.getServiceId() + ",name=" + seedlingConfig.getName() + ",des=" + seedlingConfig.getDes() + ",packageName=" + seedlingConfig.getPackageName() + ",size=" + seedlingConfig.getSize());
        try {
            String strH6 = c0248i0.h("groupTitle");
            if (strH6 != null) {
                str = strH6;
            }
            seedlingConfig.setGroupTitle(str);
            Ze.a("ConfigDao", Intrinsics.stringPlus("fromCursor, seedlingConfig.groupTitle = ", seedlingConfig.getGroupTitle()));
            objA = Unit.a;
        } catch (Throwable th) {
            objA = kotlin.b.a(th);
        }
        if (Result.a(objA) != null) {
            Ze.c("ConfigDao", "fromCursor,set groupTitle error,maybe version is not compatible");
        }
        return seedlingConfig;
    }
}
