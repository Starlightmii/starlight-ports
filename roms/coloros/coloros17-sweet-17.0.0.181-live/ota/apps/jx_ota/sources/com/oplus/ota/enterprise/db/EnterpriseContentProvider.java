package com.oplus.ota.enterprise.db;

import android.content.ContentProvider;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteQueryBuilder;
import android.net.Uri;
import android.text.TextUtils;
import com.heytap.backup.sdk.common.plugin.BRPluginConfig;
import com.oplus.nearx.track.internal.db.c;
import java.util.HashMap;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public class EnterpriseContentProvider extends ContentProvider {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Uri f7997b = Uri.parse("content://com.oplus.ota.enterprise/patch");
    public static final HashMap c;
    public static final UriMatcher d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f7998a;

    static {
        UriMatcher uriMatcher = new UriMatcher(-1);
        d = uriMatcher;
        uriMatcher.addURI("com.oplus.ota.enterprise", "patch", 1);
        HashMap map = new HashMap();
        c = map;
        map.put("_id", "_id");
        map.put("orderName", "orderName");
        map.put("createTime", "createTime");
        map.put("packageSize", "packageSize");
        map.put("rollbackAble", "rollbackAble");
        map.put("packageUrl", "packageUrl");
        map.put("packageMd5", "packageMd5");
        map.put("updateString", "updateString");
        map.put("privicyPolicy", "privicyPolicy");
        map.put(BRPluginConfig.VERSION, BRPluginConfig.VERSION);
        map.put("localVersion", "localVersion");
        map.put("downloadedSize", "downloadedSize");
        map.put("totalSize", "totalSize");
        map.put("otaState", "otaState");
        map.put("localPkgPath", "localPkgPath");
        map.put("downloadStateReason", "downloadStateReason");
    }

    @Override // android.content.ContentProvider
    public final int delete(Uri uri, String str, String[] strArr) {
        if (d.match(uri) != 1) {
            throw new IllegalArgumentException("Unknown URI " + uri);
        }
        SQLiteDatabase writableDatabase = this.f7998a.getWritableDatabase();
        if (writableDatabase == null) {
            return -1;
        }
        int iDelete = writableDatabase.delete("patch", str, strArr);
        getContext().getContentResolver().notifyChange(uri, null);
        return iDelete;
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public final Uri insert(Uri uri, ContentValues contentValues) {
        SQLiteDatabase writableDatabase;
        if (d.match(uri) != 1) {
            throw new IllegalArgumentException("Unknown URI " + uri);
        }
        try {
            writableDatabase = this.f7998a.getWritableDatabase();
        } catch (SQLiteException e3) {
            e3.printStackTrace();
            l.c("EnterpriseContentProvider", "SQLiteReadOnlyDatabaseException happened,");
            writableDatabase = null;
        }
        if (writableDatabase == null) {
            return null;
        }
        long jInsert = writableDatabase.insert("patch", null, contentValues);
        if (jInsert <= 0) {
            throw new SQLException("Failed to insert row into " + uri);
        }
        Uri uri2 = f7997b;
        Uri uriWithAppendedId = ContentUris.withAppendedId(uri2, jInsert);
        getContext().getContentResolver().notifyChange(uri2, null);
        return uriWithAppendedId;
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        this.f7998a = new c(getContext(), "enterprise_ota.db", null, 1, 4);
        return false;
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        l.c("EnterpriseContentProvider", "query");
        SQLiteQueryBuilder sQLiteQueryBuilder = new SQLiteQueryBuilder();
        if (d.match(uri) != 1) {
            throw new IllegalArgumentException("Unknown URI " + uri);
        }
        sQLiteQueryBuilder.setTables("patch");
        sQLiteQueryBuilder.setProjectionMap(c);
        if (TextUtils.isEmpty(str2)) {
            str2 = "";
        }
        Cursor cursorQuery = sQLiteQueryBuilder.query(this.f7998a.getReadableDatabase(), strArr, str, strArr2, null, null, str2);
        if (cursorQuery != null) {
            cursorQuery.setNotificationUri(getContext().getContentResolver(), uri);
        }
        return cursorQuery;
    }

    @Override // android.content.ContentProvider
    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        if (d.match(uri) != 1) {
            throw new IllegalArgumentException("Unknown URI " + uri);
        }
        l.c("EnterpriseContentProvider", "update");
        SQLiteDatabase writableDatabase = this.f7998a.getWritableDatabase();
        if (writableDatabase == null) {
            return -1;
        }
        return writableDatabase.update("patch", contentValues, str, strArr);
    }
}
