package com.accountservice;

import android.content.Context;
import com.platform.usercenter.account.ams.apis.beans.AcApiResponse;
import com.platform.usercenter.account.ams.apis.beans.FileConstants;
import com.platform.usercenter.account.ams.ipc.AuthResponse;
import com.platform.usercenter.account.ams.ipc.ResponseEnum;
import com.platform.usercenter.common.util.AcLogUtil;
import com.platform.usercenter.common.util.AcRequestHelper;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f2986a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Deprecated
    public static p f2987b;

    public static final class a {
    }

    public AcApiResponse<AuthResponse> a(Context context, String appId) {
        kotlin.jvm.internal.j.g(context, "context");
        kotlin.jvm.internal.j.g(appId, "appId");
        AuthResponse authResponse = (AuthResponse) AcRequestHelper.a(context, FileConstants.AUTH_SP_NAME, appId, AuthResponse.class, false, 16);
        StringBuilder sbA = g.a("getLocalAuthResponse cache is null ? ");
        sbA.append(authResponse == null);
        AcLogUtil.i("AcAuthApi", sbA.toString());
        if (authResponse != null) {
            return new AcApiResponse<>(ResponseEnum.SUCCESS.getCode(), null, authResponse, 2, null);
        }
        ResponseEnum responseEnum = ResponseEnum.ERROR_NOT_AUTH;
        return new AcApiResponse<>(responseEnum.getCode(), responseEnum.getRemark(), null, 4, null);
    }
}
