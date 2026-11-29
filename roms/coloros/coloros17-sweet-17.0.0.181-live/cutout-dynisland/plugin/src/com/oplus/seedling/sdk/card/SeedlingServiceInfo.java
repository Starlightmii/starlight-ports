package com.oplus.seedling.sdk.card;

import android.graphics.drawable.Drawable;
import com.heytap.log.a;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class SeedlingServiceInfo {
    public static final Companion Companion = new Companion(null);
    private final Drawable icon;
    private final String name;
    private final String serviceId;
    private final String subDomain;
    private final String subDomainDesc;

    /* JADX INFO: loaded from: classes2.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final SeedlingServiceInfo empty() {
            return new SeedlingServiceInfo("", "", "", "", null);
        }

        private Companion() {
        }
    }

    public SeedlingServiceInfo(String serviceId, String name, String subDomain, String subDomainDesc, Drawable drawable) {
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(subDomain, "subDomain");
        Intrinsics.checkNotNullParameter(subDomainDesc, "subDomainDesc");
        this.serviceId = serviceId;
        this.name = name;
        this.subDomain = subDomain;
        this.subDomainDesc = subDomainDesc;
        this.icon = drawable;
    }

    public static /* synthetic */ SeedlingServiceInfo copy$default(SeedlingServiceInfo seedlingServiceInfo, String str, String str2, String str3, String str4, Drawable drawable, int i, Object obj) {
        if ((i & 1) != 0) {
            str = seedlingServiceInfo.serviceId;
        }
        if ((i & 2) != 0) {
            str2 = seedlingServiceInfo.name;
        }
        if ((i & 4) != 0) {
            str3 = seedlingServiceInfo.subDomain;
        }
        if ((i & 8) != 0) {
            str4 = seedlingServiceInfo.subDomainDesc;
        }
        if ((i & 16) != 0) {
            drawable = seedlingServiceInfo.icon;
        }
        Drawable drawable2 = drawable;
        String str5 = str3;
        return seedlingServiceInfo.copy(str, str2, str5, str4, drawable2);
    }

    @JvmStatic
    public static final SeedlingServiceInfo empty() {
        return Companion.empty();
    }

    public final String component1() {
        return this.serviceId;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.subDomain;
    }

    public final String component4() {
        return this.subDomainDesc;
    }

    public final Drawable component5() {
        return this.icon;
    }

    public final SeedlingServiceInfo copy(String serviceId, String name, String subDomain, String subDomainDesc, Drawable drawable) {
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(subDomain, "subDomain");
        Intrinsics.checkNotNullParameter(subDomainDesc, "subDomainDesc");
        return new SeedlingServiceInfo(serviceId, name, subDomain, subDomainDesc, drawable);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SeedlingServiceInfo)) {
            return false;
        }
        SeedlingServiceInfo seedlingServiceInfo = (SeedlingServiceInfo) obj;
        return Intrinsics.areEqual(this.serviceId, seedlingServiceInfo.serviceId) && Intrinsics.areEqual(this.name, seedlingServiceInfo.name) && Intrinsics.areEqual(this.subDomain, seedlingServiceInfo.subDomain) && Intrinsics.areEqual(this.subDomainDesc, seedlingServiceInfo.subDomainDesc) && Intrinsics.areEqual(this.icon, seedlingServiceInfo.icon);
    }

    public final Drawable getIcon() {
        return this.icon;
    }

    public final String getName() {
        return this.name;
    }

    public final String getServiceId() {
        return this.serviceId;
    }

    public final String getSubDomain() {
        return this.subDomain;
    }

    public final String getSubDomainDesc() {
        return this.subDomainDesc;
    }

    public int hashCode() {
        int iB = AbstractC0517rj.b(AbstractC0517rj.b(AbstractC0517rj.b(this.serviceId.hashCode() * 31, 31, this.name), 31, this.subDomain), 31, this.subDomainDesc);
        Drawable drawable = this.icon;
        return iB + (drawable == null ? 0 : drawable.hashCode());
    }

    public String toString() {
        String str = this.serviceId;
        String str2 = this.name;
        String str3 = this.subDomain;
        String str4 = this.subDomainDesc;
        Drawable drawable = this.icon;
        StringBuilder sbM = AbstractC0517rj.m("SeedlingServiceInfo(serviceId=", str, ", name=", str2, ", subDomain=");
        a.z(sbM, str3, ", subDomainDesc=", str4, ", icon=");
        sbM.append(drawable);
        sbM.append(")");
        return sbM.toString();
    }
}
