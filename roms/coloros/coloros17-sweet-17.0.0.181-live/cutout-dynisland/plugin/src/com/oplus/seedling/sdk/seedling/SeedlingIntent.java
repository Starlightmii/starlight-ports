package com.oplus.seedling.sdk.seedling;

import android.util.ArrayMap;
import com.heytap.log.a;
import com.oplus.pantanal.log.common.ILog;
import com.oplus.seedling.sdk.CardBlurHandler;
import com.oplus.seedling.sdk.recommendlist.ServiceInfo;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.Oh;
import com.oplus.utrace.sdk.UTraceCompat;
import com.oplus.utrace.sdk.UTraceContext;
import java.util.List;
import java.util.Map;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import pantanal.foundation.utils.RequiresVersionSdk;
import pantanal.foundation.utils.VersionSdk;

/* JADX INFO: loaded from: classes.dex */
public final class SeedlingIntent {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "SeedlingIntent";
    private boolean allowUIBackground;

    @RequiresVersionSdk(version = VersionSdk.SDK_1_2_24)
    private CardBlurHandler cardBlurHandler;
    private int cardSize;
    private List<Integer> cardSizeList;

    @RequiresVersionSdk(version = VersionSdk.SDK_1_2_54)
    private String cardUniqueKey;
    private ArrayMap<String, Object> extraData;

    @RequiresVersionSdk(version = VersionSdk.SDK_1_0_26)
    private ArrayMap<String, Object> extraDataToEngine;

    @RequiresVersionSdk(version = VersionSdk.SDK_1_2_6)
    private List<ArrayMap<String, Object>> extraDataToEngineList;
    private String initData;
    private final boolean isAbnormal;
    private boolean isEntranceTriggerCardClick;
    private boolean isSubscribe;

    @RequiresVersionSdk(version = VersionSdk.SDK_1_2_0)
    private ServiceInfo originServiceInfo;
    private String serviceId;
    private long timestamp;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public SeedlingIntent(String serviceId, int i, List<Integer> cardSizeList, String str, boolean z, long j, boolean z2, ArrayMap<String, Object> arrayMap, boolean z3, boolean z4, ArrayMap<String, Object> arrayMap2, List<ArrayMap<String, Object>> list, ServiceInfo serviceInfo, CardBlurHandler cardBlurHandler, String str2) {
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        Intrinsics.checkNotNullParameter(cardSizeList, "cardSizeList");
        this.serviceId = serviceId;
        this.cardSize = i;
        this.cardSizeList = cardSizeList;
        this.initData = str;
        this.allowUIBackground = z;
        this.timestamp = j;
        this.isSubscribe = z2;
        this.extraData = arrayMap;
        this.isAbnormal = z3;
        this.isEntranceTriggerCardClick = z4;
        this.extraDataToEngine = arrayMap2;
        this.extraDataToEngineList = list;
        this.originServiceInfo = serviceInfo;
        this.cardBlurHandler = cardBlurHandler;
        this.cardUniqueKey = str2;
    }

    public static /* synthetic */ void getCardSize$annotations() {
    }

    private final String toUTraceIntentString(UTraceContext uTraceContext) {
        return UTraceCompat.INSTANCE.writeToJsonString(uTraceContext);
    }

    public final String component1() {
        return this.serviceId;
    }

    public final boolean component10() {
        return this.isEntranceTriggerCardClick;
    }

    public final ArrayMap<String, Object> component11() {
        return this.extraDataToEngine;
    }

    public final List<ArrayMap<String, Object>> component12() {
        return this.extraDataToEngineList;
    }

    public final ServiceInfo component13() {
        return this.originServiceInfo;
    }

    public final CardBlurHandler component14() {
        return this.cardBlurHandler;
    }

    public final String component15() {
        return this.cardUniqueKey;
    }

    public final int component2() {
        return this.cardSize;
    }

    public final List<Integer> component3() {
        return this.cardSizeList;
    }

    public final String component4() {
        return this.initData;
    }

    public final boolean component5() {
        return this.allowUIBackground;
    }

    public final long component6() {
        return this.timestamp;
    }

    public final boolean component7() {
        return this.isSubscribe;
    }

    public final ArrayMap<String, Object> component8() {
        return this.extraData;
    }

    public final boolean component9() {
        return this.isAbnormal;
    }

    public final SeedlingIntent copy(String serviceId, int i, List<Integer> cardSizeList, String str, boolean z, long j, boolean z2, ArrayMap<String, Object> arrayMap, boolean z3, boolean z4, ArrayMap<String, Object> arrayMap2, List<ArrayMap<String, Object>> list, ServiceInfo serviceInfo, CardBlurHandler cardBlurHandler, String str2) {
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        Intrinsics.checkNotNullParameter(cardSizeList, "cardSizeList");
        return new SeedlingIntent(serviceId, i, cardSizeList, str, z, j, z2, arrayMap, z3, z4, arrayMap2, list, serviceInfo, cardBlurHandler, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SeedlingIntent)) {
            return false;
        }
        SeedlingIntent seedlingIntent = (SeedlingIntent) obj;
        return Intrinsics.areEqual(this.serviceId, seedlingIntent.serviceId) && this.cardSize == seedlingIntent.cardSize && Intrinsics.areEqual(this.cardSizeList, seedlingIntent.cardSizeList) && Intrinsics.areEqual(this.initData, seedlingIntent.initData) && this.allowUIBackground == seedlingIntent.allowUIBackground && this.timestamp == seedlingIntent.timestamp && this.isSubscribe == seedlingIntent.isSubscribe && Intrinsics.areEqual(this.extraData, seedlingIntent.extraData) && this.isAbnormal == seedlingIntent.isAbnormal && this.isEntranceTriggerCardClick == seedlingIntent.isEntranceTriggerCardClick && Intrinsics.areEqual(this.extraDataToEngine, seedlingIntent.extraDataToEngine) && Intrinsics.areEqual(this.extraDataToEngineList, seedlingIntent.extraDataToEngineList) && Intrinsics.areEqual(this.originServiceInfo, seedlingIntent.originServiceInfo) && Intrinsics.areEqual(this.cardBlurHandler, seedlingIntent.cardBlurHandler) && Intrinsics.areEqual(this.cardUniqueKey, seedlingIntent.cardUniqueKey);
    }

    public final boolean getAllowUIBackground() {
        return this.allowUIBackground;
    }

    public final CardBlurHandler getCardBlurHandler() {
        return this.cardBlurHandler;
    }

    public final int getCardSize() {
        return this.cardSize;
    }

    public final List<Integer> getCardSizeList() {
        return this.cardSizeList;
    }

    public final String getCardUniqueKey() {
        return this.cardUniqueKey;
    }

    public final ArrayMap<String, Object> getExtraData() {
        return this.extraData;
    }

    public final ArrayMap<String, Object> getExtraDataToEngine() {
        return this.extraDataToEngine;
    }

    public final List<ArrayMap<String, Object>> getExtraDataToEngineList() {
        return this.extraDataToEngineList;
    }

    public final String getInitData() {
        return this.initData;
    }

    public final ServiceInfo getOriginServiceInfo() {
        return this.originServiceInfo;
    }

    public final String getServiceId() {
        return this.serviceId;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    @RequiresVersionSdk(version = VersionSdk.SDK_1_0_30)
    public final String getUTraceIntentContext() {
        String str = "getUTraceIntentContext,serviceId:" + this.serviceId + ",seedlingIntent:" + hashCode();
        ArrayMap<String, Object> arrayMap = this.extraData;
        if (arrayMap == null) {
            ILog.DefaultImpls.d$default(Oh.b, TAG, a.f(str, ",extraData == null"), false, null, false, 0, false, null, 252, null);
            return null;
        }
        Object obj = arrayMap != null ? arrayMap.get("uTraceIntentContext") : null;
        if (obj instanceof String) {
            ILog.DefaultImpls.v$default(Oh.b, TAG, a.f(str, ",uTraceIntentContextString is String"), false, null, false, 0, false, null, 252, null);
            return (String) obj;
        }
        if (obj instanceof UTraceContext) {
            String uTraceIntentString = toUTraceIntentString((UTraceContext) obj);
            ILog.DefaultImpls.v$default(Oh.b, TAG, a.g(str, ",uTraceIntentContextString is UTraceContext,uTraceIntentContextString:", uTraceIntentString), false, null, false, 0, false, null, 252, null);
            return uTraceIntentString;
        }
        ILog.DefaultImpls.d$default(Oh.b, TAG, str + ",else,uTraceIntentContextString type:" + (obj != null ? obj.getClass().getCanonicalName() : null) + ",classLoader:" + (obj != null ? obj.getClass().getClassLoader() : null), false, null, false, 0, false, null, 252, null);
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v8, types: [int] */
    /* JADX WARN: Type inference failed for: r2v10, types: [int] */
    /* JADX WARN: Type inference failed for: r2v15, types: [int] */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v37 */
    /* JADX WARN: Type inference failed for: r2v7, types: [int] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [int] */
    /* JADX WARN: Type inference failed for: r4v2 */
    public int hashCode() {
        int iHashCode = (this.cardSizeList.hashCode() + a.c(this.cardSize, this.serviceId.hashCode() * 31, 31)) * 31;
        String str = this.initData;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        boolean z = this.allowUIBackground;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int iC = AbstractC0517rj.c(this.timestamp, (iHashCode2 + r0) * 31, 31);
        boolean z2 = this.isSubscribe;
        ?? r2 = z2;
        if (z2) {
            r2 = 1;
        }
        int i = (iC + r2) * 31;
        ArrayMap<String, Object> arrayMap = this.extraData;
        int iHashCode3 = (i + (arrayMap == null ? 0 : arrayMap.hashCode())) * 31;
        boolean z3 = this.isAbnormal;
        ?? r3 = z3;
        if (z3) {
            r3 = 1;
        }
        int i2 = (iHashCode3 + r3) * 31;
        boolean z4 = this.isEntranceTriggerCardClick;
        int i3 = (i2 + (z4 ? 1 : z4)) * 31;
        ArrayMap<String, Object> arrayMap2 = this.extraDataToEngine;
        int iHashCode4 = (i3 + (arrayMap2 == null ? 0 : arrayMap2.hashCode())) * 31;
        List<ArrayMap<String, Object>> list = this.extraDataToEngineList;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        ServiceInfo serviceInfo = this.originServiceInfo;
        int iHashCode6 = (iHashCode5 + (serviceInfo == null ? 0 : serviceInfo.hashCode())) * 31;
        CardBlurHandler cardBlurHandler = this.cardBlurHandler;
        int iHashCode7 = (iHashCode6 + (cardBlurHandler == null ? 0 : cardBlurHandler.hashCode())) * 31;
        String str2 = this.cardUniqueKey;
        return iHashCode7 + (str2 != null ? str2.hashCode() : 0);
    }

    public final boolean isAbnormal() {
        return this.isAbnormal;
    }

    public final boolean isEntranceTriggerCardClick() {
        return this.isEntranceTriggerCardClick;
    }

    public final boolean isSubscribe() {
        return this.isSubscribe;
    }

    public final void setAllowUIBackground(boolean z) {
        this.allowUIBackground = z;
    }

    public final void setCardBlurHandler(CardBlurHandler cardBlurHandler) {
        this.cardBlurHandler = cardBlurHandler;
    }

    public final void setCardSize(int i) {
        this.cardSize = i;
    }

    public final void setCardSizeList(List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.cardSizeList = list;
    }

    public final void setCardUniqueKey(String str) {
        this.cardUniqueKey = str;
    }

    public final void setEntranceTriggerCardClick(boolean z) {
        this.isEntranceTriggerCardClick = z;
    }

    public final void setExtraData(ArrayMap<String, Object> arrayMap) {
        this.extraData = arrayMap;
    }

    public final void setExtraDataToEngine(ArrayMap<String, Object> arrayMap) {
        this.extraDataToEngine = arrayMap;
    }

    public final void setExtraDataToEngineList(List<ArrayMap<String, Object>> list) {
        this.extraDataToEngineList = list;
    }

    public final void setInitData(String str) {
        this.initData = str;
    }

    public final void setOriginServiceInfo(ServiceInfo serviceInfo) {
        this.originServiceInfo = serviceInfo;
    }

    public final void setServiceId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.serviceId = str;
    }

    public final void setSubscribe(boolean z) {
        this.isSubscribe = z;
    }

    public final void setTimestamp(long j) {
        this.timestamp = j;
    }

    @RequiresVersionSdk(version = VersionSdk.SDK_1_0_30)
    public final void setUTraceIntentContext(String str) {
        ILog.DefaultImpls.d$default(Oh.b, TAG, a.f("setUTraceIntentContext,serviceId:" + this.serviceId + ",seedlingIntent:" + hashCode(), ",uTraceIntentContextString == null"), false, null, false, 0, false, null, 252, null);
    }

    public String toString() {
        String str = this.serviceId;
        int i = this.cardSize;
        List<Integer> list = this.cardSizeList;
        String str2 = this.initData;
        Integer numValueOf = str2 != null ? Integer.valueOf(str2.length()) : null;
        String str3 = this.initData;
        String policyName = str3 != null ? SeedlingIntentKt.getPolicyName(str3) : null;
        boolean z = this.allowUIBackground;
        long j = this.timestamp;
        boolean z2 = this.isSubscribe;
        ArrayMap<String, Object> arrayMap = this.extraData;
        Integer numValueOf2 = arrayMap != null ? Integer.valueOf(arrayMap.size()) : null;
        boolean z3 = this.isAbnormal;
        CardBlurHandler cardBlurHandler = this.cardBlurHandler;
        boolean z4 = this.isEntranceTriggerCardClick;
        ArrayMap<String, Object> arrayMap2 = this.extraDataToEngine;
        Integer numValueOf3 = arrayMap2 != null ? Integer.valueOf(arrayMap2.size()) : null;
        List<ArrayMap<String, Object>> list2 = this.extraDataToEngineList;
        Integer numValueOf4 = list2 != null ? Integer.valueOf(list2.size()) : null;
        ServiceInfo serviceInfo = this.originServiceInfo;
        String serviceId = serviceInfo != null ? serviceInfo.getServiceId() : null;
        StringBuilder sbL = a.l(i, "SeedlingIntent[serviceId:", str, ", cardSize:", ", cardSizeList:");
        sbL.append(list);
        sbL.append(", initData.length:");
        sbL.append(numValueOf);
        sbL.append(", policyName:");
        sbL.append(policyName);
        sbL.append(", allowUIBackground:");
        sbL.append(z);
        sbL.append(", timestamp:");
        sbL.append(j);
        sbL.append(", isSubscribe:");
        sbL.append(z2);
        sbL.append(", extraData.size:");
        sbL.append(numValueOf2);
        sbL.append(", isAbnormal:");
        sbL.append(z3);
        sbL.append(", cardBlurHandler:");
        sbL.append(cardBlurHandler);
        sbL.append(", isEntranceTriggerCardClick:");
        sbL.append(z4);
        sbL.append(", extraDataToEngine.size:");
        sbL.append(numValueOf3);
        sbL.append(", extraDataToEngineList.size:");
        sbL.append(numValueOf4);
        return a.k(sbL, ", originServiceInfo:", serviceId, "]");
    }

    public final String toUTraceIntentString() {
        String str = this.serviceId;
        List<Integer> list = this.cardSizeList;
        long j = this.timestamp;
        boolean z = this.isSubscribe;
        boolean z2 = this.isAbnormal;
        String str2 = this.initData;
        Integer numValueOf = str2 != null ? Integer.valueOf(str2.length()) : null;
        String str3 = this.initData;
        String policyName = str3 != null ? SeedlingIntentKt.getPolicyName(str3) : null;
        ServiceInfo serviceInfo = this.originServiceInfo;
        String serviceId = serviceInfo != null ? serviceInfo.getServiceId() : null;
        ServiceInfo serviceInfo2 = this.originServiceInfo;
        Map<Integer, Integer> sizeToCardType = serviceInfo2 != null ? serviceInfo2.getSizeToCardType() : null;
        boolean z3 = this.isEntranceTriggerCardClick;
        StringBuilder sb = new StringBuilder("SeedlingIntent[serviceId:");
        sb.append(str);
        sb.append(";cardSizeList:");
        sb.append(list);
        sb.append(";timestamp:");
        sb.append(j);
        sb.append(";isSubscribe:");
        sb.append(z);
        sb.append(";isAbnormal:");
        sb.append(z2);
        sb.append(";initDataSize:");
        sb.append(numValueOf);
        a.z(sb, ";policyName:", policyName, ";originServiceInfo_id:", serviceId);
        sb.append(";originServiceInfo_sizeToCardType:");
        sb.append(sizeToCardType);
        sb.append(";isEntranceTriggerCardClick:");
        sb.append(z3);
        sb.append("]");
        return sb.toString();
    }

    @RequiresVersionSdk(version = VersionSdk.SDK_1_0_30)
    public final void setUTraceIntentContext(UTraceContext uTraceContext) {
        ILog.DefaultImpls.d$default(Oh.b, TAG, "setUTraceIntentContext,uTraceIntentContext == null", false, null, false, 0, false, null, 252, null);
    }

    public /* synthetic */ SeedlingIntent(String str, int i, List list, String str2, boolean z, long j, boolean z2, ArrayMap arrayMap, boolean z3, boolean z4, ArrayMap arrayMap2, List list2, ServiceInfo serviceInfo, CardBlurHandler cardBlurHandler, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? 0 : i, list, (i2 & 8) != 0 ? null : str2, (i2 & 16) != 0 ? true : z, (i2 & 32) != 0 ? 0L : j, (i2 & 64) != 0 ? false : z2, (i2 & 128) != 0 ? null : arrayMap, (i2 & 256) != 0 ? false : z3, (i2 & 512) != 0 ? false : z4, (i2 & 1024) != 0 ? null : arrayMap2, (i2 & 2048) != 0 ? null : list2, (i2 & 4096) != 0 ? null : serviceInfo, (i2 & 8192) != 0 ? null : cardBlurHandler, (i2 & 16384) != 0 ? null : str3);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SeedlingIntent(String serviceId, int i, String str, boolean z, long j) {
        this(serviceId, i, EmptyList.b, str, z, j, false, null, false, false, null, null, null, null, null, 32512, null);
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
    }
}
