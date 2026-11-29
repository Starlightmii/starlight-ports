package com.heytap.usercenter.accountsdk;

import android.content.ContentProviderClient;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.heytap.msp.v2.result.BaseAppError;
import com.heytap.usercenter.accountsdk.helper.Constants;
import com.platform.usercenter.basic.annotation.Keep;
import com.platform.usercenter.tools.log.UCLogUtil;
import com.platform.usercenter.tools.os.Version;

/* JADX INFO: loaded from: classes.dex */
@Keep
@Deprecated
public class AccountNameAgent {
    private static final String[] ACCOUNTNAME_PROJECTION = {"isNeed2Bind", "isNameModified", "showUserName", "accountName", "avatar"};
    private static final String[] ACCOUNTNAME_PROJECTION2 = {"isNeed2Bind", "isNameModified", "showUserName", "accountName"};
    private static final String TAG = "AccountNameAgent";

    public static ContentProviderClient acquireContentProviderClient(Context context, Uri uri) {
        return Version.hasJellyBean() ? context.getContentResolver().acquireUnstableContentProviderClient(uri) : context.getContentResolver().acquireContentProviderClient(uri);
    }

    private static AccountResult constructByCursor(Cursor cursor) {
        AccountResult accountResult = new AccountResult();
        if (cursor == null || cursor.getCount() < 1) {
            accountResult.setCanJump2Bind(false);
            accountResult.setOldUserName(null);
            accountResult.setResultCode(Constants.REQ_NO_SUPPORT_ACCOUNTNAME);
            accountResult.setResultMsg("usercenter low version");
        } else {
            cursor.moveToFirst();
            String[] strArr = ACCOUNTNAME_PROJECTION;
            accountResult.setNeedBind(values(cursor.getInt(cursor.getColumnIndex(strArr[0]))));
            accountResult.setNameModified(values(cursor.getInt(cursor.getColumnIndex(strArr[1]))));
            accountResult.setAccountName(cursor.getString(cursor.getColumnIndex(strArr[2])));
            accountResult.setOldUserName(cursor.getString(cursor.getColumnIndex(strArr[3])));
            if (cursor.getColumnIndex(strArr[4]) >= 0) {
                accountResult.setAvatar(cursor.getString(cursor.getColumnIndex(strArr[4])));
            }
            accountResult.setCanJump2Bind(true);
            accountResult.setResultCode(30001001);
            accountResult.setResultMsg(BaseAppError.CODE_SUCCESS_INFO);
        }
        return accountResult;
    }

    private static String getCondition() {
        String[] strArr = ACCOUNTNAME_PROJECTION;
        return dc.a.e(dc.a.u("(", strArr[3], " is not null)"), " AND ", dc.a.u("(", strArr[2], " is not null)"));
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00be  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:? A[SYNTHETIC] */
    private static AccountResult queryAccountResult(Context context) throws Throwable {
        Cursor cursor;
        Cursor cursorQuery;
        Cursor cursorQuery2;
        Uri uri = c.f7176b;
        ContentProviderClient contentProviderClientAcquireContentProviderClient = acquireContentProviderClient(context, uri);
        Cursor cursor2 = null;
        try {
            if (contentProviderClientAcquireContentProviderClient != null) {
                cursorQuery2 = contentProviderClientAcquireContentProviderClient.query(uri, ACCOUNTNAME_PROJECTION, getCondition(), null, null);
            } else {
                StringBuilder sb2 = new StringBuilder("queryAccountResult Failed to acquireContentProviderClient and try query directly for ");
                String[] strArr = ACCOUNTNAME_PROJECTION;
                sb2.append(strArr);
                UCLogUtil.e(sb2.toString());
                cursorQuery2 = context.getContentResolver().query(uri, strArr, getCondition(), null, null);
            }
            cursor = cursorQuery2;
            try {
                try {
                    AccountResult accountResultConstructByCursor = constructByCursor(cursor);
                    if (cursor != null) {
                        try {
                            cursor.close();
                        } catch (Exception unused) {
                        }
                    }
                    if (contentProviderClientAcquireContentProviderClient != null) {
                        contentProviderClientAcquireContentProviderClient.close();
                    }
                    return accountResultConstructByCursor;
                } catch (Exception e3) {
                    e = e3;
                    UCLogUtil.e(TAG, e.toString());
                    try {
                        if (contentProviderClientAcquireContentProviderClient != null) {
                            try {
                                cursorQuery = contentProviderClientAcquireContentProviderClient.query(c.f7176b, ACCOUNTNAME_PROJECTION2, getCondition(), null, null);
                            } catch (Throwable th) {
                                th = th;
                                cursor2 = cursor;
                                cursor = cursor2;
                                if (cursor != null) {
                                    try {
                                        cursor.close();
                                    } catch (Exception unused2) {
                                    }
                                }
                                if (contentProviderClientAcquireContentProviderClient == null) {
                                    throw th;
                                }
                                contentProviderClientAcquireContentProviderClient.close();
                                throw th;
                            }
                        } else {
                            StringBuilder sb3 = new StringBuilder("queryAccountResult Failed to acquireContentProviderClient and try query directly for ");
                            String[] strArr2 = ACCOUNTNAME_PROJECTION2;
                            sb3.append(strArr2);
                            UCLogUtil.e(sb3.toString());
                            cursorQuery = context.getContentResolver().query(c.f7176b, strArr2, getCondition(), null, null);
                        }
                        cursor = cursorQuery;
                        AccountResult accountResultConstructByCursor2 = constructByCursor(cursor);
                        if (cursor != null) {
                            try {
                                cursor.close();
                            } catch (Exception unused3) {
                            }
                        }
                        if (contentProviderClientAcquireContentProviderClient != null) {
                            contentProviderClientAcquireContentProviderClient.close();
                        }
                        return accountResultConstructByCursor2;
                    } catch (Exception e10) {
                        UCLogUtil.e(e10.toString());
                        if (cursor != null) {
                            try {
                                cursor.close();
                            } catch (Exception unused4) {
                            }
                        }
                        if (contentProviderClientAcquireContentProviderClient != null) {
                            contentProviderClientAcquireContentProviderClient.close();
                        }
                        return null;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (cursor != null) {
                    cursor.close();
                }
                if (contentProviderClientAcquireContentProviderClient == null) {
                    throw th;
                }
                contentProviderClientAcquireContentProviderClient.close();
                throw th;
            }
        } catch (Exception e11) {
            e = e11;
            cursor = null;
        } catch (Throwable th3) {
            th = th3;
            cursor = cursor2;
            if (cursor != null) {
                cursor.close();
            }
            if (contentProviderClientAcquireContentProviderClient == null) {
                throw th;
            }
            contentProviderClientAcquireContentProviderClient.close();
            throw th;
        }
    }

    public static AccountResult queryFromDB(Context context) {
        return queryAccountResult(context);
    }

    private static boolean values(int i9) {
        return i9 == 1;
    }
}
