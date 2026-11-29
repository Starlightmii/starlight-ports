package com.google.android.gms.internal.amapi;

import androidx.view.e;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
final class zzaqd extends zzaqg {
    private final byte[] zzb;
    private final int zzc;
    private final int zzd;

    public zzaqd(byte[] bArr, int i9, int i10) {
        super(null);
        zzaqj.zzk(i9, i9 + i10, bArr.length);
        this.zzb = bArr;
        this.zzc = i9;
        this.zzd = i10;
    }

    @Override // com.google.android.gms.internal.amapi.zzaqj
    public final byte zza(int i9) {
        return this.zzb[this.zzc + i9];
    }

    @Override // com.google.android.gms.internal.amapi.zzaqj
    public final int zzc(int i9, int i10, int i11) {
        return zzaru.zzb(i9, this.zzb, this.zzc, i11);
    }

    @Override // com.google.android.gms.internal.amapi.zzaqj
    public final int zzd() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.amapi.zzaqj
    public final zzaqj zze(int i9, int i10) {
        int iZzk = zzaqj.zzk(i9, i10, this.zzd);
        return iZzk == 0 ? zzaqj.zza : new zzaqd(this.zzb, this.zzc + i9, iZzk);
    }

    @Override // com.google.android.gms.internal.amapi.zzaqj
    public final zzaqo zzf() {
        return zzaqo.zzM(this.zzb, this.zzc, this.zzd, true);
    }

    @Override // com.google.android.gms.internal.amapi.zzaqj
    public final void zzg(byte[] bArr, int i9, int i10, int i11) {
        System.arraycopy(this.zzb, this.zzc, bArr, 0, i11);
    }

    @Override // com.google.android.gms.internal.amapi.zzaqj
    public final void zzh(zzaqa zzaqaVar) throws IOException {
        ((zzaqq) zzaqaVar).zzc(this.zzb, this.zzc, this.zzd);
    }

    @Override // com.google.android.gms.internal.amapi.zzaqj
    public final boolean zzi(zzaqj zzaqjVar) {
        boolean z10 = zzaqjVar instanceof zzaqh;
        if (!z10 && !(zzaqjVar instanceof zzaqd)) {
            return zzaqjVar.zzi(this);
        }
        int i9 = this.zzd;
        if (i9 > zzaqjVar.zzd()) {
            throw new IllegalArgumentException("Length too large: " + i9 + i9);
        }
        if (i9 > zzaqjVar.zzd()) {
            throw new IllegalArgumentException(e.g(i9, "Ran off end of other: 0, ", zzaqjVar.zzd(), ", "));
        }
        if (z10) {
            return zzaqj.zzo(this.zzb, this.zzc, ((zzaqh) zzaqjVar).zzb, 0, i9);
        }
        if (zzaqjVar instanceof zzaqd) {
            zzaqd zzaqdVar = (zzaqd) zzaqjVar;
            return zzaqj.zzo(this.zzb, this.zzc, zzaqdVar.zzb, zzaqdVar.zzc, i9);
        }
        zzaqj zzaqjVarZze = zzaqjVar.zze(0, i9);
        int i10 = this.zzc;
        return zzaqjVarZze.equals(zze(i10, i9 + i10));
    }
}
