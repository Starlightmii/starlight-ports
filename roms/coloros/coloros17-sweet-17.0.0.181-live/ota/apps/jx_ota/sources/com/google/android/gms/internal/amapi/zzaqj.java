package com.google.android.gms.internal.amapi;

import androidx.view.e;
import java.io.IOException;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class zzaqj implements Iterable, Serializable {
    public static final zzaqj zza = new zzaqh(zzaru.zza);
    private int zzb = 0;

    static {
        int i9 = zzapw.zza;
    }

    public static int zzk(int i9, int i10, int i11) {
        int i12 = i10 - i9;
        if ((i9 | i10 | i12 | (i11 - i10)) >= 0) {
            return i12;
        }
        if (i9 < 0) {
            throw new IndexOutOfBoundsException(e.h(i9, "Beginning index: ", " < 0"));
        }
        if (i10 < i9) {
            throw new IndexOutOfBoundsException(e.g(i9, "Beginning index larger than ending index: ", i10, ", "));
        }
        throw new IndexOutOfBoundsException(e.g(i10, "End index: ", i11, " >= "));
    }

    public static zzaqj zzl(byte[] bArr, int i9, int i10) {
        try {
            return zzm(bArr, i9, i10, false);
        } catch (zzasa e3) {
            throw new AssertionError("Expected no InvalidProtocolBufferException as data UTF8 validity is not checked.", e3);
        }
    }

    public static zzaqj zzm(byte[] bArr, int i9, int i10, boolean z10) throws zzasa {
        if (i10 == 0) {
            return zza;
        }
        zzk(i9, i9 + i10, bArr.length);
        byte[] bArr2 = new byte[i10];
        System.arraycopy(bArr, i9, bArr2, 0, i10);
        return new zzaqh(bArr2);
    }

    public static zzaqj zzn(byte[] bArr, boolean z10) throws zzasa {
        return bArr.length == 0 ? zza : new zzaqh(bArr);
    }

    public static /* bridge */ /* synthetic */ boolean zzo(byte[] bArr, int i9, byte[] bArr2, int i10, int i11) {
        int i12 = i9 + i11;
        zzk(i9, i12, bArr.length);
        zzk(i10, i11 + i10, bArr2.length);
        while (i9 < i12) {
            if (bArr[i9] != bArr2[i10]) {
                return false;
            }
            i9++;
            i10++;
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzaqj)) {
            return false;
        }
        zzaqj zzaqjVar = (zzaqj) obj;
        int iZzd = zzd();
        if (iZzd != zzaqjVar.zzd()) {
            return false;
        }
        if (iZzd == 0) {
            return true;
        }
        int i9 = this.zzb;
        int i10 = zzaqjVar.zzb;
        if (i9 == 0 || i10 == 0 || i9 == i10) {
            return zzi(zzaqjVar);
        }
        return false;
    }

    public final int hashCode() {
        int iZzc = this.zzb;
        if (iZzc == 0) {
            int iZzd = zzd();
            iZzc = zzc(iZzd, 0, iZzd);
            if (iZzc == 0) {
                iZzc = 1;
            }
            this.zzb = iZzc;
        }
        return iZzc;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new zzaqb(this);
    }

    public final String toString() {
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int iZzd = zzd();
        String strZza = zzd() <= 50 ? zzatn.zza(zzp()) : zzatn.zza(zze(0, 47).zzp()).concat("...");
        StringBuilder sb2 = new StringBuilder("<ByteString@");
        sb2.append(hexString);
        sb2.append(" size=");
        sb2.append(iZzd);
        sb2.append(" contents=\"");
        return e.p(sb2, strZza, "\">");
    }

    public abstract byte zza(int i9);

    public abstract int zzc(int i9, int i10, int i11);

    public abstract int zzd();

    public abstract zzaqj zze(int i9, int i10);

    public abstract zzaqo zzf();

    public abstract void zzg(byte[] bArr, int i9, int i10, int i11);

    public abstract void zzh(zzaqa zzaqaVar) throws IOException;

    public abstract boolean zzi(zzaqj zzaqjVar);

    public final byte[] zzp() {
        int iZzd = zzd();
        if (iZzd == 0) {
            return zzaru.zza;
        }
        byte[] bArr = new byte[iZzd];
        zzg(bArr, 0, 0, iZzd);
        return bArr;
    }
}
