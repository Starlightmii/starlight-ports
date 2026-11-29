package oc;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import com.heytap.backup.sdk.common.plugin.BRPluginConfig;
import com.oplus.ota.enterprise.db.EnterpriseContentProvider;
import com.oplus.ota.enterprise.download.EnterpriseDownloadInfo;
import ic.f;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f12048a = {"_id", "orderName", "createTime", "packageSize", "rollbackAble", "packageUrl", "packageMd5", "updateString", "privicyPolicy", BRPluginConfig.VERSION, "localVersion", "downloadedSize", "totalSize", "otaState", "localPkgPath", "downloadStateReason"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f12049b = {"_id", "packageUrl", "packageMd5", "downloadedSize", "packageSize", "localPkgPath"};

    public static void a(Context context) {
        l.i("EnterpriseDBUtil", "deleteItem");
        new f(context).m("clear_data_query_again");
        context.getContentResolver().delete(EnterpriseContentProvider.f7997b, "", null);
    }

    public static EnterpriseDownloadInfo b(Context context) {
        EnterpriseDownloadInfo enterpriseDownloadInfo = new EnterpriseDownloadInfo();
        Cursor cursorQuery = context.getContentResolver().query(EnterpriseContentProvider.f7997b, f12049b, "", null, null);
        if (cursorQuery != null) {
            while (cursorQuery.moveToNext()) {
                try {
                    enterpriseDownloadInfo.f7999a = cursorQuery.getString(1);
                    enterpriseDownloadInfo.f8000b = cursorQuery.getString(2);
                    enterpriseDownloadInfo.c = cursorQuery.getLong(3);
                    enterpriseDownloadInfo.d = cursorQuery.getLong(4);
                    enterpriseDownloadInfo.f8002f = cursorQuery.getString(5);
                } catch (Throwable th) {
                    cursorQuery.close();
                    throw th;
                }
            }
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return enterpriseDownloadInfo;
    }

    public static String c(Context context) {
        l.c("EnterpriseDBUtil", "getDownloadUrl");
        Cursor cursorQuery = context.getContentResolver().query(EnterpriseContentProvider.f7997b, null, null, null, null, null);
        String string = "";
        if (cursorQuery != null) {
            while (cursorQuery.moveToNext()) {
                try {
                    string = cursorQuery.getString(cursorQuery.getColumnIndex("packageUrl"));
                    l.c("EnterpriseDBUtil", "getDownloadUrl");
                } catch (Throwable th) {
                    cursorQuery.close();
                    throw th;
                }
            }
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return string;
    }

    public static String d(Context context) {
        l.c("EnterpriseDBUtil", "getNewVersion");
        Cursor cursorQuery = context.getContentResolver().query(EnterpriseContentProvider.f7997b, null, null, null, null, null);
        String string = "";
        if (cursorQuery != null) {
            while (cursorQuery.moveToNext()) {
                try {
                    string = cursorQuery.getString(cursorQuery.getColumnIndex(BRPluginConfig.VERSION));
                    l.c("EnterpriseDBUtil", "getNewVersion");
                } catch (Throwable th) {
                    cursorQuery.close();
                    throw th;
                }
            }
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return string;
    }

    public static int e(Context context) {
        Cursor cursorQuery = context.getContentResolver().query(EnterpriseContentProvider.f7997b, null, null, null, null, null);
        int i9 = 0;
        if (cursorQuery != null) {
            while (cursorQuery.moveToNext()) {
                try {
                    i9 = cursorQuery.getInt(cursorQuery.getColumnIndex("otaState"));
                } catch (Throwable th) {
                    cursorQuery.close();
                    throw th;
                }
            }
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        dc.a.m(i9, "getOTAState = ", "EnterpriseDBUtil");
        return i9;
    }

    public static long f(Context context) {
        Cursor cursorQuery = context.getContentResolver().query(EnterpriseContentProvider.f7997b, null, null, null, null, null);
        long j2 = 0;
        if (cursorQuery != null) {
            while (cursorQuery.moveToNext()) {
                try {
                    j2 = cursorQuery.getLong(cursorQuery.getColumnIndex("packageSize"));
                } catch (Throwable th) {
                    cursorQuery.close();
                    throw th;
                }
            }
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        l.c("EnterpriseDBUtil", "getPackageSize = " + j2);
        return j2;
    }

    public static String g(Context context) {
        l.c("EnterpriseDBUtil", "getPrivicyPolicy");
        Cursor cursorQuery = context.getContentResolver().query(EnterpriseContentProvider.f7997b, null, null, null, null, null);
        String string = "";
        if (cursorQuery != null) {
            while (cursorQuery.moveToNext()) {
                try {
                    string = cursorQuery.getString(cursorQuery.getColumnIndex("privicyPolicy"));
                } catch (Throwable th) {
                    cursorQuery.close();
                    throw th;
                }
            }
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return string;
    }

    public static void h(Context context, ContentValues contentValues) {
        l.i("EnterpriseDBUtil", "saveQueryInfo");
        String str = (String) contentValues.get("orderName");
        if (str == null || "".equals(str)) {
            return;
        }
        context.getContentResolver().insert(EnterpriseContentProvider.f7997b, contentValues);
    }

    public static void i(int i9, Context context) {
        l.c("EnterpriseDBUtil", "setDownloadPauseReason");
        ContentValues contentValues = new ContentValues();
        contentValues.put("downloadStateReason", Integer.valueOf(i9));
        context.getContentResolver().update(EnterpriseContentProvider.f7997b, contentValues, "", null);
    }

    public static void j(Context context, long j2) {
        l.c("EnterpriseDBUtil", "setDownloadProcess");
        ContentValues contentValues = new ContentValues();
        contentValues.put("downloadedSize", Long.valueOf(j2));
        context.getContentResolver().update(EnterpriseContentProvider.f7997b, contentValues, "", null);
    }

    public static void k(Context context, String str) {
        l.c("EnterpriseDBUtil", "setLocalPkgPath");
        ContentValues contentValues = new ContentValues();
        contentValues.put("localPkgPath", str);
        context.getContentResolver().update(EnterpriseContentProvider.f7997b, contentValues, "", null);
    }

    public static void l(int i9, Context context) {
        l.c("EnterpriseDBUtil", "setOTAState = " + i9);
        ContentResolver contentResolver = context.getContentResolver();
        ContentValues contentValues = new ContentValues();
        contentValues.put("otaState", Integer.valueOf(i9));
        contentResolver.update(EnterpriseContentProvider.f7997b, contentValues, null, null);
    }

    public static void m(Context context, long j2) {
        l.c("EnterpriseDBUtil", "setPackageSize");
        ContentValues contentValues = new ContentValues();
        contentValues.put("packageSize", Long.valueOf(j2));
        context.getContentResolver().update(EnterpriseContentProvider.f7997b, contentValues, "", null);
    }

    public static void n(Context context, String str) {
        l.c("EnterpriseDBUtil", "setPrivicyPolicy");
        ContentValues contentValues = new ContentValues();
        contentValues.put("privicyPolicy", str);
        context.getContentResolver().update(EnterpriseContentProvider.f7997b, contentValues, "", null);
    }

    public static void o(Context context, long j2) {
        l.c("EnterpriseDBUtil", "setTotalSize");
        ContentValues contentValues = new ContentValues();
        contentValues.put("totalSize", Long.valueOf(j2));
        context.getContentResolver().update(EnterpriseContentProvider.f7997b, contentValues, "", null);
    }
}
