package com.platform.usercenter.account.ams.apis.beans;

import androidx.annotation.Keep;
import dc.a;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Keep
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000fJ^\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u001eJ\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0011\u0010\u000fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0014\u0010\u000fR\u0015\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0015\u0010\u000f¨\u0006%"}, d2 = {"Lcom/platform/usercenter/account/ams/apis/beans/AcTokenBean;", "", "idToken", "", "accessToken", "refreshToken", "accessTokenExp", "", "refreshTokenExp", "accessTokenRfAdv", "refreshTokenRfAdv", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)V", "getAccessToken", "()Ljava/lang/String;", "getAccessTokenExp", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getAccessTokenRfAdv", "getIdToken", "getRefreshToken", "getRefreshTokenExp", "getRefreshTokenRfAdv", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)Lcom/platform/usercenter/account/ams/apis/beans/AcTokenBean;", "equals", "", "other", "hashCode", "", "toString", "account-sdk-service-base_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class AcTokenBean {
    private final String accessToken;
    private final Long accessTokenExp;
    private final Long accessTokenRfAdv;
    private final String idToken;
    private final String refreshToken;
    private final Long refreshTokenExp;
    private final Long refreshTokenRfAdv;

    public AcTokenBean(String str, String accessToken, String refreshToken, Long l4, Long l10, Long l11, Long l12) {
        j.g(accessToken, "accessToken");
        j.g(refreshToken, "refreshToken");
        this.idToken = str;
        this.accessToken = accessToken;
        this.refreshToken = refreshToken;
        this.accessTokenExp = l4;
        this.refreshTokenExp = l10;
        this.accessTokenRfAdv = l11;
        this.refreshTokenRfAdv = l12;
    }

    public static /* synthetic */ AcTokenBean copy$default(AcTokenBean acTokenBean, String str, String str2, String str3, Long l4, Long l10, Long l11, Long l12, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            str = acTokenBean.idToken;
        }
        if ((i9 & 2) != 0) {
            str2 = acTokenBean.accessToken;
        }
        String str4 = str2;
        if ((i9 & 4) != 0) {
            str3 = acTokenBean.refreshToken;
        }
        String str5 = str3;
        if ((i9 & 8) != 0) {
            l4 = acTokenBean.accessTokenExp;
        }
        Long l13 = l4;
        if ((i9 & 16) != 0) {
            l10 = acTokenBean.refreshTokenExp;
        }
        Long l14 = l10;
        if ((i9 & 32) != 0) {
            l11 = acTokenBean.accessTokenRfAdv;
        }
        Long l15 = l11;
        if ((i9 & 64) != 0) {
            l12 = acTokenBean.refreshTokenRfAdv;
        }
        return acTokenBean.copy(str, str4, str5, l13, l14, l15, l12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getIdToken() {
        return this.idToken;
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
    public final Long getAccessTokenExp() {
        return this.accessTokenExp;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Long getRefreshTokenExp() {
        return this.refreshTokenExp;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Long getAccessTokenRfAdv() {
        return this.accessTokenRfAdv;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Long getRefreshTokenRfAdv() {
        return this.refreshTokenRfAdv;
    }

    public final AcTokenBean copy(String idToken, String accessToken, String refreshToken, Long accessTokenExp, Long refreshTokenExp, Long accessTokenRfAdv, Long refreshTokenRfAdv) {
        j.g(accessToken, "accessToken");
        j.g(refreshToken, "refreshToken");
        return new AcTokenBean(idToken, accessToken, refreshToken, accessTokenExp, refreshTokenExp, accessTokenRfAdv, refreshTokenRfAdv);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AcTokenBean)) {
            return false;
        }
        AcTokenBean acTokenBean = (AcTokenBean) other;
        return j.b(this.idToken, acTokenBean.idToken) && j.b(this.accessToken, acTokenBean.accessToken) && j.b(this.refreshToken, acTokenBean.refreshToken) && j.b(this.accessTokenExp, acTokenBean.accessTokenExp) && j.b(this.refreshTokenExp, acTokenBean.refreshTokenExp) && j.b(this.accessTokenRfAdv, acTokenBean.accessTokenRfAdv) && j.b(this.refreshTokenRfAdv, acTokenBean.refreshTokenRfAdv);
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

    public final String getIdToken() {
        return this.idToken;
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
        String str = this.idToken;
        int iB = a.b(a.b((str == null ? 0 : str.hashCode()) * 31, 31, this.accessToken), 31, this.refreshToken);
        Long l4 = this.accessTokenExp;
        int iHashCode = (iB + (l4 == null ? 0 : l4.hashCode())) * 31;
        Long l10 = this.refreshTokenExp;
        int iHashCode2 = (iHashCode + (l10 == null ? 0 : l10.hashCode())) * 31;
        Long l11 = this.accessTokenRfAdv;
        int iHashCode3 = (iHashCode2 + (l11 == null ? 0 : l11.hashCode())) * 31;
        Long l12 = this.refreshTokenRfAdv;
        return iHashCode3 + (l12 != null ? l12.hashCode() : 0);
    }

    public String toString() {
        return "AcTokenBean(idToken=" + this.idToken + ", accessToken=" + this.accessToken + ", refreshToken=" + this.refreshToken + ", accessTokenExp=" + this.accessTokenExp + ", refreshTokenExp=" + this.refreshTokenExp + ", accessTokenRfAdv=" + this.accessTokenRfAdv + ", refreshTokenRfAdv=" + this.refreshTokenRfAdv + ')';
    }
}
