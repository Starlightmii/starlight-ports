package ga;

import android.database.sqlite.SQLiteDatabase;
import com.oplus.ota.shelf.s;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ HashMap f9166b;
    public final /* synthetic */ String c;
    public final /* synthetic */ s d;

    public /* synthetic */ a(s sVar, HashMap map, String str, int i9) {
        this.f9165a = i9;
        this.d = sVar;
        this.f9166b = map;
        this.c = str;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f9165a) {
            case 0:
                SQLiteDatabase writableDatabase = ((com.oplus.nearx.track.internal.db.c) this.d.f8189a).getWritableDatabase();
                int iN = s.n();
                writableDatabase.beginTransaction();
                try {
                    try {
                        for (Map.Entry entry : this.f9166b.entrySet()) {
                            int iIntValue = entry.getValue() != null ? ((Integer) entry.getValue()).intValue() : 0;
                            if (iIntValue > 0) {
                                long jLongValue = ((Long) entry.getKey()).longValue();
                                e eVarU = s.u(writableDatabase, this.c, jLongValue, s.o(jLongValue), iN);
                                eVarU.f9186l += (long) iIntValue;
                                eVarU.f9194t = System.currentTimeMillis();
                                s.z(writableDatabase, eVarU);
                            }
                        }
                        writableDatabase.setTransactionSuccessful();
                        break;
                    } catch (Exception e3) {
                        v8.d.d(5, "DataReconciliationDaoImpl", "insertOrUpdateUploadRequestCountBatch error: appId=" + this.c + ", " + e3.getMessage(), e3);
                        break;
                    }
                    return null;
                } finally {
                    writableDatabase.endTransaction();
                }
            default:
                SQLiteDatabase writableDatabase2 = ((com.oplus.nearx.track.internal.db.c) this.d.f8189a).getWritableDatabase();
                int iN2 = s.n();
                writableDatabase2.beginTransaction();
                try {
                    try {
                        for (Map.Entry entry2 : this.f9166b.entrySet()) {
                            int iIntValue2 = entry2.getValue() != null ? ((Integer) entry2.getValue()).intValue() : 0;
                            if (iIntValue2 > 0) {
                                long jLongValue2 = ((Long) entry2.getKey()).longValue();
                                e eVarU2 = s.u(writableDatabase2, this.c, jLongValue2, s.o(jLongValue2), iN2);
                                eVarU2.f9185k += (long) iIntValue2;
                                eVarU2.f9194t = System.currentTimeMillis();
                                s.z(writableDatabase2, eVarU2);
                            }
                        }
                        writableDatabase2.setTransactionSuccessful();
                        break;
                    } catch (Exception e10) {
                        v8.d.d(5, "DataReconciliationDaoImpl", "insertOrUpdateUploadAttemptBatch error: appId=" + this.c + ", " + e10.getMessage(), e10);
                        break;
                    }
                    return null;
                } finally {
                    writableDatabase2.endTransaction();
                }
        }
    }
}
