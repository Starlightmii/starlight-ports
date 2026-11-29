package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzaoa extends zzaoe {
    private static final zzaoe zza = new zzaoa();

    private zzaoa() {
    }

    public static zzaoe zzb() {
        return zza;
    }

    @Override // com.google.android.gms.internal.amapi.zzaoe
    public final int zza(zzaob zzaobVar, int i9, String str, int i10, int i11, int i12) throws zzaod {
        zzanw zzanwVarZza;
        char cCharAt = str.charAt(i12);
        zzall zzallVarZzg = zzall.zzg(str, i11, i12, (cCharAt & ' ') == 0);
        zzalk zzalkVarZzc = zzalk.zzc(cCharAt);
        int i13 = i12 + 1;
        if (zzalkVarZzc != null) {
            if (!zzallVarZzg.zzi(zzalkVarZzc)) {
                throw zzaod.zzc("invalid format specifier", str, i10, i13);
            }
            zzanwVarZza = zzany.zza(i9, zzalkVarZzc, zzallVarZzg);
        } else if (cCharAt == 't' || cCharAt == 'T') {
            if (!zzallVarZzg.zzl(160, false)) {
                throw zzaod.zzc("invalid format specification", str, i10, i13);
            }
            int i14 = i12 + 2;
            if (i14 > str.length()) {
                throw zzaod.zza("truncated format specifier", str, i10);
            }
            zzanu zzanuVarZzb = zzanu.zzb(str.charAt(i13));
            if (zzanuVarZzb == null) {
                throw zzaod.zza("illegal date/time conversion", str, i13);
            }
            zzanwVarZza = zzanv.zza(zzanuVarZzb, zzallVarZzg, i9);
            i13 = i14;
        } else {
            if (cCharAt != 'h' && cCharAt != 'H') {
                throw zzaod.zzc("invalid format specification", str, i10, i13);
            }
            if (!zzallVarZzg.zzl(160, false)) {
                throw zzaod.zzc("invalid format specification", str, i10, i13);
            }
            zzanwVarZza = new zzanz(zzallVarZzg, i9, zzallVarZzg);
        }
        zzaobVar.zzl(i10, i13, zzanwVarZza);
        return i13;
    }
}
