package ic;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import com.heytap.backup.sdk.common.utils.Constants;
import com.heytap.mcssdk.mode.Message;
import com.oplus.ota.OTAApplication;
import com.oplus.ota.db.PackageListInfo;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f9930b = {"_id", "package_name", "version_name", Message.TYPE, "size", "md5", "url", "active_url", "download_state", "downloaded_size", Constants.MessagerConstants.PATH_KEY, com.heytap.msp.okipc.Constants.ID, "streaming_property_files", "streaming_extra_params", "streaming_properties", "apk_sota_name", "apk_sota_version", "apk_request_version", "size_all", "md5_all", "patch_result", "patch_fail_reason", "shards_size", "pcdn_auto_url", "rus_code", "rus_package_names", "rus_is_txt", "source_md5"};
    public static final String[] c = {"_id", "downloaded_size"};
    public static final String[] d = {"_id", "size"};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String[] f9931e = {"_id", "size_all"};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String[] f9932f = {"_id", Message.TYPE};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static volatile b f9933g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public OTAApplication f9934a;

    public static void b(Cursor cursor, PackageListInfo packageListInfo) {
        if (cursor != null) {
            while (cursor.moveToNext()) {
                try {
                    packageListInfo.f7943a.add(cursor.getString(1));
                    packageListInfo.f7944b.add(cursor.getString(2));
                    packageListInfo.c.add(Integer.valueOf(cursor.getInt(3)));
                    packageListInfo.d.add(Long.valueOf(cursor.getLong(4)));
                    packageListInfo.f7945e.add(cursor.getString(5));
                    packageListInfo.f7946f.add("");
                    packageListInfo.f7947g.add(cursor.getString(6));
                    packageListInfo.f7948h.add(cursor.getString(7));
                    packageListInfo.f7949i.add(Integer.valueOf(cursor.getInt(8)));
                    packageListInfo.f7950j.add(Long.valueOf(cursor.getLong(9)));
                    packageListInfo.f7951p.add(cursor.getString(10));
                    packageListInfo.f7952r.add(cursor.getString(11));
                    packageListInfo.f7953s.add(cursor.getString(12));
                    packageListInfo.f7954t.add(cursor.getString(13));
                    packageListInfo.f7955u.add(cursor.getString(14));
                    packageListInfo.f7956v.add("");
                    packageListInfo.f7957w.add(cursor.getString(15));
                    packageListInfo.x.add(cursor.getString(16));
                    packageListInfo.f7958y.add(cursor.getString(17));
                    packageListInfo.f7959z.add(Long.valueOf(cursor.getLong(18)));
                    packageListInfo.A.add(cursor.getString(19));
                    packageListInfo.B.add(Integer.valueOf(cursor.getInt(20)));
                    packageListInfo.C.add(cursor.getString(21));
                    packageListInfo.H.add(Long.valueOf(cursor.getLong(22)));
                    packageListInfo.I.add(cursor.getString(23));
                    packageListInfo.D.add(cursor.getString(24));
                    packageListInfo.E.add(cursor.getString(25));
                    packageListInfo.F.add(Integer.valueOf(cursor.getInt(26)));
                    packageListInfo.G.add(cursor.getString(27));
                } catch (Throwable th) {
                    cursor.close();
                    throw th;
                }
            }
        }
        if (cursor != null) {
            cursor.close();
        }
    }

    public static b e() {
        return f9933g;
    }

    public static Uri f(Uri uri) {
        return uri.buildUpon().appendQueryParameter("no_notify", "1").build();
    }

    public final void a(ContentValues contentValues) {
        String str = (String) contentValues.get("version_name");
        if (str == null || "".equals(str)) {
            return;
        }
        this.f9934a.getContentResolver().insert(c.f9935a, contentValues);
    }

    public final PackageListInfo c() {
        PackageListInfo packageListInfo = new PackageListInfo();
        OTAApplication oTAApplication = this.f9934a;
        if (oTAApplication == null) {
            l.c("DbHelper", "the context is null");
            return null;
        }
        l.c("DbHelper", "getAllUpdatePackageListInfo");
        ContentResolver contentResolver = oTAApplication.getContentResolver();
        Uri uri = c.f9935a;
        Uri uriF = f(uri);
        String[] strArr = f9930b;
        b(contentResolver.query(uriF, strArr, "type=0 or type=1 or type=30 or type=31 or type=40 or type=41 or type=50 or type=60", null, null), packageListInfo);
        b(contentResolver.query(f(uri), strArr, "type=11", null, null), packageListInfo);
        b(contentResolver.query(f(uri), strArr, "type=20", null, null), packageListInfo);
        return packageListInfo;
    }

    public final PackageListInfo d() {
        OTAApplication oTAApplication = this.f9934a;
        if (oTAApplication == null) {
            l.c("DbHelper", "getApexUpdatePackageListInfo the context is null");
            return null;
        }
        PackageListInfo packageListInfo = new PackageListInfo();
        l.c("DbHelper", "getApexUpdatePackageListInfo");
        b(oTAApplication.getContentResolver().query(c.f9935a, f9930b, "type=60", null, null), packageListInfo);
        return packageListInfo;
    }

    public final int g() {
        Cursor cursorQuery = this.f9934a.getContentResolver().query(c.f9935a, f9932f, "type=0 or type=1 or type=30 or type=31 or type=40 or type=41 or type=50 or type=60", null, null);
        int i9 = -1;
        if (cursorQuery != null) {
            while (cursorQuery.moveToNext()) {
                try {
                    int i10 = cursorQuery.getInt(1);
                    if (i10 == 0) {
                        cursorQuery.close();
                        return 0;
                    }
                    if (i10 == 1) {
                        cursorQuery.close();
                        return 1;
                    }
                    i9 = i10;
                } catch (Throwable th) {
                    cursorQuery.close();
                    throw th;
                }
            }
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return i9;
    }

    public final PackageListInfo h() {
        PackageListInfo packageListInfo = new PackageListInfo();
        OTAApplication oTAApplication = this.f9934a;
        if (oTAApplication == null) {
            l.c("DbHelper", "getOpexPackageListInfo the context is null");
            return null;
        }
        l.c("DbHelper", "getOpexPackageListInfo");
        b(oTAApplication.getContentResolver().query(c.f9935a, f9930b, "type=20", null, null), packageListInfo);
        return packageListInfo;
    }

    public final PackageListInfo i() {
        OTAApplication oTAApplication = this.f9934a;
        if (oTAApplication == null) {
            l.c("DbHelper", "getRUSUpdatePackageListInfo the context is null");
            return null;
        }
        PackageListInfo packageListInfo = new PackageListInfo();
        l.c("DbHelper", "getRUSUpdatePackageListInfo");
        b(oTAApplication.getContentResolver().query(f(c.f9935a), f9930b, "type=50", null, null), packageListInfo);
        return packageListInfo;
    }

    public final PackageListInfo j() {
        OTAApplication oTAApplication = this.f9934a;
        if (oTAApplication == null) {
            l.c("DbHelper", "getSotaOpexUpdatePackageListInfo the context is null");
            return null;
        }
        PackageListInfo packageListInfo = new PackageListInfo();
        l.c("DbHelper", "getSotaOpexUpdatePackageListInfo");
        b(oTAApplication.getContentResolver().query(f(c.f9935a), f9930b, "type=40 or type=41", null, null), packageListInfo);
        return packageListInfo;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0040 A[PHI: r0
      0x0040: PHI (r0v5 long) = (r0v2 long), (r0v7 long) binds: [B:11:0x0026, B:15:0x0048] A[DONT_GENERATE, DONT_INLINE]] */
    public final long k() {
        Cursor cursorQuery = this.f9934a.getContentResolver().query(c.f9935a, f9931e, "type=31", null, null);
        long j2 = 0;
        if (cursorQuery != null) {
            while (cursorQuery.moveToNext()) {
                try {
                    try {
                        j2 += cursorQuery.getLong(1);
                    } catch (Exception e3) {
                        l.c("DbHelper", "getSotaPatchTotalSize exception" + e3.toString());
                    }
                } catch (Throwable th) {
                    cursorQuery.close();
                    throw th;
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        } else if (cursorQuery != null) {
            cursorQuery.close();
        }
        return j2;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0040 A[PHI: r1
      0x0040: PHI (r1v4 long) = (r1v2 long), (r1v6 long) binds: [B:11:0x0026, B:15:0x0048] A[DONT_GENERATE, DONT_INLINE]] */
    public final long l() {
        Cursor cursorQuery = this.f9934a.getContentResolver().query(c.f9935a, d, "type=30 or type=31 or type=40 or type=41 or type=50 or type=60", null, null);
        long j2 = 0;
        if (cursorQuery != null) {
            while (cursorQuery.moveToNext()) {
                try {
                    try {
                        j2 += cursorQuery.getLong(1);
                    } catch (Exception e3) {
                        l.c("DbHelper", "getSotaTotalSize exception" + e3.toString());
                    }
                } catch (Throwable th) {
                    cursorQuery.close();
                    throw th;
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        } else if (cursorQuery != null) {
            cursorQuery.close();
        }
        return k() + j2;
    }

    public final long m() {
        Cursor cursorQuery = this.f9934a.getContentResolver().query(c.f9935a, c, "type=0 or type=1 or type=11 or type=20 or type=30 or type=31 or type=40 or type=41 or type=50 or type=60", null, null);
        long j2 = 0;
        if (cursorQuery != null) {
            while (cursorQuery.moveToNext()) {
                try {
                    j2 += cursorQuery.getLong(1);
                } catch (Throwable th) {
                    cursorQuery.close();
                    throw th;
                }
            }
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return j2;
    }

    public final long n() {
        Cursor cursorQuery = this.f9934a.getContentResolver().query(c.f9935a, d, "type=0 or type=1 or type=11 or type=20 or type=30 or type=31 or type=40 or type=41 or type=50 or type=60", null, null);
        long j2 = 0;
        if (cursorQuery != null) {
            while (cursorQuery.moveToNext()) {
                try {
                    j2 += cursorQuery.getLong(1);
                } catch (Throwable th) {
                    cursorQuery.close();
                    throw th;
                }
            }
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return j2;
    }

    public final PackageListInfo o() {
        PackageListInfo packageListInfo = new PackageListInfo();
        OTAApplication oTAApplication = this.f9934a;
        if (oTAApplication == null) {
            l.c("DbHelper", "the context is null");
            return null;
        }
        l.c("DbHelper", "getUpdatePackageListInfo");
        b(oTAApplication.getContentResolver().query(c.f9935a, f9930b, "type=0 or type=1 or type=30 or type=31 or type=40 or type=41 or type=50 or type=60", null, "size"), packageListInfo);
        return packageListInfo;
    }

    public final void p(ContentValues contentValues, boolean z10) {
        ContentResolver contentResolver = this.f9934a.getContentResolver();
        if (!z10) {
            contentResolver.update(c.f9935a, contentValues, "md5=?", new String[]{(String) contentValues.get("md5")});
        } else {
            ContentValues contentValues2 = new ContentValues();
            contentValues2.put("download_state", (Integer) 0);
            contentValues2.put("downloaded_size", (Long) 0L);
            contentResolver.update(c.f9935a, contentValues2, "type=0 or type=1 or type=11 or type=20 or type=30 or type=31 or type=40 or type=41 or type=50 or type=60", null);
        }
    }
}
