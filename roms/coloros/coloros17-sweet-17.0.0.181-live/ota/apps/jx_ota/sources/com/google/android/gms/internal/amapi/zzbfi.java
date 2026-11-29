package com.google.android.gms.internal.amapi;

import android.os.Parcel;
import com.google.common.base.y;
import java.io.InputStream;
import java.util.ArrayList;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
abstract class zzbfi implements zzbtd {
    protected final zzber zza;
    protected final zzavg zzb;
    final int zzc;

    @Nullable
    protected zzbgg zzd;

    @Nullable
    protected zzbtb zze;

    @Nullable
    protected zzbte zzf;

    @Nullable
    private InputStream zzg;
    private int zzh;
    private int zzi;

    @Nullable
    private ArrayList zzj;
    private boolean zzk;
    private int zzl;
    private int zzm;
    private zzbff zzn = zzbff.UNINITIALIZED;
    private int zzo;
    private int zzp;
    private boolean zzq;
    private boolean zzr;

    public /* synthetic */ zzbfi(zzber zzberVar, zzavg zzavgVar, int i9, zzbfh zzbfhVar) {
        this.zza = zzberVar;
        this.zzb = zzavgVar;
        this.zzc = i9;
    }

    private final void zzf(zzbcf zzbcfVar, zzbcf zzbcfVar2, boolean z10) {
        if (zzp()) {
            return;
        }
        boolean z11 = this.zzn != zzbff.UNINITIALIZED;
        zzm(zzbff.CLOSED);
        if (z11) {
            this.zze.zzp(zzbcfVar2);
        }
        if (!z10) {
            this.zza.zzx(this.zzc, zzbcfVar);
        }
        if (z11) {
            zza(zzbcfVar2);
        }
        this.zza.zzs(this);
    }

    private final void zzq() {
        zzbfg zzbfgVar;
        if (this.zzi == 0) {
            int i9 = 0;
            int i10 = 0;
            while (i9 < this.zzj.size() && (zzbfgVar = (zzbfg) this.zzj.get(i9)) != null) {
                i9++;
                i10 += zzbfgVar.zzc;
                if (zzbfgVar.zzd) {
                    this.zzi = i9;
                    zzr(i10);
                    return;
                }
            }
        }
    }

    private final void zzr(int i9) {
        this.zze.getClass();
        this.zze.zzg(this.zzo);
        long j2 = i9;
        this.zze.zzh(this.zzo, j2, j2);
        this.zzo++;
    }

    private final boolean zzs() {
        return this.zzg != null || this.zzi > 0;
    }

    private final boolean zzt() {
        return this.zzk && this.zzh >= this.zzl;
    }

    public final synchronized String toString() {
        StringBuilder sb2;
        String simpleName = getClass().getSimpleName();
        boolean z10 = this.zzk;
        String strValueOf = String.valueOf(this.zzn);
        boolean zZzs = zzs();
        zzbte zzbteVar = this.zzf;
        sb2 = new StringBuilder();
        sb2.append(simpleName);
        sb2.append("[SfxA=");
        sb2.append(z10);
        sb2.append("/De=");
        sb2.append(strValueOf);
        sb2.append("/Msg=");
        sb2.append(zZzs);
        sb2.append("/Lis=");
        sb2.append(zzbteVar != null);
        sb2.append("]");
        return sb2.toString();
    }

    public abstract void zza(zzbcf zzbcfVar);

    public abstract void zzb();

    public abstract void zzc(int i9, Parcel parcel) throws zzbcg;

    public abstract void zzd(int i9, Parcel parcel) throws zzbcg;

    public boolean zze() {
        return false;
    }

    @Override // com.google.android.gms.internal.amapi.zzbtd
    @Nullable
    public final synchronized InputStream zzg() {
        zzbez zzbezVar;
        try {
            InputStream inputStream = this.zzg;
            if (inputStream != null) {
                this.zzg = null;
            } else if (this.zzp <= 0 || !zzs()) {
                inputStream = null;
            } else {
                int i9 = this.zzi;
                this.zzi = 0;
                if (i9 == 1) {
                    zzbfg zzbfgVar = (zzbfg) this.zzj.remove(0);
                    int i10 = zzbfgVar.zzc;
                    zzbezVar = new zzbez(zzbfgVar.zzb);
                } else {
                    byte[][] bArr = new byte[i9][];
                    int length = 0;
                    for (int i11 = 0; i11 < i9; i11++) {
                        byte[] bArr2 = ((zzbfg) this.zzj.remove(0)).zzb;
                        bArr2.getClass();
                        bArr[i11] = bArr2;
                        length += bArr2.length;
                    }
                    zzbezVar = new zzbez(bArr, length);
                }
                this.zzh += i9;
                zzq();
                inputStream = zzbezVar;
            }
            if (inputStream != null) {
                this.zzp--;
            } else {
                this.zzr = false;
                if (zzt() && !zzp()) {
                    zzm(zzbff.ALL_MESSAGES_DELIVERED);
                    zzj();
                    return null;
                }
            }
            return inputStream;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void zzh(zzbcf zzbcfVar) {
        zzf(zzbcfVar, zzbcfVar, false);
    }

    public final void zzi(zzbcf zzbcfVar) {
        zzf(zzbcf.zzb, zzbcfVar, false);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0048  */
    /* JADX WARN: Code duplicated, block: B:52:0x0042 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x0052 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x0067 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x004c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x003f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x005e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x005a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x0008 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x0008 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0008 A[SYNTHETIC] */
    public final void zzj() {
        int iOrdinal;
        if (this.zzq) {
            return;
        }
        this.zzq = true;
        while (true) {
            int iOrdinal2 = this.zzn.ordinal();
            if (iOrdinal2 != 2) {
                if (iOrdinal2 != 3 || this.zzf == null || !this.zzk) {
                    break;
                }
                iOrdinal = this.zzn.ordinal();
                if (iOrdinal != 2) {
                    if (iOrdinal != 3) {
                        throw new AssertionError();
                    }
                } else if (!this.zzr) {
                    if (zzs()) {
                        this.zzr = true;
                        this.zzf.zzf(this);
                    } else if (this.zzk) {
                        zzm(zzbff.ALL_MESSAGES_DELIVERED);
                    }
                }
                if (this.zzk) {
                    zzm(zzbff.SUFFIX_DELIVERED);
                    zzb();
                }
            } else {
                if (this.zzf == null || this.zzr) {
                    break;
                }
                if (zzs()) {
                    if (this.zzp == 0) {
                        break;
                    }
                    iOrdinal = this.zzn.ordinal();
                    if (iOrdinal != 2) {
                        if (iOrdinal != 3) {
                            throw new AssertionError();
                        }
                    } else if (!this.zzr) {
                        if (zzs()) {
                            this.zzr = true;
                            this.zzf.zzf(this);
                        } else if (this.zzk) {
                            zzm(zzbff.ALL_MESSAGES_DELIVERED);
                        }
                    }
                    if (this.zzk) {
                        zzm(zzbff.SUFFIX_DELIVERED);
                        zzb();
                    }
                } else {
                    if (!zzt()) {
                        break;
                    }
                    iOrdinal = this.zzn.ordinal();
                    if (iOrdinal != 2) {
                        if (iOrdinal != 3) {
                            throw new AssertionError();
                        }
                    } else if (!this.zzr) {
                        if (zzs()) {
                            this.zzr = true;
                            this.zzf.zzf(this);
                        } else if (this.zzk) {
                            zzm(zzbff.ALL_MESSAGES_DELIVERED);
                        }
                    }
                    if (this.zzk) {
                        zzm(zzbff.SUFFIX_DELIVERED);
                        zzb();
                    }
                }
            }
        }
        this.zzq = false;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x009a A[Catch: all -> 0x0020, zzbcg -> 0x0023, TryCatch #0 {zzbcg -> 0x0023, blocks: (B:8:0x000a, B:10:0x0017, B:17:0x0026, B:19:0x003a, B:21:0x0044, B:23:0x0049, B:25:0x0053, B:26:0x0056, B:30:0x005d, B:32:0x0061, B:35:0x0067, B:37:0x006b, B:41:0x0072, B:42:0x0080, B:43:0x0089, B:45:0x009a, B:46:0x00a3, B:48:0x00ab, B:50:0x00b8, B:51:0x00be, B:52:0x00c7, B:53:0x00de, B:55:0x00e1, B:56:0x00e8, B:58:0x00ec, B:60:0x00f0, B:63:0x00f8, B:64:0x0100, B:67:0x010f, B:68:0x011d), top: B:76:0x000a, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00a3 A[Catch: all -> 0x0020, zzbcg -> 0x0023, TryCatch #0 {zzbcg -> 0x0023, blocks: (B:8:0x000a, B:10:0x0017, B:17:0x0026, B:19:0x003a, B:21:0x0044, B:23:0x0049, B:25:0x0053, B:26:0x0056, B:30:0x005d, B:32:0x0061, B:35:0x0067, B:37:0x006b, B:41:0x0072, B:42:0x0080, B:43:0x0089, B:45:0x009a, B:46:0x00a3, B:48:0x00ab, B:50:0x00b8, B:51:0x00be, B:52:0x00c7, B:53:0x00de, B:55:0x00e1, B:56:0x00e8, B:58:0x00ec, B:60:0x00f0, B:63:0x00f8, B:64:0x0100, B:67:0x010f, B:68:0x011d), top: B:76:0x000a, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00ab A[Catch: all -> 0x0020, zzbcg -> 0x0023, LOOP:0: B:48:0x00ab->B:79:?, LOOP_START, TryCatch #0 {zzbcg -> 0x0023, blocks: (B:8:0x000a, B:10:0x0017, B:17:0x0026, B:19:0x003a, B:21:0x0044, B:23:0x0049, B:25:0x0053, B:26:0x0056, B:30:0x005d, B:32:0x0061, B:35:0x0067, B:37:0x006b, B:41:0x0072, B:42:0x0080, B:43:0x0089, B:45:0x009a, B:46:0x00a3, B:48:0x00ab, B:50:0x00b8, B:51:0x00be, B:52:0x00c7, B:53:0x00de, B:55:0x00e1, B:56:0x00e8, B:58:0x00ec, B:60:0x00f0, B:63:0x00f8, B:64:0x0100, B:67:0x010f, B:68:0x011d), top: B:76:0x000a, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00be A[Catch: all -> 0x0020, zzbcg -> 0x0023, TryCatch #0 {zzbcg -> 0x0023, blocks: (B:8:0x000a, B:10:0x0017, B:17:0x0026, B:19:0x003a, B:21:0x0044, B:23:0x0049, B:25:0x0053, B:26:0x0056, B:30:0x005d, B:32:0x0061, B:35:0x0067, B:37:0x006b, B:41:0x0072, B:42:0x0080, B:43:0x0089, B:45:0x009a, B:46:0x00a3, B:48:0x00ab, B:50:0x00b8, B:51:0x00be, B:52:0x00c7, B:53:0x00de, B:55:0x00e1, B:56:0x00e8, B:58:0x00ec, B:60:0x00f0, B:63:0x00f8, B:64:0x0100, B:67:0x010f, B:68:0x011d), top: B:76:0x000a, outer: #1 }] */
    public final synchronized void zzk(Parcel parcel) {
        zzbfg zzbfgVar;
        int i9;
        if (zzp()) {
            return;
        }
        try {
            int i10 = parcel.readInt();
            if (zzbha.zzd(i10, 8)) {
                zzbcf zzbcfVarZzb = zzbha.zzb(i10, parcel);
                zzf(zzbcfVarZzb, zzbcfVarZzb, true);
                return;
            }
            int i11 = parcel.readInt();
            boolean zZzd = zzbha.zzd(i10, 1);
            boolean zZzd2 = zzbha.zzd(i10, 2);
            boolean zZzd3 = zzbha.zzd(i10, 4);
            if (zZzd) {
                zzc(i10, parcel);
                zzm(zzbff.PREFIX_DELIVERED);
            }
            if (zZzd2) {
                if ((i10 & 64) != 0) {
                    throw new zzbcg(zzbcf.zze.zzh("Parcelable messages not allowed"), null);
                }
                int i12 = parcel.readInt();
                byte[] bArrZzc = zzbfa.zzc(i12);
                if (i12 > 0) {
                    parcel.readByteArray(bArrZzc);
                }
                int i13 = i10 & 128;
                boolean z10 = i13 == 0;
                if (this.zzj != null) {
                    zzbfgVar = new zzbfg(null, bArrZzc, i12, z10);
                    i9 = i11 - this.zzh;
                    if (i9 < this.zzj.size()) {
                        this.zzj.set(i9, zzbfgVar);
                        zzq();
                    } else if (i9 > this.zzj.size()) {
                        do {
                            this.zzj.add(null);
                        } while (i9 > this.zzj.size());
                        this.zzj.add(zzbfgVar);
                    } else {
                        this.zzj.add(zzbfgVar);
                        zzq();
                    }
                } else if (this.zzo == 0 && i13 == 0 && i11 == this.zzh) {
                    y.q(this.zzg == null);
                    this.zzg = new zzbez(bArrZzc);
                    zzr(i12);
                } else {
                    this.zzj = new ArrayList(16);
                    zzbfgVar = new zzbfg(null, bArrZzc, i12, z10);
                    i9 = i11 - this.zzh;
                    if (i9 < this.zzj.size()) {
                        this.zzj.set(i9, zzbfgVar);
                        zzq();
                    } else if (i9 > this.zzj.size()) {
                        do {
                            this.zzj.add(null);
                        } while (i9 > this.zzj.size());
                        this.zzj.add(zzbfgVar);
                    } else {
                        this.zzj.add(zzbfgVar);
                        zzq();
                    }
                }
            }
            if (zZzd3) {
                zzd(i10, parcel);
                this.zzl = i11;
                this.zzk = true;
            }
            int i14 = this.zzh;
            if (i11 == i14) {
                ArrayList arrayList = this.zzj;
                if (arrayList == null) {
                    this.zzh = i14 + 1;
                } else if (!zZzd2 && !zZzd3) {
                    arrayList.remove(0);
                    this.zzh++;
                }
            }
            int iDataSize = this.zzm + parcel.dataSize();
            this.zzm = iDataSize;
            zzbtb zzbtbVar = this.zze;
            if (zzbtbVar != null && iDataSize != 0) {
                zzbtbVar.zzj(iDataSize);
                this.zze.zzi(this.zzm);
                this.zzm = 0;
            }
            zzj();
        } catch (zzbcg e3) {
            zzbcf zzbcfVarZzb2 = e3.zzb();
            zzf(zzbcfVarZzb2, zzbcfVarZzb2, false);
        }
    }

    public final void zzl(zzbgg zzbggVar, zzbte zzbteVar) {
        this.zzd = zzbggVar;
        this.zze = zzbggVar.zzf();
        this.zzf = zzbteVar;
        if (zzp()) {
            return;
        }
        zzm(zzbff.INITIALIZED);
    }

    public final void zzm(zzbff zzbffVar) {
        zzbff zzbffVar2 = this.zzn;
        int iOrdinal = zzbffVar.ordinal();
        if (iOrdinal == 1) {
            y.t(zzbffVar2 == zzbff.UNINITIALIZED, "%s -> %s", zzbffVar2, zzbffVar);
        } else if (iOrdinal == 2) {
            y.t(zzbffVar2 == zzbff.INITIALIZED || zzbffVar2 == zzbff.UNINITIALIZED, "%s -> %s", zzbffVar2, zzbffVar);
        } else if (iOrdinal == 3) {
            y.t(zzbffVar2 == zzbff.PREFIX_DELIVERED, "%s -> %s", zzbffVar2, zzbffVar);
        } else if (iOrdinal == 4) {
            y.t(zzbffVar2 == zzbff.ALL_MESSAGES_DELIVERED, "%s -> %s", zzbffVar2, zzbffVar);
        } else if (iOrdinal != 5) {
            throw new AssertionError();
        }
        this.zzn = zzbffVar;
    }

    public final void zzn() {
        zzbgg zzbggVar;
        zzbte zzbteVar;
        synchronized (this) {
            zzbggVar = this.zzd;
            zzbteVar = this.zzf;
        }
        if (zzbteVar != null) {
            zzbteVar.zzg();
        }
        if (zzbggVar != null) {
            try {
                synchronized (zzbggVar) {
                    zzbggVar.zzj();
                }
            } catch (zzbcg e3) {
                synchronized (this) {
                    zzbcf zzbcfVarZzb = e3.zzb();
                    zzf(zzbcfVarZzb, zzbcfVarZzb, false);
                }
            }
        }
    }

    public final void zzo(int i9) {
        this.zzp += i9;
        zzj();
    }

    public final boolean zzp() {
        return this.zzn == zzbff.CLOSED;
    }
}
