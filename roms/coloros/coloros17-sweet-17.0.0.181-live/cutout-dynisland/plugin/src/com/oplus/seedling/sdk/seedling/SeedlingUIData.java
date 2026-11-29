package com.oplus.seedling.sdk.seedling;

import android.graphics.Bitmap;
import android.util.ArrayMap;
import com.heytap.log.a;
import com.squareup.moshi.Json;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import pantanal.foundation.utils.RequiresVersionSdk;
import pantanal.foundation.utils.VersionSdk;

/* JADX INFO: loaded from: classes.dex */
public final class SeedlingUIData {
    public static final Companion Companion = new Companion(null);
    public static final String KEY_TRACK_ID = "milestoneMark";
    public static final int REMIND_LEVEL_NORMAL = 0;
    public static final int REMIND_LEVEL_STRONG_ALWAYS = 13;
    public static final int REMIND_LEVEL_STRONG_LONG = 12;
    public static final int REMIND_LEVEL_STRONG_SHORT = 11;
    public static final int TYPE_REMOVE = 1;
    private Integer cancelPanelActionConfig;

    @RequiresVersionSdk(version = VersionSdk.SDK_1_2_42)
    private String category;

    @RequiresVersionSdk(version = VersionSdk.SDK_1_2_0)
    private Integer controlAction;

    @RequiresVersionSdk(version = VersionSdk.SDK_1_2_30)
    private byte[] data;
    private String dataSourcePkgName;
    private final String des;

    @RequiresVersionSdk(version = VersionSdk.SDK_1_2_10)
    private Map<String, ? extends Object> extensibleActionMap;
    private ArrayMap<String, Object> extraData;

    @RequiresVersionSdk(version = VersionSdk.SDK_1_2_0)
    private Long focusTimestamp;
    private final Bitmap icon;
    private final int importance;
    private Map<String, ? extends Object> interactionData;
    private final boolean isMilestone;
    private Boolean isRequestShowPanel;
    private Map<Integer, Boolean> lockScreenShowHostMap;
    private List<Integer> notificationIdList;
    private Map<Integer, Integer> panelActionConfigMap;

    @RequiresVersionSdk(version = VersionSdk.SDK_1_2_42)
    private Map<String, EngineRawData> rawDataMap;

    @RequiresVersionSdk(version = VersionSdk.SDK_1_2_0)
    private int remindLevel;
    private RemoteViewUIData remoteViewUIData;
    private boolean requestHideStatusBar;

    @RequiresVersionSdk(version = VersionSdk.SDK_1_2_42)
    private EngineTreeNodeData rootNode;

    @RequiresVersionSdk(version = VersionSdk.SDK_1_2_0)
    private boolean shouldFocus;
    private final boolean shouldShow;
    private Map<Integer, Boolean> showHostMap;
    private final String title;
    private String voiceContent;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public SeedlingUIData(@Json(name = "icon") Bitmap bitmap, @Json(name = "title") String str, @Json(name = "des") String str2, @Json(name = "isMilestone") boolean z, @Json(name = "importance") int i, @Json(name = "shouldShow") boolean z2, @Json(name = "isRequestShowPanel") Boolean bool, @Json(name = "interactionData") Map<String, ? extends Object> map, @Json(name = "voiceContent") String str3, @Json(name = "extraData") ArrayMap<String, Object> arrayMap, @Json(name = "notificationIdList") List<Integer> list, @Json(name = "showHostMap") Map<Integer, Boolean> map2, @Json(name = "dataSourcePkgName") String str4, @Json(name = "requestHideStatusBar") boolean z3, @Json(name = "lockScreenShowHostMap") Map<Integer, Boolean> map3, @Json(name = "cancelPanelActionConfig") Integer num, @Json(name = "panelActionConfigMap") Map<Integer, Integer> map4, @Json(name = "controlAction") Integer num2, @Json(name = "remindLevel") int i2, @Json(name = "shouldFocus") boolean z4, @Json(name = "focusTimestamp") Long l, @Json(name = "extensibleActionMap") Map<String, ? extends Object> map5, @Json(name = "data") byte[] bArr, String str5, EngineTreeNodeData engineTreeNodeData, Map<String, EngineRawData> rawDataMap, RemoteViewUIData remoteViewUIData) {
        Intrinsics.checkNotNullParameter(rawDataMap, "rawDataMap");
        this.icon = bitmap;
        this.title = str;
        this.des = str2;
        this.isMilestone = z;
        this.importance = i;
        this.shouldShow = z2;
        this.isRequestShowPanel = bool;
        this.interactionData = map;
        this.voiceContent = str3;
        this.extraData = arrayMap;
        this.notificationIdList = list;
        this.showHostMap = map2;
        this.dataSourcePkgName = str4;
        this.requestHideStatusBar = z3;
        this.lockScreenShowHostMap = map3;
        this.cancelPanelActionConfig = num;
        this.panelActionConfigMap = map4;
        this.controlAction = num2;
        this.remindLevel = i2;
        this.shouldFocus = z4;
        this.focusTimestamp = l;
        this.extensibleActionMap = map5;
        this.data = bArr;
        this.category = str5;
        this.rootNode = engineTreeNodeData;
        this.rawDataMap = rawDataMap;
        this.remoteViewUIData = remoteViewUIData;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SeedlingUIData copy$default(SeedlingUIData seedlingUIData, Bitmap bitmap, String str, String str2, boolean z, int i, boolean z2, Boolean bool, Map map, String str3, ArrayMap arrayMap, List list, Map map2, String str4, boolean z3, Map map3, Integer num, Map map4, Integer num2, int i2, boolean z4, Long l, Map map5, byte[] bArr, String str5, EngineTreeNodeData engineTreeNodeData, Map map6, RemoteViewUIData remoteViewUIData, int i3, Object obj) {
        RemoteViewUIData remoteViewUIData2;
        Map map7;
        Bitmap bitmap2 = (i3 & 1) != 0 ? seedlingUIData.icon : bitmap;
        String str6 = (i3 & 2) != 0 ? seedlingUIData.title : str;
        String str7 = (i3 & 4) != 0 ? seedlingUIData.des : str2;
        boolean z5 = (i3 & 8) != 0 ? seedlingUIData.isMilestone : z;
        int i4 = (i3 & 16) != 0 ? seedlingUIData.importance : i;
        boolean z6 = (i3 & 32) != 0 ? seedlingUIData.shouldShow : z2;
        Boolean bool2 = (i3 & 64) != 0 ? seedlingUIData.isRequestShowPanel : bool;
        Map map8 = (i3 & 128) != 0 ? seedlingUIData.interactionData : map;
        String str8 = (i3 & 256) != 0 ? seedlingUIData.voiceContent : str3;
        ArrayMap arrayMap2 = (i3 & 512) != 0 ? seedlingUIData.extraData : arrayMap;
        List list2 = (i3 & 1024) != 0 ? seedlingUIData.notificationIdList : list;
        Map map9 = (i3 & 2048) != 0 ? seedlingUIData.showHostMap : map2;
        String str9 = (i3 & 4096) != 0 ? seedlingUIData.dataSourcePkgName : str4;
        boolean z7 = (i3 & 8192) != 0 ? seedlingUIData.requestHideStatusBar : z3;
        Bitmap bitmap3 = bitmap2;
        Map map10 = (i3 & 16384) != 0 ? seedlingUIData.lockScreenShowHostMap : map3;
        Integer num3 = (i3 & 32768) != 0 ? seedlingUIData.cancelPanelActionConfig : num;
        Map map11 = (i3 & 65536) != 0 ? seedlingUIData.panelActionConfigMap : map4;
        Integer num4 = (i3 & 131072) != 0 ? seedlingUIData.controlAction : num2;
        int i5 = (i3 & 262144) != 0 ? seedlingUIData.remindLevel : i2;
        boolean z8 = (i3 & 524288) != 0 ? seedlingUIData.shouldFocus : z4;
        Long l2 = (i3 & 1048576) != 0 ? seedlingUIData.focusTimestamp : l;
        Map map12 = (i3 & 2097152) != 0 ? seedlingUIData.extensibleActionMap : map5;
        byte[] bArr2 = (i3 & 4194304) != 0 ? seedlingUIData.data : bArr;
        String str10 = (i3 & 8388608) != 0 ? seedlingUIData.category : str5;
        EngineTreeNodeData engineTreeNodeData2 = (i3 & 16777216) != 0 ? seedlingUIData.rootNode : engineTreeNodeData;
        Map map13 = (i3 & 33554432) != 0 ? seedlingUIData.rawDataMap : map6;
        if ((i3 & 67108864) != 0) {
            map7 = map13;
            remoteViewUIData2 = seedlingUIData.remoteViewUIData;
        } else {
            remoteViewUIData2 = remoteViewUIData;
            map7 = map13;
        }
        return seedlingUIData.copy(bitmap3, str6, str7, z5, i4, z6, bool2, map8, str8, arrayMap2, list2, map9, str9, z7, map10, num3, map11, num4, i5, z8, l2, map12, bArr2, str10, engineTreeNodeData2, map7, remoteViewUIData2);
    }

    public static /* synthetic */ void getCancelPanelActionConfig$annotations() {
    }

    public static /* synthetic */ void getImportance$annotations() {
    }

    public final Bitmap component1() {
        return this.icon;
    }

    public final ArrayMap<String, Object> component10() {
        return this.extraData;
    }

    public final List<Integer> component11() {
        return this.notificationIdList;
    }

    public final Map<Integer, Boolean> component12() {
        return this.showHostMap;
    }

    public final String component13() {
        return this.dataSourcePkgName;
    }

    public final boolean component14() {
        return this.requestHideStatusBar;
    }

    public final Map<Integer, Boolean> component15() {
        return this.lockScreenShowHostMap;
    }

    public final Integer component16() {
        return this.cancelPanelActionConfig;
    }

    public final Map<Integer, Integer> component17() {
        return this.panelActionConfigMap;
    }

    public final Integer component18() {
        return this.controlAction;
    }

    public final int component19() {
        return this.remindLevel;
    }

    public final String component2() {
        return this.title;
    }

    public final boolean component20() {
        return this.shouldFocus;
    }

    public final Long component21() {
        return this.focusTimestamp;
    }

    public final Map<String, Object> component22() {
        return this.extensibleActionMap;
    }

    public final byte[] component23() {
        return this.data;
    }

    public final String component24() {
        return this.category;
    }

    public final EngineTreeNodeData component25() {
        return this.rootNode;
    }

    public final Map<String, EngineRawData> component26() {
        return this.rawDataMap;
    }

    public final RemoteViewUIData component27() {
        return this.remoteViewUIData;
    }

    public final String component3() {
        return this.des;
    }

    public final boolean component4() {
        return this.isMilestone;
    }

    public final int component5() {
        return this.importance;
    }

    public final boolean component6() {
        return this.shouldShow;
    }

    public final Boolean component7() {
        return this.isRequestShowPanel;
    }

    public final Map<String, Object> component8() {
        return this.interactionData;
    }

    public final String component9() {
        return this.voiceContent;
    }

    public final SeedlingUIData copy(@Json(name = "icon") Bitmap bitmap, @Json(name = "title") String str, @Json(name = "des") String str2, @Json(name = "isMilestone") boolean z, @Json(name = "importance") int i, @Json(name = "shouldShow") boolean z2, @Json(name = "isRequestShowPanel") Boolean bool, @Json(name = "interactionData") Map<String, ? extends Object> map, @Json(name = "voiceContent") String str3, @Json(name = "extraData") ArrayMap<String, Object> arrayMap, @Json(name = "notificationIdList") List<Integer> list, @Json(name = "showHostMap") Map<Integer, Boolean> map2, @Json(name = "dataSourcePkgName") String str4, @Json(name = "requestHideStatusBar") boolean z3, @Json(name = "lockScreenShowHostMap") Map<Integer, Boolean> map3, @Json(name = "cancelPanelActionConfig") Integer num, @Json(name = "panelActionConfigMap") Map<Integer, Integer> map4, @Json(name = "controlAction") Integer num2, @Json(name = "remindLevel") int i2, @Json(name = "shouldFocus") boolean z4, @Json(name = "focusTimestamp") Long l, @Json(name = "extensibleActionMap") Map<String, ? extends Object> map5, @Json(name = "data") byte[] bArr, String str5, EngineTreeNodeData engineTreeNodeData, Map<String, EngineRawData> rawDataMap, RemoteViewUIData remoteViewUIData) {
        Intrinsics.checkNotNullParameter(rawDataMap, "rawDataMap");
        return new SeedlingUIData(bitmap, str, str2, z, i, z2, bool, map, str3, arrayMap, list, map2, str4, z3, map3, num, map4, num2, i2, z4, l, map5, bArr, str5, engineTreeNodeData, rawDataMap, remoteViewUIData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(SeedlingUIData.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.seedling.sdk.seedling.SeedlingUIData");
        SeedlingUIData seedlingUIData = (SeedlingUIData) obj;
        if (!Intrinsics.areEqual(this.icon, seedlingUIData.icon) || !Intrinsics.areEqual(this.title, seedlingUIData.title) || !Intrinsics.areEqual(this.des, seedlingUIData.des) || this.isMilestone != seedlingUIData.isMilestone || this.importance != seedlingUIData.importance || this.shouldShow != seedlingUIData.shouldShow || !Intrinsics.areEqual(this.isRequestShowPanel, seedlingUIData.isRequestShowPanel) || !Intrinsics.areEqual(this.interactionData, seedlingUIData.interactionData) || !Intrinsics.areEqual(this.voiceContent, seedlingUIData.voiceContent) || !Intrinsics.areEqual(this.extraData, seedlingUIData.extraData) || !Intrinsics.areEqual(this.notificationIdList, seedlingUIData.notificationIdList) || !Intrinsics.areEqual(this.showHostMap, seedlingUIData.showHostMap) || !Intrinsics.areEqual(this.dataSourcePkgName, seedlingUIData.dataSourcePkgName) || this.requestHideStatusBar != seedlingUIData.requestHideStatusBar || !Intrinsics.areEqual(this.lockScreenShowHostMap, seedlingUIData.lockScreenShowHostMap) || !Intrinsics.areEqual(this.cancelPanelActionConfig, seedlingUIData.cancelPanelActionConfig) || !Intrinsics.areEqual(this.panelActionConfigMap, seedlingUIData.panelActionConfigMap) || !Intrinsics.areEqual(this.controlAction, seedlingUIData.controlAction) || this.remindLevel != seedlingUIData.remindLevel || this.shouldFocus != seedlingUIData.shouldFocus || !Intrinsics.areEqual(this.focusTimestamp, seedlingUIData.focusTimestamp) || !Intrinsics.areEqual(this.extensibleActionMap, seedlingUIData.extensibleActionMap)) {
            return false;
        }
        byte[] bArr = this.data;
        if (bArr != null) {
            byte[] bArr2 = seedlingUIData.data;
            if (bArr2 == null || !Arrays.equals(bArr, bArr2)) {
                return false;
            }
        } else if (seedlingUIData.data != null) {
            return false;
        }
        return Intrinsics.areEqual(this.category, seedlingUIData.category) && Intrinsics.areEqual(this.rootNode, seedlingUIData.rootNode) && Intrinsics.areEqual(this.rawDataMap, seedlingUIData.rawDataMap) && Intrinsics.areEqual(this.remoteViewUIData, seedlingUIData.remoteViewUIData);
    }

    public final Integer getCancelPanelActionConfig() {
        return this.cancelPanelActionConfig;
    }

    public final String getCategory() {
        return this.category;
    }

    public final Integer getControlAction() {
        return this.controlAction;
    }

    public final byte[] getData() {
        return this.data;
    }

    public final String getDataSourcePkgName() {
        return this.dataSourcePkgName;
    }

    public final String getDes() {
        return this.des;
    }

    public final Map<String, Object> getExtensibleActionMap() {
        return this.extensibleActionMap;
    }

    public final ArrayMap<String, Object> getExtraData() {
        return this.extraData;
    }

    public final Long getFocusTimestamp() {
        return this.focusTimestamp;
    }

    public final Bitmap getIcon() {
        return this.icon;
    }

    public final int getImportance() {
        return this.importance;
    }

    public final Map<String, Object> getInteractionData() {
        return this.interactionData;
    }

    public final Map<Integer, Boolean> getLockScreenShowHostMap() {
        return this.lockScreenShowHostMap;
    }

    public final List<Integer> getNotificationIdList() {
        return this.notificationIdList;
    }

    public final Map<Integer, Integer> getPanelActionConfigMap() {
        return this.panelActionConfigMap;
    }

    public final Map<String, EngineRawData> getRawDataMap() {
        return this.rawDataMap;
    }

    public final int getRemindLevel() {
        return this.remindLevel;
    }

    public final RemoteViewUIData getRemoteViewUIData() {
        return this.remoteViewUIData;
    }

    public final boolean getRequestHideStatusBar() {
        return this.requestHideStatusBar;
    }

    public final EngineTreeNodeData getRootNode() {
        return this.rootNode;
    }

    public final boolean getShouldFocus() {
        return this.shouldFocus;
    }

    public final boolean getShouldShow() {
        return this.shouldShow;
    }

    public final Map<Integer, Boolean> getShowHostMap() {
        return this.showHostMap;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getTrackId() {
        Map<String, ? extends Object> map = this.extensibleActionMap;
        Object obj = map != null ? map.get("milestoneMark") : null;
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public final String getVoiceContent() {
        return this.voiceContent;
    }

    public int hashCode() {
        Bitmap bitmap = this.icon;
        int iHashCode = (bitmap != null ? bitmap.hashCode() : 0) * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.des;
        int iD = a.d((a.d((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.isMilestone) + this.importance) * 31, 31, this.shouldShow);
        Boolean bool = this.isRequestShowPanel;
        int iHashCode3 = (iD + (bool != null ? bool.hashCode() : 0)) * 31;
        Map<String, ? extends Object> map = this.interactionData;
        int iHashCode4 = (iHashCode3 + (map != null ? map.hashCode() : 0)) * 31;
        String str3 = this.voiceContent;
        int iHashCode5 = (iHashCode4 + (str3 != null ? str3.hashCode() : 0)) * 31;
        ArrayMap<String, Object> arrayMap = this.extraData;
        int iHashCode6 = (iHashCode5 + (arrayMap != null ? arrayMap.hashCode() : 0)) * 31;
        List<Integer> list = this.notificationIdList;
        int iHashCode7 = (iHashCode6 + (list != null ? list.hashCode() : 0)) * 31;
        Map<Integer, Boolean> map2 = this.showHostMap;
        int iHashCode8 = (iHashCode7 + (map2 != null ? map2.hashCode() : 0)) * 31;
        String str4 = this.dataSourcePkgName;
        int iD2 = a.d((iHashCode8 + (str4 != null ? str4.hashCode() : 0)) * 31, 31, this.requestHideStatusBar);
        Map<Integer, Boolean> map3 = this.lockScreenShowHostMap;
        int iHashCode9 = (iD2 + (map3 != null ? map3.hashCode() : 0)) * 31;
        Integer num = this.cancelPanelActionConfig;
        int iIntValue = (iHashCode9 + (num != null ? num.intValue() : 0)) * 31;
        Map<Integer, Integer> map4 = this.panelActionConfigMap;
        int iHashCode10 = (iIntValue + (map4 != null ? map4.hashCode() : 0)) * 31;
        Integer num2 = this.controlAction;
        int iD3 = a.d((((iHashCode10 + (num2 != null ? num2.intValue() : 0)) * 31) + this.remindLevel) * 31, 31, this.shouldFocus);
        Long l = this.focusTimestamp;
        int iHashCode11 = (iD3 + (l != null ? l.hashCode() : 0)) * 31;
        Map<String, ? extends Object> map5 = this.extensibleActionMap;
        int iHashCode12 = (iHashCode11 + (map5 != null ? map5.hashCode() : 0)) * 31;
        byte[] bArr = this.data;
        int iHashCode13 = (iHashCode12 + (bArr != null ? Arrays.hashCode(bArr) : 0)) * 31;
        String str5 = this.category;
        int iHashCode14 = (iHashCode13 + (str5 != null ? str5.hashCode() : 0)) * 31;
        EngineTreeNodeData engineTreeNodeData = this.rootNode;
        int iHashCode15 = (this.rawDataMap.hashCode() + ((iHashCode14 + (engineTreeNodeData != null ? engineTreeNodeData.hashCode() : 0)) * 31)) * 31;
        RemoteViewUIData remoteViewUIData = this.remoteViewUIData;
        return iHashCode15 + (remoteViewUIData != null ? remoteViewUIData.hashCode() : 0);
    }

    public final boolean isMilestone() {
        return this.isMilestone;
    }

    public final Boolean isRequestShowPanel() {
        return this.isRequestShowPanel;
    }

    public final void setCancelPanelActionConfig(Integer num) {
        this.cancelPanelActionConfig = num;
    }

    public final void setCategory(String str) {
        this.category = str;
    }

    public final void setControlAction(Integer num) {
        this.controlAction = num;
    }

    public final void setData(byte[] bArr) {
        this.data = bArr;
    }

    public final void setDataSourcePkgName(String str) {
        this.dataSourcePkgName = str;
    }

    public final void setExtensibleActionMap(Map<String, ? extends Object> map) {
        this.extensibleActionMap = map;
    }

    public final void setExtraData(ArrayMap<String, Object> arrayMap) {
        this.extraData = arrayMap;
    }

    public final void setFocusTimestamp(Long l) {
        this.focusTimestamp = l;
    }

    public final void setInteractionData(Map<String, ? extends Object> map) {
        this.interactionData = map;
    }

    public final void setLockScreenShowHostMap(Map<Integer, Boolean> map) {
        this.lockScreenShowHostMap = map;
    }

    public final void setNotificationIdList(List<Integer> list) {
        this.notificationIdList = list;
    }

    public final void setPanelActionConfigMap(Map<Integer, Integer> map) {
        this.panelActionConfigMap = map;
    }

    public final void setRawDataMap(Map<String, EngineRawData> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.rawDataMap = map;
    }

    public final void setRemindLevel(int i) {
        this.remindLevel = i;
    }

    public final void setRemoteViewUIData(RemoteViewUIData remoteViewUIData) {
        this.remoteViewUIData = remoteViewUIData;
    }

    public final void setRequestHideStatusBar(boolean z) {
        this.requestHideStatusBar = z;
    }

    public final void setRequestShowPanel(Boolean bool) {
        this.isRequestShowPanel = bool;
    }

    public final void setRootNode(EngineTreeNodeData engineTreeNodeData) {
        this.rootNode = engineTreeNodeData;
    }

    public final void setShouldFocus(boolean z) {
        this.shouldFocus = z;
    }

    public final void setShowHostMap(Map<Integer, Boolean> map) {
        this.showHostMap = map;
    }

    public final void setVoiceContent(String str) {
        this.voiceContent = str;
    }

    public String toString() {
        String version;
        Bitmap bitmap = this.icon;
        String str = this.title;
        String str2 = this.des;
        boolean z = this.isMilestone;
        int i = this.importance;
        boolean z2 = this.shouldShow;
        Boolean bool = this.isRequestShowPanel;
        Map<String, ? extends Object> map = this.interactionData;
        String str3 = this.voiceContent;
        ArrayMap<String, Object> arrayMap = this.extraData;
        List<Integer> list = this.notificationIdList;
        Map<Integer, Boolean> map2 = this.showHostMap;
        String str4 = this.dataSourcePkgName;
        boolean z3 = this.requestHideStatusBar;
        Map<Integer, Boolean> map3 = this.lockScreenShowHostMap;
        Integer num = this.cancelPanelActionConfig;
        Map<Integer, Integer> map4 = this.panelActionConfigMap;
        Integer num2 = this.controlAction;
        int i2 = this.remindLevel;
        boolean z4 = this.shouldFocus;
        Long l = this.focusTimestamp;
        Map<String, ? extends Object> map5 = this.extensibleActionMap;
        byte[] bArr = this.data;
        Integer numValueOf = bArr != null ? Integer.valueOf(bArr.length) : null;
        String str5 = this.category;
        EngineTreeNodeData engineTreeNodeData = this.rootNode;
        String str6 = "null";
        Object objValueOf = engineTreeNodeData != null ? Integer.valueOf(engineTreeNodeData.hashCode()) : "null";
        int size = this.rawDataMap.size();
        RemoteViewUIData remoteViewUIData = this.remoteViewUIData;
        if (remoteViewUIData != null && (version = remoteViewUIData.getVersion()) != null) {
            str6 = version;
        }
        StringBuilder sb = new StringBuilder("SeedlingUIData(icon=");
        sb.append(bitmap);
        sb.append(", title=");
        sb.append(str);
        sb.append(", des=");
        sb.append(str2);
        sb.append(", isMilestone=");
        sb.append(z);
        sb.append(", importance=");
        sb.append(i);
        sb.append(", shouldShow=");
        sb.append(z2);
        sb.append(", isRequestShowPanel=");
        sb.append(bool);
        sb.append(", interactionData=");
        sb.append(map);
        sb.append(", voiceContent=");
        sb.append(str3);
        sb.append(", extraData=");
        sb.append(arrayMap);
        sb.append(", notificationIdList=");
        sb.append(list);
        sb.append(", showHostMap=");
        sb.append(map2);
        sb.append(", dataSourcePkgName=");
        sb.append(str4);
        sb.append(", requestHideStatusBar=");
        sb.append(z3);
        sb.append(", lockScreenShowHostMap=");
        sb.append(map3);
        sb.append(", cancelPanelActionConfig=");
        sb.append(num);
        sb.append(", panelActionConfigMap=");
        sb.append(map4);
        sb.append(", controlAction=");
        sb.append(num2);
        sb.append(", remindLevel=");
        sb.append(i2);
        sb.append(", shouldFocus=");
        sb.append(z4);
        sb.append(", focusTimestamp=");
        sb.append(l);
        sb.append(", extensibleActionMap=");
        sb.append(map5);
        sb.append(", dataSize=");
        sb.append(numValueOf);
        sb.append(", category=");
        sb.append(str5);
        sb.append(", rootNode=");
        sb.append(objValueOf);
        sb.append(",rawDataMapSize=");
        sb.append(size);
        sb.append(",RemoteViewUIData=");
        return a.j(sb, str6, ")");
    }

    public /* synthetic */ SeedlingUIData(Bitmap bitmap, String str, String str2, boolean z, int i, boolean z2, Boolean bool, Map map, String str3, ArrayMap arrayMap, List list, Map map2, String str4, boolean z3, Map map3, Integer num, Map map4, Integer num2, int i2, boolean z4, Long l, Map map5, byte[] bArr, String str5, EngineTreeNodeData engineTreeNodeData, Map map6, RemoteViewUIData remoteViewUIData, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(bitmap, str, str2, z, i, z2, (i3 & 64) != 0 ? null : bool, (i3 & 128) != 0 ? null : map, (i3 & 256) != 0 ? null : str3, (i3 & 512) != 0 ? null : arrayMap, (i3 & 1024) != 0 ? null : list, (i3 & 2048) != 0 ? null : map2, (i3 & 4096) != 0 ? null : str4, (i3 & 8192) != 0 ? false : z3, (i3 & 16384) != 0 ? null : map3, (32768 & i3) != 0 ? null : num, (65536 & i3) != 0 ? null : map4, (131072 & i3) != 0 ? null : num2, (262144 & i3) != 0 ? 0 : i2, (524288 & i3) != 0 ? false : z4, (1048576 & i3) != 0 ? null : l, (2097152 & i3) != 0 ? null : map5, (4194304 & i3) != 0 ? null : bArr, (8388608 & i3) != 0 ? null : str5, (16777216 & i3) != 0 ? null : engineTreeNodeData, (33554432 & i3) != 0 ? new LinkedHashMap() : map6, (i3 & 67108864) != 0 ? null : remoteViewUIData);
    }

    public SeedlingUIData(Bitmap bitmap, String str, String str2, boolean z, int i, boolean z2) {
        this(bitmap, str, str2, z, i, z2, null, null, null, null, null, null, null, false, null, null, null, null, 0, false, null, null, null, null, null, null, null, 134216704, null);
    }
}
