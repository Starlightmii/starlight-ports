package defpackage;

import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;
import java.io.IOException;
import java.io.InputStream;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class yc extends SQLiteOpenHelper {
    public static yc c;
    public static volatile SQLiteDatabase d;
    public int a;
    public String b;

    public static ArrayList A(String str) throws IOException {
        InputStream resourceAsStream = yc.class.getResourceAsStream(str);
        resourceAsStream.getClass();
        try {
            ArrayList arrayList = new ArrayList();
            String[] strArrSplit = g8.e(resourceAsStream).split(";");
            int length = strArrSplit.length;
            for (int i = 0; i < length; i++) {
                String strTrim = strArrSplit[i];
                if (strTrim != null) {
                    strTrim = strTrim.trim();
                }
                if (!TextUtils.isEmpty(strTrim)) {
                    arrayList.add(strTrim + ";");
                }
            }
            return arrayList;
        } finally {
            resourceAsStream.close();
        }
    }

    public static void x(SQLiteDatabase sQLiteDatabase, String str) {
        try {
            ArrayList arrayListA = A(str);
            if (arrayListA.isEmpty()) {
                throw new SQLiteException();
            }
            sQLiteDatabase.beginTransaction();
            try {
                int size = arrayListA.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayListA.get(i);
                    i++;
                    sQLiteDatabase.execSQL((String) obj);
                }
                sQLiteDatabase.setTransactionSuccessful();
            } catch (SQLException e) {
                e.printStackTrace();
            } finally {
                sQLiteDatabase.endTransaction();
            }
        } catch (IOException unused) {
            throw new SQLiteException();
        }
    }

    public static synchronized SQLiteDatabase y(Context context) {
        try {
            if (d == null) {
                nb.a("RomUpdateSQliteOpenHelper", "create db");
                SQLiteDatabase.OpenParams.Builder builder = new SQLiteDatabase.OpenParams.Builder();
                builder.setOpenFlags(16);
                z(context).setOpenParams(builder.build());
                d = z(context).getWritableDatabase();
            }
        } catch (Exception e) {
            nb.a("RomUpdateSQliteOpenHelper", e.getMessage());
        }
        return d;
    }

    public static synchronized yc z(Context context) {
        try {
            if (c == null) {
                yc ycVar = new yc(context, "rom_update.db", null, 8);
                nb.a("RomUpdateSQliteOpenHelper", "init");
                ycVar.b = "/assets/tables.txt";
                ycVar.a = 8;
                VarHandle.storeStoreFence();
                c = ycVar;
            }
        } catch (Throwable th) {
            throw th;
        }
        return c;
    }

    public final void B(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        x(sQLiteDatabase, this.b);
        nb.a("RomUpdateSQliteOpenHelper", "drop and create, new version:" + i2 + "  old version:" + i);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        nb.a("RomUpdateSQliteOpenHelper", "oncreate");
        int i = this.a;
        B(sQLiteDatabase, i, i);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        nb.a("RomUpdateSQliteOpenHelper", "onDowngrade");
        B(sQLiteDatabase, i, i2);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        nb.a("RomUpdateSQliteOpenHelper", "onUpgrade");
        if (i2 >= 8) {
            x(sQLiteDatabase, this.b);
            nb.a("RomUpdateSQliteOpenHelper", "drop and create, new version:" + i2 + "  old version:" + i);
        }
    }
}
