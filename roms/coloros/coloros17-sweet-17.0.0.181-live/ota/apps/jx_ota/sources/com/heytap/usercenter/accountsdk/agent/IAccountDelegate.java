package com.heytap.usercenter.accountsdk.agent;

import com.heytap.usercenter.accountsdk.model.IpcAccountEntity;

/* JADX INFO: loaded from: classes.dex */
public interface IAccountDelegate {
    void clearCache();

    IpcAccountEntity ipcEntity(String str);

    boolean isLogin(String str);
}
