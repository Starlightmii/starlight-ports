package com.google.android.gms.internal.amapi;

import androidx.view.e;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
final class zzaqh extends zzaqg {
    private final byte[] zzb;

    public zzaqh(byte[] bArr) {
        super(null);
        bArr.getClass();
        this.zzb = bArr;
    }

    @Override // com.google.android.gms.internal.amapi.zzaqj
    public final byte zza(int i9) {
        return this.zzb[i9];
    }

    @Override // com.google.android.gms.internal.amapi.zzaqj
    public final int zzc(int i9, int i10, int i11) {
        return zzaru.zzb(i9, this.zzb, 0, i11);
    }

    @Override // com.google.android.gms.internal.amapi.zzaqj
    public final int zzd() {
        return this.zzb.length;
    }

    @Override // com.google.android.gms.internal.amapi.zzaqj
    public final zzaqj zze(int i9, int i10) {
        byte[] bArr = this.zzb;
        int iZzk = zzaqj.zzk(0, i10, bArr.length);
        return iZzk == 0 ? zzaqj.zza : new zzaqd(bArr, 0, iZzk);
    }

    @Override // com.google.android.gms.internal.amapi.zzaqj
    public final zzaqo zzf() {
        byte[] bArr = this.zzb;
        return zzaqo.zzM(bArr, 0, bArr.length, true);
    }

    @Override // com.google.android.gms.internal.amapi.zzaqj
    public final void zzg(byte[] bArr, int i9, int i10, int i11) {
        System.arraycopy(this.zzb, 0, bArr, 0, i11);
    }

    @Override // com.google.android.gms.internal.amapi.zzaqj
    public final void zzh(zzaqa zzaqaVar) throws IOException {
        byte[] bArr = this.zzb;
        ((zzaqq) zzaqaVar).zzc(bArr, 0, bArr.length);
    }

    @Override // com.google.android.gms.internal.amapi.zzaqj
    public final boolean zzi(zzaqj zzaqjVar) {
        boolean z10 = zzaqjVar instanceof zzaqh;
        if (z10) {
            return Arrays.equals(this.zzb, ((zzaqh) zzaqjVar).zzb);
        }
        boolean z11 = zzaqjVar instanceof zzaqd;
        if (!z11) {
            return zzaqjVar.zzi(this);
        }
        byte[] bArr = this.zzb;
        int iZzd = zzaqjVar.zzd();
        int length = bArr.length;
        if (length > iZzd) {
            throw new IllegalArgumentException("Length too large: " + length + length);
        }
        if (length > zzaqjVar.zzd()) {
            throw new IllegalArgumentException(e.g(length, "Ran off end of other: 0, ", zzaqjVar.zzd(), ", "));
        }
        if (z10) {
            return zzaqj.zzo(bArr, 0, ((zzaqh) zzaqjVar).zzb, 0, length);
        }
        if (!z11) {
            return zzaqjVar.zze(0, length).equals(zze(0, length));
        }
        zzaqd zzaqdVar = (zzaqd) zzaqjVar;
        return zzaqj.zzo(bArr, 0, zzaqdVar.zzb, zzaqdVar.zzc, length);
    }
}
