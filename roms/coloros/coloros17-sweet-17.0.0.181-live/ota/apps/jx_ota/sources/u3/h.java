package u3;

import com.heytap.nearx.tangramconfig.retry.CustomRetryPolicy;
import com.platform.usercenter.account.ams.provider.AcAccountBaseSdkInitProvider;
import com.platform.usercenter.basic.core.mvvm.protocol.BaseProtocolTokenHandleBound;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13251a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f13252b;

    public /* synthetic */ h(Object obj, int i9) {
        this.f13251a = i9;
        this.f13252b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f13251a) {
            case 0:
                i iVar = (i) this.f13252b;
                iVar.getClass();
                ((v3.h) iVar.d).d(new androidx.window.area.c(iVar, 18));
                return;
            case 1:
                CustomRetryPolicy.retry$lambda$0((CustomRetryPolicy) this.f13252b);
                return;
            case 2:
                wa.b bVar = (wa.b) this.f13252b;
                AtomicBoolean atomicBoolean = bVar.f13542i;
                if (atomicBoolean.compareAndSet(false, true)) {
                    try {
                        bVar.a();
                        break;
                    } catch (Throwable th) {
                        try {
                            com.oplus.drs.rom.sdk.comm.log.c.c("DRS_SDK_COMM_TrackSender", "drainLoop exception", th, new Object[0]);
                        } finally {
                            atomicBoolean.set(false);
                        }
                        break;
                    }
                    return;
                }
                return;
            case 3:
                sc.b bVar2 = (sc.b) this.f13252b;
                AtomicBoolean atomicBoolean2 = (AtomicBoolean) bVar2.d;
                if (atomicBoolean2.compareAndSet(false, true)) {
                    try {
                        bVar2.b();
                        break;
                    } catch (Throwable th2) {
                        try {
                            com.oplus.drs.rom.sdk.comm.log.c.c("DRS_SDK_COMM_StandaloneDbConsumer", "drainLoop exception", th2, new Object[0]);
                        } finally {
                            atomicBoolean2.set(false);
                        }
                        break;
                    }
                    return;
                }
                return;
            case 4:
                ((AcAccountBaseSdkInitProvider) this.f13252b).a();
                return;
            default:
                ((BaseProtocolTokenHandleBound) this.f13252b).lambda$fetchFromNetwork$4();
                return;
        }
    }
}
