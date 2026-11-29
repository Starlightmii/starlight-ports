package k0;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public final class b implements j0.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f10580b = {"", " OR ROLLBACK ", " OR ABORT ", " OR FAIL ", " OR IGNORE ", " OR REPLACE "};
    public static final String[] c = new String[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SQLiteDatabase f10581a;

    public b(SQLiteDatabase sQLiteDatabase) {
        this.f10581a = sQLiteDatabase;
    }

    public final int a(String str, ContentValues contentValues, String str2) {
        if (contentValues == null || contentValues.size() == 0) {
            throw new IllegalArgumentException("Empty values");
        }
        StringBuilder sb2 = new StringBuilder(120);
        sb2.append("UPDATE ");
        sb2.append(f10580b[5]);
        sb2.append(str);
        sb2.append(" SET ");
        Object[] objArr = new Object[contentValues.size()];
        int i9 = 0;
        for (String str3 : contentValues.keySet()) {
            sb2.append(i9 > 0 ? "," : "");
            sb2.append(str3);
            objArr[i9] = contentValues.get(str3);
            sb2.append("=?");
            i9++;
        }
        if (!TextUtils.isEmpty(str2)) {
            sb2.append(" WHERE ");
            sb2.append(str2);
        }
        SQLiteStatement sQLiteStatementCompileStatement = this.f10581a.compileStatement(sb2.toString());
        aa.g.b(new g(sQLiteStatementCompileStatement), objArr);
        return sQLiteStatementCompileStatement.executeUpdateDelete();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f10581a.close();
    }
}
