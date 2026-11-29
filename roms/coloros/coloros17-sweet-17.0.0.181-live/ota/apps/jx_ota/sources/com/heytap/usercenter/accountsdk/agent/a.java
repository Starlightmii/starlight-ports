package com.heytap.usercenter.accountsdk.agent;

import android.text.TextUtils;
import android.util.Log;
import com.heytap.usercenter.accountsdk.helper.AccountHelper;
import com.heytap.usercenter.accountsdk.model.IpcAccountEntity;
import com.platform.usercenter.BaseApp;

/* JADX INFO: loaded from: classes.dex */
public class a implements IAccountDelegate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static a f7171a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile long f7172b = -1;
    private volatile IpcAccountEntity c;
    private int d;

    public static synchronized IAccountDelegate a() {
        try {
            if (f7171a == null) {
                f7171a = new a();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f7171a;
    }

    private IAccountDelegate b() {
        if (this.d == 0) {
            this.d = AccountHelper.getUserCenterVersionCode(BaseApp.mContext);
        }
        if (AccountHelper.isNewAccountPackage(BaseApp.mContext) || AccountHelper.isOPSAccountPackage(BaseApp.mContext)) {
            return new AccountAgentAdapter();
        }
        int i9 = this.d;
        Log.i("userCenterIpc", "uc version is " + i9);
        if (i9 >= 81400) {
            return new AccountAgentV81400Adapter();
        }
        if (i9 >= 80100) {
            return new AccountAgentV80100();
        }
        if (i9 >= 70300) {
            return new AccountAgentV70300Adapter();
        }
        if (i9 >= 574) {
            return new AccountAgentV574();
        }
        if (i9 >= 420) {
            return new AccountAgentV420();
        }
        if (i9 >= 331) {
            return new AccountAgentV331();
        }
        if (i9 >= 320) {
            return new AccountAgentV320();
        }
        return i9 >= 300 ? new AccountAgentV300() : new AccountAgentBefore300();
    }

    @Override // com.heytap.usercenter.accountsdk.agent.IAccountDelegate
    public void clearCache() {
        this.d = 0;
        this.f7172b = -1L;
        this.c = null;
        Log.i("userCenterIpc", "clean cache success");
    }

    @Override // com.heytap.usercenter.accountsdk.agent.IAccountDelegate
    public IpcAccountEntity ipcEntity(String str) {
        return a(str);
    }

    @Override // com.heytap.usercenter.accountsdk.agent.IAccountDelegate
    public boolean isLogin(String str) {
        if (this.d == 0) {
            this.d = AccountHelper.getUserCenterVersionCode(BaseApp.mContext);
        }
        if (this.d < 300) {
            return new AccountAgentBefore300().isLogin(str);
        }
        IpcAccountEntity ipcAccountEntityA = a(str);
        return (ipcAccountEntityA == null || TextUtils.isEmpty(ipcAccountEntityA.accountName) || TextUtils.isEmpty(ipcAccountEntityA.authToken)) ? false : true;
    }

    private IpcAccountEntity a(String str) {
        if (this.d >= 300 && this.c != null && this.f7172b != -1 && System.currentTimeMillis() - this.f7172b <= 180000) {
            Log.i("userCenterIpc", "ipc data cache");
            return this.c;
        }
        Log.i("userCenterIpc", "get ipc remote data");
        clearCache();
        IpcAccountEntity ipcAccountEntityIpcEntity = b().ipcEntity(str);
        if (ipcAccountEntityIpcEntity != null) {
            this.f7172b = System.currentTimeMillis() + 180000;
            this.c = ipcAccountEntityIpcEntity;
        }
        return ipcAccountEntityIpcEntity;
    }
}
