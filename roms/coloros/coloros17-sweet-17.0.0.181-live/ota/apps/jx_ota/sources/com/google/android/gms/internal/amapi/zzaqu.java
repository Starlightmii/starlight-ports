package com.google.android.gms.internal.amapi;

import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class zzaqu implements zzauh {
    private final zzaqt zza;

    private zzaqu(zzaqt zzaqtVar) {
        this.zza = zzaqtVar;
        zzaqtVar.zza = this;
    }

    public static zzaqu zza(zzaqt zzaqtVar) {
        Object obj = zzaqtVar.zza;
        return obj != null ? (zzaqu) obj : new zzaqu(zzaqtVar);
    }

    @Override // com.google.android.gms.internal.amapi.zzauh
    public final void zzA(int i9, long j2) throws IOException {
        this.zza.zzj(i9, j2);
    }

    @Override // com.google.android.gms.internal.amapi.zzauh
    public final void zzB(int i9, List list, boolean z10) throws IOException {
        int i10 = 0;
        if (!(list instanceof zzasf)) {
            if (!z10) {
                while (i10 < list.size()) {
                    this.zza.zzj(i9, ((Long) list.get(i10)).longValue());
                    i10++;
                }
                return;
            }
            zzaqt zzaqtVar = this.zza;
            zzaqtVar.zzs(i9, 2);
            int i11 = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                ((Long) list.get(i12)).getClass();
                i11 += 8;
            }
            zzaqtVar.zzu(i11);
            while (i10 < list.size()) {
                zzaqtVar.zzk(((Long) list.get(i10)).longValue());
                i10++;
            }
            return;
        }
        zzasf zzasfVar = (zzasf) list;
        if (!z10) {
            while (i10 < zzasfVar.size()) {
                this.zza.zzj(i9, zzasfVar.zze(i10));
                i10++;
            }
            return;
        }
        zzaqt zzaqtVar2 = this.zza;
        zzaqtVar2.zzs(i9, 2);
        int i13 = 0;
        for (int i14 = 0; i14 < zzasfVar.size(); i14++) {
            zzasfVar.zze(i14);
            i13 += 8;
        }
        zzaqtVar2.zzu(i13);
        while (i10 < zzasfVar.size()) {
            zzaqtVar2.zzk(zzasfVar.zze(i10));
            i10++;
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzauh
    public final void zzC(int i9, int i10) throws IOException {
        zzaqt zzaqtVar = this.zza;
        zzaqtVar.zzt(i9, (i10 >> 31) ^ (i10 + i10));
    }

    @Override // com.google.android.gms.internal.amapi.zzauh
    public final void zzD(int i9, List list, boolean z10) throws IOException {
        int i10 = 0;
        if (!(list instanceof zzarn)) {
            if (!z10) {
                while (i10 < list.size()) {
                    zzaqt zzaqtVar = this.zza;
                    int iIntValue = ((Integer) list.get(i10)).intValue();
                    zzaqtVar.zzt(i9, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                    i10++;
                }
                return;
            }
            zzaqt zzaqtVar2 = this.zza;
            zzaqtVar2.zzs(i9, 2);
            int iZzy = 0;
            for (int i11 = 0; i11 < list.size(); i11++) {
                int iIntValue2 = ((Integer) list.get(i11)).intValue();
                iZzy += zzaqt.zzy((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
            }
            zzaqtVar2.zzu(iZzy);
            while (i10 < list.size()) {
                int iIntValue3 = ((Integer) list.get(i10)).intValue();
                zzaqtVar2.zzu((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
                i10++;
            }
            return;
        }
        zzarn zzarnVar = (zzarn) list;
        if (!z10) {
            while (i10 < zzarnVar.size()) {
                zzaqt zzaqtVar3 = this.zza;
                int iZze = zzarnVar.zze(i10);
                zzaqtVar3.zzt(i9, (iZze >> 31) ^ (iZze + iZze));
                i10++;
            }
            return;
        }
        zzaqt zzaqtVar4 = this.zza;
        zzaqtVar4.zzs(i9, 2);
        int iZzy2 = 0;
        for (int i12 = 0; i12 < zzarnVar.size(); i12++) {
            int iZze2 = zzarnVar.zze(i12);
            iZzy2 += zzaqt.zzy((iZze2 >> 31) ^ (iZze2 + iZze2));
        }
        zzaqtVar4.zzu(iZzy2);
        while (i10 < zzarnVar.size()) {
            int iZze3 = zzarnVar.zze(i10);
            zzaqtVar4.zzu((iZze3 >> 31) ^ (iZze3 + iZze3));
            i10++;
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzauh
    public final void zzE(int i9, long j2) throws IOException {
        zzaqt zzaqtVar = this.zza;
        zzaqtVar.zzv(i9, (j2 >> 63) ^ (j2 + j2));
    }

    @Override // com.google.android.gms.internal.amapi.zzauh
    public final void zzF(int i9, List list, boolean z10) throws IOException {
        int i10 = 0;
        if (!(list instanceof zzasf)) {
            if (!z10) {
                while (i10 < list.size()) {
                    zzaqt zzaqtVar = this.zza;
                    long jLongValue = ((Long) list.get(i10)).longValue();
                    zzaqtVar.zzv(i9, (jLongValue >> 63) ^ (jLongValue + jLongValue));
                    i10++;
                }
                return;
            }
            zzaqt zzaqtVar2 = this.zza;
            zzaqtVar2.zzs(i9, 2);
            int iZzz = 0;
            for (int i11 = 0; i11 < list.size(); i11++) {
                long jLongValue2 = ((Long) list.get(i11)).longValue();
                iZzz += zzaqt.zzz((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2));
            }
            zzaqtVar2.zzu(iZzz);
            while (i10 < list.size()) {
                long jLongValue3 = ((Long) list.get(i10)).longValue();
                zzaqtVar2.zzw((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
                i10++;
            }
            return;
        }
        zzasf zzasfVar = (zzasf) list;
        if (!z10) {
            while (i10 < zzasfVar.size()) {
                zzaqt zzaqtVar3 = this.zza;
                long jZze = zzasfVar.zze(i10);
                zzaqtVar3.zzv(i9, (jZze >> 63) ^ (jZze + jZze));
                i10++;
            }
            return;
        }
        zzaqt zzaqtVar4 = this.zza;
        zzaqtVar4.zzs(i9, 2);
        int iZzz2 = 0;
        for (int i12 = 0; i12 < zzasfVar.size(); i12++) {
            long jZze2 = zzasfVar.zze(i12);
            iZzz2 += zzaqt.zzz((jZze2 >> 63) ^ (jZze2 + jZze2));
        }
        zzaqtVar4.zzu(iZzz2);
        while (i10 < zzasfVar.size()) {
            long jZze3 = zzasfVar.zze(i10);
            zzaqtVar4.zzw((jZze3 >> 63) ^ (jZze3 + jZze3));
            i10++;
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzauh
    @Deprecated
    public final void zzG(int i9) throws IOException {
        this.zza.zzs(i9, 3);
    }

    @Override // com.google.android.gms.internal.amapi.zzauh
    public final void zzH(int i9, String str) throws IOException {
        this.zza.zzq(i9, str);
    }

    @Override // com.google.android.gms.internal.amapi.zzauh
    public final void zzI(int i9, List list) throws IOException {
        int i10 = 0;
        if (!(list instanceof zzasc)) {
            while (i10 < list.size()) {
                this.zza.zzq(i9, (String) list.get(i10));
                i10++;
            }
            return;
        }
        zzasc zzascVar = (zzasc) list;
        while (i10 < list.size()) {
            Object objZzc = zzascVar.zzc();
            if (objZzc instanceof String) {
                this.zza.zzq(i9, (String) objZzc);
            } else {
                this.zza.zzf(i9, (zzaqj) objZzc);
            }
            i10++;
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzauh
    public final void zzJ(int i9, int i10) throws IOException {
        this.zza.zzt(i9, i10);
    }

    @Override // com.google.android.gms.internal.amapi.zzauh
    public final void zzK(int i9, List list, boolean z10) throws IOException {
        int i10 = 0;
        if (!(list instanceof zzarn)) {
            if (!z10) {
                while (i10 < list.size()) {
                    this.zza.zzt(i9, ((Integer) list.get(i10)).intValue());
                    i10++;
                }
                return;
            }
            zzaqt zzaqtVar = this.zza;
            zzaqtVar.zzs(i9, 2);
            int iZzy = 0;
            for (int i11 = 0; i11 < list.size(); i11++) {
                iZzy += zzaqt.zzy(((Integer) list.get(i11)).intValue());
            }
            zzaqtVar.zzu(iZzy);
            while (i10 < list.size()) {
                zzaqtVar.zzu(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return;
        }
        zzarn zzarnVar = (zzarn) list;
        if (!z10) {
            while (i10 < zzarnVar.size()) {
                this.zza.zzt(i9, zzarnVar.zze(i10));
                i10++;
            }
            return;
        }
        zzaqt zzaqtVar2 = this.zza;
        zzaqtVar2.zzs(i9, 2);
        int iZzy2 = 0;
        for (int i12 = 0; i12 < zzarnVar.size(); i12++) {
            iZzy2 += zzaqt.zzy(zzarnVar.zze(i12));
        }
        zzaqtVar2.zzu(iZzy2);
        while (i10 < zzarnVar.size()) {
            zzaqtVar2.zzu(zzarnVar.zze(i10));
            i10++;
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzauh
    public final void zzL(int i9, long j2) throws IOException {
        this.zza.zzv(i9, j2);
    }

    @Override // com.google.android.gms.internal.amapi.zzauh
    public final void zzM(int i9, List list, boolean z10) throws IOException {
        int i10 = 0;
        if (!(list instanceof zzasf)) {
            if (!z10) {
                while (i10 < list.size()) {
                    this.zza.zzv(i9, ((Long) list.get(i10)).longValue());
                    i10++;
                }
                return;
            }
            zzaqt zzaqtVar = this.zza;
            zzaqtVar.zzs(i9, 2);
            int iZzz = 0;
            for (int i11 = 0; i11 < list.size(); i11++) {
                iZzz += zzaqt.zzz(((Long) list.get(i11)).longValue());
            }
            zzaqtVar.zzu(iZzz);
            while (i10 < list.size()) {
                zzaqtVar.zzw(((Long) list.get(i10)).longValue());
                i10++;
            }
            return;
        }
        zzasf zzasfVar = (zzasf) list;
        if (!z10) {
            while (i10 < zzasfVar.size()) {
                this.zza.zzv(i9, zzasfVar.zze(i10));
                i10++;
            }
            return;
        }
        zzaqt zzaqtVar2 = this.zza;
        zzaqtVar2.zzs(i9, 2);
        int iZzz2 = 0;
        for (int i12 = 0; i12 < zzasfVar.size(); i12++) {
            iZzz2 += zzaqt.zzz(zzasfVar.zze(i12));
        }
        zzaqtVar2.zzu(iZzz2);
        while (i10 < zzasfVar.size()) {
            zzaqtVar2.zzw(zzasfVar.zze(i10));
            i10++;
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzauh
    public final void zzb(int i9, boolean z10) throws IOException {
        this.zza.zzd(i9, z10);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.gms.internal.amapi.zzauh
    public final void zzc(int i9, List list, boolean z10) throws IOException {
        int i10 = 0;
        if (!(list instanceof zzapz)) {
            if (!z10) {
                while (i10 < list.size()) {
                    this.zza.zzd(i9, ((Boolean) list.get(i10)).booleanValue());
                    i10++;
                }
                return;
            }
            zzaqt zzaqtVar = this.zza;
            zzaqtVar.zzs(i9, 2);
            int i11 = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                ((Boolean) list.get(i12)).getClass();
                i11++;
            }
            zzaqtVar.zzu(i11);
            while (i10 < list.size()) {
                zzaqtVar.zzb(((Boolean) list.get(i10)).booleanValue() ? (byte) 1 : (byte) 0);
                i10++;
            }
            return;
        }
        zzapz zzapzVar = (zzapz) list;
        if (!z10) {
            while (i10 < zzapzVar.size()) {
                this.zza.zzd(i9, zzapzVar.zzf(i10));
                i10++;
            }
            return;
        }
        zzaqt zzaqtVar2 = this.zza;
        zzaqtVar2.zzs(i9, 2);
        int i13 = 0;
        for (int i14 = 0; i14 < zzapzVar.size(); i14++) {
            zzapzVar.zzf(i14);
            i13++;
        }
        zzaqtVar2.zzu(i13);
        while (i10 < zzapzVar.size()) {
            zzaqtVar2.zzb(zzapzVar.zzf(i10) ? (byte) 1 : (byte) 0);
            i10++;
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzauh
    public final void zzd(int i9, zzaqj zzaqjVar) throws IOException {
        this.zza.zzf(i9, zzaqjVar);
    }

    @Override // com.google.android.gms.internal.amapi.zzauh
    public final void zze(int i9, List list) throws IOException {
        for (int i10 = 0; i10 < list.size(); i10++) {
            this.zza.zzf(i9, (zzaqj) list.get(i10));
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzauh
    public final void zzf(int i9, double d) throws IOException {
        this.zza.zzj(i9, Double.doubleToRawLongBits(d));
    }

    @Override // com.google.android.gms.internal.amapi.zzauh
    public final void zzg(int i9, List list, boolean z10) throws IOException {
        int i10 = 0;
        if (!(list instanceof zzaqv)) {
            if (!z10) {
                while (i10 < list.size()) {
                    this.zza.zzj(i9, Double.doubleToRawLongBits(((Double) list.get(i10)).doubleValue()));
                    i10++;
                }
                return;
            }
            zzaqt zzaqtVar = this.zza;
            zzaqtVar.zzs(i9, 2);
            int i11 = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                ((Double) list.get(i12)).getClass();
                i11 += 8;
            }
            zzaqtVar.zzu(i11);
            while (i10 < list.size()) {
                zzaqtVar.zzk(Double.doubleToRawLongBits(((Double) list.get(i10)).doubleValue()));
                i10++;
            }
            return;
        }
        zzaqv zzaqvVar = (zzaqv) list;
        if (!z10) {
            while (i10 < zzaqvVar.size()) {
                this.zza.zzj(i9, Double.doubleToRawLongBits(zzaqvVar.zze(i10)));
                i10++;
            }
            return;
        }
        zzaqt zzaqtVar2 = this.zza;
        zzaqtVar2.zzs(i9, 2);
        int i13 = 0;
        for (int i14 = 0; i14 < zzaqvVar.size(); i14++) {
            zzaqvVar.zze(i14);
            i13 += 8;
        }
        zzaqtVar2.zzu(i13);
        while (i10 < zzaqvVar.size()) {
            zzaqtVar2.zzk(Double.doubleToRawLongBits(zzaqvVar.zze(i10)));
            i10++;
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzauh
    @Deprecated
    public final void zzh(int i9) throws IOException {
        this.zza.zzs(i9, 4);
    }

    @Override // com.google.android.gms.internal.amapi.zzauh
    public final void zzi(int i9, int i10) throws IOException {
        this.zza.zzl(i9, i10);
    }

    @Override // com.google.android.gms.internal.amapi.zzauh
    public final void zzj(int i9, List list, boolean z10) throws IOException {
        int i10 = 0;
        if (!(list instanceof zzarn)) {
            if (!z10) {
                while (i10 < list.size()) {
                    this.zza.zzl(i9, ((Integer) list.get(i10)).intValue());
                    i10++;
                }
                return;
            }
            zzaqt zzaqtVar = this.zza;
            zzaqtVar.zzs(i9, 2);
            int iZzz = 0;
            for (int i11 = 0; i11 < list.size(); i11++) {
                iZzz += zzaqt.zzz(((Integer) list.get(i11)).intValue());
            }
            zzaqtVar.zzu(iZzz);
            while (i10 < list.size()) {
                zzaqtVar.zzm(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return;
        }
        zzarn zzarnVar = (zzarn) list;
        if (!z10) {
            while (i10 < zzarnVar.size()) {
                this.zza.zzl(i9, zzarnVar.zze(i10));
                i10++;
            }
            return;
        }
        zzaqt zzaqtVar2 = this.zza;
        zzaqtVar2.zzs(i9, 2);
        int iZzz2 = 0;
        for (int i12 = 0; i12 < zzarnVar.size(); i12++) {
            iZzz2 += zzaqt.zzz(zzarnVar.zze(i12));
        }
        zzaqtVar2.zzu(iZzz2);
        while (i10 < zzarnVar.size()) {
            zzaqtVar2.zzm(zzarnVar.zze(i10));
            i10++;
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzauh
    public final void zzk(int i9, int i10) throws IOException {
        this.zza.zzh(i9, i10);
    }

    @Override // com.google.android.gms.internal.amapi.zzauh
    public final void zzl(int i9, List list, boolean z10) throws IOException {
        int i10 = 0;
        if (!(list instanceof zzarn)) {
            if (!z10) {
                while (i10 < list.size()) {
                    this.zza.zzh(i9, ((Integer) list.get(i10)).intValue());
                    i10++;
                }
                return;
            }
            zzaqt zzaqtVar = this.zza;
            zzaqtVar.zzs(i9, 2);
            int i11 = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                ((Integer) list.get(i12)).getClass();
                i11 += 4;
            }
            zzaqtVar.zzu(i11);
            while (i10 < list.size()) {
                zzaqtVar.zzi(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return;
        }
        zzarn zzarnVar = (zzarn) list;
        if (!z10) {
            while (i10 < zzarnVar.size()) {
                this.zza.zzh(i9, zzarnVar.zze(i10));
                i10++;
            }
            return;
        }
        zzaqt zzaqtVar2 = this.zza;
        zzaqtVar2.zzs(i9, 2);
        int i13 = 0;
        for (int i14 = 0; i14 < zzarnVar.size(); i14++) {
            zzarnVar.zze(i14);
            i13 += 4;
        }
        zzaqtVar2.zzu(i13);
        while (i10 < zzarnVar.size()) {
            zzaqtVar2.zzi(zzarnVar.zze(i10));
            i10++;
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzauh
    public final void zzm(int i9, long j2) throws IOException {
        this.zza.zzj(i9, j2);
    }

    @Override // com.google.android.gms.internal.amapi.zzauh
    public final void zzn(int i9, List list, boolean z10) throws IOException {
        int i10 = 0;
        if (!(list instanceof zzasf)) {
            if (!z10) {
                while (i10 < list.size()) {
                    this.zza.zzj(i9, ((Long) list.get(i10)).longValue());
                    i10++;
                }
                return;
            }
            zzaqt zzaqtVar = this.zza;
            zzaqtVar.zzs(i9, 2);
            int i11 = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                ((Long) list.get(i12)).getClass();
                i11 += 8;
            }
            zzaqtVar.zzu(i11);
            while (i10 < list.size()) {
                zzaqtVar.zzk(((Long) list.get(i10)).longValue());
                i10++;
            }
            return;
        }
        zzasf zzasfVar = (zzasf) list;
        if (!z10) {
            while (i10 < zzasfVar.size()) {
                this.zza.zzj(i9, zzasfVar.zze(i10));
                i10++;
            }
            return;
        }
        zzaqt zzaqtVar2 = this.zza;
        zzaqtVar2.zzs(i9, 2);
        int i13 = 0;
        for (int i14 = 0; i14 < zzasfVar.size(); i14++) {
            zzasfVar.zze(i14);
            i13 += 8;
        }
        zzaqtVar2.zzu(i13);
        while (i10 < zzasfVar.size()) {
            zzaqtVar2.zzk(zzasfVar.zze(i10));
            i10++;
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzauh
    public final void zzo(int i9, float f3) throws IOException {
        this.zza.zzh(i9, Float.floatToRawIntBits(f3));
    }

    @Override // com.google.android.gms.internal.amapi.zzauh
    public final void zzp(int i9, List list, boolean z10) throws IOException {
        int i10 = 0;
        if (!(list instanceof zzarf)) {
            if (!z10) {
                while (i10 < list.size()) {
                    this.zza.zzh(i9, Float.floatToRawIntBits(((Float) list.get(i10)).floatValue()));
                    i10++;
                }
                return;
            }
            zzaqt zzaqtVar = this.zza;
            zzaqtVar.zzs(i9, 2);
            int i11 = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                ((Float) list.get(i12)).getClass();
                i11 += 4;
            }
            zzaqtVar.zzu(i11);
            while (i10 < list.size()) {
                zzaqtVar.zzi(Float.floatToRawIntBits(((Float) list.get(i10)).floatValue()));
                i10++;
            }
            return;
        }
        zzarf zzarfVar = (zzarf) list;
        if (!z10) {
            while (i10 < zzarfVar.size()) {
                this.zza.zzh(i9, Float.floatToRawIntBits(zzarfVar.zze(i10)));
                i10++;
            }
            return;
        }
        zzaqt zzaqtVar2 = this.zza;
        zzaqtVar2.zzs(i9, 2);
        int i13 = 0;
        for (int i14 = 0; i14 < zzarfVar.size(); i14++) {
            zzarfVar.zze(i14);
            i13 += 4;
        }
        zzaqtVar2.zzu(i13);
        while (i10 < zzarfVar.size()) {
            zzaqtVar2.zzi(Float.floatToRawIntBits(zzarfVar.zze(i10)));
            i10++;
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzauh
    public final void zzq(int i9, Object obj, zzate zzateVar) throws IOException {
        zzaqt zzaqtVar = this.zza;
        zzaqtVar.zzs(i9, 3);
        zzateVar.zzj((zzaps) obj, this);
        zzaqtVar.zzs(i9, 4);
    }

    @Override // com.google.android.gms.internal.amapi.zzauh
    public final void zzr(int i9, int i10) throws IOException {
        this.zza.zzl(i9, i10);
    }

    @Override // com.google.android.gms.internal.amapi.zzauh
    public final void zzs(int i9, List list, boolean z10) throws IOException {
        int i10 = 0;
        if (!(list instanceof zzarn)) {
            if (!z10) {
                while (i10 < list.size()) {
                    this.zza.zzl(i9, ((Integer) list.get(i10)).intValue());
                    i10++;
                }
                return;
            }
            zzaqt zzaqtVar = this.zza;
            zzaqtVar.zzs(i9, 2);
            int iZzz = 0;
            for (int i11 = 0; i11 < list.size(); i11++) {
                iZzz += zzaqt.zzz(((Integer) list.get(i11)).intValue());
            }
            zzaqtVar.zzu(iZzz);
            while (i10 < list.size()) {
                zzaqtVar.zzm(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return;
        }
        zzarn zzarnVar = (zzarn) list;
        if (!z10) {
            while (i10 < zzarnVar.size()) {
                this.zza.zzl(i9, zzarnVar.zze(i10));
                i10++;
            }
            return;
        }
        zzaqt zzaqtVar2 = this.zza;
        zzaqtVar2.zzs(i9, 2);
        int iZzz2 = 0;
        for (int i12 = 0; i12 < zzarnVar.size(); i12++) {
            iZzz2 += zzaqt.zzz(zzarnVar.zze(i12));
        }
        zzaqtVar2.zzu(iZzz2);
        while (i10 < zzarnVar.size()) {
            zzaqtVar2.zzm(zzarnVar.zze(i10));
            i10++;
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzauh
    public final void zzt(int i9, long j2) throws IOException {
        this.zza.zzv(i9, j2);
    }

    @Override // com.google.android.gms.internal.amapi.zzauh
    public final void zzu(int i9, List list, boolean z10) throws IOException {
        int i10 = 0;
        if (!(list instanceof zzasf)) {
            if (!z10) {
                while (i10 < list.size()) {
                    this.zza.zzv(i9, ((Long) list.get(i10)).longValue());
                    i10++;
                }
                return;
            }
            zzaqt zzaqtVar = this.zza;
            zzaqtVar.zzs(i9, 2);
            int iZzz = 0;
            for (int i11 = 0; i11 < list.size(); i11++) {
                iZzz += zzaqt.zzz(((Long) list.get(i11)).longValue());
            }
            zzaqtVar.zzu(iZzz);
            while (i10 < list.size()) {
                zzaqtVar.zzw(((Long) list.get(i10)).longValue());
                i10++;
            }
            return;
        }
        zzasf zzasfVar = (zzasf) list;
        if (!z10) {
            while (i10 < zzasfVar.size()) {
                this.zza.zzv(i9, zzasfVar.zze(i10));
                i10++;
            }
            return;
        }
        zzaqt zzaqtVar2 = this.zza;
        zzaqtVar2.zzs(i9, 2);
        int iZzz2 = 0;
        for (int i12 = 0; i12 < zzasfVar.size(); i12++) {
            iZzz2 += zzaqt.zzz(zzasfVar.zze(i12));
        }
        zzaqtVar2.zzu(iZzz2);
        while (i10 < zzasfVar.size()) {
            zzaqtVar2.zzw(zzasfVar.zze(i10));
            i10++;
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzauh
    public final void zzv(int i9, zzasj zzasjVar, Map map) throws IOException {
        for (Map.Entry entry : map.entrySet()) {
            zzaqt zzaqtVar = this.zza;
            zzaqtVar.zzs(i9, 2);
            zzaqtVar.zzu(zzask.zzb(zzasjVar, entry.getKey(), entry.getValue()));
            zzask.zze(zzaqtVar, zzasjVar, entry.getKey(), entry.getValue());
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzauh
    public final void zzw(int i9, Object obj, zzate zzateVar) throws IOException {
        zzaqt zzaqtVar = this.zza;
        zzaps zzapsVar = (zzaps) obj;
        zzaqtVar.zzs(i9, 2);
        zzaqtVar.zzu(zzapsVar.zzam(zzateVar));
        zzateVar.zzj(zzapsVar, this);
    }

    @Override // com.google.android.gms.internal.amapi.zzauh
    public final void zzx(int i9, Object obj) throws IOException {
        boolean z10 = obj instanceof zzaqj;
        zzaqt zzaqtVar = this.zza;
        if (z10) {
            zzaqtVar.zzp(i9, (zzaqj) obj);
        } else {
            zzaqtVar.zzo(i9, (zzasr) obj);
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzauh
    public final void zzy(int i9, int i10) throws IOException {
        this.zza.zzh(i9, i10);
    }

    @Override // com.google.android.gms.internal.amapi.zzauh
    public final void zzz(int i9, List list, boolean z10) throws IOException {
        int i10 = 0;
        if (!(list instanceof zzarn)) {
            if (!z10) {
                while (i10 < list.size()) {
                    this.zza.zzh(i9, ((Integer) list.get(i10)).intValue());
                    i10++;
                }
                return;
            }
            zzaqt zzaqtVar = this.zza;
            zzaqtVar.zzs(i9, 2);
            int i11 = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                ((Integer) list.get(i12)).getClass();
                i11 += 4;
            }
            zzaqtVar.zzu(i11);
            while (i10 < list.size()) {
                zzaqtVar.zzi(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return;
        }
        zzarn zzarnVar = (zzarn) list;
        if (!z10) {
            while (i10 < zzarnVar.size()) {
                this.zza.zzh(i9, zzarnVar.zze(i10));
                i10++;
            }
            return;
        }
        zzaqt zzaqtVar2 = this.zza;
        zzaqtVar2.zzs(i9, 2);
        int i13 = 0;
        for (int i14 = 0; i14 < zzarnVar.size(); i14++) {
            zzarnVar.zze(i14);
            i13 += 4;
        }
        zzaqtVar2.zzu(i13);
        while (i10 < zzarnVar.size()) {
            zzaqtVar2.zzi(zzarnVar.zze(i10));
            i10++;
        }
    }
}
