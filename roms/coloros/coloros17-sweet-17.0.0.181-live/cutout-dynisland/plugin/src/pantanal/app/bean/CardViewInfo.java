package pantanal.app.bean;

import android.os.Bundle;
import android.util.ArrayMap;
import com.heytap.log.a;
import com.oplus.pantanal.log.common.ILog;
import com.oplus.seedling.sdk.CardBlurHandler;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.AbstractC0567td;
import com.oplus.systemui.plugins.r8.Oh;
import com.oplus.utrace.sdk.UTraceContext;
import java.util.List;
import kotlin.Result;
import kotlin.Unit;
import kotlin.b;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import pantanal.app.CardLaunchInterceptor;
import pantanal.decision.ServiceInfo;
import pantanal.foundation.utils.RequiresVersionSdk;
import pantanal.foundation.utils.VersionSdk;

/* JADX INFO: loaded from: classes.dex */
public final class CardViewInfo {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "CardViewInfo";

    @RequiresVersionSdk(version = VersionSdk.SDK_1_2_60)
    private boolean allowReceiveUIDataBackground;

    @RequiresVersionSdk(version = VersionSdk.SDK_1_0_30)
    private boolean allowUIBackground;

    @RequiresVersionSdk(version = VersionSdk.SDK_1_2_24)
    private CardBlurHandler cardBlurHandler;
    private final CardCategory cardCategory;
    private final int cardId;

    @RequiresVersionSdk(version = VersionSdk.SDK_1_2_24)
    private CardLaunchInterceptor cardLaunchInterceptor;
    private String cardUiData;
    private boolean changeVisibilityManually;

    @RequiresVersionSdk(version = VersionSdk.SDK_1_2_0)
    private String componentName;
    private boolean enableQueryUpkPathForEngine;
    private final Entrance entrance;

    @RequiresVersionSdk(version = VersionSdk.SDK_1_2_10)
    private final Bundle extraBundle;

    @RequiresVersionSdk(version = VersionSdk.SDK_1_0_26)
    private ArrayMap<String, Object> extraData;

    @RequiresVersionSdk(version = VersionSdk.SDK_1_0_30)
    private ArrayMap<String, Object> extraDataToEngine;
    private List<ArrayMap<String, Object>> extraDataToEngineList;
    private int height;
    private final int hostId;
    private String initData;
    private String instantUri;

    @RequiresVersionSdk(version = VersionSdk.SDK_1_0_30)
    private final boolean isAbnormal;
    private final boolean isDragging;

    @RequiresVersionSdk(version = VersionSdk.SDK_1_0_30)
    private boolean isEntranceTriggerCardClick;

    @RequiresVersionSdk(version = VersionSdk.SDK_1_2_34)
    private boolean isLocalCard;
    private final boolean isRecommend;

    @RequiresVersionSdk(version = VersionSdk.SDK_1_2_1)
    private int loadCardTimeOut;

    @RequiresVersionSdk(version = VersionSdk.SDK_1_2_0)
    private String packageName;
    private final String serviceId;

    @RequiresVersionSdk(version = VersionSdk.SDK_1_2_0)
    private ServiceInfo serviceInfo;
    private final int size;

    @RequiresVersionSdk(version = VersionSdk.SDK_1_0_30)
    private int sizeCode;

    @RequiresVersionSdk(version = VersionSdk.SDK_1_0_30)
    private List<Integer> sizeList;

    @RequiresVersionSdk(version = VersionSdk.SDK_1_2_0)
    private boolean supportSuperChannel;

    @RequiresVersionSdk(version = VersionSdk.SDK_1_0_30)
    private long timestamp;
    private final int type;
    private final UTraceContext utraceContext;

    @RequiresVersionSdk(version = VersionSdk.SDK_1_2_1)
    private int waitCardDataTimeOut;
    private int width;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public CardViewInfo(Entrance entrance, int i, int i2, int i3, CardCategory cardCategory, int i4, List<Integer> sizeList, int i5, String instantUri, int i6, int i7, String serviceId, boolean z, boolean z2, String initData, boolean z3, long j, boolean z4, boolean z5, ArrayMap<String, Object> arrayMap, List<ArrayMap<String, Object>> list, boolean z6, String str, String str2, ServiceInfo serviceInfo, ArrayMap<String, Object> arrayMap2, int i8, int i9, Bundle bundle, CardLaunchInterceptor cardLaunchInterceptor, CardBlurHandler cardBlurHandler, boolean z7, boolean z8, boolean z9, String str3, boolean z10) {
        Intrinsics.checkNotNullParameter(entrance, "entrance");
        Intrinsics.checkNotNullParameter(cardCategory, "cardCategory");
        Intrinsics.checkNotNullParameter(sizeList, "sizeList");
        Intrinsics.checkNotNullParameter(instantUri, "instantUri");
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        Intrinsics.checkNotNullParameter(initData, "initData");
        this.entrance = entrance;
        this.type = i;
        this.cardId = i2;
        this.hostId = i3;
        this.cardCategory = cardCategory;
        this.size = i4;
        this.sizeList = sizeList;
        this.sizeCode = i5;
        this.instantUri = instantUri;
        this.width = i6;
        this.height = i7;
        this.serviceId = serviceId;
        this.isRecommend = z;
        this.isDragging = z2;
        this.initData = initData;
        this.allowUIBackground = z3;
        this.timestamp = j;
        this.isAbnormal = z4;
        this.isEntranceTriggerCardClick = z5;
        this.extraDataToEngine = arrayMap;
        this.extraDataToEngineList = list;
        this.supportSuperChannel = z6;
        this.componentName = str;
        this.packageName = str2;
        this.serviceInfo = serviceInfo;
        this.extraData = arrayMap2;
        this.loadCardTimeOut = i8;
        this.waitCardDataTimeOut = i9;
        this.extraBundle = bundle;
        this.cardLaunchInterceptor = cardLaunchInterceptor;
        this.cardBlurHandler = cardBlurHandler;
        this.isLocalCard = z7;
        this.allowReceiveUIDataBackground = z8;
        this.changeVisibilityManually = z9;
        this.cardUiData = str3;
        this.enableQueryUpkPathForEngine = z10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CardViewInfo copy$default(CardViewInfo cardViewInfo, Entrance entrance, int i, int i2, int i3, CardCategory cardCategory, int i4, List list, int i5, String str, int i6, int i7, String str2, boolean z, boolean z2, String str3, boolean z3, long j, boolean z4, boolean z5, ArrayMap arrayMap, List list2, boolean z6, String str4, String str5, ServiceInfo serviceInfo, ArrayMap arrayMap2, int i8, int i9, Bundle bundle, CardLaunchInterceptor cardLaunchInterceptor, CardBlurHandler cardBlurHandler, boolean z7, boolean z8, boolean z9, String str6, boolean z10, int i10, int i11, Object obj) {
        boolean z11;
        String str7;
        Entrance entrance2 = (i10 & 1) != 0 ? cardViewInfo.entrance : entrance;
        int i12 = (i10 & 2) != 0 ? cardViewInfo.type : i;
        int i13 = (i10 & 4) != 0 ? cardViewInfo.cardId : i2;
        int i14 = (i10 & 8) != 0 ? cardViewInfo.hostId : i3;
        CardCategory cardCategory2 = (i10 & 16) != 0 ? cardViewInfo.cardCategory : cardCategory;
        int i15 = (i10 & 32) != 0 ? cardViewInfo.size : i4;
        List list3 = (i10 & 64) != 0 ? cardViewInfo.sizeList : list;
        int i16 = (i10 & 128) != 0 ? cardViewInfo.sizeCode : i5;
        String str8 = (i10 & 256) != 0 ? cardViewInfo.instantUri : str;
        int i17 = (i10 & 512) != 0 ? cardViewInfo.width : i6;
        int i18 = (i10 & 1024) != 0 ? cardViewInfo.height : i7;
        String str9 = (i10 & 2048) != 0 ? cardViewInfo.serviceId : str2;
        boolean z12 = (i10 & 4096) != 0 ? cardViewInfo.isRecommend : z;
        boolean z13 = (i10 & 8192) != 0 ? cardViewInfo.isDragging : z2;
        Entrance entrance3 = entrance2;
        String str10 = (i10 & 16384) != 0 ? cardViewInfo.initData : str3;
        boolean z14 = (i10 & 32768) != 0 ? cardViewInfo.allowUIBackground : z3;
        String str11 = str10;
        long j2 = (i10 & 65536) != 0 ? cardViewInfo.timestamp : j;
        boolean z15 = (i10 & 131072) != 0 ? cardViewInfo.isAbnormal : z4;
        boolean z16 = (i10 & 262144) != 0 ? cardViewInfo.isEntranceTriggerCardClick : z5;
        boolean z17 = z15;
        ArrayMap arrayMap3 = (i10 & 524288) != 0 ? cardViewInfo.extraDataToEngine : arrayMap;
        List list4 = (i10 & 1048576) != 0 ? cardViewInfo.extraDataToEngineList : list2;
        boolean z18 = (i10 & 2097152) != 0 ? cardViewInfo.supportSuperChannel : z6;
        String str12 = (i10 & 4194304) != 0 ? cardViewInfo.componentName : str4;
        String str13 = (i10 & 8388608) != 0 ? cardViewInfo.packageName : str5;
        ServiceInfo serviceInfo2 = (i10 & 16777216) != 0 ? cardViewInfo.serviceInfo : serviceInfo;
        ArrayMap arrayMap4 = (i10 & 33554432) != 0 ? cardViewInfo.extraData : arrayMap2;
        int i19 = (i10 & 67108864) != 0 ? cardViewInfo.loadCardTimeOut : i8;
        int i20 = (i10 & 134217728) != 0 ? cardViewInfo.waitCardDataTimeOut : i9;
        Bundle bundle2 = (i10 & 268435456) != 0 ? cardViewInfo.extraBundle : bundle;
        CardLaunchInterceptor cardLaunchInterceptor2 = (i10 & 536870912) != 0 ? cardViewInfo.cardLaunchInterceptor : cardLaunchInterceptor;
        CardBlurHandler cardBlurHandler2 = (i10 & 1073741824) != 0 ? cardViewInfo.cardBlurHandler : cardBlurHandler;
        boolean z19 = (i10 & Integer.MIN_VALUE) != 0 ? cardViewInfo.isLocalCard : z7;
        boolean z20 = (i11 & 1) != 0 ? cardViewInfo.allowReceiveUIDataBackground : z8;
        boolean z21 = (i11 & 2) != 0 ? cardViewInfo.changeVisibilityManually : z9;
        String str14 = (i11 & 4) != 0 ? cardViewInfo.cardUiData : str6;
        if ((i11 & 8) != 0) {
            str7 = str14;
            z11 = cardViewInfo.enableQueryUpkPathForEngine;
        } else {
            z11 = z10;
            str7 = str14;
        }
        return cardViewInfo.copy(entrance3, i12, i13, i14, cardCategory2, i15, list3, i16, str8, i17, i18, str9, z12, z13, str11, z14, j2, z17, z16, arrayMap3, list4, z18, str12, str13, serviceInfo2, arrayMap4, i19, i20, bundle2, cardLaunchInterceptor2, cardBlurHandler2, z19, z20, z21, str7, z11);
    }

    public static /* synthetic */ void getSize$annotations() {
    }

    public final Entrance component1() {
        return this.entrance;
    }

    public final int component10() {
        return this.width;
    }

    public final int component11() {
        return this.height;
    }

    public final String component12() {
        return this.serviceId;
    }

    public final boolean component13() {
        return this.isRecommend;
    }

    public final boolean component14() {
        return this.isDragging;
    }

    public final String component15() {
        return this.initData;
    }

    public final boolean component16() {
        return this.allowUIBackground;
    }

    public final long component17() {
        return this.timestamp;
    }

    public final boolean component18() {
        return this.isAbnormal;
    }

    public final boolean component19() {
        return this.isEntranceTriggerCardClick;
    }

    public final int component2() {
        return this.type;
    }

    public final ArrayMap<String, Object> component20() {
        return this.extraDataToEngine;
    }

    public final List<ArrayMap<String, Object>> component21() {
        return this.extraDataToEngineList;
    }

    public final boolean component22() {
        return this.supportSuperChannel;
    }

    public final String component23() {
        return this.componentName;
    }

    public final String component24() {
        return this.packageName;
    }

    public final ServiceInfo component25() {
        return this.serviceInfo;
    }

    public final ArrayMap<String, Object> component26() {
        return this.extraData;
    }

    public final int component27() {
        return this.loadCardTimeOut;
    }

    public final int component28() {
        return this.waitCardDataTimeOut;
    }

    public final Bundle component29() {
        return this.extraBundle;
    }

    public final int component3() {
        return this.cardId;
    }

    public final CardLaunchInterceptor component30() {
        return this.cardLaunchInterceptor;
    }

    public final CardBlurHandler component31() {
        return this.cardBlurHandler;
    }

    public final boolean component32() {
        return this.isLocalCard;
    }

    public final boolean component33() {
        return this.allowReceiveUIDataBackground;
    }

    public final boolean component34() {
        return this.changeVisibilityManually;
    }

    public final String component35() {
        return this.cardUiData;
    }

    public final boolean component36() {
        return this.enableQueryUpkPathForEngine;
    }

    public final int component4() {
        return this.hostId;
    }

    public final CardCategory component5() {
        return this.cardCategory;
    }

    public final int component6() {
        return this.size;
    }

    public final List<Integer> component7() {
        return this.sizeList;
    }

    public final int component8() {
        return this.sizeCode;
    }

    public final String component9() {
        return this.instantUri;
    }

    public final CardViewInfo copy(Entrance entrance, int i, int i2, int i3, CardCategory cardCategory, int i4, List<Integer> sizeList, int i5, String instantUri, int i6, int i7, String serviceId, boolean z, boolean z2, String initData, boolean z3, long j, boolean z4, boolean z5, ArrayMap<String, Object> arrayMap, List<ArrayMap<String, Object>> list, boolean z6, String str, String str2, ServiceInfo serviceInfo, ArrayMap<String, Object> arrayMap2, int i8, int i9, Bundle bundle, CardLaunchInterceptor cardLaunchInterceptor, CardBlurHandler cardBlurHandler, boolean z7, boolean z8, boolean z9, String str3, boolean z10) {
        Intrinsics.checkNotNullParameter(entrance, "entrance");
        Intrinsics.checkNotNullParameter(cardCategory, "cardCategory");
        Intrinsics.checkNotNullParameter(sizeList, "sizeList");
        Intrinsics.checkNotNullParameter(instantUri, "instantUri");
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        Intrinsics.checkNotNullParameter(initData, "initData");
        return new CardViewInfo(entrance, i, i2, i3, cardCategory, i4, sizeList, i5, instantUri, i6, i7, serviceId, z, z2, initData, z3, j, z4, z5, arrayMap, list, z6, str, str2, serviceInfo, arrayMap2, i8, i9, bundle, cardLaunchInterceptor, cardBlurHandler, z7, z8, z9, str3, z10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(CardViewInfo.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type pantanal.app.bean.CardViewInfo");
        CardViewInfo cardViewInfo = (CardViewInfo) obj;
        return this.entrance == cardViewInfo.entrance && this.type == cardViewInfo.type && this.cardId == cardViewInfo.cardId && this.hostId == cardViewInfo.hostId && this.cardCategory == cardViewInfo.cardCategory && this.size == cardViewInfo.size && Intrinsics.areEqual(this.sizeList, cardViewInfo.sizeList) && this.sizeCode == cardViewInfo.sizeCode && Intrinsics.areEqual(this.instantUri, cardViewInfo.instantUri) && this.width == cardViewInfo.width && this.height == cardViewInfo.height && Intrinsics.areEqual(this.serviceId, cardViewInfo.serviceId) && this.isRecommend == cardViewInfo.isRecommend && this.isDragging == cardViewInfo.isDragging && Intrinsics.areEqual(this.initData, cardViewInfo.initData) && this.allowUIBackground == cardViewInfo.allowUIBackground && this.timestamp == cardViewInfo.timestamp && this.isAbnormal == cardViewInfo.isAbnormal && this.isEntranceTriggerCardClick == cardViewInfo.isEntranceTriggerCardClick && this.supportSuperChannel == cardViewInfo.supportSuperChannel && Intrinsics.areEqual(this.componentName, cardViewInfo.componentName) && Intrinsics.areEqual(this.packageName, cardViewInfo.packageName) && Intrinsics.areEqual(this.serviceInfo, cardViewInfo.serviceInfo) && this.loadCardTimeOut == cardViewInfo.loadCardTimeOut && this.waitCardDataTimeOut == cardViewInfo.waitCardDataTimeOut && Intrinsics.areEqual(this.extraBundle, cardViewInfo.extraBundle) && Intrinsics.areEqual(this.cardLaunchInterceptor, cardViewInfo.cardLaunchInterceptor) && Intrinsics.areEqual(this.cardBlurHandler, cardViewInfo.cardBlurHandler) && this.allowReceiveUIDataBackground == cardViewInfo.allowReceiveUIDataBackground;
    }

    public final boolean getAllowReceiveUIDataBackground() {
        return this.allowReceiveUIDataBackground;
    }

    public final boolean getAllowUIBackground() {
        return this.allowUIBackground;
    }

    public final CardBlurHandler getCardBlurHandler() {
        return this.cardBlurHandler;
    }

    public final CardCategory getCardCategory() {
        return this.cardCategory;
    }

    public final int getCardId() {
        return this.cardId;
    }

    public final CardLaunchInterceptor getCardLaunchInterceptor() {
        return this.cardLaunchInterceptor;
    }

    public final String getCardUiData() {
        return this.cardUiData;
    }

    public final boolean getChangeVisibilityManually() {
        return this.changeVisibilityManually;
    }

    public final String getComponentName() {
        return this.componentName;
    }

    public final boolean getEnableQueryUpkPathForEngine() {
        return this.enableQueryUpkPathForEngine;
    }

    public final Entrance getEntrance() {
        return this.entrance;
    }

    public final Bundle getExtraBundle() {
        return this.extraBundle;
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

    public final int getHeight() {
        return this.height;
    }

    public final int getHostId() {
        return this.hostId;
    }

    public final String getInitData() {
        return this.initData;
    }

    public final String getInstantUri() {
        return this.instantUri;
    }

    public final int getLoadCardTimeOut() {
        return this.loadCardTimeOut;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final String getServiceId() {
        return this.serviceId;
    }

    public final ServiceInfo getServiceInfo() {
        return this.serviceInfo;
    }

    public final String getServiceInstanceId() {
        String serviceInstanceId;
        ServiceInfo serviceInfo = this.serviceInfo;
        return (serviceInfo == null || (serviceInstanceId = serviceInfo.getServiceInstanceId()) == null) ? "" : serviceInstanceId;
    }

    public final int getSize() {
        return this.size;
    }

    public final int getSizeCode() {
        return this.sizeCode;
    }

    public final List<Integer> getSizeList() {
        return this.sizeList;
    }

    public final boolean getSupportSuperChannel() {
        return this.supportSuperChannel;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final int getType() {
        return this.type;
    }

    public final UTraceContext getUTraceCodeContext(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.utraceContext;
    }

    public final UTraceContext getUTraceIntentContext() {
        String str = "getUTraceIntentContext,serviceId:" + this.serviceId + ",cardViewInfo:" + hashCode();
        if (this.extraData == null) {
            ILog.DefaultImpls.d$default(Oh.b, "CardViewInfo", a.f(str, ",extraData == null"), false, null, false, 0, false, null, 252, null);
        }
        return null;
    }

    public final int getWaitCardDataTimeOut() {
        return this.waitCardDataTimeOut;
    }

    public final int getWidth() {
        return this.width;
    }

    public int hashCode() {
        int iD = a.d(a.d(a.d(AbstractC0517rj.c(this.timestamp, a.d(AbstractC0517rj.b(a.d(a.d(AbstractC0517rj.b((((AbstractC0517rj.b((((this.sizeList.hashCode() + ((((this.cardCategory.hashCode() + (((((((this.entrance.hashCode() * 31) + this.type) * 31) + this.cardId) * 31) + this.hostId) * 31)) * 31) + this.size) * 31)) * 31) + this.sizeCode) * 31, 31, this.instantUri) + this.width) * 31) + this.height) * 31, 31, this.serviceId), 31, this.isRecommend), 31, this.isDragging), 31, this.initData), 31, this.allowUIBackground), 31), 31, this.isAbnormal), 31, this.isEntranceTriggerCardClick), 31, this.supportSuperChannel);
        String str = this.componentName;
        int iHashCode = (iD + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.packageName;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        ServiceInfo serviceInfo = this.serviceInfo;
        int iHashCode3 = (((((iHashCode2 + (serviceInfo != null ? serviceInfo.hashCode() : 0)) * 31) + this.loadCardTimeOut) * 31) + this.waitCardDataTimeOut) * 31;
        Bundle bundle = this.extraBundle;
        int iHashCode4 = (iHashCode3 + (bundle != null ? bundle.hashCode() : 0)) * 31;
        CardLaunchInterceptor cardLaunchInterceptor = this.cardLaunchInterceptor;
        int iHashCode5 = (iHashCode4 + (cardLaunchInterceptor != null ? cardLaunchInterceptor.hashCode() : 0)) * 31;
        CardBlurHandler cardBlurHandler = this.cardBlurHandler;
        return Boolean.hashCode(this.allowReceiveUIDataBackground) + ((iHashCode5 + (cardBlurHandler != null ? cardBlurHandler.hashCode() : 0)) * 31);
    }

    public final boolean isAbnormal() {
        return this.isAbnormal;
    }

    public final boolean isDragging() {
        return this.isDragging;
    }

    public final boolean isEntranceTriggerCardClick() {
        return this.isEntranceTriggerCardClick;
    }

    public final boolean isLocalCard() {
        return this.isLocalCard;
    }

    public final boolean isRecommend() {
        return this.isRecommend;
    }

    public final boolean isSupportMultiInstance() {
        ServiceInfo serviceInfo = this.serviceInfo;
        if (serviceInfo != null) {
            return serviceInfo.isSupportMultiInstance();
        }
        return false;
    }

    public final void setAllowReceiveUIDataBackground(boolean z) {
        this.allowReceiveUIDataBackground = z;
    }

    public final void setAllowUIBackground(boolean z) {
        this.allowUIBackground = z;
    }

    public final void setCardBlurHandler(CardBlurHandler cardBlurHandler) {
        this.cardBlurHandler = cardBlurHandler;
    }

    public final void setCardLaunchInterceptor(CardLaunchInterceptor cardLaunchInterceptor) {
        this.cardLaunchInterceptor = cardLaunchInterceptor;
    }

    public final void setCardUiData(String str) {
        this.cardUiData = str;
    }

    public final void setChangeVisibilityManually(boolean z) {
        this.changeVisibilityManually = z;
    }

    public final void setComponentName(String str) {
        this.componentName = str;
    }

    public final void setEnableQueryUpkPathForEngine(boolean z) {
        this.enableQueryUpkPathForEngine = z;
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

    public final void setHeight(int i) {
        this.height = i;
    }

    public final void setInitData(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.initData = str;
    }

    public final void setInstantUri(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.instantUri = str;
    }

    public final void setLoadCardTimeOut(int i) {
        this.loadCardTimeOut = i;
    }

    public final void setLocalCard(boolean z) {
        this.isLocalCard = z;
    }

    public final void setPackageName(String str) {
        this.packageName = str;
    }

    public final void setServiceInfo(ServiceInfo serviceInfo) {
        this.serviceInfo = serviceInfo;
    }

    public final void setSizeCode(int i) {
        this.sizeCode = i;
    }

    public final void setSizeList(List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.sizeList = list;
    }

    public final void setSupportSuperChannel(boolean z) {
        this.supportSuperChannel = z;
    }

    public final void setTimestamp(long j) {
        this.timestamp = j;
    }

    public final void setUTraceCodeContext(String key, UTraceContext uTraceContext) {
        Object objA;
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            ILog.DefaultImpls.i$default(Oh.b, "CardViewInfo", "setUTraceIntentContext nothing", false, null, false, 0, false, null, 252, null);
            objA = Unit.a;
        } catch (Throwable th) {
            objA = b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            ILog.DefaultImpls.e$default(Oh.b, "CardViewInfo", "setUTraceIntentContext error:" + thA, false, null, false, 0, false, null, 252, null);
        }
    }

    public final void setUTraceIntentContext(UTraceContext uTraceContext) {
        Object objA;
        if (uTraceContext == null) {
            return;
        }
        try {
            if (this.extraData == null) {
                this.extraData = new ArrayMap<>();
            }
            ArrayMap<String, Object> arrayMap = this.extraData;
            objA = arrayMap != null ? arrayMap.put("uTraceIntentContext", uTraceContext) : null;
        } catch (Throwable th) {
            objA = b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            ILog.DefaultImpls.e$default(Oh.b, "CardViewInfo", "setUTraceIntentContext error:" + thA, false, null, false, 0, false, null, 252, null);
        }
    }

    public final void setWaitCardDataTimeOut(int i) {
        this.waitCardDataTimeOut = i;
    }

    public final void setWidth(int i) {
        this.width = i;
    }

    public String toString() {
        UTraceContext uTraceIntentContext = getUTraceIntentContext();
        Entrance entrance = this.entrance;
        String str = this.serviceId;
        int i = this.type;
        int i2 = this.hostId;
        int i3 = this.cardId;
        CardCategory cardCategory = this.cardCategory;
        int i4 = this.size;
        List<Integer> list = this.sizeList;
        String str2 = this.instantUri;
        int i5 = this.width;
        int i6 = this.height;
        boolean z = this.isRecommend;
        boolean z2 = this.isDragging;
        int length = this.initData.length();
        String strA = AbstractC0567td.a(this.initData);
        List<ArrayMap<String, Object>> list2 = this.extraDataToEngineList;
        Integer numValueOf = list2 != null ? Integer.valueOf(list2.size()) : null;
        ServiceInfo serviceInfo = this.serviceInfo;
        Bundle bundle = this.extraBundle;
        CardLaunchInterceptor cardLaunchInterceptor = this.cardLaunchInterceptor;
        CardBlurHandler cardBlurHandler = this.cardBlurHandler;
        boolean z3 = this.allowReceiveUIDataBackground;
        boolean z4 = this.isLocalCard;
        String str3 = this.cardUiData;
        Integer numValueOf2 = str3 != null ? Integer.valueOf(str3.length()) : null;
        StringBuilder sb = new StringBuilder("CardViewInfo[entrance:");
        sb.append(entrance);
        sb.append(", serviceId:");
        sb.append(str);
        sb.append(", cardType:");
        a.x(sb, i, ", hostId:", i2, ", cardId:");
        sb.append(i3);
        sb.append(", cardCategory:");
        sb.append(cardCategory);
        sb.append(", cardSize:");
        sb.append(i4);
        sb.append(", sizeList:");
        sb.append(list);
        sb.append(", instantUri:");
        a.y(sb, str2, ", width:", i5, ", height:");
        sb.append(i6);
        sb.append(", isRecommend:");
        sb.append(z);
        sb.append(", isDragging:");
        sb.append(z2);
        sb.append(", initDataSize:");
        sb.append(length);
        sb.append(", policyName:");
        sb.append(strA);
        sb.append(", uTraceIntentContext:");
        sb.append(uTraceIntentContext);
        sb.append(", extraDataToEngineList.size:");
        sb.append(numValueOf);
        sb.append(", serviceInfo:");
        sb.append(serviceInfo);
        sb.append(", extraBundle:");
        sb.append(bundle);
        sb.append(", cardLaunchInterceptor:");
        sb.append(cardLaunchInterceptor);
        sb.append(", cardBlurHandler:");
        sb.append(cardBlurHandler);
        sb.append(", allowReceiveUIDataBackground:");
        sb.append(z3);
        sb.append(", isLocalCard:");
        sb.append(z4);
        sb.append("cardUiDataLen:");
        sb.append(numValueOf2);
        sb.append("]");
        return sb.toString();
    }

    public CardViewInfo(Entrance entrance, int i, int i2, int i3, CardCategory cardCategory, int i4, List list, int i5, String str, int i6, int i7, String str2, boolean z, boolean z2, String str3, boolean z3, long j, boolean z4, boolean z5, ArrayMap arrayMap, List list2, boolean z6, String str4, String str5, ServiceInfo serviceInfo, ArrayMap arrayMap2, int i8, int i9, Bundle bundle, CardLaunchInterceptor cardLaunchInterceptor, CardBlurHandler cardBlurHandler, boolean z7, boolean z8, boolean z9, String str6, boolean z10, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(entrance, i, i2, i3, cardCategory, (i10 & 32) != 0 ? 0 : i4, (i10 & 64) != 0 ? EmptyList.b : list, (i10 & 128) != 0 ? 0 : i5, (i10 & 256) != 0 ? "" : str, (i10 & 512) != 0 ? -1 : i6, (i10 & 1024) != 0 ? -1 : i7, (i10 & 2048) != 0 ? "" : str2, (i10 & 4096) != 0 ? false : z, (i10 & 8192) != 0 ? false : z2, (i10 & 16384) != 0 ? "" : str3, (32768 & i10) != 0 ? true : z3, (65536 & i10) != 0 ? 0L : j, (131072 & i10) != 0 ? false : z4, (262144 & i10) != 0 ? false : z5, (524288 & i10) != 0 ? null : arrayMap, (1048576 & i10) != 0 ? null : list2, (2097152 & i10) != 0 ? false : z6, (4194304 & i10) != 0 ? "" : str4, (8388608 & i10) != 0 ? "" : str5, (16777216 & i10) != 0 ? null : serviceInfo, (33554432 & i10) != 0 ? null : arrayMap2, (67108864 & i10) != 0 ? -1 : i8, (134217728 & i10) != 0 ? -1 : i9, (268435456 & i10) != 0 ? null : bundle, (536870912 & i10) != 0 ? null : cardLaunchInterceptor, (1073741824 & i10) != 0 ? null : cardBlurHandler, (i10 & Integer.MIN_VALUE) != 0 ? false : z7, (i11 & 1) != 0 ? false : z8, (i11 & 2) != 0 ? true : z9, (i11 & 4) != 0 ? null : str6, (i11 & 8) != 0 ? false : z10);
    }

    public CardViewInfo(Entrance entrance, int i, int i2, int i3, CardCategory cardCategory, int i4, List list, int i5, String str, int i6, int i7, String str2, boolean z, boolean z2, String str3, boolean z3, long j, boolean z4, boolean z5, ArrayMap arrayMap, ServiceInfo serviceInfo, ArrayMap arrayMap2, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this(entrance, i, i2, i3, cardCategory, (i8 & 32) != 0 ? 0 : i4, (i8 & 64) != 0 ? EmptyList.b : list, (i8 & 128) != 0 ? 0 : i5, (i8 & 256) != 0 ? "" : str, (i8 & 512) != 0 ? -1 : i6, (i8 & 1024) != 0 ? -1 : i7, (i8 & 2048) != 0 ? "" : str2, (i8 & 4096) != 0 ? false : z, (i8 & 8192) != 0 ? false : z2, (i8 & 16384) != 0 ? "" : str3, (32768 & i8) != 0 ? true : z3, (65536 & i8) != 0 ? 0L : j, (131072 & i8) != 0 ? false : z4, (262144 & i8) != 0 ? false : z5, (524288 & i8) != 0 ? null : arrayMap, (1048576 & i8) != 0 ? null : serviceInfo, (i8 & 2097152) != 0 ? null : arrayMap2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CardViewInfo(Entrance entrance, int i, int i2, int i3, CardCategory cardCategory, int i4, List<Integer> sizeList, int i5, String instantUri, int i6, int i7, String serviceId, boolean z, boolean z2, String initData, boolean z3, long j, boolean z4, boolean z5, ArrayMap<String, Object> arrayMap, ServiceInfo serviceInfo, ArrayMap<String, Object> arrayMap2) {
        this(entrance, i, i2, i3, cardCategory, i4, sizeList, i5, instantUri, i6, i7, serviceId, z, z2, initData, z3, j, z4, z5, arrayMap, null, false, "", "", serviceInfo, arrayMap2, 0, 0, null, null, null, false, false, false, null, false, -67108864, 15, null);
        Intrinsics.checkNotNullParameter(entrance, "entrance");
        Intrinsics.checkNotNullParameter(cardCategory, "cardCategory");
        Intrinsics.checkNotNullParameter(sizeList, "sizeList");
        Intrinsics.checkNotNullParameter(instantUri, "instantUri");
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        Intrinsics.checkNotNullParameter(initData, "initData");
    }
}
