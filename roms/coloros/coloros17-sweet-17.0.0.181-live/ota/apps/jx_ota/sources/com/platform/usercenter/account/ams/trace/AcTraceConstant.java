package com.platform.usercenter.account.ams.trace;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0014\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/platform/usercenter/account/ams/trace/AcTraceConstant;", "", "()V", "EVENT_END", "", "EVENT_START", "FIRST_LOG_PARENT_ID", "METHOD_ID_AUTH_API_REQUEST", "METHOD_ID_AUTH_API_RESPONSE", "METHOD_ID_BINDER_DEPTH", "METHOD_ID_INNER_LOGIN_REQUEST", "METHOD_ID_INNER_LOGIN_RESPONSE", "METHOD_ID_IPC_REQUEST", "METHOD_ID_IPC_RESPONSE", "METHOD_ID_NETWORK_RESPONSE", "METHOD_ID_OAUTH_AGENT_REQUEST", "METHOD_ID_OAUTH_AGENT_RESPONSE", "METHOD_ID_OAUTH_MANAGER_AUTH", "METHOD_ID_OAUTH_MANAGER_RESPONSE", "METHOD_ID_REFRESH_API_REQUEST", "METHOD_ID_REFRESH_API_RESPONSE", "METHOD_ID_REFRESH_TOKEN_REQUEST", "METHOD_ID_REFRESH_TOKEN_RESPONSE", "METHOD_ID_REQUIRE_BINDER", "account-sdk-service-base_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AcTraceConstant {
    public static final String EVENT_END = "end";
    public static final String EVENT_START = "start";
    public static final String FIRST_LOG_PARENT_ID = "0";
    public static final AcTraceConstant INSTANCE = new AcTraceConstant();
    public static final String METHOD_ID_AUTH_API_REQUEST = "AcAuthApi_request";
    public static final String METHOD_ID_AUTH_API_RESPONSE = "AcAuthApi_response";
    public static final String METHOD_ID_BINDER_DEPTH = "AcBinderProvider_binder_depth";
    public static final String METHOD_ID_INNER_LOGIN_REQUEST = "AcInnerAccountClient_login";
    public static final String METHOD_ID_INNER_LOGIN_RESPONSE = "AcInnerAccountClient_login_response";
    public static final String METHOD_ID_IPC_REQUEST = "AcRequestHelper_requestIpc";
    public static final String METHOD_ID_IPC_RESPONSE = "AcRequestHelper_ipcResponse";
    public static final String METHOD_ID_NETWORK_RESPONSE = "AcRequestHelper_networkResponse";
    public static final String METHOD_ID_OAUTH_AGENT_REQUEST = "OAuthAgentV100_request";
    public static final String METHOD_ID_OAUTH_AGENT_RESPONSE = "OAuthAgentV100_response";
    public static final String METHOD_ID_OAUTH_MANAGER_AUTH = "AcOAuthManager_auth";
    public static final String METHOD_ID_OAUTH_MANAGER_RESPONSE = "AcOAuthManager_auth_response";
    public static final String METHOD_ID_REFRESH_API_REQUEST = "AcRefreshTokenApi_request";
    public static final String METHOD_ID_REFRESH_API_RESPONSE = "AcRefreshTokenApi_response";
    public static final String METHOD_ID_REFRESH_TOKEN_REQUEST = "AcInnerAccountClient_refreshToken";
    public static final String METHOD_ID_REFRESH_TOKEN_RESPONSE = "AcInnerAccountClient_refreshToken_response";
    public static final String METHOD_ID_REQUIRE_BINDER = "AcBinderProvider_requireBinder";

    private AcTraceConstant() {
    }
}
