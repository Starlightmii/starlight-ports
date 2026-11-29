package com.platform.usercenter.sdk.verifysystembasic;

import android.app.Activity;
import com.platform.usercenter.sdk.verifysystembasic.callback.VerifySysCallBack;
import com.platform.usercenter.sdk.verifysystembasic.data.VerifyParam;

/* JADX INFO: loaded from: classes2.dex */
public interface AcIVerifyAgent {
    int getVersionCode();

    String getVersionName();

    void startVerifyForResult(Activity activity, VerifyParam verifyParam, VerifySysCallBack verifySysCallBack);
}
