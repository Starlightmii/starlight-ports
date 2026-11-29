package com.oplus.systemui.plugins.seedling.notification;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class f {
    public final String a;
    public final boolean b;
    public final Integer c;
    public final String d;

    public f(String key, boolean z, Integer num, String liveAlertService) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(liveAlertService, "liveAlertService");
        this.a = key;
        this.b = z;
        this.c = num;
        this.d = liveAlertService;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.areEqual(this.a, fVar.a) && this.b == fVar.b && Intrinsics.areEqual(this.c, fVar.c) && Intrinsics.areEqual(this.d, fVar.d);
    }

    public final int hashCode() {
        int iD = com.heytap.log.a.d(this.a.hashCode() * 31, 31, this.b);
        Integer num = this.c;
        return this.d.hashCode() + ((iD + (num == null ? 0 : num.hashCode())) * 31);
    }

    public final String toString() {
        return "NotificationDiffSnapshot(key=" + this.a + ", lockscreenShouldShow=" + this.b + ", requestLockScreenImmersive=" + this.c + ", liveAlertService=" + this.d + ")";
    }
}
