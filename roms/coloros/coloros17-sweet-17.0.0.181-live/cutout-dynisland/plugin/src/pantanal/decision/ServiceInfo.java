package pantanal.decision;

import android.util.ArrayMap;
import com.oplus.pantanal.log.common.ILog;
import com.oplus.seedling.sdk.seedling.NewSeedlingCardOptions;
import com.oplus.seedling.sdk.statistics.StatisticsTrackUtil;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.AbstractC0567td;
import com.oplus.systemui.plugins.r8.Oh;
import com.oplus.systemui.plugins.r8.Vh;
import com.oplus.utrace.sdk.UTraceCompat;
import com.oplus.utrace.sdk.UTraceContext;
import com.pantanal.fundation.internal.json.a;
import com.squareup.moshi.FromJson;
import com.squareup.moshi.Json;
import com.squareup.moshi.ToJson;
import java.io.Serializable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.b;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import pantanal.annotaions.SizeKt;
import pantanal.foundation.utils.RequiresVersionSdk;
import pantanal.foundation.utils.VersionSdk;

/* JADX INFO: loaded from: classes.dex */
public final class ServiceInfo implements Serializable {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "ServiceInfo";
    private static final long serialVersionUID = 1;

    @RequiresVersionSdk(version = VersionSdk.SDK_1_2_28)
    private String brandCode;
    private boolean cannotReduceRecommend;
    private int channelType;

    @RequiresVersionSdk(version = VersionSdk.SDK_1_2_0)
    private int cloudRemindSwitch;
    private final ArrayMap<String, Object> extras;
    private boolean forceRebuild;

    @RequiresVersionSdk(version = VersionSdk.SDK_1_2_6)
    private int groupPriority;

    @RequiresVersionSdk(version = VersionSdk.SDK_1_2_0)
    private String hostPackage;
    private final String initData;

    @RequiresVersionSdk(version = VersionSdk.SDK_1_2_0)
    private Long instanceId;
    private int intentCategory;
    private Long intentId;

    @RequiresVersionSdk(version = VersionSdk.SDK_1_2_20)
    private int intentPosition;
    private boolean isGuaranteedCard;
    private int isParamsSendToSeedling;

    @RequiresVersionSdk(version = VersionSdk.SDK_1_2_14)
    private boolean isSceneFocus;

    @RequiresVersionSdk(version = VersionSdk.SDK_1_2_6)
    private final boolean isSupportMultiInstance;

    @RequiresVersionSdk(version = VersionSdk.SDK_1_2_10)
    private boolean needToWaitCardData;

    @RequiresVersionSdk(version = VersionSdk.SDK_1_2_0)
    private NewSeedlingCardOptions newSeedlingCardOptions;
    private String policy;

    @RequiresVersionSdk(version = VersionSdk.SDK_1_2_10)
    private long sceneId;
    private final float score;
    private int seedlingType;
    private int serviceCategory;
    private final String serviceId;

    @RequiresVersionSdk(version = VersionSdk.SDK_1_2_6)
    private final String serviceInstanceId;

    @RequiresVersionSdk(version = VersionSdk.SDK_1_2_10)
    private String serviceLevel;
    private final int serviceType;

    @RequiresVersionSdk(version = VersionSdk.SDK_1_2_11)
    private Map<Integer, String> sizeToCardConfig;

    @RequiresVersionSdk(version = VersionSdk.SDK_1_2_0)
    private Map<Integer, Integer> sizeToCardType;
    private Map<Integer, DecisionCardConfig> sizeToDecisionCardConfig;
    private String subdomain;
    private final List<Integer> supportCardSizes;
    private final int supportEntrance;

    @RequiresVersionSdk(version = VersionSdk.SDK_1_2_28)
    private int switchType;
    private final long timeStamp;

    @RequiresVersionSdk(version = VersionSdk.SDK_1_2_26)
    private long updateTime;
    private final long versionCode;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @FromJson
        public final ServiceInfo fromJsonString(String json) {
            ArrayMap<String, Object> extras;
            ArrayMap<String, Object> extras2;
            Intrinsics.checkNotNullParameter(json, "json");
            try {
                ServiceInfo serviceInfo = (ServiceInfo) a.a(ServiceInfo.class, json);
                Object obj = (serviceInfo == null || (extras2 = serviceInfo.getExtras()) == null) ? null : extras2.get("uTraceIntentContext");
                Object obj2 = (serviceInfo == null || (extras = serviceInfo.getExtras()) == null) ? null : extras.get("SecondTermTraceContext");
                if (obj instanceof String) {
                    serviceInfo.getExtras().remove("uTraceIntentContext");
                    serviceInfo.getExtras().put("uTraceIntentContext", UTraceCompat.INSTANCE.readFromJsonString((String) obj));
                }
                if (obj2 instanceof String) {
                    serviceInfo.getExtras().remove("SecondTermTraceContext");
                    serviceInfo.getExtras().put("SecondTermTraceContext", UTraceCompat.INSTANCE.readFromJsonString((String) obj2));
                }
                return serviceInfo;
            } catch (Throwable th) {
                Throwable thA = Result.a(b.a(th));
                if (thA != null) {
                    ILog.DefaultImpls.i$default(Oh.b, ServiceInfo.TAG, com.heytap.log.a.B("fromJsonString failed,msg = ", thA.getMessage()), false, null, false, 0, false, null, 252, null);
                }
                return null;
            }
        }

        private Companion() {
        }
    }

    public ServiceInfo(@Json(name = StatisticsTrackUtil.KEY_SERVICE_ID) String serviceId, @Json(name = "serviceType") int i, @Json(name = "supportCardSizes") List<Integer> supportCardSizes, @Json(name = "score") float f, @Json(name = "supportEntrance") int i2, @Json(name = "initData") String str, @Json(name = "timeStamp") long j, @Json(name = "versionCode") long j2, @Json(name = "isParamsSendToSeedling") int i3, @Json(name = "cannotReduceRecommend") boolean z, @Json(name = "forceRebuild") boolean z2, @Json(name = "serviceCategory") int i4, @Json(name = "channelType") int i5, @Json(name = "intentCategory") int i6, @Json(name = "isGuaranteedCard") boolean z3, @Json(name = "seedlingType") int i7, @Json(name = "subdomain") String str2, @Json(name = "extras") ArrayMap<String, Object> arrayMap, @Json(name = "intentId") Long l, @Json(name = "policy") String str3, @Json(name = "instanceId") Long l2, @Json(name = "newSeedlingCardOptions") NewSeedlingCardOptions newSeedlingCardOptions, @Json(name = "hostPackage") String str4, @Json(name = "sizeToCardType") Map<Integer, Integer> sizeToCardType, @Json(name = "cloudRemindSwitch") int i8, @Json(name = "sizeToCardConfig") Map<Integer, String> sizeToCardConfig, @Json(name = "sizeToDecisionCardConfig") Map<Integer, DecisionCardConfig> sizeToDecisionCardConfig, @Json(name = "groupPriority") int i9, @Json(name = "isSupportMultiInstance") boolean z4, @Json(name = StatisticsTrackUtil.KEY_SERVICE_INSTANCE_ID) String serviceInstanceId, @Json(name = "needToWaitCardData") boolean z5, @Json(name = "sceneId") long j3, @Json(name = "serviceLevel") String str5, @Json(name = "isSceneFocus") boolean z6, @Json(name = "intentPosition") int i10, @Json(name = "updateTime") long j4, @Json(name = "switchType") int i11, @Json(name = "brandCode") String str6) {
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        Intrinsics.checkNotNullParameter(supportCardSizes, "supportCardSizes");
        Intrinsics.checkNotNullParameter(sizeToCardType, "sizeToCardType");
        Intrinsics.checkNotNullParameter(sizeToCardConfig, "sizeToCardConfig");
        Intrinsics.checkNotNullParameter(sizeToDecisionCardConfig, "sizeToDecisionCardConfig");
        Intrinsics.checkNotNullParameter(serviceInstanceId, "serviceInstanceId");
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
        this.subdomain = str2;
        this.extras = arrayMap;
        this.intentId = l;
        this.policy = str3;
        this.instanceId = l2;
        this.newSeedlingCardOptions = newSeedlingCardOptions;
        this.hostPackage = str4;
        this.sizeToCardType = sizeToCardType;
        this.cloudRemindSwitch = i8;
        this.sizeToCardConfig = sizeToCardConfig;
        this.sizeToDecisionCardConfig = sizeToDecisionCardConfig;
        this.groupPriority = i9;
        this.isSupportMultiInstance = z4;
        this.serviceInstanceId = serviceInstanceId;
        this.needToWaitCardData = z5;
        this.sceneId = j3;
        this.serviceLevel = str5;
        this.isSceneFocus = z6;
        this.intentPosition = i10;
        this.updateTime = j4;
        this.switchType = i11;
        this.brandCode = str6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ServiceInfo copy$default(ServiceInfo serviceInfo, String str, int i, List list, float f, int i2, String str2, long j, long j2, int i3, boolean z, boolean z2, int i4, int i5, int i6, boolean z3, int i7, String str3, ArrayMap arrayMap, Long l, String str4, Long l2, NewSeedlingCardOptions newSeedlingCardOptions, String str5, Map map, int i8, Map map2, Map map3, int i9, boolean z4, String str6, boolean z5, long j3, String str7, boolean z6, int i10, long j4, int i11, String str8, int i12, int i13, Object obj) {
        String str9 = (i12 & 1) != 0 ? serviceInfo.serviceId : str;
        int i14 = (i12 & 2) != 0 ? serviceInfo.serviceType : i;
        List list2 = (i12 & 4) != 0 ? serviceInfo.supportCardSizes : list;
        float f2 = (i12 & 8) != 0 ? serviceInfo.score : f;
        int i15 = (i12 & 16) != 0 ? serviceInfo.supportEntrance : i2;
        String str10 = (i12 & 32) != 0 ? serviceInfo.initData : str2;
        long j5 = (i12 & 64) != 0 ? serviceInfo.timeStamp : j;
        long j6 = (i12 & 128) != 0 ? serviceInfo.versionCode : j2;
        int i16 = (i12 & 256) != 0 ? serviceInfo.isParamsSendToSeedling : i3;
        boolean z7 = (i12 & 512) != 0 ? serviceInfo.cannotReduceRecommend : z;
        boolean z8 = (i12 & 1024) != 0 ? serviceInfo.forceRebuild : z2;
        int i17 = (i12 & 2048) != 0 ? serviceInfo.serviceCategory : i4;
        String str11 = str9;
        int i18 = (i12 & 4096) != 0 ? serviceInfo.channelType : i5;
        int i19 = (i12 & 8192) != 0 ? serviceInfo.intentCategory : i6;
        boolean z9 = (i12 & 16384) != 0 ? serviceInfo.isGuaranteedCard : z3;
        return serviceInfo.copy(str11, i14, list2, f2, i15, str10, j5, j6, i16, z7, z8, i17, i18, i19, z9, (i12 & 32768) != 0 ? serviceInfo.seedlingType : i7, (i12 & 65536) != 0 ? serviceInfo.subdomain : str3, (i12 & 131072) != 0 ? serviceInfo.extras : arrayMap, (i12 & 262144) != 0 ? serviceInfo.intentId : l, (i12 & 524288) != 0 ? serviceInfo.policy : str4, (i12 & 1048576) != 0 ? serviceInfo.instanceId : l2, (i12 & 2097152) != 0 ? serviceInfo.newSeedlingCardOptions : newSeedlingCardOptions, (i12 & 4194304) != 0 ? serviceInfo.hostPackage : str5, (i12 & 8388608) != 0 ? serviceInfo.sizeToCardType : map, (i12 & 16777216) != 0 ? serviceInfo.cloudRemindSwitch : i8, (i12 & 33554432) != 0 ? serviceInfo.sizeToCardConfig : map2, (i12 & 67108864) != 0 ? serviceInfo.sizeToDecisionCardConfig : map3, (i12 & 134217728) != 0 ? serviceInfo.groupPriority : i9, (i12 & 268435456) != 0 ? serviceInfo.isSupportMultiInstance : z4, (i12 & 536870912) != 0 ? serviceInfo.serviceInstanceId : str6, (i12 & 1073741824) != 0 ? serviceInfo.needToWaitCardData : z5, (i12 & Integer.MIN_VALUE) != 0 ? serviceInfo.sceneId : j3, (i13 & 1) != 0 ? serviceInfo.serviceLevel : str7, (i13 & 2) != 0 ? serviceInfo.isSceneFocus : z6, (i13 & 4) != 0 ? serviceInfo.intentPosition : i10, (i13 & 8) != 0 ? serviceInfo.updateTime : j4, (i13 & 16) != 0 ? serviceInfo.switchType : i11, (i13 & 32) != 0 ? serviceInfo.brandCode : str8);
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

    public final ArrayMap<String, Object> component18() {
        return this.extras;
    }

    public final Long component19() {
        return this.intentId;
    }

    public final int component2() {
        return this.serviceType;
    }

    public final String component20() {
        return this.policy;
    }

    public final Long component21() {
        return this.instanceId;
    }

    public final NewSeedlingCardOptions component22() {
        return this.newSeedlingCardOptions;
    }

    public final String component23() {
        return this.hostPackage;
    }

    public final Map<Integer, Integer> component24() {
        return this.sizeToCardType;
    }

    public final int component25() {
        return this.cloudRemindSwitch;
    }

    public final Map<Integer, String> component26() {
        return this.sizeToCardConfig;
    }

    public final Map<Integer, DecisionCardConfig> component27() {
        return this.sizeToDecisionCardConfig;
    }

    public final int component28() {
        return this.groupPriority;
    }

    public final boolean component29() {
        return this.isSupportMultiInstance;
    }

    public final List<Integer> component3() {
        return this.supportCardSizes;
    }

    public final String component30() {
        return this.serviceInstanceId;
    }

    public final boolean component31() {
        return this.needToWaitCardData;
    }

    public final long component32() {
        return this.sceneId;
    }

    public final String component33() {
        return this.serviceLevel;
    }

    public final boolean component34() {
        return this.isSceneFocus;
    }

    public final int component35() {
        return this.intentPosition;
    }

    public final long component36() {
        return this.updateTime;
    }

    public final int component37() {
        return this.switchType;
    }

    public final String component38() {
        return this.brandCode;
    }

    public final float component4() {
        return this.score;
    }

    public final int component5() {
        return this.supportEntrance;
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

    public final ServiceInfo copy(@Json(name = StatisticsTrackUtil.KEY_SERVICE_ID) String serviceId, @Json(name = "serviceType") int i, @Json(name = "supportCardSizes") List<Integer> supportCardSizes, @Json(name = "score") float f, @Json(name = "supportEntrance") int i2, @Json(name = "initData") String str, @Json(name = "timeStamp") long j, @Json(name = "versionCode") long j2, @Json(name = "isParamsSendToSeedling") int i3, @Json(name = "cannotReduceRecommend") boolean z, @Json(name = "forceRebuild") boolean z2, @Json(name = "serviceCategory") int i4, @Json(name = "channelType") int i5, @Json(name = "intentCategory") int i6, @Json(name = "isGuaranteedCard") boolean z3, @Json(name = "seedlingType") int i7, @Json(name = "subdomain") String str2, @Json(name = "extras") ArrayMap<String, Object> arrayMap, @Json(name = "intentId") Long l, @Json(name = "policy") String str3, @Json(name = "instanceId") Long l2, @Json(name = "newSeedlingCardOptions") NewSeedlingCardOptions newSeedlingCardOptions, @Json(name = "hostPackage") String str4, @Json(name = "sizeToCardType") Map<Integer, Integer> sizeToCardType, @Json(name = "cloudRemindSwitch") int i8, @Json(name = "sizeToCardConfig") Map<Integer, String> sizeToCardConfig, @Json(name = "sizeToDecisionCardConfig") Map<Integer, DecisionCardConfig> sizeToDecisionCardConfig, @Json(name = "groupPriority") int i9, @Json(name = "isSupportMultiInstance") boolean z4, @Json(name = StatisticsTrackUtil.KEY_SERVICE_INSTANCE_ID) String serviceInstanceId, @Json(name = "needToWaitCardData") boolean z5, @Json(name = "sceneId") long j3, @Json(name = "serviceLevel") String str5, @Json(name = "isSceneFocus") boolean z6, @Json(name = "intentPosition") int i10, @Json(name = "updateTime") long j4, @Json(name = "switchType") int i11, @Json(name = "brandCode") String str6) {
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        Intrinsics.checkNotNullParameter(supportCardSizes, "supportCardSizes");
        Intrinsics.checkNotNullParameter(sizeToCardType, "sizeToCardType");
        Intrinsics.checkNotNullParameter(sizeToCardConfig, "sizeToCardConfig");
        Intrinsics.checkNotNullParameter(sizeToDecisionCardConfig, "sizeToDecisionCardConfig");
        Intrinsics.checkNotNullParameter(serviceInstanceId, "serviceInstanceId");
        return new ServiceInfo(serviceId, i, supportCardSizes, f, i2, str, j, j2, i3, z, z2, i4, i5, i6, z3, i7, str2, arrayMap, l, str3, l2, newSeedlingCardOptions, str4, sizeToCardType, i8, sizeToCardConfig, sizeToDecisionCardConfig, i9, z4, serviceInstanceId, z5, j3, str5, z6, i10, j4, i11, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ServiceInfo)) {
            return false;
        }
        ServiceInfo serviceInfo = (ServiceInfo) obj;
        return Intrinsics.areEqual(this.serviceId, serviceInfo.serviceId) && this.serviceType == serviceInfo.serviceType && Intrinsics.areEqual(this.supportCardSizes, serviceInfo.supportCardSizes) && Float.compare(this.score, serviceInfo.score) == 0 && this.supportEntrance == serviceInfo.supportEntrance && Intrinsics.areEqual(this.initData, serviceInfo.initData) && this.timeStamp == serviceInfo.timeStamp && this.versionCode == serviceInfo.versionCode && this.isParamsSendToSeedling == serviceInfo.isParamsSendToSeedling && this.cannotReduceRecommend == serviceInfo.cannotReduceRecommend && this.forceRebuild == serviceInfo.forceRebuild && this.serviceCategory == serviceInfo.serviceCategory && this.channelType == serviceInfo.channelType && this.intentCategory == serviceInfo.intentCategory && this.isGuaranteedCard == serviceInfo.isGuaranteedCard && this.seedlingType == serviceInfo.seedlingType && Intrinsics.areEqual(this.subdomain, serviceInfo.subdomain) && Intrinsics.areEqual(this.extras, serviceInfo.extras) && Intrinsics.areEqual(this.intentId, serviceInfo.intentId) && Intrinsics.areEqual(this.policy, serviceInfo.policy) && Intrinsics.areEqual(this.instanceId, serviceInfo.instanceId) && Intrinsics.areEqual(this.newSeedlingCardOptions, serviceInfo.newSeedlingCardOptions) && Intrinsics.areEqual(this.hostPackage, serviceInfo.hostPackage) && Intrinsics.areEqual(this.sizeToCardType, serviceInfo.sizeToCardType) && this.cloudRemindSwitch == serviceInfo.cloudRemindSwitch && Intrinsics.areEqual(this.sizeToCardConfig, serviceInfo.sizeToCardConfig) && Intrinsics.areEqual(this.sizeToDecisionCardConfig, serviceInfo.sizeToDecisionCardConfig) && this.groupPriority == serviceInfo.groupPriority && this.isSupportMultiInstance == serviceInfo.isSupportMultiInstance && Intrinsics.areEqual(this.serviceInstanceId, serviceInfo.serviceInstanceId) && this.needToWaitCardData == serviceInfo.needToWaitCardData && this.sceneId == serviceInfo.sceneId && Intrinsics.areEqual(this.serviceLevel, serviceInfo.serviceLevel) && this.isSceneFocus == serviceInfo.isSceneFocus && this.intentPosition == serviceInfo.intentPosition && this.updateTime == serviceInfo.updateTime && this.switchType == serviceInfo.switchType && Intrinsics.areEqual(this.brandCode, serviceInfo.brandCode);
    }

    public final String getBrandCode() {
        return this.brandCode;
    }

    public final boolean getCannotReduceRecommend() {
        return this.cannotReduceRecommend;
    }

    public final String getCardSizeListDesc() {
        StringBuilder sb = new StringBuilder(this.serviceId);
        sb.append('[');
        Iterator<T> it = this.supportCardSizes.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            sb.append(iIntValue + "-" + SizeKt.toSizeString(iIntValue) + ",");
        }
        sb.append(']');
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "sb.toString()");
        return Vh.e(string);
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

    public final int getIntentPosition() {
        return this.intentPosition;
    }

    public final boolean getNeedToWaitCardData() {
        return this.needToWaitCardData;
    }

    public final NewSeedlingCardOptions getNewSeedlingCardOptions() {
        return this.newSeedlingCardOptions;
    }

    public final String getPolicy() {
        return this.policy;
    }

    public final long getSceneId() {
        return this.sceneId;
    }

    public final float getScore() {
        return this.score;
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

    public final int getServiceType() {
        return this.serviceType;
    }

    public final Map<Integer, String> getSizeToCardConfig() {
        return this.sizeToCardConfig;
    }

    public final Map<Integer, Integer> getSizeToCardType() {
        return this.sizeToCardType;
    }

    public final Map<Integer, DecisionCardConfig> getSizeToDecisionCardConfig() {
        return this.sizeToDecisionCardConfig;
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

    public final UTraceContext getUTraceIntentContext() {
        String str = "getUTraceIntentContext,serviceId:" + this.serviceId + ",serviceInfo:" + hashCode();
        ArrayMap<String, Object> arrayMap = this.extras;
        if (arrayMap == null) {
            ILog.DefaultImpls.i$default(Oh.b, TAG, com.heytap.log.a.f(str, ",extras == null"), false, null, false, 0, false, null, 252, null);
            return null;
        }
        Object obj = arrayMap.get("uTraceIntentContext");
        if (obj instanceof UTraceContext) {
            return (UTraceContext) obj;
        }
        if (obj instanceof String) {
            return UTraceCompat.INSTANCE.readFromJsonString((String) obj);
        }
        ILog.DefaultImpls.v$default(Oh.b, TAG, str + ",else,uTraceContext type:" + (obj != null ? obj.getClass().getCanonicalName() : null) + ",classLoader:" + (obj != null ? obj.getClass().getClassLoader() : null), false, null, false, 0, false, null, 252, null);
        return null;
    }

    public final long getUpdateTime() {
        return this.updateTime;
    }

    public final long getVersionCode() {
        return this.versionCode;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [int] */
    /* JADX WARN: Type inference failed for: r0v14, types: [int] */
    /* JADX WARN: Type inference failed for: r0v19, types: [int] */
    /* JADX WARN: Type inference failed for: r0v43, types: [int] */
    /* JADX WARN: Type inference failed for: r0v46, types: [int] */
    /* JADX WARN: Type inference failed for: r0v51, types: [int] */
    /* JADX WARN: Type inference failed for: r2v11, types: [int] */
    /* JADX WARN: Type inference failed for: r2v13, types: [int] */
    /* JADX WARN: Type inference failed for: r2v18, types: [int] */
    /* JADX WARN: Type inference failed for: r2v51, types: [int] */
    /* JADX WARN: Type inference failed for: r2v54, types: [int] */
    /* JADX WARN: Type inference failed for: r2v62 */
    /* JADX WARN: Type inference failed for: r2v63 */
    /* JADX WARN: Type inference failed for: r2v71 */
    /* JADX WARN: Type inference failed for: r2v72 */
    /* JADX WARN: Type inference failed for: r2v73 */
    /* JADX WARN: Type inference failed for: r2v75 */
    /* JADX WARN: Type inference failed for: r2v76 */
    /* JADX WARN: Type inference failed for: r2v77 */
    /* JADX WARN: Type inference failed for: r2v78 */
    /* JADX WARN: Type inference failed for: r2v79 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [int] */
    /* JADX WARN: Type inference failed for: r4v5 */
    public int hashCode() {
        int iC = com.heytap.log.a.c(this.supportEntrance, com.heytap.log.a.b(this.score, (this.supportCardSizes.hashCode() + com.heytap.log.a.c(this.serviceType, this.serviceId.hashCode() * 31, 31)) * 31, 31), 31);
        String str = this.initData;
        int iC2 = com.heytap.log.a.c(this.isParamsSendToSeedling, AbstractC0517rj.c(this.versionCode, AbstractC0517rj.c(this.timeStamp, (iC + (str == null ? 0 : str.hashCode())) * 31, 31), 31), 31);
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
        int iC3 = com.heytap.log.a.c(this.intentCategory, com.heytap.log.a.c(this.channelType, com.heytap.log.a.c(this.serviceCategory, (i + r3) * 31, 31), 31), 31);
        boolean z3 = this.isGuaranteedCard;
        ?? r4 = z3;
        if (z3) {
            r4 = 1;
        }
        int iC4 = com.heytap.log.a.c(this.seedlingType, (iC3 + r4) * 31, 31);
        String str2 = this.subdomain;
        int iHashCode = (iC4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        ArrayMap<String, Object> arrayMap = this.extras;
        int iHashCode2 = (iHashCode + (arrayMap == null ? 0 : arrayMap.hashCode())) * 31;
        Long l = this.intentId;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        String str3 = this.policy;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l2 = this.instanceId;
        int iHashCode5 = (iHashCode4 + (l2 == null ? 0 : l2.hashCode())) * 31;
        NewSeedlingCardOptions newSeedlingCardOptions = this.newSeedlingCardOptions;
        int iHashCode6 = (iHashCode5 + (newSeedlingCardOptions == null ? 0 : newSeedlingCardOptions.hashCode())) * 31;
        String str4 = this.hostPackage;
        int iC5 = com.heytap.log.a.c(this.groupPriority, (this.sizeToDecisionCardConfig.hashCode() + ((this.sizeToCardConfig.hashCode() + com.heytap.log.a.c(this.cloudRemindSwitch, (this.sizeToCardType.hashCode() + ((iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31)) * 31, 31)) * 31)) * 31, 31);
        boolean z4 = this.isSupportMultiInstance;
        ?? r5 = z4;
        if (z4) {
            r5 = 1;
        }
        int iB = AbstractC0517rj.b((iC5 + r5) * 31, 31, this.serviceInstanceId);
        boolean z5 = this.needToWaitCardData;
        ?? r6 = z5;
        if (z5) {
            r6 = 1;
        }
        int iC6 = AbstractC0517rj.c(this.sceneId, (iB + r6) * 31, 31);
        String str5 = this.serviceLevel;
        int iHashCode7 = (iC6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        boolean z6 = this.isSceneFocus;
        int iC7 = com.heytap.log.a.c(this.switchType, AbstractC0517rj.c(this.updateTime, com.heytap.log.a.c(this.intentPosition, (iHashCode7 + (z6 ? 1 : z6)) * 31, 31), 31), 31);
        String str6 = this.brandCode;
        return iC7 + (str6 != null ? str6.hashCode() : 0);
    }

    public final boolean isDefaultType() {
        return StringsKt__StringsJVMKt.equals("default", this.serviceLevel, true);
    }

    public final boolean isGuaranteedCard() {
        return this.isGuaranteedCard;
    }

    public final boolean isMasterType() {
        return StringsKt__StringsJVMKt.equals("master", this.serviceLevel, true);
    }

    public final int isParamsSendToSeedling() {
        return this.isParamsSendToSeedling;
    }

    public final boolean isSalveType() {
        return StringsKt__StringsJVMKt.equals("slave", this.serviceLevel, true);
    }

    public final boolean isSceneFocus() {
        return this.isSceneFocus;
    }

    public final boolean isSupportEntrance(int i) {
        int i2 = this.supportEntrance;
        return (i2 & i) == i || i2 == 0;
    }

    public final boolean isSupportMultiInstance() {
        return this.isSupportMultiInstance;
    }

    public final boolean isSupportSize(int i) {
        return this.supportCardSizes.contains(Integer.valueOf(i));
    }

    public final boolean isSupportStrongRemind() {
        return this.cloudRemindSwitch == 2;
    }

    public final void setBrandCode(String str) {
        this.brandCode = str;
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

    public final void setIntentPosition(int i) {
        this.intentPosition = i;
    }

    public final void setNeedToWaitCardData(boolean z) {
        this.needToWaitCardData = z;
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

    public final void setSceneFocus(boolean z) {
        this.isSceneFocus = z;
    }

    public final void setSceneId(long j) {
        this.sceneId = j;
    }

    public final void setSeedlingType(int i) {
        this.seedlingType = i;
    }

    public final void setServiceCategory(int i) {
        this.serviceCategory = i;
    }

    public final void setServiceLevel(String str) {
        this.serviceLevel = str;
    }

    public final void setSizeToCardConfig(Map<Integer, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.sizeToCardConfig = map;
    }

    public final void setSizeToCardType(Map<Integer, Integer> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.sizeToCardType = map;
    }

    public final void setSizeToDecisionCardConfig(Map<Integer, DecisionCardConfig> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.sizeToDecisionCardConfig = map;
    }

    public final void setSubdomain(String str) {
        this.subdomain = str;
    }

    public final void setSwitchType(int i) {
        this.switchType = i;
    }

    public final void setUTraceIntentContext(UTraceContext uTraceContext) {
        ArrayMap<String, Object> arrayMap = this.extras;
        if (arrayMap != null) {
            arrayMap.put("uTraceIntentContext", uTraceContext);
        }
    }

    public final void setUpdateTime(long j) {
        this.updateTime = j;
    }

    @ToJson
    public final String toJsonString() {
        ServiceInfo serviceInfoCopy$default = copy$default(this, null, 0, null, 0.0f, 0, null, 0L, 0L, 0, false, false, 0, 0, 0, false, 0, null, null, null, null, null, null, null, null, 0, null, null, 0, false, null, false, 0L, null, false, 0, 0L, 0, null, -1, 63, null);
        ArrayMap<String, Object> arrayMap = serviceInfoCopy$default.extras;
        Object obj = arrayMap != null ? arrayMap.get("uTraceIntentContext") : null;
        ArrayMap<String, Object> arrayMap2 = serviceInfoCopy$default.extras;
        Object obj2 = arrayMap2 != null ? arrayMap2.get("SecondTermTraceContext") : null;
        if (obj instanceof UTraceContext) {
            serviceInfoCopy$default.extras.remove("uTraceIntentContext");
            serviceInfoCopy$default.extras.put("uTraceIntentContext", UTraceCompat.INSTANCE.writeToJsonString((UTraceContext) obj));
        }
        if (obj2 instanceof UTraceContext) {
            serviceInfoCopy$default.extras.remove("SecondTermTraceContext");
            serviceInfoCopy$default.extras.put("SecondTermTraceContext", UTraceCompat.INSTANCE.writeToJsonString((UTraceContext) obj2));
        }
        return a.b(ServiceInfo.class, serviceInfoCopy$default);
    }

    public String toString() {
        String str = this.serviceId;
        int i = this.serviceType;
        List<Integer> list = this.supportCardSizes;
        long j = this.sceneId;
        String str2 = this.serviceLevel;
        boolean z = this.isSceneFocus;
        float f = this.score;
        int i2 = this.intentPosition;
        int i3 = this.supportEntrance;
        long j2 = this.timeStamp;
        long j3 = this.versionCode;
        boolean z2 = this.forceRebuild;
        int i4 = this.serviceCategory;
        int i5 = this.channelType;
        int i6 = this.intentCategory;
        boolean z3 = this.isGuaranteedCard;
        int i7 = this.seedlingType;
        String str3 = this.subdomain;
        Long l = this.intentId;
        String str4 = this.initData;
        Integer numValueOf = str4 != null ? Integer.valueOf(str4.length()) : null;
        String str5 = this.policy;
        String str6 = this.initData;
        if (str6 == null) {
            str6 = "";
        }
        String strA = AbstractC0567td.a(str6);
        int i8 = this.cloudRemindSwitch;
        int i9 = this.groupPriority;
        boolean z4 = this.needToWaitCardData;
        boolean z5 = this.isSupportMultiInstance;
        String str7 = this.serviceInstanceId;
        long j4 = this.updateTime;
        int i10 = this.switchType;
        String str8 = this.brandCode;
        NewSeedlingCardOptions newSeedlingCardOptions = this.newSeedlingCardOptions;
        Map<Integer, Integer> map = this.sizeToCardType;
        int size = this.sizeToCardConfig.size();
        int size2 = this.sizeToDecisionCardConfig.size();
        StringBuilder sbL = com.heytap.log.a.l(i, "ServiceInfo(serviceId:", str, ", serviceType:", ", supportCardSizes:");
        sbL.append(list);
        sbL.append(", sceneId:");
        sbL.append(j);
        sbL.append(", serviceLevel:");
        sbL.append(str2);
        sbL.append(", isSceneFocus:");
        sbL.append(z);
        sbL.append(", score:");
        sbL.append(f);
        sbL.append(", intentPosition:");
        sbL.append(i2);
        sbL.append(", supportEntrance:");
        sbL.append(i3);
        sbL.append(", timeStamp:");
        sbL.append(j2);
        sbL.append(", versionCode:");
        sbL.append(j3);
        sbL.append(", forceRebuild:");
        sbL.append(z2);
        sbL.append(", serviceCategory:");
        sbL.append(i4);
        sbL.append(", channelType:");
        com.heytap.log.a.x(sbL, i5, ", intentCategory:", i6, ", isGuaranteedCard:");
        sbL.append(z3);
        sbL.append(", seedlingType:");
        sbL.append(i7);
        sbL.append(", subdomain:");
        sbL.append(str3);
        sbL.append(", intentId:");
        sbL.append(l);
        sbL.append(", initData.length:");
        sbL.append(numValueOf);
        sbL.append(", policy:");
        sbL.append(str5);
        sbL.append(", policyName:");
        com.heytap.log.a.y(sbL, strA, ", cloudRemindSwitch:", i8, ", groupPriority:");
        sbL.append(i9);
        sbL.append(", needToWaitCardData:");
        sbL.append(z4);
        sbL.append(", isSupportMultiInstance:");
        sbL.append(z5);
        sbL.append(", serviceInstanceId:");
        sbL.append(str7);
        sbL.append(", updateTime:");
        sbL.append(j4);
        sbL.append(", switchType:");
        sbL.append(i10);
        sbL.append(", brandCode:");
        sbL.append(str8);
        sbL.append(", newSeedlingCardOptions:");
        sbL.append(newSeedlingCardOptions);
        sbL.append(", sizeToCardType:");
        sbL.append(map);
        sbL.append(", sizeToCardConfig:");
        sbL.append(size);
        sbL.append(", sizeToDecisionCardConfig:");
        sbL.append(size2);
        sbL.append(")");
        return sbL.toString();
    }

    public /* synthetic */ ServiceInfo(String str, int i, List list, float f, int i2, String str2, long j, long j2, int i3, boolean z, boolean z2, int i4, int i5, int i6, boolean z3, int i7, String str3, ArrayMap arrayMap, Long l, String str4, Long l2, NewSeedlingCardOptions newSeedlingCardOptions, String str5, Map map, int i8, Map map2, Map map3, int i9, boolean z4, String str6, boolean z5, long j3, String str7, boolean z6, int i10, long j4, int i11, String str8, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, list, f, i2, (i12 & 32) != 0 ? null : str2, j, (i12 & 128) != 0 ? 0L : j2, (i12 & 256) != 0 ? 0 : i3, (i12 & 512) != 0 ? false : z, (i12 & 1024) != 0 ? false : z2, (i12 & 2048) != 0 ? 1 : i4, (i12 & 4096) != 0 ? 1 : i5, (i12 & 8192) != 0 ? 0 : i6, (i12 & 16384) != 0 ? false : z3, (32768 & i12) != 0 ? 1 : i7, (65536 & i12) != 0 ? null : str3, (131072 & i12) != 0 ? null : arrayMap, (262144 & i12) != 0 ? null : l, (524288 & i12) != 0 ? null : str4, (1048576 & i12) != 0 ? null : l2, (2097152 & i12) != 0 ? null : newSeedlingCardOptions, str5, (8388608 & i12) != 0 ? new LinkedHashMap() : map, (16777216 & i12) != 0 ? 1 : i8, (33554432 & i12) != 0 ? new LinkedHashMap() : map2, (67108864 & i12) != 0 ? new LinkedHashMap() : map3, (134217728 & i12) != 0 ? 4 : i9, (268435456 & i12) != 0 ? false : z4, (536870912 & i12) != 0 ? "" : str6, (1073741824 & i12) != 0 ? false : z5, (i12 & Integer.MIN_VALUE) != 0 ? 0L : j3, (i13 & 1) != 0 ? null : str7, (i13 & 2) != 0 ? false : z6, (i13 & 4) != 0 ? 0 : i10, (i13 & 8) != 0 ? 0L : j4, (i13 & 16) != 0 ? 0 : i11, (i13 & 32) != 0 ? null : str8);
    }

    public /* synthetic */ ServiceInfo(String str, int i, List list, float f, int i2, String str2, long j, long j2, ArrayMap arrayMap, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, list, f, i2, (i3 & 32) != 0 ? null : str2, j, (i3 & 128) != 0 ? 0L : j2, (i3 & 256) != 0 ? null : arrayMap);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ServiceInfo(String serviceId, int i, List<Integer> supportCardSizes, float f, int i2, String str, long j, long j2, ArrayMap<String, Object> arrayMap) {
        this(serviceId, i, supportCardSizes, f, i2, str, j, j2, 0, false, false, 1, 1, 0, false, 1, null, arrayMap, null, null, null, null, "", null, 1, null, null, 4, false, null, false, 0L, null, false, 0, 0L, 0, null, 914358272, 0, null);
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        Intrinsics.checkNotNullParameter(supportCardSizes, "supportCardSizes");
    }
}
