package com.oplus.ota.util.livenotice;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
class LiveAlertConfig {

    @o7.b("dataSourcePkgName")
    private final String mDataSourcePkgName;

    @o7.b("extensibleActionMap")
    private final Map<String, Object> mExtensibleActionMap;

    @o7.b("ignoreEntry")
    private final Integer mIgnoreEntry;

    @o7.b("immersiveCardType")
    private final Integer mImmersiveCardType;

    @o7.b("isAutoCancel")
    private final Boolean mIsAutoCancel;

    @o7.b("isMilestone")
    private final Boolean mIsMilestone;

    @o7.b("liveAlertService")
    private final String mLiveAlertService;

    @o7.b("lockScreenShowHostMap")
    private final List<Integer> mLockScreenShowHostMap;

    @o7.b("panelActionConfigMap")
    private final List<Map<String, Integer>> mPanelActionConfigMap;

    @o7.b("remindType")
    private final Integer mRemindType;

    @o7.b("requestLockScreenImmersive")
    private final Integer mRequestLockScreenImmersive;

    @o7.b("showHostMap")
    private final List<Integer> mShowHostMap;

    private LiveAlertConfig(d dVar) {
        dVar.getClass();
        this.mDataSourcePkgName = null;
        this.mExtensibleActionMap = null;
        this.mIgnoreEntry = null;
        this.mImmersiveCardType = null;
        this.mIsMilestone = null;
        this.mLiveAlertService = null;
        this.mLockScreenShowHostMap = null;
        this.mRemindType = null;
        this.mRequestLockScreenImmersive = null;
        this.mShowHostMap = null;
        this.mIsAutoCancel = null;
        this.mPanelActionConfigMap = null;
    }

    public Boolean getAutoCancel() {
        return this.mIsAutoCancel;
    }

    public String getDataSourcePkgName() {
        return this.mDataSourcePkgName;
    }

    public Map<String, Object> getExtensibleActionMap() {
        return this.mExtensibleActionMap;
    }

    public Integer getIgnoreEntry() {
        return this.mIgnoreEntry;
    }

    public Integer getImmersiveCardType() {
        return this.mImmersiveCardType;
    }

    public String getLiveAlertService() {
        return this.mLiveAlertService;
    }

    public List<Integer> getLockScreenShowHostMap() {
        return this.mLockScreenShowHostMap;
    }

    public Boolean getMilestone() {
        return this.mIsMilestone;
    }

    public List<Map<String, Integer>> getPanelActionConfigMap() {
        return this.mPanelActionConfigMap;
    }

    public Integer getRemindType() {
        return this.mRemindType;
    }

    public Integer getRequestLockScreenImmersive() {
        return this.mRequestLockScreenImmersive;
    }

    public List<Integer> getShowHostMap() {
        return this.mShowHostMap;
    }
}
