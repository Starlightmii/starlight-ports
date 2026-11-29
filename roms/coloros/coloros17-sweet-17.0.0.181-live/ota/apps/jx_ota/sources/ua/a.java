package ua;

import a8.e;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import android.os.Bundle;
import com.heytap.nearx.tangramconfig.strategy.Fields;
import com.oplus.drs.core.model.TrackType;
import com.oplus.drs.rom.sdk.comm.router.IpcChannelChooser$Transport;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.reflect.w;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ConcurrentHashMap f13312f = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f13313a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TrackType f13314b;
    public final AtomicReference c = new AtomicReference(IpcChannelChooser$Transport.UNINITIALIZED);
    public final AtomicLong d = new AtomicLong(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CopyOnWriteArrayList f13315e = new CopyOnWriteArrayList();

    public a(Context context, TrackType trackType) {
        this.f13313a = e.u(context);
        this.f13314b = trackType;
    }

    public static a c(Context context, TrackType trackType) {
        ConcurrentHashMap concurrentHashMap = f13312f;
        a aVar = (a) concurrentHashMap.get(trackType);
        if (aVar != null) {
            return aVar;
        }
        a aVar2 = new a(context, trackType);
        a aVar3 = (a) concurrentHashMap.putIfAbsent(trackType, aVar2);
        return aVar3 != null ? aVar3 : aVar2;
    }

    public final IpcChannelChooser$Transport a() {
        IpcChannelChooser$Transport ipcChannelChooser$TransportF = f();
        b(ipcChannelChooser$TransportF);
        return ipcChannelChooser$TransportF;
    }

    public final void b(IpcChannelChooser$Transport ipcChannelChooser$Transport) {
        AtomicReference atomicReference = this.c;
        IpcChannelChooser$Transport ipcChannelChooser$Transport2 = (IpcChannelChooser$Transport) atomicReference.get();
        if (ipcChannelChooser$Transport2 != ipcChannelChooser$Transport && atomicReference.compareAndSet(ipcChannelChooser$Transport2, ipcChannelChooser$Transport)) {
            long jIncrementAndGet = this.d.incrementAndGet();
            com.oplus.drs.rom.sdk.comm.log.c.e("DRS_SDK_COMM_IpcChannelChooser", "channel changed: %s -> %s, epoch=%s", ipcChannelChooser$Transport2, ipcChannelChooser$Transport, Long.valueOf(jIncrementAndGet));
            Iterator it = this.f13315e.iterator();
            while (it.hasNext()) {
                try {
                    ((wa.b) it.next()).getClass();
                    com.oplus.drs.rom.sdk.comm.log.c.e("DRS_SDK_COMM_TrackSender", "channel changed: %s -> %s (epoch=%s)", ipcChannelChooser$Transport2, ipcChannelChooser$Transport, Long.valueOf(jIncrementAndGet));
                } catch (Throwable th) {
                    com.oplus.drs.rom.sdk.comm.log.c.c("DRS_SDK_COMM_IpcChannelChooser", "listener error", th, new Object[0]);
                }
            }
        }
    }

    public final void d(String str) {
        com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMM_IpcChannelChooser", "invalidateProbe: reason=%s", null, str);
        c cVar = (c) d.f13319a.getAndSet(null);
        d.f13320b.set(0L);
        com.oplus.drs.rom.sdk.comm.log.c.e("DRS_SDK_COMM_ProviderProbe", "invalidate called, prevResult=%s", cVar);
        b(f());
    }

    public final boolean e(IpcChannelChooser$Transport ipcChannelChooser$Transport, long j2) {
        return this.c.get() == ipcChannelChooser$Transport && this.d.get() == j2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    public final IpcChannelChooser$Transport f() {
        c cVar;
        c cVar2;
        TrackType trackType = this.f13314b;
        boolean zD = com.oplus.drs.rom.sdk.comm.d.d(trackType);
        com.oplus.drs.rom.sdk.comm.log.c.b("DRS_SDK_COMM_IpcChannelChooser", "resolve: trackType=%s, isConnectRemoteDrs=%s", trackType, Boolean.valueOf(zD));
        Context context = this.f13313a;
        if (!zD) {
            if (trackType == TrackType.DCS) {
                com.oplus.drs.rom.sdk.comm.log.c.e("DRS_SDK_COMM_IpcChannelChooser", "resolve: DCS + not connectRemote -> SERVICE_LEGACY", new Object[0]);
                return IpcChannelChooser$Transport.SERVICE_LEGACY;
            }
            boolean zEquals = context.getPackageName().equals(w.u(context));
            IpcChannelChooser$Transport ipcChannelChooser$Transport = zEquals ? IpcChannelChooser$Transport.LOCAL_STANDALONE : IpcChannelChooser$Transport.LOCAL_PROVIDER;
            com.oplus.drs.rom.sdk.comm.log.c.e("DRS_SDK_COMM_IpcChannelChooser", "resolve: OBUS + not connectRemote, isMainProcess=%s -> %s", Boolean.valueOf(zEquals), ipcChannelChooser$Transport);
            return ipcChannelChooser$Transport;
        }
        AtomicReference atomicReference = d.f13319a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        AtomicReference atomicReference2 = d.f13319a;
        c cVar3 = (c) atomicReference2.get();
        AtomicLong atomicLong = d.f13320b;
        if (cVar3 == null || jCurrentTimeMillis - atomicLong.get() >= 60000) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            ?? r11 = 0;
            r11 = 0;
            r11 = 0;
            String str = null;
            r11 = 0;
            try {
                ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider("com.oplus.framework.network.drs.sdk.track", 0);
                if (providerInfoResolveContentProvider == null) {
                    com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMM_ProviderProbe", "doProbe: PM.resolveContentProvider returned null, authority=%s", null, "com.oplus.framework.network.drs.sdk.track");
                    cVar3 = new c("provider_not_resolved", 0, false, false);
                } else {
                    com.oplus.drs.rom.sdk.comm.log.c.b("DRS_SDK_COMM_ProviderProbe", "doProbe: PM resolved, packageName=%s, processName=%s", providerInfoResolveContentProvider.packageName, providerInfoResolveContentProvider.processName);
                    try {
                        ContentResolver contentResolver = context.getContentResolver();
                        Uri uri = Uri.parse("content://com.oplus.framework.network.drs.sdk.track/support");
                        com.oplus.drs.rom.sdk.comm.log.c.b("DRS_SDK_COMM_ProviderProbe", "doProbe: calling support handshake...", new Object[0]);
                        Bundle bundleCall = contentResolver.call(uri, "support", (String) null, (Bundle) null);
                        if (bundleCall == null) {
                            com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMM_ProviderProbe", "doProbe: call(support) returned null bundle", null, new Object[0]);
                            cVar2 = new c("support_null_bundle", 0, false, false);
                        } else {
                            boolean z10 = bundleCall.getBoolean("support", false);
                            int i9 = bundleCall.getInt(Fields.VERSION_CODE, 0);
                            com.oplus.drs.rom.sdk.comm.log.c.b("DRS_SDK_COMM_ProviderProbe", "doProbe: support bundle: support=%s, versionCode=%s", Boolean.valueOf(z10), Integer.valueOf(i9));
                            if (z10) {
                                if (i9 < 1) {
                                    String strH = androidx.view.e.h(i9, "version_too_low: actual=", ", required=1");
                                    cVar = new c(strH, i9, false, true);
                                    str = strH;
                                } else {
                                    cVar = new c(null, i9, true, false);
                                }
                                cVar3 = cVar;
                                r11 = str;
                            } else {
                                cVar2 = new c("support_false", 0, false, false);
                            }
                        }
                        cVar3 = cVar2;
                    } catch (Throwable th) {
                        com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMM_ProviderProbe", "doProbe: call(support) threw: %s", null, th.getMessage());
                        cVar3 = new c("call_support_exception: " + th.getMessage(), 0, false, false);
                    }
                }
            } catch (Throwable th2) {
                com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMM_ProviderProbe", "doProbe: resolveContentProvider threw: %s", r11, th2.getMessage());
                cVar3 = new c("resolve_provider_exception: " + th2.getMessage(), 0, false, false);
            }
            long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis2;
            atomicReference2.set(cVar3);
            atomicLong.set(jCurrentTimeMillis);
            com.oplus.drs.rom.sdk.comm.log.c.e("DRS_SDK_COMM_ProviderProbe", "probe fresh result=%s, costMs=%s", cVar3, Long.valueOf(jCurrentTimeMillis3));
        } else {
            com.oplus.drs.rom.sdk.comm.log.c.b("DRS_SDK_COMM_ProviderProbe", "probe cache hit, avail=%s, reason=%s, cacheAgeMs=%s", Boolean.valueOf(cVar3.f13317a), cVar3.d, Long.valueOf(jCurrentTimeMillis - atomicLong.get()));
        }
        if (cVar3.f13317a) {
            com.oplus.drs.rom.sdk.comm.log.c.b("DRS_SDK_COMM_IpcChannelChooser", "resolve: probe available (ver=%s) -> PROVIDER_NEW", Integer.valueOf(cVar3.f13318b));
            return IpcChannelChooser$Transport.PROVIDER_NEW;
        }
        com.oplus.drs.rom.sdk.comm.log.c.e("DRS_SDK_COMM_IpcChannelChooser", "resolve: probe unavailable (reason=%s) -> SERVICE_LEGACY", cVar3.d);
        return IpcChannelChooser$Transport.SERVICE_LEGACY;
    }
}
