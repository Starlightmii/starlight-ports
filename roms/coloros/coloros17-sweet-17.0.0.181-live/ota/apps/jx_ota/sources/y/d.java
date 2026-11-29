package y;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import com.oplus.ota.shelf.s;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13623a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f13624b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f13625e;

    public /* synthetic */ d(String str, Context context, com.oplus.ota.enterprise.download.b bVar, int i9, int i10) {
        this.f13623a = i10;
        this.f13624b = str;
        this.c = context;
        this.d = bVar;
        this.f13625e = i9;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f13623a) {
            case 0:
                return g.a(this.f13624b, (Context) this.c, (com.oplus.ota.enterprise.download.b) this.d, this.f13625e);
            case 1:
                try {
                    return g.a(this.f13624b, (Context) this.c, (com.oplus.ota.enterprise.download.b) this.d, this.f13625e);
                } catch (Throwable unused) {
                    return new f(-3);
                }
            default:
                SQLiteDatabase writableDatabase = ((com.oplus.nearx.track.internal.db.c) ((s) this.d).f8189a).getWritableDatabase();
                int iN = s.n();
                writableDatabase.beginTransaction();
                try {
                    try {
                        for (Map.Entry entry : ((HashMap) this.c).entrySet()) {
                            int iIntValue = entry.getValue() != null ? ((Integer) entry.getValue()).intValue() : 0;
                            if (iIntValue > 0) {
                                long jLongValue = ((Long) entry.getKey()).longValue();
                                ga.e eVarU = s.u(writableDatabase, this.f13624b, jLongValue, s.o(jLongValue), iN);
                                long j2 = iIntValue;
                                eVarU.f9189o += j2;
                                eVarU.f9188n = a.a.b(this.f13625e, j2, eVarU.f9188n);
                                eVarU.f9194t = System.currentTimeMillis();
                                s.z(writableDatabase, eVarU);
                            }
                        }
                        writableDatabase.setTransactionSuccessful();
                        break;
                    } catch (Exception e3) {
                        v8.d.d(5, "DataReconciliationDaoImpl", "insertOrUpdateUploadedBatch error: appId=" + this.f13624b + ", " + e3.getMessage(), e3);
                    }
                    return null;
                } finally {
                    writableDatabase.endTransaction();
                }
        }
    }

    public d(s sVar, HashMap map, String str, int i9) {
        this.f13623a = 2;
        this.d = sVar;
        this.c = map;
        this.f13624b = str;
        this.f13625e = i9;
    }
}
