package com.platform.usercenter.sdk.teenageauth;

import android.content.Context;
import com.platform.usercenter.account.ams.apis.AcCallback;
import com.platform.usercenter.account.ams.apis.beans.AcApiResponse;

/* JADX INFO: loaded from: classes2.dex */
public interface AcITeenageVerifyAgent {
    int getVersionCode();

    String getVersionName();

    void startTeenageVerifyForResult(Context context, String str, String str2, AcCallback<AcApiResponse<AcTeenagerVerifyResult>> acCallback);
}
