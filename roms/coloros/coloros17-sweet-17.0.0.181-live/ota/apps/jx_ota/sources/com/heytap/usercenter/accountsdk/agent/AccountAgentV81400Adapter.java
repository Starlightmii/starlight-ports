package com.heytap.usercenter.accountsdk.agent;

import android.database.Cursor;
import com.heytap.usercenter.accountsdk.e;
import com.heytap.usercenter.accountsdk.model.IpcAccountEntity;
import com.platform.usercenter.basic.annotation.Keep;

/* JADX INFO: loaded from: classes.dex */
@Keep
public class AccountAgentV81400Adapter extends e {
    private static final String TAG = "AccountAgentV81400Adapter";
    private final IAccountDelegate mAgent = new AccountAgentV81400();
    private final IAccountDelegate mAgentRm = new AccountAgentV80100();

    @Override // com.heytap.usercenter.accountsdk.e
    public IpcAccountEntity constructByCursor(Cursor cursor) {
        throw new UnsupportedOperationException("do not operator");
    }

    @Override // com.heytap.usercenter.accountsdk.e, com.heytap.usercenter.accountsdk.agent.IAccountDelegate
    public IpcAccountEntity ipcEntity(String str) {
        IpcAccountEntity ipcAccountEntityIpcEntity = this.mAgent.ipcEntity(str);
        return ipcAccountEntityIpcEntity != null ? ipcAccountEntityIpcEntity : this.mAgentRm.ipcEntity(str);
    }

    @Override // com.heytap.usercenter.accountsdk.e
    public String name() {
        return TAG;
    }

    @Override // com.heytap.usercenter.accountsdk.e
    public String queryAccountCondition() {
        throw new UnsupportedOperationException("do not operator");
    }

    @Override // com.heytap.usercenter.accountsdk.e
    public String[] queryProjection() {
        throw new UnsupportedOperationException("do not operator");
    }
}
