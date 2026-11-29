package com.platform.usercenter.account.ams.ipc;

import androidx.annotation.Keep;
import com.heytap.mcssdk.mode.CommandMessage;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Keep
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0017\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u000eR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\f¨\u0006\u0011"}, d2 = {"Lcom/platform/usercenter/account/ams/ipc/AuthRequestBean;", "", "appId", "", CommandMessage.APP_KEY, "isForeground", "", "isShowPage", "state", "scope", "(Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;)V", "getAppId", "()Ljava/lang/String;", "getAppKey", "()Z", "getScope", "getState", "account-service-ipc_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class AuthRequestBean {
    private final String appId;
    private final String appKey;
    private final boolean isForeground;
    private final boolean isShowPage;
    private final String scope;
    private final String state;

    public AuthRequestBean(String appId, String appKey, boolean z10, boolean z11, String str, String str2) {
        j.g(appId, "appId");
        j.g(appKey, "appKey");
        this.appId = appId;
        this.appKey = appKey;
        this.isForeground = z10;
        this.isShowPage = z11;
        this.state = str;
        this.scope = str2;
    }

    public final String getAppId() {
        return this.appId;
    }

    public final String getAppKey() {
        return this.appKey;
    }

    public final String getScope() {
        return this.scope;
    }

    public final String getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: isForeground, reason: from getter */
    public final boolean getIsForeground() {
        return this.isForeground;
    }

    /* JADX INFO: renamed from: isShowPage, reason: from getter */
    public final boolean getIsShowPage() {
        return this.isShowPage;
    }

    public /* synthetic */ AuthRequestBean(String str, String str2, boolean z10, boolean z11, String str3, String str4, int i9, f fVar) {
        this(str, str2, z10, z11, (i9 & 16) != 0 ? null : str3, (i9 & 32) != 0 ? null : str4);
    }
}
