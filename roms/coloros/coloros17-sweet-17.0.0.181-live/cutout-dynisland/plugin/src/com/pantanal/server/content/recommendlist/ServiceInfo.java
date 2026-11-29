package com.pantanal.server.content.recommendlist;

import android.util.ArrayMap;
import com.heytap.log.a;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.utrace.lib.SdkConfigData;
import com.oplus.utrace.sdk.UTraceContext;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class ServiceInfo implements Serializable {
    public static final Companion Companion = new Companion(null);
    private static final String KEY_FEEDBACK_CONFIG = "feedback_config";
    private static final String KEY_INTENT_FEEDBACK_TYPE = "intent_feedback_type";
    private static final String KEY_TRACE_ID = "trace_id";
    private static final long serialVersionUID = 1;
    private String brandCode;
    private boolean cannotReduceRecommend;
    private int cardSleeveType;
    private int channelType;
    private int cloudRemindSwitch;
    private int combinationStrategy;
    private int expectSceneCnt;
    private ArrayMap<String, Object> extras;
    private long focusTime;
    private Long focusTimestamp;
    private boolean forceGuaranteed;
    private boolean forceRebuild;
    private int groupPriority;
    private boolean homeFlag;
    private String hostPackage;
    private final String initData;
    private Long instanceId;
    private int intentCategory;
    private Long intentId;
    private String intentParams;
    private int intentPosition;
    private boolean isGuaranteedCard;
    private int isParamsSendToSeedling;
    private boolean isSceneFocus;
    private boolean isSupportMultiInstance;
    private boolean needToWaitCardData;
    private String policy;
    private long sceneCreateTime;
    private long sceneId;
    private int sceneLevel;
    private float sceneScore;
    private boolean sceneShouldFocus;
    private int sceneStatus;
    private long sceneUpdateTime;
    private int sceneWeight;
    private final float score;
    private String seedlingCardOptions;
    private int seedlingType;
    private int serviceCategory;
    private final String serviceId;
    private String serviceInstanceId;
    private String serviceLevel;
    private int serviceStatus;
    private final int serviceType;
    private boolean shouldFocus;
    private Map<Integer, String> sizeToCardConfig;
    private Map<Integer, Integer> sizeToCardType;
    private String subdomain;
    private List<Integer> supportCardSizes;
    private final int supportEntrance;
    private int switchType;
    private long timeStamp;
    private long updateTime;
    private int useTemplate;
    private UTraceContext utraceContext;
    private final long versionCode;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public ServiceInfo(String serviceId, String serviceInstanceId, int i, List<Integer> supportCardSizes, float f, int i2, String str, long j, long j2, String str2, int i3, boolean z, boolean z2, int i4, int i5, int i6, boolean z3, int i7, int i8, ArrayMap<String, Object> arrayMap, String str3, String str4, String str5, Long l, Long l2, String str6, UTraceContext uTraceContext, Map<Integer, Integer> sizeToCardType, Map<Integer, String> sizeToCardConfig, int i9, boolean z4, Long l3, int i10, boolean z5, boolean z6, String str7, long j3, int i11, long j4, long j5, int i12, int i13, float f2, boolean z7, int i14, boolean z8, long j6, int i15, int i16, boolean z9, int i17, int i18, boolean z10, String str8, int i19, long j7) {
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        Intrinsics.checkNotNullParameter(serviceInstanceId, "serviceInstanceId");
        Intrinsics.checkNotNullParameter(supportCardSizes, "supportCardSizes");
        Intrinsics.checkNotNullParameter(sizeToCardType, "sizeToCardType");
        Intrinsics.checkNotNullParameter(sizeToCardConfig, "sizeToCardConfig");
        this.serviceId = serviceId;
        this.serviceInstanceId = serviceInstanceId;
        this.serviceType = i;
        this.supportCardSizes = supportCardSizes;
        this.score = f;
        this.supportEntrance = i2;
        this.initData = str;
        this.timeStamp = j;
        this.versionCode = j2;
        this.subdomain = str2;
        this.isParamsSendToSeedling = i3;
        this.cannotReduceRecommend = z;
        this.forceRebuild = z2;
        this.serviceCategory = i4;
        this.channelType = i5;
        this.intentCategory = i6;
        this.isGuaranteedCard = z3;
        this.seedlingType = i7;
        this.useTemplate = i8;
        this.extras = arrayMap;
        this.hostPackage = str3;
        this.seedlingCardOptions = str4;
        this.intentParams = str5;
        this.instanceId = l;
        this.intentId = l2;
        this.policy = str6;
        this.utraceContext = uTraceContext;
        this.sizeToCardType = sizeToCardType;
        this.sizeToCardConfig = sizeToCardConfig;
        this.cloudRemindSwitch = i9;
        this.shouldFocus = z4;
        this.focusTimestamp = l3;
        this.groupPriority = i10;
        this.needToWaitCardData = z5;
        this.isSupportMultiInstance = z6;
        this.serviceLevel = str7;
        this.sceneId = j3;
        this.cardSleeveType = i11;
        this.sceneCreateTime = j4;
        this.sceneUpdateTime = j5;
        this.sceneWeight = i12;
        this.sceneStatus = i13;
        this.sceneScore = f2;
        this.sceneShouldFocus = z7;
        this.serviceStatus = i14;
        this.isSceneFocus = z8;
        this.focusTime = j6;
        this.expectSceneCnt = i15;
        this.combinationStrategy = i16;
        this.homeFlag = z9;
        this.sceneLevel = i17;
        this.intentPosition = i18;
        this.forceGuaranteed = z10;
        this.brandCode = str8;
        this.switchType = i19;
        this.updateTime = j7;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ServiceInfo copy$default(ServiceInfo serviceInfo, String str, String str2, int i, List list, float f, int i2, String str3, long j, long j2, String str4, int i3, boolean z, boolean z2, int i4, int i5, int i6, boolean z3, int i7, int i8, ArrayMap arrayMap, String str5, String str6, String str7, Long l, Long l2, String str8, UTraceContext uTraceContext, Map map, Map map2, int i9, boolean z4, Long l3, int i10, boolean z5, boolean z6, String str9, long j3, int i11, long j4, long j5, int i12, int i13, float f2, boolean z7, int i14, boolean z8, long j6, int i15, int i16, boolean z9, int i17, int i18, boolean z10, String str10, int i19, long j7, int i20, int i21, Object obj) {
        long j8;
        int i22;
        int i23;
        String str11 = (i20 & 1) != 0 ? serviceInfo.serviceId : str;
        String str12 = (i20 & 2) != 0 ? serviceInfo.serviceInstanceId : str2;
        int i24 = (i20 & 4) != 0 ? serviceInfo.serviceType : i;
        List list2 = (i20 & 8) != 0 ? serviceInfo.supportCardSizes : list;
        float f3 = (i20 & 16) != 0 ? serviceInfo.score : f;
        int i25 = (i20 & 32) != 0 ? serviceInfo.supportEntrance : i2;
        String str13 = (i20 & 64) != 0 ? serviceInfo.initData : str3;
        long j9 = (i20 & 128) != 0 ? serviceInfo.timeStamp : j;
        long j10 = (i20 & 256) != 0 ? serviceInfo.versionCode : j2;
        String str14 = (i20 & 512) != 0 ? serviceInfo.subdomain : str4;
        int i26 = (i20 & 1024) != 0 ? serviceInfo.isParamsSendToSeedling : i3;
        String str15 = str11;
        boolean z11 = (i20 & 2048) != 0 ? serviceInfo.cannotReduceRecommend : z;
        boolean z12 = (i20 & 4096) != 0 ? serviceInfo.forceRebuild : z2;
        int i27 = (i20 & 8192) != 0 ? serviceInfo.serviceCategory : i4;
        int i28 = (i20 & 16384) != 0 ? serviceInfo.channelType : i5;
        int i29 = (i20 & 32768) != 0 ? serviceInfo.intentCategory : i6;
        boolean z13 = (i20 & 65536) != 0 ? serviceInfo.isGuaranteedCard : z3;
        int i30 = (i20 & 131072) != 0 ? serviceInfo.seedlingType : i7;
        int i31 = (i20 & 262144) != 0 ? serviceInfo.useTemplate : i8;
        ArrayMap arrayMap2 = (i20 & 524288) != 0 ? serviceInfo.extras : arrayMap;
        String str16 = (i20 & 1048576) != 0 ? serviceInfo.hostPackage : str5;
        String str17 = (i20 & 2097152) != 0 ? serviceInfo.seedlingCardOptions : str6;
        String str18 = (i20 & 4194304) != 0 ? serviceInfo.intentParams : str7;
        Long l4 = (i20 & 8388608) != 0 ? serviceInfo.instanceId : l;
        Long l5 = (i20 & 16777216) != 0 ? serviceInfo.intentId : l2;
        String str19 = (i20 & 33554432) != 0 ? serviceInfo.policy : str8;
        UTraceContext uTraceContext2 = (i20 & 67108864) != 0 ? serviceInfo.utraceContext : uTraceContext;
        Map map3 = (i20 & 134217728) != 0 ? serviceInfo.sizeToCardType : map;
        Map map4 = (i20 & 268435456) != 0 ? serviceInfo.sizeToCardConfig : map2;
        int i32 = (i20 & 536870912) != 0 ? serviceInfo.cloudRemindSwitch : i9;
        boolean z14 = (i20 & 1073741824) != 0 ? serviceInfo.shouldFocus : z4;
        Long l6 = (i20 & Integer.MIN_VALUE) != 0 ? serviceInfo.focusTimestamp : l3;
        int i33 = (i21 & 1) != 0 ? serviceInfo.groupPriority : i10;
        boolean z15 = (i21 & 2) != 0 ? serviceInfo.needToWaitCardData : z5;
        boolean z16 = (i21 & 4) != 0 ? serviceInfo.isSupportMultiInstance : z6;
        String str20 = (i21 & 8) != 0 ? serviceInfo.serviceLevel : str9;
        long j11 = (i21 & 16) != 0 ? serviceInfo.sceneId : j3;
        String str21 = str20;
        long j12 = j11;
        int i34 = (i21 & 32) != 0 ? serviceInfo.cardSleeveType : i11;
        long j13 = (i21 & 64) != 0 ? serviceInfo.sceneCreateTime : j4;
        long j14 = (i21 & 128) != 0 ? serviceInfo.sceneUpdateTime : j5;
        int i35 = (i21 & 256) != 0 ? serviceInfo.sceneWeight : i12;
        int i36 = (i21 & 512) != 0 ? serviceInfo.sceneStatus : i13;
        float f4 = (i21 & 1024) != 0 ? serviceInfo.sceneScore : f2;
        boolean z17 = (i21 & 2048) != 0 ? serviceInfo.sceneShouldFocus : z7;
        int i37 = (i21 & 4096) != 0 ? serviceInfo.serviceStatus : i14;
        boolean z18 = (i21 & 8192) != 0 ? serviceInfo.isSceneFocus : z8;
        long j15 = (i21 & 16384) != 0 ? serviceInfo.focusTime : j6;
        int i38 = (i21 & 32768) != 0 ? serviceInfo.expectSceneCnt : i15;
        int i39 = (i21 & 65536) != 0 ? serviceInfo.combinationStrategy : i16;
        int i40 = i38;
        boolean z19 = (i21 & 131072) != 0 ? serviceInfo.homeFlag : z9;
        int i41 = (i21 & 262144) != 0 ? serviceInfo.sceneLevel : i17;
        int i42 = (i21 & 524288) != 0 ? serviceInfo.intentPosition : i18;
        boolean z20 = (i21 & 1048576) != 0 ? serviceInfo.forceGuaranteed : z10;
        String str22 = (i21 & 2097152) != 0 ? serviceInfo.brandCode : str10;
        int i43 = (i21 & 4194304) != 0 ? serviceInfo.switchType : i19;
        if ((i21 & 8388608) != 0) {
            i23 = i39;
            i22 = i43;
            j8 = serviceInfo.updateTime;
        } else {
            j8 = j7;
            i22 = i43;
            i23 = i39;
        }
        return serviceInfo.copy(str15, str12, i24, list2, f3, i25, str13, j9, j10, str14, i26, z11, z12, i27, i28, i29, z13, i30, i31, arrayMap2, str16, str17, str18, l4, l5, str19, uTraceContext2, map3, map4, i32, z14, l6, i33, z15, z16, str21, j12, i34, j13, j14, i35, i36, f4, z17, i37, z18, j15, i40, i23, z19, i41, i42, z20, str22, i22, j8);
    }

    public final String component1() {
        return this.serviceId;
    }

    public final String component10() {
        return this.subdomain;
    }

    public final int component11() {
        return this.isParamsSendToSeedling;
    }

    public final boolean component12() {
        return this.cannotReduceRecommend;
    }

    public final boolean component13() {
        return this.forceRebuild;
    }

    public final int component14() {
        return this.serviceCategory;
    }

    public final int component15() {
        return this.channelType;
    }

    public final int component16() {
        return this.intentCategory;
    }

    public final boolean component17() {
        return this.isGuaranteedCard;
    }

    public final int component18() {
        return this.seedlingType;
    }

    public final int component19() {
        return this.useTemplate;
    }

    public final String component2() {
        return this.serviceInstanceId;
    }

    public final ArrayMap<String, Object> component20() {
        return this.extras;
    }

    public final String component21() {
        return this.hostPackage;
    }

    public final String component22() {
        return this.seedlingCardOptions;
    }

    public final String component23() {
        return this.intentParams;
    }

    public final Long component24() {
        return this.instanceId;
    }

    public final Long component25() {
        return this.intentId;
    }

    public final String component26() {
        return this.policy;
    }

    public final UTraceContext component27() {
        return this.utraceContext;
    }

    public final Map<Integer, Integer> component28() {
        return this.sizeToCardType;
    }

    public final Map<Integer, String> component29() {
        return this.sizeToCardConfig;
    }

    public final int component3() {
        return this.serviceType;
    }

    public final int component30() {
        return this.cloudRemindSwitch;
    }

    public final boolean component31() {
        return this.shouldFocus;
    }

    public final Long component32() {
        return this.focusTimestamp;
    }

    public final int component33() {
        return this.groupPriority;
    }

    public final boolean component34() {
        return this.needToWaitCardData;
    }

    public final boolean component35() {
        return this.isSupportMultiInstance;
    }

    public final String component36() {
        return this.serviceLevel;
    }

    public final long component37() {
        return this.sceneId;
    }

    public final int component38() {
        return this.cardSleeveType;
    }

    public final long component39() {
        return this.sceneCreateTime;
    }

    public final List<Integer> component4() {
        return this.supportCardSizes;
    }

    public final long component40() {
        return this.sceneUpdateTime;
    }

    public final int component41() {
        return this.sceneWeight;
    }

    public final int component42() {
        return this.sceneStatus;
    }

    public final float component43() {
        return this.sceneScore;
    }

    public final boolean component44() {
        return this.sceneShouldFocus;
    }

    public final int component45() {
        return this.serviceStatus;
    }

    public final boolean component46() {
        return this.isSceneFocus;
    }

    public final long component47() {
        return this.focusTime;
    }

    public final int component48() {
        return this.expectSceneCnt;
    }

    public final int component49() {
        return this.combinationStrategy;
    }

    public final float component5() {
        return this.score;
    }

    public final boolean component50() {
        return this.homeFlag;
    }

    public final int component51() {
        return this.sceneLevel;
    }

    public final int component52() {
        return this.intentPosition;
    }

    public final boolean component53() {
        return this.forceGuaranteed;
    }

    public final String component54() {
        return this.brandCode;
    }

    public final int component55() {
        return this.switchType;
    }

    public final long component56() {
        return this.updateTime;
    }

    public final int component6() {
        return this.supportEntrance;
    }

    public final String component7() {
        return this.initData;
    }

    public final long component8() {
        return this.timeStamp;
    }

    public final long component9() {
        return this.versionCode;
    }

    public final ServiceInfo copy(String serviceId, String serviceInstanceId, int i, List<Integer> supportCardSizes, float f, int i2, String str, long j, long j2, String str2, int i3, boolean z, boolean z2, int i4, int i5, int i6, boolean z3, int i7, int i8, ArrayMap<String, Object> arrayMap, String str3, String str4, String str5, Long l, Long l2, String str6, UTraceContext uTraceContext, Map<Integer, Integer> sizeToCardType, Map<Integer, String> sizeToCardConfig, int i9, boolean z4, Long l3, int i10, boolean z5, boolean z6, String str7, long j3, int i11, long j4, long j5, int i12, int i13, float f2, boolean z7, int i14, boolean z8, long j6, int i15, int i16, boolean z9, int i17, int i18, boolean z10, String str8, int i19, long j7) {
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        Intrinsics.checkNotNullParameter(serviceInstanceId, "serviceInstanceId");
        Intrinsics.checkNotNullParameter(supportCardSizes, "supportCardSizes");
        Intrinsics.checkNotNullParameter(sizeToCardType, "sizeToCardType");
        Intrinsics.checkNotNullParameter(sizeToCardConfig, "sizeToCardConfig");
        return new ServiceInfo(serviceId, serviceInstanceId, i, supportCardSizes, f, i2, str, j, j2, str2, i3, z, z2, i4, i5, i6, z3, i7, i8, arrayMap, str3, str4, str5, l, l2, str6, uTraceContext, sizeToCardType, sizeToCardConfig, i9, z4, l3, i10, z5, z6, str7, j3, i11, j4, j5, i12, i13, f2, z7, i14, z8, j6, i15, i16, z9, i17, i18, z10, str8, i19, j7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ServiceInfo)) {
            return false;
        }
        ServiceInfo serviceInfo = (ServiceInfo) obj;
        return Intrinsics.areEqual(this.serviceId, serviceInfo.serviceId) && Intrinsics.areEqual(this.serviceInstanceId, serviceInfo.serviceInstanceId) && this.serviceType == serviceInfo.serviceType && Intrinsics.areEqual(this.supportCardSizes, serviceInfo.supportCardSizes) && Intrinsics.areEqual((Object) Float.valueOf(this.score), (Object) Float.valueOf(serviceInfo.score)) && this.supportEntrance == serviceInfo.supportEntrance && Intrinsics.areEqual(this.initData, serviceInfo.initData) && this.timeStamp == serviceInfo.timeStamp && this.versionCode == serviceInfo.versionCode && Intrinsics.areEqual(this.subdomain, serviceInfo.subdomain) && this.isParamsSendToSeedling == serviceInfo.isParamsSendToSeedling && this.cannotReduceRecommend == serviceInfo.cannotReduceRecommend && this.forceRebuild == serviceInfo.forceRebuild && this.serviceCategory == serviceInfo.serviceCategory && this.channelType == serviceInfo.channelType && this.intentCategory == serviceInfo.intentCategory && this.isGuaranteedCard == serviceInfo.isGuaranteedCard && this.seedlingType == serviceInfo.seedlingType && this.useTemplate == serviceInfo.useTemplate && Intrinsics.areEqual(this.extras, serviceInfo.extras) && Intrinsics.areEqual(this.hostPackage, serviceInfo.hostPackage) && Intrinsics.areEqual(this.seedlingCardOptions, serviceInfo.seedlingCardOptions) && Intrinsics.areEqual(this.intentParams, serviceInfo.intentParams) && Intrinsics.areEqual(this.instanceId, serviceInfo.instanceId) && Intrinsics.areEqual(this.intentId, serviceInfo.intentId) && Intrinsics.areEqual(this.policy, serviceInfo.policy) && Intrinsics.areEqual(this.utraceContext, serviceInfo.utraceContext) && Intrinsics.areEqual(this.sizeToCardType, serviceInfo.sizeToCardType) && Intrinsics.areEqual(this.sizeToCardConfig, serviceInfo.sizeToCardConfig) && this.cloudRemindSwitch == serviceInfo.cloudRemindSwitch && this.shouldFocus == serviceInfo.shouldFocus && Intrinsics.areEqual(this.focusTimestamp, serviceInfo.focusTimestamp) && this.groupPriority == serviceInfo.groupPriority && this.needToWaitCardData == serviceInfo.needToWaitCardData && this.isSupportMultiInstance == serviceInfo.isSupportMultiInstance && Intrinsics.areEqual(this.serviceLevel, serviceInfo.serviceLevel) && this.sceneId == serviceInfo.sceneId && this.cardSleeveType == serviceInfo.cardSleeveType && this.sceneCreateTime == serviceInfo.sceneCreateTime && this.sceneUpdateTime == serviceInfo.sceneUpdateTime && this.sceneWeight == serviceInfo.sceneWeight && this.sceneStatus == serviceInfo.sceneStatus && Intrinsics.areEqual((Object) Float.valueOf(this.sceneScore), (Object) Float.valueOf(serviceInfo.sceneScore)) && this.sceneShouldFocus == serviceInfo.sceneShouldFocus && this.serviceStatus == serviceInfo.serviceStatus && this.isSceneFocus == serviceInfo.isSceneFocus && this.focusTime == serviceInfo.focusTime && this.expectSceneCnt == serviceInfo.expectSceneCnt && this.combinationStrategy == serviceInfo.combinationStrategy && this.homeFlag == serviceInfo.homeFlag && this.sceneLevel == serviceInfo.sceneLevel && this.intentPosition == serviceInfo.intentPosition && this.forceGuaranteed == serviceInfo.forceGuaranteed && Intrinsics.areEqual(this.brandCode, serviceInfo.brandCode) && this.switchType == serviceInfo.switchType && this.updateTime == serviceInfo.updateTime;
    }

    public final String getBrandCode() {
        return this.brandCode;
    }

    public final boolean getCannotReduceRecommend() {
        return this.cannotReduceRecommend;
    }

    public final int getCardSleeveType() {
        return this.cardSleeveType;
    }

    public final int getChannelType() {
        return this.channelType;
    }

    public final int getCloudRemindSwitch() {
        return this.cloudRemindSwitch;
    }

    public final int getCombinationStrategy() {
        return this.combinationStrategy;
    }

    public final int getExpectSceneCnt() {
        return this.expectSceneCnt;
    }

    public final ArrayMap<String, Object> getExtras() {
        return this.extras;
    }

    public final long getFocusTime() {
        return this.focusTime;
    }

    public final Long getFocusTimestamp() {
        return this.focusTimestamp;
    }

    public final boolean getForceGuaranteed() {
        return this.forceGuaranteed;
    }

    public final boolean getForceRebuild() {
        return this.forceRebuild;
    }

    public final int getGroupPriority() {
        return this.groupPriority;
    }

    public final boolean getHomeFlag() {
        return this.homeFlag;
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

    public final String getIntentParams() {
        return this.intentParams;
    }

    public final int getIntentPosition() {
        return this.intentPosition;
    }

    public final boolean getNeedToWaitCardData() {
        return this.needToWaitCardData;
    }

    public final String getPolicy() {
        return this.policy;
    }

    public final long getSceneCreateTime() {
        return this.sceneCreateTime;
    }

    public final long getSceneId() {
        return this.sceneId;
    }

    public final int getSceneLevel() {
        return this.sceneLevel;
    }

    public final float getSceneScore() {
        return this.sceneScore;
    }

    public final boolean getSceneShouldFocus() {
        return this.sceneShouldFocus;
    }

    public final int getSceneStatus() {
        return this.sceneStatus;
    }

    public final long getSceneUpdateTime() {
        return this.sceneUpdateTime;
    }

    public final int getSceneWeight() {
        return this.sceneWeight;
    }

    public final float getScore() {
        return this.score;
    }

    public final String getSeedlingCardOptions() {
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

    public final String getServiceInstanceId() {
        return this.serviceInstanceId;
    }

    public final String getServiceLevel() {
        return this.serviceLevel;
    }

    public final int getServiceStatus() {
        return this.serviceStatus;
    }

    public final int getServiceType() {
        return this.serviceType;
    }

    public final boolean getShouldFocus() {
        return this.shouldFocus;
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

    public final int getSupportEntrance() {
        return this.supportEntrance;
    }

    public final int getSwitchType() {
        return this.switchType;
    }

    public final long getTimeStamp() {
        return this.timeStamp;
    }

    public final long getUpdateTime() {
        return this.updateTime;
    }

    public final int getUseTemplate() {
        return this.useTemplate;
    }

    public final UTraceContext getUtraceContext() {
        return this.utraceContext;
    }

    public final long getVersionCode() {
        return this.versionCode;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [int] */
    /* JADX WARN: Type inference failed for: r0v17, types: [int] */
    /* JADX WARN: Type inference failed for: r0v22, types: [int] */
    /* JADX WARN: Type inference failed for: r0v47, types: [int] */
    /* JADX WARN: Type inference failed for: r0v52, types: [int] */
    /* JADX WARN: Type inference failed for: r0v54, types: [int] */
    /* JADX WARN: Type inference failed for: r0v65, types: [int] */
    /* JADX WARN: Type inference failed for: r0v68, types: [int] */
    /* JADX WARN: Type inference failed for: r0v73, types: [int] */
    /* JADX WARN: Type inference failed for: r2v101 */
    /* JADX WARN: Type inference failed for: r2v102 */
    /* JADX WARN: Type inference failed for: r2v103 */
    /* JADX WARN: Type inference failed for: r2v106 */
    /* JADX WARN: Type inference failed for: r2v107 */
    /* JADX WARN: Type inference failed for: r2v108 */
    /* JADX WARN: Type inference failed for: r2v109 */
    /* JADX WARN: Type inference failed for: r2v110 */
    /* JADX WARN: Type inference failed for: r2v111 */
    /* JADX WARN: Type inference failed for: r2v112 */
    /* JADX WARN: Type inference failed for: r2v113 */
    /* JADX WARN: Type inference failed for: r2v114 */
    /* JADX WARN: Type inference failed for: r2v15, types: [int] */
    /* JADX WARN: Type inference failed for: r2v17, types: [int] */
    /* JADX WARN: Type inference failed for: r2v22, types: [int] */
    /* JADX WARN: Type inference failed for: r2v55, types: [int] */
    /* JADX WARN: Type inference failed for: r2v61, types: [int] */
    /* JADX WARN: Type inference failed for: r2v63, types: [int] */
    /* JADX WARN: Type inference failed for: r2v72, types: [int] */
    /* JADX WARN: Type inference failed for: r2v75, types: [int] */
    /* JADX WARN: Type inference failed for: r2v79, types: [int] */
    /* JADX WARN: Type inference failed for: r2v85 */
    /* JADX WARN: Type inference failed for: r2v86 */
    /* JADX WARN: Type inference failed for: r2v87 */
    /* JADX WARN: Type inference failed for: r2v89 */
    /* JADX WARN: Type inference failed for: r2v90 */
    /* JADX WARN: Type inference failed for: r2v92 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [int] */
    /* JADX WARN: Type inference failed for: r4v4 */
    public int hashCode() {
        int iC = a.c(this.supportEntrance, a.b(this.score, (this.supportCardSizes.hashCode() + a.c(this.serviceType, AbstractC0517rj.b(this.serviceId.hashCode() * 31, 31, this.serviceInstanceId), 31)) * 31, 31), 31);
        String str = this.initData;
        int iC2 = AbstractC0517rj.c(this.versionCode, AbstractC0517rj.c(this.timeStamp, (iC + (str == null ? 0 : str.hashCode())) * 31, 31), 31);
        String str2 = this.subdomain;
        int iC3 = a.c(this.isParamsSendToSeedling, (iC2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31);
        boolean z = this.cannotReduceRecommend;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        int i = (iC3 + r2) * 31;
        boolean z2 = this.forceRebuild;
        ?? r3 = z2;
        if (z2) {
            r3 = 1;
        }
        int iC4 = a.c(this.intentCategory, a.c(this.channelType, a.c(this.serviceCategory, (i + r3) * 31, 31), 31), 31);
        boolean z3 = this.isGuaranteedCard;
        ?? r4 = z3;
        if (z3) {
            r4 = 1;
        }
        int iC5 = a.c(this.useTemplate, a.c(this.seedlingType, (iC4 + r4) * 31, 31), 31);
        ArrayMap<String, Object> arrayMap = this.extras;
        int iHashCode = (iC5 + (arrayMap == null ? 0 : arrayMap.hashCode())) * 31;
        String str3 = this.hostPackage;
        int iHashCode2 = (iHashCode + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.seedlingCardOptions;
        int iHashCode3 = (iHashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.intentParams;
        int iHashCode4 = (iHashCode3 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Long l = this.instanceId;
        int iHashCode5 = (iHashCode4 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.intentId;
        int iHashCode6 = (iHashCode5 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str6 = this.policy;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        UTraceContext uTraceContext = this.utraceContext;
        int iC6 = a.c(this.cloudRemindSwitch, (this.sizeToCardConfig.hashCode() + ((this.sizeToCardType.hashCode() + ((iHashCode7 + (uTraceContext == null ? 0 : uTraceContext.hashCode())) * 31)) * 31)) * 31, 31);
        boolean z4 = this.shouldFocus;
        ?? r5 = z4;
        if (z4) {
            r5 = 1;
        }
        int i2 = (iC6 + r5) * 31;
        Long l3 = this.focusTimestamp;
        int iC7 = a.c(this.groupPriority, (i2 + (l3 == null ? 0 : l3.hashCode())) * 31, 31);
        boolean z5 = this.needToWaitCardData;
        ?? r6 = z5;
        if (z5) {
            r6 = 1;
        }
        int i3 = (iC7 + r6) * 31;
        boolean z6 = this.isSupportMultiInstance;
        ?? r7 = z6;
        if (z6) {
            r7 = 1;
        }
        int i4 = (i3 + r7) * 31;
        String str7 = this.serviceLevel;
        int iB = a.b(this.sceneScore, a.c(this.sceneStatus, a.c(this.sceneWeight, AbstractC0517rj.c(this.sceneUpdateTime, AbstractC0517rj.c(this.sceneCreateTime, a.c(this.cardSleeveType, AbstractC0517rj.c(this.sceneId, (i4 + (str7 == null ? 0 : str7.hashCode())) * 31, 31), 31), 31), 31), 31), 31), 31);
        boolean z7 = this.sceneShouldFocus;
        ?? r8 = z7;
        if (z7) {
            r8 = 1;
        }
        int iC8 = a.c(this.serviceStatus, (iB + r8) * 31, 31);
        boolean z8 = this.isSceneFocus;
        ?? r9 = z8;
        if (z8) {
            r9 = 1;
        }
        int iC9 = a.c(this.combinationStrategy, a.c(this.expectSceneCnt, AbstractC0517rj.c(this.focusTime, (iC8 + r9) * 31, 31), 31), 31);
        boolean z9 = this.homeFlag;
        ?? r10 = z9;
        if (z9) {
            r10 = 1;
        }
        int iC10 = a.c(this.intentPosition, a.c(this.sceneLevel, (iC9 + r10) * 31, 31), 31);
        boolean z10 = this.forceGuaranteed;
        int i5 = (iC10 + (z10 ? 1 : z10)) * 31;
        String str8 = this.brandCode;
        return Long.hashCode(this.updateTime) + a.c(this.switchType, (i5 + (str8 != null ? str8.hashCode() : 0)) * 31, 31);
    }

    public final boolean isGuaranteedCard() {
        return this.isGuaranteedCard;
    }

    public final int isParamsSendToSeedling() {
        return this.isParamsSendToSeedling;
    }

    public final boolean isSceneFocus() {
        return this.isSceneFocus;
    }

    public final boolean isSupportEntrance(int i) {
        int i2 = this.supportEntrance;
        if (i2 < 0) {
            return false;
        }
        return (i2 & i) == i || i2 == 0;
    }

    public final boolean isSupportMultiInstance() {
        return this.isSupportMultiInstance;
    }

    public final boolean isSupportSize(int i) {
        return this.supportCardSizes.contains(Integer.valueOf(i));
    }

    public final void setBrandCode(String str) {
        this.brandCode = str;
    }

    public final void setCannotReduceRecommend(boolean z) {
        this.cannotReduceRecommend = z;
    }

    public final void setCardSleeveType(int i) {
        this.cardSleeveType = i;
    }

    public final void setChannelType(int i) {
        this.channelType = i;
    }

    public final void setCloudRemindSwitch(int i) {
        this.cloudRemindSwitch = i;
    }

    public final void setCombinationStrategy(int i) {
        this.combinationStrategy = i;
    }

    public final void setExpectSceneCnt(int i) {
        this.expectSceneCnt = i;
    }

    public final void setExtras(ArrayMap<String, Object> arrayMap) {
        this.extras = arrayMap;
    }

    public final void setFocusTime(long j) {
        this.focusTime = j;
    }

    public final void setFocusTimestamp(Long l) {
        this.focusTimestamp = l;
    }

    public final void setForceGuaranteed(boolean z) {
        this.forceGuaranteed = z;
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

    public final void setHomeFlag(boolean z) {
        this.homeFlag = z;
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

    public final void setIntentParams(String str) {
        this.intentParams = str;
    }

    public final void setIntentPosition(int i) {
        this.intentPosition = i;
    }

    public final void setNeedToWaitCardData(boolean z) {
        this.needToWaitCardData = z;
    }

    public final void setParamsSendToSeedling(int i) {
        this.isParamsSendToSeedling = i;
    }

    public final void setPolicy(String str) {
        this.policy = str;
    }

    public final void setSceneCreateTime(long j) {
        this.sceneCreateTime = j;
    }

    public final void setSceneFocus(boolean z) {
        this.isSceneFocus = z;
    }

    public final void setSceneId(long j) {
        this.sceneId = j;
    }

    public final void setSceneLevel(int i) {
        this.sceneLevel = i;
    }

    public final void setSceneScore(float f) {
        this.sceneScore = f;
    }

    public final void setSceneShouldFocus(boolean z) {
        this.sceneShouldFocus = z;
    }

    public final void setSceneStatus(int i) {
        this.sceneStatus = i;
    }

    public final void setSceneUpdateTime(long j) {
        this.sceneUpdateTime = j;
    }

    public final void setSceneWeight(int i) {
        this.sceneWeight = i;
    }

    public final void setSeedlingCardOptions(String str) {
        this.seedlingCardOptions = str;
    }

    public final void setSeedlingType(int i) {
        this.seedlingType = i;
    }

    public final void setServiceCategory(int i) {
        this.serviceCategory = i;
    }

    public final void setServiceInstanceId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.serviceInstanceId = str;
    }

    public final void setServiceLevel(String str) {
        this.serviceLevel = str;
    }

    public final void setServiceStatus(int i) {
        this.serviceStatus = i;
    }

    public final void setShouldFocus(boolean z) {
        this.shouldFocus = z;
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
        this.subdomain = str;
    }

    public final void setSupportCardSizes(List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.supportCardSizes = list;
    }

    public final void setSupportMultiInstance(boolean z) {
        this.isSupportMultiInstance = z;
    }

    public final void setSwitchType(int i) {
        this.switchType = i;
    }

    public final void setTimeStamp(long j) {
        this.timeStamp = j;
    }

    public final void setUpdateTime(long j) {
        this.updateTime = j;
    }

    public final void setUseTemplate(int i) {
        this.useTemplate = i;
    }

    public final void setUtraceContext(UTraceContext uTraceContext) {
        this.utraceContext = uTraceContext;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("serviceId:");
        sb.append(this.serviceId);
        sb.append(",serviceInstanceId:");
        sb.append(this.serviceInstanceId);
        sb.append(",serviceType:");
        sb.append(this.serviceType);
        sb.append(",supportCardSizes:");
        sb.append(this.supportCardSizes);
        sb.append(",score:");
        sb.append(this.score);
        sb.append(",supportEntrance:");
        sb.append(this.supportEntrance);
        sb.append(",initData:");
        String str = this.initData;
        sb.append(str == null ? null : Integer.valueOf(str.length()));
        sb.append(",timeStamp:");
        sb.append(this.timeStamp);
        sb.append(",versionCode:");
        sb.append(this.versionCode);
        sb.append(",subdomain:");
        sb.append((Object) this.subdomain);
        sb.append(",isParamsSendToSeedling:");
        sb.append(this.isParamsSendToSeedling);
        sb.append(",cannotReduceRecommend:");
        sb.append(this.cannotReduceRecommend);
        sb.append(",forceRebuild:");
        sb.append(this.forceRebuild);
        sb.append(",serviceCategory:");
        sb.append(this.serviceCategory);
        sb.append(",channelType:");
        sb.append(this.channelType);
        sb.append(",intentCategory:");
        sb.append(this.intentCategory);
        sb.append(",isGuaranteedCard:");
        sb.append(this.isGuaranteedCard);
        sb.append(",seedlingType:");
        sb.append(this.seedlingType);
        sb.append(",useTemplate:");
        sb.append(this.useTemplate);
        sb.append(",hostPackage:");
        sb.append((Object) this.hostPackage);
        sb.append(",seedlingCardOptions:");
        sb.append((Object) this.seedlingCardOptions);
        sb.append(",intentParams:");
        sb.append((Object) this.intentParams);
        sb.append("，instanceId:");
        sb.append(this.instanceId);
        sb.append(",intentId:");
        sb.append(this.intentId);
        sb.append(",policy:");
        sb.append((Object) this.policy);
        sb.append(",utraceContext:");
        sb.append(this.utraceContext);
        sb.append("sizeToCardType:");
        sb.append(this.sizeToCardType);
        sb.append(",sizeToCardConfig:");
        sb.append(this.sizeToCardConfig);
        sb.append(",cloudRemindSwitch:");
        sb.append(this.cloudRemindSwitch);
        sb.append(",shouldFocus:");
        sb.append(this.shouldFocus);
        sb.append(",focusTimestamp:");
        sb.append(this.focusTimestamp);
        sb.append("groupPriority:");
        sb.append(this.groupPriority);
        sb.append(",needToWaitCardData:");
        sb.append(this.needToWaitCardData);
        sb.append(",isSupportMultiInstance:");
        sb.append(this.isSupportMultiInstance);
        sb.append(",serviceLevel:");
        sb.append((Object) this.serviceLevel);
        sb.append(",sceneId:");
        sb.append(this.sceneId);
        sb.append(",cardSleeveType:");
        sb.append(this.cardSleeveType);
        sb.append(",sceneCreateTime:");
        sb.append(this.sceneCreateTime);
        sb.append(",sceneUpdateTime:");
        sb.append(this.sceneUpdateTime);
        sb.append(",sceneWeight:");
        sb.append(this.sceneWeight);
        sb.append(",sceneStatus:");
        sb.append(this.sceneStatus);
        sb.append(",sceneScore:");
        sb.append(this.sceneScore);
        sb.append("，sceneShouldFocus:");
        sb.append(this.sceneShouldFocus);
        sb.append(",serviceStatus:");
        sb.append(this.serviceStatus);
        sb.append(",isSceneFocus:");
        sb.append(this.isSceneFocus);
        sb.append(",focusTime:");
        sb.append(this.focusTime);
        sb.append(",expectSceneCnt:");
        sb.append(this.expectSceneCnt);
        sb.append(",combinationStrategy:");
        sb.append(this.combinationStrategy);
        sb.append(",homeFlag:");
        sb.append(this.homeFlag);
        sb.append(",sceneLevel:");
        sb.append(this.sceneLevel);
        sb.append("intentPosition:");
        sb.append(this.intentPosition);
        sb.append(",forceGuaranteed:");
        sb.append(this.forceGuaranteed);
        sb.append(",brandCode:");
        sb.append((Object) this.brandCode);
        sb.append(",switchType:");
        sb.append(this.switchType);
        sb.append(",updateTime:");
        sb.append(this.updateTime);
        return sb.toString();
    }

    public /* synthetic */ ServiceInfo(String str, String str2, int i, List list, float f, int i2, String str3, long j, long j2, String str4, int i3, boolean z, boolean z2, int i4, int i5, int i6, boolean z3, int i7, int i8, ArrayMap arrayMap, String str5, String str6, String str7, Long l, Long l2, String str8, UTraceContext uTraceContext, Map map, Map map2, int i9, boolean z4, Long l3, int i10, boolean z5, boolean z6, String str9, long j3, int i11, long j4, long j5, int i12, int i13, float f2, boolean z7, int i14, boolean z8, long j6, int i15, int i16, boolean z9, int i17, int i18, boolean z10, String str10, int i19, long j7, int i20, int i21, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i20 & 2) != 0 ? "" : str2, i, list, f, i2, (i20 & 64) != 0 ? null : str3, j, (i20 & 256) != 0 ? 0L : j2, (i20 & 512) != 0 ? null : str4, (i20 & 1024) != 0 ? 0 : i3, (i20 & 2048) != 0 ? false : z, (i20 & 4096) != 0 ? false : z2, (i20 & 8192) != 0 ? 1 : i4, (i20 & 16384) != 0 ? 1 : i5, (i20 & 32768) != 0 ? 0 : i6, (i20 & 65536) != 0 ? false : z3, (i20 & 131072) != 0 ? 1 : i7, (i20 & 262144) != 0 ? 0 : i8, (i20 & 524288) != 0 ? null : arrayMap, (i20 & 1048576) != 0 ? null : str5, (i20 & 2097152) != 0 ? null : str6, (i20 & 4194304) != 0 ? null : str7, (i20 & 8388608) != 0 ? null : l, (i20 & 16777216) != 0 ? null : l2, (i20 & 33554432) != 0 ? null : str8, (i20 & 67108864) != 0 ? null : uTraceContext, (i20 & 134217728) != 0 ? new LinkedHashMap() : map, (i20 & 268435456) != 0 ? new LinkedHashMap() : map2, (i20 & 536870912) != 0 ? 1 : i9, (i20 & 1073741824) != 0 ? false : z4, (i20 & Integer.MIN_VALUE) != 0 ? null : l3, (i21 & 1) != 0 ? 4 : i10, (i21 & 2) != 0 ? false : z5, (i21 & 4) != 0 ? false : z6, (i21 & 8) != 0 ? null : str9, (i21 & 16) != 0 ? 0L : j3, (i21 & 32) != 0 ? 0 : i11, (i21 & 64) != 0 ? 0L : j4, (i21 & 128) != 0 ? 0L : j5, (i21 & 256) != 0 ? 0 : i12, (i21 & 512) != 0 ? 0 : i13, (i21 & 1024) != 0 ? -1.0f : f2, (i21 & 2048) != 0 ? false : z7, (i21 & 4096) != 0 ? -1 : i14, (i21 & 8192) != 0 ? false : z8, (i21 & 16384) != 0 ? SdkConfigData.TraceCacheMetrics.DEFAULT_DB_DELAY_SEND : j6, (i21 & 32768) != 0 ? 1 : i15, (i21 & 65536) != 0 ? 0 : i16, (i21 & 131072) != 0 ? false : z9, (i21 & 262144) != 0 ? 0 : i17, (i21 & 524288) != 0 ? 0 : i18, (i21 & 1048576) != 0 ? false : z10, (i21 & 2097152) != 0 ? null : str10, (i21 & 4194304) != 0 ? 0 : i19, (i21 & 8388608) != 0 ? 0L : j7);
    }

    public /* synthetic */ ServiceInfo(String str, int i, List list, float f, int i2, String str2, long j, long j2, ArrayMap arrayMap, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, list, f, i2, (i3 & 32) != 0 ? null : str2, j, (i3 & 128) != 0 ? 0L : j2, (i3 & 256) != 0 ? null : arrayMap);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ServiceInfo(String serviceId, int i, List<Integer> supportCardSizes, float f, int i2, String str, long j, long j2, ArrayMap<String, Object> arrayMap) {
        this(serviceId, "", i, supportCardSizes, f, i2, str, j, j2, null, 0, false, false, 1, 1, 0, false, 1, 0, arrayMap, null, null, null, null, null, null, null, null, null, 0, false, null, 0, false, false, null, 0L, 0, 0L, 0L, 0, 0, 0.0f, false, 0, false, 0L, 0, 0, false, 0, 0, false, null, 0, 0L, -1048576, 16777211, null);
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        Intrinsics.checkNotNullParameter(supportCardSizes, "supportCardSizes");
    }
}
