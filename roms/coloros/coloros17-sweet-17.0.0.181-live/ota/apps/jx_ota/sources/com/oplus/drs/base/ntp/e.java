package com.oplus.drs.base.ntp;

import java.net.DatagramPacket;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f7383a = new byte[48];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile DatagramPacket f7384b = null;

    public final int a(int i9) {
        byte[] bArr = this.f7383a;
        return (bArr[i9 + 3] & 255) | ((bArr[i9] & 255) << 24) | ((bArr[i9 + 1] & 255) << 16) | ((bArr[i9 + 2] & 255) << 8);
    }

    public final TimeStamp b(int i9) {
        byte[] bArr = this.f7383a;
        return new TimeStamp((((long) bArr[i9 + 7]) & 255) | ((((long) bArr[i9]) & 255) << 56) | ((((long) bArr[i9 + 1]) & 255) << 48) | ((((long) bArr[i9 + 2]) & 255) << 40) | ((((long) bArr[i9 + 3]) & 255) << 32) | ((((long) bArr[i9 + 4]) & 255) << 24) | ((((long) bArr[i9 + 5]) & 255) << 16) | ((((long) bArr[i9 + 6]) & 255) << 8));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f7383a, ((e) obj).f7383a);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f7383a);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x007f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:11:0x0081  */
    /* JADX WARN: Code duplicated, block: B:12:0x00b8  */
    /* JADX WARN: Instruction removed from duplicated block: B:11:0x0081, please report this as an issue */
    public final String toString() {
        String string;
        StringBuilder sb2 = new StringBuilder("[version:");
        byte[] bArr = this.f7383a;
        sb2.append(((bArr[0] & 255) >> 3) & 7);
        sb2.append(", mode:");
        sb2.append(bArr[0] & 7);
        sb2.append(", poll:");
        sb2.append((int) bArr[2]);
        sb2.append(", precision:");
        sb2.append((int) bArr[3]);
        sb2.append(", delay:");
        sb2.append(a(4));
        sb2.append(", dispersion(ms):");
        sb2.append(((double) a(8)) / 65.536d);
        sb2.append(", id:");
        int i9 = ((bArr[0] & 255) >> 3) & 7;
        int i10 = bArr[1] & 255;
        if (i9 == 3 || i9 == 4) {
            if (i10 == 0 || i10 == 1) {
                StringBuilder sb3 = new StringBuilder();
                for (int i11 = 0; i11 <= 3; i11++) {
                    char c = (char) bArr[i11 + 12];
                    if (c == 0) {
                        break;
                    }
                    sb3.append(c);
                }
                string = sb3.toString();
            } else if (i9 == 4) {
                string = Integer.toHexString(a(12));
            } else if (i10 >= 2) {
                string = (bArr[12] & 255) + "." + (bArr[13] & 255) + "." + (bArr[14] & 255) + "." + (bArr[15] & 255);
            } else {
                string = Integer.toHexString(a(12));
            }
        } else if (i10 >= 2) {
            string = (bArr[12] & 255) + "." + (bArr[13] & 255) + "." + (bArr[14] & 255) + "." + (bArr[15] & 255);
        } else {
            string = Integer.toHexString(a(12));
        }
        sb2.append(string);
        sb2.append(", xmitTime:");
        return androidx.view.e.p(sb2, b(40).toDateString(), " ]");
    }
}
