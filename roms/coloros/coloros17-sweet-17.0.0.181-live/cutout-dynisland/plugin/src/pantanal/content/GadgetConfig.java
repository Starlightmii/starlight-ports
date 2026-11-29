package pantanal.content;

import android.util.ArrayMap;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class GadgetConfig {
    private final String des;
    private final ArrayMap<String, Object> extraData;
    private final String groupTitle;
    private final String name;
    private final String packageName;
    private final String previewImgUri;
    private final String serviceId;
    private final int size;
    private final int supportEntrance;

    public GadgetConfig() {
        this(null, null, null, null, null, 0, 0, null, null, 511, null);
    }

    private final int component6() {
        return this.supportEntrance;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GadgetConfig copy$default(GadgetConfig gadgetConfig, String str, String str2, String str3, String str4, String str5, int i, int i2, String str6, ArrayMap arrayMap, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = gadgetConfig.serviceId;
        }
        if ((i3 & 2) != 0) {
            str2 = gadgetConfig.name;
        }
        if ((i3 & 4) != 0) {
            str3 = gadgetConfig.des;
        }
        if ((i3 & 8) != 0) {
            str4 = gadgetConfig.previewImgUri;
        }
        if ((i3 & 16) != 0) {
            str5 = gadgetConfig.packageName;
        }
        if ((i3 & 32) != 0) {
            i = gadgetConfig.supportEntrance;
        }
        if ((i3 & 64) != 0) {
            i2 = gadgetConfig.size;
        }
        if ((i3 & 128) != 0) {
            str6 = gadgetConfig.groupTitle;
        }
        if ((i3 & 256) != 0) {
            arrayMap = gadgetConfig.extraData;
        }
        String str7 = str6;
        ArrayMap arrayMap2 = arrayMap;
        int i4 = i;
        int i5 = i2;
        String str8 = str5;
        String str9 = str3;
        return gadgetConfig.copy(str, str2, str9, str4, str8, i4, i5, str7, arrayMap2);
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

    public final GadgetConfig copy(String serviceId, String name, String des, String previewImgUri, String packageName, int i, int i2, String groupTitle, ArrayMap<String, Object> extraData) {
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(des, "des");
        Intrinsics.checkNotNullParameter(previewImgUri, "previewImgUri");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(groupTitle, "groupTitle");
        Intrinsics.checkNotNullParameter(extraData, "extraData");
        return new GadgetConfig(serviceId, name, des, previewImgUri, packageName, i, i2, groupTitle, extraData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GadgetConfig)) {
            return false;
        }
        GadgetConfig gadgetConfig = (GadgetConfig) obj;
        return Intrinsics.areEqual(this.serviceId, gadgetConfig.serviceId) && Intrinsics.areEqual(this.name, gadgetConfig.name) && Intrinsics.areEqual(this.des, gadgetConfig.des) && Intrinsics.areEqual(this.previewImgUri, gadgetConfig.previewImgUri) && Intrinsics.areEqual(this.packageName, gadgetConfig.packageName) && this.supportEntrance == gadgetConfig.supportEntrance && this.size == gadgetConfig.size && Intrinsics.areEqual(this.groupTitle, gadgetConfig.groupTitle) && Intrinsics.areEqual(this.extraData, gadgetConfig.extraData);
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
        return this.extraData.hashCode() + AbstractC0517rj.b(com.heytap.log.a.c(this.size, com.heytap.log.a.c(this.supportEntrance, AbstractC0517rj.b(AbstractC0517rj.b(AbstractC0517rj.b(AbstractC0517rj.b(this.serviceId.hashCode() * 31, 31, this.name), 31, this.des), 31, this.previewImgUri), 31, this.packageName), 31), 31), 31, this.groupTitle);
    }

    public final boolean isSupportEntrance(int i) {
        int i2 = this.supportEntrance;
        return (i2 & i) == i || i2 == 0;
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
        StringBuilder sbM = AbstractC0517rj.m("GadgetConfig(serviceId=", str, ", name=", str2, ", des=");
        com.heytap.log.a.z(sbM, str3, ", previewImgUri=", str4, ", packageName=");
        com.heytap.log.a.y(sbM, str5, ", supportEntrance=", i, ", size=");
        sbM.append(i2);
        sbM.append(", groupTitle=");
        sbM.append(str6);
        sbM.append(", extraData=");
        sbM.append(arrayMap);
        sbM.append(")");
        return sbM.toString();
    }

    public GadgetConfig(String serviceId, String name, String des, String previewImgUri, String packageName, int i, int i2, String groupTitle, ArrayMap<String, Object> extraData) {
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

    public /* synthetic */ GadgetConfig(String str, String str2, String str3, String str4, String str5, int i, int i2, String str6, ArrayMap arrayMap, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? "" : str2, (i3 & 4) != 0 ? "" : str3, (i3 & 8) != 0 ? "" : str4, (i3 & 16) != 0 ? "" : str5, (i3 & 32) != 0 ? -1 : i, (i3 & 64) != 0 ? 1000 : i2, (i3 & 128) != 0 ? "" : str6, (i3 & 256) != 0 ? new ArrayMap() : arrayMap);
    }
}
