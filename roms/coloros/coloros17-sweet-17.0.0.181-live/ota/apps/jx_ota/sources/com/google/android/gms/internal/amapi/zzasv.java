package com.google.android.gms.internal.amapi;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class zzasv implements zzate {
    private final zzasr zza;
    private final zzats zzb;
    private final boolean zzc;
    private final zzaqz zzd;

    private zzasv(zzats zzatsVar, zzaqz zzaqzVar, zzasr zzasrVar) {
        this.zzb = zzatsVar;
        this.zzc = zzasrVar instanceof zzarj;
        this.zzd = zzaqzVar;
        this.zza = zzasrVar;
    }

    public static zzasv zzc(zzats zzatsVar, zzaqz zzaqzVar, zzasr zzasrVar) {
        return new zzasv(zzatsVar, zzaqzVar, zzasrVar);
    }

    @Override // com.google.android.gms.internal.amapi.zzate
    public final int zza(Object obj) {
        int iZzb = ((zzarm) obj).zzc.zzb();
        return this.zzc ? iZzb + ((zzarj) obj).zzb.zzd() : iZzb;
    }

    @Override // com.google.android.gms.internal.amapi.zzate
    public final int zzb(Object obj) {
        int iHashCode = ((zzarm) obj).zzc.hashCode();
        return this.zzc ? (iHashCode * 53) + ((zzarj) obj).zzb.zza.hashCode() : iHashCode;
    }

    @Override // com.google.android.gms.internal.amapi.zzate
    public final Object zze() {
        zzasr zzasrVar = this.zza;
        return zzasrVar instanceof zzarm ? ((zzarm) zzasrVar).zzav() : zzasrVar.zzaL().zzC();
    }

    @Override // com.google.android.gms.internal.amapi.zzate
    public final void zzf(Object obj) {
        this.zzb.zzi(obj);
        this.zzd.zza(obj);
    }

    @Override // com.google.android.gms.internal.amapi.zzate
    public final void zzg(Object obj, Object obj2) {
        zzatf.zzq(this.zzb, obj, obj2);
        if (this.zzc) {
            zzatf.zzp(this.zzd, obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzate
    public final void zzh(Object obj, zzatd zzatdVar, zzaqy zzaqyVar) throws IOException {
        this.zzb.zza(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.amapi.zzate
    public final void zzi(Object obj, byte[] bArr, int i9, int i10, zzapx zzapxVar) throws IOException {
        zzarm zzarmVar = (zzarm) obj;
        if (zzarmVar.zzc == zzatt.zzc()) {
            zzarmVar.zzc = zzatt.zzf();
        }
        throw null;
    }

    @Override // com.google.android.gms.internal.amapi.zzate
    public final void zzj(Object obj, zzauh zzauhVar) throws IOException {
        Iterator itZzf = ((zzarj) obj).zzb.zzf();
        while (itZzf.hasNext()) {
            Map.Entry entry = (Map.Entry) itZzf.next();
            zzarc zzarcVar = (zzarc) entry.getKey();
            if (zzarcVar.zzc() != zzaug.MESSAGE || zzarcVar.zze() || zzarcVar.zzd()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            if (entry instanceof zzarv) {
                zzauhVar.zzx(zzarcVar.zza(), ((zzarv) entry).zza().zzb());
            } else {
                zzauhVar.zzx(zzarcVar.zza(), entry.getValue());
            }
        }
        ((zzarm) obj).zzc.zzk(zzauhVar);
    }

    @Override // com.google.android.gms.internal.amapi.zzate
    public final boolean zzk(Object obj, Object obj2) {
        if (!((zzarm) obj).zzc.equals(((zzarm) obj2).zzc)) {
            return false;
        }
        if (this.zzc) {
            return ((zzarj) obj).zzb.equals(((zzarj) obj2).zzb);
        }
        return true;
    }

    @Override // com.google.android.gms.internal.amapi.zzate
    public final boolean zzl(Object obj) {
        return ((zzarj) obj).zzb.zzj();
    }
}
