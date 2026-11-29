package com.oplus.seedling.sdk.serviceconfig;

import android.util.ArrayMap;
import com.heytap.log.a;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class SeedlingConfig {
    private final String des;
    private final ArrayMap<String, Object> extraData;
    private String groupTitle;
    private final String name;
    private final String packageName;
    private final String previewImgUri;
    private final String serviceId;
    private final int size;
    private final int supportEntrance;

    public SeedlingConfig() {
        this(null, null, null, null, null, 0, 0, null, null, 511, null);
    }

    private final int component6() {
        return this.supportEntrance;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SeedlingConfig copy$default(SeedlingConfig seedlingConfig, String str, String str2, String str3, String str4, String str5, int i, int i2, String str6, ArrayMap arrayMap, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = seedlingConfig.serviceId;
        }
        if ((i3 & 2) != 0) {
            str2 = seedlingConfig.name;
        }
        if ((i3 & 4) != 0) {
            str3 = seedlingConfig.des;
        }
        if ((i3 & 8) != 0) {
            str4 = seedlingConfig.previewImgUri;
        }
        if ((i3 & 16) != 0) {
            str5 = seedlingConfig.packageName;
        }
        if ((i3 & 32) != 0) {
            i = seedlingConfig.supportEntrance;
        }
        if ((i3 & 64) != 0) {
            i2 = seedlingConfig.size;
        }
        if ((i3 & 128) != 0) {
            str6 = seedlingConfig.groupTitle;
        }
        if ((i3 & 256) != 0) {
            arrayMap = seedlingConfig.extraData;
        }
        String str7 = str6;
        ArrayMap arrayMap2 = arrayMap;
        int i4 = i;
        int i5 = i2;
        String str8 = str5;
        String str9 = str3;
        return seedlingConfig.copy(str, str2, str9, str4, str8, i4, i5, str7, arrayMap2);
    }

    public final String component1() {
        return this.serviceId;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.des;
    }

    public final String component4() {
        return this.previewImgUri;
    }

    public final String component5() {
        return this.packageName;
    }

    public final int component7() {
        return this.size;
    }

    public final String component8() {
        return this.groupTitle;
    }

    public final ArrayMap<String, Object> component9() {
        return this.extraData;
    }

    public final SeedlingConfig copy(String serviceId, String name, String des, String previewImgUri, String packageName, int i, int i2, String groupTitle, ArrayMap<String, Object> extraData) {
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(des, "des");
        Intrinsics.checkNotNullParameter(previewImgUri, "previewImgUri");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(groupTitle, "groupTitle");
        Intrinsics.checkNotNullParameter(extraData, "extraData");
        return new SeedlingConfig(serviceId, name, des, previewImgUri, packageName, i, i2, groupTitle, extraData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SeedlingConfig)) {
            return false;
        }
        SeedlingConfig seedlingConfig = (SeedlingConfig) obj;
        return Intrinsics.areEqual(this.serviceId, seedlingConfig.serviceId) && Intrinsics.areEqual(this.name, seedlingConfig.name) && Intrinsics.areEqual(this.des, seedlingConfig.des) && Intrinsics.areEqual(this.previewImgUri, seedlingConfig.previewImgUri) && Intrinsics.areEqual(this.packageName, seedlingConfig.packageName) && this.supportEntrance == seedlingConfig.supportEntrance && this.size == seedlingConfig.size && Intrinsics.areEqual(this.groupTitle, seedlingConfig.groupTitle) && Intrinsics.areEqual(this.extraData, seedlingConfig.extraData);
    }

    public final String getDes() {
        return this.des;
    }

    public final ArrayMap<String, Object> getExtraData() {
        return this.extraData;
    }

    public final String getGroupTitle() {
        return this.groupTitle;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final String getPreviewImgUri() {
        return this.previewImgUri;
    }

    public final String getServiceId() {
        return this.serviceId;
    }

    public final int getSize() {
        return this.size;
    }

    public int hashCode() {
        return this.extraData.hashCode() + AbstractC0517rj.b(a.c(this.size, a.c(this.supportEntrance, AbstractC0517rj.b(AbstractC0517rj.b(AbstractC0517rj.b(AbstractC0517rj.b(this.serviceId.hashCode() * 31, 31, this.name), 31, this.des), 31, this.previewImgUri), 31, this.packageName), 31), 31), 31, this.groupTitle);
    }

    public final boolean isSupportEntrance(int i) {
        int i2 = this.supportEntrance;
        return (i2 & i) == i || i2 == 0;
    }

    public final void setGroupTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.groupTitle = str;
    }

    public String toString() {
        String str = this.serviceId;
        String str2 = this.name;
        String str3 = this.des;
        String str4 = this.previewImgUri;
        String str5 = this.packageName;
        int i = this.supportEntrance;
        int i2 = this.size;
        String str6 = this.groupTitle;
        ArrayMap<String, Object> arrayMap = this.extraData;
        StringBuilder sbM = AbstractC0517rj.m("SeedlingConfig(serviceId=", str, ", name=", str2, ", des=");
        a.z(sbM, str3, ", previewImgUri=", str4, ", packageName=");
        a.y(sbM, str5, ", supportEntrance=", i, ", size=");
        sbM.append(i2);
        sbM.append(", groupTitle=");
        sbM.append(str6);
        sbM.append(", extraData=");
        sbM.append(arrayMap);
        sbM.append(")");
        return sbM.toString();
    }

    public SeedlingConfig(String serviceId, String name, String des, String previewImgUri, String packageName, int i, int i2, String groupTitle, ArrayMap<String, Object> extraData) {
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(des, "des");
        Intrinsics.checkNotNullParameter(previewImgUri, "previewImgUri");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(groupTitle, "groupTitle");
        Intrinsics.checkNotNullParameter(extraData, "extraData");
        this.serviceId = serviceId;
        this.name = name;
        this.des = des;
        this.previewImgUri = previewImgUri;
        this.packageName = packageName;
        this.supportEntrance = i;
        this.size = i2;
        this.groupTitle = groupTitle;
        this.extraData = extraData;
    }

    public /* synthetic */ SeedlingConfig(String str, String str2, String str3, String str4, String str5, int i, int i2, String str6, ArrayMap arrayMap, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? "" : str2, (i3 & 4) != 0 ? "" : str3, (i3 & 8) != 0 ? "" : str4, (i3 & 16) != 0 ? "" : str5, (i3 & 32) != 0 ? -1 : i, (i3 & 64) != 0 ? 1000 : i2, (i3 & 128) != 0 ? "" : str6, (i3 & 256) != 0 ? new ArrayMap() : arrayMap);
    }

    public /* synthetic */ SeedlingConfig(String str, String str2, String str3, String str4, String str5, int i, int i2, ArrayMap arrayMap, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? "" : str2, (i3 & 4) != 0 ? "" : str3, (i3 & 8) != 0 ? "" : str4, (i3 & 16) != 0 ? "" : str5, (i3 & 32) != 0 ? -1 : i, (i3 & 64) != 0 ? 1000 : i2, (i3 & 128) != 0 ? new ArrayMap() : arrayMap);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SeedlingConfig(String serviceId, String name, String des, String previewImgUri, String packageName, int i, int i2, ArrayMap<String, Object> extraData) {
        this(serviceId, name, des, previewImgUri, packageName, i, i2, "", extraData);
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(des, "des");
        Intrinsics.checkNotNullParameter(previewImgUri, "previewImgUri");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(extraData, "extraData");
    }
}
