package com.oplusos.romupdate.provider;

import android.content.ContentProvider;
import android.content.ContentProviderResult;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import android.os.Binder;
import android.text.TextUtils;
import defpackage.a9;
import defpackage.nb;
import defpackage.wc;
import defpackage.xc;
import defpackage.yb;
import defpackage.yc;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class RomUpdateProvider extends ContentProvider {
    public static boolean a = true;

    static {
        String str = wc.a;
        String str2 = wc.b;
        xc xcVar = new xc();
        xcVar.e = 0;
        xcVar.a = str;
        AtomicInteger atomicInteger = xc.g;
        int andIncrement = atomicInteger.getAndIncrement();
        xcVar.c = andIncrement;
        xcVar.b = str2;
        int andIncrement2 = atomicInteger.getAndIncrement();
        xcVar.d = andIncrement2;
        HashMap map = xc.f;
        map.put(Integer.valueOf(andIncrement), xcVar);
        map.put(Integer.valueOf(andIncrement2), xcVar);
        UriMatcher uriMatcher = xc.h;
        uriMatcher.addURI("com.oplus.romupdate.provider.db", "update_list", andIncrement);
        uriMatcher.addURI("com.oplus.romupdate.provider.db", "update_list/#", andIncrement2);
        VarHandle.storeStoreFence();
    }

    public static String a(Uri uri, String str) {
        long id = ContentUris.parseId(uri);
        if (TextUtils.isEmpty(str)) {
            return a9.c("_id=", id);
        }
        yb.g(!TextUtils.isEmpty(str));
        String str2 = "(" + str + ")";
        String strC = a9.c("_id=", id);
        yb.g(!TextUtils.isEmpty(strC));
        return str2.concat(" AND (" + strC + ")");
    }

    @Override // android.content.ContentProvider
    public final ContentProviderResult[] applyBatch(ArrayList arrayList) {
        SQLiteDatabase sQLiteDatabaseC = c();
        sQLiteDatabaseC.beginTransaction();
        try {
            ContentProviderResult[] contentProviderResultArrApplyBatch = super.applyBatch(arrayList);
            sQLiteDatabaseC.setTransactionSuccessful();
            return contentProviderResultArrApplyBatch;
        } finally {
            sQLiteDatabaseC.endTransaction();
        }
    }

    public final void b(int i) {
        String callingPackage = getCallingPackage();
        nb.a("RomUpdateProvider", "calling package is: " + callingPackage);
        if (i == 1000 || i == 0) {
            nb.a("RomUpdateProvider", "uid is " + i + ", can write");
            return;
        }
        if ("com.oplus.romupdate".equals(callingPackage) || "com.example.readromupdatedb".equals(callingPackage)) {
            return;
        }
        throw new SecurityException("Permission denial: romupdate provider can not be modified by package:" + callingPackage);
    }

    public final synchronized SQLiteDatabase c() {
        return yc.y(getContext());
    }

    @Override // android.content.ContentProvider
    public final int delete(Uri uri, String str, String[] strArr) {
        int callingUid = Binder.getCallingUid();
        nb.a("RomUpdateProvider", "delete oplus uid = " + callingUid);
        xc xcVarA = xc.a(uri);
        yb.g(xcVarA != null);
        b(callingUid);
        if (xcVarA.e == 2) {
            str = a(uri, str);
        }
        int iDelete = c().delete("update_list", str, strArr);
        if (iDelete > 0) {
            getContext().getContentResolver().notifyChange(uri, null);
        }
        return iDelete;
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri uri) {
        xc xcVarA = xc.a(uri);
        if (xcVarA == null) {
            return null;
        }
        String str = xcVarA.a;
        String str2 = xcVarA.b;
        int i = xcVarA.e;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return null;
                    }
                }
            }
            return str2;
        }
        return str;
    }

    @Override // android.content.ContentProvider
    public final Uri insert(Uri uri, ContentValues contentValues) {
        int callingUid = Binder.getCallingUid();
        int i = callingUid % 100000;
        nb.a("RomUpdateProvider", "insert oplus uid = " + i + "(" + callingUid + ")");
        xc xcVarA = xc.a(uri);
        yb.g(xcVarA != null);
        b(i);
        xcVarA.getClass();
        uri.getClass();
        SQLiteDatabase sQLiteDatabaseC = c();
        if (contentValues == null) {
            nb.a("RomUpdateProvider", "values is null when insert to table");
            return null;
        }
        Uri uriWithAppendedId = ContentUris.withAppendedId(uri, sQLiteDatabaseC.insert("update_list", null, contentValues));
        if (uriWithAppendedId != null) {
            getContext().getContentResolver().notifyChange(uriWithAppendedId, null);
        }
        return uriWithAppendedId;
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        nb.a("RomUpdateProvider", "create db");
        c();
        return true;
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        if (a) {
            StringBuilder sbH = a9.h("first query uid:", Binder.getCallingUid(), ", pid=");
            sbH.append(Binder.getCallingPid());
            nb.a("RomUpdateProvider", sbH.toString());
            a = false;
        }
        xc xcVarA = xc.a(uri);
        yb.g(xcVarA != null);
        if (xcVarA.e == 2) {
            str = a(uri, str);
        }
        yb.g(!TextUtils.isEmpty("update_list"));
        return c().query("update_list", strArr, str, strArr2, null, null, str2);
    }

    @Override // android.content.ContentProvider
    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        int callingUid = Binder.getCallingUid();
        int i = callingUid % 100000;
        nb.a("RomUpdateProvider", "insert oplus uid = " + i + "(" + callingUid + ")");
        xc xcVarA = xc.a(uri);
        yb.g(xcVarA != null);
        b(i);
        if (xcVarA.e == 2) {
            str = a(uri, str);
        }
        SQLiteDatabase sQLiteDatabaseC = c();
        if (contentValues == null) {
            nb.a("RomUpdateProvider", "values is null when update to table");
            return 0;
        }
        int iUpdate = sQLiteDatabaseC.update("update_list", contentValues, str, strArr);
        if (iUpdate > 0) {
            getContext().getContentResolver().notifyChange(uri, null);
        }
        return iUpdate;
    }
}
