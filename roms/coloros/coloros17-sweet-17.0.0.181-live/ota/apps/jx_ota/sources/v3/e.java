package v3;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import com.google.android.datatransport.Priority;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f13352a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q3.b f13353b;

    public /* synthetic */ e(long j2, q3.b bVar) {
        this.f13352a = j2;
        this.f13353b = bVar;
    }

    @Override // v3.f
    public final Object apply(Object obj) {
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(this.f13352a));
        q3.b bVar = this.f13353b;
        String str = bVar.f12629a;
        Priority priority = bVar.c;
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{str, String.valueOf(y3.a.a(priority))}) < 1) {
            contentValues.put("backend_name", bVar.f12629a);
            contentValues.put("priority", Integer.valueOf(y3.a.a(priority)));
            sQLiteDatabase.insert("transport_contexts", null, contentValues);
        }
        return null;
    }
}
