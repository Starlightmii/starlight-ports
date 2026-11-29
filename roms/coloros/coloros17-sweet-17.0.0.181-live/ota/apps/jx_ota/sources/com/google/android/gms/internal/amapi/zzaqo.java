package com.google.android.gms.internal.amapi;

import com.allawn.cryptography.util.cbor.CborTagType;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public abstract class zzaqo {
    private static volatile int zzf = 100;
    int zza;
    int zzb;
    final int zzc = zzf;
    int zzd = CborTagType.MAX_VALUE;
    Object zze;

    private zzaqo() {
    }

    public static int zzH(int i9) {
        return (i9 >>> 1) ^ (-(i9 & 1));
    }

    public static long zzJ(long j2) {
        return (j2 >>> 1) ^ (-(1 & j2));
    }

    public static zzaqo zzK(InputStream inputStream, int i9) {
        return new zzaqm(inputStream, 4096, null);
    }

    public static zzaqo zzL(byte[] bArr, int i9, int i10) {
        return zzM(bArr, 0, i10, false);
    }

    public static zzaqo zzM(byte[] bArr, int i9, int i10, boolean z10) {
        zzaql zzaqlVar = new zzaql(bArr, i9, i10, z10, null);
        try {
            zzaqlVar.zze(i10);
            return zzaqlVar;
        } catch (zzasa e3) {
            throw new IllegalArgumentException(e3);
        }
    }

    public abstract String zzA() throws IOException;

    public abstract void zzB(int i9) throws zzasa;

    public abstract void zzC(int i9);

    public abstract boolean zzE() throws IOException;

    public abstract boolean zzF() throws IOException;

    public abstract boolean zzG(int i9) throws IOException;

    public final int zzI(int i9) {
        int i10 = this.zzd;
        this.zzd = CborTagType.MAX_VALUE;
        return i10;
    }

    public final void zzN() throws zzasa {
        if (this.zza + this.zzb >= this.zzc) {
            throw new zzasa("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
    }

    public final void zzO() throws zzasa {
        if (this.zzb == 0) {
            zzB(0);
        }
    }

    public final void zzP() throws IOException {
        boolean zZzG;
        do {
            int iZzo = zzo();
            if (iZzo == 0) {
                return;
            }
            zzN();
            this.zzb++;
            zZzG = zzG(iZzo);
            this.zzb--;
        } while (zZzG);
    }

    public abstract double zzb() throws IOException;

    public abstract float zzc() throws IOException;

    public abstract int zzd();

    public abstract int zze(int i9) throws zzasa;

    public abstract int zzf() throws IOException;

    public abstract int zzg() throws IOException;

    public abstract int zzh() throws IOException;

    public abstract int zzm() throws IOException;

    public abstract int zzn() throws IOException;

    public abstract int zzo() throws IOException;

    public abstract int zzp() throws IOException;

    public abstract long zzq() throws IOException;

    public abstract long zzr() throws IOException;

    public abstract long zzv() throws IOException;

    public abstract long zzw() throws IOException;

    public abstract long zzx() throws IOException;

    public abstract zzaqj zzy() throws IOException;

    public abstract String zzz() throws IOException;

    public /* synthetic */ zzaqo(zzaqn zzaqnVar) {
    }
}
