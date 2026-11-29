package com.google.android.gms.internal.amapi;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public abstract class zzaqt extends zzaqa {
    public static final /* synthetic */ int zzb = 0;
    private static final boolean zzc = zzatz.zzx();
    Object zza;

    private zzaqt() {
        throw null;
    }

    public static zzaqt zzA(byte[] bArr, int i9, int i10) {
        return new zzaqq(bArr, i9, i10);
    }

    public static int zzx(zzasr zzasrVar) {
        int iZzar = zzasrVar.zzar();
        return zzy(iZzar) + iZzar;
    }

    public static int zzy(int i9) {
        return (352 - (Integer.numberOfLeadingZeros(i9) * 9)) >>> 6;
    }

    public static int zzz(long j2) {
        return (640 - (Long.numberOfLeadingZeros(j2) * 9)) >>> 6;
    }

    public final void zzB() {
        if (zza() > 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
        if (zza() < 0) {
            throw new IllegalStateException("Wrote more data than expected.");
        }
    }

    public abstract int zza();

    public abstract void zzb(byte b4) throws IOException;

    public abstract void zzd(int i9, boolean z10) throws IOException;

    public abstract void zze(byte[] bArr, int i9, int i10) throws IOException;

    public abstract void zzf(int i9, zzaqj zzaqjVar) throws IOException;

    public abstract void zzg(zzaqj zzaqjVar) throws IOException;

    public abstract void zzh(int i9, int i10) throws IOException;

    public abstract void zzi(int i9) throws IOException;

    public abstract void zzj(int i9, long j2) throws IOException;

    public abstract void zzk(long j2) throws IOException;

    public abstract void zzl(int i9, int i10) throws IOException;

    public abstract void zzm(int i9) throws IOException;

    public abstract void zzn(zzasr zzasrVar) throws IOException;

    public abstract void zzo(int i9, zzasr zzasrVar) throws IOException;

    public abstract void zzp(int i9, zzaqj zzaqjVar) throws IOException;

    public abstract void zzq(int i9, String str) throws IOException;

    public abstract void zzr(String str) throws IOException;

    public abstract void zzs(int i9, int i10) throws IOException;

    public abstract void zzt(int i9, int i10) throws IOException;

    public abstract void zzu(int i9) throws IOException;

    public abstract void zzv(int i9, long j2) throws IOException;

    public abstract void zzw(long j2) throws IOException;

    public /* synthetic */ zzaqt(zzaqs zzaqsVar) {
    }
}
