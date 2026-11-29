package com.platform.usercenter.account.ams.ipc;

import androidx.annotation.Keep;
import com.customer.feedback.sdk.model.RequestData;
import com.heytap.msp.okipc.Constants;
import dc.a;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Keep
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b+\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Be\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000eJ\t\u0010)\u001a\u00020\u0003HÆ\u0003J\u0010\u0010*\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0012J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\u0010\u00100\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u00101\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u00102\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0012Jz\u00103\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u00104J\u0013\u00105\u001a\u0002062\b\u00107\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00108\u001a\u000209HÖ\u0001J\t\u0010:\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\f\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0014\u0010\u0012R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0010\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0010\"\u0004\b\u001b\u0010\u0018R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0010R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0010\"\u0004\b \u0010\u0018R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0010R\u001c\u0010\"\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0010\"\u0004\b$\u0010\u0018R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0010R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b'\u0010\u0012R\u0015\u0010\r\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b(\u0010\u0012¨\u0006;"}, d2 = {"Lcom/platform/usercenter/account/ams/ipc/AuthResponse;", "", "idToken", "", "accessToken", "refreshToken", "pkgSign", "deviceId", "host", "accessTokenExp", "", "refreshTokenExp", "accessTokenRfAdv", "refreshTokenRfAdv", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)V", "getAccessToken", "()Ljava/lang/String;", "getAccessTokenExp", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getAccessTokenRfAdv", RequestData.TYPE_BRAND, "getBrand", "setBrand", "(Ljava/lang/String;)V", "country", "getCountry", "setCountry", "getDeviceId", "getHost", Constants.ID, "getId", "setId", "getIdToken", "idc", "getIdc", "setIdc", "getPkgSign", "getRefreshToken", "getRefreshTokenExp", "getRefreshTokenRfAdv", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)Lcom/platform/usercenter/account/ams/ipc/AuthResponse;", "equals", "", "other", "hashCode", "", "toString", "account-service-ipc_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class AuthResponse {
    private final String accessToken;
    private final Long accessTokenExp;
    private final Long accessTokenRfAdv;
    private String brand;
    private String country;
    private final String deviceId;
    private final String host;
    private String id;
    private final String idToken;
    private String idc;
    private final String pkgSign;
    private final String refreshToken;
    private final Long refreshTokenExp;
    private final Long refreshTokenRfAdv;

    public AuthResponse(String idToken, String accessToken, String refreshToken, String pkgSign, String deviceId, String host, Long l4, Long l10, Long l11, Long l12) {
        j.g(idToken, "idToken");
        j.g(accessToken, "accessToken");
        j.g(refreshToken, "refreshToken");
        j.g(pkgSign, "pkgSign");
        j.g(deviceId, "deviceId");
        j.g(host, "host");
        this.idToken = idToken;
        this.accessToken = accessToken;
        this.refreshToken = refreshToken;
        this.pkgSign = pkgSign;
        this.deviceId = deviceId;
        this.host = host;
        this.accessTokenExp = l4;
        this.refreshTokenExp = l10;
        this.accessTokenRfAdv = l11;
        this.refreshTokenRfAdv = l12;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getIdToken() {
        return this.idToken;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Long getRefreshTokenRfAdv() {
        return this.refreshTokenRfAdv;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAccessToken() {
        return this.accessToken;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRefreshToken() {
        return this.refreshToken;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPkgSign() {
        return this.pkgSign;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDeviceId() {
        return this.deviceId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getHost() {
        return this.host;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Long getAccessTokenExp() {
        return this.accessTokenExp;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Long getRefreshTokenExp() {
        return this.refreshTokenExp;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Long getAccessTokenRfAdv() {
        return this.accessTokenRfAdv;
    }

    public final AuthResponse copy(String idToken, String accessToken, String refreshToken, String pkgSign, String deviceId, String host, Long accessTokenExp, Long refreshTokenExp, Long accessTokenRfAdv, Long refreshTokenRfAdv) {
        j.g(idToken, "idToken");
        j.g(accessToken, "accessToken");
        j.g(refreshToken, "refreshToken");
        j.g(pkgSign, "pkgSign");
        j.g(deviceId, "deviceId");
        j.g(host, "host");
        return new AuthResponse(idToken, accessToken, refreshToken, pkgSign, deviceId, host, accessTokenExp, refreshTokenExp, accessTokenRfAdv, refreshTokenRfAdv);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AuthResponse)) {
            return false;
        }
        AuthResponse authResponse = (AuthResponse) other;
        return j.b(this.idToken, authResponse.idToken) && j.b(this.accessToken, authResponse.accessToken) && j.b(this.refreshToken, authResponse.refreshToken) && j.b(this.pkgSign, authResponse.pkgSign) && j.b(this.deviceId, authResponse.deviceId) && j.b(this.host, authResponse.host) && j.b(this.accessTokenExp, authResponse.accessTokenExp) && j.b(this.refreshTokenExp, authResponse.refreshTokenExp) && j.b(this.accessTokenRfAdv, authResponse.accessTokenRfAdv) && j.b(this.refreshTokenRfAdv, authResponse.refreshTokenRfAdv);
    }

    public final String getAccessToken() {
        return this.accessToken;
    }

    public final Long getAccessTokenExp() {
        return this.accessTokenExp;
    }

    public final Long getAccessTokenRfAdv() {
        return this.accessTokenRfAdv;
    }

    public final String getBrand() {
        return this.brand;
    }

    public final String getCountry() {
        return this.country;
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final String getHost() {
        return this.host;
    }

    public final String getId() {
        return this.id;
    }

    public final String getIdToken() {
        return this.idToken;
    }

    public final String getIdc() {
        return this.idc;
    }

    public final String getPkgSign() {
        return this.pkgSign;
    }

    public final String getRefreshToken() {
        return this.refreshToken;
    }

    public final Long getRefreshTokenExp() {
        return this.refreshTokenExp;
    }

    public final Long getRefreshTokenRfAdv() {
        return this.refreshTokenRfAdv;
    }

    public int hashCode() {
        int iB = a.b(a.b(a.b(a.b(a.b(this.idToken.hashCode() * 31, 31, this.accessToken), 31, this.refreshToken), 31, this.pkgSign), 31, this.deviceId), 31, this.host);
        Long l4 = this.accessTokenExp;
        int iHashCode = (iB + (l4 == null ? 0 : l4.hashCode())) * 31;
        Long l10 = this.refreshTokenExp;
        int iHashCode2 = (iHashCode + (l10 == null ? 0 : l10.hashCode())) * 31;
        Long l11 = this.accessTokenRfAdv;
        int iHashCode3 = (iHashCode2 + (l11 == null ? 0 : l11.hashCode())) * 31;
        Long l12 = this.refreshTokenRfAdv;
        return iHashCode3 + (l12 != null ? l12.hashCode() : 0);
    }

    public final void setBrand(String str) {
        this.brand = str;
    }

    public final void setCountry(String str) {
        this.country = str;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setIdc(String str) {
        this.idc = str;
    }

    public String toString() {
        return "AuthResponse(idToken=" + this.idToken + ", accessToken=" + this.accessToken + ", refreshToken=" + this.refreshToken + ", pkgSign=" + this.pkgSign + ", deviceId=" + this.deviceId + ", host=" + this.host + ", accessTokenExp=" + this.accessTokenExp + ", refreshTokenExp=" + this.refreshTokenExp + ", accessTokenRfAdv=" + this.accessTokenRfAdv + ", refreshTokenRfAdv=" + this.refreshTokenRfAdv + ')';
    }

    public /* synthetic */ AuthResponse(String str, String str2, String str3, String str4, String str5, String str6, Long l4, Long l10, Long l11, Long l12, int i9, f fVar) {
        this(str, str2, str3, str4, str5, str6, (i9 & 64) != 0 ? null : l4, (i9 & 128) != 0 ? null : l10, (i9 & 256) != 0 ? null : l11, (i9 & 512) != 0 ? null : l12);
    }
}
