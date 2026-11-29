package com.google.android.gms.internal.amapi;

import com.coui.appcompat.poplist.d;
import com.google.common.base.y;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
abstract class zzbks implements zzbhy {
    public final String toString() {
        d dVarE = y.E(this);
        dVarE.b(zzo(), "delegate");
        return dVarE.toString();
    }

    @Override // com.google.android.gms.internal.amapi.zzbhy
    public final void zza(zzbli zzbliVar) {
        zzo().zza(zzbliVar);
    }

    @Override // com.google.android.gms.internal.amapi.zzbhy
    public final void zzb(zzbcf zzbcfVar) {
        zzo().zzb(zzbcfVar);
    }

    @Override // com.google.android.gms.internal.amapi.zzbtc
    public final void zzc() {
        zzo().zzc();
    }

    @Override // com.google.android.gms.internal.amapi.zzbhy
    public final void zzd() {
        zzo().zzd();
    }

    @Override // com.google.android.gms.internal.amapi.zzbtc
    public final void zze() {
        zzo().zze();
    }

    @Override // com.google.android.gms.internal.amapi.zzbtc
    public final void zzf(int i9) {
        zzo().zzf(i9);
    }

    @Override // com.google.android.gms.internal.amapi.zzbtc
    public final void zzg(zzawe zzaweVar) {
        zzo().zzg(zzaweVar);
    }

    @Override // com.google.android.gms.internal.amapi.zzbhy
    public final void zzh(zzawz zzawzVar) {
        zzo().zzh(zzawzVar);
    }

    @Override // com.google.android.gms.internal.amapi.zzbhy
    public final void zzi(zzaxc zzaxcVar) {
        zzo().zzi(zzaxcVar);
    }

    @Override // com.google.android.gms.internal.amapi.zzbhy
    public final void zzj(int i9) {
        zzo().zzj(i9);
    }

    @Override // com.google.android.gms.internal.amapi.zzbhy
    public final void zzk(int i9) {
        zzo().zzk(i9);
    }

    @Override // com.google.android.gms.internal.amapi.zzbhy
    public void zzl(zzbia zzbiaVar) {
        throw null;
    }

    @Override // com.google.android.gms.internal.amapi.zzbtc
    public final void zzm(InputStream inputStream) {
        zzo().zzm(inputStream);
    }

    @Override // com.google.android.gms.internal.amapi.zzbtc
    public final boolean zzn() {
        return zzo().zzn();
    }

    public abstract zzbhy zzo();
}
