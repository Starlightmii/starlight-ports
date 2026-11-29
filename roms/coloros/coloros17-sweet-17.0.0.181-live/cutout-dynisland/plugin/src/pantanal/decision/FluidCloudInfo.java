package pantanal.decision;

import com.heytap.log.a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class FluidCloudInfo {
    private final int closeEntry;
    private final String icon;
    private final String name;
    private final String serviceId;
    private final int serviceSwitch;
    private final int serviceType;
    private final int supportEntry;

    public FluidCloudInfo(String str, int i, int i2, String str2, String str3, int i3, int i4) {
        this.serviceId = str;
        this.supportEntry = i;
        this.serviceType = i2;
        this.icon = str2;
        this.name = str3;
        this.closeEntry = i3;
        this.serviceSwitch = i4;
    }

    public static /* synthetic */ FluidCloudInfo copy$default(FluidCloudInfo fluidCloudInfo, String str, int i, int i2, String str2, String str3, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            str = fluidCloudInfo.serviceId;
        }
        if ((i5 & 2) != 0) {
            i = fluidCloudInfo.supportEntry;
        }
        if ((i5 & 4) != 0) {
            i2 = fluidCloudInfo.serviceType;
        }
        if ((i5 & 8) != 0) {
            str2 = fluidCloudInfo.icon;
        }
        if ((i5 & 16) != 0) {
            str3 = fluidCloudInfo.name;
        }
        if ((i5 & 32) != 0) {
            i3 = fluidCloudInfo.closeEntry;
        }
        if ((i5 & 64) != 0) {
            i4 = fluidCloudInfo.serviceSwitch;
        }
        int i6 = i3;
        int i7 = i4;
        String str4 = str3;
        int i8 = i2;
        return fluidCloudInfo.copy(str, i, i8, str2, str4, i6, i7);
    }

    public final String component1() {
        return this.serviceId;
    }

    public final int component2() {
        return this.supportEntry;
    }

    public final int component3() {
        return this.serviceType;
    }

    public final String component4() {
        return this.icon;
    }

    public final String component5() {
        return this.name;
    }

    public final int component6() {
        return this.closeEntry;
    }

    public final int component7() {
        return this.serviceSwitch;
    }

    public final FluidCloudInfo copy(String str, int i, int i2, String str2, String str3, int i3, int i4) {
        return new FluidCloudInfo(str, i, i2, str2, str3, i3, i4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FluidCloudInfo)) {
            return false;
        }
        FluidCloudInfo fluidCloudInfo = (FluidCloudInfo) obj;
        return Intrinsics.areEqual(this.serviceId, fluidCloudInfo.serviceId) && this.supportEntry == fluidCloudInfo.supportEntry && this.serviceType == fluidCloudInfo.serviceType && Intrinsics.areEqual(this.icon, fluidCloudInfo.icon) && Intrinsics.areEqual(this.name, fluidCloudInfo.name) && this.closeEntry == fluidCloudInfo.closeEntry && this.serviceSwitch == fluidCloudInfo.serviceSwitch;
    }

    public final int getCloseEntry() {
        return this.closeEntry;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final String getName() {
        return this.name;
    }

    public final String getServiceId() {
        return this.serviceId;
    }

    public final int getServiceSwitch() {
        return this.serviceSwitch;
    }

    public final int getServiceType() {
        return this.serviceType;
    }

    public final int getSupportEntry() {
        return this.supportEntry;
    }

    public int hashCode() {
        String str = this.serviceId;
        int iC = a.c(this.serviceType, a.c(this.supportEntry, (str == null ? 0 : str.hashCode()) * 31, 31), 31);
        String str2 = this.icon;
        int iHashCode = (iC + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.name;
        return Integer.hashCode(this.serviceSwitch) + a.c(this.closeEntry, (iHashCode + (str3 != null ? str3.hashCode() : 0)) * 31, 31);
    }

    public String toString() {
        String str = this.serviceId;
        int i = this.supportEntry;
        int i2 = this.serviceType;
        String str2 = this.icon;
        String str3 = this.name;
        int i3 = this.closeEntry;
        int i4 = this.serviceSwitch;
        StringBuilder sbL = a.l(i, "FluidCloudInfo(serviceId=", str, ", supportEntry=", ", serviceType=");
        sbL.append(i2);
        sbL.append(", icon=");
        sbL.append(str2);
        sbL.append(", name=");
        a.y(sbL, str3, ", closeEntry=", i3, ", serviceSwitch=");
        return a.i(sbL, i4, ")");
    }
}
