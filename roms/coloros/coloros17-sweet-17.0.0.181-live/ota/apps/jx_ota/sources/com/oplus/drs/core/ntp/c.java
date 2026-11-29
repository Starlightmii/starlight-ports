package com.oplus.drs.core.ntp;

import a2.k;
import android.os.SystemClock;
import android.util.Pair;
import com.oplus.drs.base.ChannelMode;
import java.net.DatagramSocket;
import java.net.InetAddress;
import v8.i;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile com.oplus.drs.base.ntp.c f7499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile long f7500b;
    public volatile boolean c;
    public volatile String d;

    public static Long a(c cVar, String str) {
        cVar.getClass();
        a aVar = new a();
        aVar.f7496b = null;
        aVar.c = false;
        aVar.d = a.f7494f;
        aVar.f7497e = 3;
        try {
            aVar.f7495a = 5000;
            Long lValueOf = Long.valueOf(aVar.a(InetAddress.getByName(str)).f7503a.b(40).getTime());
            v8.d.e("NtpHelper", "getNtpNetTime success! time=[" + lValueOf + "]");
            return lValueOf;
        } catch (Exception e3) {
            v8.d.k("NtpHelper", "getNtpNetTime error=[" + v8.c.a(e3) + "]");
            v8.d.g("NtpHelper", "getNtpNetTime error stack", e3);
            return null;
        } finally {
            DatagramSocket datagramSocket = aVar.f7496b;
            if (datagramSocket != null) {
                datagramSocket.close();
            }
            aVar.f7496b = null;
            aVar.c = false;
        }
    }

    public final synchronized Pair b() {
        Pair pair;
        try {
            com.oplus.drs.base.ntp.c cVar = this.f7499a;
            if (cVar != null) {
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

    public final void c(String str) {
        if (str != null && !str.trim().isEmpty()) {
            this.d = str;
        }
        if (q8.a.c == ChannelMode.DRS && !t8.a.a()) {
            v8.d.e("NtpHelper", "skip ntp request, net gate not granted");
            return;
        }
        if (!i.e()) {
            v8.d.e("NtpHelper", "error=[No network connected!]");
            return;
        }
        if (SystemClock.elapsedRealtime() - this.f7500b >= 120000 && !this.c) {
            r8.e.f().submit(new k(this, 21));
            return;
        }
        v8.d.e("NtpHelper", "not allow request, 2 minutes interval or already has a ntpTask running[" + this.c + "]");
    }
}
