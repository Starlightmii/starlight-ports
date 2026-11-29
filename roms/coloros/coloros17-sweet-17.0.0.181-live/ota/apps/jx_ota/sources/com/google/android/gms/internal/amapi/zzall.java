package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzall {
    private static final long zza;
    private static final zzall zzb;
    private final int zzc;
    private final int zzd;
    private final int zze;

    static {
        long jCharAt = 0;
        for (int i9 = 0; i9 < 7; i9++) {
            jCharAt |= (((long) i9) + 1) << ((int) (((long) (" #(+,-0".charAt(i9) - ' ')) * 3));
        }
        zza = jCharAt;
        zzb = new zzall(0, -1, -1);
    }

    private zzall(int i9, int i10, int i11) {
        this.zzc = i9;
        this.zzd = i10;
        this.zze = i11;
    }

    public static int zzd(String str, boolean z10) {
        int i9 = true != z10 ? 0 : 128;
        for (int i10 = 0; i10 < str.length(); i10++) {
            int iZzm = zzm(str.charAt(i10));
            if (iZzm < 0) {
                throw new IllegalArgumentException("invalid flags: ".concat(str));
            }
            i9 |= 1 << iZzm;
        }
        return i9;
    }

    public static zzall zzf() {
        return zzb;
    }

    public static zzall zzg(String str, int i9, int i10, boolean z10) throws zzaod {
        if (i9 == i10 && !z10) {
            return zzb;
        }
        int i11 = true != z10 ? 0 : 128;
        while (i9 != i10) {
            int i12 = i9 + 1;
            char cCharAt = str.charAt(i9);
            if (cCharAt < ' ' || cCharAt > '0') {
                if (cCharAt > '9') {
                    throw zzaod.zza("invalid flag", str, i9);
                }
                int i13 = cCharAt - '0';
                while (i12 != i10) {
                    int i14 = i12 + 1;
                    char cCharAt2 = str.charAt(i12);
                    if (cCharAt2 == '.') {
                        return new zzall(i11, i13, zzn(str, i14, i10));
                    }
                    char c = (char) (cCharAt2 - '0');
                    if (c >= '\n') {
                        throw zzaod.zza("invalid width character", str, i12);
                    }
                    i13 = (i13 * 10) + c;
                    if (i13 > 999999) {
                        throw zzaod.zzc("width too large", str, i9, i10);
                    }
                    i12 = i14;
                }
                return new zzall(i11, i13, -1);
            }
            int iZzm = zzm(cCharAt);
            if (iZzm < 0) {
                if (cCharAt == '.') {
                    return new zzall(i11, -1, zzn(str, i12, i10));
                }
                throw zzaod.zza("invalid flag", str, i9);
            }
            int i15 = 1 << iZzm;
            if ((i11 & i15) != 0) {
                throw zzaod.zza("repeated flag", str, i9);
            }
            i11 |= i15;
            i9 = i12;
        }
        return new zzall(i11, -1, -1);
    }

    private static int zzm(char c) {
        return ((int) ((zza >>> ((c - ' ') * 3)) & 7)) - 1;
    }

    private static int zzn(String str, int i9, int i10) throws zzaod {
        if (i9 == i10) {
            throw zzaod.zza("missing precision", str, i9 - 1);
        }
        int i11 = 0;
        for (int i12 = i9; i12 < i10; i12++) {
            char cCharAt = (char) (str.charAt(i12) - '0');
            if (cCharAt >= '\n') {
                throw zzaod.zza("invalid precision character", str, i12);
            }
            i11 = (i11 * 10) + cCharAt;
            if (i11 > 999999) {
                throw zzaod.zzc("precision too large", str, i9, i10);
            }
        }
        if (i11 != 0) {
            return i11;
        }
        if (i10 == i9 + 1) {
            return 0;
        }
        throw zzaod.zzc("invalid precision", str, i9, i10);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzall) {
            zzall zzallVar = (zzall) obj;
            if (zzallVar.zzc == this.zzc && zzallVar.zzd == this.zzd && zzallVar.zze == this.zze) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((this.zzc * 31) + this.zzd) * 31) + this.zze;
    }

    public final int zza() {
        return this.zzc;
    }

    public final int zzb() {
        return this.zze;
    }

    public final int zzc() {
        return this.zzd;
    }

    public final zzall zze(int i9, boolean z10, boolean z11) {
        if (!zzj()) {
            int i10 = this.zzc;
            int i11 = i10 & 128;
            if (i11 == 0) {
                return zzb;
            }
            if (i11 != i10 || this.zzd != -1 || this.zze != -1) {
                return new zzall(i11, -1, -1);
            }
        }
        return this;
    }

    public final StringBuilder zzh(StringBuilder sb2) {
        if (!zzj()) {
            int i9 = this.zzc;
            int i10 = 0;
            while (true) {
                int i11 = i9 & (-129);
                int i12 = 1 << i10;
                if (i12 > i11) {
                    break;
                }
                if ((i11 & i12) != 0) {
                    sb2.append(" #(+,-0".charAt(i10));
                }
                i10++;
            }
            int i13 = this.zzd;
            if (i13 != -1) {
                sb2.append(i13);
            }
            int i14 = this.zze;
            if (i14 != -1) {
                sb2.append('.');
                sb2.append(i14);
            }
        }
        return sb2;
    }

    public final boolean zzi(zzalk zzalkVar) {
        return zzl(zzalkVar.zzb(), zzalkVar.zzd().zza());
    }

    public final boolean zzj() {
        return this == zzb;
    }

    public final boolean zzk() {
        return (this.zzc & 128) != 0;
    }

    public final boolean zzl(int i9, boolean z10) {
        int i10;
        if (zzj()) {
            return true;
        }
        int i11 = this.zzc;
        if (((~i9) & i11) != 0) {
            return false;
        }
        if (z10 || this.zze == -1) {
            return ((i11 & 9) == 9 || (i10 = i11 & 96) == 96 || (i10 != 0 && this.zzd == -1)) ? false : true;
        }
        return false;
    }
}
