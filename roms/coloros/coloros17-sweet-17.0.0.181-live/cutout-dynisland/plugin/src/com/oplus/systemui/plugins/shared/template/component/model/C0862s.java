package com.oplus.systemui.plugins.shared.template.component.model;

import android.widget.RemoteViews;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.component.model.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0862s implements v {
    public final RemoteViews a;
    public final String b;

    public C0862s(RemoteViews remoteViews, String pkgName) {
        Intrinsics.checkNotNullParameter(remoteViews, "remoteViews");
        Intrinsics.checkNotNullParameter(pkgName, "pkgName");
        Intrinsics.checkNotNullParameter("", "desc");
        this.a = remoteViews;
        this.b = pkgName;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0862s)) {
            return false;
        }
        C0862s c0862s = (C0862s) obj;
        return Intrinsics.areEqual(this.a, c0862s.a) && Intrinsics.areEqual(this.b, c0862s.b) && Intrinsics.areEqual("", "");
    }

    public final int hashCode() {
        return AbstractC0517rj.b(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CustomModel(remoteViews=");
        sb.append(this.a);
        sb.append(", pkgName=");
        return com.heytap.log.a.j(sb, this.b, ", desc=)");
    }
}
