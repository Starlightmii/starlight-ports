package j0;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import android.util.Pair;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    private static final String TAG = "SupportSQLite";
    public final int version;

    public b(int i9) {
        this.version = i9;
    }

    public static void a(String str) {
        if (str.equalsIgnoreCase(":memory:") || str.trim().length() == 0) {
            return;
        }
        Log.w(TAG, "deleting the database file: ".concat(str));
        try {
            SQLiteDatabase.deleteDatabase(new File(str));
        } catch (Exception e3) {
            Log.w(TAG, "delete failed: ", e3);
        }
    }

    public void onConfigure(a aVar) {
    }

    public void onCorruption(a aVar) {
        StringBuilder sb2 = new StringBuilder("Corruption reported by sqlite on database: ");
        k0.b bVar = (k0.b) aVar;
        sb2.append(bVar.f10581a.getPath());
        Log.e(TAG, sb2.toString());
        SQLiteDatabase sQLiteDatabase = bVar.f10581a;
        if (!sQLiteDatabase.isOpen()) {
            a(sQLiteDatabase.getPath());
            return;
        }
        List<Pair<String, String>> attachedDbs = null;
        try {
            try {
                attachedDbs = ((k0.b) aVar).f10581a.getAttachedDbs();
            } catch (SQLiteException unused) {
            }
            try {
                aVar.close();
            } catch (IOException unused2) {
            }
        } finally {
            if (attachedDbs != null) {
                Iterator<Pair<String, String>> it = attachedDbs.iterator();
                while (it.hasNext()) {
                    a((String) it.next().second);
                }
            } else {
                a(sQLiteDatabase.getPath());
            }
        }
    }

    public void onOpen(a aVar) {
    }
}
