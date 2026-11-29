package com.google.android.gms.internal.amapi;

import android.os.Parcel;
import com.google.common.base.y;
import java.io.IOException;
import java.io.InputStream;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
abstract class zzbgg {
    private final zzber zza;
    private final int zzb;
    private final zzbtb zzc;
    private boolean zzd;

    @Nullable
    private InputStream zze;

    @Nullable
    private Queue zzf;
    private boolean zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk = 1;

    public /* synthetic */ zzbgg(zzber zzberVar, int i9, zzbtb zzbtbVar, zzbgf zzbgfVar) {
        this.zza = zzberVar;
        this.zzb = i9;
        this.zzc = zzbtbVar;
    }

    private final void zzc(int i9) {
        int i10 = this.zzk;
        int i11 = i9 - 1;
        if (i11 == 1) {
            y.q(i10 == 1);
        } else if (i11 == 2) {
            y.q(i10 == 2);
        } else if (i11 == 3) {
            y.q(i10 == 3);
        }
        this.zzk = i9;
    }

    public final synchronized String toString() {
        String simpleName;
        String str;
        try {
            simpleName = getClass().getSimpleName();
            int i9 = this.zzk;
            if (i9 == 1) {
                str = "INITIAL";
            } else if (i9 == 2) {
                str = "PREFIX_SENT";
            } else if (i9 == 3) {
                str = "ALL_MESSAGES_SENT";
            } else if (i9 != 4) {
                str = i9 != 5 ? "null" : "CLOSED";
            } else {
                str = "SUFFIX_SENT";
            }
        } catch (Throwable th) {
            throw th;
        }
        return simpleName + "[S=" + str + "/NDM=" + this.zzi + "]";
    }

    public abstract int zza(Parcel parcel) throws zzbcg, IOException;

    public abstract int zzb(Parcel parcel) throws zzbcg, IOException;

    public final zzbtb zzf() {
        return this.zzc;
    }

    public final void zzg(InputStream inputStream) throws zzbcg {
        this.zzd = true;
        Queue queue = this.zzf;
        if (queue != null) {
            queue.add(inputStream);
        } else {
            if (this.zze == null) {
                this.zze = inputStream;
                return;
            }
            ConcurrentLinkedQueue concurrentLinkedQueue = new ConcurrentLinkedQueue();
            this.zzf = concurrentLinkedQueue;
            concurrentLinkedQueue.add(inputStream);
        }
    }

    public final void zzh() {
        this.zzd = true;
    }

    public final void zzi() {
        this.zzg = true;
    }

    /* JADX WARN: Code duplicated, block: B:60:0x00bf A[Catch: all -> 0x005c, TryCatch #3 {all -> 0x005c, blocks: (B:22:0x0033, B:75:0x00ff, B:77:0x0110, B:28:0x0056, B:29:0x005b, B:38:0x0079, B:40:0x007d, B:46:0x008e, B:48:0x0098, B:58:0x00ba, B:60:0x00bf, B:62:0x00ca, B:63:0x00d2, B:64:0x00e0, B:70:0x00f1, B:72:0x00f5, B:74:0x00fb, B:65:0x00e4, B:66:0x00e7, B:67:0x00e8, B:68:0x00ea, B:69:0x00eb, B:41:0x0080, B:43:0x0084, B:33:0x0061, B:35:0x0073, B:84:0x0136, B:49:0x009c, B:51:0x00a2, B:55:0x00aa), top: B:102:0x0033, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x00ca A[Catch: all -> 0x005c, TryCatch #3 {all -> 0x005c, blocks: (B:22:0x0033, B:75:0x00ff, B:77:0x0110, B:28:0x0056, B:29:0x005b, B:38:0x0079, B:40:0x007d, B:46:0x008e, B:48:0x0098, B:58:0x00ba, B:60:0x00bf, B:62:0x00ca, B:63:0x00d2, B:64:0x00e0, B:70:0x00f1, B:72:0x00f5, B:74:0x00fb, B:65:0x00e4, B:66:0x00e7, B:67:0x00e8, B:68:0x00ea, B:69:0x00eb, B:41:0x0080, B:43:0x0084, B:33:0x0061, B:35:0x0073, B:84:0x0136, B:49:0x009c, B:51:0x00a2, B:55:0x00aa), top: B:102:0x0033, inners: #1 }] */
    public final void zzj() throws zzbcg {
        int iZza;
        InputStream inputStream;
        int i9;
        int i10;
        while (true) {
            int i11 = this.zzk;
            int i12 = i11 - 1;
            if (i11 == 0) {
                throw null;
            }
            boolean z10 = true;
            if (i12 != 0) {
                if (i12 != 1) {
                    if (i12 != 2 || !this.zzg) {
                        return;
                    }
                } else if (!zzm() && !this.zzg) {
                    return;
                }
            } else if (!this.zzd) {
                return;
            }
            zzber zzberVar = this.zza;
            if (!zzberVar.zzE()) {
                return;
            }
            try {
                try {
                    zzbgh zzbghVarZzc = zzbgh.zzc();
                    try {
                        int i13 = 0;
                        zzbghVarZzc.zza().writeInt(0);
                        Parcel parcelZza = zzbghVarZzc.zza();
                        int i14 = this.zzh;
                        this.zzh = i14 + 1;
                        parcelZza.writeInt(i14);
                        int i15 = this.zzk;
                        int i16 = i15 - 1;
                        if (i15 == 0) {
                            throw null;
                        }
                        if (i16 != 0) {
                            if (i16 == 1) {
                                iZza = 0;
                            } else if (i16 != 2) {
                                throw new AssertionError();
                            }
                            iZza = i13 | 4 | zzb(zzbghVarZzc.zza());
                            zzc(4);
                            zzbha.zzc(zzbghVarZzc.zza(), iZza);
                            int iDataSize = zzbghVarZzc.zza().dataSize();
                            zzberVar.zzA(this.zzb, zzbghVarZzc);
                            zzbtb zzbtbVar = this.zzc;
                            long j2 = iDataSize;
                            zzbtbVar.zzn(j2);
                            zzbtbVar.zzm(j2);
                            zzbghVarZzc.close();
                        } else {
                            iZza = zza(zzbghVarZzc.zza()) | 1;
                            zzc(2);
                            if (zzm() || this.zzg) {
                            }
                            zzbha.zzc(zzbghVarZzc.zza(), iZza);
                            int iDataSize2 = zzbghVarZzc.zza().dataSize();
                            zzberVar.zzA(this.zzb, zzbghVarZzc);
                            zzbtb zzbtbVar2 = this.zzc;
                            long j3 = iDataSize2;
                            zzbtbVar2.zzn(j3);
                            zzbtbVar2.zzm(j3);
                            zzbghVarZzc.close();
                        }
                        if (this.zzi == 0) {
                            inputStream = this.zze;
                        } else {
                            Queue queue = this.zzf;
                            inputStream = queue != null ? (InputStream) queue.peek() : null;
                        }
                        if (inputStream != null) {
                            int i17 = iZza | 2;
                            Parcel parcelZza2 = zzbghVarZzc.zza();
                            if (inputStream instanceof zzbgi) {
                                throw null;
                            }
                            byte[] bArrZzb = zzbfa.zzb();
                            try {
                                int i18 = inputStream.read(bArrZzb);
                                if (i18 <= 0) {
                                    parcelZza2.writeInt(0);
                                } else {
                                    parcelZza2.writeInt(i18);
                                    parcelZza2.writeByteArray(bArrZzb, 0, i18);
                                    this.zzj += i18;
                                    if (i18 == bArrZzb.length) {
                                        i9 = 128;
                                    }
                                    zzbfa.zza(bArrZzb);
                                    if (!z10) {
                                        inputStream.close();
                                        i10 = this.zzi;
                                        this.zzi = i10 + 1;
                                        if (i10 > 0) {
                                            Queue queue2 = this.zzf;
                                            queue2.getClass();
                                            queue2.poll();
                                        }
                                        zzbtb zzbtbVar3 = this.zzc;
                                        zzbtbVar3.zzk(i10);
                                        long j4 = this.zzj;
                                        zzbtbVar3.zzl(i10, j4, j4);
                                        this.zzj = 0;
                                    }
                                    i13 = i17 | i9;
                                }
                                z10 = false;
                                i9 = 0;
                                zzbfa.zza(bArrZzb);
                                if (!z10) {
                                    inputStream.close();
                                    i10 = this.zzi;
                                    this.zzi = i10 + 1;
                                    if (i10 > 0) {
                                        Queue queue3 = this.zzf;
                                        queue3.getClass();
                                        queue3.poll();
                                    }
                                    zzbtb zzbtbVar4 = this.zzc;
                                    zzbtbVar4.zzk(i10);
                                    long j10 = this.zzj;
                                    zzbtbVar4.zzl(i10, j10, j10);
                                    this.zzj = 0;
                                }
                                i13 = i17 | i9;
                            } catch (Throwable th) {
                                zzbfa.zza(bArrZzb);
                                throw th;
                            }
                        } else {
                            y.q(this.zzg);
                            i13 = iZza;
                        }
                        if (!this.zzg || zzm()) {
                            iZza = i13;
                        } else {
                            zzc(3);
                            iZza = i13 | 4 | zzb(zzbghVarZzc.zza());
                            zzc(4);
                        }
                        zzbha.zzc(zzbghVarZzc.zza(), iZza);
                        int iDataSize3 = zzbghVarZzc.zza().dataSize();
                        zzberVar.zzA(this.zzb, zzbghVarZzc);
                        zzbtb zzbtbVar5 = this.zzc;
                        long j11 = iDataSize3;
                        zzbtbVar5.zzn(j11);
                        zzbtbVar5.zzm(j11);
                        zzbghVarZzc.close();
                    } catch (Throwable th2) {
                        try {
                            zzbghVarZzc.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                        throw th2;
                    }
                } catch (IOException e3) {
                    throw new zzbcg(zzbcf.zzi.zzg(e3), null);
                }
            } catch (zzbcg e10) {
                zzc(5);
                throw e10;
            }
        }
    }

    public final void zzk() {
        this.zza.zzC(this.zzb);
    }

    public final boolean zzl() {
        return this.zza.zzE();
    }

    public final boolean zzm() {
        Queue queue = this.zzf;
        if (queue != null) {
            return !queue.isEmpty();
        }
        return this.zze != null && this.zzi == 0;
    }
}
