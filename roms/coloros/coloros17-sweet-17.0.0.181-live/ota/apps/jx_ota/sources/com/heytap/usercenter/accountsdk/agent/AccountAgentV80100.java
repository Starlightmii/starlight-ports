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
public class AccountAgentV80100 extends e {
    private static final String TAG = "AccountAgentV80100";
    private final String[] queryTokenFields = new String[2];
    private final String[] queryUserFields;

    public AccountAgentV80100() {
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
        if (cursor == null || cursor.getCount() < 1) {
            return;
        }
        cursor.moveToFirst();
        ipcAccountEntity.accountName = cursor.getString(cursor.getColumnIndex(this.queryTokenFields[0]));
        ipcAccountEntity.authToken = cursor.getString(cursor.getColumnIndex(this.queryTokenFields[1]));
    }

    private void transCursorByUserInfo(Cursor cursor, IpcAccountEntity ipcAccountEntity) {
        if (cursor != null) {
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
    }

    @Override // com.heytap.usercenter.accountsdk.e
    public IpcAccountEntity constructByCursor(Cursor cursor) {
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:109:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x0150  */
    /* JADX WARN: Code duplicated, block: B:65:0x015c  */
    /* JADX WARN: Code duplicated, block: B:68:0x0170  */
    /* JADX WARN: Code duplicated, block: B:69:0x0172  */
    /* JADX WARN: Code duplicated, block: B:85:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:87:0x012b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x01a8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x0106 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x0183 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r21v0, types: [com.heytap.usercenter.accountsdk.agent.AccountAgentV80100, com.heytap.usercenter.accountsdk.e] */
    /* JADX WARN: Type inference failed for: r5v0, types: [com.heytap.usercenter.accountsdk.model.IpcAccountEntity] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v15, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v7, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r6v3, types: [com.heytap.usercenter.accountsdk.model.IpcAccountEntity] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [com.heytap.usercenter.accountsdk.model.IpcAccountEntity] */
    /* JADX WARN: Type inference failed for: r7v6, types: [com.heytap.usercenter.accountsdk.model.IpcAccountEntity] */
    /* JADX WARN: Type inference failed for: r7v7, types: [com.heytap.usercenter.accountsdk.model.IpcAccountEntity] */
    @Override // com.heytap.usercenter.accountsdk.e
    public IpcAccountEntity defaultIpcHandle(String str) throws Throwable {
        ContentProviderClient contentProviderClientAcquireContentProviderClient;
        Cursor cursorQuery;
        ?? ipcAccountEntity;
        ?? r6;
        Throwable th;
        ?? r10;
        boolean z10;
        Cursor cursorQuery2;
        Context context = BaseApp.mContext;
        ?? ipcAccountEntity2 = new IpcAccountEntity();
        Cursor cursor = null;
        cursor = null;
        try {
            contentProviderClientAcquireContentProviderClient = acquireContentProviderClient(context);
            try {
                try {
                    try {
                        if (contentProviderClientAcquireContentProviderClient != null) {
                            cursorQuery = contentProviderClientAcquireContentProviderClient.query(this.ACCOUNT_URI, this.queryTokenFields, queryAccountCondition(), null, null);
                            transCursorByToken(cursorQuery, ipcAccountEntity2);
                            cursorQuery2 = contentProviderClientAcquireContentProviderClient.query(this.ACCOUNT_URI, this.queryUserFields, queryAccountCondition(), null, null);
                            ipcAccountEntity = ipcAccountEntity2;
                        } else {
                            cursorQuery = context.getContentResolver().query(this.ACCOUNT_URI, this.queryTokenFields, queryAccountCondition(), null, null);
                            ipcAccountEntity = new IpcAccountEntity();
                            try {
                                transCursorByToken(cursorQuery, ipcAccountEntity);
                                cursorQuery2 = context.getContentResolver().query(this.ACCOUNT_URI, this.queryUserFields, queryAccountCondition(), null, null);
                                ipcAccountEntity = ipcAccountEntity;
                            } catch (Exception e3) {
                                e = e3;
                                ipcAccountEntity2 = 0;
                                try {
                                    UCLogUtil.e("userCenterIpc", name() + " constructByCursor err = " + e.getMessage());
                                    if (cursorQuery != null) {
                                        try {
                                            cursorQuery.close();
                                        } catch (Exception e10) {
                                            UCLogUtil.e("userCenterIpc", name() + "cursor1 constructByCursor err2 = " + e10.getMessage());
                                        }
                                    }
                                    if (ipcAccountEntity2 != 0) {
                                        try {
                                            ipcAccountEntity2.close();
                                        } catch (Exception e11) {
                                            UCLogUtil.e("userCenterIpc", name() + "cursor2 constructByCursor err2 = " + e11.getMessage());
                                        }
                                    }
                                    if (contentProviderClientAcquireContentProviderClient != null) {
                                        contentProviderClientAcquireContentProviderClient.close();
                                    }
                                    r10 = TextUtils.isEmpty(ipcAccountEntity.authToken) ? 0 : ipcAccountEntity;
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
                                    r6 = ipcAccountEntity2;
                                    th = th;
                                    if (cursorQuery != null) {
                                        try {
                                            cursorQuery.close();
                                        } catch (Exception e12) {
                                            UCLogUtil.e("userCenterIpc", name() + "cursor1 constructByCursor err2 = " + e12.getMessage());
                                        }
                                    }
                                    if (r6 != 0) {
                                        try {
                                            r6.close();
                                        } catch (Exception e13) {
                                            UCLogUtil.e("userCenterIpc", name() + "cursor2 constructByCursor err2 = " + e13.getMessage());
                                        }
                                    }
                                    if (contentProviderClientAcquireContentProviderClient == null) {
                                        throw th;
                                    }
                                    contentProviderClientAcquireContentProviderClient.close();
                                    throw th;
                                }
                            }
                        }
                        ipcAccountEntity2 = cursorQuery2;
                        try {
                            transCursorByUserInfo(ipcAccountEntity2, ipcAccountEntity);
                            if (cursorQuery != null) {
                                try {
                                    cursorQuery.close();
                                } catch (Exception e14) {
                                    UCLogUtil.e("userCenterIpc", name() + "cursor1 constructByCursor err2 = " + e14.getMessage());
                                }
                            }
                            if (ipcAccountEntity2 != 0) {
                                try {
                                    ipcAccountEntity2.close();
                                } catch (Exception e15) {
                                    UCLogUtil.e("userCenterIpc", name() + "cursor2 constructByCursor err2 = " + e15.getMessage());
                                }
                            }
                            if (contentProviderClientAcquireContentProviderClient != null) {
                                contentProviderClientAcquireContentProviderClient.close();
                            }
                        } catch (Exception e16) {
                            e = e16;
                            UCLogUtil.e("userCenterIpc", name() + " constructByCursor err = " + e.getMessage());
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                            if (ipcAccountEntity2 != 0) {
                                ipcAccountEntity2.close();
                            }
                            if (contentProviderClientAcquireContentProviderClient != null) {
                                contentProviderClientAcquireContentProviderClient.close();
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            cursor = cursorQuery;
                            ipcAccountEntity2 = ipcAccountEntity2;
                            cursorQuery = cursor;
                            r6 = ipcAccountEntity2;
                            th = th;
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                            if (r6 != 0) {
                                r6.close();
                            }
                            if (contentProviderClientAcquireContentProviderClient == null) {
                                throw th;
                            }
                            contentProviderClientAcquireContentProviderClient.close();
                            throw th;
                        }
                    } catch (Exception e17) {
                        e = e17;
                        ipcAccountEntity = ipcAccountEntity2;
                        ipcAccountEntity2 = 0;
                        UCLogUtil.e("userCenterIpc", name() + " constructByCursor err = " + e.getMessage());
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        if (ipcAccountEntity2 != 0) {
                            ipcAccountEntity2.close();
                        }
                        if (contentProviderClientAcquireContentProviderClient != null) {
                            contentProviderClientAcquireContentProviderClient.close();
                        }
                        if (TextUtils.isEmpty(ipcAccountEntity.authToken)) {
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
                } catch (Throwable th4) {
                    th = th4;
                    ipcAccountEntity2 = 0;
                }
            } catch (Exception e18) {
                e = e18;
                cursorQuery = null;
                ipcAccountEntity = ipcAccountEntity2;
                ipcAccountEntity2 = 0;
                UCLogUtil.e("userCenterIpc", name() + " constructByCursor err = " + e.getMessage());
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                if (ipcAccountEntity2 != 0) {
                    ipcAccountEntity2.close();
                }
                if (contentProviderClientAcquireContentProviderClient != null) {
                    contentProviderClientAcquireContentProviderClient.close();
                }
                if (TextUtils.isEmpty(ipcAccountEntity.authToken)) {
                }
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
            } catch (Throwable th5) {
                th = th5;
                ipcAccountEntity2 = 0;
                cursorQuery = cursor;
                r6 = ipcAccountEntity2;
                th = th;
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                if (r6 != 0) {
                    r6.close();
                }
                if (contentProviderClientAcquireContentProviderClient == null) {
                    throw th;
                }
                contentProviderClientAcquireContentProviderClient.close();
                throw th;
            }
        } catch (Exception e19) {
            e = e19;
            contentProviderClientAcquireContentProviderClient = null;
            cursorQuery = null;
        } catch (Throwable th6) {
            th = th6;
            ipcAccountEntity2 = 0;
            contentProviderClientAcquireContentProviderClient = null;
        }
        if (TextUtils.isEmpty(ipcAccountEntity.authToken)) {
        }
        StringBuilder sb5 = new StringBuilder();
        sb5.append(name());
        sb5.append(" constructByCursor = ");
        if (r10 == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        sb5.append(z10);
        UCLogUtil.i("userCenterIpc", sb5.toString());
        return r10;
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
