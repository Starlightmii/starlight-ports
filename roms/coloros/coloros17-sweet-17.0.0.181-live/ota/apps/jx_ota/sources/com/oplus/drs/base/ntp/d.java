package com.oplus.drs.base.ntp;

import android.os.SystemClock;
import android.util.Pair;
import java.net.DatagramSocket;
import java.net.InetAddress;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile c f7381a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile long f7382b;
    public volatile boolean c;
    public volatile String d;

    public static Long a(d dVar, String str) {
        dVar.getClass();
        a aVar = new a();
        aVar.f7376b = null;
        aVar.c = false;
        aVar.d = a.f7374f;
        aVar.f7377e = 3;
        try {
            aVar.f7375a = 5000;
            Long lValueOf = Long.valueOf(aVar.a(InetAddress.getByName(str)).f7385a.b(40).getTime());
            v8.d.e("NtpHelper", "getNtpNetTime success! time=[" + lValueOf + "]");
            return lValueOf;
        } catch (Exception e3) {
            v8.d.k("NtpHelper", "getNtpNetTime error=[" + v8.c.a(e3) + "]");
            v8.d.g("NtpHelper", "getNtpNetTime error stack", e3);
            return null;
        } finally {
            DatagramSocket datagramSocket = aVar.f7376b;
            if (datagramSocket != null) {
                datagramSocket.close();
            }
            aVar.f7376b = null;
            aVar.c = false;
        }
    }

    public final synchronized Pair b() {
        Pair pair;
        try {
            c cVar = this.f7381a;
            if (cVar != null) {
                if (SystemClock.elapsedRealtime() - cVar.f7380b > 1800000) {
                    c(this.d);
                }
                pair = new Pair(Long.valueOf((SystemClock.elapsedRealtime() - cVar.f7380b) + cVar.f7379a), 1);
            } else {
                pair = new Pair(Long.valueOf(System.currentTimeMillis()), 2);
            }
            c(this.d);
        } catch (Throwable th) {
            throw th;
        }
        return pair;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x004e, code lost:
    
        if (((java.lang.Boolean) r7).booleanValue() == false) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c(java.lang.String r7) {
        /*
            r6 = this;
            if (r7 == 0) goto Le
            java.lang.String r0 = r7.trim()
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Le
            r6.d = r7
        Le:
            com.oplus.drs.base.ChannelMode r7 = q8.a.c
            com.oplus.drs.base.ChannelMode r0 = com.oplus.drs.base.ChannelMode.DRS
            java.lang.String r1 = "NtpHelper"
            if (r7 != r0) goto L30
            boolean r7 = t8.a.a()
            if (r7 != 0) goto L30
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "skip ntp request, reason=drs_gate_not_granted, grantReason="
            r6.<init>(r7)
            java.lang.String r7 = t8.a.f13151b
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            v8.d.e(r1, r6)
            return
        L30:
            com.oplus.drs.base.ChannelMode r7 = q8.a.c
            com.oplus.drs.base.ChannelMode r0 = com.oplus.drs.base.ChannelMode.STANDALONE
            if (r7 == r0) goto L37
            goto L6d
        L37:
            java.lang.Class<com.oplus.drs.rom.sdk.comm.DrsSdkCore> r7 = com.oplus.drs.rom.sdk.comm.DrsSdkCore.class
            java.lang.String r0 = "isEnableNetRequest"
            r2 = 0
            java.lang.reflect.Method r7 = r7.getMethod(r0, r2)     // Catch: java.lang.Throwable -> L51 java.lang.ClassNotFoundException -> L6d
            java.lang.Object r7 = r7.invoke(r2, r2)     // Catch: java.lang.Throwable -> L51 java.lang.ClassNotFoundException -> L6d
            boolean r0 = r7 instanceof java.lang.Boolean     // Catch: java.lang.Throwable -> L51 java.lang.ClassNotFoundException -> L6d
            if (r0 == 0) goto L6d
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch: java.lang.Throwable -> L51 java.lang.ClassNotFoundException -> L6d
            boolean r7 = r7.booleanValue()     // Catch: java.lang.Throwable -> L51 java.lang.ClassNotFoundException -> L6d
            if (r7 == 0) goto L67
            goto L6d
        L51:
            r6 = move-exception
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r0 = "isNetworkRequestAllowed reflection failed: "
            r7.<init>(r0)
            java.lang.String r6 = r6.getMessage()
            r7.append(r6)
            java.lang.String r6 = r7.toString()
            v8.d.k(r1, r6)
        L67:
            java.lang.String r6 = "skip ntp request, reason=standalone_enableNetRequest_false_or_reflection_failed"
            v8.d.e(r1, r6)
            return
        L6d:
            boolean r7 = v8.i.e()
            if (r7 != 0) goto L79
            java.lang.String r6 = "error=[No network connected!]"
            v8.d.e(r1, r6)
            return
        L79:
            long r2 = android.os.SystemClock.elapsedRealtime()
            long r4 = r6.f7382b
            long r2 = r2 - r4
            r4 = 120000(0x1d4c0, double:5.9288E-319)
            int r7 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r7 < 0) goto L9b
            boolean r7 = r6.c
            if (r7 == 0) goto L8c
            goto L9b
        L8c:
            java.util.concurrent.ExecutorService r7 = r8.e.f()
            a2.k r0 = new a2.k
            r1 = 17
            r0.<init>(r6, r1)
            r7.submit(r0)
            return
        L9b:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r0 = "not allow request, 2 minutes interval or already has a ntpTask running["
            r7.<init>(r0)
            boolean r6 = r6.c
            r7.append(r6)
            java.lang.String r6 = "]"
            r7.append(r6)
            java.lang.String r6 = r7.toString()
            v8.d.e(r1, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.drs.base.ntp.d.c(java.lang.String):void");
    }
}
