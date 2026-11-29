package com.heytap.usercenter.accountsdk.http;

import androidx.lifecycle.g0;
import ch.o;
import com.heytap.usercenter.accountsdk.model.BasicUserInfo;
import com.platform.usercenter.basic.core.mvvm.CoreResponse;

/* JADX INFO: loaded from: classes.dex */
public interface UCServiceApi {
    @o("api/profile/v8.0/sdk/basic-info")
    g0 queryUserBasicInfo(@ch.a AccountBasicParam accountBasicParam);

    @o("api/profile/v8.0/sdk/basic-info")
    retrofit2.c<CoreResponse<BasicUserInfo>> reqSignInAccount(@ch.a AccountBasicParam accountBasicParam);
}
