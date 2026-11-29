package com.platform.usercenter.account.ams.apis.beans;

import androidx.annotation.Keep;
import androidx.view.e;
import dc.a;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Keep
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003JI\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001e"}, d2 = {"Lcom/platform/usercenter/account/ams/apis/beans/AcEnvInfo;", "", "bizAppId", "", "bizAppKey", "bizPkgName", "bizPkgNameSign", "deviceId", "envParam", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBizAppId", "()Ljava/lang/String;", "getBizAppKey", "getBizPkgName", "getBizPkgNameSign", "getDeviceId", "getEnvParam", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "account-sdk-service-base_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class AcEnvInfo {
    private final String bizAppId;
    private final String bizAppKey;
    private final String bizPkgName;
    private final String bizPkgNameSign;
    private final String deviceId;
    private final String envParam;

    public AcEnvInfo(String bizAppId, String bizAppKey, String str, String str2, String deviceId, String envParam) {
        j.g(bizAppId, "bizAppId");
        j.g(bizAppKey, "bizAppKey");
        j.g(deviceId, "deviceId");
        j.g(envParam, "envParam");
        this.bizAppId = bizAppId;
        this.bizAppKey = bizAppKey;
        this.bizPkgName = str;
        this.bizPkgNameSign = str2;
        this.deviceId = deviceId;
        this.envParam = envParam;
    }

    public static /* synthetic */ AcEnvInfo copy$default(AcEnvInfo acEnvInfo, String str, String str2, String str3, String str4, String str5, String str6, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            str = acEnvInfo.bizAppId;
        }
        if ((i9 & 2) != 0) {
            str2 = acEnvInfo.bizAppKey;
        }
        String str7 = str2;
        if ((i9 & 4) != 0) {
            str3 = acEnvInfo.bizPkgName;
        }
        String str8 = str3;
        if ((i9 & 8) != 0) {
            str4 = acEnvInfo.bizPkgNameSign;
        }
        String str9 = str4;
        if ((i9 & 16) != 0) {
            str5 = acEnvInfo.deviceId;
        }
        String str10 = str5;
        if ((i9 & 32) != 0) {
            str6 = acEnvInfo.envParam;
        }
        return acEnvInfo.copy(str, str7, str8, str9, str10, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBizAppId() {
        return this.bizAppId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBizAppKey() {
        return this.bizAppKey;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBizPkgName() {
        return this.bizPkgName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBizPkgNameSign() {
        return this.bizPkgNameSign;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDeviceId() {
        return this.deviceId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getEnvParam() {
        return this.envParam;
    }

    public final AcEnvInfo copy(String bizAppId, String bizAppKey, String bizPkgName, String bizPkgNameSign, String deviceId, String envParam) {
        j.g(bizAppId, "bizAppId");
        j.g(bizAppKey, "bizAppKey");
        j.g(deviceId, "deviceId");
        j.g(envParam, "envParam");
        return new AcEnvInfo(bizAppId, bizAppKey, bizPkgName, bizPkgNameSign, deviceId, envParam);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AcEnvInfo)) {
            return false;
        }
        AcEnvInfo acEnvInfo = (AcEnvInfo) other;
        return j.b(this.bizAppId, acEnvInfo.bizAppId) && j.b(this.bizAppKey, acEnvInfo.bizAppKey) && j.b(this.bizPkgName, acEnvInfo.bizPkgName) && j.b(this.bizPkgNameSign, acEnvInfo.bizPkgNameSign) && j.b(this.deviceId, acEnvInfo.deviceId) && j.b(this.envParam, acEnvInfo.envParam);
    }

    public final String getBizAppId() {
        return this.bizAppId;
    }

    public final String getBizAppKey() {
        return this.bizAppKey;
    }

    public final String getBizPkgName() {
        return this.bizPkgName;
    }

    public final String getBizPkgNameSign() {
        return this.bizPkgNameSign;
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final String getEnvParam() {
        return this.envParam;
    }

    public int hashCode() {
        int iB = a.b(this.bizAppId.hashCode() * 31, 31, this.bizAppKey);
        String str = this.bizPkgName;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.bizPkgNameSign;
        return this.envParam.hashCode() + a.b((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.deviceId);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("AcEnvInfo(bizAppId=");
        sb2.append(this.bizAppId);
        sb2.append(", bizAppKey=");
        sb2.append(this.bizAppKey);
        sb2.append(", bizPkgName=");
        sb2.append(this.bizPkgName);
        sb2.append(", bizPkgNameSign=");
        sb2.append(this.bizPkgNameSign);
        sb2.append(", deviceId=");
        sb2.append(this.deviceId);
        sb2.append(", envParam=");
        return e.o(sb2, this.envParam, ')');
    }
}
