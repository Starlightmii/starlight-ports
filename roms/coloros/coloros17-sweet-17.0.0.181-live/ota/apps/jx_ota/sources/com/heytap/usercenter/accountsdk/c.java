package com.heytap.usercenter.accountsdk;

import android.content.ContentProviderClient;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.heytap.usercenter.accountsdk.helper.AccountHelper;
import com.heytap.usercenter.accountsdk.model.AccountEntity;
import com.heytap.usercenter.accountsdk.utils.UCAccountXor8Provider;
import com.platform.usercenter.tools.log.UCLogUtil;
import com.platform.usercenter.tools.os.Version;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f7175a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Uri f7176b;
    private static final String[] c;
    private static final String[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String[] f7177e;

    static {
        String providerUrlUsercenterOpOpenXor8 = UCAccountXor8Provider.getProviderUrlUsercenterOpOpenXor8();
        f7175a = providerUrlUsercenterOpOpenXor8;
        f7176b = Uri.parse(providerUrlUsercenterOpOpenXor8 + "/DBAccountEntity");
        c = new String[]{"accountName", "authToken"};
        d = new String[]{"accountName", "authToken", "ssoid"};
        f7177e = new String[]{"country"};
    }

    private static ContentProviderClient a(Context context, Uri uri) {
        return Version.hasJellyBean() ? context.getContentResolver().acquireUnstableContentProviderClient(uri) : context.getContentResolver().acquireContentProviderClient(uri);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00ad A[PHI: r3 r4
      0x00ad: PHI (r3v4 com.heytap.usercenter.accountsdk.model.AccountEntity) = 
      (r3v3 com.heytap.usercenter.accountsdk.model.AccountEntity)
      (r3v9 com.heytap.usercenter.accountsdk.model.AccountEntity)
     binds: [B:37:0x00ab, B:26:0x0077] A[DONT_GENERATE, DONT_INLINE]
      0x00ad: PHI (r4v5 android.content.ContentProviderClient) = (r4v4 android.content.ContentProviderClient), (r4v9 android.content.ContentProviderClient) binds: [B:37:0x00ab, B:26:0x0077] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:51:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:? A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v9, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v2 */
    private static AccountEntity b(Context context) throws Throwable {
        ContentProviderClient contentProviderClientA;
        ?? Query;
        ?? r6 = 0;
        accountEntityA = null;
        accountEntityA = null;
        accountEntityA = null;
        AccountEntity accountEntityA = null;
        try {
            String[] strArr = AccountHelper.getUserCenterVersionCode(context) >= 420 ? d : c;
            Uri uri = f7176b;
            contentProviderClientA = a(context, uri);
            try {
                if (contentProviderClientA != null) {
                    Query = contentProviderClientA.query(uri, strArr, a(), null, null);
                } else {
                    UCLogUtil.e("queryAccount Failed to acquireContentProviderClient and try query directly for " + Arrays.toString(strArr));
                    Query = context.getContentResolver().query(uri, strArr, a(), null, null);
                }
                try {
                    try {
                        accountEntityA = a(context, (Cursor) Query);
                        if (Query != 0) {
                            try {
                                Query.close();
                            } catch (Exception e3) {
                                UCLogUtil.e("AccountAgentV320 constructByCursor err2 = " + e3.getMessage());
                            }
                        }
                        if (contentProviderClientA != null) {
                            contentProviderClientA.close();
                        }
                    } catch (Exception e10) {
                        e = e10;
                        UCLogUtil.e("AccountAgentV320 constructByCursor err = " + e.getMessage());
                        if (Query != 0) {
                            try {
                                Query.close();
                            } catch (Exception e11) {
                                UCLogUtil.e("AccountAgentV320 constructByCursor err2 = " + e11.getMessage());
                            }
                        }
                        if (contentProviderClientA != null) {
                            contentProviderClientA.close();
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    r6 = Query;
                    if (r6 != 0) {
                        try {
                            r6.close();
                        } catch (Exception e12) {
                            UCLogUtil.e("AccountAgentV320 constructByCursor err2 = " + e12.getMessage());
                        }
                    }
                    if (contentProviderClientA != null) {
                        throw th;
                    }
                    contentProviderClientA.close();
                    throw th;
                }
            } catch (Exception e13) {
                e = e13;
                Query = accountEntityA;
            } catch (Throwable th2) {
                th = th2;
                r6 = accountEntityA;
                if (r6 != 0) {
                    r6.close();
                }
                if (contentProviderClientA != null) {
                    throw th;
                }
                contentProviderClientA.close();
                throw th;
            }
        } catch (Exception e14) {
            e = e14;
            Query = 0;
            contentProviderClientA = null;
        } catch (Throwable th3) {
            th = th3;
            contentProviderClientA = null;
        }
        StringBuilder sb2 = new StringBuilder("AccountAgentV320 constructByCursor = ");
        sb2.append(accountEntityA == null);
        UCLogUtil.i(sb2.toString());
        return accountEntityA;
    }

    public static AccountEntity a(Context context) {
        return b(context);
    }

    private static String a() {
        String[] strArr = c;
        return dc.a.e(dc.a.u("(", strArr[0], " is not null)"), " AND ", dc.a.u("(", strArr[1], " is not null)"));
    }

    private static AccountEntity a(Context context, Cursor cursor) {
        if (cursor == null || cursor.getCount() < 1) {
            return null;
        }
        cursor.moveToFirst();
        AccountEntity accountEntity = new AccountEntity();
        String[] strArr = c;
        accountEntity.accountName = cursor.getString(cursor.getColumnIndex(strArr[0]));
        accountEntity.authToken = cursor.getString(cursor.getColumnIndex(strArr[1]));
        if (AccountHelper.getUserCenterVersionCode(context) < 420) {
            return accountEntity;
        }
        accountEntity.ssoid = cursor.getString(cursor.getColumnIndex(d[2]));
        return accountEntity;
    }
}
