package com.oplus.channel.server.statistics;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes2.dex */
public final class WidgetCodeTranslaterKt {
    private static final String CARDTYPE_SPLIT = "&";

    public static final String getWidgetCodeCardType(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return StringsKt.p(str, CARDTYPE_SPLIT) ? (String) StringsKt.D(str, new String[]{CARDTYPE_SPLIT}, 0, 6).get(0) : "";
    }
}
