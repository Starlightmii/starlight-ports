package com.google.android.material.appbar.olivelink;

import ja.l;
import ka.i;
import z5.a;

/* JADX INFO: loaded from: classes.dex */
public final class COUICollapsableAppBarLayoutParamsExtKt {
    private static final COUICollapsableAppBarLayoutParams cOUICollapsableAppBarLayoutParamsDefault = new COUICollapsableAppBarLayoutParams(0.25f, 0.0f, 0.3f, 0.0f, 0.2f, 0.1f, 0.15f, 0.0f, new a(0.0f, 0.3f), new a(0.0f, 0.15f));

    public static final COUICollapsableAppBarLayoutParams get(COUICollapsableAppBarLayoutParams.Companion companion) {
        i.e(companion, "<this>");
        return cOUICollapsableAppBarLayoutParamsDefault;
    }

    public static /* synthetic */ COUICollapsableAppBarLayoutParams get$default(COUICollapsableAppBarLayoutParams.Companion companion, String str, String str2, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            str2 = null;
        }
        return get(companion, str, str2);
    }

    public static final void observe(COUICollapsableAppBarLayoutParams cOUICollapsableAppBarLayoutParams, Object obj, l lVar) {
        i.e(cOUICollapsableAppBarLayoutParams, "<this>");
        i.e(obj, "owner");
        i.e(lVar, "listener");
    }

    public static final COUICollapsableAppBarLayoutParams get(COUICollapsableAppBarLayoutParams.Companion companion, String str, String str2) {
        i.e(companion, "<this>");
        i.e(str, "instanceKey");
        return cOUICollapsableAppBarLayoutParamsDefault;
    }
}
