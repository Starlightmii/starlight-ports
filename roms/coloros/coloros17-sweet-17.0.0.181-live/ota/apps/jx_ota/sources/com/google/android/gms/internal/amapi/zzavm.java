package com.google.android.gms.internal.amapi;

import com.coui.appcompat.poplist.d;
import com.google.common.base.y;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;
import javax.annotation.concurrent.Immutable;

/* JADX INFO: loaded from: classes.dex */
@Immutable
public final class zzavm {
    public static final zzavm zza;

    @Nullable
    private final zzawz zzb;

    @Nullable
    private final Executor zzc;
    private final Object[][] zzd;
    private final List zze;

    @Nullable
    private final Boolean zzf;

    @Nullable
    private final Integer zzg;

    @Nullable
    private final Integer zzh;

    static {
        zzavj zzavjVar = new zzavj();
        zzavjVar.zzc = (Object[][]) Array.newInstance((Class<?>) Object.class, 0, 2);
        zzavjVar.zzd = Collections.emptyList();
        zza = new zzavm(zzavjVar, null);
    }

    public /* synthetic */ zzavm(zzavj zzavjVar, zzavl zzavlVar) {
        this.zzb = zzavjVar.zza;
        this.zzc = zzavjVar.zzb;
        this.zzd = zzavjVar.zzc;
        this.zze = zzavjVar.zzd;
        this.zzf = zzavjVar.zze;
        this.zzg = zzavjVar.zzf;
        this.zzh = zzavjVar.zzg;
    }

    private static zzavj zzp(zzavm zzavmVar) {
        zzavj zzavjVar = new zzavj();
        zzavjVar.zza = zzavmVar.zzb;
        zzavjVar.zzb = zzavmVar.zzc;
        zzavjVar.zzc = zzavmVar.zzd;
        zzavjVar.zzd = zzavmVar.zze;
        zzavjVar.zze = zzavmVar.zzf;
        zzavjVar.zzf = zzavmVar.zzg;
        zzavjVar.zzg = zzavmVar.zzh;
        return zzavjVar;
    }

    public final String toString() {
        d dVarE = y.E(this);
        dVarE.b(this.zzb, "deadline");
        dVarE.b(null, "authority");
        dVarE.b(null, "callCredentials");
        Executor executor = this.zzc;
        dVarE.b(executor != null ? executor.getClass() : null, "executor");
        dVarE.b(null, "compressorName");
        dVarE.b(Arrays.deepToString(this.zzd), "customOptions");
        dVarE.e("waitForReady", zzo());
        dVarE.b(this.zzg, "maxInboundMessageSize");
        dVarE.b(this.zzh, "maxOutboundMessageSize");
        dVarE.b(null, "onReadyThreshold");
        dVarE.b(this.zze, "streamTracerFactories");
        return dVarE.toString();
    }

    public final zzavm zza(@Nullable zzawz zzawzVar) {
        zzavj zzavjVarZzp = zzp(this);
        zzavjVarZzp.zza = zzawzVar;
        return new zzavm(zzavjVarZzp, null);
    }

    public final zzavm zzb(@Nullable Executor executor) {
        zzavj zzavjVarZzp = zzp(this);
        zzavjVarZzp.zzb = executor;
        return new zzavm(zzavjVarZzp, null);
    }

    public final zzavm zzc(int i9) {
        y.e("invalid maxsize %s", i9, i9 >= 0);
        zzavj zzavjVarZzp = zzp(this);
        zzavjVarZzp.zzf = Integer.valueOf(i9);
        return new zzavm(zzavjVarZzp, null);
    }

    public final zzavm zzd(int i9) {
        y.e("invalid maxsize %s", i9, i9 >= 0);
        zzavj zzavjVarZzp = zzp(this);
        zzavjVarZzp.zzg = Integer.valueOf(i9);
        return new zzavm(zzavjVarZzp, null);
    }

    public final zzavm zze(zzavk zzavkVar, Object obj) {
        Object[][] objArr;
        int length;
        y.l(zzavkVar, "key");
        y.l(obj, "value");
        zzavj zzavjVarZzp = zzp(this);
        int i9 = 0;
        while (true) {
            objArr = this.zzd;
            length = objArr.length;
            if (i9 >= length) {
                i9 = -1;
                break;
            }
            if (zzavkVar.equals(objArr[i9][0])) {
                break;
            }
            i9++;
        }
        Object[][] objArr2 = (Object[][]) Array.newInstance((Class<?>) Object.class, (i9 == -1 ? 1 : 0) + length, 2);
        zzavjVarZzp.zzc = objArr2;
        System.arraycopy(objArr, 0, objArr2, 0, length);
        if (i9 == -1) {
            zzavjVarZzp.zzc[length] = new Object[]{zzavkVar, obj};
        } else {
            zzavjVarZzp.zzc[i9] = new Object[]{zzavkVar, obj};
        }
        return new zzavm(zzavjVarZzp, null);
    }

    public final zzavm zzf(zzavw zzavwVar) {
        List list = this.zze;
        ArrayList arrayList = new ArrayList(list.size() + 1);
        arrayList.addAll(list);
        arrayList.add(zzavwVar);
        zzavj zzavjVarZzp = zzp(this);
        zzavjVarZzp.zzd = Collections.unmodifiableList(arrayList);
        return new zzavm(zzavjVarZzp, null);
    }

    public final zzavm zzg() {
        zzavj zzavjVarZzp = zzp(this);
        zzavjVarZzp.zze = Boolean.TRUE;
        return new zzavm(zzavjVarZzp, null);
    }

    public final zzavm zzh() {
        zzavj zzavjVarZzp = zzp(this);
        zzavjVarZzp.zze = Boolean.FALSE;
        return new zzavm(zzavjVarZzp, null);
    }

    @Nullable
    public final zzawz zzi() {
        return this.zzb;
    }

    @Nullable
    public final Integer zzj() {
        return this.zzg;
    }

    @Nullable
    public final Integer zzk() {
        return this.zzh;
    }

    public final Object zzl(zzavk zzavkVar) {
        y.l(zzavkVar, "key");
        int i9 = 0;
        while (true) {
            Object[][] objArr = this.zzd;
            if (i9 >= objArr.length) {
                return zzavkVar.zzb;
            }
            if (zzavkVar.equals(objArr[i9][0])) {
                return objArr[i9][1];
            }
            i9++;
        }
    }

    public final List zzm() {
        return this.zze;
    }

    @Nullable
    public final Executor zzn() {
        return this.zzc;
    }

    public final boolean zzo() {
        return Boolean.TRUE.equals(this.zzf);
    }
}
