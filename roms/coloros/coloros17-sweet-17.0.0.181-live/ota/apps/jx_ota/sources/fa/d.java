package fa;

import com.oplus.drs.core.reconciliation.UploadFailReason;
import com.oplus.ota.shelf.s;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f8892a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ HashMap f8893b;
    public final /* synthetic */ UploadFailReason c;
    public final /* synthetic */ int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e f8894e;

    public d(e eVar, String str, HashMap map, UploadFailReason uploadFailReason, int i9) {
        this.f8894e = eVar;
        this.f8892a = str;
        this.f8893b = map;
        this.c = uploadFailReason;
        this.d = i9;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e eVar = this.f8894e;
        try {
            s sVar = eVar.f8897b;
            String str = this.f8892a;
            HashMap map = this.f8893b;
            UploadFailReason uploadFailReason = this.c;
            int i9 = this.d;
            sVar.getClass();
            if (!map.isEmpty()) {
                s.w(new ga.c(sVar, map, str, uploadFailReason, i9));
            }
        } catch (Exception e3) {
            v8.d.d(5, "DataReconciliationManager", "recordUploadFailedBatch error: appId=" + this.f8892a, e3);
        }
        eVar.r();
    }
}
