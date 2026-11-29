package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public abstract class zzaoe extends zzaoc {
    private static final String zza;

    static {
        String property;
        try {
            property = System.getProperty("line.separator");
            if (!property.matches("\\n|\\r(?:\\n)?")) {
                property = "\n";
            }
        } catch (SecurityException unused) {
        }
        zza = property;
    }

    public static int zze(String str, int i9) throws zzaod {
        while (i9 < str.length()) {
            int i10 = i9 + 1;
            if (str.charAt(i9) != '%') {
                i9 = i10;
            } else {
                if (i10 >= str.length()) {
                    throw zzaod.zzd("trailing unquoted '%' character", str, i9);
                }
                char cCharAt = str.charAt(i10);
                if (cCharAt != '%' && cCharAt != 'n') {
                    return i9;
                }
                i9 += 2;
            }
        }
        return -1;
    }

    public abstract int zza(zzaob zzaobVar, int i9, String str, int i10, int i11, int i12) throws zzaod;

    /* JADX WARN: Code duplicated, block: B:44:0x009a  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b7 A[LOOP:2: B:42:0x0094->B:47:0x00b7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:61:0x00ba A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.amapi.zzaoc
    public final void zzc(zzaob zzaobVar) throws zzaod {
        int i9;
        char cCharAt;
        int i10;
        int i11;
        int i12;
        int i13;
        String strZzk = zzaobVar.zzk();
        int iZze = zze(strZzk, 0);
        int i14 = 0;
        int i15 = -1;
        while (iZze >= 0) {
            int i16 = iZze + 1;
            int i17 = i16;
            int i18 = 0;
            while (true) {
                if (i17 >= strZzk.length()) {
                    throw zzaod.zzd("unterminated parameter", strZzk, iZze);
                }
                i9 = i17 + 1;
                cCharAt = strZzk.charAt(i17);
                char c = (char) (cCharAt - '0');
                if (c < '\n') {
                    i18 = (i18 * 10) + c;
                    if (i18 >= 1000000) {
                        throw zzaod.zzc("index too large", strZzk, iZze, i9);
                    }
                    i17 = i9;
                }
            }
            if (cCharAt != '$') {
                if (cCharAt != '<') {
                    i10 = i14;
                    i14++;
                    i11 = i16;
                } else {
                    if (i15 == -1) {
                        throw zzaod.zzc("invalid relative parameter", strZzk, iZze, i9);
                    }
                    if (i9 == strZzk.length()) {
                        throw zzaod.zzd("unterminated parameter", strZzk, iZze);
                    }
                    i12 = i17 + 2;
                    strZzk.charAt(i9);
                    i10 = i15;
                }
                i13 = i9 - 1;
                while (true) {
                    if (i13 < strZzk.length()) {
                        throw zzaod.zzd("unterminated parameter", strZzk, iZze);
                    }
                    if (((char) ((strZzk.charAt(i13) & (-33)) - 65)) < 26) {
                        break;
                    } else {
                        i13++;
                    }
                }
                iZze = zze(strZzk, zza(zzaobVar, i10, strZzk, iZze, i11, i13));
                i14 = i14;
                i15 = i10;
            } else {
                if (i17 - i16 == 0) {
                    throw zzaod.zzc("missing index", strZzk, iZze, i9);
                }
                if (strZzk.charAt(i16) == '0') {
                    throw zzaod.zzc("index has leading zero", strZzk, iZze, i9);
                }
                int i19 = i18 - 1;
                if (i9 == strZzk.length()) {
                    throw zzaod.zzd("unterminated parameter", strZzk, iZze);
                }
                i12 = i17 + 2;
                strZzk.charAt(i9);
                i10 = i19;
            }
            i11 = i9;
            i9 = i12;
            i13 = i9 - 1;
            while (true) {
                if (i13 < strZzk.length()) {
                    throw zzaod.zzd("unterminated parameter", strZzk, iZze);
                }
                if (((char) ((strZzk.charAt(i13) & (-33)) - 65)) < 26) {
                    break;
                } else {
                    i13++;
                }
            }
            iZze = zze(strZzk, zza(zzaobVar, i10, strZzk, iZze, i11, i13));
            i14 = i14;
            i15 = i10;
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzaoc
    public final void zzd(StringBuilder sb2, String str, int i9, int i10) {
        int i11 = i9;
        while (i9 < i10) {
            int i12 = i9 + 1;
            if (str.charAt(i9) == '%') {
                if (i12 == i10) {
                    break;
                }
                char cCharAt = str.charAt(i12);
                if (cCharAt == '%') {
                    sb2.append((CharSequence) str, i11, i12);
                } else if (cCharAt == 'n') {
                    sb2.append((CharSequence) str, i11, i9);
                    sb2.append(zza);
                }
                i11 = i9 + 2;
                i9 = i11;
            }
            i9 = i12;
        }
        if (i11 < i10) {
            sb2.append((CharSequence) str, i11, i10);
        }
    }
}
