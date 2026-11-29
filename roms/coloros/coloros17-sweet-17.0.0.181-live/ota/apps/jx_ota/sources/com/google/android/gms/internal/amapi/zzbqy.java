package com.google.android.gms.internal.amapi;

import com.google.common.base.y;
import dc.a;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
final class zzbqy implements zzbia {
    final zzbqz zza;
    final /* synthetic */ zzbrb zzb;

    public zzbqy(zzbrb zzbrbVar, zzbqz zzbqzVar) {
        Objects.requireNonNull(zzbrbVar);
        this.zzb = zzbrbVar;
        this.zza = zzbqzVar;
    }

    @Nullable
    private static final Integer zza(zzazu zzazuVar) {
        String str = (String) zzazuVar.zzb(zzbrb.zzf);
        if (str == null) {
            return null;
        }
        try {
            return Integer.valueOf(str);
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    /* JADX WARN: Code duplicated, block: B:91:0x01d9  */
    @Override // com.google.android.gms.internal.amapi.zzbia
    public final void zzd(zzbcf zzbcfVar, zzbhz zzbhzVar, zzazu zzazuVar) {
        boolean z10;
        zzbql zzbqlVar;
        zzbrb zzbrbVar = this.zzb;
        synchronized (zzbrbVar.zzn) {
            try {
                zzbqq zzbqqVar = zzbrbVar.zzt;
                zzbqz zzbqzVar = this.zza;
                zzbqzVar.zzb = true;
                Collection collection = zzbqqVar.zzc;
                if (collection.contains(zzbqzVar)) {
                    ArrayList arrayList = new ArrayList(collection);
                    arrayList.remove(zzbqzVar);
                    zzbqqVar = new zzbqq(zzbqqVar.zzb, Collections.unmodifiableCollection(arrayList), zzbqqVar.zzd, zzbqqVar.zzf, zzbqqVar.zzg, zzbqqVar.zza, zzbqqVar.zzh, zzbqqVar.zze);
                }
                zzbrbVar.zzt = zzbqqVar;
                zzbrbVar.zzs.zza(zzbcfVar.zzb());
            } catch (Throwable th) {
                throw th;
            }
        }
        zzbrb zzbrbVar2 = this.zzb;
        if (zzbrbVar2.zzw.decrementAndGet() == Integer.MIN_VALUE) {
            zzbco zzbcoVar = (zzbco) zzbrbVar2.zzh;
            zzbcoVar.zzc(new zzbqu(this));
            zzbcoVar.zzb();
            return;
        }
        zzbqz zzbqzVar2 = this.zza;
        if (zzbqzVar2.zzc) {
            zzbrb.zzV(zzbrbVar2, zzbqzVar2);
            if (zzbrbVar2.zzt.zzf == zzbqzVar2) {
                zzbrbVar2.zzaj(zzbcfVar, zzbhzVar, zzazuVar);
                return;
            }
            return;
        }
        zzbhz zzbhzVar2 = zzbhz.MISCARRIED;
        if (zzbhzVar == zzbhzVar2 && zzbrbVar2.zzv.incrementAndGet() > 1000) {
            zzbrb.zzV(zzbrbVar2, zzbqzVar2);
            if (zzbrbVar2.zzt.zzf == zzbqzVar2) {
                zzbcb zzbcbVar = zzbcb.INTERNAL;
                Charset charset = zzblf.zza;
                zzbrbVar2.zzaj(zzbcbVar.zzb().zzh("Too many transparent retries. Might be a bug in gRPC: ".concat(String.valueOf(zzbcfVar.zzj() == null ? zzbcfVar.zzb().toString() : a.e(String.valueOf(zzbcfVar.zzb()), ": ", zzbcfVar.zzj())))).zzg(zzbcfVar.zzk()), zzbhzVar, zzazuVar);
                return;
            }
            return;
        }
        if (zzbrbVar2.zzt.zzf == null) {
            if (zzbhzVar == zzbhzVar2 || (zzbhzVar == zzbhz.REFUSED && zzbrbVar2.zzu.compareAndSet(false, true))) {
                zzbrb zzbrbVar3 = this.zzb;
                zzbqz zzbqzVar3 = this.zza;
                zzbqz zzbqzVarZzae = zzbrbVar3.zzae(zzbqzVar3.zzd, true, false);
                if (zzbqzVarZzae != null) {
                    if (zzbrbVar3.zzm) {
                        synchronized (zzbrbVar3.zzn) {
                            zzbqq zzbqqVar2 = zzbrbVar3.zzt;
                            ArrayList arrayList2 = new ArrayList(zzbqqVar2.zzd);
                            arrayList2.remove(zzbqzVar3);
                            arrayList2.add(zzbqzVarZzae);
                            zzbrbVar3.zzt = new zzbqq(zzbqqVar2.zzb, zzbqqVar2.zzc, Collections.unmodifiableCollection(arrayList2), zzbqqVar2.zzf, zzbqqVar2.zzg, zzbqqVar2.zza, zzbqqVar2.zzh, zzbqqVar2.zze);
                        }
                    }
                    this.zzb.zzg.execute(new zzbqv(this, zzbqzVarZzae));
                    return;
                }
                return;
            }
            if (zzbhzVar != zzbhz.DROPPED) {
                zzbrbVar2.zzu.set(true);
                if (zzbrbVar2.zzm) {
                    Integer numZza = zza(zzazuVar);
                    zzbrb zzbrbVar4 = this.zzb;
                    boolean zContains = zzbrbVar4.zzl.zzc.contains(zzbcfVar.zzb());
                    boolean z11 = (zzbrbVar4.zzr == null || (!zContains && (numZza == null || numZza.intValue() >= 0))) ? false : !zzbrbVar4.zzr.zzb();
                    if (zContains && !z11 && !zzbcfVar.zzm() && numZza != null && numZza.intValue() > 0) {
                        numZza = 0;
                    }
                    boolean z12 = zContains && !z11;
                    if (z12) {
                        zzbrb.zzY(zzbrbVar4, numZza);
                    }
                    synchronized (zzbrbVar4.zzn) {
                        try {
                            zzbqq zzbqqVar3 = zzbrbVar4.zzt;
                            zzbqz zzbqzVar4 = this.zza;
                            ArrayList arrayList3 = new ArrayList(zzbqqVar3.zzd);
                            arrayList3.remove(zzbqzVar4);
                            zzbrbVar4.zzt = new zzbqq(zzbqqVar3.zzb, zzbqqVar3.zzc, Collections.unmodifiableCollection(arrayList3), zzbqqVar3.zzf, zzbqqVar3.zzg, zzbqqVar3.zza, zzbqqVar3.zzh, zzbqqVar3.zze);
                            if (!z12 || (!zzbrbVar4.zzak(zzbrbVar4.zzt) && zzbrbVar4.zzt.zzd.isEmpty())) {
                            }
                            return;
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                long nanos = 0;
                if (zzbrbVar2.zzk == null) {
                    z10 = false;
                } else {
                    boolean zContains2 = zzbrbVar2.zzk.zzf.contains(zzbcfVar.zzb());
                    Integer numZza2 = zza(zzazuVar);
                    boolean z13 = (zzbrbVar2.zzr == null || (!zContains2 && (numZza2 == null || numZza2.intValue() >= 0))) ? false : !zzbrbVar2.zzr.zzb();
                    if (zzbrbVar2.zzk.zza <= zzbqzVar2.zzd + 1 || z13) {
                        z10 = false;
                    } else if (numZza2 == null) {
                        if (zContains2) {
                            nanos = zzbrb.zzv(zzbrbVar2.zzC);
                            zzbrbVar2.zzC = Math.min((long) (zzbrbVar2.zzC * zzbrbVar2.zzk.zzd), zzbrbVar2.zzk.zzc);
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                    } else if (numZza2.intValue() >= 0) {
                        nanos = TimeUnit.MILLISECONDS.toNanos(numZza2.intValue());
                        zzbrbVar2.zzC = zzbrbVar2.zzk.zzb;
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                }
                if (z10) {
                    zzbqz zzbqzVarZzae2 = zzbrbVar2.zzae(zzbqzVar2.zzd + 1, false, false);
                    if (zzbqzVarZzae2 != null) {
                        synchronized (zzbrbVar2.zzn) {
                            zzbqlVar = new zzbql(zzbrbVar2.zzn);
                            zzbrbVar2.zzA = zzbqlVar;
                        }
                        zzbqlVar.zzb(this.zzb.zzi.schedule(new zzbqt(this, zzbqlVar, zzbqzVarZzae2), nanos, TimeUnit.NANOSECONDS));
                        return;
                    }
                    return;
                }
            } else if (zzbrbVar2.zzm) {
                zzbrbVar2.zzai();
            }
        }
        zzbrb zzbrbVar5 = this.zzb;
        zzbqz zzbqzVar5 = this.zza;
        zzbrb.zzV(zzbrbVar5, zzbqzVar5);
        if (zzbrbVar5.zzt.zzf == zzbqzVar5) {
            zzbrbVar5.zzaj(zzbcfVar, zzbhzVar, zzazuVar);
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzbia
    public final void zze(zzazu zzazuVar) {
        AtomicInteger atomicInteger;
        int i9;
        int i10;
        zzbqz zzbqzVar = this.zza;
        int i11 = zzbqzVar.zzd;
        if (i11 > 0) {
            zzazp zzazpVar = zzbrb.zze;
            zzazuVar.zzd(zzazpVar);
            zzazuVar.zzf(zzazpVar, String.valueOf(i11));
        }
        zzbrb zzbrbVar = this.zzb;
        zzbrb.zzV(zzbrbVar, zzbqzVar);
        if (zzbrbVar.zzt.zzf == zzbqzVar) {
            if (zzbrbVar.zzr != null) {
                zzbra zzbraVar = zzbrbVar.zzr;
                do {
                    atomicInteger = zzbraVar.zzd;
                    i9 = atomicInteger.get();
                    i10 = zzbraVar.zza;
                    if (i9 == i10) {
                        break;
                    }
                } while (!atomicInteger.compareAndSet(i9, Math.min(zzbraVar.zzc + i9, i10)));
            }
            zzbco zzbcoVar = (zzbco) zzbrbVar.zzh;
            zzbcoVar.zzc(new zzbqr(this, zzazuVar));
            zzbcoVar.zzb();
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzbte
    public final void zzf(zzbtd zzbtdVar) {
        zzbrb zzbrbVar = this.zzb;
        zzbqz zzbqzVar = zzbrbVar.zzt.zzf;
        y.p("Headers should be received prior to messages.", zzbqzVar != null);
        if (zzbqzVar != this.zza) {
            zzblf.zzd(zzbtdVar);
            return;
        }
        zzbco zzbcoVar = (zzbco) zzbrbVar.zzh;
        zzbcoVar.zzc(new zzbqw(this, zzbtdVar));
        zzbcoVar.zzb();
    }

    @Override // com.google.android.gms.internal.amapi.zzbte
    public final void zzg() {
        zzbrb zzbrbVar = this.zzb;
        if (zzbrbVar.zzn()) {
            zzbco zzbcoVar = (zzbco) zzbrbVar.zzh;
            zzbcoVar.zzc(new zzbqx(this));
            zzbcoVar.zzb();
        }
    }
}
