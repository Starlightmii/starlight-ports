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
public class AccountAgentEuV70300 extends AccountAgentV574 {
    private static final String TAG = "AccountAgentEuV70300";
    private final String[] queryTokenFields = new String[2];
    private final String[] queryUserFields;

    public AccountAgentEuV70300() {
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

    @Override // com.heytap.usercenter.accountsdk.agent.AccountAgentV574, com.heytap.usercenter.accountsdk.e
    public IpcAccountEntity constructByCursor(Cursor cursor) {
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0085 A[Catch: Exception -> 0x0081, TRY_LEAVE, TryCatch #11 {Exception -> 0x0081, blocks: (B:23:0x007d, B:27:0x0085), top: B:89:0x007d }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00ea A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x00ec A[Catch: Exception -> 0x00e8, TRY_LEAVE, TryCatch #4 {Exception -> 0x00e8, blocks: (B:47:0x00e4, B:51:0x00ec), top: B:81:0x00e4 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x010f  */
    /* JADX WARN: Code duplicated, block: B:59:0x011b  */
    /* JADX WARN: Code duplicated, block: B:62:0x012f  */
    /* JADX WARN: Code duplicated, block: B:63:0x0131  */
    /* JADX WARN: Code duplicated, block: B:72:0x0149 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:73:0x014b A[Catch: Exception -> 0x0147, TRY_LEAVE, TryCatch #6 {Exception -> 0x0147, blocks: (B:69:0x0143, B:73:0x014b), top: B:83:0x0143 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x016e  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x0143 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:? A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r20v0, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r21v0, types: [com.heytap.usercenter.accountsdk.agent.AccountAgentEuV70300, com.heytap.usercenter.accountsdk.e] */
    /* JADX WARN: Type inference failed for: r4v0, types: [com.heytap.usercenter.accountsdk.model.IpcAccountEntity] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v4, types: [com.heytap.usercenter.accountsdk.model.IpcAccountEntity] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [com.heytap.usercenter.accountsdk.model.IpcAccountEntity] */
    /* JADX WARN: Type inference failed for: r6v5, types: [com.heytap.usercenter.accountsdk.model.IpcAccountEntity] */
    /* JADX WARN: Type inference failed for: r6v6, types: [com.heytap.usercenter.accountsdk.model.IpcAccountEntity] */
    /* JADX WARN: Type inference failed for: r6v9 */
    @Override // com.heytap.usercenter.accountsdk.e
    public IpcAccountEntity defaultIpcHandle(String str) throws Throwable {
        ?? r6;
        ContentProviderClient contentProviderClientAcquireContentProviderClient;
        Cursor cursorQuery;
        ?? ipcAccountEntity;
        ?? r20;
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
                                            if (ipcAccountEntity2 != 0) {
                                                ipcAccountEntity2.close();
                                            }
                                        } catch (Exception e10) {
                                            UCLogUtil.e("userCenterIpc", name() + " constructByCursor err2 = " + e10.getMessage());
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
                                        }
                                    } else if (ipcAccountEntity2 != 0) {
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
                                } catch (Throwable th2) {
                                    th = th2;
                                    cursor = cursorQuery;
                                    r6 = ipcAccountEntity2;
                                    r20 = r6;
                                    th = th;
                                    if (cursor != null) {
                                        try {
                                            cursor.close();
                                            if (r20 != 0) {
                                                r20.close();
                                            }
                                        } catch (Exception e11) {
                                            UCLogUtil.e("userCenterIpc", name() + " constructByCursor err2 = " + e11.getMessage());
                                            if (contentProviderClientAcquireContentProviderClient != null) {
                                                throw th;
                                            }
                                            contentProviderClientAcquireContentProviderClient.close();
                                            throw th;
                                        }
                                    } else if (r20 != 0) {
                                        r20.close();
                                    }
                                    if (contentProviderClientAcquireContentProviderClient != null) {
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
                                    if (ipcAccountEntity2 != 0) {
                                        ipcAccountEntity2.close();
                                    }
                                } catch (Exception e12) {
                                    UCLogUtil.e("userCenterIpc", name() + " constructByCursor err2 = " + e12.getMessage());
                                }
                            } else if (ipcAccountEntity2 != 0) {
                                ipcAccountEntity2.close();
                            }
                            if (contentProviderClientAcquireContentProviderClient != null) {
                                contentProviderClientAcquireContentProviderClient.close();
                            }
                        } catch (Exception e13) {
                            e = e13;
                            UCLogUtil.e("userCenterIpc", name() + " constructByCursor err = " + e.getMessage());
                            if (cursorQuery != null) {
                                cursorQuery.close();
                                if (ipcAccountEntity2 != 0) {
                                    ipcAccountEntity2.close();
                                }
                            } else if (ipcAccountEntity2 != 0) {
                                ipcAccountEntity2.close();
                            }
                            if (contentProviderClientAcquireContentProviderClient != null) {
                                contentProviderClientAcquireContentProviderClient.close();
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            cursor = cursorQuery;
                            r6 = ipcAccountEntity2;
                            r20 = r6;
                            th = th;
                            if (cursor != null) {
                                cursor.close();
                                if (r20 != 0) {
                                    r20.close();
                                }
                            } else if (r20 != 0) {
                                r20.close();
                            }
                            if (contentProviderClientAcquireContentProviderClient != null) {
                                throw th;
                            }
                            contentProviderClientAcquireContentProviderClient.close();
                            throw th;
                        }
                    } catch (Exception e14) {
                        e = e14;
                        ipcAccountEntity = ipcAccountEntity2;
                        ipcAccountEntity2 = 0;
                        UCLogUtil.e("userCenterIpc", name() + " constructByCursor err = " + e.getMessage());
                        if (cursorQuery != null) {
                            cursorQuery.close();
                            if (ipcAccountEntity2 != 0) {
                                ipcAccountEntity2.close();
                            }
                        } else if (ipcAccountEntity2 != 0) {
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
                    }
                } catch (Throwable th4) {
                    th = th4;
                    ipcAccountEntity2 = 0;
                }
            } catch (Exception e15) {
                e = e15;
                cursorQuery = null;
                ipcAccountEntity = ipcAccountEntity2;
                ipcAccountEntity2 = 0;
                UCLogUtil.e("userCenterIpc", name() + " constructByCursor err = " + e.getMessage());
                if (cursorQuery != null) {
                    cursorQuery.close();
                    if (ipcAccountEntity2 != 0) {
                        ipcAccountEntity2.close();
                    }
                } else if (ipcAccountEntity2 != 0) {
                    ipcAccountEntity2.close();
                }
                if (contentProviderClientAcquireContentProviderClient != null) {
                    contentProviderClientAcquireContentProviderClient.close();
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
            } catch (Throwable th5) {
                th = th5;
                r6 = 0;
                r20 = r6;
                th = th;
                if (cursor != null) {
                    cursor.close();
                    if (r20 != 0) {
                        r20.close();
                    }
                } else if (r20 != 0) {
                    r20.close();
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
            cursorQuery = null;
        } catch (Throwable th6) {
            th = th6;
            r6 = 0;
            contentProviderClientAcquireContentProviderClient = null;
        }
        if (TextUtils.isEmpty(ipcAccountEntity.authToken)) {
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(name());
        sb6.append(" constructByCursor = ");
        if (r10 == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        sb6.append(z10);
        UCLogUtil.i("userCenterIpc", sb6.toString());
        return r10;
    }

    @Override // com.heytap.usercenter.accountsdk.agent.AccountAgentV574, com.heytap.usercenter.accountsdk.e
    public String name() {
        return TAG;
    }

    @Override // com.heytap.usercenter.accountsdk.agent.AccountAgentV574, com.heytap.usercenter.accountsdk.e
    public String queryAccountCondition() {
        String[] strArr = e.ACCOUNT_PROJECTION;
        return dc.a.e(dc.a.u("(", strArr[0], " is not null)"), " AND ", dc.a.u("(", strArr[1], " is not null)"));
    }

    @Override // com.heytap.usercenter.accountsdk.agent.AccountAgentV574, com.heytap.usercenter.accountsdk.e
    public String[] queryProjection() {
        return this.queryTokenFields;
    }
}
