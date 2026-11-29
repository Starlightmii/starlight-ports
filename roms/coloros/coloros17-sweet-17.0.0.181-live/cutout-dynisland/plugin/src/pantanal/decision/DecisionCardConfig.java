package pantanal.decision;

import com.heytap.log.a;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class DecisionCardConfig {
    private final int category;
    private final String componentName;
    private final String desc;
    private final String instantCardUrl;
    private final int maxUpdateFrequency;
    private final int minActiveUpdateInterval;
    private final String name;
    private final String packageName;
    private final int protocol;
    private final String serviceId;
    private final int size;
    private final boolean supportActiveUpdate;
    private final boolean supportSuperChannel;
    private final int type;
    private final int updatePriority;

    public DecisionCardConfig() {
        this(null, 0, null, null, 0, null, null, 0, false, 0, 0, 0, 0, null, false, 32767, null);
    }

    public final String component1() {
        return this.serviceId;
    }

    public final int component10() {
        return this.minActiveUpdateInterval;
    }

    public final int component11() {
        return this.updatePriority;
    }

    public final int component12() {
        return this.maxUpdateFrequency;
    }

    public final int component13() {
        return this.protocol;
    }

    public final String component14() {
        return this.instantCardUrl;
    }

    public final boolean component15() {
        return this.supportSuperChannel;
    }

    public final int component2() {
        return this.type;
    }

    public final String component3() {
        return this.name;
    }

    public final String component4() {
        return this.desc;
    }

    public final int component5() {
        return this.size;
    }

    public final String component6() {
        return this.packageName;
    }

    public final String component7() {
        return this.componentName;
    }

    public final int component8() {
        return this.category;
    }

    public final boolean component9() {
        return this.supportActiveUpdate;
    }

    public final DecisionCardConfig copy(String serviceId, int i, String name, String desc, int i2, String packageName, String componentName, int i3, boolean z, int i4, int i5, int i6, int i7, String instantCardUrl, boolean z2) {
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        Intrinsics.checkNotNullParameter(instantCardUrl, "instantCardUrl");
        return new DecisionCardConfig(serviceId, i, name, desc, i2, packageName, componentName, i3, z, i4, i5, i6, i7, instantCardUrl, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DecisionCardConfig)) {
            return false;
        }
        DecisionCardConfig decisionCardConfig = (DecisionCardConfig) obj;
        return Intrinsics.areEqual(this.serviceId, decisionCardConfig.serviceId) && this.type == decisionCardConfig.type && Intrinsics.areEqual(this.name, decisionCardConfig.name) && Intrinsics.areEqual(this.desc, decisionCardConfig.desc) && this.size == decisionCardConfig.size && Intrinsics.areEqual(this.packageName, decisionCardConfig.packageName) && Intrinsics.areEqual(this.componentName, decisionCardConfig.componentName) && this.category == decisionCardConfig.category && this.supportActiveUpdate == decisionCardConfig.supportActiveUpdate && this.minActiveUpdateInterval == decisionCardConfig.minActiveUpdateInterval && this.updatePriority == decisionCardConfig.updatePriority && this.maxUpdateFrequency == decisionCardConfig.maxUpdateFrequency && this.protocol == decisionCardConfig.protocol && Intrinsics.areEqual(this.instantCardUrl, decisionCardConfig.instantCardUrl) && this.supportSuperChannel == decisionCardConfig.supportSuperChannel;
    }

    public final int getCategory() {
        return this.category;
    }

    public final String getComponentName() {
        return this.componentName;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getInstantCardUrl() {
        return this.instantCardUrl;
    }

    public final int getMaxUpdateFrequency() {
        return this.maxUpdateFrequency;
    }

    public final int getMinActiveUpdateInterval() {
        return this.minActiveUpdateInterval;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final int getProtocol() {
        return this.protocol;
    }

    public final String getServiceId() {
        return this.serviceId;
    }

    public final int getSize() {
        return this.size;
    }

    public final boolean getSupportActiveUpdate() {
        return this.supportActiveUpdate;
    }

    public final boolean getSupportSuperChannel() {
        return this.supportSuperChannel;
    }

    public final int getType() {
        return this.type;
    }

    public final int getUpdatePriority() {
        return this.updatePriority;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [int] */
    /* JADX WARN: Type inference failed for: r0v17, types: [int] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v8, types: [int] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2 */
    public int hashCode() {
        int iC = a.c(this.category, AbstractC0517rj.b(AbstractC0517rj.b(a.c(this.size, AbstractC0517rj.b(AbstractC0517rj.b(a.c(this.type, this.serviceId.hashCode() * 31, 31), 31, this.name), 31, this.desc), 31), 31, this.packageName), 31, this.componentName), 31);
        boolean z = this.supportActiveUpdate;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        int iB = AbstractC0517rj.b(a.c(this.protocol, a.c(this.maxUpdateFrequency, a.c(this.updatePriority, a.c(this.minActiveUpdateInterval, (iC + r2) * 31, 31), 31), 31), 31), 31, this.instantCardUrl);
        boolean z2 = this.supportSuperChannel;
        return iB + (z2 ? 1 : z2);
    }

    public final boolean isValid() {
        return this.type != -1 && this.packageName.length() > 0 && this.componentName.length() > 0;
    }

    public String toString() {
        String str = this.serviceId;
        int i = this.type;
        String str2 = this.name;
        String str3 = this.desc;
        int i2 = this.size;
        String str4 = this.packageName;
        String str5 = this.componentName;
        int i3 = this.category;
        boolean z = this.supportActiveUpdate;
        int i4 = this.minActiveUpdateInterval;
        int i5 = this.updatePriority;
        int i6 = this.maxUpdateFrequency;
        int i7 = this.protocol;
        String str6 = this.instantCardUrl;
        boolean z2 = this.supportSuperChannel;
        StringBuilder sbL = a.l(i, "DecisionCardConfig(serviceId=", str, ", type=", ", name=");
        a.z(sbL, str2, ", desc=", str3, ", size=");
        sbL.append(i2);
        sbL.append(", packageName=");
        sbL.append(str4);
        sbL.append(", componentName=");
        a.y(sbL, str5, ", category=", i3, ", supportActiveUpdate=");
        sbL.append(z);
        sbL.append(", minActiveUpdateInterval=");
        sbL.append(i4);
        sbL.append(", updatePriority=");
        a.x(sbL, i5, ", maxUpdateFrequency=", i6, ", protocol=");
        sbL.append(i7);
        sbL.append(", instantCardUrl=");
        sbL.append(str6);
        sbL.append(", supportSuperChannel=");
        sbL.append(z2);
        sbL.append(")");
        return sbL.toString();
    }

    public DecisionCardConfig(String serviceId, int i, String name, String desc, int i2, String packageName, String componentName, int i3, boolean z, int i4, int i5, int i6, int i7, String instantCardUrl, boolean z2) {
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        Intrinsics.checkNotNullParameter(instantCardUrl, "instantCardUrl");
        this.serviceId = serviceId;
        this.type = i;
        this.name = name;
        this.desc = desc;
        this.size = i2;
        this.packageName = packageName;
        this.componentName = componentName;
        this.category = i3;
        this.supportActiveUpdate = z;
        this.minActiveUpdateInterval = i4;
        this.updatePriority = i5;
        this.maxUpdateFrequency = i6;
        this.protocol = i7;
        this.instantCardUrl = instantCardUrl;
        this.supportSuperChannel = z2;
    }

    public /* synthetic */ DecisionCardConfig(String str, int i, String str2, String str3, int i2, String str4, String str5, int i3, boolean z, int i4, int i5, int i6, int i7, String str6, boolean z2, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this((i8 & 1) != 0 ? "" : str, (i8 & 2) != 0 ? -1 : i, (i8 & 4) != 0 ? "" : str2, (i8 & 8) != 0 ? "" : str3, (i8 & 16) != 0 ? 2 : i2, (i8 & 32) != 0 ? "" : str4, (i8 & 64) != 0 ? "" : str5, (i8 & 128) == 0 ? i3 : 2, (i8 & 256) != 0 ? false : z, (i8 & 512) == 0 ? i4 : -1, (i8 & 1024) != 0 ? 1 : i5, (i8 & 2048) != 0 ? 1 : i6, (i8 & 4096) == 0 ? i7 : 1, (i8 & 8192) == 0 ? str6 : "", (i8 & 16384) != 0 ? false : z2);
    }
}
