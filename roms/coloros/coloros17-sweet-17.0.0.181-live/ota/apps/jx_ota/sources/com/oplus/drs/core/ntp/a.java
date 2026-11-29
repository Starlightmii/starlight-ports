package com.oplus.drs.core.ntp;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final k9.a f7494f = new k9.a(10);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f7495a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public DatagramSocket f7496b;
    public boolean c;
    public k9.a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f7497e;

    public final e a(InetAddress inetAddress) throws IOException {
        DatagramPacket datagramPacket;
        if (!this.c) {
            this.d.getClass();
            DatagramSocket datagramSocket = new DatagramSocket();
            this.f7496b = datagramSocket;
            datagramSocket.setSoTimeout(this.f7495a);
            this.c = true;
        }
        byte[] bArr = new byte[48];
        byte b4 = (byte) ((bArr[0] & 248) | 3);
        bArr[0] = b4;
        bArr[0] = (byte) ((b4 & 199) | ((this.f7497e & 7) << 3));
        DatagramPacket datagramPacket2 = new DatagramPacket(bArr, 48);
        datagramPacket2.setPort(123);
        datagramPacket2.setAddress(inetAddress);
        datagramPacket2.setPort(123);
        d dVar = new d();
        synchronized (dVar) {
            try {
                if (dVar.f7502b == null) {
                    byte[] bArr2 = dVar.f7501a;
                    dVar.f7502b = new DatagramPacket(bArr2, bArr2.length);
                    dVar.f7502b.setPort(123);
                }
                datagramPacket = dVar.f7502b;
            } catch (Throwable th) {
                throw th;
            }
        }
        TimeStamp currentTime = TimeStamp.getCurrentTime();
        long jNtpValue = currentTime != null ? currentTime.ntpValue() : 0L;
        for (int i9 = 7; i9 >= 0; i9--) {
            bArr[40 + i9] = (byte) (255 & jNtpValue);
            jNtpValue >>>= 8;
        }
        this.f7496b.send(datagramPacket2);
        this.f7496b.receive(datagramPacket);
        return new e(dVar, System.currentTimeMillis());
    }
}
