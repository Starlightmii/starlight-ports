package com.platform.usercenter.account.ams.clients;

import android.content.Context;
import com.platform.usercenter.account.ams.apis.AcCallback;
import com.platform.usercenter.account.ams.apis.beans.AcAccountToken;
import com.platform.usercenter.account.ams.apis.beans.AcApiResponse;
import com.platform.usercenter.account.ams.bean.AcLoginParam;
import com.platform.usercenter.account.ams.ipc.AcAccountInfo;
import com.platform.usercenter.account.ams.ipc.ResponseEnum;

/* JADX INFO: loaded from: classes2.dex */
public class AcAccountClientWrapper implements IAcAccountClient {
    private IAcAccountClient mClient;

    public AcAccountClientWrapper(IAcAccountClient iAcAccountClient) {
        setClient(iAcAccountClient);
    }

    @Override // com.platform.usercenter.account.ams.clients.IAcAccountClient
    public void getAccountInfo(AcCallback<AcApiResponse<AcAccountInfo>> acCallback) {
        IAcAccountClient iAcAccountClient = this.mClient;
        if (iAcAccountClient != null) {
            iAcAccountClient.getAccountInfo(acCallback);
        }
    }

    @Override // com.platform.usercenter.account.ams.clients.IAcAccountClient
    public AcApiResponse<AcAccountToken> getAccountToken() {
        IAcAccountClient iAcAccountClient = this.mClient;
        if (iAcAccountClient != null) {
            return iAcAccountClient.getAccountToken();
        }
        ResponseEnum responseEnum = ResponseEnum.ERROR_UNKNOWN_INNER_ERROR;
        return new AcApiResponse<>(responseEnum.getCode(), responseEnum.getRemark(), null);
    }

    @Override // com.platform.usercenter.account.ams.clients.IAcAccountClient
    public void getAccountTokenAsync(AcCallback<AcApiResponse<AcAccountToken>> acCallback) {
        IAcAccountClient iAcAccountClient = this.mClient;
        if (iAcAccountClient != null) {
            iAcAccountClient.getAccountTokenAsync(acCallback);
        }
    }

    @Override // com.platform.usercenter.account.ams.clients.IAcAccountClient
    public void getH5Token(AcCallback<AcApiResponse<AcAccountToken>> acCallback) {
        IAcAccountClient iAcAccountClient = this.mClient;
        if (iAcAccountClient != null) {
            iAcAccountClient.getH5Token(acCallback);
        }
    }

    @Override // com.platform.usercenter.account.ams.clients.IAcAccountClient
    public AcApiResponse<String> getId() {
        IAcAccountClient iAcAccountClient = this.mClient;
        if (iAcAccountClient != null) {
            return iAcAccountClient.getId();
        }
        ResponseEnum responseEnum = ResponseEnum.ERROR_UNKNOWN_INNER_ERROR;
        return new AcApiResponse<>(responseEnum.getCode(), responseEnum.getRemark(), "");
    }

    @Override // com.platform.usercenter.account.ams.clients.IAcAccountClient
    public void getSdkToken(AcCallback<AcApiResponse<AcAccountToken>> acCallback) {
        IAcAccountClient iAcAccountClient = this.mClient;
        if (iAcAccountClient != null) {
            iAcAccountClient.getSdkToken(acCallback);
        }
    }

    @Override // com.platform.usercenter.account.ams.clients.IAcAccountClient
    public boolean isTokenExist() {
        IAcAccountClient iAcAccountClient = this.mClient;
        if (iAcAccountClient != null) {
            return iAcAccountClient.isTokenExist();
        }
        return false;
    }

    @Override // com.platform.usercenter.account.ams.clients.IAcAccountClient
    public void login(Context context, boolean z10, AcCallback<AcApiResponse<AcAccountToken>> acCallback) {
        IAcAccountClient iAcAccountClient = this.mClient;
        if (iAcAccountClient != null) {
            iAcAccountClient.login(context, z10, acCallback);
        }
    }

    @Override // com.platform.usercenter.account.ams.clients.IAcAccountClient
    public void loginWithParam(Context context, boolean z10, AcLoginParam acLoginParam, AcCallback<AcApiResponse<AcAccountToken>> acCallback) {
        IAcAccountClient iAcAccountClient = this.mClient;
        if (iAcAccountClient != null) {
            iAcAccountClient.loginWithParam(context, z10, acLoginParam, acCallback);
        }
    }

    @Override // com.platform.usercenter.account.ams.clients.IAcAccountClient
    public void refreshToken(AcCallback<AcApiResponse<AcAccountToken>> acCallback) {
        IAcAccountClient iAcAccountClient = this.mClient;
        if (iAcAccountClient != null) {
            iAcAccountClient.refreshToken(acCallback);
        }
    }

    public void setClient(IAcAccountClient iAcAccountClient) {
        this.mClient = iAcAccountClient;
    }

    @Override // com.platform.usercenter.account.ams.clients.IAcAccountClient
    public boolean switchEnv(int i9, Boolean bool) {
        IAcAccountClient iAcAccountClient = this.mClient;
        if (iAcAccountClient != null) {
            return iAcAccountClient.switchEnv(i9, bool);
        }
        return false;
    }
}
