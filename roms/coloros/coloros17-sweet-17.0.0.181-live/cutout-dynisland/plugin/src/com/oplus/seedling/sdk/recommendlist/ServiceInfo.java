package com.oplus.seedling.sdk.recommendlist;

import android.util.ArrayMap;
import com.heytap.log.a;
import com.oplus.pantanal.log.common.ILog;
import com.oplus.seedling.sdk.seedling.NewSeedlingCardOptions;
import com.oplus.seedling.sdk.seedling.SeedlingCardOptions;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.Oh;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class ServiceInfo implements Serializable {
    public static final Companion Companion = new Companion(null);
    public static final int NOT_SUPPORT_STRONG_REMIND = 1;
    public static final int SUPPORT_STRONG_REMIND = 2;
    private static final String TAG = "ServiceInfo";
    private static final long serialVersionUID = 1;
    private boolean cannotReduceRecommend;
    private int channelType;
    private int cloudRemindSwitch;
    private final ArrayMap<String, Object> extras;
    private boolean forceRebuild;
    private int groupPriority;
    private String hostPackage;
    private final String initData;
    private Long instanceId;
    private int intentCategory;
    private Long intentId;
    private boolean isGuaranteedCard;
    private int isParamsSendToSeedling;
    private NewSeedlingCardOptions newSeedlingCardOptions;
    private String policy;
    private final float score;
    private SeedlingCardOptions seedlingCardOptions;
    private int seedlingType;
    private int serviceCategory;
    private final String serviceId;
    private final int serviceType;
    private Map<Integer, String> sizeToCardConfig;
    private Map<Integer, Integer> sizeToCardType;
    private String subdomain;
    private final List<Integer> supportCardSizes;
    private final int supportEntrance;
    private final long timeStamp;
    private final long versionCode;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public ServiceInfo(String serviceId, int i, List<Integer> supportCardSizes, float f, int i2, String str, long j, long j2, int i3, boolean z, boolean z2, int i4, int i5, int i6, boolean z3, int i7, String subdomain, String str2, ArrayMap<String, Object> arrayMap, SeedlingCardOptions seedlingCardOptions, Long l, NewSeedlingCardOptions newSeedlingCardOptions, Long l2, String str3, Map<Integer, Integer> sizeToCardType, int i8, int i9, Map<Integer, String> sizeToCardConfig) {
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        Intrinsics.checkNotNullParameter(supportCardSizes, "supportCardSizes");
        Intrinsics.checkNotNullParameter(subdomain, "subdomain");
        Intrinsics.checkNotNullParameter(sizeToCardType, "sizeToCardType");
        Intrinsics.checkNotNullParameter(sizeToCardConfig, "sizeToCardConfig");
        this.serviceId = serviceId;
        this.serviceType = i;
        this.supportCardSizes = supportCardSizes;
        this.score = f;
        this.supportEntrance = i2;
        this.initData = str;
        this.timeStamp = j;
        this.versionCode = j2;
        this.isParamsSendToSeedling = i3;
        this.cannotReduceRecommend = z;
        this.forceRebuild = z2;
        this.serviceCategory = i4;
        this.channelType = i5;
        this.intentCategory = i6;
        this.isGuaranteedCard = z3;
        this.seedlingType = i7;
        this.subdomain = subdomain;
        this.hostPackage = str2;
        this.extras = arrayMap;
        this.seedlingCardOptions = seedlingCardOptions;
        this.instanceId = l;
        this.newSeedlingCardOptions = newSeedlingCardOptions;
        this.intentId = l2;
        this.policy = str3;
        this.sizeToCardType = sizeToCardType;
        this.cloudRemindSwitch = i8;
        this.groupPriority = i9;
        this.sizeToCardConfig = sizeToCardConfig;
    }

    private final int component5() {
        return this.supportEntrance;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ServiceInfo copy$default(ServiceInfo serviceInfo, String str, int i, List list, float f, int i2, String str2, long j, long j2, int i3, boolean z, boolean z2, int i4, int i5, int i6, boolean z3, int i7, String str3, String str4, ArrayMap arrayMap, SeedlingCardOptions seedlingCardOptions, Long l, NewSeedlingCardOptions newSeedlingCardOptions, Long l2, String str5, Map map, int i8, int i9, Map map2, int i10, Object obj) {
        Map map3;
        int i11;
        String str6 = (i10 & 1) != 0 ? serviceInfo.serviceId : str;
        int i12 = (i10 & 2) != 0 ? serviceInfo.serviceType : i;
        List list2 = (i10 & 4) != 0 ? serviceInfo.supportCardSizes : list;
        float f2 = (i10 & 8) != 0 ? serviceInfo.score : f;
        int i13 = (i10 & 16) != 0 ? serviceInfo.supportEntrance : i2;
        String str7 = (i10 & 32) != 0 ? serviceInfo.initData : str2;
        long j3 = (i10 & 64) != 0 ? serviceInfo.timeStamp : j;
        long j4 = (i10 & 128) != 0 ? serviceInfo.versionCode : j2;
        int i14 = (i10 & 256) != 0 ? serviceInfo.isParamsSendToSeedling : i3;
        boolean z4 = (i10 & 512) != 0 ? serviceInfo.cannotReduceRecommend : z;
        boolean z5 = (i10 & 1024) != 0 ? serviceInfo.forceRebuild : z2;
        int i15 = (i10 & 2048) != 0 ? serviceInfo.serviceCategory : i4;
        String str8 = str6;
        int i16 = (i10 & 4096) != 0 ? serviceInfo.channelType : i5;
        int i17 = (i10 & 8192) != 0 ? serviceInfo.intentCategory : i6;
        boolean z6 = (i10 & 16384) != 0 ? serviceInfo.isGuaranteedCard : z3;
        int i18 = (i10 & 32768) != 0 ? serviceInfo.seedlingType : i7;
        String str9 = (i10 & 65536) != 0 ? serviceInfo.subdomain : str3;
        String str10 = (i10 & 131072) != 0 ? serviceInfo.hostPackage : str4;
        ArrayMap arrayMap2 = (i10 & 262144) != 0 ? serviceInfo.extras : arrayMap;
        SeedlingCardOptions seedlingCardOptions2 = (i10 & 524288) != 0 ? serviceInfo.seedlingCardOptions : seedlingCardOptions;
        Long l3 = (i10 & 1048576) != 0 ? serviceInfo.instanceId : l;
        NewSeedlingCardOptions newSeedlingCardOptions2 = (i10 & 2097152) != 0 ? serviceInfo.newSeedlingCardOptions : newSeedlingCardOptions;
        Long l4 = (i10 & 4194304) != 0 ? serviceInfo.intentId : l2;
        String str11 = (i10 & 8388608) != 0 ? serviceInfo.policy : str5;
        Map map4 = (i10 & 16777216) != 0 ? serviceInfo.sizeToCardType : map;
        int i19 = (i10 & 33554432) != 0 ? serviceInfo.cloudRemindSwitch : i8;
        int i20 = (i10 & 67108864) != 0 ? serviceInfo.groupPriority : i9;
        if ((i10 & 134217728) != 0) {
            i11 = i20;
            map3 = serviceInfo.sizeToCardConfig;
        } else {
            map3 = map2;
            i11 = i20;
        }
        return serviceInfo.copy(str8, i12, list2, f2, i13, str7, j3, j4, i14, z4, z5, i15, i16, i17, z6, i18, str9, str10, arrayMap2, seedlingCardOptions2, l3, newSeedlingCardOptions2, l4, str11, map4, i19, i11, map3);
    }

    public static /* synthetic */ void getSeedlingCardOptions$annotations() {
    }

    public final String component1() {
        return this.serviceId;
    }

    public final boolean component10() {
        return this.cannotReduceRecommend;
    }

    public final boolean component11() {
        return this.forceRebuild;
    }

    public final int component12() {
        return this.serviceCategory;
    }

    public final int component13() {
        return this.channelType;
    }

    public final int component14() {
        return this.intentCategory;
    }

    public final boolean component15() {
        return this.isGuaranteedCard;
    }

    public final int component16() {
        return this.seedlingType;
    }

    public final String component17() {
        return this.subdomain;
    }

    public final String component18() {
        return this.hostPackage;
    }

    public final ArrayMap<String, Object> component19() {
        return this.extras;
    }

    public final int component2() {
        return this.serviceType;
    }

    public final SeedlingCardOptions component20() {
        return this.seedlingCardOptions;
    }

    public final Long component21() {
        return this.instanceId;
    }

    public final NewSeedlingCardOptions component22() {
        return this.newSeedlingCardOptions;
    }

    public final Long component23() {
        return this.intentId;
    }

    public final String component24() {
        return this.policy;
    }

    public final Map<Integer, Integer> component25() {
        return this.sizeToCardType;
    }

    public final int component26() {
        return this.cloudRemindSwitch;
    }

    public final int component27() {
        return this.groupPriority;
    }

    public final Map<Integer, String> component28() {
        return this.sizeToCardConfig;
    }

    public final List<Integer> component3() {
        return this.supportCardSizes;
    }

    public final float component4() {
        return this.score;
    }

    public final String component6() {
        return this.initData;
    }

    public final long component7() {
        return this.timeStamp;
    }

    public final long component8() {
        return this.versionCode;
    }

    public final int component9() {
        return this.isParamsSendToSeedling;
    }

    public final ServiceInfo copy(String serviceId, int i, List<Integer> supportCardSizes, float f, int i2, String str, long j, long j2, int i3, boolean z, boolean z2, int i4, int i5, int i6, boolean z3, int i7, String subdomain, String str2, ArrayMap<String, Object> arrayMap, SeedlingCardOptions seedlingCardOptions, Long l, NewSeedlingCardOptions newSeedlingCardOptions, Long l2, String str3, Map<Integer, Integer> sizeToCardType, int i8, int i9, Map<Integer, String> sizeToCardConfig) {
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        Intrinsics.checkNotNullParameter(supportCardSizes, "supportCardSizes");
        Intrinsics.checkNotNullParameter(subdomain, "subdomain");
        Intrinsics.checkNotNullParameter(sizeToCardType, "sizeToCardType");
        Intrinsics.checkNotNullParameter(sizeToCardConfig, "sizeToCardConfig");
        return new ServiceInfo(serviceId, i, supportCardSizes, f, i2, str, j, j2, i3, z, z2, i4, i5, i6, z3, i7, subdomain, str2, arrayMap, seedlingCardOptions, l, newSeedlingCardOptions, l2, str3, sizeToCardType, i8, i9, sizeToCardConfig);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ServiceInfo)) {
            return false;
        }
        ServiceInfo serviceInfo = (ServiceInfo) obj;
        return Intrinsics.areEqual(this.serviceId, serviceInfo.serviceId) && this.serviceType == serviceInfo.serviceType && Intrinsics.areEqual(this.supportCardSizes, serviceInfo.supportCardSizes) && Float.compare(this.score, serviceInfo.score) == 0 && this.supportEntrance == serviceInfo.supportEntrance && Intrinsics.areEqual(this.initData, serviceInfo.initData) && this.timeStamp == serviceInfo.timeStamp && this.versionCode == serviceInfo.versionCode && this.isParamsSendToSeedling == serviceInfo.isParamsSendToSeedling && this.cannotReduceRecommend == serviceInfo.cannotReduceRecommend && this.forceRebuild == serviceInfo.forceRebuild && this.serviceCategory == serviceInfo.serviceCategory && this.channelType == serviceInfo.channelType && this.intentCategory == serviceInfo.intentCategory && this.isGuaranteedCard == serviceInfo.isGuaranteedCard && this.seedlingType == serviceInfo.seedlingType && Intrinsics.areEqual(this.subdomain, serviceInfo.subdomain) && Intrinsics.areEqual(this.hostPackage, serviceInfo.hostPackage) && Intrinsics.areEqual(this.extras, serviceInfo.extras) && Intrinsics.areEqual(this.seedlingCardOptions, serviceInfo.seedlingCardOptions) && Intrinsics.areEqual(this.instanceId, serviceInfo.instanceId) && Intrinsics.areEqual(this.newSeedlingCardOptions, serviceInfo.newSeedlingCardOptions) && Intrinsics.areEqual(this.intentId, serviceInfo.intentId) && Intrinsics.areEqual(this.policy, serviceInfo.policy) && Intrinsics.areEqual(this.sizeToCardType, serviceInfo.sizeToCardType) && this.cloudRemindSwitch == serviceInfo.cloudRemindSwitch && this.groupPriority == serviceInfo.groupPriority && Intrinsics.areEqual(this.sizeToCardConfig, serviceInfo.sizeToCardConfig);
    }

    public final boolean getCannotReduceRecommend() {
        return this.cannotReduceRecommend;
    }

    public final int getChannelType() {
        return this.channelType;
    }

    public final int getCloudRemindSwitch() {
        return this.cloudRemindSwitch;
    }

    public final ArrayMap<String, Object> getExtras() {
        return this.extras;
    }

    public final boolean getForceRebuild() {
        return this.forceRebuild;
    }

    public final int getGroupPriority() {
        return this.groupPriority;
    }

    public final String getHostPackage() {
        return this.hostPackage;
    }

    public final String getInitData() {
        return this.initData;
    }

    public final Long getInstanceId() {
        return this.instanceId;
    }

    public final int getIntentCategory() {
        return this.intentCategory;
    }

    public final Long getIntentId() {
        return this.intentId;
    }

    public final NewSeedlingCardOptions getNewSeedlingCardOptions() {
        return this.newSeedlingCardOptions;
    }

    public final String getPolicy() {
        return this.policy;
    }

    public final float getScore() {
        return this.score;
    }

    public final SeedlingCardOptions getSeedlingCardOptions() {
        return this.seedlingCardOptions;
    }

    public final int getSeedlingType() {
        return this.seedlingType;
    }

    public final int getServiceCategory() {
        return this.serviceCategory;
    }

    public final String getServiceId() {
        return this.serviceId;
    }

    public final int getServiceType() {
        return this.serviceType;
    }

    public final Map<Integer, String> getSizeToCardConfig() {
        return this.sizeToCardConfig;
    }

    public final Map<Integer, Integer> getSizeToCardType() {
        return this.sizeToCardType;
    }

    public final String getSubdomain() {
        return this.subdomain;
    }

    public final List<Integer> getSupportCardSizes() {
        return this.supportCardSizes;
    }

    public final long getTimeStamp() {
        return this.timeStamp;
    }

    public final String getUTraceIntentContext() {
        ArrayMap<String, Object> arrayMap = this.extras;
        if (arrayMap == null) {
            ILog.DefaultImpls.i$default(Oh.b, TAG, "getUTraceIntentContext,extras == null", false, null, false, 0, false, null, 252, null);
            return null;
        }
        Object obj = arrayMap.get("uTraceIntentContext");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public final long getVersionCode() {
        return this.versionCode;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [int] */
    /* JADX WARN: Type inference failed for: r0v14, types: [int] */
    /* JADX WARN: Type inference failed for: r0v19, types: [int] */
    /* JADX WARN: Type inference failed for: r2v11, types: [int] */
    /* JADX WARN: Type inference failed for: r2v13, types: [int] */
    /* JADX WARN: Type inference failed for: r2v50 */
    /* JADX WARN: Type inference failed for: r2v51 */
    /* JADX WARN: Type inference failed for: r2v53 */
    /* JADX WARN: Type inference failed for: r2v54 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [int] */
    /* JADX WARN: Type inference failed for: r4v4 */
    public int hashCode() {
        int iC = a.c(this.supportEntrance, a.b(this.score, (this.supportCardSizes.hashCode() + a.c(this.serviceType, this.serviceId.hashCode() * 31, 31)) * 31, 31), 31);
        String str = this.initData;
        int iC2 = a.c(this.isParamsSendToSeedling, AbstractC0517rj.c(this.versionCode, AbstractC0517rj.c(this.timeStamp, (iC + (str == null ? 0 : str.hashCode())) * 31, 31), 31), 31);
        boolean z = this.cannotReduceRecommend;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        int i = (iC2 + r2) * 31;
        boolean z2 = this.forceRebuild;
        ?? r3 = z2;
        if (z2) {
            r3 = 1;
        }
        int iC3 = a.c(this.intentCategory, a.c(this.channelType, a.c(this.serviceCategory, (i + r3) * 31, 31), 31), 31);
        boolean z3 = this.isGuaranteedCard;
        int iB = AbstractC0517rj.b(a.c(this.seedlingType, (iC3 + (z3 ? 1 : z3)) * 31, 31), 31, this.subdomain);
        String str2 = this.hostPackage;
        int iHashCode = (iB + (str2 == null ? 0 : str2.hashCode())) * 31;
        ArrayMap<String, Object> arrayMap = this.extras;
        int iHashCode2 = (iHashCode + (arrayMap == null ? 0 : arrayMap.hashCode())) * 31;
        SeedlingCardOptions seedlingCardOptions = this.seedlingCardOptions;
        int iHashCode3 = (iHashCode2 + (seedlingCardOptions == null ? 0 : seedlingCardOptions.hashCode())) * 31;
        Long l = this.instanceId;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        NewSeedlingCardOptions newSeedlingCardOptions = this.newSeedlingCardOptions;
        int iHashCode5 = (iHashCode4 + (newSeedlingCardOptions == null ? 0 : newSeedlingCardOptions.hashCode())) * 31;
        Long l2 = this.intentId;
        int iHashCode6 = (iHashCode5 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str3 = this.policy;
        return this.sizeToCardConfig.hashCode() + a.c(this.groupPriority, a.c(this.cloudRemindSwitch, (this.sizeToCardType.hashCode() + ((iHashCode6 + (str3 != null ? str3.hashCode() : 0)) * 31)) * 31, 31), 31);
    }

    public final boolean isGuaranteedCard() {
        return this.isGuaranteedCard;
    }

    public final int isParamsSendToSeedling() {
        return this.isParamsSendToSeedling;
    }

    public final boolean isSupportEntrance(int i) {
        int i2 = this.supportEntrance;
        return (i2 & i) == i || i2 == 0;
    }

    public final boolean isSupportSize(int i) {
        return this.supportCardSizes.contains(Integer.valueOf(i));
    }

    public final boolean isSupportStrongRemind() {
        return this.cloudRemindSwitch == 2;
    }

    public final void setCannotReduceRecommend(boolean z) {
        this.cannotReduceRecommend = z;
    }

    public final void setChannelType(int i) {
        this.channelType = i;
    }

    public final void setCloudRemindSwitch(int i) {
        this.cloudRemindSwitch = i;
    }

    public final void setForceRebuild(boolean z) {
        this.forceRebuild = z;
    }

    public final void setGroupPriority(int i) {
        this.groupPriority = i;
    }

    public final void setGuaranteedCard(boolean z) {
        this.isGuaranteedCard = z;
    }

    public final void setHostPackage(String str) {
        this.hostPackage = str;
    }

    public final void setInstanceId(Long l) {
        this.instanceId = l;
    }

    public final void setIntentCategory(int i) {
        this.intentCategory = i;
    }

    public final void setIntentId(Long l) {
        this.intentId = l;
    }

    public final void setNewSeedlingCardOptions(NewSeedlingCardOptions newSeedlingCardOptions) {
        this.newSeedlingCardOptions = newSeedlingCardOptions;
    }

    public final void setParamsSendToSeedling(int i) {
        this.isParamsSendToSeedling = i;
    }

    public final void setPolicy(String str) {
        this.policy = str;
    }

    public final void setSeedlingCardOptions(SeedlingCardOptions seedlingCardOptions) {
        this.seedlingCardOptions = seedlingCardOptions;
    }

    public final void setSeedlingType(int i) {
        this.seedlingType = i;
    }

    public final void setServiceCategory(int i) {
        this.serviceCategory = i;
    }

    public final void setSizeToCardConfig(Map<Integer, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.sizeToCardConfig = map;
    }

    public final void setSizeToCardType(Map<Integer, Integer> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.sizeToCardType = map;
    }

    public final void setSubdomain(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.subdomain = str;
    }

    public final void setUTraceIntentContext(String str) {
        ArrayMap<String, Object> arrayMap = this.extras;
        if (arrayMap != null) {
            arrayMap.put("uTraceIntentContext", str);
        }
    }

    public String toString() {
        String str = this.serviceId;
        int i = this.serviceType;
        List<Integer> list = this.supportCardSizes;
        float f = this.score;
        int i2 = this.supportEntrance;
        String str2 = this.initData;
        long j = this.timeStamp;
        long j2 = this.versionCode;
        int i3 = this.isParamsSendToSeedling;
        boolean z = this.cannotReduceRecommend;
        boolean z2 = this.forceRebuild;
        int i4 = this.serviceCategory;
        int i5 = this.channelType;
        int i6 = this.intentCategory;
        boolean z3 = this.isGuaranteedCard;
        int i7 = this.seedlingType;
        String str3 = this.subdomain;
        String str4 = this.hostPackage;
        ArrayMap<String, Object> arrayMap = this.extras;
        SeedlingCardOptions seedlingCardOptions = this.seedlingCardOptions;
        Long l = this.instanceId;
        NewSeedlingCardOptions newSeedlingCardOptions = this.newSeedlingCardOptions;
        Long l2 = this.intentId;
        String str5 = this.policy;
        Map<Integer, Integer> map = this.sizeToCardType;
        int i8 = this.cloudRemindSwitch;
        int i9 = this.groupPriority;
        Map<Integer, String> map2 = this.sizeToCardConfig;
        StringBuilder sbL = a.l(i, "ServiceInfo(serviceId=", str, ", serviceType=", ", supportCardSizes=");
        sbL.append(list);
        sbL.append(", score=");
        sbL.append(f);
        sbL.append(", supportEntrance=");
        sbL.append(i2);
        sbL.append(", initData=");
        sbL.append(str2);
        sbL.append(", timeStamp=");
        sbL.append(j);
        sbL.append(", versionCode=");
        sbL.append(j2);
        sbL.append(", isParamsSendToSeedling=");
        sbL.append(i3);
        sbL.append(", cannotReduceRecommend=");
        sbL.append(z);
        sbL.append(", forceRebuild=");
        sbL.append(z2);
        sbL.append(", serviceCategory=");
        sbL.append(i4);
        sbL.append(", channelType=");
        a.x(sbL, i5, ", intentCategory=", i6, ", isGuaranteedCard=");
        sbL.append(z3);
        sbL.append(", seedlingType=");
        sbL.append(i7);
        sbL.append(", subdomain=");
        a.z(sbL, str3, ", hostPackage=", str4, ", extras=");
        sbL.append(arrayMap);
        sbL.append(", seedlingCardOptions=");
        sbL.append(seedlingCardOptions);
        sbL.append(", instanceId=");
        sbL.append(l);
        sbL.append(", newSeedlingCardOptions=");
        sbL.append(newSeedlingCardOptions);
        sbL.append(", intentId=");
        sbL.append(l2);
        sbL.append(", policy=");
        sbL.append(str5);
        sbL.append(", sizeToCardType=");
        sbL.append(map);
        sbL.append(", cloudRemindSwitch=");
        sbL.append(i8);
        sbL.append(", groupPriority=");
        sbL.append(i9);
        sbL.append(", sizeToCardConfig=");
        sbL.append(map2);
        sbL.append(")");
        return sbL.toString();
    }

    public /* synthetic */ ServiceInfo(String str, int i, List list, float f, int i2, String str2, long j, long j2, int i3, boolean z, boolean z2, int i4, int i5, int i6, boolean z3, int i7, String str3, String str4, ArrayMap arrayMap, SeedlingCardOptions seedlingCardOptions, Long l, NewSeedlingCardOptions newSeedlingCardOptions, Long l2, String str5, Map map, int i8, int i9, Map map2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, list, f, i2, (i10 & 32) != 0 ? null : str2, j, (i10 & 128) != 0 ? 0L : j2, (i10 & 256) != 0 ? 0 : i3, (i10 & 512) != 0 ? false : z, (i10 & 1024) != 0 ? false : z2, (i10 & 2048) != 0 ? 1 : i4, (i10 & 4096) != 0 ? 1 : i5, (i10 & 8192) != 0 ? 0 : i6, (i10 & 16384) != 0 ? false : z3, (32768 & i10) != 0 ? 1 : i7, (65536 & i10) != 0 ? "" : str3, str4, (262144 & i10) != 0 ? null : arrayMap, (524288 & i10) != 0 ? null : seedlingCardOptions, (1048576 & i10) != 0 ? null : l, (2097152 & i10) != 0 ? null : newSeedlingCardOptions, (4194304 & i10) != 0 ? null : l2, (8388608 & i10) != 0 ? null : str5, (16777216 & i10) != 0 ? new LinkedHashMap() : map, (33554432 & i10) != 0 ? 1 : i8, (67108864 & i10) != 0 ? 4 : i9, (i10 & 134217728) != 0 ? new LinkedHashMap() : map2);
    }

    public /* synthetic */ ServiceInfo(String str, int i, List list, float f, int i2, String str2, long j, long j2, ArrayMap arrayMap, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, list, f, i2, (i3 & 32) != 0 ? null : str2, j, (i3 & 128) != 0 ? 0L : j2, (i3 & 256) != 0 ? null : arrayMap);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ServiceInfo(String serviceId, int i, List<Integer> supportCardSizes, float f, int i2, String str, long j, long j2, ArrayMap<String, Object> arrayMap) {
        this(serviceId, i, supportCardSizes, f, i2, str, j, j2, 0, false, false, 1, 1, 0, false, 1, "", "", arrayMap, null, null, null, null, null, null, 0, 0, null, 267911168, null);
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        Intrinsics.checkNotNullParameter(supportCardSizes, "supportCardSizes");
    }
}
