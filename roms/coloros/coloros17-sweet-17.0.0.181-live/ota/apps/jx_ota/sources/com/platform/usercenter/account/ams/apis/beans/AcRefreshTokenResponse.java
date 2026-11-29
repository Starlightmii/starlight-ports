package com.platform.usercenter.account.ams.apis.beans;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/platform/usercenter/account/ams/apis/beans/AcRefreshTokenResponse;", "", "v3TokenResp", "Lcom/platform/usercenter/account/ams/apis/beans/AcTokenBean;", "(Lcom/platform/usercenter/account/ams/apis/beans/AcTokenBean;)V", "getV3TokenResp", "()Lcom/platform/usercenter/account/ams/apis/beans/AcTokenBean;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "account-sdk-service-base_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class AcRefreshTokenResponse {
    private final AcTokenBean v3TokenResp;

    public AcRefreshTokenResponse(AcTokenBean acTokenBean) {
        this.v3TokenResp = acTokenBean;
    }

    public static /* synthetic */ AcRefreshTokenResponse copy$default(AcRefreshTokenResponse acRefreshTokenResponse, AcTokenBean acTokenBean, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            acTokenBean = acRefreshTokenResponse.v3TokenResp;
        }
        return acRefreshTokenResponse.copy(acTokenBean);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AcTokenBean getV3TokenResp() {
        return this.v3TokenResp;
    }

    public final AcRefreshTokenResponse copy(AcTokenBean v3TokenResp) {
        return new AcRefreshTokenResponse(v3TokenResp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof AcRefreshTokenResponse) && j.b(this.v3TokenResp, ((AcRefreshTokenResponse) other).v3TokenResp);
    }

    public final AcTokenBean getV3TokenResp() {
        return this.v3TokenResp;
    }

    public int hashCode() {
        AcTokenBean acTokenBean = this.v3TokenResp;
        if (acTokenBean == null) {
            return 0;
        }
        return acTokenBean.hashCode();
    }

    public String toString() {
        return "AcRefreshTokenResponse(v3TokenResp=" + this.v3TokenResp + ')';
    }
}
