package ya;

import com.oplus.drs.rom.sdk.comm.strategy.IpcFailoverManager;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f13661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f13662b;
    public final /* synthetic */ byte[] c;
    public final /* synthetic */ c d;

    public b(c cVar, long j2, ArrayList arrayList, byte[] bArr) {
        this.d = cVar;
        this.f13661a = j2;
        this.f13662b = arrayList;
        this.c = bArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c cVar = this.d;
        if (cVar.f13675o.get()) {
            return;
        }
        AtomicBoolean atomicBoolean = cVar.f13674n;
        if (atomicBoolean.get()) {
            long j2 = cVar.f13676p.get();
            long j3 = this.f13661a;
            if (j2 == j3) {
                Long lValueOf = Long.valueOf(j3);
                ArrayList arrayList = this.f13662b;
                Integer numValueOf = Integer.valueOf(arrayList.size());
                byte[] bArr = this.c;
                com.oplus.drs.rom.sdk.comm.log.c.c("DRS_SDK_COMMON_UploadStrategyManager", "IPC call timeout, force release and retry. token=%s, ids=%s, bodyBytes=%s", null, lValueOf, numValueOf, Integer.valueOf(bArr != null ? bArr.length : 0));
                try {
                    cVar.f13666f.f(arrayList);
                    IpcFailoverManager.a(cVar.f13665e, cVar.f13669i, "IPC call timeout");
                } catch (Throwable unused) {
                }
                atomicBoolean.set(false);
                cVar.f13673m.compareAndSet(true, false);
                cVar.e();
            }
        }
    }
}
