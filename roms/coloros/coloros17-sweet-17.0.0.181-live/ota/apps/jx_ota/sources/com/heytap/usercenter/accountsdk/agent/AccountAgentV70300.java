package com.heytap.usercenter.accountsdk.agent;

import android.content.ContentProviderClient;
import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import com.heytap.usercenter.accountsdk.e;
import com.heytap.usercenter.accountsdk.model.IpcAccountEntity;
import com.platform.usercenter.BaseApp;
import com.platform.usercenter.basic.annotation.Keep;
import com.platform.usercenter.tools.log.UCLogUtil;

/* JADX INFO: loaded from: classes.dex */
@Keep
public class AccountAgentV70300 extends e {
    private static final String TAG = "AccountAgentV70300";
    private final String[] queryTokenFields = new String[2];
    private final String[] queryUserFields;

    public AccountAgentV70300() {
        String[] strArr = {"accountName", "authToken"};
        String[] strArr2 = {"showUserName", "isNeed2Bind", "isNameModified", "ssoid", "avatar", "country"};
        int i9 = 0;
        for (int i10 = 0; i10 < 2; i10++) {
            this.queryTokenFields[i9] = strArr[i10];
            i9++;
        }
        this.queryUserFields = new String[6];
        int i11 = 0;
        for (int i12 = 0; i12 < 6; i12++) {
            this.queryUserFields[i11] = strArr2[i12];
            i11++;
        }
    }

    private void transCursorByToken(Cursor cursor, IpcAccountEntity ipcAccountEntity) {
        if (cursor.getCount() >= 1) {
            cursor.moveToFirst();
            ipcAccountEntity.accountName = cursor.getString(cursor.getColumnIndex(this.queryTokenFields[0]));
            ipcAccountEntity.authToken = cursor.getString(cursor.getColumnIndex(this.queryTokenFields[1]));
        }
    }

    private void transCursorByUserInfo(Cursor cursor, IpcAccountEntity ipcAccountEntity) {
        if (cursor.getCount() >= 1) {
            cursor.moveToFirst();
            ipcAccountEntity.showUserName = cursor.getString(cursor.getColumnIndex(this.queryUserFields[0]));
            ipcAccountEntity.isNeed2Bind = cursor.getInt(cursor.getColumnIndex(this.queryUserFields[1])) == 1;
            ipcAccountEntity.isNameModified = cursor.getInt(cursor.getColumnIndex(this.queryUserFields[2])) == 1;
            ipcAccountEntity.ssoid = cursor.getString(cursor.getColumnIndex(this.queryUserFields[3]));
            ipcAccountEntity.avatar = cursor.getString(cursor.getColumnIndex(this.queryUserFields[4]));
            ipcAccountEntity.country = cursor.getString(cursor.getColumnIndex(this.queryUserFields[5]));
        }
    }

    @Override // com.heytap.usercenter.accountsdk.e
    public IpcAccountEntity constructByCursor(Cursor cursor) {
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0100 A[PHI: r6 r12
      0x0100: PHI (r6v2 ??) = (r6v1 ??), (r6v6 ??) binds: [B:50:0x00fe, B:28:0x009f] A[DONT_GENERATE, DONT_INLINE]
      0x0100: PHI (r12v7 android.content.ContentProviderClient) = (r12v6 android.content.ContentProviderClient), (r12v9 android.content.ContentProviderClient) binds: [B:50:0x00fe, B:28:0x009f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:53:0x0105  */
    /* JADX WARN: Code duplicated, block: B:56:0x010e  */
    /* JADX WARN: Code duplicated, block: B:59:0x0122  */
    /* JADX WARN: Code duplicated, block: B:60:0x0124  */
    /* JADX WARN: Code duplicated, block: B:72:0x015c  */
    /* JADX WARN: Code duplicated, block: B:84:0x00db A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x0137 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:? A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r20v0, types: [com.heytap.usercenter.accountsdk.agent.AccountAgentV70300, com.heytap.usercenter.accountsdk.e] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5, types: [com.heytap.usercenter.accountsdk.model.IpcAccountEntity] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r5v9, types: [com.heytap.usercenter.accountsdk.model.IpcAccountEntity] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [com.heytap.usercenter.accountsdk.model.IpcAccountEntity] */
    /* JADX WARN: Type inference failed for: r6v6, types: [com.heytap.usercenter.accountsdk.model.IpcAccountEntity] */
    /* JADX WARN: Type inference failed for: r6v9 */
    @Override // com.heytap.usercenter.accountsdk.e, com.heytap.usercenter.accountsdk.agent.IAccountDelegate
    public IpcAccountEntity ipcEntity(String str) throws Throwable {
        ContentProviderClient contentProviderClientAcquireContentProviderClient;
        ?? ipcAccountEntity;
        Cursor cursorQuery;
        ?? r6;
        Throwable th;
        ?? r10;
        boolean z10;
        Cursor cursorQuery2;
        Context context = BaseApp.mContext;
        ?? r11 = 0;
        r11 = 0;
        try {
            try {
                ipcAccountEntity = new IpcAccountEntity();
                try {
                    contentProviderClientAcquireContentProviderClient = acquireContentProviderClient(context);
                    try {
                        try {
                            try {
                                if (contentProviderClientAcquireContentProviderClient != null) {
                                    cursorQuery = contentProviderClientAcquireContentProviderClient.query(this.ACCOUNT_URI, this.queryTokenFields, queryAccountCondition(), null, null);
                                    transCursorByToken(cursorQuery, ipcAccountEntity);
                                    cursorQuery2 = contentProviderClientAcquireContentProviderClient.query(this.ACCOUNT_URI, this.queryUserFields, queryAccountCondition(), null, null);
                                    r6 = ipcAccountEntity;
                                } else {
                                    cursorQuery = context.getContentResolver().query(this.ACCOUNT_URI, this.queryTokenFields, queryAccountCondition(), null, null);
                                    IpcAccountEntity ipcAccountEntity2 = new IpcAccountEntity();
                                    try {
                                        transCursorByToken(cursorQuery, ipcAccountEntity2);
                                        cursorQuery2 = context.getContentResolver().query(this.ACCOUNT_URI, this.queryUserFields, queryAccountCondition(), null, null);
                                        r6 = ipcAccountEntity2;
                                    } catch (Exception e3) {
                                        e = e3;
                                        ipcAccountEntity = ipcAccountEntity2;
                                        r6 = ipcAccountEntity;
                                        ipcAccountEntity = cursorQuery;
                                        try {
                                            UCLogUtil.e("userCenterIpc", name() + " constructByCursor err = " + e.getMessage());
                                            if (ipcAccountEntity != 0) {
                                                try {
                                                    ipcAccountEntity.close();
                                                } catch (Exception e10) {
                                                    UCLogUtil.e("userCenterIpc", name() + " constructByCursor err2 = " + e10.getMessage());
                                                }
                                            }
                                            if (contentProviderClientAcquireContentProviderClient != null) {
                                                contentProviderClientAcquireContentProviderClient.close();
                                            }
                                            if (r6 == 0) {
                                            }
                                            StringBuilder sb2 = new StringBuilder();
                                            sb2.append(name());
                                            sb2.append(" constructByCursor = ");
                                            if (r10 == 0) {
                                                z10 = true;
                                            } else {
                                                z10 = false;
                                            }
                                            sb2.append(z10);
                                            UCLogUtil.i("userCenterIpc", sb2.toString());
                                            return r10;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            r11 = ipcAccountEntity;
                                            ipcAccountEntity = r11;
                                            th = th;
                                            if (ipcAccountEntity != 0) {
                                                try {
                                                    ipcAccountEntity.close();
                                                } catch (Exception e11) {
                                                    UCLogUtil.e("userCenterIpc", name() + " constructByCursor err2 = " + e11.getMessage());
                                                }
                                            }
                                            if (contentProviderClientAcquireContentProviderClient != null) {
                                                throw th;
                                            }
                                            contentProviderClientAcquireContentProviderClient.close();
                                            throw th;
                                        }
                                    }
                                }
                                ipcAccountEntity = cursorQuery2;
                                try {
                                    transCursorByUserInfo(ipcAccountEntity, r6);
                                    if (ipcAccountEntity != 0) {
                                        try {
                                            ipcAccountEntity.close();
                                        } catch (Exception e12) {
                                            UCLogUtil.e("userCenterIpc", name() + " constructByCursor err2 = " + e12.getMessage());
                                        }
                                    }
                                    if (contentProviderClientAcquireContentProviderClient != null) {
                                        contentProviderClientAcquireContentProviderClient.close();
                                    }
                                } catch (Exception e13) {
                                    e = e13;
                                    UCLogUtil.e("userCenterIpc", name() + " constructByCursor err = " + e.getMessage());
                                    if (ipcAccountEntity != 0) {
                                        ipcAccountEntity.close();
                                    }
                                    if (contentProviderClientAcquireContentProviderClient != null) {
                                        contentProviderClientAcquireContentProviderClient.close();
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    th = th;
                                    if (ipcAccountEntity != 0) {
                                        ipcAccountEntity.close();
                                    }
                                    if (contentProviderClientAcquireContentProviderClient != null) {
                                        throw th;
                                    }
                                    contentProviderClientAcquireContentProviderClient.close();
                                    throw th;
                                }
                            } catch (Exception e14) {
                                e = e14;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            r11 = cursorQuery;
                            ipcAccountEntity = r11;
                            th = th;
                            if (ipcAccountEntity != 0) {
                                ipcAccountEntity.close();
                            }
                            if (contentProviderClientAcquireContentProviderClient != null) {
                                throw th;
                            }
                            contentProviderClientAcquireContentProviderClient.close();
                            throw th;
                        }
                    } catch (Exception e15) {
                        e = e15;
                        cursorQuery = null;
                    } catch (Throwable th5) {
                        th = th5;
                        ipcAccountEntity = r11;
                        th = th;
                        if (ipcAccountEntity != 0) {
                            ipcAccountEntity.close();
                        }
                        if (contentProviderClientAcquireContentProviderClient != null) {
                            throw th;
                        }
                        contentProviderClientAcquireContentProviderClient.close();
                        throw th;
                    }
                } catch (Exception e16) {
                    e = e16;
                    contentProviderClientAcquireContentProviderClient = null;
                    ipcAccountEntity = ipcAccountEntity;
                    cursorQuery = contentProviderClientAcquireContentProviderClient;
                    r6 = ipcAccountEntity;
                    ipcAccountEntity = cursorQuery;
                    UCLogUtil.e("userCenterIpc", name() + " constructByCursor err = " + e.getMessage());
                    if (ipcAccountEntity != 0) {
                        ipcAccountEntity.close();
                    }
                    if (contentProviderClientAcquireContentProviderClient != null) {
                        contentProviderClientAcquireContentProviderClient.close();
                    }
                    if (r6 == 0) {
                    }
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(name());
                    sb3.append(" constructByCursor = ");
                    if (r10 == 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    sb3.append(z10);
                    UCLogUtil.i("userCenterIpc", sb3.toString());
                    return r10;
                }
            } catch (Exception e17) {
                e = e17;
                ipcAccountEntity = 0;
                contentProviderClientAcquireContentProviderClient = null;
            }
            r10 = (r6 == 0 && TextUtils.isEmpty(r6.authToken)) ? 0 : r6;
            StringBuilder sb4 = new StringBuilder();
            sb4.append(name());
            sb4.append(" constructByCursor = ");
            if (r10 == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            sb4.append(z10);
            UCLogUtil.i("userCenterIpc", sb4.toString());
            return r10;
        } catch (Throwable th6) {
            th = th6;
            contentProviderClientAcquireContentProviderClient = null;
        }
    }

    @Override // com.heytap.usercenter.accountsdk.e
    public String name() {
        return TAG;
    }

    @Override // com.heytap.usercenter.accountsdk.e
    public String queryAccountCondition() {
        String[] strArr = e.ACCOUNT_PROJECTION;
        return dc.a.e(dc.a.u("(", strArr[0], " is not null)"), " AND ", dc.a.u("(", strArr[1], " is not null)"));
    }

    @Override // com.heytap.usercenter.accountsdk.e
    public String[] queryProjection() {
        return this.queryTokenFields;
    }
}
