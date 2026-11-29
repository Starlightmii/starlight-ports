package sa;

import android.content.Context;
import android.os.SystemClock;
import com.google.android.material.datepicker.i;
import com.heytap.msp.okipc.IPCMethod;
import com.heytap.msp.okipc.IPCRawRequest;
import com.heytap.msp.okipc.client.Call;
import com.heytap.msp.okipc.client.Converter;
import com.heytap.msp.okipc.client.IPCClient;
import com.heytap.msp.okipc.client.IPCClientExecutorFactory;
import com.oplus.drs.core.model.TrackType;
import com.oplus.drs.core.provider.DrsTrackProvider;
import com.oplus.ota.shelf.s;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ScheduledExecutorService f13051g = Executors.newSingleThreadScheduledExecutor(new com.oplus.ota.enterprise.download.c(3));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public IPCClient f13053b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile ScheduledFuture f13055f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile boolean f13052a = false;
    public volatile int c = 10;
    public volatile long d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f13054e = new Object();

    public final void a(Context context, String str) {
        com.oplus.drs.rom.sdk.comm.log.c.e("IPCClientManager", "target IPC pkg: %s", str);
        a aVar = new a();
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(aVar);
        IPCClient iPCClient = new IPCClient(context, str, "com.oplus.framework.network.drs.action.DRS_CHANNEL", dc.a.u("content://", str, ".auth.drs.channel.Provider"), 1, IPCClientExecutorFactory.createDefaultSendExecutor(), IPCClientExecutorFactory.createDefaultReceiveExecutor(), arrayList);
        this.f13053b = iPCClient;
        iPCClient.setEventListenerFactory(new b());
    }

    public final void b(String str, int i9, int i10, String str2, boolean z10, cb.a aVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("appId", str);
            jSONObject.put(DrsTrackProvider.ARG_EVENT_VERSION, i9);
            jSONObject.put(DrsTrackProvider.ARG_SAMPLE_VERSION, i10);
            jSONObject.put("duid", str2);
            jSONObject.put(DrsTrackProvider.ARG_FORCE_FULL, z10);
            d("/getEventRules", jSONObject.toString().getBytes(StandardCharsets.UTF_8), new k9.a(26)).enqueue(new s(aVar));
        } catch (JSONException e3) {
            aVar.h(-1, "build request body failed", e3);
        }
    }

    public final synchronized void c(Context context, TrackType trackType) {
        try {
            if (!this.f13052a) {
                String packageName = "com.oplus.framework.network.drs";
                if (!com.oplus.drs.rom.sdk.comm.d.d(trackType) && TrackType.DCS != trackType) {
                    packageName = context.getPackageName();
                }
                a(context, packageName);
                this.f13052a = true;
                return;
            }
            try {
                String packageName2 = "com.oplus.framework.network.drs";
                if (!com.oplus.drs.rom.sdk.comm.d.d(trackType) && TrackType.DCS != trackType) {
                    packageName2 = context.getPackageName();
                }
                IPCClient iPCClient = this.f13053b;
                if (iPCClient != null && packageName2 != null && !packageName2.equals(iPCClient.targetPkg())) {
                    com.oplus.drs.rom.sdk.comm.log.c.g("IPCClientManager", "ipc client retarget: %s -> %s", null, this.f13053b.targetPkg(), packageName2);
                    try {
                        this.f13053b.unbind();
                    } catch (Throwable unused) {
                    }
                    a(context, packageName2);
                }
            } catch (Throwable th) {
                com.oplus.drs.rom.sdk.comm.log.c.c("IPCClientManager", "initOrReinit: retarget check failed", th, new Object[0]);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final Call d(String str, byte[] bArr, Converter converter) {
        f();
        return new Call(IPCRawRequest.client(this.f13053b.targetPkg(), str, IPCMethod.Service, "com.oplus.framework.network.drs.action.DRS_CHANNEL", null, bArr), this.f13053b, converter);
    }

    public final void e(t9.a aVar) {
        if (this.f13053b == null) {
            com.oplus.drs.rom.sdk.comm.log.c.g("IPCClientManager", "reportException: ipcClient is null, did you call init()?", null, new Object[0]);
        } else {
            d("/reportException", aVar.b().getBytes(StandardCharsets.UTF_8), new i6.e(27)).enqueue(new te.a(26));
        }
    }

    public final void f() {
        this.d = SystemClock.elapsedRealtime();
        long millis = TimeUnit.MINUTES.toMillis(this.c);
        if (millis <= 0) {
            return;
        }
        synchronized (this.f13054e) {
            try {
                if (this.f13055f != null) {
                    this.f13055f.cancel(false);
                    this.f13055f = null;
                }
                this.f13055f = f13051g.schedule(new i(this, 1, millis), millis, TimeUnit.MILLISECONDS);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
