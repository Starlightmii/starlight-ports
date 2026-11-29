package com.heytap.usercenter.accountsdk;

import android.content.ContentProviderClient;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.heytap.usercenter.accountsdk.agent.IAccountDelegate;
import com.heytap.usercenter.accountsdk.model.IpcAccountEntity;
import com.heytap.usercenter.accountsdk.utils.UCAccountXor8Provider;
import com.platform.usercenter.BaseApp;
import com.platform.usercenter.tools.log.UCLogUtil;
import com.platform.usercenter.tools.os.Version;

/* JADX INFO: loaded from: classes.dex */
public abstract class e implements IAccountDelegate {
    public static final String[] ACCOUNT_PROJECTION = {"accountName", "authToken"};
    protected Uri ACCOUNT_URI;

    public ContentProviderClient acquireContentProviderClient(Context context) {
        this.ACCOUNT_URI = Uri.parse(UCAccountXor8Provider.getProviderUrlUsercenterOpOpenXor8() + "/DBAccountEntity");
        return Version.hasJellyBean() ? context.getContentResolver().acquireUnstableContentProviderClient(this.ACCOUNT_URI) : context.getContentResolver().acquireContentProviderClient(this.ACCOUNT_URI);
    }

    @Override // com.heytap.usercenter.accountsdk.agent.IAccountDelegate
    public void clearCache() {
    }

    public abstract IpcAccountEntity constructByCursor(Cursor cursor);

    /* JADX WARN: Code duplicated, block: B:37:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c1 A[PHI: r2 r9
      0x00c1: PHI (r2v9 com.heytap.usercenter.accountsdk.model.IpcAccountEntity) = 
      (r2v22 com.heytap.usercenter.accountsdk.model.IpcAccountEntity)
      (r2v23 com.heytap.usercenter.accountsdk.model.IpcAccountEntity)
     binds: [B:38:0x00bf, B:19:0x0066] A[DONT_GENERATE, DONT_INLINE]
      0x00c1: PHI (r9v6 android.content.ContentProviderClient) = (r9v5 android.content.ContentProviderClient), (r9v8 android.content.ContentProviderClient) binds: [B:38:0x00bf, B:19:0x0066] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:40:0x00c5 A[PHI: r2 r9
      0x00c5: PHI (r2v10 com.heytap.usercenter.accountsdk.model.IpcAccountEntity) = 
      (r2v20 com.heytap.usercenter.accountsdk.model.IpcAccountEntity)
      (r2v21 com.heytap.usercenter.accountsdk.model.IpcAccountEntity)
     binds: [B:38:0x00bf, B:19:0x0066] A[DONT_GENERATE, DONT_INLINE]
      0x00c5: PHI (r9v7 android.content.ContentProviderClient) = (r9v5 android.content.ContentProviderClient), (r9v8 android.content.ContentProviderClient) binds: [B:38:0x00bf, B:19:0x0066] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:43:0x00db  */
    /* JADX WARN: Code duplicated, block: B:44:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:56:0x0116  */
    /* JADX WARN: Code duplicated, block: B:58:0x011c  */
    /* JADX WARN: Code duplicated, block: B:59:0x0120  */
    /* JADX WARN: Code duplicated, block: B:61:0x0097 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x00f2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:? A[SYNTHETIC] */
    public IpcAccountEntity defaultIpcHandle(String str) throws Throwable {
        ContentProviderClient contentProviderClientAcquireContentProviderClient;
        Exception e3;
        Cursor cursorQuery;
        Throwable th;
        boolean z10;
        Context context = BaseApp.mContext;
        Cursor cursor = null;
        ipcAccountEntityConstructByCursor = null;
        ipcAccountEntityConstructByCursor = null;
        ipcAccountEntityConstructByCursor = null;
        IpcAccountEntity ipcAccountEntityConstructByCursor = null;
        try {
            contentProviderClientAcquireContentProviderClient = acquireContentProviderClient(context);
            try {
                cursorQuery = contentProviderClientAcquireContentProviderClient != null ? contentProviderClientAcquireContentProviderClient.query(this.ACCOUNT_URI, queryProjection(), queryAccountCondition(), null, null) : context.getContentResolver().query(this.ACCOUNT_URI, queryProjection(), queryAccountCondition(), null, null);
                try {
                    ipcAccountEntityConstructByCursor = constructByCursor(cursorQuery);
                    if (cursorQuery != null) {
                        try {
                            cursorQuery.close();
                        } catch (Exception e10) {
                            UCLogUtil.e("userCenterIpc", name() + " constructByCursor err2 = " + e10.getMessage());
                        }
                    }
                    if (contentProviderClientAcquireContentProviderClient != null) {
                        if (Version.hasN()) {
                            ipcAccountEntityConstructByCursor = ipcAccountEntityConstructByCursor;
                            ipcAccountEntityConstructByCursor = ipcAccountEntityConstructByCursor;
                            ipcAccountEntityConstructByCursor = ipcAccountEntityConstructByCursor;
                            ipcAccountEntityConstructByCursor = ipcAccountEntityConstructByCursor;
                            contentProviderClientAcquireContentProviderClient.close();
                        } else {
                            ipcAccountEntityConstructByCursor = ipcAccountEntityConstructByCursor;
                            ipcAccountEntityConstructByCursor = ipcAccountEntityConstructByCursor;
                            ipcAccountEntityConstructByCursor = ipcAccountEntityConstructByCursor;
                            ipcAccountEntityConstructByCursor = ipcAccountEntityConstructByCursor;
                            contentProviderClientAcquireContentProviderClient.release();
                        }
                    }
                } catch (Exception e11) {
                    e3 = e11;
                    try {
                        UCLogUtil.e("userCenterIpc", name() + " constructByCursor err = " + e3.getMessage());
                        if (cursorQuery != null) {
                            try {
                                cursorQuery.close();
                            } catch (Exception e12) {
                                UCLogUtil.e("userCenterIpc", name() + " constructByCursor err2 = " + e12.getMessage());
                            }
                        }
                        if (contentProviderClientAcquireContentProviderClient != null) {
                            if (Version.hasN()) {
                                ipcAccountEntityConstructByCursor = ipcAccountEntityConstructByCursor;
                                ipcAccountEntityConstructByCursor = ipcAccountEntityConstructByCursor;
                                ipcAccountEntityConstructByCursor = ipcAccountEntityConstructByCursor;
                                ipcAccountEntityConstructByCursor = ipcAccountEntityConstructByCursor;
                                contentProviderClientAcquireContentProviderClient.close();
                            }
                        }
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(name());
                        sb2.append(" constructByCursor = ");
                        if (ipcAccountEntityConstructByCursor == null) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        sb2.append(z10);
                        UCLogUtil.i("userCenterIpc", sb2.toString());
                        return ipcAccountEntityConstructByCursor;
                    } catch (Throwable th2) {
                        cursor = cursorQuery;
                        th = th2;
                        Cursor cursor2 = cursor;
                        th = th;
                        cursorQuery = cursor2;
                        if (cursorQuery != null) {
                            try {
                                cursorQuery.close();
                            } catch (Exception e13) {
                                UCLogUtil.e("userCenterIpc", name() + " constructByCursor err2 = " + e13.getMessage());
                            }
                        }
                        if (contentProviderClientAcquireContentProviderClient == null) {
                            throw th;
                        }
                        if (Version.hasN()) {
                            contentProviderClientAcquireContentProviderClient.close();
                            throw th;
                        }
                        contentProviderClientAcquireContentProviderClient.release();
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    if (contentProviderClientAcquireContentProviderClient == null) {
                        throw th;
                    }
                    if (Version.hasN()) {
                        contentProviderClientAcquireContentProviderClient.close();
                        throw th;
                    }
                    contentProviderClientAcquireContentProviderClient.release();
                    throw th;
                }
            } catch (Exception e14) {
                e = e14;
                ipcAccountEntityConstructByCursor = ipcAccountEntityConstructByCursor;
                e3 = e;
                cursorQuery = ipcAccountEntityConstructByCursor;
                UCLogUtil.e("userCenterIpc", name() + " constructByCursor err = " + e3.getMessage());
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                if (contentProviderClientAcquireContentProviderClient != null) {
                    if (Version.hasN()) {
                        ipcAccountEntityConstructByCursor = ipcAccountEntityConstructByCursor;
                        ipcAccountEntityConstructByCursor = ipcAccountEntityConstructByCursor;
                        ipcAccountEntityConstructByCursor = ipcAccountEntityConstructByCursor;
                        ipcAccountEntityConstructByCursor = ipcAccountEntityConstructByCursor;
                        contentProviderClientAcquireContentProviderClient.close();
                    } else {
                        ipcAccountEntityConstructByCursor = ipcAccountEntityConstructByCursor;
                        ipcAccountEntityConstructByCursor = ipcAccountEntityConstructByCursor;
                        ipcAccountEntityConstructByCursor = ipcAccountEntityConstructByCursor;
                        ipcAccountEntityConstructByCursor = ipcAccountEntityConstructByCursor;
                        contentProviderClientAcquireContentProviderClient.release();
                    }
                }
                StringBuilder sb3 = new StringBuilder();
                sb3.append(name());
                sb3.append(" constructByCursor = ");
                if (ipcAccountEntityConstructByCursor == null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                sb3.append(z10);
                UCLogUtil.i("userCenterIpc", sb3.toString());
                return ipcAccountEntityConstructByCursor;
            } catch (Throwable th4) {
                th = th4;
                cursor = ipcAccountEntityConstructByCursor;
                Cursor cursor3 = cursor;
                th = th;
                cursorQuery = cursor3;
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                if (contentProviderClientAcquireContentProviderClient == null) {
                    throw th;
                }
                if (Version.hasN()) {
                    contentProviderClientAcquireContentProviderClient.close();
                    throw th;
                }
                contentProviderClientAcquireContentProviderClient.release();
                throw th;
            }
        } catch (Exception e15) {
            e = e15;
            contentProviderClientAcquireContentProviderClient = null;
        } catch (Throwable th5) {
            th = th5;
            contentProviderClientAcquireContentProviderClient = null;
        }
        StringBuilder sb4 = new StringBuilder();
        sb4.append(name());
        sb4.append(" constructByCursor = ");
        if (ipcAccountEntityConstructByCursor == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        sb4.append(z10);
        UCLogUtil.i("userCenterIpc", sb4.toString());
        return ipcAccountEntityConstructByCursor;
    }

    @Override // com.heytap.usercenter.accountsdk.agent.IAccountDelegate
    public IpcAccountEntity ipcEntity(String str) throws Throwable {
        IpcAccountEntity ipcAccountEntityDefaultIpcHandle = defaultIpcHandle(str);
        if (ipcAccountEntityDefaultIpcHandle == null || TextUtils.isEmpty(ipcAccountEntityDefaultIpcHandle.authToken)) {
            return null;
        }
        return ipcAccountEntityDefaultIpcHandle;
    }

    @Override // com.heytap.usercenter.accountsdk.agent.IAccountDelegate
    public boolean isLogin(String str) throws Throwable {
        IpcAccountEntity ipcAccountEntityIpcEntity = ipcEntity(str);
        return (ipcAccountEntityIpcEntity == null || TextUtils.isEmpty(ipcAccountEntityIpcEntity.accountName) || TextUtils.isEmpty(ipcAccountEntityIpcEntity.authToken)) ? false : true;
    }

    public abstract String name();

    public abstract String queryAccountCondition();

    public abstract String[] queryProjection();
}
