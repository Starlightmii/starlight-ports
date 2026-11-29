package com.oplus.systemui.plugins.shared.data.media.model;

import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class j {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        ((j) obj).getClass();
        if (Intrinsics.areEqual("", "") && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null)) {
            return Intrinsics.areEqual((Object) null, (Object) null);
        }
        return false;
    }

    public final int hashCode() {
        return com.heytap.log.a.d(com.heytap.log.a.d(AbstractC0517rj.c(0L, Boolean.hashCode(false) * 887503681, 31), 31, false), 31, false);
    }

    public final String toString() {
        return "ImmersiveContentModel(isCallStyle=false, primaryIcon=null, secondaryIcon=null, contentText=, contentColor=0, subText=null, time=0, showChronometer=false, isChronometerCountDown=false, optionalButton=null)";
    }
}
