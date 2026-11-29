package xa;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import com.oplus.drs.rom.sdk.comm.router.IpcChannelChooser$Transport;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final long[] f13603j = {5000, 15000, 30000, 60000};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f13604a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final oa.b f13605b;
    public final ua.a c;
    public final ta.d d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Handler f13606e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicBoolean f13607f = new AtomicBoolean(false);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AtomicBoolean f13608g = new AtomicBoolean(false);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f13609h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f13610i = false;

    public c(Context context, String str, oa.b bVar, ua.a aVar) {
        Context applicationContext = context.getApplicationContext();
        context = applicationContext != null ? applicationContext : context;
        this.f13604a = str;
        this.f13605b = bVar;
        this.c = aVar;
        this.d = ta.d.e(context);
        HandlerThread handlerThread = new HandlerThread("drs-sdk-standalone-sender");
        handlerThread.start();
        this.f13606e = new Handler(handlerThread.getLooper());
    }

    /* JADX WARN: Code duplicated, block: B:53:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:55:0x01de  */
    public final void a() {
        boolean zI;
        int i9;
        long j2;
        int i10;
        ArrayList arrayList;
        char c;
        IpcChannelChooser$Transport ipcChannelChooser$TransportA = this.c.a();
        long j3 = this.c.d.get();
        if (ipcChannelChooser$TransportA != IpcChannelChooser$Transport.LOCAL_PROVIDER) {
            com.oplus.drs.rom.sdk.comm.log.c.b("DRS_SDK_COMM_StandaloneProviderSender", "drainLoop: not LOCAL_PROVIDER (current=%s), exit", ipcChannelChooser$TransportA);
            return;
        }
        com.oplus.drs.rom.sdk.comm.log.c.b("DRS_SDK_COMM_StandaloneProviderSender", "drainLoop start: epoch=%s, appId=%s, recycledOrphans=%s", Long.valueOf(j3), this.f13604a, Integer.valueOf(this.f13605b.j(j3)));
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i11 = 0;
        int i12 = 0;
        while (!this.f13608g.get()) {
            if (!this.c.e(ipcChannelChooser$TransportA, j3)) {
                com.oplus.drs.rom.sdk.comm.log.c.e("DRS_SDK_COMM_StandaloneProviderSender", "drainLoop: transport/epoch mismatch, exit. totalSent=%s, rounds=%s", Integer.valueOf(i11), Integer.valueOf(i12));
                return;
            }
            int iC = this.f13605b.c(j3);
            if (iC <= 0) {
                com.oplus.drs.rom.sdk.comm.log.c.b("DRS_SDK_COMM_StandaloneProviderSender", "drainLoop: nothing to claim, exit. totalSent=%s, rounds=%s, costMs=%s", Integer.valueOf(i11), Integer.valueOf(i12), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                return;
            }
            int i13 = i12 + 1;
            List<ClientDataEntity> listH = this.f13605b.h(j3);
            if (listH == null || listH.isEmpty()) {
                return;
            }
            com.oplus.drs.rom.sdk.comm.log.c.b("DRS_SDK_COMM_StandaloneProviderSender", "drainLoop round #%s: claimed=%s, queried=%s, epoch=%s", Integer.valueOf(i13), Integer.valueOf(iC), Integer.valueOf(listH.size()), Long.valueOf(j3));
            HashSet hashSet = new HashSet(listH.size() * 2);
            for (ClientDataEntity clientDataEntity : listH) {
                if (clientDataEntity != null) {
                    hashSet.add(Long.valueOf(clientDataEntity.getId()));
                }
            }
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            StringBuilder sb2 = new StringBuilder();
            sb2.append('[');
            ArrayList arrayList5 = new ArrayList();
            int i14 = 2;
            for (ClientDataEntity clientDataEntity2 : listH) {
                if (clientDataEntity2 == null) {
                    i9 = i11;
                    ipcChannelChooser$TransportA = ipcChannelChooser$TransportA;
                    j2 = jCurrentTimeMillis;
                    i10 = i13;
                    arrayList = arrayList5;
                    c = '[';
                } else {
                    String data = clientDataEntity2.getData();
                    if (TextUtils.isEmpty(data)) {
                        i9 = i11;
                    } else {
                        i9 = i11;
                        try {
                            new JSONObject(data);
                            Charset charset = StandardCharsets.UTF_8;
                            j2 = jCurrentTimeMillis;
                            int length = data.getBytes(charset).length;
                            int i15 = !arrayList5.isEmpty() ? 1 : 0;
                            if (arrayList5.isEmpty()) {
                                i10 = i13;
                            } else {
                                i10 = i13;
                                if (i14 + i15 + length > 614400) {
                                    sb2.append(']');
                                    ipcChannelChooser$TransportA = ipcChannelChooser$TransportA;
                                    arrayList2.add(new b(new ArrayList(arrayList5), sb2.toString().getBytes(charset)));
                                    StringBuilder sb3 = new StringBuilder();
                                    c = '[';
                                    sb3.append('[');
                                    arrayList = new ArrayList();
                                    sb2 = sb3;
                                    i14 = 2;
                                    i15 = 0;
                                }
                                if (arrayList.isEmpty() || i14 + length <= 614400) {
                                    if (!arrayList.isEmpty()) {
                                        sb2.append(',');
                                    }
                                    sb2.append(data);
                                    arrayList.add(Long.valueOf(clientDataEntity2.getId()));
                                    i14 = i15 + length + i14;
                                } else {
                                    com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMM_StandaloneProviderSender", "single row too large, will delete: id=%s, bytes=%s", null, Long.valueOf(clientDataEntity2.getId()), Integer.valueOf(length));
                                    arrayList3.add(Long.valueOf(clientDataEntity2.getId()));
                                }
                            }
                            arrayList = arrayList5;
                            c = '[';
                            if (arrayList.isEmpty()) {
                                if (!arrayList.isEmpty()) {
                                    sb2.append(',');
                                }
                                sb2.append(data);
                                arrayList.add(Long.valueOf(clientDataEntity2.getId()));
                                i14 = i15 + length + i14;
                            } else {
                                if (!arrayList.isEmpty()) {
                                    sb2.append(',');
                                }
                                sb2.append(data);
                                arrayList.add(Long.valueOf(clientDataEntity2.getId()));
                                i14 = i15 + length + i14;
                            }
                        } catch (Throwable unused) {
                            ipcChannelChooser$TransportA = ipcChannelChooser$TransportA;
                            j2 = jCurrentTimeMillis;
                            i10 = i13;
                            arrayList = arrayList5;
                            c = '[';
                            com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMM_StandaloneProviderSender", "poison row, will delete: id=%s", null, Long.valueOf(clientDataEntity2.getId()));
                            arrayList4.add(Long.valueOf(clientDataEntity2.getId()));
                        }
                    }
                    ipcChannelChooser$TransportA = ipcChannelChooser$TransportA;
                    j2 = jCurrentTimeMillis;
                    i10 = i13;
                    arrayList = arrayList5;
                    c = '[';
                    com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMM_StandaloneProviderSender", "poison row, will delete: id=%s", null, Long.valueOf(clientDataEntity2.getId()));
                    arrayList4.add(Long.valueOf(clientDataEntity2.getId()));
                }
                arrayList5 = arrayList;
                i11 = i9;
                jCurrentTimeMillis = j2;
                i13 = i10;
                ipcChannelChooser$TransportA = ipcChannelChooser$TransportA;
            }
            int size = i11;
            IpcChannelChooser$Transport ipcChannelChooser$Transport = ipcChannelChooser$TransportA;
            long j4 = jCurrentTimeMillis;
            int i16 = i13;
            ArrayList arrayList6 = arrayList5;
            if (!arrayList6.isEmpty()) {
                sb2.append(']');
                arrayList2.add(new b(new ArrayList(arrayList6), sb2.toString().getBytes(StandardCharsets.UTF_8)));
            }
            com.oplus.drs.rom.sdk.comm.log.c.b("DRS_SDK_COMM_StandaloneProviderSender", "drainLoop: rows=%s -> slices=%s, poison=%s, oversized=%s", Integer.valueOf(listH.size()), Integer.valueOf(arrayList2.size()), Integer.valueOf(arrayList4.size()), Integer.valueOf(arrayList3.size()));
            if (!arrayList4.isEmpty()) {
                int iD = this.f13605b.d(arrayList4, j3);
                hashSet.removeAll(arrayList4);
                com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMM_StandaloneProviderSender", "drop %s poison rows, deleted=%s", null, Integer.valueOf(arrayList4.size()), Integer.valueOf(iD));
                if (iD < arrayList4.size()) {
                    this.f13605b.k(arrayList4, j3);
                }
            }
            if (!arrayList3.isEmpty()) {
                int iD2 = this.f13605b.d(arrayList3, j3);
                hashSet.removeAll(arrayList3);
                com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMM_StandaloneProviderSender", "drop %s oversized rows (>%sB), deleted=%s", null, Integer.valueOf(arrayList3.size()), 614400, Integer.valueOf(iD2));
                if (iD2 < arrayList3.size()) {
                    this.f13605b.k(arrayList3, j3);
                }
            }
            int i17 = 0;
            while (i17 < arrayList2.size()) {
                b bVar = (b) arrayList2.get(i17);
                IpcChannelChooser$Transport ipcChannelChooser$Transport2 = ipcChannelChooser$Transport;
                if (!this.c.e(ipcChannelChooser$Transport2, j3)) {
                    this.f13605b.k(new ArrayList(hashSet), j3);
                    com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMM_StandaloneProviderSender", "transport changed mid-flight, release remaining=%s", null, Integer.valueOf(hashSet.size()));
                    return;
                }
                String string = UUID.randomUUID().toString();
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                int i18 = i17 + 1;
                ipcChannelChooser$Transport = ipcChannelChooser$Transport2;
                com.oplus.drs.rom.sdk.comm.log.c.b("DRS_SDK_COMM_StandaloneProviderSender", "drainLoop: sending slice[%s/%s] rows=%s, bodyBytes=%s, reqId=%s", Integer.valueOf(i18), Integer.valueOf(arrayList2.size()), Integer.valueOf(bVar.f13601a.size()), Integer.valueOf(bVar.f13602b.length), string);
                try {
                    zI = this.d.i(string, bVar.f13602b);
                } catch (Throwable th) {
                    com.oplus.drs.rom.sdk.comm.log.c.c("DRS_SDK_COMM_StandaloneProviderSender", "providerClient.insertTrack threw, costMs=%s", th, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis2));
                    zI = false;
                }
                long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis2;
                if (!zI) {
                    this.f13605b.k(new ArrayList(hashSet), j3);
                    com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMM_StandaloneProviderSender", "insert to main failed, slice[%s/%s] rows=%s, release remaining=%s, costMs=%s, will retry with backoff", null, Integer.valueOf(i18), Integer.valueOf(arrayList2.size()), Integer.valueOf(bVar.f13601a.size()), Integer.valueOf(hashSet.size()), Long.valueOf(jCurrentTimeMillis3));
                    synchronized (this) {
                        this.f13609h++;
                    }
                    if (this.f13608g.get()) {
                        return;
                    }
                    synchronized (this) {
                        try {
                            if (!this.f13610i) {
                                long j10 = f13603j[Math.min(this.f13609h, 3)];
                                this.f13610i = true;
                                this.f13606e.postDelayed(new a(this, 1), j10);
                                com.oplus.drs.rom.sdk.comm.log.c.e("DRS_SDK_COMM_StandaloneProviderSender", "scheduleRetryAfterFailure: streak=%s, delayMs=%s", Integer.valueOf(this.f13609h), Long.valueOf(j10));
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    return;
                }
                int iD3 = this.f13605b.d(bVar.f13601a, j3);
                hashSet.removeAll(bVar.f13601a);
                size = bVar.f13601a.size() + size;
                com.oplus.drs.rom.sdk.comm.log.c.b("DRS_SDK_COMM_StandaloneProviderSender", "drainLoop: slice[%s/%s] ok, rows=%s, costMs=%s, totalSent=%s", Integer.valueOf(i18), Integer.valueOf(arrayList2.size()), Integer.valueOf(bVar.f13601a.size()), Long.valueOf(jCurrentTimeMillis3), Integer.valueOf(size));
                if (iD3 < bVar.f13601a.size()) {
                    com.oplus.drs.rom.sdk.comm.log.c.c("DRS_SDK_COMM_StandaloneProviderSender", "deleteByIdsAndEpoch partial: expected=%s, deleted=%s, force release to retry", null, Integer.valueOf(bVar.f13601a.size()), Integer.valueOf(iD3));
                    this.f13605b.k(bVar.f13601a, j3);
                }
                synchronized (this) {
                    this.f13609h = 0;
                }
                i17 = i18;
            }
            i11 = size;
            jCurrentTimeMillis = j4;
            i12 = i16;
            ipcChannelChooser$TransportA = ipcChannelChooser$Transport;
        }
    }

    public final void b() {
        AtomicBoolean atomicBoolean = this.f13607f;
        if (atomicBoolean.compareAndSet(false, true)) {
            try {
                a();
            } catch (Throwable th) {
                try {
                    com.oplus.drs.rom.sdk.comm.log.c.c("DRS_SDK_COMM_StandaloneProviderSender", "drainLoop exception", th, new Object[0]);
                } finally {
                    atomicBoolean.set(false);
                }
            }
        }
    }

    public final void c() {
        if (this.f13608g.get()) {
            return;
        }
        synchronized (this) {
            this.f13610i = false;
        }
        this.f13606e.post(new a(this, 0));
    }
}
