package com.oplus.drs.rom.sdk.comm.strategy;

import a8.e;
import android.content.Context;
import com.oplus.drs.core.model.TrackType;
import com.oplus.drs.rom.sdk.comm.d;
import com.oplus.drs.rom.sdk.comm.log.c;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import w8.b;
import ya.a;

/* JADX INFO: loaded from: classes.dex */
public final class IpcFailoverManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicInteger f7721a = new AtomicInteger(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AtomicInteger f7722b = new AtomicInteger(0);

    public static void a(Context context, TrackType trackType, String str) {
        if (trackType == null) {
            return;
        }
        TrackType trackType2 = TrackType.DCS;
        AtomicInteger atomicInteger = f7721a;
        AtomicInteger atomicInteger2 = f7722b;
        int iIncrementAndGet = trackType == trackType2 ? atomicInteger2.incrementAndGet() : atomicInteger.incrementAndGet();
        c.g("IpcFailoverManager", "IPC failed, trackType=%s, consecutiveFails=%s, reason=%s", null, trackType, Integer.valueOf(iIncrementAndGet), str);
        if (iIncrementAndGet < 3) {
            return;
        }
        if (trackType == trackType2) {
            atomicInteger2.set(0);
            b bVarA = d.a(context);
            if (bVarA != null) {
                long jCurrentTimeMillis = System.currentTimeMillis() + 86400000;
                bVarA.e("ipc_force_dcs_old_until_ms", jCurrentTimeMillis);
                c.c("DRS_SDK_COMMON_DrsChannelManager", "forceDcsOldChannelForOneDay until=%s", null, Long.valueOf(jCurrentTimeMillis));
                d.f7699b.clear();
            }
            c.c("IpcFailoverManager", "Failover triggered for DCS (force old channel for 1 day)", null, new Object[0]);
            return;
        }
        atomicInteger.set(0);
        b bVarA2 = d.a(context);
        if (bVarA2 != null) {
            long jCurrentTimeMillis2 = System.currentTimeMillis() + 86400000;
            bVarA2.e("ipc_force_standalone_until_ms", jCurrentTimeMillis2);
            c.c("DRS_SDK_COMMON_DrsChannelManager", "forceStandaloneForOneDay until=%s", null, Long.valueOf(jCurrentTimeMillis2));
            d.f7699b.clear();
        }
        try {
            ScheduledExecutorService scheduledExecutorService = sa.d.f13051g;
            sa.c.f13050a.c(e.u(context), trackType);
        } catch (Throwable th) {
            c.c("IpcFailoverManager", "initOrReinit IPCClient failed during OBUS failover", th, new Object[0]);
        }
        c.c("IpcFailoverManager", "Failover triggered for OBUS (force standalone for 1 day)", null, new Object[0]);
    }

    public static void b(TrackType trackType) {
        if (trackType == null) {
            return;
        }
        if (a.f13660a[trackType.ordinal()] != 1) {
            f7721a.set(0);
        } else {
            f7722b.set(0);
        }
    }

    public static boolean isForceStandaloneActive(Context context, TrackType trackType) {
        if (trackType != TrackType.OBUS) {
            return false;
        }
        return d.g();
    }
}
