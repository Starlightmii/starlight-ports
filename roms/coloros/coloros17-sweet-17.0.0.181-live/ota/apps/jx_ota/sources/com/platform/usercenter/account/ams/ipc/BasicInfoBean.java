package com.platform.usercenter.account.ams.ipc;

import androidx.annotation.Keep;
import androidx.view.e;
import dc.a;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Keep
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\nJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003JK\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006%"}, d2 = {"Lcom/platform/usercenter/account/ams/ipc/BasicInfoBean;", "", "pkgName", "", "pkgVersion", "sdkVersion", "traceInfo", "Lcom/platform/usercenter/account/ams/ipc/TraceLogBean;", "bizAppId", "bizAppKey", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/platform/usercenter/account/ams/ipc/TraceLogBean;Ljava/lang/String;Ljava/lang/String;)V", "getBizAppId", "()Ljava/lang/String;", "setBizAppId", "(Ljava/lang/String;)V", "getBizAppKey", "setBizAppKey", "getPkgName", "getPkgVersion", "getSdkVersion", "getTraceInfo", "()Lcom/platform/usercenter/account/ams/ipc/TraceLogBean;", "setTraceInfo", "(Lcom/platform/usercenter/account/ams/ipc/TraceLogBean;)V", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "account-service-ipc_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class BasicInfoBean {
    private String bizAppId;
    private String bizAppKey;
    private final String pkgName;
    private final String pkgVersion;
    private final String sdkVersion;
    private TraceLogBean traceInfo;

    public BasicInfoBean(String pkgName, String pkgVersion, String sdkVersion, TraceLogBean traceLogBean, String str, String str2) {
        j.g(pkgName, "pkgName");
        j.g(pkgVersion, "pkgVersion");
        j.g(sdkVersion, "sdkVersion");
        this.pkgName = pkgName;
        this.pkgVersion = pkgVersion;
        this.sdkVersion = sdkVersion;
        this.traceInfo = traceLogBean;
        this.bizAppId = str;
        this.bizAppKey = str2;
    }

    public static /* synthetic */ BasicInfoBean copy$default(BasicInfoBean basicInfoBean, String str, String str2, String str3, TraceLogBean traceLogBean, String str4, String str5, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            str = basicInfoBean.pkgName;
        }
        if ((i9 & 2) != 0) {
            str2 = basicInfoBean.pkgVersion;
        }
        String str6 = str2;
        if ((i9 & 4) != 0) {
            str3 = basicInfoBean.sdkVersion;
        }
        String str7 = str3;
        if ((i9 & 8) != 0) {
            traceLogBean = basicInfoBean.traceInfo;
        }
        TraceLogBean traceLogBean2 = traceLogBean;
        if ((i9 & 16) != 0) {
            str4 = basicInfoBean.bizAppId;
        }
        String str8 = str4;
        if ((i9 & 32) != 0) {
            str5 = basicInfoBean.bizAppKey;
        }
        return basicInfoBean.copy(str, str6, str7, traceLogBean2, str8, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPkgName() {
        return this.pkgName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPkgVersion() {
        return this.pkgVersion;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSdkVersion() {
        return this.sdkVersion;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final TraceLogBean getTraceInfo() {
        return this.traceInfo;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getBizAppId() {
        return this.bizAppId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getBizAppKey() {
        return this.bizAppKey;
    }

    public final BasicInfoBean copy(String pkgName, String pkgVersion, String sdkVersion, TraceLogBean traceInfo, String bizAppId, String bizAppKey) {
        j.g(pkgName, "pkgName");
        j.g(pkgVersion, "pkgVersion");
        j.g(sdkVersion, "sdkVersion");
        return new BasicInfoBean(pkgName, pkgVersion, sdkVersion, traceInfo, bizAppId, bizAppKey);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BasicInfoBean)) {
            return false;
        }
        BasicInfoBean basicInfoBean = (BasicInfoBean) other;
        return j.b(this.pkgName, basicInfoBean.pkgName) && j.b(this.pkgVersion, basicInfoBean.pkgVersion) && j.b(this.sdkVersion, basicInfoBean.sdkVersion) && j.b(this.traceInfo, basicInfoBean.traceInfo) && j.b(this.bizAppId, basicInfoBean.bizAppId) && j.b(this.bizAppKey, basicInfoBean.bizAppKey);
    }

    public final String getBizAppId() {
        return this.bizAppId;
    }

    public final String getBizAppKey() {
        return this.bizAppKey;
    }

    public final String getPkgName() {
        return this.pkgName;
    }

    public final String getPkgVersion() {
        return this.pkgVersion;
    }

    public final String getSdkVersion() {
        return this.sdkVersion;
    }

    public final TraceLogBean getTraceInfo() {
        return this.traceInfo;
    }

    public int hashCode() {
        int iB = a.b(a.b(this.pkgName.hashCode() * 31, 31, this.pkgVersion), 31, this.sdkVersion);
        TraceLogBean traceLogBean = this.traceInfo;
        int iHashCode = (iB + (traceLogBean == null ? 0 : traceLogBean.hashCode())) * 31;
        String str = this.bizAppId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.bizAppKey;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setBizAppId(String str) {
        this.bizAppId = str;
    }

    public final void setBizAppKey(String str) {
        this.bizAppKey = str;
    }

    public final void setTraceInfo(TraceLogBean traceLogBean) {
        this.traceInfo = traceLogBean;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("BasicInfoBean(pkgName=");
        sb2.append(this.pkgName);
        sb2.append(", pkgVersion=");
        sb2.append(this.pkgVersion);
        sb2.append(", sdkVersion=");
        sb2.append(this.sdkVersion);
        sb2.append(", traceInfo=");
        sb2.append(this.traceInfo);
        sb2.append(", bizAppId=");
        sb2.append(this.bizAppId);
        sb2.append(", bizAppKey=");
        return e.o(sb2, this.bizAppKey, ')');
    }

    public /* synthetic */ BasicInfoBean(String str, String str2, String str3, TraceLogBean traceLogBean, String str4, String str5, int i9, f fVar) {
        this(str, str2, str3, (i9 & 8) != 0 ? null : traceLogBean, (i9 & 16) != 0 ? null : str4, (i9 & 32) != 0 ? null : str5);
    }
}
