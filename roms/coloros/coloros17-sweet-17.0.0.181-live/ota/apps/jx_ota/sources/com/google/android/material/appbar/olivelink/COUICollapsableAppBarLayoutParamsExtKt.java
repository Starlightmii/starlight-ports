package com.google.android.material.appbar.olivelink;

import g3.b;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u001a-\u0010\u0006\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0011\u0010\t\u001a\u00020\u0000*\u00020\b¢\u0006\u0004\b\t\u0010\n\u001a%\u0010\t\u001a\u00020\u0000*\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\t\u0010\u000e\"\u0014\u0010\u000f\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/google/android/material/appbar/olivelink/COUICollapsableAppBarLayoutParams;", "", "owner", "Lkotlin/Function1;", "Lkotlin/n;", "listener", "observe", "(Lcom/google/android/material/appbar/olivelink/COUICollapsableAppBarLayoutParams;Ljava/lang/Object;Lsf/b;)V", "Lcom/google/android/material/appbar/olivelink/COUICollapsableAppBarLayoutParams$Companion;", "get", "(Lcom/google/android/material/appbar/olivelink/COUICollapsableAppBarLayoutParams$Companion;)Lcom/google/android/material/appbar/olivelink/COUICollapsableAppBarLayoutParams;", "", "instanceKey", "customServerName", "(Lcom/google/android/material/appbar/olivelink/COUICollapsableAppBarLayoutParams$Companion;Ljava/lang/String;Ljava/lang/String;)Lcom/google/android/material/appbar/olivelink/COUICollapsableAppBarLayoutParams;", "cOUICollapsableAppBarLayoutParamsDefault", "Lcom/google/android/material/appbar/olivelink/COUICollapsableAppBarLayoutParams;", "coui-support-toolbar_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class COUICollapsableAppBarLayoutParamsExtKt {
    private static final COUICollapsableAppBarLayoutParams cOUICollapsableAppBarLayoutParamsDefault = new COUICollapsableAppBarLayoutParams(0.25f, 0.0f, 0.3f, 0.0f, 0.2f, 0.1f, 0.15f, 0.0f, new b(0.0f, 0.3f), new b(0.0f, 0.15f));

    public static final COUICollapsableAppBarLayoutParams get(COUICollapsableAppBarLayoutParams.Companion companion) {
        j.g(companion, "<this>");
        return cOUICollapsableAppBarLayoutParamsDefault;
    }

    public static /* synthetic */ COUICollapsableAppBarLayoutParams get$default(COUICollapsableAppBarLayoutParams.Companion companion, String str, String str2, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            str2 = null;
        }
        return get(companion, str, str2);
    }

    public static final void observe(COUICollapsableAppBarLayoutParams cOUICollapsableAppBarLayoutParams, Object owner, sf.b listener) {
        j.g(cOUICollapsableAppBarLayoutParams, "<this>");
        j.g(owner, "owner");
        j.g(listener, "listener");
    }

    public static final COUICollapsableAppBarLayoutParams get(COUICollapsableAppBarLayoutParams.Companion companion, String instanceKey, String str) {
        j.g(companion, "<this>");
        j.g(instanceKey, "instanceKey");
        return cOUICollapsableAppBarLayoutParamsDefault;
    }
}
