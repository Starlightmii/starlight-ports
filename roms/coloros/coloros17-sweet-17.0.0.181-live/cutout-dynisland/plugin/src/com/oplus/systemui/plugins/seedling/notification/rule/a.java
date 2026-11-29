package com.oplus.systemui.plugins.seedling.notification.rule;

import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public final String a;
    public final float b;
    public final int c;
    public final boolean d;
    public final Object e;

    public a(String pkg, float f, int i, boolean z, Set stylesForAdditionalRule) {
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        Intrinsics.checkNotNullParameter(stylesForAdditionalRule, "stylesForAdditionalRule");
        this.a = pkg;
        this.b = f;
        this.c = i;
        this.d = z;
        this.e = stylesForAdditionalRule;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.areEqual(this.a, aVar.a) && Float.compare(this.b, aVar.b) == 0 && this.c == aVar.c && this.d == aVar.d && Intrinsics.areEqual(this.e, aVar.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + com.heytap.log.a.d(com.heytap.log.a.c(this.c, com.heytap.log.a.b(this.b, this.a.hashCode() * 31, 31), 31), 31, this.d);
    }

    public final String toString() {
        return "NotificationLAConfig(pkg=" + this.a + ", score=" + this.b + ", level=" + this.c + ", isCallStyleSpecialRuleDisable=" + this.d + ", stylesForAdditionalRule=" + this.e + ")";
    }
}
