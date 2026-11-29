package ga;

import com.oplus.drs.core.reconciliation.ClearReason;
import com.oplus.drs.core.reconciliation.FilterReason;
import com.oplus.drs.core.reconciliation.FlowControlReason;
import com.oplus.drs.core.reconciliation.UploadFailReason;
import com.oplus.drs.core.reconciliation.ValidationReason;
import com.oplus.ota.shelf.s;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9167a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f9168b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s f9169e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Enum f9170f;

    public /* synthetic */ b(s sVar, String str, long j2, Enum r6, long j3, int i9) {
        this.f9167a = i9;
        this.f9169e = sVar;
        this.f9168b = str;
        this.c = j2;
        this.f9170f = r6;
        this.d = j3;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f9167a) {
            case 0:
                UploadFailReason uploadFailReason = (UploadFailReason) this.f9170f;
                long j2 = this.c;
                s sVar = this.f9169e;
                long j3 = this.d;
                String str = this.f9168b;
                try {
                    e eVarC = s.c(sVar, str, j2);
                    eVarC.f9187m = a.a.b(uploadFailReason.getCode(), j3, eVarC.f9187m);
                    eVarC.f9188n = a.a.b(0, j3, eVarC.f9188n);
                    eVarC.f9194t = System.currentTimeMillis();
                    s.z(((com.oplus.nearx.track.internal.db.c) sVar.f8189a).getWritableDatabase(), eVarC);
                    v8.d.e("DataReconciliationDaoImpl", String.format("insertOrUpdateUploadFailed: appId=%s, time=%d, count=%d, reason=%s, retry=%d", str, Long.valueOf(j2), Long.valueOf(j3), uploadFailReason.getDescription(), 0));
                } catch (Exception e3) {
                    v8.d.d(5, "DataReconciliationDaoImpl", dc.a.f("insertOrUpdateUploadFailed error: appId=", str, ", ", e3.getMessage()), e3);
                    return null;
                }
                break;
            case 1:
                long j4 = this.d;
                ClearReason clearReason = (ClearReason) this.f9170f;
                long j10 = this.c;
                s sVar2 = this.f9169e;
                String str2 = this.f9168b;
                try {
                    e eVarC2 = s.c(sVar2, str2, j10);
                    eVarC2.f9190p = a.a.b(clearReason.getCode(), j4, eVarC2.f9190p);
                    eVarC2.f9194t = System.currentTimeMillis();
                    s.e(sVar2, eVarC2);
                    v8.d.e("DataReconciliationDaoImpl", String.format("insertOrUpdateCleared: appId=%s, time=%d, count=%d, reason=%s", str2, Long.valueOf(j10), Long.valueOf(j4), clearReason.getDescription()));
                } catch (Exception e10) {
                    v8.d.d(5, "DataReconciliationDaoImpl", dc.a.f("insertOrUpdateCleared error: appId=", str2, ", ", e10.getMessage()), e10);
                    return null;
                }
                break;
            case 2:
                long j11 = this.d;
                ValidationReason validationReason = (ValidationReason) this.f9170f;
                long j12 = this.c;
                s sVar3 = this.f9169e;
                String str3 = this.f9168b;
                try {
                    e eVarC3 = s.c(sVar3, str3, j12);
                    eVarC3.f9180f = a.a.b(validationReason.getCode(), j11, eVarC3.f9180f);
                    eVarC3.f9194t = System.currentTimeMillis();
                    s.e(sVar3, eVarC3);
                    v8.d.e("DataReconciliationDaoImpl", String.format("insertOrUpdateValidationFailed: appId=%s, time=%d, count=%d, reason=%s", str3, Long.valueOf(j12), Long.valueOf(j11), validationReason.getDescription()));
                } catch (Exception e11) {
                    v8.d.d(5, "DataReconciliationDaoImpl", dc.a.f("insertOrUpdateValidationFailed error: appId=", str3, ", ", e11.getMessage()), e11);
                    return null;
                }
                break;
            case 3:
                long j13 = this.d;
                FilterReason filterReason = (FilterReason) this.f9170f;
                long j14 = this.c;
                s sVar4 = this.f9169e;
                String str4 = this.f9168b;
                try {
                    e eVarC4 = s.c(sVar4, str4, j14);
                    eVarC4.f9181g = a.a.b(filterReason.getCode(), j13, eVarC4.f9181g);
                    eVarC4.f9194t = System.currentTimeMillis();
                    s.e(sVar4, eVarC4);
                    v8.d.e("DataReconciliationDaoImpl", String.format("insertOrUpdateFiltered: appId=%s, time=%d, count=%d, reason=%s", str4, Long.valueOf(j14), Long.valueOf(j13), filterReason.getDescription()));
                } catch (Exception e12) {
                    v8.d.d(5, "DataReconciliationDaoImpl", dc.a.f("insertOrUpdateFiltered error: appId=", str4, ", ", e12.getMessage()), e12);
                    return null;
                }
                break;
            default:
                long j15 = this.d;
                FlowControlReason flowControlReason = (FlowControlReason) this.f9170f;
                long j16 = this.c;
                s sVar5 = this.f9169e;
                String str5 = this.f9168b;
                try {
                    e eVarC5 = s.c(sVar5, str5, j16);
                    eVarC5.f9184j = a.a.b(flowControlReason.getCode(), j15, eVarC5.f9184j);
                    eVarC5.f9194t = System.currentTimeMillis();
                    s.e(sVar5, eVarC5);
                    v8.d.e("DataReconciliationDaoImpl", String.format("insertOrUpdateFlowControl: appId=%s, time=%d, triggerCount=%d, reason=%s", str5, Long.valueOf(j16), Long.valueOf(j15), flowControlReason.getDescription()));
                } catch (Exception e13) {
                    v8.d.d(5, "DataReconciliationDaoImpl", dc.a.f("insertOrUpdateFlowControl error: appId=", str5, ", ", e13.getMessage()), e13);
                    return null;
                }
                break;
        }
        return null;
    }
}
