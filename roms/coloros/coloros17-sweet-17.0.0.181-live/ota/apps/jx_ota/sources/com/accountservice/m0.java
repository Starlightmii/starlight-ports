package com.accountservice;

import com.platform.account.net.netrequest.annotation.NoDynamicHost;
import com.platform.account.net.netrequest.uc.CoreResponse;
import com.platform.usercenter.account.ams.apis.beans.AcRefreshTokenResponse;
import com.platform.usercenter.account.ams.apis.beans.RefreshTokenRequest;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public interface m0 {
    @ch.o("api/token/refresh")
    @NoDynamicHost
    retrofit2.c<CoreResponse<AcRefreshTokenResponse>> a(@ch.j Map<String, String> map, @ch.a RefreshTokenRequest refreshTokenRequest);
}
