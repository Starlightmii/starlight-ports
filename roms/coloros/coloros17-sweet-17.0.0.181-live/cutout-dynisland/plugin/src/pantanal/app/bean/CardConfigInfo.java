package pantanal.app.bean;

import com.heytap.log.a;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import pantanal.content.nano.CardConfigInfoListProto;
import pantanal.decision.DecisionCardConfig;

/* JADX INFO: loaded from: classes2.dex */
public final class CardConfigInfo {
    public static final Companion Companion = new Companion(null);
    private String bizPkgName;
    private CardMaintain cardMaintain;
    private CardConfigInfoListProto.CardMaintainProto cardMaintainProto;
    private int category;
    private String componentName;
    private int defaultSubscribed;
    private String desc;
    private int displayArea;
    private String distributeType;
    private boolean dragonFlySecure;
    private String dragonFlyService;
    private int dragonFlyType;
    private String extras;
    private String groupIcon;
    private int groupId;
    private int groupOrder;
    private String groupTitle;
    private String identification;
    private String instantCardUrl;
    private final Long intentId;
    private boolean isDarkStyle;
    private String loadFailDp;
    private String loadFailPicPath;
    private String loadingBgIcon;
    private String loadingIcon;
    private String materialPreview;
    private int minHeight;
    private int minWidth;
    private String miniAppIcon;
    private String name;
    private int operatingIcon;
    private int orderInGroup;
    private String packageName;
    private final String policy;
    private String preview;
    private String previewSw480;
    private int reservedFlag;
    private boolean resizable;
    private final int serviceCategory;
    private String serviceId;
    private String settingUrl;
    private int showTitle;
    private boolean showWhenLocked;
    private int size;
    private String skeletonDarkPicPath;
    private String skeletonPicPath;
    private boolean supportSuperChannel;
    private int type;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final CardConfigInfo fromProto(CardConfigInfoListProto.CardConfigInfoProto proto) {
            Intrinsics.checkNotNullParameter(proto, "proto");
            int i = proto.dragonFlyType;
            boolean z = proto.dragonFlySecure;
            String str = proto.dragonFlyService;
            String str2 = proto.skeletonPicPath;
            String str3 = proto.skeletonDarkPicPath;
            String str4 = proto.loadFailPicPath;
            String str5 = proto.loadFailDp;
            int i2 = proto.showTitle;
            String str6 = proto.miniAppIcon;
            boolean z2 = proto.isDarkStyle;
            boolean z3 = proto.showWhenLocked;
            String str7 = proto.instantCardUrl;
            boolean z4 = proto.supportSuperChannel;
            String str8 = proto.identification;
            CardConfigInfoListProto.CardMaintainProto cardMaintainProto = proto.cardMaintain;
            String str9 = proto.materialPreview;
            Intrinsics.checkNotNullExpressionValue(str9, "proto.materialPreview");
            String str10 = proto.distributeType;
            Intrinsics.checkNotNullExpressionValue(str10, "proto.distributeType");
            return new CardConfigInfo(proto.type, proto.groupId, proto.groupTitle, proto.groupIcon, proto.name, proto.desc, proto.preview, proto.size, proto.orderInGroup, proto.packageName, proto.componentName, proto.category, proto.resizable, getOperationIcon(proto.operatingIcon), proto.settingUrl, proto.displayArea, proto.minWidth, proto.minHeight, proto.loadingIcon, proto.loadingBgIcon, proto.reservedFlag, proto.defaultSubscribed, proto.groupOrder, proto.previewSw480, proto.serviceId, 0, 0L, null, i, z, str, str2, str3, str4, str5, i2, str6, z2, z3, str7, z4, str8, cardMaintainProto, str9, str10, null, proto.bizPkgName, proto.extras, 0, 8192, null);
        }

        public final int getOperationIcon(int i) {
            if (i == 1) {
                return 1;
            }
            if (i == 2) {
                return 2;
            }
            if (i != 3) {
                return i != 4 ? -1 : 4;
            }
            return 3;
        }

        public final int getSize(int i) {
            switch (i) {
                case 1:
                    return 1;
                case 2:
                    return 2;
                case 3:
                    return 3;
                case 4:
                    return 4;
                case 5:
                    return 5;
                case 6:
                    return 6;
                case 7:
                    return 7;
                case 8:
                    return 8;
                case 9:
                    return 9;
                case 10:
                    return 10;
                default:
                    return -1;
            }
        }

        public final CardCategory toCategory(int i) {
            if (i == 1) {
                return CardCategory.INSTANT;
            }
            if (i != 2) {
                return i != 100 ? CardCategory.UNKNOWN : CardCategory.SEEDLING;
            }
            return CardCategory.APP;
        }

        public final DecisionCardConfig toDecisionCardConfig(CardConfigInfo cardConfigInfo) {
            Intrinsics.checkNotNullParameter(cardConfigInfo, "<this>");
            String serviceId = cardConfigInfo.getServiceId();
            String str = serviceId == null ? "" : serviceId;
            int type = cardConfigInfo.getType();
            String name = cardConfigInfo.getName();
            String str2 = name == null ? "" : name;
            String desc = cardConfigInfo.getDesc();
            String str3 = desc == null ? "" : desc;
            int size = cardConfigInfo.getSize();
            String packageName = cardConfigInfo.getPackageName();
            String str4 = packageName == null ? "" : packageName;
            String componentName = cardConfigInfo.getComponentName();
            String str5 = componentName == null ? "" : componentName;
            int category = cardConfigInfo.getCategory();
            boolean supportSuperChannel = cardConfigInfo.getSupportSuperChannel();
            String instantCardUrl = cardConfigInfo.getInstantCardUrl();
            return new DecisionCardConfig(str, type, str2, str3, size, str4, str5, category, false, 0, 0, 0, 0, instantCardUrl == null ? "" : instantCardUrl, supportSuperChannel, 7936, null);
        }

        private Companion() {
        }
    }

    public CardConfigInfo(int i, int i2, String str, String str2, String str3, String str4, String str5, int i3, int i4, String str6, String str7, int i5, boolean z, int i6, String str8, int i7, int i8, int i9, String str9, String str10, int i10, int i11, int i12, String str11, String str12, int i13, Long l, String str13, int i14, boolean z2, String str14, String str15, String str16, String str17, String str18, int i15, String str19, boolean z3, boolean z4, String str20, boolean z5, String str21, CardConfigInfoListProto.CardMaintainProto cardMaintainProto, String materialPreview, String distributeType, CardMaintain cardMaintain, String str22, String str23) {
        Intrinsics.checkNotNullParameter(materialPreview, "materialPreview");
        Intrinsics.checkNotNullParameter(distributeType, "distributeType");
        this.type = i;
        this.groupId = i2;
        this.groupTitle = str;
        this.groupIcon = str2;
        this.name = str3;
        this.desc = str4;
        this.preview = str5;
        this.size = i3;
        this.orderInGroup = i4;
        this.packageName = str6;
        this.componentName = str7;
        this.category = i5;
        this.resizable = z;
        this.operatingIcon = i6;
        this.settingUrl = str8;
        this.displayArea = i7;
        this.minWidth = i8;
        this.minHeight = i9;
        this.loadingIcon = str9;
        this.loadingBgIcon = str10;
        this.reservedFlag = i10;
        this.defaultSubscribed = i11;
        this.groupOrder = i12;
        this.previewSw480 = str11;
        this.serviceId = str12;
        this.serviceCategory = i13;
        this.intentId = l;
        this.policy = str13;
        this.dragonFlyType = i14;
        this.dragonFlySecure = z2;
        this.dragonFlyService = str14;
        this.skeletonPicPath = str15;
        this.skeletonDarkPicPath = str16;
        this.loadFailPicPath = str17;
        this.loadFailDp = str18;
        this.showTitle = i15;
        this.miniAppIcon = str19;
        this.isDarkStyle = z3;
        this.showWhenLocked = z4;
        this.instantCardUrl = str20;
        this.supportSuperChannel = z5;
        this.identification = str21;
        this.cardMaintainProto = cardMaintainProto;
        this.materialPreview = materialPreview;
        this.distributeType = distributeType;
        this.cardMaintain = cardMaintain;
        this.bizPkgName = str22;
        this.extras = str23;
    }

    public final int component1() {
        return this.type;
    }

    public final String component10() {
        return this.packageName;
    }

    public final String component11() {
        return this.componentName;
    }

    public final int component12() {
        return this.category;
    }

    public final boolean component13() {
        return this.resizable;
    }

    public final int component14() {
        return this.operatingIcon;
    }

    public final String component15() {
        return this.settingUrl;
    }

    public final int component16() {
        return this.displayArea;
    }

    public final int component17() {
        return this.minWidth;
    }

    public final int component18() {
        return this.minHeight;
    }

    public final String component19() {
        return this.loadingIcon;
    }

    public final int component2() {
        return this.groupId;
    }

    public final String component20() {
        return this.loadingBgIcon;
    }

    public final int component21() {
        return this.reservedFlag;
    }

    public final int component22() {
        return this.defaultSubscribed;
    }

    public final int component23() {
        return this.groupOrder;
    }

    public final String component24() {
        return this.previewSw480;
    }

    public final String component25() {
        return this.serviceId;
    }

    public final int component26() {
        return this.serviceCategory;
    }

    public final Long component27() {
        return this.intentId;
    }

    public final String component28() {
        return this.policy;
    }

    public final int component29() {
        return this.dragonFlyType;
    }

    public final String component3() {
        return this.groupTitle;
    }

    public final boolean component30() {
        return this.dragonFlySecure;
    }

    public final String component31() {
        return this.dragonFlyService;
    }

    public final String component32() {
        return this.skeletonPicPath;
    }

    public final String component33() {
        return this.skeletonDarkPicPath;
    }

    public final String component34() {
        return this.loadFailPicPath;
    }

    public final String component35() {
        return this.loadFailDp;
    }

    public final int component36() {
        return this.showTitle;
    }

    public final String component37() {
        return this.miniAppIcon;
    }

    public final boolean component38() {
        return this.isDarkStyle;
    }

    public final boolean component39() {
        return this.showWhenLocked;
    }

    public final String component4() {
        return this.groupIcon;
    }

    public final String component40() {
        return this.instantCardUrl;
    }

    public final boolean component41() {
        return this.supportSuperChannel;
    }

    public final String component42() {
        return this.identification;
    }

    public final CardConfigInfoListProto.CardMaintainProto component43() {
        return this.cardMaintainProto;
    }

    public final String component44() {
        return this.materialPreview;
    }

    public final String component45() {
        return this.distributeType;
    }

    public final CardMaintain component46() {
        return this.cardMaintain;
    }

    public final String component47() {
        return this.bizPkgName;
    }

    public final String component48() {
        return this.extras;
    }

    public final String component5() {
        return this.name;
    }

    public final String component6() {
        return this.desc;
    }

    public final String component7() {
        return this.preview;
    }

    public final int component8() {
        return this.size;
    }

    public final int component9() {
        return this.orderInGroup;
    }

    public final CardConfigInfo copy(int i, int i2, String str, String str2, String str3, String str4, String str5, int i3, int i4, String str6, String str7, int i5, boolean z, int i6, String str8, int i7, int i8, int i9, String str9, String str10, int i10, int i11, int i12, String str11, String str12, int i13, Long l, String str13, int i14, boolean z2, String str14, String str15, String str16, String str17, String str18, int i15, String str19, boolean z3, boolean z4, String str20, boolean z5, String str21, CardConfigInfoListProto.CardMaintainProto cardMaintainProto, String materialPreview, String distributeType, CardMaintain cardMaintain, String str22, String str23) {
        Intrinsics.checkNotNullParameter(materialPreview, "materialPreview");
        Intrinsics.checkNotNullParameter(distributeType, "distributeType");
        return new CardConfigInfo(i, i2, str, str2, str3, str4, str5, i3, i4, str6, str7, i5, z, i6, str8, i7, i8, i9, str9, str10, i10, i11, i12, str11, str12, i13, l, str13, i14, z2, str14, str15, str16, str17, str18, i15, str19, z3, z4, str20, z5, str21, cardMaintainProto, materialPreview, distributeType, cardMaintain, str22, str23);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CardConfigInfo)) {
            return false;
        }
        CardConfigInfo cardConfigInfo = (CardConfigInfo) obj;
        return this.type == cardConfigInfo.type && this.groupId == cardConfigInfo.groupId && Intrinsics.areEqual(this.groupTitle, cardConfigInfo.groupTitle) && Intrinsics.areEqual(this.groupIcon, cardConfigInfo.groupIcon) && Intrinsics.areEqual(this.name, cardConfigInfo.name) && Intrinsics.areEqual(this.desc, cardConfigInfo.desc) && Intrinsics.areEqual(this.preview, cardConfigInfo.preview) && this.size == cardConfigInfo.size && this.orderInGroup == cardConfigInfo.orderInGroup && Intrinsics.areEqual(this.packageName, cardConfigInfo.packageName) && Intrinsics.areEqual(this.componentName, cardConfigInfo.componentName) && this.category == cardConfigInfo.category && this.resizable == cardConfigInfo.resizable && this.operatingIcon == cardConfigInfo.operatingIcon && Intrinsics.areEqual(this.settingUrl, cardConfigInfo.settingUrl) && this.displayArea == cardConfigInfo.displayArea && this.minWidth == cardConfigInfo.minWidth && this.minHeight == cardConfigInfo.minHeight && Intrinsics.areEqual(this.loadingIcon, cardConfigInfo.loadingIcon) && Intrinsics.areEqual(this.loadingBgIcon, cardConfigInfo.loadingBgIcon) && this.reservedFlag == cardConfigInfo.reservedFlag && this.defaultSubscribed == cardConfigInfo.defaultSubscribed && this.groupOrder == cardConfigInfo.groupOrder && Intrinsics.areEqual(this.previewSw480, cardConfigInfo.previewSw480) && Intrinsics.areEqual(this.serviceId, cardConfigInfo.serviceId) && this.serviceCategory == cardConfigInfo.serviceCategory && Intrinsics.areEqual(this.intentId, cardConfigInfo.intentId) && Intrinsics.areEqual(this.policy, cardConfigInfo.policy) && this.dragonFlyType == cardConfigInfo.dragonFlyType && this.dragonFlySecure == cardConfigInfo.dragonFlySecure && Intrinsics.areEqual(this.dragonFlyService, cardConfigInfo.dragonFlyService) && Intrinsics.areEqual(this.skeletonPicPath, cardConfigInfo.skeletonPicPath) && Intrinsics.areEqual(this.skeletonDarkPicPath, cardConfigInfo.skeletonDarkPicPath) && Intrinsics.areEqual(this.loadFailPicPath, cardConfigInfo.loadFailPicPath) && Intrinsics.areEqual(this.loadFailDp, cardConfigInfo.loadFailDp) && this.showTitle == cardConfigInfo.showTitle && Intrinsics.areEqual(this.miniAppIcon, cardConfigInfo.miniAppIcon) && this.isDarkStyle == cardConfigInfo.isDarkStyle && this.showWhenLocked == cardConfigInfo.showWhenLocked && Intrinsics.areEqual(this.instantCardUrl, cardConfigInfo.instantCardUrl) && this.supportSuperChannel == cardConfigInfo.supportSuperChannel && Intrinsics.areEqual(this.identification, cardConfigInfo.identification) && Intrinsics.areEqual(this.cardMaintainProto, cardConfigInfo.cardMaintainProto) && Intrinsics.areEqual(this.materialPreview, cardConfigInfo.materialPreview) && Intrinsics.areEqual(this.distributeType, cardConfigInfo.distributeType) && Intrinsics.areEqual(this.cardMaintain, cardConfigInfo.cardMaintain) && Intrinsics.areEqual(this.bizPkgName, cardConfigInfo.bizPkgName) && Intrinsics.areEqual(this.extras, cardConfigInfo.extras);
    }

    public final String getBizPkgName() {
        return this.bizPkgName;
    }

    public final CardMaintain getCardMaintain() {
        return this.cardMaintain;
    }

    public final CardConfigInfoListProto.CardMaintainProto getCardMaintainProto() {
        return this.cardMaintainProto;
    }

    public final int getCategory() {
        return this.category;
    }

    public final String getComponentName() {
        return this.componentName;
    }

    public final int getDefaultSubscribed() {
        return this.defaultSubscribed;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final int getDisplayArea() {
        return this.displayArea;
    }

    public final String getDistributeType() {
        return this.distributeType;
    }

    public final boolean getDragonFlySecure() {
        return this.dragonFlySecure;
    }

    public final String getDragonFlyService() {
        return this.dragonFlyService;
    }

    public final int getDragonFlyType() {
        return this.dragonFlyType;
    }

    public final String getExtras() {
        return this.extras;
    }

    public final String getGroupIcon() {
        return this.groupIcon;
    }

    public final int getGroupId() {
        return this.groupId;
    }

    public final int getGroupOrder() {
        return this.groupOrder;
    }

    public final String getGroupTitle() {
        return this.groupTitle;
    }

    public final String getIdentification() {
        return this.identification;
    }

    public final String getInstantCardUrl() {
        return this.instantCardUrl;
    }

    public final Long getIntentId() {
        return this.intentId;
    }

    public final String getLoadFailDp() {
        return this.loadFailDp;
    }

    public final String getLoadFailPicPath() {
        return this.loadFailPicPath;
    }

    public final String getLoadingBgIcon() {
        return this.loadingBgIcon;
    }

    public final String getLoadingIcon() {
        return this.loadingIcon;
    }

    public final String getMaterialPreview() {
        return this.materialPreview;
    }

    public final int getMinHeight() {
        return this.minHeight;
    }

    public final int getMinWidth() {
        return this.minWidth;
    }

    public final String getMiniAppIcon() {
        return this.miniAppIcon;
    }

    public final String getName() {
        return this.name;
    }

    public final int getOperatingIcon() {
        return this.operatingIcon;
    }

    public final int getOrderInGroup() {
        return this.orderInGroup;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final String getPolicy() {
        return this.policy;
    }

    public final String getPreview() {
        return this.preview;
    }

    public final String getPreviewSw480() {
        return this.previewSw480;
    }

    public final int getReservedFlag() {
        return this.reservedFlag;
    }

    public final boolean getResizable() {
        return this.resizable;
    }

    public final int getServiceCategory() {
        return this.serviceCategory;
    }

    public final String getServiceId() {
        return this.serviceId;
    }

    public final String getSettingUrl() {
        return this.settingUrl;
    }

    public final int getShowTitle() {
        return this.showTitle;
    }

    public final boolean getShowWhenLocked() {
        return this.showWhenLocked;
    }

    public final int getSize() {
        return this.size;
    }

    public final String getSkeletonDarkPicPath() {
        return this.skeletonDarkPicPath;
    }

    public final String getSkeletonPicPath() {
        return this.skeletonPicPath;
    }

    public final boolean getSupportSuperChannel() {
        return this.supportSuperChannel;
    }

    public final int getType() {
        return this.type;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v21, types: [int] */
    /* JADX WARN: Type inference failed for: r0v46, types: [int] */
    /* JADX WARN: Type inference failed for: r0v61, types: [int] */
    /* JADX WARN: Type inference failed for: r0v63, types: [int] */
    /* JADX WARN: Type inference failed for: r0v67, types: [int] */
    /* JADX WARN: Type inference failed for: r2v105 */
    /* JADX WARN: Type inference failed for: r2v106 */
    /* JADX WARN: Type inference failed for: r2v113 */
    /* JADX WARN: Type inference failed for: r2v121 */
    /* JADX WARN: Type inference failed for: r2v129 */
    /* JADX WARN: Type inference failed for: r2v130 */
    /* JADX WARN: Type inference failed for: r2v131 */
    /* JADX WARN: Type inference failed for: r2v132 */
    /* JADX WARN: Type inference failed for: r2v26, types: [int] */
    /* JADX WARN: Type inference failed for: r2v58, types: [int] */
    /* JADX WARN: Type inference failed for: r2v79, types: [int] */
    /* JADX WARN: Type inference failed for: r2v81, types: [int] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [int] */
    /* JADX WARN: Type inference failed for: r4v2 */
    public int hashCode() {
        int iC = a.c(this.groupId, Integer.hashCode(this.type) * 31, 31);
        String str = this.groupTitle;
        int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.groupIcon;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.name;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.desc;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.preview;
        int iC2 = a.c(this.orderInGroup, a.c(this.size, (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31, 31), 31);
        String str6 = this.packageName;
        int iHashCode5 = (iC2 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.componentName;
        int iC3 = a.c(this.category, (iHashCode5 + (str7 == null ? 0 : str7.hashCode())) * 31, 31);
        boolean z = this.resizable;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        int iC4 = a.c(this.operatingIcon, (iC3 + r2) * 31, 31);
        String str8 = this.settingUrl;
        int iC5 = a.c(this.minHeight, a.c(this.minWidth, a.c(this.displayArea, (iC4 + (str8 == null ? 0 : str8.hashCode())) * 31, 31), 31), 31);
        String str9 = this.loadingIcon;
        int iHashCode6 = (iC5 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.loadingBgIcon;
        int iC6 = a.c(this.groupOrder, a.c(this.defaultSubscribed, a.c(this.reservedFlag, (iHashCode6 + (str10 == null ? 0 : str10.hashCode())) * 31, 31), 31), 31);
        String str11 = this.previewSw480;
        int iHashCode7 = (iC6 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.serviceId;
        int iC7 = a.c(this.serviceCategory, (iHashCode7 + (str12 == null ? 0 : str12.hashCode())) * 31, 31);
        Long l = this.intentId;
        int iHashCode8 = (iC7 + (l == null ? 0 : l.hashCode())) * 31;
        String str13 = this.policy;
        int iC8 = a.c(this.dragonFlyType, (iHashCode8 + (str13 == null ? 0 : str13.hashCode())) * 31, 31);
        boolean z2 = this.dragonFlySecure;
        ?? r3 = z2;
        if (z2) {
            r3 = 1;
        }
        int i = (iC8 + r3) * 31;
        String str14 = this.dragonFlyService;
        int iHashCode9 = (i + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.skeletonPicPath;
        int iHashCode10 = (iHashCode9 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.skeletonDarkPicPath;
        int iHashCode11 = (iHashCode10 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.loadFailPicPath;
        int iHashCode12 = (iHashCode11 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.loadFailDp;
        int iC9 = a.c(this.showTitle, (iHashCode12 + (str18 == null ? 0 : str18.hashCode())) * 31, 31);
        String str19 = this.miniAppIcon;
        int iHashCode13 = (iC9 + (str19 == null ? 0 : str19.hashCode())) * 31;
        boolean z3 = this.isDarkStyle;
        ?? r4 = z3;
        if (z3) {
            r4 = 1;
        }
        int i2 = (iHashCode13 + r4) * 31;
        boolean z4 = this.showWhenLocked;
        ?? r5 = z4;
        if (z4) {
            r5 = 1;
        }
        int i3 = (i2 + r5) * 31;
        String str20 = this.instantCardUrl;
        int iHashCode14 = (i3 + (str20 == null ? 0 : str20.hashCode())) * 31;
        boolean z5 = this.supportSuperChannel;
        int i4 = (iHashCode14 + (z5 ? 1 : z5)) * 31;
        String str21 = this.identification;
        int iHashCode15 = (i4 + (str21 == null ? 0 : str21.hashCode())) * 31;
        CardConfigInfoListProto.CardMaintainProto cardMaintainProto = this.cardMaintainProto;
        int iB = AbstractC0517rj.b(AbstractC0517rj.b((iHashCode15 + (cardMaintainProto == null ? 0 : cardMaintainProto.hashCode())) * 31, 31, this.materialPreview), 31, this.distributeType);
        CardMaintain cardMaintain = this.cardMaintain;
        int iHashCode16 = (iB + (cardMaintain == null ? 0 : cardMaintain.hashCode())) * 31;
        String str22 = this.bizPkgName;
        int iHashCode17 = (iHashCode16 + (str22 == null ? 0 : str22.hashCode())) * 31;
        String str23 = this.extras;
        return iHashCode17 + (str23 != null ? str23.hashCode() : 0);
    }

    public final boolean isDarkStyle() {
        return this.isDarkStyle;
    }

    public final void setBizPkgName(String str) {
        this.bizPkgName = str;
    }

    public final void setCardMaintain(CardMaintain cardMaintain) {
        this.cardMaintain = cardMaintain;
    }

    public final void setCardMaintainProto(CardConfigInfoListProto.CardMaintainProto cardMaintainProto) {
        this.cardMaintainProto = cardMaintainProto;
    }

    public final void setCategory(int i) {
        this.category = i;
    }

    public final void setComponentName(String str) {
        this.componentName = str;
    }

    public final void setDarkStyle(boolean z) {
        this.isDarkStyle = z;
    }

    public final void setDefaultSubscribed(int i) {
        this.defaultSubscribed = i;
    }

    public final void setDesc(String str) {
        this.desc = str;
    }

    public final void setDisplayArea(int i) {
        this.displayArea = i;
    }

    public final void setDistributeType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.distributeType = str;
    }

    public final void setDragonFlySecure(boolean z) {
        this.dragonFlySecure = z;
    }

    public final void setDragonFlyService(String str) {
        this.dragonFlyService = str;
    }

    public final void setDragonFlyType(int i) {
        this.dragonFlyType = i;
    }

    public final void setExtras(String str) {
        this.extras = str;
    }

    public final void setGroupIcon(String str) {
        this.groupIcon = str;
    }

    public final void setGroupId(int i) {
        this.groupId = i;
    }

    public final void setGroupOrder(int i) {
        this.groupOrder = i;
    }

    public final void setGroupTitle(String str) {
        this.groupTitle = str;
    }

    public final void setIdentification(String str) {
        this.identification = str;
    }

    public final void setInstantCardUrl(String str) {
        this.instantCardUrl = str;
    }

    public final void setLoadFailDp(String str) {
        this.loadFailDp = str;
    }

    public final void setLoadFailPicPath(String str) {
        this.loadFailPicPath = str;
    }

    public final void setLoadingBgIcon(String str) {
        this.loadingBgIcon = str;
    }

    public final void setLoadingIcon(String str) {
        this.loadingIcon = str;
    }

    public final void setMaterialPreview(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.materialPreview = str;
    }

    public final void setMinHeight(int i) {
        this.minHeight = i;
    }

    public final void setMinWidth(int i) {
        this.minWidth = i;
    }

    public final void setMiniAppIcon(String str) {
        this.miniAppIcon = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setOperatingIcon(int i) {
        this.operatingIcon = i;
    }

    public final void setOrderInGroup(int i) {
        this.orderInGroup = i;
    }

    public final void setPackageName(String str) {
        this.packageName = str;
    }

    public final void setPreview(String str) {
        this.preview = str;
    }

    public final void setPreviewSw480(String str) {
        this.previewSw480 = str;
    }

    public final void setReservedFlag(int i) {
        this.reservedFlag = i;
    }

    public final void setResizable(boolean z) {
        this.resizable = z;
    }

    public final void setServiceId(String str) {
        this.serviceId = str;
    }

    public final void setSettingUrl(String str) {
        this.settingUrl = str;
    }

    public final void setShowTitle(int i) {
        this.showTitle = i;
    }

    public final void setShowWhenLocked(boolean z) {
        this.showWhenLocked = z;
    }

    public final void setSize(int i) {
        this.size = i;
    }

    public final void setSkeletonDarkPicPath(String str) {
        this.skeletonDarkPicPath = str;
    }

    public final void setSkeletonPicPath(String str) {
        this.skeletonPicPath = str;
    }

    public final void setSupportSuperChannel(boolean z) {
        this.supportSuperChannel = z;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public final String toSimpleCardConfig() {
        String str = this.serviceId;
        int i = this.type;
        String str2 = this.name;
        int i2 = this.size;
        String str3 = this.packageName;
        String str4 = this.componentName;
        int i3 = this.category;
        boolean z = this.supportSuperChannel;
        StringBuilder sbL = a.l(i, "CardConfigInfo(serviceId=", str, ", type=", ", name=");
        a.y(sbL, str2, ", size=", i2, ", packageName=");
        a.z(sbL, str3, ", componentName=", str4, ", category=");
        sbL.append(i3);
        sbL.append(", supportSuperChannel=");
        sbL.append(z);
        sbL.append(")");
        return sbL.toString();
    }

    public String toString() {
        int i = this.type;
        int i2 = this.groupId;
        String str = this.groupTitle;
        String str2 = this.groupIcon;
        String str3 = this.name;
        String str4 = this.desc;
        String str5 = this.preview;
        int i3 = this.size;
        int i4 = this.orderInGroup;
        String str6 = this.packageName;
        String str7 = this.componentName;
        int i5 = this.category;
        boolean z = this.resizable;
        int i6 = this.operatingIcon;
        String str8 = this.settingUrl;
        int i7 = this.displayArea;
        int i8 = this.minWidth;
        int i9 = this.minHeight;
        String str9 = this.loadingIcon;
        String str10 = this.loadingBgIcon;
        int i10 = this.reservedFlag;
        int i11 = this.defaultSubscribed;
        int i12 = this.groupOrder;
        String str11 = this.previewSw480;
        String str12 = this.serviceId;
        int i13 = this.serviceCategory;
        Long l = this.intentId;
        String str13 = this.policy;
        int i14 = this.dragonFlyType;
        boolean z2 = this.dragonFlySecure;
        String str14 = this.dragonFlyService;
        String str15 = this.skeletonPicPath;
        String str16 = this.skeletonDarkPicPath;
        String str17 = this.loadFailPicPath;
        String str18 = this.loadFailDp;
        int i15 = this.showTitle;
        String str19 = this.miniAppIcon;
        boolean z3 = this.isDarkStyle;
        boolean z4 = this.showWhenLocked;
        String str20 = this.instantCardUrl;
        boolean z5 = this.supportSuperChannel;
        String str21 = this.identification;
        CardConfigInfoListProto.CardMaintainProto cardMaintainProto = this.cardMaintainProto;
        String str22 = this.materialPreview;
        String str23 = this.distributeType;
        CardMaintain cardMaintain = this.cardMaintain;
        String str24 = this.bizPkgName;
        String str25 = this.extras;
        StringBuilder sbN = a.n("CardConfigInfo(type=", i, i2, ", groupId=", ", groupTitle=");
        a.z(sbN, str, ", groupIcon=", str2, ", name=");
        a.z(sbN, str3, ", desc=", str4, ", preview=");
        a.y(sbN, str5, ", size=", i3, ", orderInGroup=");
        sbN.append(i4);
        sbN.append(", packageName=");
        sbN.append(str6);
        sbN.append(", componentName=");
        a.y(sbN, str7, ", category=", i5, ", resizable=");
        sbN.append(z);
        sbN.append(", operatingIcon=");
        sbN.append(i6);
        sbN.append(", settingUrl=");
        a.y(sbN, str8, ", displayArea=", i7, ", minWidth=");
        a.x(sbN, i8, ", minHeight=", i9, ", loadingIcon=");
        a.z(sbN, str9, ", loadingBgIcon=", str10, ", reservedFlag=");
        a.x(sbN, i10, ", defaultSubscribed=", i11, ", groupOrder=");
        sbN.append(i12);
        sbN.append(", previewSw480=");
        sbN.append(str11);
        sbN.append(", serviceId=");
        a.y(sbN, str12, ", serviceCategory=", i13, ", intentId=");
        sbN.append(l);
        sbN.append(", policy=");
        sbN.append(str13);
        sbN.append(", dragonFlyType=");
        sbN.append(i14);
        sbN.append(", dragonFlySecure=");
        sbN.append(z2);
        sbN.append(", dragonFlyService=");
        a.z(sbN, str14, ", skeletonPicPath=", str15, ", skeletonDarkPicPath=");
        a.z(sbN, str16, ", loadFailPicPath=", str17, ", loadFailDp=");
        a.y(sbN, str18, ", showTitle=", i15, ", miniAppIcon=");
        sbN.append(str19);
        sbN.append(", isDarkStyle=");
        sbN.append(z3);
        sbN.append(", showWhenLocked=");
        sbN.append(z4);
        sbN.append(", instantCardUrl=");
        sbN.append(str20);
        sbN.append(", supportSuperChannel=");
        sbN.append(z5);
        sbN.append(", identification=");
        sbN.append(str21);
        sbN.append(", cardMaintainProto=");
        sbN.append(cardMaintainProto);
        sbN.append(", materialPreview=");
        sbN.append(str22);
        sbN.append(", distributeType=");
        sbN.append(str23);
        sbN.append(", cardMaintain=");
        sbN.append(cardMaintain);
        sbN.append(", bizPkgName=");
        sbN.append(str24);
        sbN.append(", extras=");
        sbN.append(str25);
        sbN.append(")");
        return sbN.toString();
    }

    public /* synthetic */ CardConfigInfo(int i, int i2, String str, String str2, String str3, String str4, String str5, int i3, int i4, String str6, String str7, int i5, boolean z, int i6, String str8, int i7, int i8, int i9, String str9, String str10, int i10, int i11, int i12, String str11, String str12, int i13, Long l, String str13, int i14, boolean z2, String str14, String str15, String str16, String str17, String str18, int i15, String str19, boolean z3, boolean z4, String str20, boolean z5, String str21, CardConfigInfoListProto.CardMaintainProto cardMaintainProto, String str22, String str23, CardMaintain cardMaintain, String str24, String str25, int i16, int i17, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, str, str2, str3, str4, str5, i3, i4, str6, str7, i5, z, i6, str8, i7, i8, i9, str9, str10, i10, i11, i12, str11, str12, i13, l, str13, i14, z2, str14, str15, str16, str17, str18, i15, str19, z3, z4, str20, (i17 & 256) != 0 ? false : z5, (i17 & 512) != 0 ? null : str21, cardMaintainProto, (i17 & 2048) != 0 ? "" : str22, (i17 & 4096) != 0 ? "" : str23, (i17 & 8192) != 0 ? null : cardMaintain, (i17 & 16384) != 0 ? null : str24, (i17 & 32768) != 0 ? null : str25);
    }

    public /* synthetic */ CardConfigInfo(int i, int i2, String str, String str2, String str3, String str4, String str5, int i3, int i4, String str6, String str7, int i5, boolean z, int i6, String str8, int i7, int i8, int i9, String str9, String str10, int i10, int i11, int i12, String str11, String str12, int i13, Long l, String str13, int i14, boolean z2, String str14, String str15, String str16, String str17, String str18, int i15, String str19, boolean z3, boolean z4, int i16, int i17, DefaultConstructorMarker defaultConstructorMarker) {
        this((i16 & 1) != 0 ? 0 : i, (i16 & 2) != 0 ? 0 : i2, (i16 & 4) != 0 ? "" : str, (i16 & 8) != 0 ? "" : str2, (i16 & 16) != 0 ? "" : str3, (i16 & 32) != 0 ? "" : str4, (i16 & 64) != 0 ? "" : str5, (i16 & 128) != 0 ? 0 : i3, (i16 & 256) != 0 ? 0 : i4, (i16 & 512) != 0 ? "" : str6, (i16 & 1024) != 0 ? "" : str7, (i16 & 2048) != 0 ? 0 : i5, (i16 & 4096) != 0 ? false : z, (i16 & 8192) != 0 ? 0 : i6, (i16 & 16384) != 0 ? "" : str8, (i16 & 32768) != 0 ? 0 : i7, (i16 & 65536) != 0 ? 0 : i8, (i16 & 131072) != 0 ? 0 : i9, (i16 & 262144) != 0 ? "" : str9, (i16 & 524288) != 0 ? "" : str10, (i16 & 1048576) != 0 ? 0 : i10, (i16 & 2097152) != 0 ? 0 : i11, (i16 & 4194304) != 0 ? 0 : i12, (i16 & 8388608) != 0 ? "" : str11, (i16 & 16777216) != 0 ? "" : str12, (i16 & 33554432) != 0 ? 0 : i13, (i16 & 67108864) != 0 ? null : l, (i16 & 134217728) == 0 ? str13 : null, (i16 & 268435456) != 0 ? 0 : i14, (i16 & 536870912) != 0 ? false : z2, (i16 & 1073741824) != 0 ? "" : str14, (i16 & Integer.MIN_VALUE) != 0 ? "" : str15, (i17 & 1) != 0 ? "" : str16, (i17 & 2) != 0 ? "" : str17, (i17 & 4) != 0 ? "" : str18, (i17 & 8) != 0 ? 0 : i15, (i17 & 16) == 0 ? str19 : "", (i17 & 32) != 0 ? false : z3, (i17 & 64) != 0 ? false : z4);
    }

    public CardConfigInfo(int i, int i2, String str, String str2, String str3, String str4, String str5, int i3, int i4, String str6, String str7, int i5, boolean z, int i6, String str8, int i7, int i8, int i9, String str9, String str10, int i10, int i11, int i12, String str11, String str12, int i13, Long l, String str13, int i14, boolean z2, String str14, String str15, String str16, String str17, String str18, int i15, String str19, boolean z3, boolean z4) {
        this(i, i2, str, str2, str3, str4, str5, i3, i4, str6, str7, i5, z, i6, str8, i7, i8, i9, str9, str10, i10, i11, i12, str11, str12, i13, l, str13, i14, z2, str14, str15, str16, str17, str18, i15, str19, z3, z4, "", false, "", null, "", "", null, null, null, 0, 57344, null);
    }
}
