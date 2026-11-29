package com.platform.usercenter.account.ams.apis.beans;

import androidx.annotation.Keep;
import androidx.view.e;
import com.platform.usercenter.common.bean.AcBaseRequestBean;
import dc.a;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003JG\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001f"}, d2 = {"Lcom/platform/usercenter/account/ams/apis/beans/RefreshTokenRequest;", "Lcom/platform/usercenter/common/bean/AcBaseRequestBean;", "bizk", "", "ssoid", "envInfo", "accessToken", "refreshToken", "duid", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAccessToken", "()Ljava/lang/String;", "getBizk", "getDuid", "getEnvInfo", "getRefreshToken", "getSsoid", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "", "toString", "account-sdk-service-base_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class RefreshTokenRequest extends AcBaseRequestBean {
    private final String accessToken;
    private final String bizk;
    private final String duid;
    private final String envInfo;
    private final String refreshToken;
    private final String ssoid;

    public RefreshTokenRequest(String bizk, String ssoid, String envInfo, String accessToken, String refreshToken, String str) {
        j.g(bizk, "bizk");
        j.g(ssoid, "ssoid");
        j.g(envInfo, "envInfo");
        j.g(accessToken, "accessToken");
        j.g(refreshToken, "refreshToken");
        this.bizk = bizk;
        this.ssoid = ssoid;
        this.envInfo = envInfo;
        this.accessToken = accessToken;
        this.refreshToken = refreshToken;
        this.duid = str;
        signMethod();
    }

    public static /* synthetic */ RefreshTokenRequest copy$default(RefreshTokenRequest refreshTokenRequest, String str, String str2, String str3, String str4, String str5, String str6, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            str = refreshTokenRequest.bizk;
        }
        if ((i9 & 2) != 0) {
            str2 = refreshTokenRequest.ssoid;
        }
        String str7 = str2;
        if ((i9 & 4) != 0) {
            str3 = refreshTokenRequest.envInfo;
        }
        String str8 = str3;
        if ((i9 & 8) != 0) {
            str4 = refreshTokenRequest.accessToken;
        }
        String str9 = str4;
        if ((i9 & 16) != 0) {
            str5 = refreshTokenRequest.refreshToken;
        }
        String str10 = str5;
        if ((i9 & 32) != 0) {
            str6 = refreshTokenRequest.duid;
        }
        return refreshTokenRequest.copy(str, str7, str8, str9, str10, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBizk() {
        return this.bizk;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSsoid() {
        return this.ssoid;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getEnvInfo() {
        return this.envInfo;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAccessToken() {
        return this.accessToken;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRefreshToken() {
        return this.refreshToken;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getDuid() {
        return this.duid;
    }

    public final RefreshTokenRequest copy(String bizk, String ssoid, String envInfo, String accessToken, String refreshToken, String duid) {
        j.g(bizk, "bizk");
        j.g(ssoid, "ssoid");
        j.g(envInfo, "envInfo");
        j.g(accessToken, "accessToken");
        j.g(refreshToken, "refreshToken");
        return new RefreshTokenRequest(bizk, ssoid, envInfo, accessToken, refreshToken, duid);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RefreshTokenRequest)) {
            return false;
        }
        RefreshTokenRequest refreshTokenRequest = (RefreshTokenRequest) other;
        return j.b(this.bizk, refreshTokenRequest.bizk) && j.b(this.ssoid, refreshTokenRequest.ssoid) && j.b(this.envInfo, refreshTokenRequest.envInfo) && j.b(this.accessToken, refreshTokenRequest.accessToken) && j.b(this.refreshToken, refreshTokenRequest.refreshToken) && j.b(this.duid, refreshTokenRequest.duid);
    }

    public final String getAccessToken() {
        return this.accessToken;
    }

    public final String getBizk() {
        return this.bizk;
    }

    public final String getDuid() {
        return this.duid;
    }

    public final String getEnvInfo() {
        return this.envInfo;
    }

    public final String getRefreshToken() {
        return this.refreshToken;
    }

    public final String getSsoid() {
        return this.ssoid;
    }

    public int hashCode() {
        int iB = a.b(a.b(a.b(a.b(this.bizk.hashCode() * 31, 31, this.ssoid), 31, this.envInfo), 31, this.accessToken), 31, this.refreshToken);
        String str = this.duid;
        return iB + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("RefreshTokenRequest(bizk=");
        sb2.append(this.bizk);
        sb2.append(", ssoid=");
        sb2.append(this.ssoid);
        sb2.append(", envInfo=");
        sb2.append(this.envInfo);
        sb2.append(", accessToken=");
        sb2.append(this.accessToken);
        sb2.append(", refreshToken=");
        sb2.append(this.refreshToken);
        sb2.append(", duid=");
        return e.o(sb2, this.duid, ')');
    }
}
