package com.platform.usercenter.account.ams.clients;

import android.content.Context;
import com.platform.usercenter.account.ams.apis.AcCallback;
import com.platform.usercenter.account.ams.apis.beans.AcAccountToken;
import com.platform.usercenter.account.ams.apis.beans.AcApiResponse;
import com.platform.usercenter.account.ams.bean.AcLoginParam;
import com.platform.usercenter.account.ams.ipc.AcAccountInfo;
import com.platform.usercenter.common.util.AcLogUtil;

/* JADX INFO: loaded from: classes2.dex */
public interface IAcAccountClient {
    public static final String TAG = "IAcAccountClient";

    void getAccountInfo(AcCallback<AcApiResponse<AcAccountInfo>> acCallback);

    AcApiResponse<AcAccountToken> getAccountToken();

    void getAccountTokenAsync(AcCallback<AcApiResponse<AcAccountToken>> acCallback);

    void getH5Token(AcCallback<AcApiResponse<AcAccountToken>> acCallback);

    @Deprecated
    AcApiResponse<String> getId();

    void getSdkToken(AcCallback<AcApiResponse<AcAccountToken>> acCallback);

    boolean isTokenExist();

    void login(Context context, boolean z10, AcCallback<AcApiResponse<AcAccountToken>> acCallback);

    default void loginWithParam(Context context, boolean z10, AcLoginParam acLoginParam, AcCallback<AcApiResponse<AcAccountToken>> acCallback) {
        AcLogUtil.i(TAG, "loginWithParam default method invoked");
        login(context, z10, acCallback);
    }

    void refreshToken(AcCallback<AcApiResponse<AcAccountToken>> acCallback);

    boolean switchEnv(int i9, Boolean bool);
}
