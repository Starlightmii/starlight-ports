package ga;

import com.oplus.ota.shelf.s;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9174a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f9175b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s f9176e;

    public /* synthetic */ d(s sVar, String str, long j2, long j3, int i9) {
        this.f9174a = i9;
        this.f9176e = sVar;
        this.f9175b = str;
        this.c = j2;
        this.d = j3;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f9174a) {
            case 0:
                long j2 = this.c;
                s sVar = this.f9176e;
                String str = this.f9175b;
                try {
                    e eVarC = s.c(sVar, str, j2);
                    long j3 = eVarC.f9189o;
                    long j4 = this.d;
                    eVarC.f9189o = j3 + j4;
                    eVarC.f9194t = System.currentTimeMillis();
                    s.e(sVar, eVarC);
                    v8.d.e("DataReconciliationDaoImpl", String.format("insertOrUpdateUploaded: appId=%s, time=%d, count=%d", str, Long.valueOf(j2), Long.valueOf(j4)));
                } catch (Exception e3) {
                    v8.d.d(5, "DataReconciliationDaoImpl", dc.a.f("insertOrUpdateUploaded error: appId=", str, ", ", e3.getMessage()), e3);
                    return null;
                }
                break;
            case 1:
                long j10 = this.c;
                s sVar2 = this.f9176e;
                String str2 = this.f9175b;
                try {
                    e eVarC2 = s.c(sVar2, str2, j10);
                    long j11 = eVarC2.f9179e;
                    long j12 = this.d;
                    eVarC2.f9179e = j11 + j12;
                    eVarC2.f9194t = System.currentTimeMillis();
                    s.e(sVar2, eVarC2);
                    v8.d.e("DataReconciliationDaoImpl", String.format("insertOrUpdateReceived: appId=%s, time=%d, count=%d, total=%d", str2, Long.valueOf(j10), Long.valueOf(j12), Long.valueOf(eVarC2.f9179e)));
                } catch (Exception e10) {
                    v8.d.d(5, "DataReconciliationDaoImpl", dc.a.f("insertOrUpdateReceived error: appId=", str2, ", ", e10.getMessage()), e10);
                    return null;
                }
                break;
            case 2:
                long j13 = this.c;
                s sVar3 = this.f9176e;
                String str3 = this.f9175b;
                try {
                    e eVarC3 = s.c(sVar3, str3, j13);
                    long j14 = eVarC3.f9182h;
                    long j15 = this.d;
                    eVarC3.f9182h = j14 + j15;
                    eVarC3.f9194t = System.currentTimeMillis();
                    s.z(((com.oplus.nearx.track.internal.db.c) sVar3.f8189a).getWritableDatabase(), eVarC3);
                    v8.d.e("DataReconciliationDaoImpl", String.format("insertOrUpdateCached: appId=%s, time=%d, count=%d, flag=%d", str3, Long.valueOf(j13), Long.valueOf(j15), 0));
                } catch (Exception e11) {
                    v8.d.d(5, "DataReconciliationDaoImpl", dc.a.f("insertOrUpdateCached error: appId=", str3, ", ", e11.getMessage()), e11);
                    return null;
                }
                break;
            default:
                long j16 = this.c;
                s sVar4 = this.f9176e;
                String str4 = this.f9175b;
                try {
                    e eVarC4 = s.c(sVar4, str4, j16);
                    long j17 = eVarC4.f9185k;
                    long j18 = this.d;
                    eVarC4.f9185k = j17 + j18;
                    eVarC4.f9194t = System.currentTimeMillis();
                    s.e(sVar4, eVarC4);
                    v8.d.e("DataReconciliationDaoImpl", String.format("insertOrUpdateUploadAttempt: appId=%s, time=%d, count=%d", str4, Long.valueOf(j16), Long.valueOf(j18)));
                } catch (Exception e12) {
                    v8.d.d(5, "DataReconciliationDaoImpl", dc.a.f("insertOrUpdateUploadAttempt error: appId=", str4, ", ", e12.getMessage()), e12);
                    return null;
                }
                break;
        }
        return null;
    }
}
