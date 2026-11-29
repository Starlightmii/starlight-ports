package com.oplus.seedling.sdk.seedling;

import com.heytap.log.a;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import pantanal.foundation.utils.RequiresVersionSdk;
import pantanal.foundation.utils.VersionSdk;

/* JADX INFO: loaded from: classes.dex */
public final class NewSeedlingCardOptions implements Serializable {
    public static final int ACTION_DISAPPEAR = 2;
    public static final int ACTION_NOTHING = 3;
    public static final int ACTION_RETRACT = 1;
    public static final Companion Companion = new Companion(null);
    public static final int PANEL_INSIDE_SLIDE = 100;
    public static final int PANEL_OUTSIDE_CLICK = 101;
    public static final String TAG = "SeedlingCardOptions";
    private static final long serialVersionUID = 1;
    private Integer cancelPanelActionConfig;

    @RequiresVersionSdk(version = VersionSdk.SDK_1_2_0)
    private Integer controlAction;
    private String dataSourcePkgName;

    @RequiresVersionSdk(version = VersionSdk.SDK_1_2_10)
    private Map<String, ? extends Object> extensibleActionMap;

    @RequiresVersionSdk(version = VersionSdk.SDK_1_2_0)
    private Long focusTimestamp;
    private Integer grade;
    private boolean isMilestone;
    private Boolean isRequestShowPanel;
    private Map<Integer, Boolean> lockScreenShowHostMap;
    private List<Integer> notificationIdList;

    @RequiresVersionSdk(version = VersionSdk.SDK_1_2_1)
    private String pageId;
    private Map<Integer, Integer> panelActionConfigMap;

    @RequiresVersionSdk(version = VersionSdk.SDK_1_2_0)
    private int remindLevel;
    private boolean requestHideStatusBar;

    @RequiresVersionSdk(version = VersionSdk.SDK_1_2_0)
    private boolean shouldFocus;

    @RequiresVersionSdk(version = VersionSdk.SDK_1_2_24)
    private boolean shouldShow;
    private Map<Integer, Boolean> showHostMap;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public NewSeedlingCardOptions() {
        this(null, false, null, false, null, null, null, null, null, null, null, 0, false, null, null, null, false, 131071, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NewSeedlingCardOptions copy$default(NewSeedlingCardOptions newSeedlingCardOptions, String str, boolean z, Boolean bool, boolean z2, Integer num, List list, Map map, Map map2, Integer num2, Map map3, Integer num3, int i, boolean z3, Long l, String str2, Map map4, boolean z4, int i2, Object obj) {
        boolean z5;
        Map map5;
        String str3 = (i2 & 1) != 0 ? newSeedlingCardOptions.dataSourcePkgName : str;
        boolean z6 = (i2 & 2) != 0 ? newSeedlingCardOptions.isMilestone : z;
        Boolean bool2 = (i2 & 4) != 0 ? newSeedlingCardOptions.isRequestShowPanel : bool;
        boolean z7 = (i2 & 8) != 0 ? newSeedlingCardOptions.requestHideStatusBar : z2;
        Integer num4 = (i2 & 16) != 0 ? newSeedlingCardOptions.grade : num;
        List list2 = (i2 & 32) != 0 ? newSeedlingCardOptions.notificationIdList : list;
        Map map6 = (i2 & 64) != 0 ? newSeedlingCardOptions.showHostMap : map;
        Map map7 = (i2 & 128) != 0 ? newSeedlingCardOptions.lockScreenShowHostMap : map2;
        Integer num5 = (i2 & 256) != 0 ? newSeedlingCardOptions.cancelPanelActionConfig : num2;
        Map map8 = (i2 & 512) != 0 ? newSeedlingCardOptions.panelActionConfigMap : map3;
        Integer num6 = (i2 & 1024) != 0 ? newSeedlingCardOptions.controlAction : num3;
        int i3 = (i2 & 2048) != 0 ? newSeedlingCardOptions.remindLevel : i;
        boolean z8 = (i2 & 4096) != 0 ? newSeedlingCardOptions.shouldFocus : z3;
        Long l2 = (i2 & 8192) != 0 ? newSeedlingCardOptions.focusTimestamp : l;
        String str4 = str3;
        String str5 = (i2 & 16384) != 0 ? newSeedlingCardOptions.pageId : str2;
        Map map9 = (i2 & 32768) != 0 ? newSeedlingCardOptions.extensibleActionMap : map4;
        if ((i2 & 65536) != 0) {
            map5 = map9;
            z5 = newSeedlingCardOptions.shouldShow;
        } else {
            z5 = z4;
            map5 = map9;
        }
        return newSeedlingCardOptions.copy(str4, z6, bool2, z7, num4, list2, map6, map7, num5, map8, num6, i3, z8, l2, str5, map5, z5);
    }

    public static /* synthetic */ void getCancelPanelActionConfig$annotations() {
    }

    public final String component1() {
        return this.dataSourcePkgName;
    }

    public final Map<Integer, Integer> component10() {
        return this.panelActionConfigMap;
    }

    public final Integer component11() {
        return this.controlAction;
    }

    public final int component12() {
        return this.remindLevel;
    }

    public final boolean component13() {
        return this.shouldFocus;
    }

    public final Long component14() {
        return this.focusTimestamp;
    }

    public final String component15() {
        return this.pageId;
    }

    public final Map<String, Object> component16() {
        return this.extensibleActionMap;
    }

    public final boolean component17() {
        return this.shouldShow;
    }

    public final boolean component2() {
        return this.isMilestone;
    }

    public final Boolean component3() {
        return this.isRequestShowPanel;
    }

    public final boolean component4() {
        return this.requestHideStatusBar;
    }

    public final Integer component5() {
        return this.grade;
    }

    public final List<Integer> component6() {
        return this.notificationIdList;
    }

    public final Map<Integer, Boolean> component7() {
        return this.showHostMap;
    }

    public final Map<Integer, Boolean> component8() {
        return this.lockScreenShowHostMap;
    }

    public final Integer component9() {
        return this.cancelPanelActionConfig;
    }

    public final NewSeedlingCardOptions copy(String str, boolean z, Boolean bool, boolean z2, Integer num, List<Integer> list, Map<Integer, Boolean> map, Map<Integer, Boolean> map2, Integer num2, Map<Integer, Integer> map3, Integer num3, int i, boolean z3, Long l, String pageId, Map<String, ? extends Object> map4, boolean z4) {
        Intrinsics.checkNotNullParameter(pageId, "pageId");
        return new NewSeedlingCardOptions(str, z, bool, z2, num, list, map, map2, num2, map3, num3, i, z3, l, pageId, map4, z4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NewSeedlingCardOptions)) {
            return false;
        }
        NewSeedlingCardOptions newSeedlingCardOptions = (NewSeedlingCardOptions) obj;
        return Intrinsics.areEqual(this.dataSourcePkgName, newSeedlingCardOptions.dataSourcePkgName) && this.isMilestone == newSeedlingCardOptions.isMilestone && Intrinsics.areEqual(this.isRequestShowPanel, newSeedlingCardOptions.isRequestShowPanel) && this.requestHideStatusBar == newSeedlingCardOptions.requestHideStatusBar && Intrinsics.areEqual(this.grade, newSeedlingCardOptions.grade) && Intrinsics.areEqual(this.notificationIdList, newSeedlingCardOptions.notificationIdList) && Intrinsics.areEqual(this.showHostMap, newSeedlingCardOptions.showHostMap) && Intrinsics.areEqual(this.lockScreenShowHostMap, newSeedlingCardOptions.lockScreenShowHostMap) && Intrinsics.areEqual(this.cancelPanelActionConfig, newSeedlingCardOptions.cancelPanelActionConfig) && Intrinsics.areEqual(this.panelActionConfigMap, newSeedlingCardOptions.panelActionConfigMap) && Intrinsics.areEqual(this.controlAction, newSeedlingCardOptions.controlAction) && this.remindLevel == newSeedlingCardOptions.remindLevel && this.shouldFocus == newSeedlingCardOptions.shouldFocus && Intrinsics.areEqual(this.focusTimestamp, newSeedlingCardOptions.focusTimestamp) && Intrinsics.areEqual(this.pageId, newSeedlingCardOptions.pageId) && Intrinsics.areEqual(this.extensibleActionMap, newSeedlingCardOptions.extensibleActionMap) && this.shouldShow == newSeedlingCardOptions.shouldShow;
    }

    public final Integer getCancelPanelActionConfig() {
        return this.cancelPanelActionConfig;
    }

    public final Integer getControlAction() {
        return this.controlAction;
    }

    public final String getDataSourcePkgName() {
        return this.dataSourcePkgName;
    }

    public final Map<String, Object> getExtensibleActionMap() {
        return this.extensibleActionMap;
    }

    public final Long getFocusTimestamp() {
        return this.focusTimestamp;
    }

    public final Integer getGrade() {
        return this.grade;
    }

    public final Map<Integer, Boolean> getLockScreenShowHostMap() {
        return this.lockScreenShowHostMap;
    }

    public final List<Integer> getNotificationIdList() {
        return this.notificationIdList;
    }

    public final String getPageId() {
        return this.pageId;
    }

    public final Map<Integer, Integer> getPanelActionConfigMap() {
        return this.panelActionConfigMap;
    }

    public final int getRemindLevel() {
        return this.remindLevel;
    }

    public final boolean getRequestHideStatusBar() {
        return this.requestHideStatusBar;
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v25, types: [int] */
    /* JADX WARN: Type inference failed for: r0v32, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r0v8, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v30, types: [int] */
    /* JADX WARN: Type inference failed for: r3v37 */
    /* JADX WARN: Type inference failed for: r3v45 */
    /* JADX WARN: Type inference failed for: r3v47 */
    /* JADX WARN: Type inference failed for: r3v48 */
    /* JADX WARN: Type inference failed for: r3v49 */
    /* JADX WARN: Type inference failed for: r3v50 */
    /* JADX WARN: Type inference failed for: r3v6, types: [int] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [int] */
    /* JADX WARN: Type inference failed for: r4v2 */
    public int hashCode() {
        String str = this.dataSourcePkgName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        boolean z = this.isMilestone;
        ?? r3 = z;
        if (z) {
            r3 = 1;
        }
        int i = (iHashCode + r3) * 31;
        Boolean bool = this.isRequestShowPanel;
        int iHashCode2 = (i + (bool == null ? 0 : bool.hashCode())) * 31;
        boolean z2 = this.requestHideStatusBar;
        ?? r4 = z2;
        if (z2) {
            r4 = 1;
        }
        int i2 = (iHashCode2 + r4) * 31;
        Integer num = this.grade;
        int iHashCode3 = (i2 + (num == null ? 0 : num.hashCode())) * 31;
        List<Integer> list = this.notificationIdList;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        Map<Integer, Boolean> map = this.showHostMap;
        int iHashCode5 = (iHashCode4 + (map == null ? 0 : map.hashCode())) * 31;
        Map<Integer, Boolean> map2 = this.lockScreenShowHostMap;
        int iHashCode6 = (iHashCode5 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Integer num2 = this.cancelPanelActionConfig;
        int iHashCode7 = (iHashCode6 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Map<Integer, Integer> map3 = this.panelActionConfigMap;
        int iHashCode8 = (iHashCode7 + (map3 == null ? 0 : map3.hashCode())) * 31;
        Integer num3 = this.controlAction;
        int iC = a.c(this.remindLevel, (iHashCode8 + (num3 == null ? 0 : num3.hashCode())) * 31, 31);
        boolean z3 = this.shouldFocus;
        ?? r5 = z3;
        if (z3) {
            r5 = 1;
        }
        int i3 = (iC + r5) * 31;
        Long l = this.focusTimestamp;
        int iB = AbstractC0517rj.b((i3 + (l == null ? 0 : l.hashCode())) * 31, 31, this.pageId);
        Map<String, ? extends Object> map4 = this.extensibleActionMap;
        int iHashCode9 = (iB + (map4 != null ? map4.hashCode() : 0)) * 31;
        boolean z4 = this.shouldShow;
        return iHashCode9 + (z4 ? 1 : z4);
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

    public final void setControlAction(Integer num) {
        this.controlAction = num;
    }

    public final void setDataSourcePkgName(String str) {
        this.dataSourcePkgName = str;
    }

    public final void setExtensibleActionMap(Map<String, ? extends Object> map) {
        this.extensibleActionMap = map;
    }

    public final void setFocusTimestamp(Long l) {
        this.focusTimestamp = l;
    }

    public final void setGrade(Integer num) {
        this.grade = num;
    }

    public final void setLockScreenShowHostMap(Map<Integer, Boolean> map) {
        this.lockScreenShowHostMap = map;
    }

    public final void setMilestone(boolean z) {
        this.isMilestone = z;
    }

    public final void setNotificationIdList(List<Integer> list) {
        this.notificationIdList = list;
    }

    public final void setPageId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.pageId = str;
    }

    public final void setPanelActionConfigMap(Map<Integer, Integer> map) {
        this.panelActionConfigMap = map;
    }

    public final void setRemindLevel(int i) {
        this.remindLevel = i;
    }

    public final void setRequestHideStatusBar(boolean z) {
        this.requestHideStatusBar = z;
    }

    public final void setRequestShowPanel(Boolean bool) {
        this.isRequestShowPanel = bool;
    }

    public final void setShouldFocus(boolean z) {
        this.shouldFocus = z;
    }

    public final void setShouldShow(boolean z) {
        this.shouldShow = z;
    }

    public final void setShowHostMap(Map<Integer, Boolean> map) {
        this.showHostMap = map;
    }

    public String toString() {
        return "NewSeedlingCardOptions(dataSourcePkgName=" + this.dataSourcePkgName + ", isMilestone=" + this.isMilestone + ", isRequestShowPanel=" + this.isRequestShowPanel + ", requestHideStatusBar=" + this.requestHideStatusBar + ", grade=" + this.grade + ", notificationIdList=" + this.notificationIdList + ", showHostMap=" + this.showHostMap + ", lockScreenShowHostMap=" + this.lockScreenShowHostMap + ", cancelPanelActionConfig=" + this.cancelPanelActionConfig + ", panelActionConfigMap=" + this.panelActionConfigMap + ", controlAction=" + this.controlAction + ", remindLevel=" + this.remindLevel + ", shouldFocus=" + this.shouldFocus + ", focusTimestamp=" + this.focusTimestamp + ", pageId=" + this.pageId + ", extensibleActionMap=" + this.extensibleActionMap + ", shouldShow=" + this.shouldShow + ")";
    }

    public NewSeedlingCardOptions(String str, boolean z, Boolean bool, boolean z2, Integer num, List<Integer> list, Map<Integer, Boolean> map, Map<Integer, Boolean> map2, Integer num2, Map<Integer, Integer> map3, Integer num3, int i, boolean z3, Long l, String pageId, Map<String, ? extends Object> map4, boolean z4) {
        Intrinsics.checkNotNullParameter(pageId, "pageId");
        this.dataSourcePkgName = str;
        this.isMilestone = z;
        this.isRequestShowPanel = bool;
        this.requestHideStatusBar = z2;
        this.grade = num;
        this.notificationIdList = list;
        this.showHostMap = map;
        this.lockScreenShowHostMap = map2;
        this.cancelPanelActionConfig = num2;
        this.panelActionConfigMap = map3;
        this.controlAction = num3;
        this.remindLevel = i;
        this.shouldFocus = z3;
        this.focusTimestamp = l;
        this.pageId = pageId;
        this.extensibleActionMap = map4;
        this.shouldShow = z4;
    }

    public /* synthetic */ NewSeedlingCardOptions(String str, boolean z, Boolean bool, boolean z2, Integer num, List list, Map map, Map map2, Integer num2, Map map3, Integer num3, int i, boolean z3, Long l, String str2, Map map4, boolean z4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? false : z, (i2 & 4) != 0 ? null : bool, (i2 & 8) != 0 ? false : z2, (i2 & 16) != 0 ? null : num, (i2 & 32) != 0 ? null : list, (i2 & 64) != 0 ? null : map, (i2 & 128) != 0 ? null : map2, (i2 & 256) != 0 ? null : num2, (i2 & 512) != 0 ? null : map3, (i2 & 1024) != 0 ? null : num3, (i2 & 2048) != 0 ? 0 : i, (i2 & 4096) != 0 ? false : z3, (i2 & 8192) != 0 ? null : l, (i2 & 16384) != 0 ? "" : str2, (i2 & 32768) != 0 ? null : map4, (i2 & 65536) != 0 ? false : z4);
    }

    public NewSeedlingCardOptions(String str, boolean z, Boolean bool, boolean z2, Integer num, List<Integer> list, Map<Integer, Boolean> map) {
        this(str, z, bool, z2, num, list, map, null, null, null, null, 0, false, null, null, null, false, 130560, null);
    }
}
