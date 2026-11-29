package com.oplus.systemui.plugins.shared.data.media.model;

import android.graphics.drawable.Icon;
import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class z {
    public final String a;
    public final Bundle b;
    public final Icon c;
    public final String d;
    public final String e;
    public final Bundle f;
    public final Bundle g;
    public final Bundle h;
    public final String i;
    public final String j;
    public final boolean k;

    public z(String str, Bundle bundle, Icon icon, String str2, String str3, Bundle bundle2, Bundle bundle3, Bundle bundle4, String str4, String str5, boolean z) {
        this.a = str;
        this.b = bundle;
        this.c = icon;
        this.d = str2;
        this.e = str3;
        this.f = bundle2;
        this.g = bundle3;
        this.h = bundle4;
        this.i = str4;
        this.j = str5;
        this.k = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return Intrinsics.areEqual(this.a, zVar.a) && Intrinsics.areEqual(this.b, zVar.b) && Intrinsics.areEqual(this.c, zVar.c) && Intrinsics.areEqual(this.d, zVar.d) && Intrinsics.areEqual(this.e, zVar.e) && Intrinsics.areEqual(this.f, zVar.f) && Intrinsics.areEqual(this.g, zVar.g) && Intrinsics.areEqual(this.h, zVar.h) && Intrinsics.areEqual(this.i, zVar.i) && Intrinsics.areEqual(this.j, zVar.j) && this.k == zVar.k;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Bundle bundle = this.b;
        int iHashCode2 = (iHashCode + (bundle == null ? 0 : bundle.hashCode())) * 31;
        Icon icon = this.c;
        int iHashCode3 = (iHashCode2 + (icon == null ? 0 : icon.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Bundle bundle2 = this.f;
        int iHashCode6 = (iHashCode5 + (bundle2 == null ? 0 : bundle2.hashCode())) * 31;
        Bundle bundle3 = this.g;
        int iHashCode7 = (iHashCode6 + (bundle3 == null ? 0 : bundle3.hashCode())) * 31;
        Bundle bundle4 = this.h;
        int iHashCode8 = (iHashCode7 + (bundle4 == null ? 0 : bundle4.hashCode())) * 31;
        String str4 = this.i;
        int iHashCode9 = (iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.j;
        return Boolean.hashCode(this.k) + ((iHashCode9 + (str5 != null ? str5.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "PrimaryData(template=" + this.a + ", icon=" + this.b + ", badge=" + this.c + ", title=" + this.d + ", content=" + this.e + ", contentLabel=" + this.f + ", desPic=" + this.g + ", progress=" + this.h + ", processMode=" + this.i + ", pkg=" + this.j + ", active=" + this.k + ")";
    }
}
