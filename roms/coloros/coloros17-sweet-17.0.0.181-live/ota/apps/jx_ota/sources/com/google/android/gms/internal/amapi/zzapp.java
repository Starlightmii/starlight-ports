package com.google.android.gms.internal.amapi;

import androidx.view.e;
import dc.a;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import java.util.Objects;
import okio.Segment;

/* JADX INFO: loaded from: classes.dex */
public final class zzapp implements Closeable {
    private final Reader zzb;
    private long zzh;
    private int zzi;
    private String zzj;
    private int[] zzk;
    private String[] zzm;
    private int[] zzn;
    private final char[] zzc = new char[Segment.SHARE_MINIMUM];
    private int zzd = 0;
    private int zze = 0;
    private int zzf = 0;
    private int zzg = 0;
    int zza = 0;
    private int zzl = 1;

    static {
        zzapn.zza = new zzapo();
    }

    public zzapp(Reader reader) {
        int[] iArr = new int[32];
        this.zzk = iArr;
        iArr[0] = 6;
        this.zzm = new String[32];
        this.zzn = new int[32];
        Objects.requireNonNull(reader, "in == null");
        this.zzb = reader;
    }

    private final int zzo(boolean z10) throws IOException {
        int i9 = this.zzd;
        int i10 = this.zze;
        while (true) {
            if (i9 == i10) {
                this.zzd = i9;
                if (!zzv(1)) {
                    if (z10) {
                        throw new EOFException("End of input".concat(zzd()));
                    }
                    return -1;
                }
                i9 = this.zzd;
                i10 = this.zze;
            }
            int i11 = i9 + 1;
            char c = this.zzc[i9];
            if (c == '\n') {
                this.zzf++;
                this.zzg = i11;
            } else if (c != ' ' && c != '\r' && c != '\t') {
                if (c != '/') {
                    if (c != '#') {
                        this.zzd = i11;
                        return c;
                    }
                    this.zzd = i11;
                    throw zzp("Use JsonReader.setStrictness(Strictness.LENIENT) to accept malformed JSON");
                }
                this.zzd = i11;
                if (i11 == i10) {
                    this.zzd = i9;
                    boolean zZzv = zzv(2);
                    this.zzd++;
                    if (!zZzv) {
                        return 47;
                    }
                }
                throw zzp("Use JsonReader.setStrictness(Strictness.LENIENT) to accept malformed JSON");
            }
            i9 = i11;
        }
    }

    private final zzapq zzp(String str) throws zzapq {
        throw new zzapq(a.e(str, zzd(), "\nSee https://github.com/google/gson/blob/main/Troubleshooting.md#malformed-json"));
    }

    private final IllegalStateException zzq(String str) throws IOException {
        String str2;
        int iZzn = zzn();
        switch (zzn()) {
            case 1:
                str2 = "BEGIN_ARRAY";
                break;
            case 2:
                str2 = "END_ARRAY";
                break;
            case 3:
                str2 = "BEGIN_OBJECT";
                break;
            case 4:
                str2 = "END_OBJECT";
                break;
            case 5:
                str2 = "NAME";
                break;
            case 6:
                str2 = "STRING";
                break;
            case 7:
                str2 = "NUMBER";
                break;
            case 8:
                str2 = "BOOLEAN";
                break;
            case 9:
                str2 = "NULL";
                break;
            default:
                str2 = "END_DOCUMENT";
                break;
        }
        StringBuilder sbL = a.l("Expected ", str, " but was ", str2, zzd());
        sbL.append("\nSee ");
        sbL.append("https://github.com/google/gson/blob/main/Troubleshooting.md#".concat(iZzn == 9 ? "adapter-not-null-safe" : "unexpected-json-structure"));
        return new IllegalStateException(sbL.toString());
    }

    private final String zzr(boolean z10) {
        StringBuilder sb2 = new StringBuilder("$");
        for (int i9 = 0; i9 < this.zzl; i9++) {
            int i10 = this.zzk[i9];
            switch (i10) {
                case 1:
                case 2:
                    int i11 = this.zzn[i9];
                    sb2.append('[');
                    sb2.append(i11);
                    sb2.append(']');
                    break;
                case 3:
                case 4:
                case 5:
                    sb2.append('.');
                    String str = this.zzm[i9];
                    if (str != null) {
                        sb2.append(str);
                    }
                    break;
                case 6:
                case 7:
                case 8:
                    break;
                default:
                    throw new AssertionError(e.f(i10, "Unknown scope value: "));
            }
        }
        return sb2.toString();
    }

    private final String zzs(char c) throws IOException {
        char[] cArr;
        int i9;
        StringBuilder sb2 = null;
        do {
            int i10 = this.zzd;
            int i11 = this.zze;
            int i12 = i10;
            while (true) {
                cArr = this.zzc;
                if (i10 < i11) {
                    int i13 = i10 + 1;
                    char c4 = cArr[i10];
                    if (c4 == c) {
                        int i14 = (i13 - i12) - 1;
                        this.zzd = i13;
                        if (sb2 == null) {
                            return new String(cArr, i12, i14);
                        }
                        sb2.append(cArr, i12, i14);
                        return sb2.toString();
                    }
                    char c6 = '\n';
                    if (c4 == '\\') {
                        int i15 = i13 - i12;
                        int i16 = i15 - 1;
                        this.zzd = i13;
                        if (sb2 == null) {
                            sb2 = new StringBuilder(Math.max(i15 + i15, 16));
                        }
                        sb2.append(cArr, i12, i16);
                        if (this.zzd == this.zze && !zzv(1)) {
                            throw zzp("Unterminated escape sequence");
                        }
                        int i17 = this.zzd;
                        int i18 = i17 + 1;
                        this.zzd = i18;
                        char c10 = cArr[i17];
                        if (c10 != '\n') {
                            if (c10 != '\"' && c10 != '\'' && c10 != '/' && c10 != '\\') {
                                if (c10 == 'b') {
                                    c6 = '\b';
                                } else if (c10 == 'f') {
                                    c6 = '\f';
                                } else if (c10 != 'n') {
                                    if (c10 == 'r') {
                                        c6 = '\r';
                                    } else if (c10 == 't') {
                                        c6 = '\t';
                                    } else {
                                        if (c10 != 'u') {
                                            throw zzp("Invalid escape sequence");
                                        }
                                        if (i17 + 5 > this.zze && !zzv(4)) {
                                            throw zzp("Unterminated escape sequence");
                                        }
                                        int i19 = this.zzd;
                                        int i20 = i19 + 4;
                                        int i21 = 0;
                                        while (i19 < i20) {
                                            int i22 = i21 << 4;
                                            char c11 = cArr[i19];
                                            if (c11 >= '0' && c11 <= '9') {
                                                i9 = c11 - '0';
                                            } else if (c11 >= 'a' && c11 <= 'f') {
                                                i9 = c11 - 'W';
                                            } else {
                                                if (c11 < 'A' || c11 > 'F') {
                                                    throw zzp("Malformed Unicode escape \\u".concat(new String(cArr, this.zzd, 4)));
                                                }
                                                i9 = c11 - '7';
                                            }
                                            i21 = i9 + i22;
                                            i19++;
                                        }
                                        this.zzd += 4;
                                        c6 = (char) i21;
                                    }
                                }
                            }
                            sb2.append(c6);
                            i12 = this.zzd;
                            i11 = this.zze;
                            i10 = i12;
                        } else {
                            this.zzf++;
                            this.zzg = i18;
                        }
                        c6 = c10;
                        sb2.append(c6);
                        i12 = this.zzd;
                        i11 = this.zze;
                        i10 = i12;
                    } else {
                        if (c4 == '\n') {
                            this.zzf++;
                            this.zzg = i13;
                        }
                        i10 = i13;
                    }
                }
            }
            int i23 = i10 - i12;
            if (sb2 == null) {
                sb2 = new StringBuilder(Math.max(i23 + i23, 16));
            }
            sb2.append(cArr, i12, i23);
            this.zzd = i10;
        } while (zzv(1));
        throw zzp("Unterminated string");
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0080  */
    /* JADX WARN: Code duplicated, block: B:48:0x008a  */
    private final String zzt() throws IOException {
        String string;
        int i9 = 0;
        StringBuilder sb2 = null;
        do {
            int i10 = 0;
            while (true) {
                int i11 = this.zzd + i10;
                if (i11 < this.zze) {
                    char c = this.zzc[i11];
                    if (c != '\t' && c != '\n' && c != '\f' && c != '\r' && c != ' ') {
                        if (c != '#') {
                            if (c != ',') {
                                if (c != '/' && c != '=') {
                                    if (c != '{' && c != '}' && c != ':') {
                                        if (c != ';') {
                                            switch (c) {
                                                case '[':
                                                case ']':
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i10++;
                                                    break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        throw zzp("Use JsonReader.setStrictness(Strictness.LENIENT) to accept malformed JSON");
                    }
                    i9 = i10;
                } else if (i10 >= 1024) {
                    if (sb2 == null) {
                        sb2 = new StringBuilder(Math.max(i10, 16));
                    }
                    sb2.append(this.zzc, this.zzd, i10);
                    this.zzd += i10;
                } else if (!zzv(i10 + 1)) {
                    i9 = i10;
                }
                if (sb2 == null) {
                    string = new String(this.zzc, this.zzd, i9);
                } else {
                    sb2.append(this.zzc, this.zzd, i9);
                    string = sb2.toString();
                }
                this.zzd += i9;
                return string;
            }
        } while (zzv(1));
        if (sb2 == null) {
            string = new String(this.zzc, this.zzd, i9);
        } else {
            sb2.append(this.zzc, this.zzd, i9);
            string = sb2.toString();
        }
        this.zzd += i9;
        return string;
    }

    private final void zzu(int i9) throws zzapq {
        int i10 = this.zzl;
        if (i10 - 1 >= 1280) {
            throw new zzapq(e.D("Nesting limit 1280 reached", zzd()));
        }
        int[] iArr = this.zzk;
        if (i10 == iArr.length) {
            int i11 = i10 + i10;
            this.zzk = Arrays.copyOf(iArr, i11);
            this.zzn = Arrays.copyOf(this.zzn, i11);
            this.zzm = (String[]) Arrays.copyOf(this.zzm, i11);
        }
        int[] iArr2 = this.zzk;
        int i12 = this.zzl;
        this.zzl = i12 + 1;
        iArr2[i12] = i9;
    }

    private final boolean zzv(int i9) throws IOException {
        int i10;
        int i11 = this.zzg;
        int i12 = this.zzd;
        this.zzg = i11 - i12;
        char[] cArr = this.zzc;
        int i13 = this.zze;
        if (i13 != i12) {
            int i14 = i13 - i12;
            this.zze = i14;
            System.arraycopy(cArr, i12, cArr, 0, i14);
        } else {
            this.zze = 0;
        }
        this.zzd = 0;
        do {
            Reader reader = this.zzb;
            int i15 = this.zze;
            int i16 = reader.read(cArr, i15, 1024 - i15);
            if (i16 == -1) {
                return false;
            }
            i10 = this.zze + i16;
            this.zze = i10;
            if (this.zzf == 0 && this.zzg == 0 && i10 > 0 && cArr[0] == 65279) {
                this.zzd++;
                this.zzg = 1;
                i9++;
            }
        } while (i10 < i9);
        return true;
    }

    private final boolean zzw(char c) throws IOException {
        if (c == '\t' || c == '\n' || c == '\f' || c == '\r' || c == ' ') {
            return false;
        }
        if (c != '#') {
            if (c == ',') {
                return false;
            }
            if (c != '/' && c != '=') {
                if (c == '{' || c == '}' || c == ':') {
                    return false;
                }
                if (c != ';') {
                    switch (c) {
                        case '[':
                        case ']':
                            return false;
                        case '\\':
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        throw zzp("Use JsonReader.setStrictness(Strictness.LENIENT) to accept malformed JSON");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.zza = 0;
        this.zzk[0] = 8;
        this.zzl = 1;
        this.zzb.close();
    }

    public final String toString() {
        return "zzapp".concat(zzd());
    }

    public final double zza() throws IOException {
        int iZzb = this.zza;
        if (iZzb == 0) {
            iZzb = zzb();
        }
        if (iZzb == 15) {
            this.zza = 0;
            int[] iArr = this.zzn;
            int i9 = this.zzl - 1;
            iArr[i9] = iArr[i9] + 1;
            return this.zzh;
        }
        if (iZzb == 16) {
            char[] cArr = this.zzc;
            int i10 = this.zzd;
            int i11 = this.zzi;
            this.zzj = new String(cArr, i10, i11);
            this.zzd = i10 + i11;
        } else if (iZzb == 8 || iZzb == 9) {
            this.zzj = zzs(iZzb == 8 ? '\'' : '\"');
        } else if (iZzb == 10) {
            this.zzj = zzt();
        } else if (iZzb != 11) {
            throw zzq("a double");
        }
        this.zza = 11;
        double d = Double.parseDouble(this.zzj);
        if (Double.isNaN(d) || Double.isInfinite(d)) {
            throw zzp("JSON forbids NaN and infinities: " + d);
        }
        this.zzj = null;
        this.zza = 0;
        int[] iArr2 = this.zzn;
        int i12 = this.zzl - 1;
        iArr2[i12] = iArr2[i12] + 1;
        return d;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0149  */
    /* JADX WARN: Code duplicated, block: B:103:0x014d  */
    /* JADX WARN: Code duplicated, block: B:144:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:145:0x01be  */
    /* JADX WARN: Code duplicated, block: B:147:0x01c4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:148:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:150:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:153:0x01d0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:155:0x01d3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:160:0x01e3 A[DONT_INVERT, PHI: r9
      0x01e3: PHI (r9v17 char) = (r9v7 char), (r9v18 char) binds: [B:143:0x01ba, B:149:0x01c8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:161:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:175:0x0207  */
    /* JADX WARN: Code duplicated, block: B:177:0x020e  */
    /* JADX WARN: Code duplicated, block: B:180:0x0213  */
    /* JADX WARN: Code duplicated, block: B:185:0x0225 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:186:0x0226  */
    /* JADX WARN: Code duplicated, block: B:188:0x0230  */
    /* JADX WARN: Code duplicated, block: B:190:0x0237  */
    /* JADX WARN: Code duplicated, block: B:192:0x023c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:241:0x0130 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:242:0x0130 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:243:0x01ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x011b  */
    /* JADX WARN: Code duplicated, block: B:92:0x012c  */
    /* JADX WARN: Code duplicated, block: B:95:0x0133  */
    /* JADX WARN: Code duplicated, block: B:98:0x013d  */
    /* JADX WARN: Code duplicated, block: B:99:0x0141 A[PHI: r1 r4
      0x0141: PHI (r1v34 int) = (r1v33 int), (r1v48 int) binds: [B:91:0x012a, B:98:0x013d] A[DONT_GENERATE, DONT_INLINE]
      0x0141: PHI (r4v7 int) = (r4v6 int), (r4v19 int) binds: [B:91:0x012a, B:98:0x013d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x01d0, code lost:
    
        if (r3 == false) goto L157;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int zzb() throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 689
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.amapi.zzapp.zzb():int");
    }

    public final String zzc() {
        return zzr(false);
    }

    public final String zzd() {
        int i9 = this.zzf + 1;
        int i10 = this.zzd - this.zzg;
        String strZzr = zzr(false);
        StringBuilder sbR = e.r(i9, " at line ", " column ");
        sbR.append(i10 + 1);
        sbR.append(" path ");
        sbR.append(strZzr);
        return sbR.toString();
    }

    public final String zze() throws IOException {
        String strZzs;
        int iZzb = this.zza;
        if (iZzb == 0) {
            iZzb = zzb();
        }
        if (iZzb == 14) {
            strZzs = zzt();
        } else if (iZzb == 12) {
            strZzs = zzs('\'');
        } else {
            if (iZzb != 13) {
                throw zzq("a name");
            }
            strZzs = zzs('\"');
        }
        this.zza = 0;
        this.zzm[this.zzl - 1] = strZzs;
        return strZzs;
    }

    public final String zzf() throws IOException {
        String string;
        int iZzb = this.zza;
        if (iZzb == 0) {
            iZzb = zzb();
        }
        if (iZzb == 10) {
            string = zzt();
        } else if (iZzb == 8) {
            string = zzs('\'');
        } else if (iZzb == 9) {
            string = zzs('\"');
        } else if (iZzb == 11) {
            string = this.zzj;
            this.zzj = null;
        } else if (iZzb == 15) {
            string = Long.toString(this.zzh);
        } else {
            if (iZzb != 16) {
                throw zzq("a string");
            }
            String str = new String(this.zzc, this.zzd, this.zzi);
            this.zzd += this.zzi;
            string = str;
        }
        this.zza = 0;
        int[] iArr = this.zzn;
        int i9 = this.zzl - 1;
        iArr[i9] = iArr[i9] + 1;
        return string;
    }

    public final void zzg() throws IOException {
        int iZzb = this.zza;
        if (iZzb == 0) {
            iZzb = zzb();
        }
        if (iZzb != 3) {
            throw zzq("BEGIN_ARRAY");
        }
        zzu(1);
        this.zzn[this.zzl - 1] = 0;
        this.zza = 0;
    }

    public final void zzh() throws IOException {
        int iZzb = this.zza;
        if (iZzb == 0) {
            iZzb = zzb();
        }
        if (iZzb != 1) {
            throw zzq("BEGIN_OBJECT");
        }
        zzu(3);
        this.zza = 0;
    }

    public final void zzi() throws IOException {
        int iZzb = this.zza;
        if (iZzb == 0) {
            iZzb = zzb();
        }
        if (iZzb != 4) {
            throw zzq("END_ARRAY");
        }
        int i9 = this.zzl;
        this.zzl = i9 - 1;
        int[] iArr = this.zzn;
        int i10 = i9 - 2;
        iArr[i10] = iArr[i10] + 1;
        this.zza = 0;
    }

    public final void zzj() throws IOException {
        int iZzb = this.zza;
        if (iZzb == 0) {
            iZzb = zzb();
        }
        if (iZzb != 2) {
            throw zzq("END_OBJECT");
        }
        int i9 = this.zzl;
        int i10 = i9 - 1;
        this.zzl = i10;
        this.zzm[i10] = null;
        int[] iArr = this.zzn;
        int i11 = i9 - 2;
        iArr[i11] = iArr[i11] + 1;
        this.zza = 0;
    }

    public final void zzk() throws IOException {
        int iZzb = this.zza;
        if (iZzb == 0) {
            iZzb = zzb();
        }
        if (iZzb != 7) {
            throw zzq("null");
        }
        this.zza = 0;
        int[] iArr = this.zzn;
        int i9 = this.zzl - 1;
        iArr[i9] = iArr[i9] + 1;
    }

    public final boolean zzl() throws IOException {
        int iZzb = this.zza;
        if (iZzb == 0) {
            iZzb = zzb();
        }
        return (iZzb == 2 || iZzb == 4 || iZzb == 17) ? false : true;
    }

    public final boolean zzm() throws IOException {
        int iZzb = this.zza;
        if (iZzb == 0) {
            iZzb = zzb();
        }
        if (iZzb == 5) {
            this.zza = 0;
            int[] iArr = this.zzn;
            int i9 = this.zzl - 1;
            iArr[i9] = iArr[i9] + 1;
            return true;
        }
        if (iZzb != 6) {
            throw zzq("a boolean");
        }
        this.zza = 0;
        int[] iArr2 = this.zzn;
        int i10 = this.zzl - 1;
        iArr2[i10] = iArr2[i10] + 1;
        return false;
    }

    public final int zzn() throws IOException {
        int iZzb = this.zza;
        if (iZzb == 0) {
            iZzb = zzb();
        }
        switch (iZzb) {
            case 1:
                return 3;
            case 2:
                return 4;
            case 3:
                return 1;
            case 4:
                return 2;
            case 5:
            case 6:
                return 8;
            case 7:
                return 9;
            case 8:
            case 9:
            case 10:
            case 11:
                return 6;
            case 12:
            case 13:
            case 14:
                return 5;
            case 15:
            case 16:
                return 7;
            default:
                return 10;
        }
    }
}
