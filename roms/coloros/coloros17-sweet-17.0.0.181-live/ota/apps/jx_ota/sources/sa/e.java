package sa;

import com.heytap.msp.okipc.IPCRawCall;
import com.heytap.msp.okipc.client.EventListener;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public final class e extends EventListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicLong f13056a = new AtomicLong();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicLong f13057b = new AtomicLong();
    public final AtomicLong c = new AtomicLong();

    public static String a(int i9) {
        if (i9 >= 1024) {
            return String.format("%.2fKB", Double.valueOf(((double) i9) / 1024.0d));
        }
        return i9 + "B";
    }

    @Override // com.heytap.msp.okipc.client.EventListener
    public final void callEnd(IPCRawCall iPCRawCall) {
        com.oplus.drs.rom.sdk.comm.log.c.b("DRS_SDK_COMMON_IPC_CLI", "callEnd: path=%s, statusCode=%d, respBodySize=%s, took=%.2fms, body=%s", iPCRawCall.request().path, Integer.valueOf(iPCRawCall.response() != null ? iPCRawCall.response().statusCode : -1), a((iPCRawCall.response() == null || iPCRawCall.response().body == null) ? 0 : iPCRawCall.response().body.length), Double.valueOf((System.nanoTime() - this.f13056a.get()) / 1000000.0d), new String(iPCRawCall.response().body));
    }

    @Override // com.heytap.msp.okipc.client.EventListener
    public final void callFailed(IPCRawCall iPCRawCall, Throwable th) {
        com.oplus.drs.rom.sdk.comm.log.c.c("DRS_SDK_COMMON_IPC_CLI", "callFailed:  %s, %s, took %sms", null, iPCRawCall.request().path, th, iPCRawCall.request(), Double.valueOf((System.nanoTime() - this.f13056a.get()) / 1000000.0d));
    }

    @Override // com.heytap.msp.okipc.client.EventListener
    public final void callStart(IPCRawCall iPCRawCall) {
        this.f13056a.set(System.nanoTime());
        com.oplus.drs.rom.sdk.comm.log.c.b("DRS_SDK_COMMON_IPC_CLI", "callStart: path=%s, headers=%s, bodySize=%s, body=%s", iPCRawCall.request().path, iPCRawCall.request().headers, a((iPCRawCall.request() == null || iPCRawCall.request().body == null) ? 0 : iPCRawCall.request().body.length), new String(iPCRawCall.request().body));
    }

    @Override // com.heytap.msp.okipc.client.EventListener
    public final void connectEnd(IPCRawCall iPCRawCall) {
        com.oplus.drs.rom.sdk.comm.log.c.b("DRS_SDK_COMMON_IPC_CLI", "connectEnd: %s, took %sms", iPCRawCall.request().getType(), Double.valueOf((System.nanoTime() - this.f13057b.get()) / 1000000.0d));
    }

    @Override // com.heytap.msp.okipc.client.EventListener
    public final void connectFailed(IPCRawCall iPCRawCall, Throwable th) {
        com.oplus.drs.rom.sdk.comm.log.c.c("DRS_SDK_COMMON_IPC_CLI", "connectFailed: %s, took %sms", th, iPCRawCall.request().getType(), Double.valueOf((System.nanoTime() - this.f13057b.get()) / 1000000.0d));
    }

    @Override // com.heytap.msp.okipc.client.EventListener
    public final void connectStart(IPCRawCall iPCRawCall) {
        this.f13057b.set(System.nanoTime());
        com.oplus.drs.rom.sdk.comm.log.c.b("DRS_SDK_COMMON_IPC_CLI", "connectStart: %s:%s", iPCRawCall.request().getType(), iPCRawCall.request().getAuthOrAction());
    }

    @Override // com.heytap.msp.okipc.client.EventListener
    public final void connectionAcquired(IPCRawCall iPCRawCall) {
        com.oplus.drs.rom.sdk.comm.log.c.b("DRS_SDK_COMMON_IPC_CLI", "connectionAcquired", new Object[0]);
    }

    @Override // com.heytap.msp.okipc.client.EventListener
    public final void requestEnd(IPCRawCall iPCRawCall) {
        com.oplus.drs.rom.sdk.comm.log.c.b("DRS_SDK_COMMON_IPC_CLI", "requestEnd, took %sms", Double.valueOf((System.nanoTime() - this.c.get()) / 1000000.0d));
    }

    @Override // com.heytap.msp.okipc.client.EventListener
    public final void requestFailed(IPCRawCall iPCRawCall, Throwable th) {
        com.oplus.drs.rom.sdk.comm.log.c.c("DRS_SDK_COMMON_IPC_CLI", "requestFailed, took %sms", th, Double.valueOf((System.nanoTime() - this.c.get()) / 1000000.0d));
    }

    @Override // com.heytap.msp.okipc.client.EventListener
    public final void requestStart(IPCRawCall iPCRawCall) {
        this.c.set(System.nanoTime());
        com.oplus.drs.rom.sdk.comm.log.c.b("DRS_SDK_COMMON_IPC_CLI", "requestStart: path=%s, headers=%s, bodySize=%s, body=%s", iPCRawCall.request().path, iPCRawCall.request().headers, a((iPCRawCall.request() == null || iPCRawCall.request().body == null) ? 0 : iPCRawCall.request().body.length), new String(iPCRawCall.request().body));
    }
}
