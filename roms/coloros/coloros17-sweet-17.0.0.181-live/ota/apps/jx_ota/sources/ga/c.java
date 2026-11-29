package ga;

import android.database.sqlite.SQLiteDatabase;
import com.oplus.drs.core.reconciliation.UploadFailReason;
import com.oplus.ota.shelf.s;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HashMap f9171a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f9172b;
    public final /* synthetic */ UploadFailReason c;
    public final /* synthetic */ int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s f9173e;

    public c(s sVar, HashMap map, String str, UploadFailReason uploadFailReason, int i9) {
        this.f9173e = sVar;
        this.f9171a = map;
        this.f9172b = str;
        this.c = uploadFailReason;
        this.d = i9;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        SQLiteDatabase writableDatabase = ((com.oplus.nearx.track.internal.db.c) this.f9173e.f8189a).getWritableDatabase();
        int iN = s.n();
        writableDatabase.beginTransaction();
        try {
            try {
                for (Map.Entry entry : this.f9171a.entrySet()) {
                    int iIntValue = entry.getValue() != null ? ((Integer) entry.getValue()).intValue() : 0;
                    if (iIntValue > 0) {
                        long jLongValue = ((Long) entry.getKey()).longValue();
                        e eVarU = s.u(writableDatabase, this.f9172b, jLongValue, s.o(jLongValue), iN);
                        String strB = a.a.b(this.c.getCode(), iIntValue, eVarU.f9187m);
                        if (this.d > 0) {
                            strB = a.a.c(strB);
                        }
                        eVarU.f9187m = strB;
                        eVarU.f9194t = System.currentTimeMillis();
                        s.z(writableDatabase, eVarU);
                    }
                }
                writableDatabase.setTransactionSuccessful();
            } catch (Exception e3) {
                v8.d.d(5, "DataReconciliationDaoImpl", "insertOrUpdateUploadFailedBatch error: appId=" + this.f9172b + ", " + e3.getMessage(), e3);
            }
            return null;
        } finally {
            writableDatabase.endTransaction();
        }
    }
}
