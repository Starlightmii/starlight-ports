package com.oplus.drs.base.ntp;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final k9.a f7374f = new k9.a(9);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f7375a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public DatagramSocket f7376b;
    public boolean c;
    public k9.a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f7377e;

    public final f a(InetAddress inetAddress) throws IOException {
        DatagramPacket datagramPacket;
        if (!this.c) {
            this.d.getClass();
            DatagramSocket datagramSocket = new DatagramSocket();
            this.f7376b = datagramSocket;
            datagramSocket.setSoTimeout(this.f7375a);
            this.c = true;
        }
        byte[] bArr = new byte[48];
        byte b4 = (byte) ((bArr[0] & 248) | 3);
        bArr[0] = b4;
        bArr[0] = (byte) ((b4 & 199) | ((this.f7377e & 7) << 3));
        DatagramPacket datagramPacket2 = new DatagramPacket(bArr, 48);
        datagramPacket2.setPort(123);
        datagramPacket2.setAddress(inetAddress);
        datagramPacket2.setPort(123);
        e eVar = new e();
        synchronized (eVar) {
            try {
                if (eVar.f7384b == null) {
                    byte[] bArr2 = eVar.f7383a;
                    eVar.f7384b = new DatagramPacket(bArr2, bArr2.length);
                    eVar.f7384b.setPort(123);
                }
                datagramPacket = eVar.f7384b;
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
        this.f7376b.send(datagramPacket2);
        this.f7376b.receive(datagramPacket);
        return new f(eVar, System.currentTimeMillis());
    }
}
