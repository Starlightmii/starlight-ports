package com.platform.usercenter.account.ams.ipc;

import androidx.annotation.Keep;
import androidx.view.e;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Keep
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/platform/usercenter/account/ams/ipc/OAuthResponse;", "", "authCode", "", "state", "(Ljava/lang/String;Ljava/lang/String;)V", "getAuthCode", "()Ljava/lang/String;", "getState", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "account-service-ipc_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class OAuthResponse {
    private final String authCode;
    private final String state;

    public OAuthResponse(String authCode, String state) {
        j.g(authCode, "authCode");
        j.g(state, "state");
        this.authCode = authCode;
        this.state = state;
    }

    public static /* synthetic */ OAuthResponse copy$default(OAuthResponse oAuthResponse, String str, String str2, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            str = oAuthResponse.authCode;
        }
        if ((i9 & 2) != 0) {
            str2 = oAuthResponse.state;
        }
        return oAuthResponse.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAuthCode() {
        return this.authCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getState() {
        return this.state;
    }

    public final OAuthResponse copy(String authCode, String state) {
        j.g(authCode, "authCode");
        j.g(state, "state");
        return new OAuthResponse(authCode, state);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OAuthResponse)) {
            return false;
        }
        OAuthResponse oAuthResponse = (OAuthResponse) other;
        return j.b(this.authCode, oAuthResponse.authCode) && j.b(this.state, oAuthResponse.state);
    }

    public final String getAuthCode() {
        return this.authCode;
    }

    public final String getState() {
        return this.state;
    }

    public int hashCode() {
        return this.state.hashCode() + (this.authCode.hashCode() * 31);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("OAuthResponse(authCode=");
        sb2.append(this.authCode);
        sb2.append(", state=");
        return e.o(sb2, this.state, ')');
    }
}
