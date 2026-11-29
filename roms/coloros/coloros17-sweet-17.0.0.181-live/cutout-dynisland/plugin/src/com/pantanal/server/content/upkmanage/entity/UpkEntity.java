package com.pantanal.server.content.upkmanage.entity;

import com.oplus.systemui.plugins.r8.C0356lp;

/* JADX INFO: loaded from: classes.dex */
public final class UpkEntity {
    public static final C0356lp Companion = new C0356lp();
    public static final String TABLE_NAME = "UpkEntity";
    public static final int USE_TEMPLATE_DESKTOP = 0;
    public static final int USE_TEMPLATE_NOTIFICATION = 1;
    private String clickJsonString;
    private String filesDirectoryPath;
    private String hashServiceId;
    private String hostComponentName;
    private String hostPackageName;
    private String icons;
    private long id;
    private long installTime;
    private String label;
    private long lastLaunchTime;
    private String packageName;
    private String serviceId;
    private int useCount;
    private int versionCode;
    private String versionName;
    private int useTemplate = -1;
    private int needDelete = -1;

    public final String getClickJsonString() {
        return this.clickJsonString;
    }

    public final String getFilesDirectoryPath() {
        return this.filesDirectoryPath;
    }

    public final String getHashServiceId() {
        return this.hashServiceId;
    }

    public final String getHostComponentName() {
        return this.hostComponentName;
    }

    public final String getHostPackageName() {
        return this.hostPackageName;
    }

    public final String getIcons() {
        return this.icons;
    }

    public final long getId() {
        return this.id;
    }

    public final long getInstallTime() {
        return this.installTime;
    }

    public final String getLabel() {
        return this.label;
    }

    public final long getLastLaunchTime() {
        return this.lastLaunchTime;
    }

    public final int getNeedDelete() {
        return this.needDelete;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final String getServiceId() {
        return this.serviceId;
    }

    public final int getUseCount() {
        return this.useCount;
    }

    public final int getUseTemplate() {
        return this.useTemplate;
    }

    public final int getVersionCode() {
        return this.versionCode;
    }

    public final String getVersionName() {
        return this.versionName;
    }

    public final void setClickJsonString(String str) {
        this.clickJsonString = str;
    }

    public final void setFilesDirectoryPath(String str) {
        this.filesDirectoryPath = str;
    }

    public final void setHashServiceId(String str) {
        this.hashServiceId = str;
    }

    public final void setHostComponentName(String str) {
        this.hostComponentName = str;
    }

    public final void setHostPackageName(String str) {
        this.hostPackageName = str;
    }

    public final void setIcons(String str) {
        this.icons = str;
    }

    public final void setId(long j) {
        this.id = j;
    }

    public final void setInstallTime(long j) {
        this.installTime = j;
    }

    public final void setLabel(String str) {
        this.label = str;
    }

    public final void setLastLaunchTime(long j) {
        this.lastLaunchTime = j;
    }

    public final void setNeedDelete(int i) {
        this.needDelete = i;
    }

    public final void setPackageName(String str) {
        this.packageName = str;
    }

    public final void setServiceId(String str) {
        this.serviceId = str;
    }

    public final void setUseCount(int i) {
        this.useCount = i;
    }

    public final void setUseTemplate(int i) {
        this.useTemplate = i;
    }

    public final void setVersionCode(int i) {
        this.versionCode = i;
    }

    public final void setVersionName(String str) {
        this.versionName = str;
    }

    public String toString() {
        return "UpkEntity[\"id\":" + this.id + ",\"serviceId\":" + ((Object) this.serviceId) + ",\"hashServiceId\":" + ((Object) this.hashServiceId) + ",\"pkgName\":" + ((Object) this.packageName) + ",\"label\":" + ((Object) this.label) + ",\"icons\":" + ((Object) this.icons) + ",\"versionCode\":" + this.versionCode + ",\"filePath\":" + ((Object) this.filesDirectoryPath) + ",\"launchTime\":" + this.lastLaunchTime + ",\"installTime\":" + this.installTime + ",\"needDelete\":" + this.needDelete + ",\"useCount\":" + this.useCount + ",\"hostPackageName\":" + ((Object) this.hostPackageName) + ",\"hostComponentName\":" + ((Object) this.hostComponentName) + ",\"clickJson\":" + ((Object) this.clickJsonString) + ']';
    }
}
