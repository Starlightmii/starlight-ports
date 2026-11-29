package com.google.android.gms.internal.amapi;

import androidx.view.e;
import com.allawn.cryptography.util.cbor.CborTagType;
import dc.a;
import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import okio.Segment;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
final class zzasu<T> implements zzate<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzatz.zzg();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzasr zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final int[] zzj;
    private final int zzk;
    private final int zzl;
    private final zzats zzm;
    private final zzaqz zzn;

    private zzasu(int[] iArr, Object[] objArr, int i9, int i10, zzasr zzasrVar, boolean z10, int[] iArr2, int i11, int i12, zzasw zzaswVar, zzasd zzasdVar, zzats zzatsVar, zzaqz zzaqzVar, zzasm zzasmVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i9;
        this.zzf = i10;
        this.zzi = zzasrVar instanceof zzarm;
        boolean z11 = false;
        if (zzaqzVar != null && (zzasrVar instanceof zzarj)) {
            z11 = true;
        }
        this.zzh = z11;
        this.zzj = iArr2;
        this.zzk = i11;
        this.zzl = i12;
        this.zzm = zzatsVar;
        this.zzn = zzaqzVar;
        this.zzg = zzasrVar;
    }

    private static Field zzA(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException e3) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String string = Arrays.toString(declaredFields);
            StringBuilder sbL = a.l("Field ", str, " for ", name, " not found. Known fields are ");
            sbL.append(string);
            throw new RuntimeException(sbL.toString(), e3);
        }
    }

    private static void zzB(Object obj) {
        if (!zzO(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    private final void zzC(Object obj, Object obj2, int i9) {
        if (zzL(obj2, i9)) {
            int iZzs = zzs(i9) & 1048575;
            Unsafe unsafe = zzb;
            long j2 = iZzs;
            Object object = unsafe.getObject(obj2, j2);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i9] + " is present but null: " + obj2.toString());
            }
            zzate zzateVarZzv = zzv(i9);
            if (!zzL(obj, i9)) {
                if (zzO(object)) {
                    Object objZze = zzateVarZzv.zze();
                    zzateVarZzv.zzg(objZze, object);
                    unsafe.putObject(obj, j2, objZze);
                } else {
                    unsafe.putObject(obj, j2, object);
                }
                zzF(obj, i9);
                return;
            }
            Object object2 = unsafe.getObject(obj, j2);
            if (!zzO(object2)) {
                Object objZze2 = zzateVarZzv.zze();
                zzateVarZzv.zzg(objZze2, object2);
                unsafe.putObject(obj, j2, objZze2);
                object2 = objZze2;
            }
            zzateVarZzv.zzg(object2, object);
        }
    }

    private final void zzD(Object obj, Object obj2, int i9) {
        int[] iArr = this.zzc;
        int i10 = iArr[i9];
        if (zzQ(obj2, i10, i9)) {
            int iZzs = zzs(i9) & 1048575;
            Unsafe unsafe = zzb;
            long j2 = iZzs;
            Object object = unsafe.getObject(obj2, j2);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i9] + " is present but null: " + obj2.toString());
            }
            zzate zzateVarZzv = zzv(i9);
            if (!zzQ(obj, i10, i9)) {
                if (zzO(object)) {
                    Object objZze = zzateVarZzv.zze();
                    zzateVarZzv.zzg(objZze, object);
                    unsafe.putObject(obj, j2, objZze);
                } else {
                    unsafe.putObject(obj, j2, object);
                }
                zzG(obj, i10, i9);
                return;
            }
            Object object2 = unsafe.getObject(obj, j2);
            if (!zzO(object2)) {
                Object objZze2 = zzateVarZzv.zze();
                zzateVarZzv.zzg(objZze2, object2);
                unsafe.putObject(obj, j2, objZze2);
                object2 = objZze2;
            }
            zzateVarZzv.zzg(object2, object);
        }
    }

    private final void zzE(Object obj, int i9, zzatd zzatdVar) throws IOException {
        long j2 = i9 & 1048575;
        if (zzK(i9)) {
            zzatz.zzs(obj, j2, zzatdVar.zzs());
        } else if (this.zzi) {
            zzatz.zzs(obj, j2, zzatdVar.zzr());
        } else {
            zzatz.zzs(obj, j2, zzatdVar.zzp());
        }
    }

    private final void zzF(Object obj, int i9) {
        int iZzp = zzp(i9);
        long j2 = 1048575 & iZzp;
        if (j2 == 1048575) {
            return;
        }
        zzatz.zzq(obj, j2, (1 << (iZzp >>> 20)) | zzatz.zzc(obj, j2));
    }

    private final void zzG(Object obj, int i9, int i10) {
        zzatz.zzq(obj, zzp(i10) & 1048575, i9);
    }

    private final void zzH(Object obj, int i9, Object obj2) {
        zzb.putObject(obj, zzs(i9) & 1048575, obj2);
        zzF(obj, i9);
    }

    private final void zzI(Object obj, int i9, int i10, Object obj2) {
        zzb.putObject(obj, zzs(i10) & 1048575, obj2);
        zzG(obj, i9, i10);
    }

    private final boolean zzJ(Object obj, Object obj2, int i9) {
        return zzL(obj, i9) == zzL(obj2, i9);
    }

    private static boolean zzK(int i9) {
        return (i9 & 536870912) != 0;
    }

    private final boolean zzL(Object obj, int i9) {
        int iZzp = zzp(i9);
        long j2 = iZzp & 1048575;
        if (j2 != 1048575) {
            return ((1 << (iZzp >>> 20)) & zzatz.zzc(obj, j2)) != 0;
        }
        int iZzs = zzs(i9);
        long j3 = iZzs & 1048575;
        switch (zzr(iZzs)) {
            case 0:
                return Double.doubleToRawLongBits(zzatz.zza(obj, j3)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzatz.zzb(obj, j3)) != 0;
            case 2:
                return zzatz.zzd(obj, j3) != 0;
            case 3:
                return zzatz.zzd(obj, j3) != 0;
            case 4:
                return zzatz.zzc(obj, j3) != 0;
            case 5:
                return zzatz.zzd(obj, j3) != 0;
            case 6:
                return zzatz.zzc(obj, j3) != 0;
            case 7:
                return zzatz.zzw(obj, j3);
            case 8:
                Object objZzf = zzatz.zzf(obj, j3);
                if (objZzf instanceof String) {
                    return !((String) objZzf).isEmpty();
                }
                if (objZzf instanceof zzaqj) {
                    return !zzaqj.zza.equals(objZzf);
                }
                return zzR();
            case 9:
                return zzatz.zzf(obj, j3) != null;
            case 10:
                return !zzaqj.zza.equals(zzatz.zzf(obj, j3));
            case 11:
                return zzatz.zzc(obj, j3) != 0;
            case 12:
                return zzatz.zzc(obj, j3) != 0;
            case 13:
                return zzatz.zzc(obj, j3) != 0;
            case 14:
                return zzatz.zzd(obj, j3) != 0;
            case 15:
                return zzatz.zzc(obj, j3) != 0;
            case 16:
                return zzatz.zzd(obj, j3) != 0;
            case 17:
                return zzatz.zzf(obj, j3) != null;
            default:
                return zzR();
        }
    }

    private final boolean zzM(Object obj, int i9, int i10, int i11, int i12) {
        if (i10 == 1048575) {
            return zzL(obj, i9);
        }
        return (i11 & i12) != 0;
    }

    private static boolean zzN(Object obj, int i9, zzate zzateVar) {
        return zzateVar.zzl(zzatz.zzf(obj, i9 & 1048575));
    }

    private static boolean zzO(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzarm) {
            return ((zzarm) obj).zzaK();
        }
        return true;
    }

    private final boolean zzP(Object obj, Object obj2, int i9) {
        long jZzp = zzp(i9) & 1048575;
        return zzatz.zzc(obj, jZzp) == zzatz.zzc(obj2, jZzp);
    }

    private final boolean zzQ(Object obj, int i9, int i10) {
        return zzatz.zzc(obj, (long) (zzp(i10) & 1048575)) == i9;
    }

    private boolean zzR() {
        throw new IllegalArgumentException();
    }

    private static final int zzS(byte[] bArr, int i9, int i10, zzauf zzaufVar, Class cls, zzapx zzapxVar) throws IOException {
        int i11;
        zzauf zzaufVar2 = zzauf.zza;
        switch (zzaufVar.ordinal()) {
            case 0:
                i11 = i9 + 8;
                zzapxVar.zzc = Double.valueOf(Double.longBitsToDouble(zzapy.zzp(bArr, i9)));
                break;
            case 1:
                i11 = i9 + 4;
                zzapxVar.zzc = Float.valueOf(Float.intBitsToFloat(zzapy.zzb(bArr, i9)));
                break;
            case 2:
            case 3:
                int iZzl = zzapy.zzl(bArr, i9, zzapxVar);
                zzapxVar.zzc = Long.valueOf(zzapxVar.zzb);
                return iZzl;
            case 4:
            case 12:
            case 13:
                int iZzi = zzapy.zzi(bArr, i9, zzapxVar);
                zzapxVar.zzc = Integer.valueOf(zzapxVar.zza);
                return iZzi;
            case 5:
            case 15:
                i11 = i9 + 8;
                zzapxVar.zzc = Long.valueOf(zzapy.zzp(bArr, i9));
                break;
            case 6:
            case 14:
                i11 = i9 + 4;
                zzapxVar.zzc = Integer.valueOf(zzapy.zzb(bArr, i9));
                break;
            case 7:
                int iZzl2 = zzapy.zzl(bArr, i9, zzapxVar);
                zzapxVar.zzc = Boolean.valueOf(zzapxVar.zzb != 0);
                return iZzl2;
            case 8:
                return zzapy.zzg(bArr, i9, zzapxVar);
            case 9:
            default:
                throw new RuntimeException("unsupported field type.");
            case 10:
                return zzapy.zzd(zzata.zza().zzb(cls), bArr, i9, i10, zzapxVar);
            case 11:
                return zzapy.zza(bArr, i9, zzapxVar);
            case 16:
                int iZzi2 = zzapy.zzi(bArr, i9, zzapxVar);
                zzapxVar.zzc = Integer.valueOf(zzaqo.zzH(zzapxVar.zza));
                return iZzi2;
            case 17:
                int iZzl3 = zzapy.zzl(bArr, i9, zzapxVar);
                zzapxVar.zzc = Long.valueOf(zzaqo.zzJ(zzapxVar.zzb));
                return iZzl3;
        }
        return i11;
    }

    private static final void zzT(int i9, Object obj, zzauh zzauhVar) throws IOException {
        if (obj instanceof String) {
            zzauhVar.zzH(i9, (String) obj);
        } else {
            zzauhVar.zzd(i9, (zzaqj) obj);
        }
    }

    public static zzatt zzd(Object obj) {
        zzarm zzarmVar = (zzarm) obj;
        zzatt zzattVar = zzarmVar.zzc;
        if (zzattVar != zzatt.zzc()) {
            return zzattVar;
        }
        zzatt zzattVarZzf = zzatt.zzf();
        zzarmVar.zzc = zzattVarZzf;
        return zzattVarZzf;
    }

    /* JADX WARN: Code duplicated, block: B:124:0x0257  */
    /* JADX WARN: Code duplicated, block: B:125:0x025a  */
    /* JADX WARN: Code duplicated, block: B:128:0x0277  */
    /* JADX WARN: Code duplicated, block: B:130:0x027b  */
    /* JADX WARN: Code duplicated, block: B:169:0x033e  */
    /* JADX WARN: Code duplicated, block: B:184:0x038d  */
    public static zzasu zzm(Class cls, zzaso zzasoVar, zzasw zzaswVar, zzasd zzasdVar, zzats zzatsVar, zzaqz zzaqzVar, zzasm zzasmVar) {
        int i9;
        int iCharAt;
        int iCharAt2;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int[] iArr;
        int i15;
        char cCharAt;
        int i16;
        int i17;
        char cCharAt2;
        int i18;
        char cCharAt3;
        int i19;
        char cCharAt4;
        int i20;
        char cCharAt5;
        int i21;
        char cCharAt6;
        int i22;
        char cCharAt7;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i28;
        int i29;
        Field fieldZzA;
        int i30;
        char cCharAt8;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        Object obj;
        Field fieldZzA2;
        int i36;
        Object obj2;
        Field fieldZzA3;
        int i37;
        char cCharAt9;
        int i38;
        char cCharAt10;
        int i39;
        char cCharAt11;
        int i40;
        char cCharAt12;
        if (!(zzasoVar instanceof zzatc)) {
            throw null;
        }
        zzatc zzatcVar = (zzatc) zzasoVar;
        String strZzd = zzatcVar.zzd();
        int length = strZzd.length();
        char c = 55296;
        if (strZzd.charAt(0) >= 55296) {
            int i41 = 1;
            while (true) {
                i9 = i41 + 1;
                if (strZzd.charAt(i41) < 55296) {
                    break;
                }
                i41 = i9;
            }
        } else {
            i9 = 1;
        }
        int i42 = i9 + 1;
        int iCharAt3 = strZzd.charAt(i9);
        if (iCharAt3 >= 55296) {
            int i43 = iCharAt3 & 8191;
            int i44 = 13;
            while (true) {
                i40 = i42 + 1;
                cCharAt12 = strZzd.charAt(i42);
                if (cCharAt12 < 55296) {
                    break;
                }
                i43 |= (cCharAt12 & 8191) << i44;
                i44 += 13;
                i42 = i40;
            }
            iCharAt3 = i43 | (cCharAt12 << i44);
            i42 = i40;
        }
        if (iCharAt3 == 0) {
            i14 = 0;
            iCharAt = 0;
            iCharAt2 = 0;
            i13 = 0;
            i11 = 0;
            i10 = 0;
            iArr = zza;
            i12 = 0;
        } else {
            int i45 = i42 + 1;
            int iCharAt4 = strZzd.charAt(i42);
            if (iCharAt4 >= 55296) {
                int i46 = iCharAt4 & 8191;
                int i47 = 13;
                while (true) {
                    i22 = i45 + 1;
                    cCharAt7 = strZzd.charAt(i45);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i46 |= (cCharAt7 & 8191) << i47;
                    i47 += 13;
                    i45 = i22;
                }
                iCharAt4 = i46 | (cCharAt7 << i47);
                i45 = i22;
            }
            int i48 = i45 + 1;
            int iCharAt5 = strZzd.charAt(i45);
            if (iCharAt5 >= 55296) {
                int i49 = iCharAt5 & 8191;
                int i50 = 13;
                while (true) {
                    i21 = i48 + 1;
                    cCharAt6 = strZzd.charAt(i48);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i49 |= (cCharAt6 & 8191) << i50;
                    i50 += 13;
                    i48 = i21;
                }
                iCharAt5 = i49 | (cCharAt6 << i50);
                i48 = i21;
            }
            int i51 = i48 + 1;
            int iCharAt6 = strZzd.charAt(i48);
            if (iCharAt6 >= 55296) {
                int i52 = iCharAt6 & 8191;
                int i53 = 13;
                while (true) {
                    i20 = i51 + 1;
                    cCharAt5 = strZzd.charAt(i51);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i52 |= (cCharAt5 & 8191) << i53;
                    i53 += 13;
                    i51 = i20;
                }
                iCharAt6 = i52 | (cCharAt5 << i53);
                i51 = i20;
            }
            int i54 = i51 + 1;
            int iCharAt7 = strZzd.charAt(i51);
            if (iCharAt7 >= 55296) {
                int i55 = iCharAt7 & 8191;
                int i56 = 13;
                while (true) {
                    i19 = i54 + 1;
                    cCharAt4 = strZzd.charAt(i54);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i55 |= (cCharAt4 & 8191) << i56;
                    i56 += 13;
                    i54 = i19;
                }
                iCharAt7 = i55 | (cCharAt4 << i56);
                i54 = i19;
            }
            int i57 = i54 + 1;
            iCharAt = strZzd.charAt(i54);
            if (iCharAt >= 55296) {
                int i58 = iCharAt & 8191;
                int i59 = 13;
                while (true) {
                    i18 = i57 + 1;
                    cCharAt3 = strZzd.charAt(i57);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i58 |= (cCharAt3 & 8191) << i59;
                    i59 += 13;
                    i57 = i18;
                }
                iCharAt = i58 | (cCharAt3 << i59);
                i57 = i18;
            }
            int i60 = i57 + 1;
            iCharAt2 = strZzd.charAt(i57);
            if (iCharAt2 >= 55296) {
                int i61 = iCharAt2 & 8191;
                int i62 = 13;
                while (true) {
                    i17 = i60 + 1;
                    cCharAt2 = strZzd.charAt(i60);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i61 |= (cCharAt2 & 8191) << i62;
                    i62 += 13;
                    i60 = i17;
                }
                iCharAt2 = i61 | (cCharAt2 << i62);
                i60 = i17;
            }
            int i63 = i60 + 1;
            if (strZzd.charAt(i60) >= 55296) {
                while (true) {
                    i16 = i63 + 1;
                    if (strZzd.charAt(i63) < 55296) {
                        break;
                    }
                    i63 = i16;
                }
                i63 = i16;
            }
            int i64 = i63 + 1;
            int iCharAt8 = strZzd.charAt(i63);
            if (iCharAt8 >= 55296) {
                int i65 = iCharAt8 & 8191;
                int i66 = 13;
                while (true) {
                    i15 = i64 + 1;
                    cCharAt = strZzd.charAt(i64);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i65 |= (cCharAt & 8191) << i66;
                    i66 += 13;
                    i64 = i15;
                }
                iCharAt8 = i65 | (cCharAt << i66);
                i64 = i15;
            }
            int i67 = iCharAt4 + iCharAt4 + iCharAt5;
            int[] iArr2 = new int[iCharAt8 + iCharAt2 + iCharAt4];
            i10 = iCharAt8;
            i11 = iCharAt7;
            i12 = iCharAt4;
            i42 = i64;
            i13 = iCharAt6;
            i14 = i67;
            iArr = iArr2;
        }
        Unsafe unsafe = zzb;
        Object[] objArrZze = zzatcVar.zze();
        Class<?> cls2 = zzatcVar.zza().getClass();
        int i68 = i10 + iCharAt2;
        int i69 = iCharAt + iCharAt;
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr = new Object[i69];
        int i70 = i10;
        int i71 = i68;
        int i72 = 0;
        int i73 = 0;
        while (i42 < length) {
            int i74 = i42 + 1;
            int iCharAt9 = strZzd.charAt(i42);
            if (iCharAt9 >= c) {
                int i75 = iCharAt9 & 8191;
                int i76 = i74;
                int i77 = 13;
                while (true) {
                    i39 = i76 + 1;
                    cCharAt11 = strZzd.charAt(i76);
                    if (cCharAt11 < c) {
                        break;
                    }
                    i75 |= (cCharAt11 & 8191) << i77;
                    i77 += 13;
                    i76 = i39;
                }
                iCharAt9 = i75 | (cCharAt11 << i77);
                i23 = i39;
            } else {
                i23 = i74;
            }
            int i78 = i23 + 1;
            int iCharAt10 = strZzd.charAt(i23);
            if (iCharAt10 >= c) {
                int i79 = iCharAt10 & 8191;
                int i80 = i78;
                int i81 = 13;
                while (true) {
                    i38 = i80 + 1;
                    cCharAt10 = strZzd.charAt(i80);
                    if (cCharAt10 < c) {
                        break;
                    }
                    i79 |= (cCharAt10 & 8191) << i81;
                    i81 += 13;
                    i80 = i38;
                }
                iCharAt10 = i79 | (cCharAt10 << i81);
                i24 = i38;
            } else {
                i24 = i78;
            }
            if ((iCharAt10 & Segment.SHARE_MINIMUM) != 0) {
                iArr[i72] = i73;
                i72++;
            }
            int i82 = iCharAt10 & 255;
            int i83 = length;
            int i84 = iCharAt10 & 2048;
            int i85 = i11;
            if (i82 >= 51) {
                int i86 = i24 + 1;
                int iCharAt11 = strZzd.charAt(i24);
                if (iCharAt11 >= 55296) {
                    int i87 = iCharAt11 & 8191;
                    int i88 = i86;
                    int i89 = 13;
                    while (true) {
                        i37 = i88 + 1;
                        cCharAt9 = strZzd.charAt(i88);
                        i25 = i13;
                        if (cCharAt9 < 55296) {
                            break;
                        }
                        i87 |= (cCharAt9 & 8191) << i89;
                        i89 += 13;
                        i88 = i37;
                        i13 = i25;
                    }
                    iCharAt11 = i87 | (cCharAt9 << i89);
                    i33 = i37;
                } else {
                    i25 = i13;
                    i33 = i86;
                }
                int i90 = i82 - 51;
                int i91 = i33;
                if (i90 == 9 || i90 == 17) {
                    i34 = i14 + 1;
                    int i92 = i73 / 3;
                    objArr[i92 + i92 + 1] = objArrZze[i14];
                } else {
                    if (i90 == 12) {
                        if (zzatcVar.zzc() == 1 || i84 != 0) {
                            i34 = i14 + 1;
                            int i93 = i73 / 3;
                            objArr[i93 + i93 + 1] = objArrZze[i14];
                        } else {
                            i84 = 0;
                        }
                    }
                    i35 = iCharAt11 + iCharAt11;
                    obj = objArrZze[i35];
                    if (obj instanceof Field) {
                        fieldZzA2 = (Field) obj;
                    } else {
                        fieldZzA2 = zzA(cls2, (String) obj);
                        objArrZze[i35] = fieldZzA2;
                        iArr[i71] = i73;
                        i71++;
                    }
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldZzA2);
                    i36 = i35 + 1;
                    obj2 = objArrZze[i36];
                    int i94 = i84;
                    if (obj2 instanceof Field) {
                        fieldZzA3 = (Field) obj2;
                    } else {
                        fieldZzA3 = zzA(cls2, (String) obj2);
                        objArrZze[i36] = fieldZzA3;
                    }
                    int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldZzA3);
                    i28 = iObjectFieldOffset3;
                    i26 = i14;
                    i84 = i94;
                    zzatcVar = zzatcVar;
                    iObjectFieldOffset2 = iObjectFieldOffset4;
                    i24 = i91;
                    i29 = 0;
                    i27 = iCharAt9;
                    strZzd = strZzd;
                }
                i14 = i34;
                i35 = iCharAt11 + iCharAt11;
                obj = objArrZze[i35];
                if (obj instanceof Field) {
                    fieldZzA2 = (Field) obj;
                } else {
                    fieldZzA2 = zzA(cls2, (String) obj);
                    objArrZze[i35] = fieldZzA2;
                    iArr[i71] = i73;
                    i71++;
                }
                int iObjectFieldOffset5 = (int) unsafe.objectFieldOffset(fieldZzA2);
                i36 = i35 + 1;
                obj2 = objArrZze[i36];
                int i95 = i84;
                if (obj2 instanceof Field) {
                    fieldZzA3 = (Field) obj2;
                } else {
                    fieldZzA3 = zzA(cls2, (String) obj2);
                    objArrZze[i36] = fieldZzA3;
                }
                int iObjectFieldOffset6 = (int) unsafe.objectFieldOffset(fieldZzA3);
                i28 = iObjectFieldOffset5;
                i26 = i14;
                i84 = i95;
                zzatcVar = zzatcVar;
                iObjectFieldOffset2 = iObjectFieldOffset6;
                i24 = i91;
                i29 = 0;
                i27 = iCharAt9;
                strZzd = strZzd;
            } else {
                i25 = i13;
                i26 = i14 + 1;
                Field fieldZzA4 = zzA(cls2, (String) objArrZze[i14]);
                i27 = iCharAt9;
                if (i82 == 9 || i82 == 17) {
                    int i96 = i73 / 3;
                    objArr[i96 + i96 + 1] = fieldZzA4.getType();
                } else {
                    if (i82 != 27) {
                        if (i82 == 49) {
                            i32 = i14 + 2;
                            i31 = 1;
                        } else if (i82 == 12 || i82 == 30 || i82 == 44) {
                            zzatcVar = zzatcVar;
                            if (zzatcVar.zzc() == 1 || i84 != 0) {
                                i32 = i14 + 2;
                                int i97 = i73 / 3;
                                objArr[i97 + i97 + 1] = objArrZze[i26];
                                i26 = i32;
                            } else {
                                i84 = 0;
                            }
                        } else if (i82 == 50) {
                            int i98 = i14 + 2;
                            int i99 = i70 + 1;
                            iArr[i70] = i73;
                            int i100 = i73 / 3;
                            int i101 = i100 + i100;
                            objArr[i101] = objArrZze[i26];
                            if (i84 != 0) {
                                i26 = i14 + 3;
                                objArr[i101 + 1] = objArrZze[i98];
                                i70 = i99;
                                zzatcVar = zzatcVar;
                            } else {
                                i26 = i98;
                                i70 = i99;
                                i84 = 0;
                            }
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzA4);
                        iObjectFieldOffset2 = 1048575;
                        if ((iCharAt10 & 4096) != 0 || i82 > 17) {
                            i28 = iObjectFieldOffset;
                            i29 = 0;
                        } else {
                            int i102 = i24 + 1;
                            int iCharAt12 = strZzd.charAt(i24);
                            if (iCharAt12 >= 55296) {
                                int i103 = iCharAt12 & 8191;
                                int i104 = 13;
                                while (true) {
                                    i30 = i102 + 1;
                                    cCharAt8 = strZzd.charAt(i102);
                                    if (cCharAt8 < 55296) {
                                        break;
                                    }
                                    i103 |= (cCharAt8 & 8191) << i104;
                                    i104 += 13;
                                    i102 = i30;
                                }
                                iCharAt12 = i103 | (cCharAt8 << i104);
                                i102 = i30;
                            }
                            int i105 = (iCharAt12 / 32) + i12 + i12;
                            Object obj3 = objArrZze[i105];
                            if (obj3 instanceof Field) {
                                fieldZzA = (Field) obj3;
                            } else {
                                fieldZzA = zzA(cls2, (String) obj3);
                                objArrZze[i105] = fieldZzA;
                            }
                            i28 = iObjectFieldOffset;
                            int i106 = i102;
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzA);
                            i29 = iCharAt12 % 32;
                            i24 = i106;
                        }
                    } else {
                        i31 = 1;
                        i32 = i14 + 2;
                    }
                    int i107 = i73 / 3;
                    objArr[i107 + i107 + i31] = objArrZze[i26];
                    i26 = i32;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzA4);
                    iObjectFieldOffset2 = 1048575;
                    if ((iCharAt10 & 4096) != 0) {
                        i28 = iObjectFieldOffset;
                        i29 = 0;
                    } else {
                        i28 = iObjectFieldOffset;
                        i29 = 0;
                    }
                }
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzA4);
                iObjectFieldOffset2 = 1048575;
                if ((iCharAt10 & 4096) != 0) {
                    i28 = iObjectFieldOffset;
                    i29 = 0;
                } else {
                    i28 = iObjectFieldOffset;
                    i29 = 0;
                }
            }
            int i108 = i73 + 1;
            iArr3[i73] = i27;
            int i109 = i73 + 2;
            Class<?> cls3 = cls2;
            iArr3[i108] = (i84 != 0 ? Integer.MIN_VALUE : 0) | ((iCharAt10 & 512) != 0 ? 536870912 : 0) | ((iCharAt10 & 256) != 0 ? 268435456 : 0) | (i82 << 20) | i28;
            i73 += 3;
            iArr3[i109] = (i29 << 20) | iObjectFieldOffset2;
            strZzd = strZzd;
            i42 = i24;
            i14 = i26;
            length = i83;
            i11 = i85;
            cls2 = cls3;
            zzatcVar = zzatcVar;
            i13 = i25;
            c = 55296;
        }
        return new zzasu(iArr3, objArr, i13, i11, zzatcVar.zza(), false, iArr, i10, i68, zzaswVar, zzasdVar, zzatsVar, zzaqzVar, zzasmVar);
    }

    private static int zzn(Object obj, long j2) {
        return ((Integer) zzatz.zzf(obj, j2)).intValue();
    }

    private final int zzo(int i9) {
        if (i9 < this.zze || i9 > this.zzf) {
            return -1;
        }
        return zzq(i9, 0);
    }

    private final int zzp(int i9) {
        return this.zzc[i9 + 2];
    }

    private final int zzq(int i9, int i10) {
        int[] iArr = this.zzc;
        int length = (iArr.length / 3) - 1;
        while (i10 <= length) {
            int i11 = (length + i10) >>> 1;
            int i12 = i11 * 3;
            int i13 = iArr[i12];
            if (i9 == i13) {
                return i12;
            }
            if (i9 < i13) {
                length = i11 - 1;
            } else {
                i10 = i11 + 1;
            }
        }
        return -1;
    }

    private static int zzr(int i9) {
        return (i9 >>> 20) & 255;
    }

    private final int zzs(int i9) {
        return this.zzc[i9 + 1];
    }

    private static long zzt(Object obj, long j2) {
        return ((Long) zzatz.zzf(obj, j2)).longValue();
    }

    private final zzarp zzu(int i9) {
        int i10 = i9 / 3;
        return (zzarp) this.zzd[i10 + i10 + 1];
    }

    private final zzate zzv(int i9) {
        Object[] objArr = this.zzd;
        int i10 = i9 / 3;
        int i11 = i10 + i10;
        zzate zzateVar = (zzate) objArr[i11];
        if (zzateVar != null) {
            return zzateVar;
        }
        zzate zzateVarZzb = zzata.zza().zzb((Class) objArr[i11 + 1]);
        objArr[i11] = zzateVarZzb;
        return zzateVarZzb;
    }

    private final Object zzw(Object obj, int i9, Object obj2, zzats zzatsVar, Object obj3) {
        zzarp zzarpVarZzu;
        int i10 = this.zzc[i9];
        Object objZzf = zzatz.zzf(obj, zzs(i9) & 1048575);
        if (objZzf == null || (zzarpVarZzu = zzu(i9)) == null) {
            return obj2;
        }
        zzasj zzasjVarZzc = ((zzask) zzx(i9)).zzc();
        Iterator it = ((zzasl) objZzf).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!zzarpVarZzu.zza(((Integer) entry.getValue()).intValue())) {
                if (obj2 == null) {
                    obj2 = zzatsVar.zza(obj3);
                }
                int iZzb = zzask.zzb(zzasjVarZzc, entry.getKey(), entry.getValue());
                zzaqj zzaqjVar = zzaqj.zza;
                byte[] bArr = new byte[iZzb];
                int i11 = zzaqt.zzb;
                zzaqq zzaqqVar = new zzaqq(bArr, 0, iZzb);
                try {
                    zzask.zze(zzaqqVar, zzasjVarZzc, entry.getKey(), entry.getValue());
                    zzatsVar.zzg(obj2, i10, zzaqf.zza(zzaqqVar, bArr));
                    it.remove();
                } catch (IOException e3) {
                    throw new RuntimeException(e3);
                }
            }
        }
        return obj2;
    }

    private final Object zzx(int i9) {
        int i10 = i9 / 3;
        return this.zzd[i10 + i10];
    }

    private final Object zzy(Object obj, int i9) {
        zzate zzateVarZzv = zzv(i9);
        int iZzs = zzs(i9) & 1048575;
        if (!zzL(obj, i9)) {
            return zzateVarZzv.zze();
        }
        Object object = zzb.getObject(obj, iZzs);
        if (zzO(object)) {
            return object;
        }
        Object objZze = zzateVarZzv.zze();
        if (object != null) {
            zzateVarZzv.zzg(objZze, object);
        }
        return objZze;
    }

    private final Object zzz(Object obj, int i9, int i10) {
        zzate zzateVarZzv = zzv(i10);
        if (!zzQ(obj, i9, i10)) {
            return zzateVarZzv.zze();
        }
        Object object = zzb.getObject(obj, zzs(i10) & 1048575);
        if (zzO(object)) {
            return object;
        }
        Object objZze = zzateVarZzv.zze();
        if (object != null) {
            zzateVarZzv.zzg(objZze, object);
        }
        return objZze;
    }

    /* JADX WARN: Code duplicated, block: B:190:0x04f3  */
    /* JADX WARN: Code duplicated, block: B:81:0x01fc  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v102, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v105, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v107, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v170, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r13v15, types: [int] */
    /* JADX WARN: Type inference failed for: r13v16, types: [int] */
    /* JADX WARN: Type inference failed for: r13v31, types: [int] */
    /* JADX WARN: Type inference failed for: r13v32, types: [int] */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v163 */
    /* JADX WARN: Type inference failed for: r1v166 */
    /* JADX WARN: Type inference failed for: r1v167 */
    /* JADX WARN: Type inference failed for: r1v168 */
    /* JADX WARN: Type inference failed for: r1v169 */
    /* JADX WARN: Type inference failed for: r1v170 */
    /* JADX WARN: Type inference failed for: r1v171 */
    /* JADX WARN: Type inference failed for: r1v172 */
    /* JADX WARN: Type inference failed for: r1v173 */
    /* JADX WARN: Type inference failed for: r1v174 */
    /* JADX WARN: Type inference failed for: r1v70, types: [int] */
    /* JADX WARN: Type inference failed for: r1v71 */
    /* JADX WARN: Type inference failed for: r1v82 */
    /* JADX WARN: Type inference failed for: r1v83, types: [int] */
    /* JADX WARN: Type inference failed for: r2v38, types: [int] */
    /* JADX WARN: Type inference failed for: r2v42, types: [int] */
    /* JADX WARN: Type inference failed for: r2v51, types: [int] */
    /* JADX WARN: Type inference failed for: r2v61, types: [int] */
    /* JADX WARN: Type inference failed for: r2v66, types: [int] */
    /* JADX WARN: Type inference failed for: r2v67 */
    /* JADX WARN: Type inference failed for: r2v69 */
    /* JADX WARN: Type inference failed for: r2v70, types: [int] */
    /* JADX WARN: Type inference failed for: r2v77 */
    /* JADX WARN: Type inference failed for: r2v78 */
    /* JADX WARN: Type inference failed for: r2v79 */
    /* JADX WARN: Type inference failed for: r2v80 */
    /* JADX WARN: Type inference failed for: r2v81 */
    /* JADX WARN: Type inference failed for: r2v82 */
    /* JADX WARN: Type inference failed for: r2v83 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v30, types: [int] */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v33, types: [int] */
    /* JADX WARN: Type inference failed for: r3v38 */
    /* JADX WARN: Type inference failed for: r3v40, types: [int] */
    /* JADX WARN: Type inference failed for: r3v41 */
    /* JADX WARN: Type inference failed for: r3v47, types: [int] */
    /* JADX WARN: Type inference failed for: r3v57 */
    /* JADX WARN: Type inference failed for: r3v58 */
    /* JADX WARN: Type inference failed for: r3v59 */
    /* JADX WARN: Type inference failed for: r3v60 */
    /* JADX WARN: Type inference failed for: r3v61 */
    /* JADX WARN: Type inference failed for: r3v62 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v33 */
    /* JADX WARN: Type inference failed for: r4v34, types: [int] */
    /* JADX WARN: Type inference failed for: r4v36 */
    /* JADX WARN: Type inference failed for: r4v37 */
    /* JADX WARN: Type inference failed for: r4v39, types: [int] */
    /* JADX WARN: Type inference failed for: r4v40 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v61 */
    /* JADX WARN: Type inference failed for: r4v62 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [int] */
    @Override // com.google.android.gms.internal.amapi.zzate
    public final int zza(Object obj) {
        int i9;
        ?? r16;
        ?? r6;
        int iZzy;
        int iZzz;
        int iZza;
        int size;
        int iZzl;
        int iZzy2;
        ?? Zzy;
        ?? Zza;
        int iC;
        int iC2;
        ?? C;
        ?? r10;
        ?? r11;
        ?? r1;
        Unsafe unsafe = zzb;
        boolean z10 = false;
        int i10 = 1048575;
        ?? r12 = 0;
        int i11 = 0;
        int iC3 = 0;
        int i12 = 1048575;
        while (true) {
            int[] iArr = this.zzc;
            if (i11 >= iArr.length) {
                int iZza2 = ((zzarm) obj).zzc.zza() + iC3;
                if (!this.zzh) {
                    return iZza2;
                }
                zzatl zzatlVar = ((zzarj) obj).zzb.zza;
                int iZzc = zzatlVar.zzc();
                int iZzc2 = 0;
                for (int i13 = 0; i13 < iZzc; i13++) {
                    Map.Entry entryZzg = zzatlVar.zzg(i13);
                    iZzc2 += zzard.zzc((zzarc) ((zzath) entryZzg).zza(), entryZzg.getValue());
                }
                for (Map.Entry entry : zzatlVar.zzd()) {
                    iZzc2 += zzard.zzc((zzarc) entry.getKey(), entry.getValue());
                }
                return iZza2 + iZzc2;
            }
            int iZzs = zzs(i11);
            int iZzr = zzr(iZzs);
            int i14 = iArr[i11];
            int i15 = iArr[i11 + 2];
            int i16 = i15 & i10;
            if (iZzr <= 17) {
                if (i16 != i12) {
                    i12 = i16;
                    r1 = i16 == i10 ? z10 : unsafe.getInt(obj, i16);
                }
                i9 = i12;
                r16 = r1;
                r6 = 1 << (i15 >>> 20);
            } else {
                r1 = r12;
                i9 = i12;
                r16 = r12;
                r6 = z10;
            }
            int i17 = iZzs & i10;
            if (iZzr >= zzare.zzJ.zza()) {
                zzare.zzW.zza();
            }
            long j2 = i17;
            switch (iZzr) {
                case 0:
                    if (zzM(obj, i11, i9, r16 == true ? 1 : 0, r6)) {
                        iC3 = e.c(i14 << 3, 8, iC3);
                    }
                    break;
                case 1:
                    if (zzM(obj, i11, i9, r16 == true ? 1 : 0, r6)) {
                        iC3 = e.c(i14 << 3, 4, iC3);
                    }
                    break;
                case 2:
                    if (zzM(obj, i11, i9, r16 == true ? 1 : 0, r6)) {
                        long j3 = unsafe.getLong(obj, j2);
                        iZzy = zzaqt.zzy(i14 << 3);
                        iZzz = zzaqt.zzz(j3);
                        iC3 += iZzz + iZzy;
                    }
                    break;
                case 3:
                    if (zzM(obj, i11, i9, r16 == true ? 1 : 0, r6)) {
                        long j4 = unsafe.getLong(obj, j2);
                        iZzy = zzaqt.zzy(i14 << 3);
                        iZzz = zzaqt.zzz(j4);
                        iC3 += iZzz + iZzy;
                    }
                    break;
                case 4:
                    if (zzM(obj, i11, i9, r16 == true ? 1 : 0, r6)) {
                        long j10 = unsafe.getInt(obj, j2);
                        iZzy = zzaqt.zzy(i14 << 3);
                        iZzz = zzaqt.zzz(j10);
                        iC3 += iZzz + iZzy;
                    }
                    break;
                case 5:
                    if (zzM(obj, i11, i9, r16 == true ? 1 : 0, r6)) {
                        iC3 = e.c(i14 << 3, 8, iC3);
                    }
                    break;
                case 6:
                    if (zzM(obj, i11, i9, r16 == true ? 1 : 0, r6)) {
                        iC3 = e.c(i14 << 3, 4, iC3);
                    }
                    break;
                case 7:
                    if (zzM(obj, i11, i9, r16 == true ? 1 : 0, r6)) {
                        iC3 = e.c(i14 << 3, 1, iC3);
                    }
                    break;
                case 8:
                    if (zzM(obj, i11, i9, r16 == true ? 1 : 0, r6)) {
                        int i18 = i14 << 3;
                        Object object = unsafe.getObject(obj, j2);
                        if (object instanceof zzaqj) {
                            int iZzy3 = zzaqt.zzy(i18);
                            int iZzd = ((zzaqj) object).zzd();
                            iC3 = e.d(iZzd, iZzd, iZzy3, iC3);
                        } else {
                            int iZzy4 = zzaqt.zzy(i18);
                            int iZzb = zzaue.zzb((String) object);
                            iC3 = e.d(iZzb, iZzb, iZzy4, iC3);
                        }
                    }
                    break;
                case 9:
                    if (zzM(obj, i11, i9, r16 == true ? 1 : 0, r6)) {
                        Object object2 = unsafe.getObject(obj, j2);
                        zzate zzateVarZzv = zzv(i11);
                        int i19 = zzatf.zza;
                        int iZzy5 = zzaqt.zzy(i14 << 3);
                        int iZzam = ((zzaps) object2).zzam(zzateVarZzv);
                        iC3 = e.d(iZzam, iZzam, iZzy5, iC3);
                    }
                    break;
                case 10:
                    if (zzM(obj, i11, i9, r16 == true ? 1 : 0, r6)) {
                        zzaqj zzaqjVar = (zzaqj) unsafe.getObject(obj, j2);
                        int iZzy6 = zzaqt.zzy(i14 << 3);
                        int iZzd2 = zzaqjVar.zzd();
                        iC3 = e.d(iZzd2, iZzd2, iZzy6, iC3);
                    }
                    break;
                case 11:
                    if (zzM(obj, i11, i9, r16 == true ? 1 : 0, r6)) {
                        iC3 = e.c(unsafe.getInt(obj, j2), zzaqt.zzy(i14 << 3), iC3);
                    }
                    break;
                case 12:
                    if (zzM(obj, i11, i9, r16 == true ? 1 : 0, r6)) {
                        long j11 = unsafe.getInt(obj, j2);
                        iZzy = zzaqt.zzy(i14 << 3);
                        iZzz = zzaqt.zzz(j11);
                        iC3 += iZzz + iZzy;
                    }
                    break;
                case 13:
                    if (zzM(obj, i11, i9, r16 == true ? 1 : 0, r6)) {
                        iC3 = e.c(i14 << 3, 4, iC3);
                    }
                    break;
                case 14:
                    if (zzM(obj, i11, i9, r16 == true ? 1 : 0, r6)) {
                        iC3 = e.c(i14 << 3, 8, iC3);
                    }
                    break;
                case 15:
                    if (zzM(obj, i11, i9, r16 == true ? 1 : 0, r6)) {
                        int i20 = unsafe.getInt(obj, j2);
                        iC3 = e.c((i20 >> 31) ^ (i20 + i20), zzaqt.zzy(i14 << 3), iC3);
                    }
                    break;
                case 16:
                    if (zzM(obj, i11, i9, r16 == true ? 1 : 0, r6)) {
                        long j12 = unsafe.getLong(obj, j2);
                        iZzy = zzaqt.zzy(i14 << 3);
                        iZzz = zzaqt.zzz((j12 >> 63) ^ (j12 + j12));
                        iC3 += iZzz + iZzy;
                    }
                    break;
                case 17:
                    if (zzM(obj, i11, i9, r16 == true ? 1 : 0, r6)) {
                        iZza = zzatf.zza(i14, (zzasr) unsafe.getObject(obj, j2), zzv(i11));
                        iC3 += iZza;
                    }
                    break;
                case 18:
                    iZza = zzatf.zze(i14, (List) unsafe.getObject(obj, j2), z10);
                    iC3 += iZza;
                    break;
                case 19:
                    iZza = zzatf.zzc(i14, (List) unsafe.getObject(obj, j2), z10);
                    iC3 += iZza;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(obj, j2);
                    int i21 = zzatf.zza;
                    if (list.size() == 0) {
                        Zzy = z10;
                    } else {
                        Zzy = (zzaqt.zzy(i14 << 3) * list.size()) + zzatf.zzh(list);
                    }
                    iC3 += Zzy;
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(obj, j2);
                    int i22 = zzatf.zza;
                    size = list2.size();
                    if (size == 0) {
                        Zza = z10;
                    } else {
                        iZzl = zzatf.zzl(list2);
                        iZzy2 = zzaqt.zzy(i14 << 3);
                        Zza = (iZzy2 * size) + iZzl;
                    }
                    iC3 += Zza;
                    break;
                case 22:
                    List list3 = (List) unsafe.getObject(obj, j2);
                    int i23 = zzatf.zza;
                    size = list3.size();
                    if (size == 0) {
                        Zza = z10;
                    } else {
                        iZzl = zzatf.zzg(list3);
                        iZzy2 = zzaqt.zzy(i14 << 3);
                        Zza = (iZzy2 * size) + iZzl;
                    }
                    iC3 += Zza;
                    break;
                case 23:
                    iZza = zzatf.zze(i14, (List) unsafe.getObject(obj, j2), z10);
                    iC3 += iZza;
                    break;
                case 24:
                    iZza = zzatf.zzc(i14, (List) unsafe.getObject(obj, j2), z10);
                    iC3 += iZza;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(obj, j2);
                    int i24 = zzatf.zza;
                    int size2 = list4.size();
                    if (size2 == 0) {
                        Zzy = z10;
                    } else {
                        Zzy = (zzaqt.zzy(i14 << 3) + 1) * size2;
                    }
                    iC3 += Zzy;
                    break;
                case 26:
                    ?? r0 = (List) unsafe.getObject(obj, j2);
                    int i25 = zzatf.zza;
                    int size3 = r0.size();
                    if (size3 == 0) {
                        Zza = z10;
                    } else {
                        int iZzy7 = zzaqt.zzy(i14 << 3) * size3;
                        if (r0 instanceof zzasc) {
                            zzasc zzascVar = (zzasc) r0;
                            for (?? r13 = z10; r13 < size3; r13++) {
                                Object objZzc = zzascVar.zzc();
                                if (objZzc instanceof zzaqj) {
                                    Zza = iZzy7;
                                    int iZzd3 = ((zzaqj) objZzc).zzd();
                                    iC2 = e.c(iZzd3, iZzd3, Zza);
                                } else {
                                    Zza = iZzy7;
                                    int iZzb2 = zzaue.zzb((String) objZzc);
                                    iC2 = e.c(iZzb2, iZzb2, Zza);
                                }
                                Zza = iC2;
                            }
                            Zza = iZzy7;
                        } else {
                            for (?? r14 = z10; r14 < size3; r14++) {
                                Object obj2 = r0.get(r14);
                                if (obj2 instanceof zzaqj) {
                                    Zza = iZzy7;
                                    int iZzd4 = ((zzaqj) obj2).zzd();
                                    iC = e.c(iZzd4, iZzd4, Zza);
                                } else {
                                    Zza = iZzy7;
                                    int iZzb3 = zzaue.zzb((String) obj2);
                                    iC = e.c(iZzb3, iZzb3, Zza);
                                }
                                Zza = iC;
                            }
                            Zza = iZzy7;
                        }
                    }
                    iC3 += Zza;
                    break;
                case 27:
                    ?? r15 = (List) unsafe.getObject(obj, j2);
                    zzate zzateVarZzv2 = zzv(i11);
                    int i26 = zzatf.zza;
                    int size4 = r15.size();
                    if (size4 == 0) {
                        C = z10;
                    } else {
                        int iZzy8 = zzaqt.zzy(i14 << 3) * size4;
                        for (?? r17 = z10; r17 < size4; r17++) {
                            C = iZzy8;
                            int iZzam2 = ((zzaps) r15.get(r17)).zzam(zzateVarZzv2);
                            C = e.c(iZzam2, iZzam2, C == true ? 1 : 0);
                        }
                        C = iZzy8;
                    }
                    iC3 += C;
                    break;
                case 28:
                    ?? r18 = (List) unsafe.getObject(obj, j2);
                    int i27 = zzatf.zza;
                    int size5 = r18.size();
                    if (size5 == 0) {
                        Zza = z10;
                    } else {
                        int iZzy9 = zzaqt.zzy(i14 << 3) * size5;
                        ?? r19 = z10;
                        Zza = iZzy9;
                        while (r19 < r18.size()) {
                            int iZzd5 = ((zzaqj) r18.get(r19)).zzd();
                            r19++;
                            Zza = e.c(iZzd5, iZzd5, Zza);
                        }
                    }
                    iC3 += Zza;
                    break;
                case 29:
                    List list5 = (List) unsafe.getObject(obj, j2);
                    int i28 = zzatf.zza;
                    size = list5.size();
                    if (size == 0) {
                        Zza = z10;
                    } else {
                        iZzl = zzatf.zzk(list5);
                        iZzy2 = zzaqt.zzy(i14 << 3);
                        Zza = (iZzy2 * size) + iZzl;
                    }
                    iC3 += Zza;
                    break;
                case 30:
                    List list6 = (List) unsafe.getObject(obj, j2);
                    int i29 = zzatf.zza;
                    size = list6.size();
                    if (size == 0) {
                        Zza = z10;
                    } else {
                        iZzl = zzatf.zzb(list6);
                        iZzy2 = zzaqt.zzy(i14 << 3);
                        Zza = (iZzy2 * size) + iZzl;
                    }
                    iC3 += Zza;
                    break;
                case 31:
                    iZza = zzatf.zzc(i14, (List) unsafe.getObject(obj, j2), z10);
                    iC3 += iZza;
                    break;
                case 32:
                    iZza = zzatf.zze(i14, (List) unsafe.getObject(obj, j2), z10);
                    iC3 += iZza;
                    break;
                case 33:
                    List list7 = (List) unsafe.getObject(obj, j2);
                    int i30 = zzatf.zza;
                    size = list7.size();
                    if (size == 0) {
                        Zza = z10;
                    } else {
                        iZzl = zzatf.zzi(list7);
                        iZzy2 = zzaqt.zzy(i14 << 3);
                        Zza = (iZzy2 * size) + iZzl;
                    }
                    iC3 += Zza;
                    break;
                case 34:
                    List list8 = (List) unsafe.getObject(obj, j2);
                    int i31 = zzatf.zza;
                    size = list8.size();
                    if (size == 0) {
                        Zza = z10;
                    } else {
                        iZzl = zzatf.zzj(list8);
                        iZzy2 = zzaqt.zzy(i14 << 3);
                        Zza = (iZzy2 * size) + iZzl;
                    }
                    iC3 += Zza;
                    break;
                case 35:
                    int iZzf = zzatf.zzf((List) unsafe.getObject(obj, j2));
                    if (iZzf > 0) {
                        iC3 = e.d(iZzf, zzaqt.zzy(i14 << 3), iZzf, iC3);
                    }
                    break;
                case 36:
                    int iZzd6 = zzatf.zzd((List) unsafe.getObject(obj, j2));
                    if (iZzd6 > 0) {
                        iC3 = e.d(iZzd6, zzaqt.zzy(i14 << 3), iZzd6, iC3);
                    }
                    break;
                case 37:
                    int iZzh = zzatf.zzh((List) unsafe.getObject(obj, j2));
                    if (iZzh > 0) {
                        iC3 = e.d(iZzh, zzaqt.zzy(i14 << 3), iZzh, iC3);
                    }
                    break;
                case 38:
                    int iZzl2 = zzatf.zzl((List) unsafe.getObject(obj, j2));
                    if (iZzl2 > 0) {
                        iC3 = e.d(iZzl2, zzaqt.zzy(i14 << 3), iZzl2, iC3);
                    }
                    break;
                case 39:
                    int iZzg = zzatf.zzg((List) unsafe.getObject(obj, j2));
                    if (iZzg > 0) {
                        iC3 = e.d(iZzg, zzaqt.zzy(i14 << 3), iZzg, iC3);
                    }
                    break;
                case 40:
                    int iZzf2 = zzatf.zzf((List) unsafe.getObject(obj, j2));
                    if (iZzf2 > 0) {
                        iC3 = e.d(iZzf2, zzaqt.zzy(i14 << 3), iZzf2, iC3);
                    }
                    break;
                case 41:
                    int iZzd7 = zzatf.zzd((List) unsafe.getObject(obj, j2));
                    if (iZzd7 > 0) {
                        iC3 = e.d(iZzd7, zzaqt.zzy(i14 << 3), iZzd7, iC3);
                    }
                    break;
                case 42:
                    List list9 = (List) unsafe.getObject(obj, j2);
                    int i32 = zzatf.zza;
                    int size6 = list9.size();
                    if (size6 > 0) {
                        iC3 = e.d(size6, zzaqt.zzy(i14 << 3), size6, iC3);
                    }
                    break;
                case 43:
                    int iZzk = zzatf.zzk((List) unsafe.getObject(obj, j2));
                    if (iZzk > 0) {
                        iC3 = e.d(iZzk, zzaqt.zzy(i14 << 3), iZzk, iC3);
                    }
                    break;
                case 44:
                    int iZzb4 = zzatf.zzb((List) unsafe.getObject(obj, j2));
                    if (iZzb4 > 0) {
                        iC3 = e.d(iZzb4, zzaqt.zzy(i14 << 3), iZzb4, iC3);
                    }
                    break;
                case 45:
                    int iZzd8 = zzatf.zzd((List) unsafe.getObject(obj, j2));
                    if (iZzd8 > 0) {
                        iC3 = e.d(iZzd8, zzaqt.zzy(i14 << 3), iZzd8, iC3);
                    }
                    break;
                case 46:
                    int iZzf3 = zzatf.zzf((List) unsafe.getObject(obj, j2));
                    if (iZzf3 > 0) {
                        iC3 = e.d(iZzf3, zzaqt.zzy(i14 << 3), iZzf3, iC3);
                    }
                    break;
                case 47:
                    int iZzi = zzatf.zzi((List) unsafe.getObject(obj, j2));
                    if (iZzi > 0) {
                        iC3 = e.d(iZzi, zzaqt.zzy(i14 << 3), iZzi, iC3);
                    }
                    break;
                case 48:
                    int iZzj = zzatf.zzj((List) unsafe.getObject(obj, j2));
                    if (iZzj > 0) {
                        iC3 = e.d(iZzj, zzaqt.zzy(i14 << 3), iZzj, iC3);
                    }
                    break;
                case 49:
                    ?? r20 = (List) unsafe.getObject(obj, j2);
                    zzate zzateVarZzv3 = zzv(i11);
                    int i33 = zzatf.zza;
                    int size7 = r20.size();
                    if (size7 == 0) {
                        r10 = z10;
                    } else {
                        boolean z11 = z10;
                        r10 = z11;
                        while (r11 < size7) {
                            r11 = z11;
                            int iZza3 = zzatf.zza(i14, (zzasr) r20.get(r11), zzateVarZzv3);
                            r11++;
                            r10 = (r10 == true ? 1 : 0) + iZza3;
                        }
                        r11 = z11;
                    }
                    iC3 += r10;
                    break;
                case 50:
                    zzasl zzaslVar = (zzasl) unsafe.getObject(obj, j2);
                    zzask zzaskVar = (zzask) zzx(i11);
                    if (zzaslVar.isEmpty()) {
                        Zza = z10;
                    } else {
                        Zza = z10;
                        for (Map.Entry entry2 : zzaslVar.entrySet()) {
                            Zza += zzaskVar.zza(i14, entry2.getKey(), entry2.getValue());
                        }
                    }
                    iC3 += Zza;
                    break;
                case 51:
                    if (zzQ(obj, i14, i11)) {
                        iC3 = e.c(i14 << 3, 8, iC3);
                    }
                    break;
                case 52:
                    if (zzQ(obj, i14, i11)) {
                        iC3 = e.c(i14 << 3, 4, iC3);
                    }
                    break;
                case 53:
                    if (zzQ(obj, i14, i11)) {
                        long jZzt = zzt(obj, j2);
                        iZzy = zzaqt.zzy(i14 << 3);
                        iZzz = zzaqt.zzz(jZzt);
                        iC3 += iZzz + iZzy;
                    }
                    break;
                case 54:
                    if (zzQ(obj, i14, i11)) {
                        long jZzt2 = zzt(obj, j2);
                        iZzy = zzaqt.zzy(i14 << 3);
                        iZzz = zzaqt.zzz(jZzt2);
                        iC3 += iZzz + iZzy;
                    }
                    break;
                case 55:
                    if (zzQ(obj, i14, i11)) {
                        long jZzn = zzn(obj, j2);
                        iZzy = zzaqt.zzy(i14 << 3);
                        iZzz = zzaqt.zzz(jZzn);
                        iC3 += iZzz + iZzy;
                    }
                    break;
                case 56:
                    if (zzQ(obj, i14, i11)) {
                        iC3 = e.c(i14 << 3, 8, iC3);
                    }
                    break;
                case 57:
                    if (zzQ(obj, i14, i11)) {
                        iC3 = e.c(i14 << 3, 4, iC3);
                    }
                    break;
                case 58:
                    if (zzQ(obj, i14, i11)) {
                        iC3 = e.c(i14 << 3, 1, iC3);
                    }
                    break;
                case 59:
                    if (zzQ(obj, i14, i11)) {
                        int i34 = i14 << 3;
                        Object object3 = unsafe.getObject(obj, j2);
                        if (object3 instanceof zzaqj) {
                            int iZzy10 = zzaqt.zzy(i34);
                            int iZzd9 = ((zzaqj) object3).zzd();
                            iC3 = e.d(iZzd9, iZzd9, iZzy10, iC3);
                        } else {
                            int iZzy11 = zzaqt.zzy(i34);
                            int iZzb5 = zzaue.zzb((String) object3);
                            iC3 = e.d(iZzb5, iZzb5, iZzy11, iC3);
                        }
                    }
                    break;
                case 60:
                    if (zzQ(obj, i14, i11)) {
                        Object object4 = unsafe.getObject(obj, j2);
                        zzate zzateVarZzv4 = zzv(i11);
                        int i35 = zzatf.zza;
                        int iZzy12 = zzaqt.zzy(i14 << 3);
                        int iZzam3 = ((zzaps) object4).zzam(zzateVarZzv4);
                        iC3 = e.d(iZzam3, iZzam3, iZzy12, iC3);
                    }
                    break;
                case 61:
                    if (zzQ(obj, i14, i11)) {
                        zzaqj zzaqjVar2 = (zzaqj) unsafe.getObject(obj, j2);
                        int iZzy13 = zzaqt.zzy(i14 << 3);
                        int iZzd10 = zzaqjVar2.zzd();
                        iC3 = e.d(iZzd10, iZzd10, iZzy13, iC3);
                    }
                    break;
                case 62:
                    if (zzQ(obj, i14, i11)) {
                        iC3 = e.c(zzn(obj, j2), zzaqt.zzy(i14 << 3), iC3);
                    }
                    break;
                case 63:
                    if (zzQ(obj, i14, i11)) {
                        long jZzn2 = zzn(obj, j2);
                        iZzy = zzaqt.zzy(i14 << 3);
                        iZzz = zzaqt.zzz(jZzn2);
                        iC3 += iZzz + iZzy;
                    }
                    break;
                case 64:
                    if (zzQ(obj, i14, i11)) {
                        iC3 = e.c(i14 << 3, 4, iC3);
                    }
                    break;
                case 65:
                    if (zzQ(obj, i14, i11)) {
                        iC3 = e.c(i14 << 3, 8, iC3);
                    }
                    break;
                case 66:
                    if (zzQ(obj, i14, i11)) {
                        int iZzn = zzn(obj, j2);
                        iC3 = e.c((iZzn >> 31) ^ (iZzn + iZzn), zzaqt.zzy(i14 << 3), iC3);
                    }
                    break;
                case 67:
                    if (zzQ(obj, i14, i11)) {
                        long jZzt3 = zzt(obj, j2);
                        iZzy = zzaqt.zzy(i14 << 3);
                        iZzz = zzaqt.zzz((jZzt3 >> 63) ^ (jZzt3 + jZzt3));
                        iC3 += iZzz + iZzy;
                    }
                    break;
                case 68:
                    if (zzQ(obj, i14, i11)) {
                        iZza = zzatf.zza(i14, (zzasr) unsafe.getObject(obj, j2), zzv(i11));
                        iC3 += iZza;
                    }
                    break;
            }
            i11 += 3;
            i12 = i9;
            r12 = r16;
            z10 = false;
            i10 = 1048575;
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzate
    public final int zzb(Object obj) {
        int i9;
        long jDoubleToLongBits;
        int i10;
        int iFloatToIntBits;
        int iZzc;
        int i11;
        int iHashCode = 0;
        for (int i12 = 0; i12 < this.zzc.length; i12 += 3) {
            int iZzs = zzs(i12);
            int iZzr = zzr(iZzs);
            if (iZzr <= 50 || iZzr >= 69) {
                long j2 = iZzs & 1048575;
                int iHashCode2 = 37;
                switch (iZzr) {
                    case 0:
                        i9 = iHashCode * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(zzatz.zza(obj, j2));
                        byte[] bArr = zzaru.zza;
                        iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i9 + iZzc;
                        break;
                    case 1:
                        i10 = iHashCode * 53;
                        iFloatToIntBits = Float.floatToIntBits(zzatz.zzb(obj, j2));
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                    case 2:
                        i9 = iHashCode * 53;
                        jDoubleToLongBits = zzatz.zzd(obj, j2);
                        byte[] bArr2 = zzaru.zza;
                        iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i9 + iZzc;
                        break;
                    case 3:
                        i9 = iHashCode * 53;
                        jDoubleToLongBits = zzatz.zzd(obj, j2);
                        byte[] bArr3 = zzaru.zza;
                        iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i9 + iZzc;
                        break;
                    case 4:
                        i9 = iHashCode * 53;
                        iZzc = zzatz.zzc(obj, j2);
                        iHashCode = i9 + iZzc;
                        break;
                    case 5:
                        i9 = iHashCode * 53;
                        jDoubleToLongBits = zzatz.zzd(obj, j2);
                        byte[] bArr4 = zzaru.zza;
                        iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i9 + iZzc;
                        break;
                    case 6:
                        i9 = iHashCode * 53;
                        iZzc = zzatz.zzc(obj, j2);
                        iHashCode = i9 + iZzc;
                        break;
                    case 7:
                        i10 = iHashCode * 53;
                        iFloatToIntBits = zzaru.zza(zzatz.zzw(obj, j2));
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                    case 8:
                        i10 = iHashCode * 53;
                        iFloatToIntBits = ((String) zzatz.zzf(obj, j2)).hashCode();
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                    case 9:
                        i11 = iHashCode * 53;
                        Object objZzf = zzatz.zzf(obj, j2);
                        if (objZzf != null) {
                            iHashCode2 = objZzf.hashCode();
                        }
                        iHashCode = i11 + iHashCode2;
                        break;
                    case 10:
                        i10 = iHashCode * 53;
                        iFloatToIntBits = zzatz.zzf(obj, j2).hashCode();
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                    case 11:
                        i9 = iHashCode * 53;
                        iZzc = zzatz.zzc(obj, j2);
                        iHashCode = i9 + iZzc;
                        break;
                    case 12:
                        i9 = iHashCode * 53;
                        iZzc = zzatz.zzc(obj, j2);
                        iHashCode = i9 + iZzc;
                        break;
                    case 13:
                        i9 = iHashCode * 53;
                        iZzc = zzatz.zzc(obj, j2);
                        iHashCode = i9 + iZzc;
                        break;
                    case 14:
                        i9 = iHashCode * 53;
                        jDoubleToLongBits = zzatz.zzd(obj, j2);
                        byte[] bArr5 = zzaru.zza;
                        iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i9 + iZzc;
                        break;
                    case 15:
                        i9 = iHashCode * 53;
                        iZzc = zzatz.zzc(obj, j2);
                        iHashCode = i9 + iZzc;
                        break;
                    case 16:
                        i9 = iHashCode * 53;
                        jDoubleToLongBits = zzatz.zzd(obj, j2);
                        byte[] bArr6 = zzaru.zza;
                        iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i9 + iZzc;
                        break;
                    case 17:
                        i11 = iHashCode * 53;
                        Object objZzf2 = zzatz.zzf(obj, j2);
                        if (objZzf2 != null) {
                            iHashCode2 = objZzf2.hashCode();
                        }
                        iHashCode = i11 + iHashCode2;
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                    case 32:
                    case 33:
                    case 34:
                    case 35:
                    case 36:
                    case 37:
                    case 38:
                    case 39:
                    case 40:
                    case 41:
                    case 42:
                    case 43:
                    case 44:
                    case 45:
                    case 46:
                    case 47:
                    case 48:
                    case 49:
                        i10 = iHashCode * 53;
                        iFloatToIntBits = zzatz.zzf(obj, j2).hashCode();
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                    case 50:
                        i10 = iHashCode * 53;
                        iFloatToIntBits = zzatz.zzf(obj, j2).hashCode();
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                }
            }
        }
        int i13 = this.zzl;
        while (true) {
            int[] iArr = this.zzj;
            if (i13 >= iArr.length) {
                int iHashCode3 = ((zzarm) obj).zzc.hashCode() + (iHashCode * 53);
                return this.zzh ? (iHashCode3 * 53) + ((zzarj) obj).zzb.zza.hashCode() : iHashCode3;
            }
            int i14 = iArr[i13];
            if (!zzQ(obj, 0, i14)) {
                iHashCode = zzatz.zzf(obj, zzs(i14) & 1048575).hashCode() + (iHashCode * 53);
            }
            i13++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:525:0x0e68 A[PHI: r6 r9 r10 r11 r13 r14 r18 r22 r23 r31
      0x0e68: PHI (r6v52 com.google.android.gms.internal.amapi.zzapx) = 
      (r6v17 com.google.android.gms.internal.amapi.zzapx)
      (r6v18 com.google.android.gms.internal.amapi.zzapx)
      (r6v19 com.google.android.gms.internal.amapi.zzapx)
      (r6v20 com.google.android.gms.internal.amapi.zzapx)
      (r6v21 com.google.android.gms.internal.amapi.zzapx)
      (r6v23 com.google.android.gms.internal.amapi.zzapx)
      (r6v25 com.google.android.gms.internal.amapi.zzapx)
      (r6v27 com.google.android.gms.internal.amapi.zzapx)
      (r6v43 com.google.android.gms.internal.amapi.zzapx)
      (r6v47 com.google.android.gms.internal.amapi.zzapx)
      (r6v53 com.google.android.gms.internal.amapi.zzapx)
     binds: [B:523:0x0e50, B:520:0x0e21, B:517:0x0df6, B:514:0x0dcb, B:511:0x0da1, B:507:0x0d75, B:499:0x0d41, B:483:0x0cd8, B:460:0x0bef, B:454:0x0ba9, B:450:0x0b67] A[DONT_GENERATE, DONT_INLINE]
      0x0e68: PHI (r9v81 sun.misc.Unsafe) = 
      (r9v57 sun.misc.Unsafe)
      (r9v58 sun.misc.Unsafe)
      (r9v59 sun.misc.Unsafe)
      (r9v60 sun.misc.Unsafe)
      (r9v61 sun.misc.Unsafe)
      (r9v63 sun.misc.Unsafe)
      (r9v65 sun.misc.Unsafe)
      (r9v67 sun.misc.Unsafe)
      (r9v76 sun.misc.Unsafe)
      (r9v77 sun.misc.Unsafe)
      (r1v140 sun.misc.Unsafe)
     binds: [B:523:0x0e50, B:520:0x0e21, B:517:0x0df6, B:514:0x0dcb, B:511:0x0da1, B:507:0x0d75, B:499:0x0d41, B:483:0x0cd8, B:460:0x0bef, B:454:0x0ba9, B:450:0x0b67] A[DONT_GENERATE, DONT_INLINE]
      0x0e68: PHI (r10v61 com.google.android.gms.internal.amapi.zzasu<T>) = 
      (r10v37 com.google.android.gms.internal.amapi.zzasu<T>)
      (r10v38 com.google.android.gms.internal.amapi.zzasu<T>)
      (r10v39 com.google.android.gms.internal.amapi.zzasu<T>)
      (r10v40 com.google.android.gms.internal.amapi.zzasu<T>)
      (r10v41 com.google.android.gms.internal.amapi.zzasu<T>)
      (r10v43 com.google.android.gms.internal.amapi.zzasu<T>)
      (r10v45 com.google.android.gms.internal.amapi.zzasu<T>)
      (r10v47 com.google.android.gms.internal.amapi.zzasu<T>)
      (r10v56 com.google.android.gms.internal.amapi.zzasu<T>)
      (r10v57 com.google.android.gms.internal.amapi.zzasu<T>)
      (r10v62 com.google.android.gms.internal.amapi.zzasu<T>)
     binds: [B:523:0x0e50, B:520:0x0e21, B:517:0x0df6, B:514:0x0dcb, B:511:0x0da1, B:507:0x0d75, B:499:0x0d41, B:483:0x0cd8, B:460:0x0bef, B:454:0x0ba9, B:450:0x0b67] A[DONT_GENERATE, DONT_INLINE]
      0x0e68: PHI (r11v129 int) = 
      (r11v106 int)
      (r11v107 int)
      (r11v108 int)
      (r11v109 int)
      (r11v110 int)
      (r11v112 int)
      (r11v114 int)
      (r11v116 int)
      (r11v125 int)
      (r11v126 int)
      (r11v130 int)
     binds: [B:523:0x0e50, B:520:0x0e21, B:517:0x0df6, B:514:0x0dcb, B:511:0x0da1, B:507:0x0d75, B:499:0x0d41, B:483:0x0cd8, B:460:0x0bef, B:454:0x0ba9, B:450:0x0b67] A[DONT_GENERATE, DONT_INLINE]
      0x0e68: PHI (r13v63 int) = 
      (r13v38 int)
      (r13v39 int)
      (r13v40 int)
      (r13v41 int)
      (r13v42 int)
      (r13v44 int)
      (r13v46 int)
      (r13v48 int)
      (r13v57 int)
      (r13v59 int)
      (r13v64 int)
     binds: [B:523:0x0e50, B:520:0x0e21, B:517:0x0df6, B:514:0x0dcb, B:511:0x0da1, B:507:0x0d75, B:499:0x0d41, B:483:0x0cd8, B:460:0x0bef, B:454:0x0ba9, B:450:0x0b67] A[DONT_GENERATE, DONT_INLINE]
      0x0e68: PHI (r14v81 java.lang.Object) = 
      (r14v55 java.lang.Object)
      (r14v56 java.lang.Object)
      (r14v57 java.lang.Object)
      (r14v58 java.lang.Object)
      (r14v59 java.lang.Object)
      (r14v61 java.lang.Object)
      (r14v63 java.lang.Object)
      (r14v65 java.lang.Object)
      (r14v76 java.lang.Object)
      (r14v77 java.lang.Object)
      (r14v82 java.lang.Object)
     binds: [B:523:0x0e50, B:520:0x0e21, B:517:0x0df6, B:514:0x0dcb, B:511:0x0da1, B:507:0x0d75, B:499:0x0d41, B:483:0x0cd8, B:460:0x0bef, B:454:0x0ba9, B:450:0x0b67] A[DONT_GENERATE, DONT_INLINE]
      0x0e68: PHI (r18v67 int) = 
      (r18v42 int)
      (r18v43 int)
      (r18v44 int)
      (r18v45 int)
      (r18v46 int)
      (r18v48 int)
      (r18v50 int)
      (r18v52 int)
      (r18v62 int)
      (r18v64 int)
      (r18v68 int)
     binds: [B:523:0x0e50, B:520:0x0e21, B:517:0x0df6, B:514:0x0dcb, B:511:0x0da1, B:507:0x0d75, B:499:0x0d41, B:483:0x0cd8, B:460:0x0bef, B:454:0x0ba9, B:450:0x0b67] A[DONT_GENERATE, DONT_INLINE]
      0x0e68: PHI (r22v38 int) = 
      (r22v15 int)
      (r22v16 int)
      (r22v17 int)
      (r22v18 int)
      (r22v19 int)
      (r22v21 int)
      (r22v23 int)
      (r22v25 int)
      (r22v34 int)
      (r22v35 int)
      (r22v39 int)
     binds: [B:523:0x0e50, B:520:0x0e21, B:517:0x0df6, B:514:0x0dcb, B:511:0x0da1, B:507:0x0d75, B:499:0x0d41, B:483:0x0cd8, B:460:0x0bef, B:454:0x0ba9, B:450:0x0b67] A[DONT_GENERATE, DONT_INLINE]
      0x0e68: PHI (r23v41 int) = 
      (r23v14 int)
      (r23v15 int)
      (r23v16 int)
      (r23v17 int)
      (r23v18 int)
      (r23v20 int)
      (r23v22 int)
      (r23v27 int)
      (r23v36 int)
      (r23v38 int)
      (r23v42 int)
     binds: [B:523:0x0e50, B:520:0x0e21, B:517:0x0df6, B:514:0x0dcb, B:511:0x0da1, B:507:0x0d75, B:499:0x0d41, B:483:0x0cd8, B:460:0x0bef, B:454:0x0ba9, B:450:0x0b67] A[DONT_GENERATE, DONT_INLINE]
      0x0e68: PHI (r31v61 java.lang.String) = 
      (r31v38 java.lang.String)
      (r31v39 java.lang.String)
      (r31v40 java.lang.String)
      (r31v41 java.lang.String)
      (r31v42 java.lang.String)
      (r31v44 java.lang.String)
      (r31v46 java.lang.String)
      (r31v48 java.lang.String)
      (r31v57 java.lang.String)
      (r31v58 java.lang.String)
      (r31v62 java.lang.String)
     binds: [B:523:0x0e50, B:520:0x0e21, B:517:0x0df6, B:514:0x0dcb, B:511:0x0da1, B:507:0x0d75, B:499:0x0d41, B:483:0x0cd8, B:460:0x0bef, B:454:0x0ba9, B:450:0x0b67] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:527:0x0e6b  */
    /* JADX WARN: Code duplicated, block: B:529:0x0e7f  */
    /* JADX WARN: Code duplicated, block: B:543:0x0ebc  */
    /* JADX WARN: Code duplicated, block: B:607:0x09b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:651:0x09c8 A[SYNTHETIC] */
    public final int zzc(Object obj, byte[] bArr, int i9, int i10, int i11, zzapx zzapxVar) throws IOException {
        String str;
        zzasu<T> zzasuVar;
        Unsafe unsafe;
        int i12;
        Object obj2;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        zzapx zzapxVar2;
        int i20;
        int iZzh;
        int i21;
        zzapx zzapxVar3;
        Unsafe unsafe2;
        int i22;
        int i23;
        boolean z10;
        int i24;
        int i25;
        Unsafe unsafe3;
        int iZzi;
        int i26;
        int i27;
        Unsafe unsafe4;
        int i28;
        int iZza;
        String str2;
        Unsafe unsafe5;
        int i29;
        int i30;
        zzapx zzapxVar4;
        int i31;
        Unsafe unsafe6;
        int i32;
        int i33;
        int iZzi2;
        int iZzk;
        int i34;
        int i35;
        int i36;
        char c;
        int iZzf;
        int i37;
        Object obj3;
        char c4;
        int iZzk2;
        int i38;
        int i39;
        int iZzl;
        int iZzi3;
        int i40;
        zzapx zzapxVar5;
        int i41;
        int iZza2;
        boolean z11;
        Object obj4;
        Unsafe unsafe7;
        int i42;
        zzasl zzaslVar;
        boolean z12;
        boolean z13;
        zzasu<T> zzasuVar2 = this;
        Object obj5 = obj;
        i10 = i10;
        i11 = i11;
        zzapx zzapxVar6 = zzapxVar;
        int i43 = 3;
        zzB(obj);
        Unsafe unsafe8 = zzb;
        int i44 = -1;
        int iZzm = i9;
        int i45 = -1;
        int iZzq = 0;
        int i46 = 0;
        int i47 = 0;
        int i48 = 1048575;
        while (true) {
            if (iZzm < i10) {
                int iZzj = iZzm + 1;
                int i49 = bArr[iZzm];
                if (i49 < 0) {
                    iZzj = zzapy.zzj(i49, bArr, iZzj, zzapxVar6);
                    i49 = zzapxVar6.zza;
                }
                int i50 = i49 >>> 3;
                iZzq = i50 > i45 ? (i50 < zzasuVar2.zze || i50 > zzasuVar2.zzf) ? i44 : zzasuVar2.zzq(i50, iZzq / i43) : zzasuVar2.zzo(i50);
                if (iZzq != i44) {
                    int i51 = i49 & 7;
                    int[] iArr = zzasuVar2.zzc;
                    int i52 = iArr[iZzq + 1];
                    int iZzr = zzr(i52);
                    long j2 = i52 & 1048575;
                    i47 = i49;
                    if (iZzr <= 17) {
                        int i53 = iArr[iZzq + 2];
                        int i54 = 1 << (i53 >>> 20);
                        int i55 = 1048575;
                        int i56 = i53 & 1048575;
                        if (i56 != i48) {
                            if (i48 != 1048575) {
                                unsafe8.putInt(obj5, i48, i46);
                                i55 = 1048575;
                            }
                            i21 = i56 == i55 ? 0 : unsafe8.getInt(obj5, i56);
                            i48 = i56;
                        } else {
                            i21 = i46;
                            i48 = i48;
                        }
                        switch (iZzr) {
                            case 0:
                                zzapxVar3 = zzapxVar;
                                unsafe2 = unsafe8;
                                i22 = i47 == true ? 1 : 0;
                                z10 = true;
                                i17 = -1;
                                i23 = i50;
                                if (i51 == 1) {
                                    i24 = iZzj + 8;
                                    i25 = i21 | i54;
                                    zzatz.zzo(obj5, j2, Double.longBitsToDouble(zzapy.zzp(bArr, iZzj)));
                                    i10 = i10;
                                    i11 = i11;
                                    i45 = i23;
                                    i44 = i17;
                                    i47 = i22;
                                    unsafe8 = unsafe2;
                                    zzapxVar6 = zzapxVar3;
                                    iZzm = i24;
                                    i48 = i48;
                                    i46 = i25;
                                    i43 = 3;
                                } else {
                                    str = "Failed to parse the message.";
                                    unsafe = unsafe2;
                                    i18 = iZzq;
                                    i20 = iZzj;
                                    i14 = i22;
                                    i16 = i48;
                                    i19 = i23;
                                    i15 = 3;
                                    i46 = i21;
                                    zzasuVar = zzasuVar2;
                                    obj2 = obj5;
                                    zzapxVar2 = zzapxVar3;
                                    i11 = i11;
                                }
                                break;
                            case 1:
                                zzapxVar3 = zzapxVar;
                                unsafe2 = unsafe8;
                                i22 = i47 == true ? 1 : 0;
                                z10 = true;
                                i17 = -1;
                                i23 = i50;
                                if (i51 == 5) {
                                    i24 = iZzj + 4;
                                    i25 = i21 | i54;
                                    zzatz.zzp(obj5, j2, Float.intBitsToFloat(zzapy.zzb(bArr, iZzj)));
                                    i10 = i10;
                                    i11 = i11;
                                    i45 = i23;
                                    i44 = i17;
                                    i47 = i22;
                                    unsafe8 = unsafe2;
                                    zzapxVar6 = zzapxVar3;
                                    iZzm = i24;
                                    i48 = i48;
                                    i46 = i25;
                                    i43 = 3;
                                } else {
                                    str = "Failed to parse the message.";
                                    unsafe = unsafe2;
                                    i18 = iZzq;
                                    i20 = iZzj;
                                    i14 = i22;
                                    i16 = i48;
                                    i19 = i23;
                                    i15 = 3;
                                    i46 = i21;
                                    zzasuVar = zzasuVar2;
                                    obj2 = obj5;
                                    zzapxVar2 = zzapxVar3;
                                    i11 = i11;
                                }
                                break;
                            case 2:
                            case 3:
                                zzapxVar3 = zzapxVar;
                                unsafe2 = unsafe8;
                                i22 = i47 == true ? 1 : 0;
                                i17 = -1;
                                i23 = i50;
                                if (i51 == 0) {
                                    int i57 = i21 | i54;
                                    int iZzl2 = zzapy.zzl(bArr, iZzj, zzapxVar3);
                                    unsafe2.putLong(obj, j2, zzapxVar3.zzb);
                                    i10 = i10;
                                    i11 = i11;
                                    zzapxVar6 = zzapxVar3;
                                    iZzm = iZzl2;
                                    i48 = i48;
                                    i43 = 3;
                                    i46 = i57;
                                    i45 = i23;
                                    i47 = i22 == true ? 1 : 0;
                                    unsafe8 = unsafe2;
                                    i44 = -1;
                                } else {
                                    str = "Failed to parse the message.";
                                    unsafe = unsafe2;
                                    i18 = iZzq;
                                    i20 = iZzj;
                                    i14 = i22;
                                    i16 = i48;
                                    i19 = i23;
                                    i15 = 3;
                                    i46 = i21;
                                    zzasuVar = zzasuVar2;
                                    obj2 = obj5;
                                    zzapxVar2 = zzapxVar3;
                                    i11 = i11;
                                }
                                break;
                            case 4:
                            case 11:
                                zzapxVar3 = zzapxVar;
                                unsafe2 = unsafe8;
                                i22 = i47 == true ? 1 : 0;
                                i17 = -1;
                                i23 = i50;
                                if (i51 == 0) {
                                    int i58 = i21 | i54;
                                    int iZzi4 = zzapy.zzi(bArr, iZzj, zzapxVar3);
                                    unsafe2.putInt(obj5, j2, zzapxVar3.zza);
                                    i10 = i10;
                                    i11 = i11;
                                    i45 = i23;
                                    i44 = -1;
                                    i47 = i22 == true ? 1 : 0;
                                    unsafe8 = unsafe2;
                                    zzapxVar6 = zzapxVar3;
                                    iZzm = iZzi4;
                                    i43 = 3;
                                    int i59 = i48;
                                    i46 = i58;
                                    i48 = i59;
                                } else {
                                    str = "Failed to parse the message.";
                                    unsafe = unsafe2;
                                    i18 = iZzq;
                                    i20 = iZzj;
                                    i14 = i22;
                                    i16 = i48;
                                    i19 = i23;
                                    i15 = 3;
                                    i46 = i21;
                                    zzasuVar = zzasuVar2;
                                    obj2 = obj5;
                                    zzapxVar2 = zzapxVar3;
                                    i11 = i11;
                                }
                                break;
                            case 5:
                            case 14:
                                zzapxVar3 = zzapxVar;
                                unsafe2 = unsafe8;
                                i22 = i47 == true ? 1 : 0;
                                i17 = -1;
                                i23 = i50;
                                if (i51 == 1) {
                                    int i60 = iZzj + 8;
                                    int i61 = i54 | i21;
                                    long jZzp = zzapy.zzp(bArr, iZzj);
                                    unsafe3 = unsafe2;
                                    unsafe2.putLong(obj, j2, jZzp);
                                    i10 = i10;
                                    zzapxVar6 = zzapxVar3;
                                    iZzm = i60;
                                    i45 = i23;
                                    i43 = 3;
                                    i46 = i61;
                                    i47 = i22 == true ? 1 : 0;
                                    i44 = -1;
                                    unsafe8 = unsafe3;
                                } else {
                                    str = "Failed to parse the message.";
                                    unsafe = unsafe2;
                                    i18 = iZzq;
                                    i20 = iZzj;
                                    i14 = i22;
                                    i16 = i48;
                                    i19 = i23;
                                    i15 = 3;
                                    i46 = i21;
                                    zzasuVar = zzasuVar2;
                                    obj2 = obj5;
                                    zzapxVar2 = zzapxVar3;
                                    i11 = i11;
                                }
                                break;
                            case 6:
                            case 13:
                                zzapxVar3 = zzapxVar;
                                unsafe2 = unsafe8;
                                i22 = i47 == true ? 1 : 0;
                                i17 = -1;
                                i23 = i50;
                                if (i51 == 5) {
                                    iZzi = iZzj + 4;
                                    i26 = i21 | i54;
                                    unsafe2.putInt(obj5, j2, zzapy.zzb(bArr, iZzj));
                                    i10 = i10;
                                    i11 = i11;
                                    i48 = i48;
                                    i45 = i23;
                                    i44 = i17;
                                    i46 = i26;
                                    i47 = i22;
                                    i43 = 3;
                                    unsafe8 = unsafe2;
                                    zzapxVar6 = zzapxVar3;
                                    iZzm = iZzi;
                                } else {
                                    str = "Failed to parse the message.";
                                    unsafe = unsafe2;
                                    i18 = iZzq;
                                    i20 = iZzj;
                                    i14 = i22;
                                    i16 = i48;
                                    i19 = i23;
                                    i15 = 3;
                                    i46 = i21;
                                    zzasuVar = zzasuVar2;
                                    obj2 = obj5;
                                    zzapxVar2 = zzapxVar3;
                                    i11 = i11;
                                }
                                break;
                            case 7:
                                zzapxVar3 = zzapxVar;
                                unsafe2 = unsafe8;
                                i22 = i47 == true ? 1 : 0;
                                i17 = -1;
                                i23 = i50;
                                if (i51 == 0) {
                                    int i62 = i21 | i54;
                                    int iZzl3 = zzapy.zzl(bArr, iZzj, zzapxVar3);
                                    zzatz.zzm(obj5, j2, zzapxVar3.zzb != 0);
                                    i10 = i10;
                                    i11 = i11;
                                    i48 = i48;
                                    i45 = i23;
                                    i44 = -1;
                                    i46 = i62;
                                    i47 = i22 == true ? 1 : 0;
                                    unsafe8 = unsafe2;
                                    zzapxVar6 = zzapxVar3;
                                    iZzm = iZzl3;
                                    i43 = 3;
                                } else {
                                    str = "Failed to parse the message.";
                                    unsafe = unsafe2;
                                    i18 = iZzq;
                                    i20 = iZzj;
                                    i14 = i22;
                                    i16 = i48;
                                    i19 = i23;
                                    i15 = 3;
                                    i46 = i21;
                                    zzasuVar = zzasuVar2;
                                    obj2 = obj5;
                                    zzapxVar2 = zzapxVar3;
                                    i11 = i11;
                                }
                                break;
                            case 8:
                                zzapxVar3 = zzapxVar;
                                unsafe2 = unsafe8;
                                i22 = i47 == true ? 1 : 0;
                                i17 = -1;
                                i23 = i50;
                                if (i51 == 2) {
                                    if (zzK(i52)) {
                                        i26 = i21 | i54;
                                        iZzi = zzapy.zzg(bArr, iZzj, zzapxVar3);
                                    } else {
                                        iZzi = zzapy.zzi(bArr, iZzj, zzapxVar3);
                                        int i63 = zzapxVar3.zza;
                                        if (i63 < 0) {
                                            throw new zzasa("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                        }
                                        i26 = i21 | i54;
                                        if (i63 == 0) {
                                            zzapxVar3.zzc = "";
                                        } else {
                                            zzapxVar3.zzc = new String(bArr, iZzi, i63, StandardCharsets.UTF_8);
                                            iZzi += i63;
                                        }
                                    }
                                    unsafe2.putObject(obj5, j2, zzapxVar3.zzc);
                                    i10 = i10;
                                    i11 = i11;
                                    i48 = i48;
                                    i45 = i23;
                                    i44 = i17;
                                    i46 = i26;
                                    i47 = i22;
                                    i43 = 3;
                                    unsafe8 = unsafe2;
                                    zzapxVar6 = zzapxVar3;
                                    iZzm = iZzi;
                                } else {
                                    str = "Failed to parse the message.";
                                    unsafe = unsafe2;
                                    i18 = iZzq;
                                    i20 = iZzj;
                                    i14 = i22;
                                    i16 = i48;
                                    i19 = i23;
                                    i15 = 3;
                                    i46 = i21;
                                    zzasuVar = zzasuVar2;
                                    obj2 = obj5;
                                    zzapxVar2 = zzapxVar3;
                                    i11 = i11;
                                }
                                break;
                            case 9:
                                zzapxVar3 = zzapxVar;
                                Unsafe unsafe9 = unsafe8;
                                i22 = i47 == true ? 1 : 0;
                                i17 = -1;
                                if (i51 == 2) {
                                    int i64 = i21 | i54;
                                    Object objZzy = zzasuVar2.zzy(obj5, iZzq);
                                    int i65 = iZzj;
                                    unsafe3 = unsafe9;
                                    i10 = i10;
                                    int iZzn = zzapy.zzn(objZzy, zzasuVar2.zzv(iZzq), bArr, i65, i10, zzapxVar);
                                    zzasuVar2.zzH(obj5, iZzq, objZzy);
                                    zzapxVar6 = zzapxVar3;
                                    i44 = -1;
                                    i43 = 3;
                                    iZzm = iZzn;
                                    i46 = i64;
                                    i45 = i50;
                                    i47 = i22 == true ? 1 : 0;
                                    unsafe8 = unsafe3;
                                } else {
                                    i23 = i50;
                                    unsafe2 = unsafe9;
                                    str = "Failed to parse the message.";
                                    unsafe = unsafe2;
                                    i18 = iZzq;
                                    i20 = iZzj;
                                    i14 = i22;
                                    i16 = i48;
                                    i19 = i23;
                                    i15 = 3;
                                    i46 = i21;
                                    zzasuVar = zzasuVar2;
                                    obj2 = obj5;
                                    zzapxVar2 = zzapxVar3;
                                    i11 = i11;
                                }
                                break;
                            case 10:
                                zzapxVar3 = zzapxVar;
                                i27 = i50;
                                unsafe4 = unsafe8;
                                i22 = i47 == true ? 1 : 0;
                                i17 = -1;
                                if (i51 == 2) {
                                    i28 = i21 | i54;
                                    iZza = zzapy.zza(bArr, iZzj, zzapxVar3);
                                    unsafe4.putObject(obj5, j2, zzapxVar3.zzc);
                                    zzapxVar6 = zzapxVar3;
                                    i45 = i27;
                                    i47 = i22;
                                    i44 = i17;
                                    i46 = i28;
                                    iZzm = iZza;
                                    unsafe8 = unsafe4;
                                    i43 = 3;
                                } else {
                                    unsafe2 = unsafe4;
                                    i23 = i27;
                                    str = "Failed to parse the message.";
                                    unsafe = unsafe2;
                                    i18 = iZzq;
                                    i20 = iZzj;
                                    i14 = i22;
                                    i16 = i48;
                                    i19 = i23;
                                    i15 = 3;
                                    i46 = i21;
                                    zzasuVar = zzasuVar2;
                                    obj2 = obj5;
                                    zzapxVar2 = zzapxVar3;
                                    i11 = i11;
                                }
                                break;
                            case 12:
                                zzapxVar3 = zzapxVar;
                                i27 = i50;
                                unsafe4 = unsafe8;
                                i22 = i47 == true ? 1 : 0;
                                i17 = -1;
                                if (i51 == 0) {
                                    int iZzi5 = zzapy.zzi(bArr, iZzj, zzapxVar3);
                                    int i66 = zzapxVar3.zza;
                                    zzarp zzarpVarZzu = zzasuVar2.zzu(iZzq);
                                    if ((i52 & Integer.MIN_VALUE) == 0 || zzarpVarZzu == null || zzarpVarZzu.zza(i66)) {
                                        i21 |= i54;
                                        unsafe4.putInt(obj5, j2, i66);
                                    } else {
                                        zzd(obj).zzj(i22 == true ? 1 : 0, Long.valueOf(i66));
                                    }
                                    zzapxVar6 = zzapxVar3;
                                    i45 = i27;
                                    i47 = i22 == true ? 1 : 0;
                                    i44 = -1;
                                    iZzm = iZzi5;
                                    i46 = i21;
                                    unsafe8 = unsafe4;
                                    i43 = 3;
                                } else {
                                    unsafe2 = unsafe4;
                                    i23 = i27;
                                    str = "Failed to parse the message.";
                                    unsafe = unsafe2;
                                    i18 = iZzq;
                                    i20 = iZzj;
                                    i14 = i22;
                                    i16 = i48;
                                    i19 = i23;
                                    i15 = 3;
                                    i46 = i21;
                                    zzasuVar = zzasuVar2;
                                    obj2 = obj5;
                                    zzapxVar2 = zzapxVar3;
                                    i11 = i11;
                                }
                                break;
                            case 15:
                                zzapxVar3 = zzapxVar;
                                i27 = i50;
                                Unsafe unsafe10 = unsafe8;
                                i22 = i47 == true ? 1 : 0;
                                i17 = -1;
                                if (i51 == 0) {
                                    i28 = i21 | i54;
                                    iZza = zzapy.zzi(bArr, iZzj, zzapxVar3);
                                    unsafe4 = unsafe10;
                                    unsafe4.putInt(obj5, j2, zzaqo.zzH(zzapxVar3.zza));
                                    zzapxVar6 = zzapxVar3;
                                    i45 = i27;
                                    i47 = i22;
                                    i44 = i17;
                                    i46 = i28;
                                    iZzm = iZza;
                                    unsafe8 = unsafe4;
                                    i43 = 3;
                                } else {
                                    i23 = i27;
                                    unsafe2 = unsafe10;
                                    str = "Failed to parse the message.";
                                    unsafe = unsafe2;
                                    i18 = iZzq;
                                    i20 = iZzj;
                                    i14 = i22;
                                    i16 = i48;
                                    i19 = i23;
                                    i15 = 3;
                                    i46 = i21;
                                    zzasuVar = zzasuVar2;
                                    obj2 = obj5;
                                    zzapxVar2 = zzapxVar3;
                                    i11 = i11;
                                }
                                break;
                            case 16:
                                Unsafe unsafe11 = unsafe8;
                                i22 = i47 == true ? 1 : 0;
                                i17 = -1;
                                if (i51 == 0) {
                                    int i67 = i21 | i54;
                                    int iZzl4 = zzapy.zzl(bArr, iZzj, zzapxVar);
                                    unsafe11.putLong(obj, j2, zzaqo.zzJ(zzapxVar.zzb));
                                    i10 = i10;
                                    i11 = i11;
                                    zzapxVar6 = zzapxVar;
                                    iZzm = iZzl4;
                                    i45 = i50;
                                    i47 = i22 == true ? 1 : 0;
                                    i48 = i48;
                                    i44 = -1;
                                    unsafe8 = unsafe11;
                                    i43 = 3;
                                    i46 = i67;
                                } else {
                                    zzapxVar3 = zzapxVar;
                                    i23 = i50;
                                    unsafe2 = unsafe11;
                                    str = "Failed to parse the message.";
                                    unsafe = unsafe2;
                                    i18 = iZzq;
                                    i20 = iZzj;
                                    i14 = i22;
                                    i16 = i48;
                                    i19 = i23;
                                    i15 = 3;
                                    i46 = i21;
                                    zzasuVar = zzasuVar2;
                                    obj2 = obj5;
                                    zzapxVar2 = zzapxVar3;
                                    i11 = i11;
                                }
                                break;
                            default:
                                if (i51 == 3) {
                                    int i68 = i21 | i54;
                                    Object objZzy2 = zzasuVar2.zzy(obj5, iZzq);
                                    iZzm = zzapy.zzm(objZzy2, zzasuVar2.zzv(iZzq), bArr, iZzj, i10, (i50 << 3) | 4, zzapxVar);
                                    zzasuVar2.zzH(obj5, iZzq, objZzy2);
                                    i45 = i50;
                                    iZzq = iZzq;
                                    i48 = i48;
                                    i44 = -1;
                                    unsafe8 = unsafe8;
                                    i10 = i10;
                                    i11 = i11;
                                    i46 = i68;
                                    i43 = 3;
                                    zzapxVar6 = zzapxVar;
                                } else {
                                    i17 = -1;
                                    zzapxVar3 = zzapxVar;
                                    unsafe2 = unsafe8;
                                    i22 = i47 == true ? 1 : 0;
                                    i23 = i50;
                                    str = "Failed to parse the message.";
                                    unsafe = unsafe2;
                                    i18 = iZzq;
                                    i20 = iZzj;
                                    i14 = i22;
                                    i16 = i48;
                                    i19 = i23;
                                    i15 = 3;
                                    i46 = i21;
                                    zzasuVar = zzasuVar2;
                                    obj2 = obj5;
                                    zzapxVar2 = zzapxVar3;
                                    i11 = i11;
                                }
                                break;
                        }
                    } else {
                        zzapx zzapxVar7 = zzapxVar6;
                        i16 = i48;
                        Unsafe unsafe12 = unsafe8;
                        i17 = -1;
                        i19 = i50;
                        if (iZzr != 27) {
                            zzapxVar4 = zzapxVar7;
                            int i69 = i47 == true ? 1 : 0;
                            if (iZzr <= 49) {
                                long j3 = i52;
                                zzart zzartVar = (zzart) unsafe12.getObject(obj5, j2);
                                if (!zzartVar.zzc()) {
                                    int size = zzartVar.size();
                                    zzart zzartVarZzd = zzartVar.zzd(size + size);
                                    unsafe12.putObject(obj5, j2, zzartVarZzd);
                                    zzartVar = zzartVarZzd;
                                }
                                switch (iZzr) {
                                    case 18:
                                    case 35:
                                        str = "Failed to parse the message.";
                                        i31 = i10;
                                        unsafe6 = unsafe12;
                                        i32 = iZzq;
                                        zzart zzartVar2 = zzartVar;
                                        i33 = iZzj;
                                        if (i51 == 2) {
                                            zzaqv zzaqvVar = (zzaqv) zzartVar2;
                                            iZzi2 = zzapy.zzi(bArr, i33, zzapxVar4);
                                            int i70 = zzapxVar4.zza;
                                            int i71 = iZzi2 + i70;
                                            if (i71 > bArr.length) {
                                                throw new zzasa("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            zzaqvVar.zzg((i70 / 8) + zzaqvVar.size());
                                            while (iZzi2 < i71) {
                                                zzaqvVar.zzf(Double.longBitsToDouble(zzapy.zzp(bArr, iZzi2)));
                                                iZzi2 += 8;
                                            }
                                            if (iZzi2 != i71) {
                                                throw new zzasa("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            iZzm = iZzi2;
                                        } else if (i51 == 1) {
                                            int i72 = i33 + 8;
                                            zzaqv zzaqvVar2 = (zzaqv) zzartVar2;
                                            zzaqvVar2.zzf(Double.longBitsToDouble(zzapy.zzp(bArr, i33)));
                                            while (i72 < i31) {
                                                int iZzi6 = zzapy.zzi(bArr, i72, zzapxVar4);
                                                if (i69 == zzapxVar4.zza) {
                                                    zzaqvVar2.zzf(Double.longBitsToDouble(zzapy.zzp(bArr, iZzi6)));
                                                    i72 = iZzi6 + 8;
                                                } else {
                                                    iZzm = i72;
                                                }
                                            }
                                            iZzm = i72;
                                        } else {
                                            iZzm = i33;
                                        }
                                        if (iZzm != i33) {
                                            i11 = i11;
                                            i10 = i31;
                                            i45 = i19;
                                            i48 = i16;
                                            i44 = -1;
                                            i43 = 3;
                                            obj5 = obj;
                                            i47 = i69;
                                            iZzq = i32;
                                            zzapxVar6 = zzapxVar4;
                                            unsafe8 = unsafe6;
                                        } else {
                                            i11 = i11;
                                            i18 = i32;
                                            i20 = iZzm;
                                            i14 = i69;
                                            unsafe = unsafe6;
                                            i15 = 3;
                                            zzasuVar = zzasuVar2;
                                            zzapxVar2 = zzapxVar4;
                                            obj2 = obj;
                                        }
                                        break;
                                    case 19:
                                    case 36:
                                        str = "Failed to parse the message.";
                                        i31 = i10;
                                        unsafe6 = unsafe12;
                                        i32 = iZzq;
                                        zzart zzartVar3 = zzartVar;
                                        i33 = iZzj;
                                        if (i51 != 2) {
                                            if (i51 == 5) {
                                                iZzk = i33 + 4;
                                                zzarf zzarfVar = (zzarf) zzartVar3;
                                                zzarfVar.zzf(Float.intBitsToFloat(zzapy.zzb(bArr, i33)));
                                                while (iZzk < i31) {
                                                    int iZzi7 = zzapy.zzi(bArr, iZzk, zzapxVar4);
                                                    if (i69 != zzapxVar4.zza) {
                                                        iZzm = iZzk;
                                                        if (iZzm != i33) {
                                                            i11 = i11;
                                                            i10 = i31;
                                                            i45 = i19;
                                                            i48 = i16;
                                                            i44 = -1;
                                                            i43 = 3;
                                                            obj5 = obj;
                                                            i47 = i69;
                                                            iZzq = i32;
                                                            zzapxVar6 = zzapxVar4;
                                                            unsafe8 = unsafe6;
                                                        } else {
                                                            i11 = i11;
                                                            i18 = i32;
                                                            i20 = iZzm;
                                                            i14 = i69;
                                                            unsafe = unsafe6;
                                                            i15 = 3;
                                                            zzasuVar = zzasuVar2;
                                                            zzapxVar2 = zzapxVar4;
                                                            obj2 = obj;
                                                        }
                                                    } else {
                                                        zzarfVar.zzf(Float.intBitsToFloat(zzapy.zzb(bArr, iZzi7)));
                                                        iZzk = iZzi7 + 4;
                                                    }
                                                    break;
                                                }
                                                iZzm = iZzk;
                                                if (iZzm != i33) {
                                                    i11 = i11;
                                                    i10 = i31;
                                                    i45 = i19;
                                                    i48 = i16;
                                                    i44 = -1;
                                                    i43 = 3;
                                                    obj5 = obj;
                                                    i47 = i69;
                                                    iZzq = i32;
                                                    zzapxVar6 = zzapxVar4;
                                                    unsafe8 = unsafe6;
                                                } else {
                                                    i11 = i11;
                                                    i18 = i32;
                                                    i20 = iZzm;
                                                    i14 = i69;
                                                    unsafe = unsafe6;
                                                    i15 = 3;
                                                    zzasuVar = zzasuVar2;
                                                    zzapxVar2 = zzapxVar4;
                                                    obj2 = obj;
                                                }
                                            }
                                            iZzm = i33;
                                            if (iZzm != i33) {
                                                i11 = i11;
                                                i10 = i31;
                                                i45 = i19;
                                                i48 = i16;
                                                i44 = -1;
                                                i43 = 3;
                                                obj5 = obj;
                                                i47 = i69;
                                                iZzq = i32;
                                                zzapxVar6 = zzapxVar4;
                                                unsafe8 = unsafe6;
                                            } else {
                                                i11 = i11;
                                                i18 = i32;
                                                i20 = iZzm;
                                                i14 = i69;
                                                unsafe = unsafe6;
                                                i15 = 3;
                                                zzasuVar = zzasuVar2;
                                                zzapxVar2 = zzapxVar4;
                                                obj2 = obj;
                                            }
                                            break;
                                        } else {
                                            zzarf zzarfVar2 = (zzarf) zzartVar3;
                                            iZzi2 = zzapy.zzi(bArr, i33, zzapxVar4);
                                            int i73 = zzapxVar4.zza;
                                            int i74 = iZzi2 + i73;
                                            if (i74 > bArr.length) {
                                                throw new zzasa("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            zzarfVar2.zzg((i73 / 4) + zzarfVar2.size());
                                            while (iZzi2 < i74) {
                                                zzarfVar2.zzf(Float.intBitsToFloat(zzapy.zzb(bArr, iZzi2)));
                                                iZzi2 += 4;
                                            }
                                            if (iZzi2 != i74) {
                                                throw new zzasa("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            iZzm = iZzi2;
                                            if (iZzm != i33) {
                                                i11 = i11;
                                                i10 = i31;
                                                i45 = i19;
                                                i48 = i16;
                                                i44 = -1;
                                                i43 = 3;
                                                obj5 = obj;
                                                i47 = i69;
                                                iZzq = i32;
                                                zzapxVar6 = zzapxVar4;
                                                unsafe8 = unsafe6;
                                            } else {
                                                i11 = i11;
                                                i18 = i32;
                                                i20 = iZzm;
                                                i14 = i69;
                                                unsafe = unsafe6;
                                                i15 = 3;
                                                zzasuVar = zzasuVar2;
                                                zzapxVar2 = zzapxVar4;
                                                obj2 = obj;
                                            }
                                        }
                                        break;
                                    case 20:
                                    case 21:
                                    case 37:
                                    case 38:
                                        str = "Failed to parse the message.";
                                        i31 = i10;
                                        unsafe6 = unsafe12;
                                        i32 = iZzq;
                                        zzart zzartVar4 = zzartVar;
                                        i33 = iZzj;
                                        if (i51 != 2) {
                                            if (i51 == 0) {
                                                zzasf zzasfVar = (zzasf) zzartVar4;
                                                iZzi2 = zzapy.zzl(bArr, i33, zzapxVar4);
                                                zzasfVar.zzf(zzapxVar4.zzb);
                                                while (iZzi2 < i31) {
                                                    int iZzi8 = zzapy.zzi(bArr, iZzi2, zzapxVar4);
                                                    if (i69 == zzapxVar4.zza) {
                                                        iZzi2 = zzapy.zzl(bArr, iZzi8, zzapxVar4);
                                                        zzasfVar.zzf(zzapxVar4.zzb);
                                                    }
                                                }
                                            }
                                            iZzm = i33;
                                            if (iZzm != i33) {
                                                i11 = i11;
                                                i10 = i31;
                                                i45 = i19;
                                                i48 = i16;
                                                i44 = -1;
                                                i43 = 3;
                                                obj5 = obj;
                                                i47 = i69;
                                                iZzq = i32;
                                                zzapxVar6 = zzapxVar4;
                                                unsafe8 = unsafe6;
                                            } else {
                                                i11 = i11;
                                                i18 = i32;
                                                i20 = iZzm;
                                                i14 = i69;
                                                unsafe = unsafe6;
                                                i15 = 3;
                                                zzasuVar = zzasuVar2;
                                                zzapxVar2 = zzapxVar4;
                                                obj2 = obj;
                                            }
                                        } else {
                                            zzasf zzasfVar2 = (zzasf) zzartVar4;
                                            iZzi2 = zzapy.zzi(bArr, i33, zzapxVar4);
                                            int i75 = zzapxVar4.zza + iZzi2;
                                            while (iZzi2 < i75) {
                                                iZzi2 = zzapy.zzl(bArr, iZzi2, zzapxVar4);
                                                zzasfVar2.zzf(zzapxVar4.zzb);
                                            }
                                            if (iZzi2 != i75) {
                                                throw new zzasa("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        }
                                        iZzm = iZzi2;
                                        if (iZzm != i33) {
                                            i11 = i11;
                                            i10 = i31;
                                            i45 = i19;
                                            i48 = i16;
                                            i44 = -1;
                                            i43 = 3;
                                            obj5 = obj;
                                            i47 = i69;
                                            iZzq = i32;
                                            zzapxVar6 = zzapxVar4;
                                            unsafe8 = unsafe6;
                                        } else {
                                            i11 = i11;
                                            i18 = i32;
                                            i20 = iZzm;
                                            i14 = i69;
                                            unsafe = unsafe6;
                                            i15 = 3;
                                            zzasuVar = zzasuVar2;
                                            zzapxVar2 = zzapxVar4;
                                            obj2 = obj;
                                        }
                                        break;
                                    case 22:
                                    case 29:
                                    case 39:
                                    case 43:
                                        str = "Failed to parse the message.";
                                        i31 = i10;
                                        unsafe6 = unsafe12;
                                        i34 = iZzq;
                                        i35 = i69 == true ? 1 : 0;
                                        zzart zzartVar5 = zzartVar;
                                        i36 = iZzj;
                                        c = 2;
                                        if (i51 != 2) {
                                            if (i51 == 0) {
                                                i33 = i36;
                                                i69 = i35 == true ? 1 : 0;
                                                iZzk = zzapy.zzk(i35 == true ? 1 : 0, bArr, i36, i10, zzartVar5, zzapxVar);
                                                i32 = i34;
                                                iZzm = iZzk;
                                                if (iZzm != i33) {
                                                    i11 = i11;
                                                    i10 = i31;
                                                    i45 = i19;
                                                    i48 = i16;
                                                    i44 = -1;
                                                    i43 = 3;
                                                    obj5 = obj;
                                                    i47 = i69;
                                                    iZzq = i32;
                                                    zzapxVar6 = zzapxVar4;
                                                    unsafe8 = unsafe6;
                                                } else {
                                                    i11 = i11;
                                                    i18 = i32;
                                                    i20 = iZzm;
                                                    i14 = i69;
                                                    unsafe = unsafe6;
                                                    i15 = 3;
                                                    zzasuVar = zzasuVar2;
                                                    zzapxVar2 = zzapxVar4;
                                                    obj2 = obj;
                                                }
                                            }
                                            i33 = i36;
                                            i69 = i35;
                                            i32 = i34;
                                            iZzm = i33;
                                            if (iZzm != i33) {
                                                i11 = i11;
                                                i10 = i31;
                                                i45 = i19;
                                                i48 = i16;
                                                i44 = -1;
                                                i43 = 3;
                                                obj5 = obj;
                                                i47 = i69;
                                                iZzq = i32;
                                                zzapxVar6 = zzapxVar4;
                                                unsafe8 = unsafe6;
                                            } else {
                                                i11 = i11;
                                                i18 = i32;
                                                i20 = iZzm;
                                                i14 = i69;
                                                unsafe = unsafe6;
                                                i15 = 3;
                                                zzasuVar = zzasuVar2;
                                                zzapxVar2 = zzapxVar4;
                                                obj2 = obj;
                                            }
                                            break;
                                        } else {
                                            iZzf = zzapy.zzf(bArr, i36, zzartVar5, zzapxVar4);
                                            iZzm = iZzf;
                                            i33 = i36;
                                            i69 = i35;
                                            i32 = i34;
                                            if (iZzm != i33) {
                                                i11 = i11;
                                                i10 = i31;
                                                i45 = i19;
                                                i48 = i16;
                                                i44 = -1;
                                                i43 = 3;
                                                obj5 = obj;
                                                i47 = i69;
                                                iZzq = i32;
                                                zzapxVar6 = zzapxVar4;
                                                unsafe8 = unsafe6;
                                            } else {
                                                i11 = i11;
                                                i18 = i32;
                                                i20 = iZzm;
                                                i14 = i69;
                                                unsafe = unsafe6;
                                                i15 = 3;
                                                zzasuVar = zzasuVar2;
                                                zzapxVar2 = zzapxVar4;
                                                obj2 = obj;
                                            }
                                        }
                                        break;
                                    case 23:
                                    case 32:
                                    case 40:
                                    case 46:
                                        str = "Failed to parse the message.";
                                        i31 = i10;
                                        unsafe6 = unsafe12;
                                        i34 = iZzq;
                                        i35 = i69 == true ? 1 : 0;
                                        zzart zzartVar6 = zzartVar;
                                        i36 = iZzj;
                                        c = 2;
                                        if (i51 == 2) {
                                            zzasf zzasfVar3 = (zzasf) zzartVar6;
                                            iZzf = zzapy.zzi(bArr, i36, zzapxVar4);
                                            int i76 = zzapxVar4.zza;
                                            int i77 = iZzf + i76;
                                            if (i77 > bArr.length) {
                                                throw new zzasa("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            zzasfVar3.zzg((i76 / 8) + zzasfVar3.size());
                                            while (iZzf < i77) {
                                                zzasfVar3.zzf(zzapy.zzp(bArr, iZzf));
                                                iZzf += 8;
                                            }
                                            if (iZzf != i77) {
                                                throw new zzasa("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            iZzm = iZzf;
                                            i33 = i36;
                                            i69 = i35;
                                            i32 = i34;
                                            if (iZzm != i33) {
                                                i11 = i11;
                                                i10 = i31;
                                                i45 = i19;
                                                i48 = i16;
                                                i44 = -1;
                                                i43 = 3;
                                                obj5 = obj;
                                                i47 = i69;
                                                iZzq = i32;
                                                zzapxVar6 = zzapxVar4;
                                                unsafe8 = unsafe6;
                                            } else {
                                                i11 = i11;
                                                i18 = i32;
                                                i20 = iZzm;
                                                i14 = i69;
                                                unsafe = unsafe6;
                                                i15 = 3;
                                                zzasuVar = zzasuVar2;
                                                zzapxVar2 = zzapxVar4;
                                                obj2 = obj;
                                            }
                                        } else if (i51 == 1) {
                                            i37 = i36 + 8;
                                            zzasf zzasfVar4 = (zzasf) zzartVar6;
                                            zzasfVar4.zzf(zzapy.zzp(bArr, i36));
                                            while (i37 < i31) {
                                                int iZzi9 = zzapy.zzi(bArr, i37, zzapxVar4);
                                                if (i35 != zzapxVar4.zza) {
                                                    i33 = i36;
                                                    i69 = i35;
                                                    i32 = i34;
                                                    iZzm = i37;
                                                    if (iZzm != i33) {
                                                        i11 = i11;
                                                        i10 = i31;
                                                        i45 = i19;
                                                        i48 = i16;
                                                        i44 = -1;
                                                        i43 = 3;
                                                        obj5 = obj;
                                                        i47 = i69;
                                                        iZzq = i32;
                                                        zzapxVar6 = zzapxVar4;
                                                        unsafe8 = unsafe6;
                                                    } else {
                                                        i11 = i11;
                                                        i18 = i32;
                                                        i20 = iZzm;
                                                        i14 = i69;
                                                        unsafe = unsafe6;
                                                        i15 = 3;
                                                        zzasuVar = zzasuVar2;
                                                        zzapxVar2 = zzapxVar4;
                                                        obj2 = obj;
                                                    }
                                                } else {
                                                    zzasfVar4.zzf(zzapy.zzp(bArr, iZzi9));
                                                    i37 = iZzi9 + 8;
                                                }
                                                break;
                                            }
                                            i33 = i36;
                                            i69 = i35;
                                            i32 = i34;
                                            iZzm = i37;
                                            if (iZzm != i33) {
                                                i11 = i11;
                                                i10 = i31;
                                                i45 = i19;
                                                i48 = i16;
                                                i44 = -1;
                                                i43 = 3;
                                                obj5 = obj;
                                                i47 = i69;
                                                iZzq = i32;
                                                zzapxVar6 = zzapxVar4;
                                                unsafe8 = unsafe6;
                                            } else {
                                                i11 = i11;
                                                i18 = i32;
                                                i20 = iZzm;
                                                i14 = i69;
                                                unsafe = unsafe6;
                                                i15 = 3;
                                                zzasuVar = zzasuVar2;
                                                zzapxVar2 = zzapxVar4;
                                                obj2 = obj;
                                            }
                                        } else {
                                            i33 = i36;
                                            i69 = i35 == true ? 1 : 0;
                                            i32 = i34;
                                            iZzm = i33;
                                            if (iZzm != i33) {
                                                i11 = i11;
                                                i10 = i31;
                                                i45 = i19;
                                                i48 = i16;
                                                i44 = -1;
                                                i43 = 3;
                                                obj5 = obj;
                                                i47 = i69;
                                                iZzq = i32;
                                                zzapxVar6 = zzapxVar4;
                                                unsafe8 = unsafe6;
                                            } else {
                                                i11 = i11;
                                                i18 = i32;
                                                i20 = iZzm;
                                                i14 = i69;
                                                unsafe = unsafe6;
                                                i15 = 3;
                                                zzasuVar = zzasuVar2;
                                                zzapxVar2 = zzapxVar4;
                                                obj2 = obj;
                                            }
                                        }
                                        break;
                                    case 24:
                                    case 31:
                                    case 41:
                                    case 45:
                                        str = "Failed to parse the message.";
                                        i31 = i10;
                                        unsafe6 = unsafe12;
                                        i34 = iZzq;
                                        i35 = i69 == true ? 1 : 0;
                                        zzart zzartVar7 = zzartVar;
                                        i36 = iZzj;
                                        c = 2;
                                        if (i51 != 2) {
                                            if (i51 == 5) {
                                                i37 = i36 + 4;
                                                zzarn zzarnVar = (zzarn) zzartVar7;
                                                zzarnVar.zzh(zzapy.zzb(bArr, i36));
                                                while (i37 < i31) {
                                                    int iZzi10 = zzapy.zzi(bArr, i37, zzapxVar4);
                                                    if (i35 != zzapxVar4.zza) {
                                                        i33 = i36;
                                                        i69 = i35;
                                                        i32 = i34;
                                                        iZzm = i37;
                                                        if (iZzm != i33) {
                                                            i11 = i11;
                                                            i10 = i31;
                                                            i45 = i19;
                                                            i48 = i16;
                                                            i44 = -1;
                                                            i43 = 3;
                                                            obj5 = obj;
                                                            i47 = i69;
                                                            iZzq = i32;
                                                            zzapxVar6 = zzapxVar4;
                                                            unsafe8 = unsafe6;
                                                        } else {
                                                            i11 = i11;
                                                            i18 = i32;
                                                            i20 = iZzm;
                                                            i14 = i69;
                                                            unsafe = unsafe6;
                                                            i15 = 3;
                                                            zzasuVar = zzasuVar2;
                                                            zzapxVar2 = zzapxVar4;
                                                            obj2 = obj;
                                                        }
                                                    } else {
                                                        zzarnVar.zzh(zzapy.zzb(bArr, iZzi10));
                                                        i37 = iZzi10 + 4;
                                                    }
                                                    break;
                                                }
                                                i33 = i36;
                                                i69 = i35;
                                                i32 = i34;
                                                iZzm = i37;
                                                if (iZzm != i33) {
                                                    i11 = i11;
                                                    i10 = i31;
                                                    i45 = i19;
                                                    i48 = i16;
                                                    i44 = -1;
                                                    i43 = 3;
                                                    obj5 = obj;
                                                    i47 = i69;
                                                    iZzq = i32;
                                                    zzapxVar6 = zzapxVar4;
                                                    unsafe8 = unsafe6;
                                                } else {
                                                    i11 = i11;
                                                    i18 = i32;
                                                    i20 = iZzm;
                                                    i14 = i69;
                                                    unsafe = unsafe6;
                                                    i15 = 3;
                                                    zzasuVar = zzasuVar2;
                                                    zzapxVar2 = zzapxVar4;
                                                    obj2 = obj;
                                                }
                                            }
                                            i33 = i36;
                                            i69 = i35;
                                            i32 = i34;
                                            iZzm = i33;
                                            if (iZzm != i33) {
                                                i11 = i11;
                                                i10 = i31;
                                                i45 = i19;
                                                i48 = i16;
                                                i44 = -1;
                                                i43 = 3;
                                                obj5 = obj;
                                                i47 = i69;
                                                iZzq = i32;
                                                zzapxVar6 = zzapxVar4;
                                                unsafe8 = unsafe6;
                                            } else {
                                                i11 = i11;
                                                i18 = i32;
                                                i20 = iZzm;
                                                i14 = i69;
                                                unsafe = unsafe6;
                                                i15 = 3;
                                                zzasuVar = zzasuVar2;
                                                zzapxVar2 = zzapxVar4;
                                                obj2 = obj;
                                            }
                                            break;
                                        } else {
                                            zzarn zzarnVar2 = (zzarn) zzartVar7;
                                            iZzf = zzapy.zzi(bArr, i36, zzapxVar4);
                                            int i78 = zzapxVar4.zza;
                                            int i79 = iZzf + i78;
                                            if (i79 > bArr.length) {
                                                throw new zzasa("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            zzarnVar2.zzi((i78 / 4) + zzarnVar2.size());
                                            while (iZzf < i79) {
                                                zzarnVar2.zzh(zzapy.zzb(bArr, iZzf));
                                                iZzf += 4;
                                            }
                                            if (iZzf != i79) {
                                                throw new zzasa("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            iZzm = iZzf;
                                            i33 = i36;
                                            i69 = i35;
                                            i32 = i34;
                                            if (iZzm != i33) {
                                                i11 = i11;
                                                i10 = i31;
                                                i45 = i19;
                                                i48 = i16;
                                                i44 = -1;
                                                i43 = 3;
                                                obj5 = obj;
                                                i47 = i69;
                                                iZzq = i32;
                                                zzapxVar6 = zzapxVar4;
                                                unsafe8 = unsafe6;
                                            } else {
                                                i11 = i11;
                                                i18 = i32;
                                                i20 = iZzm;
                                                i14 = i69;
                                                unsafe = unsafe6;
                                                i15 = 3;
                                                zzasuVar = zzasuVar2;
                                                zzapxVar2 = zzapxVar4;
                                                obj2 = obj;
                                            }
                                        }
                                        break;
                                    case 25:
                                    case 42:
                                        str = "Failed to parse the message.";
                                        i31 = i10;
                                        unsafe6 = unsafe12;
                                        i34 = iZzq;
                                        i35 = i69 == true ? 1 : 0;
                                        zzart zzartVar8 = zzartVar;
                                        i36 = iZzj;
                                        c = 2;
                                        if (i51 != 2) {
                                            if (i51 == 0) {
                                                zzapz zzapzVar = (zzapz) zzartVar8;
                                                iZzf = zzapy.zzl(bArr, i36, zzapxVar4);
                                                zzapzVar.zze(zzapxVar4.zzb != 0);
                                                while (iZzf < i31) {
                                                    int iZzi11 = zzapy.zzi(bArr, iZzf, zzapxVar4);
                                                    if (i35 == zzapxVar4.zza) {
                                                        iZzf = zzapy.zzl(bArr, iZzi11, zzapxVar4);
                                                        zzapzVar.zze(zzapxVar4.zzb != 0);
                                                    }
                                                }
                                            }
                                            i33 = i36;
                                            i69 = i35;
                                            i32 = i34;
                                            iZzm = i33;
                                            if (iZzm != i33) {
                                                i11 = i11;
                                                i10 = i31;
                                                i45 = i19;
                                                i48 = i16;
                                                i44 = -1;
                                                i43 = 3;
                                                obj5 = obj;
                                                i47 = i69;
                                                iZzq = i32;
                                                zzapxVar6 = zzapxVar4;
                                                unsafe8 = unsafe6;
                                            } else {
                                                i11 = i11;
                                                i18 = i32;
                                                i20 = iZzm;
                                                i14 = i69;
                                                unsafe = unsafe6;
                                                i15 = 3;
                                                zzasuVar = zzasuVar2;
                                                zzapxVar2 = zzapxVar4;
                                                obj2 = obj;
                                            }
                                        } else {
                                            zzapz zzapzVar2 = (zzapz) zzartVar8;
                                            iZzf = zzapy.zzi(bArr, i36, zzapxVar4);
                                            int i80 = zzapxVar4.zza + iZzf;
                                            while (iZzf < i80) {
                                                iZzf = zzapy.zzl(bArr, iZzf, zzapxVar4);
                                                zzapzVar2.zze(zzapxVar4.zzb != 0);
                                            }
                                            if (iZzf != i80) {
                                                throw new zzasa("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        }
                                        iZzm = iZzf;
                                        i33 = i36;
                                        i69 = i35;
                                        i32 = i34;
                                        if (iZzm != i33) {
                                            i11 = i11;
                                            i10 = i31;
                                            i45 = i19;
                                            i48 = i16;
                                            i44 = -1;
                                            i43 = 3;
                                            obj5 = obj;
                                            i47 = i69;
                                            iZzq = i32;
                                            zzapxVar6 = zzapxVar4;
                                            unsafe8 = unsafe6;
                                        } else {
                                            i11 = i11;
                                            i18 = i32;
                                            i20 = iZzm;
                                            i14 = i69;
                                            unsafe = unsafe6;
                                            i15 = 3;
                                            zzasuVar = zzasuVar2;
                                            zzapxVar2 = zzapxVar4;
                                            obj2 = obj;
                                        }
                                        break;
                                    case 26:
                                        str = "Failed to parse the message.";
                                        i31 = i10;
                                        unsafe6 = unsafe12;
                                        i34 = iZzq;
                                        i35 = i69 == true ? 1 : 0;
                                        zzart zzartVar9 = zzartVar;
                                        i36 = iZzj;
                                        c = 2;
                                        if (i51 == 2) {
                                            if ((j3 & 536870912) == 0) {
                                                iZzm = zzapy.zzi(bArr, i36, zzapxVar4);
                                                int i81 = zzapxVar4.zza;
                                                if (i81 < 0) {
                                                    throw new zzasa("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                }
                                                if (i81 == 0) {
                                                    obj3 = "";
                                                    zzartVar9.add(obj3);
                                                } else {
                                                    obj3 = "";
                                                    zzartVar9.add(new String(bArr, iZzm, i81, StandardCharsets.UTF_8));
                                                    iZzm += i81;
                                                }
                                                while (iZzm < i31) {
                                                    int iZzi12 = zzapy.zzi(bArr, iZzm, zzapxVar4);
                                                    if (i35 == zzapxVar4.zza) {
                                                        iZzm = zzapy.zzi(bArr, iZzi12, zzapxVar4);
                                                        int i82 = zzapxVar4.zza;
                                                        if (i82 < 0) {
                                                            throw new zzasa("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                        }
                                                        if (i82 == 0) {
                                                            zzartVar9.add(obj3);
                                                        } else {
                                                            zzartVar9.add(new String(bArr, iZzm, i82, StandardCharsets.UTF_8));
                                                            iZzm += i82;
                                                        }
                                                    }
                                                }
                                            } else {
                                                iZzm = zzapy.zzi(bArr, i36, zzapxVar4);
                                                int i83 = zzapxVar4.zza;
                                                if (i83 < 0) {
                                                    throw new zzasa("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                }
                                                if (i83 == 0) {
                                                    zzartVar9.add("");
                                                } else {
                                                    int i84 = iZzm + i83;
                                                    if (!zzaue.zzd(bArr, iZzm, i84)) {
                                                        throw new zzasa("Protocol message had invalid UTF-8.");
                                                    }
                                                    zzartVar9.add(new String(bArr, iZzm, i83, StandardCharsets.UTF_8));
                                                    iZzm = i84;
                                                }
                                                while (iZzm < i31) {
                                                    int iZzi13 = zzapy.zzi(bArr, iZzm, zzapxVar4);
                                                    if (i35 == zzapxVar4.zza) {
                                                        iZzm = zzapy.zzi(bArr, iZzi13, zzapxVar4);
                                                        int i85 = zzapxVar4.zza;
                                                        if (i85 < 0) {
                                                            throw new zzasa("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                        }
                                                        if (i85 == 0) {
                                                            zzartVar9.add("");
                                                        } else {
                                                            int i86 = iZzm + i85;
                                                            if (!zzaue.zzd(bArr, iZzm, i86)) {
                                                                throw new zzasa("Protocol message had invalid UTF-8.");
                                                            }
                                                            zzartVar9.add(new String(bArr, iZzm, i85, StandardCharsets.UTF_8));
                                                            iZzm = i86;
                                                        }
                                                    }
                                                }
                                            }
                                            i33 = i36;
                                            i69 = i35;
                                            i32 = i34;
                                            if (iZzm != i33) {
                                                i11 = i11;
                                                i10 = i31;
                                                i45 = i19;
                                                i48 = i16;
                                                i44 = -1;
                                                i43 = 3;
                                                obj5 = obj;
                                                i47 = i69;
                                                iZzq = i32;
                                                zzapxVar6 = zzapxVar4;
                                                unsafe8 = unsafe6;
                                            } else {
                                                i11 = i11;
                                                i18 = i32;
                                                i20 = iZzm;
                                                i14 = i69;
                                                unsafe = unsafe6;
                                                i15 = 3;
                                                zzasuVar = zzasuVar2;
                                                zzapxVar2 = zzapxVar4;
                                                obj2 = obj;
                                            }
                                        }
                                        i33 = i36;
                                        i69 = i35;
                                        i32 = i34;
                                        iZzm = i33;
                                        if (iZzm != i33) {
                                            i11 = i11;
                                            i10 = i31;
                                            i45 = i19;
                                            i48 = i16;
                                            i44 = -1;
                                            i43 = 3;
                                            obj5 = obj;
                                            i47 = i69;
                                            iZzq = i32;
                                            zzapxVar6 = zzapxVar4;
                                            unsafe8 = unsafe6;
                                        } else {
                                            i11 = i11;
                                            i18 = i32;
                                            i20 = iZzm;
                                            i14 = i69;
                                            unsafe = unsafe6;
                                            i15 = 3;
                                            zzasuVar = zzasuVar2;
                                            zzapxVar2 = zzapxVar4;
                                            obj2 = obj;
                                        }
                                        break;
                                    case 27:
                                        str = "Failed to parse the message.";
                                        i31 = i10;
                                        unsafe6 = unsafe12;
                                        c4 = 2;
                                        if (i51 == 2) {
                                            zzate zzateVarZzv = zzasuVar2.zzv(iZzq);
                                            i34 = iZzq;
                                            i35 = i69 == true ? 1 : 0;
                                            int iZze = zzapy.zze(zzateVarZzv, i69 == true ? 1 : 0, bArr, iZzj, i10, zzartVar, zzapxVar);
                                            zzapxVar4 = zzapxVar4;
                                            i33 = iZzj;
                                            iZzm = iZze;
                                            i69 = i35;
                                            i32 = i34;
                                            if (iZzm != i33) {
                                                i11 = i11;
                                                i10 = i31;
                                                i45 = i19;
                                                i48 = i16;
                                                i44 = -1;
                                                i43 = 3;
                                                obj5 = obj;
                                                i47 = i69;
                                                iZzq = i32;
                                                zzapxVar6 = zzapxVar4;
                                                unsafe8 = unsafe6;
                                            } else {
                                                i11 = i11;
                                                i18 = i32;
                                                i20 = iZzm;
                                                i14 = i69;
                                                unsafe = unsafe6;
                                                i15 = 3;
                                                zzasuVar = zzasuVar2;
                                                zzapxVar2 = zzapxVar4;
                                                obj2 = obj;
                                            }
                                        }
                                        i32 = iZzq;
                                        i33 = iZzj;
                                        iZzm = i33;
                                        if (iZzm != i33) {
                                            i11 = i11;
                                            i10 = i31;
                                            i45 = i19;
                                            i48 = i16;
                                            i44 = -1;
                                            i43 = 3;
                                            obj5 = obj;
                                            i47 = i69;
                                            iZzq = i32;
                                            zzapxVar6 = zzapxVar4;
                                            unsafe8 = unsafe6;
                                        } else {
                                            i11 = i11;
                                            i18 = i32;
                                            i20 = iZzm;
                                            i14 = i69;
                                            unsafe = unsafe6;
                                            i15 = 3;
                                            zzasuVar = zzasuVar2;
                                            zzapxVar2 = zzapxVar4;
                                            obj2 = obj;
                                        }
                                        break;
                                    case 28:
                                        str = "Failed to parse the message.";
                                        i31 = i10;
                                        unsafe6 = unsafe12;
                                        c4 = 2;
                                        if (i51 == 2) {
                                            iZzk = zzapy.zzi(bArr, iZzj, zzapxVar4);
                                            int i87 = zzapxVar4.zza;
                                            if (i87 < 0) {
                                                throw new zzasa("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                            }
                                            if (i87 > bArr.length - iZzk) {
                                                throw new zzasa("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            if (i87 == 0) {
                                                zzartVar.add(zzaqj.zza);
                                            } else {
                                                zzartVar.add(zzaqj.zzl(bArr, iZzk, i87));
                                                iZzk += i87;
                                            }
                                            while (iZzk < i31) {
                                                int iZzi14 = zzapy.zzi(bArr, iZzk, zzapxVar4);
                                                if (i69 != zzapxVar4.zza) {
                                                    i32 = iZzq;
                                                    i33 = iZzj;
                                                    iZzm = iZzk;
                                                    if (iZzm != i33) {
                                                        i11 = i11;
                                                        i10 = i31;
                                                        i45 = i19;
                                                        i48 = i16;
                                                        i44 = -1;
                                                        i43 = 3;
                                                        obj5 = obj;
                                                        i47 = i69;
                                                        iZzq = i32;
                                                        zzapxVar6 = zzapxVar4;
                                                        unsafe8 = unsafe6;
                                                    } else {
                                                        i11 = i11;
                                                        i18 = i32;
                                                        i20 = iZzm;
                                                        i14 = i69;
                                                        unsafe = unsafe6;
                                                        i15 = 3;
                                                        zzasuVar = zzasuVar2;
                                                        zzapxVar2 = zzapxVar4;
                                                        obj2 = obj;
                                                    }
                                                    break;
                                                } else {
                                                    iZzk = zzapy.zzi(bArr, iZzi14, zzapxVar4);
                                                    int i88 = zzapxVar4.zza;
                                                    if (i88 < 0) {
                                                        throw new zzasa("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                    }
                                                    if (i88 > bArr.length - iZzk) {
                                                        throw new zzasa("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                    }
                                                    if (i88 == 0) {
                                                        zzartVar.add(zzaqj.zza);
                                                    } else {
                                                        zzartVar.add(zzaqj.zzl(bArr, iZzk, i88));
                                                        iZzk += i88;
                                                    }
                                                }
                                            }
                                            i32 = iZzq;
                                            i33 = iZzj;
                                            iZzm = iZzk;
                                            if (iZzm != i33) {
                                                i11 = i11;
                                                i10 = i31;
                                                i45 = i19;
                                                i48 = i16;
                                                i44 = -1;
                                                i43 = 3;
                                                obj5 = obj;
                                                i47 = i69;
                                                iZzq = i32;
                                                zzapxVar6 = zzapxVar4;
                                                unsafe8 = unsafe6;
                                            } else {
                                                i11 = i11;
                                                i18 = i32;
                                                i20 = iZzm;
                                                i14 = i69;
                                                unsafe = unsafe6;
                                                i15 = 3;
                                                zzasuVar = zzasuVar2;
                                                zzapxVar2 = zzapxVar4;
                                                obj2 = obj;
                                            }
                                        }
                                        i32 = iZzq;
                                        i33 = iZzj;
                                        iZzm = i33;
                                        if (iZzm != i33) {
                                            i11 = i11;
                                            i10 = i31;
                                            i45 = i19;
                                            i48 = i16;
                                            i44 = -1;
                                            i43 = 3;
                                            obj5 = obj;
                                            i47 = i69;
                                            iZzq = i32;
                                            zzapxVar6 = zzapxVar4;
                                            unsafe8 = unsafe6;
                                        } else {
                                            i11 = i11;
                                            i18 = i32;
                                            i20 = iZzm;
                                            i14 = i69;
                                            unsafe = unsafe6;
                                            i15 = 3;
                                            zzasuVar = zzasuVar2;
                                            zzapxVar2 = zzapxVar4;
                                            obj2 = obj;
                                        }
                                        break;
                                    case 30:
                                    case 44:
                                        str = "Failed to parse the message.";
                                        i31 = i10;
                                        unsafe6 = unsafe12;
                                        if (i51 != 2) {
                                            if (i51 == 0) {
                                                iZzk2 = zzapy.zzk(i69 == true ? 1 : 0, bArr, iZzj, i10, zzartVar, zzapxVar);
                                            }
                                            i32 = iZzq;
                                            i33 = iZzj;
                                            iZzm = i33;
                                            if (iZzm != i33) {
                                                i11 = i11;
                                                i10 = i31;
                                                i45 = i19;
                                                i48 = i16;
                                                i44 = -1;
                                                i43 = 3;
                                                obj5 = obj;
                                                i47 = i69;
                                                iZzq = i32;
                                                zzapxVar6 = zzapxVar4;
                                                unsafe8 = unsafe6;
                                            } else {
                                                i11 = i11;
                                                i18 = i32;
                                                i20 = iZzm;
                                                i14 = i69;
                                                unsafe = unsafe6;
                                                i15 = 3;
                                                zzasuVar = zzasuVar2;
                                                zzapxVar2 = zzapxVar4;
                                                obj2 = obj;
                                            }
                                        } else {
                                            iZzk2 = zzapy.zzf(bArr, iZzj, zzartVar, zzapxVar4);
                                        }
                                        int i89 = iZzk2;
                                        zzatf.zzn(obj, i19, zzartVar, zzasuVar2.zzu(iZzq), null, zzasuVar2.zzm);
                                        i32 = iZzq;
                                        iZzm = i89;
                                        i33 = iZzj;
                                        if (iZzm != i33) {
                                            i11 = i11;
                                            i10 = i31;
                                            i45 = i19;
                                            i48 = i16;
                                            i44 = -1;
                                            i43 = 3;
                                            obj5 = obj;
                                            i47 = i69;
                                            iZzq = i32;
                                            zzapxVar6 = zzapxVar4;
                                            unsafe8 = unsafe6;
                                        } else {
                                            i11 = i11;
                                            i18 = i32;
                                            i20 = iZzm;
                                            i14 = i69;
                                            unsafe = unsafe6;
                                            i15 = 3;
                                            zzasuVar = zzasuVar2;
                                            zzapxVar2 = zzapxVar4;
                                            obj2 = obj;
                                        }
                                        break;
                                    case 33:
                                    case 47:
                                        str = "Failed to parse the message.";
                                        i31 = i10;
                                        unsafe6 = unsafe12;
                                        if (i51 != 2) {
                                            if (i51 == 0) {
                                                zzarn zzarnVar3 = (zzarn) zzartVar;
                                                iZzk = zzapy.zzi(bArr, iZzj, zzapxVar4);
                                                zzarnVar3.zzh(zzaqo.zzH(zzapxVar4.zza));
                                                while (iZzk < i31) {
                                                    int iZzi15 = zzapy.zzi(bArr, iZzk, zzapxVar4);
                                                    if (i69 == zzapxVar4.zza) {
                                                        iZzk = zzapy.zzi(bArr, iZzi15, zzapxVar4);
                                                        zzarnVar3.zzh(zzaqo.zzH(zzapxVar4.zza));
                                                    }
                                                }
                                            }
                                            i32 = iZzq;
                                            i33 = iZzj;
                                            iZzm = i33;
                                            if (iZzm != i33) {
                                                i11 = i11;
                                                i10 = i31;
                                                i45 = i19;
                                                i48 = i16;
                                                i44 = -1;
                                                i43 = 3;
                                                obj5 = obj;
                                                i47 = i69;
                                                iZzq = i32;
                                                zzapxVar6 = zzapxVar4;
                                                unsafe8 = unsafe6;
                                            } else {
                                                i11 = i11;
                                                i18 = i32;
                                                i20 = iZzm;
                                                i14 = i69;
                                                unsafe = unsafe6;
                                                i15 = 3;
                                                zzasuVar = zzasuVar2;
                                                zzapxVar2 = zzapxVar4;
                                                obj2 = obj;
                                            }
                                        } else {
                                            zzarn zzarnVar4 = (zzarn) zzartVar;
                                            iZzk = zzapy.zzi(bArr, iZzj, zzapxVar4);
                                            int i90 = zzapxVar4.zza + iZzk;
                                            while (iZzk < i90) {
                                                iZzk = zzapy.zzi(bArr, iZzk, zzapxVar4);
                                                zzarnVar4.zzh(zzaqo.zzH(zzapxVar4.zza));
                                            }
                                            if (iZzk != i90) {
                                                throw new zzasa("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        }
                                        i32 = iZzq;
                                        i33 = iZzj;
                                        iZzm = iZzk;
                                        if (iZzm != i33) {
                                            i11 = i11;
                                            i10 = i31;
                                            i45 = i19;
                                            i48 = i16;
                                            i44 = -1;
                                            i43 = 3;
                                            obj5 = obj;
                                            i47 = i69;
                                            iZzq = i32;
                                            zzapxVar6 = zzapxVar4;
                                            unsafe8 = unsafe6;
                                        } else {
                                            i11 = i11;
                                            i18 = i32;
                                            i20 = iZzm;
                                            i14 = i69;
                                            unsafe = unsafe6;
                                            i15 = 3;
                                            zzasuVar = zzasuVar2;
                                            zzapxVar2 = zzapxVar4;
                                            obj2 = obj;
                                        }
                                        break;
                                    case 34:
                                    case 48:
                                        str = "Failed to parse the message.";
                                        i31 = i10;
                                        unsafe6 = unsafe12;
                                        if (i51 != 2) {
                                            if (i51 == 0) {
                                                zzasf zzasfVar5 = (zzasf) zzartVar;
                                                iZzk = zzapy.zzl(bArr, iZzj, zzapxVar4);
                                                zzasfVar5.zzf(zzaqo.zzJ(zzapxVar4.zzb));
                                                while (iZzk < i31) {
                                                    int iZzi16 = zzapy.zzi(bArr, iZzk, zzapxVar4);
                                                    if (i69 == zzapxVar4.zza) {
                                                        iZzk = zzapy.zzl(bArr, iZzi16, zzapxVar4);
                                                        zzasfVar5.zzf(zzaqo.zzJ(zzapxVar4.zzb));
                                                    }
                                                }
                                            }
                                            i32 = iZzq;
                                            i33 = iZzj;
                                            iZzm = i33;
                                            if (iZzm != i33) {
                                                i11 = i11;
                                                i10 = i31;
                                                i45 = i19;
                                                i48 = i16;
                                                i44 = -1;
                                                i43 = 3;
                                                obj5 = obj;
                                                i47 = i69;
                                                iZzq = i32;
                                                zzapxVar6 = zzapxVar4;
                                                unsafe8 = unsafe6;
                                            } else {
                                                i11 = i11;
                                                i18 = i32;
                                                i20 = iZzm;
                                                i14 = i69;
                                                unsafe = unsafe6;
                                                i15 = 3;
                                                zzasuVar = zzasuVar2;
                                                zzapxVar2 = zzapxVar4;
                                                obj2 = obj;
                                            }
                                        } else {
                                            zzasf zzasfVar6 = (zzasf) zzartVar;
                                            iZzk = zzapy.zzi(bArr, iZzj, zzapxVar4);
                                            int i91 = zzapxVar4.zza + iZzk;
                                            while (iZzk < i91) {
                                                iZzk = zzapy.zzl(bArr, iZzk, zzapxVar4);
                                                zzasfVar6.zzf(zzaqo.zzJ(zzapxVar4.zzb));
                                            }
                                            if (iZzk != i91) {
                                                throw new zzasa("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        }
                                        i32 = iZzq;
                                        i33 = iZzj;
                                        iZzm = iZzk;
                                        if (iZzm != i33) {
                                            i11 = i11;
                                            i10 = i31;
                                            i45 = i19;
                                            i48 = i16;
                                            i44 = -1;
                                            i43 = 3;
                                            obj5 = obj;
                                            i47 = i69;
                                            iZzq = i32;
                                            zzapxVar6 = zzapxVar4;
                                            unsafe8 = unsafe6;
                                        } else {
                                            i11 = i11;
                                            i18 = i32;
                                            i20 = iZzm;
                                            i14 = i69;
                                            unsafe = unsafe6;
                                            i15 = 3;
                                            zzasuVar = zzasuVar2;
                                            zzapxVar2 = zzapxVar4;
                                            obj2 = obj;
                                        }
                                        break;
                                    default:
                                        if (i51 == 3) {
                                            int i92 = ((i69 == true ? 1 : 0) & (-8)) | 4;
                                            zzate zzateVarZzv2 = zzasuVar2.zzv(iZzq);
                                            str = "Failed to parse the message.";
                                            unsafe6 = unsafe12;
                                            iZzk = zzapy.zzc(zzateVarZzv2, bArr, iZzj, i10, i92, zzapxVar);
                                            zzartVar.add(zzapxVar4.zzc);
                                            for (int i93 = i10; iZzk < i93; i93 = i93) {
                                                int iZzi17 = zzapy.zzi(bArr, iZzk, zzapxVar4);
                                                if (i69 != zzapxVar4.zza) {
                                                    i31 = i93;
                                                    i32 = iZzq;
                                                    i33 = iZzj;
                                                    iZzm = iZzk;
                                                    if (iZzm != i33) {
                                                        i11 = i11;
                                                        i10 = i31;
                                                        i45 = i19;
                                                        i48 = i16;
                                                        i44 = -1;
                                                        i43 = 3;
                                                        obj5 = obj;
                                                        i47 = i69;
                                                        iZzq = i32;
                                                        zzapxVar6 = zzapxVar4;
                                                        unsafe8 = unsafe6;
                                                    } else {
                                                        i11 = i11;
                                                        i18 = i32;
                                                        i20 = iZzm;
                                                        i14 = i69;
                                                        unsafe = unsafe6;
                                                        i15 = 3;
                                                        zzasuVar = zzasuVar2;
                                                        zzapxVar2 = zzapxVar4;
                                                        obj2 = obj;
                                                    }
                                                } else {
                                                    iZzk = zzapy.zzc(zzateVarZzv2, bArr, iZzi17, i10, i92, zzapxVar);
                                                    zzartVar.add(zzapxVar4.zzc);
                                                }
                                                break;
                                            }
                                            i31 = i93;
                                            i32 = iZzq;
                                            i33 = iZzj;
                                            iZzm = iZzk;
                                            if (iZzm != i33) {
                                                i11 = i11;
                                                i10 = i31;
                                                i45 = i19;
                                                i48 = i16;
                                                i44 = -1;
                                                i43 = 3;
                                                obj5 = obj;
                                                i47 = i69;
                                                iZzq = i32;
                                                zzapxVar6 = zzapxVar4;
                                                unsafe8 = unsafe6;
                                            } else {
                                                i11 = i11;
                                                i18 = i32;
                                                i20 = iZzm;
                                                i14 = i69;
                                                unsafe = unsafe6;
                                                i15 = 3;
                                                zzasuVar = zzasuVar2;
                                                zzapxVar2 = zzapxVar4;
                                                obj2 = obj;
                                            }
                                        } else {
                                            str = "Failed to parse the message.";
                                            i31 = i10;
                                            unsafe6 = unsafe12;
                                            i32 = iZzq;
                                            i33 = iZzj;
                                            iZzm = i33;
                                            if (iZzm != i33) {
                                                i11 = i11;
                                                i10 = i31;
                                                i45 = i19;
                                                i48 = i16;
                                                i44 = -1;
                                                i43 = 3;
                                                obj5 = obj;
                                                i47 = i69;
                                                iZzq = i32;
                                                zzapxVar6 = zzapxVar4;
                                                unsafe8 = unsafe6;
                                            } else {
                                                i11 = i11;
                                                i18 = i32;
                                                i20 = iZzm;
                                                i14 = i69;
                                                unsafe = unsafe6;
                                                i15 = 3;
                                                zzasuVar = zzasuVar2;
                                                zzapxVar2 = zzapxVar4;
                                                obj2 = obj;
                                            }
                                        }
                                        break;
                                }
                            } else {
                                str = "Failed to parse the message.";
                                unsafe5 = unsafe12;
                                int i94 = iZzq;
                                boolean z14 = i69 == true ? 1 : 0;
                                i29 = iZzj;
                                if (iZzr != 50) {
                                    unsafe = unsafe5;
                                    long j4 = iArr[i94 + 2] & 1048575;
                                    switch (iZzr) {
                                        case 51:
                                            str = str;
                                            i18 = i94;
                                            i38 = i29;
                                            zzapxVar2 = zzapxVar4;
                                            i19 = i19;
                                            i15 = 3;
                                            zzasuVar = this;
                                            i47 = z14 ? 1 : 0;
                                            obj2 = obj;
                                            unsafe = unsafe;
                                            if (i51 == 1) {
                                                i39 = i38 + 8;
                                                unsafe.putObject(obj2, j2, Double.valueOf(Double.longBitsToDouble(zzapy.zzp(bArr, i38))));
                                                unsafe.putInt(obj2, j4, i19);
                                                iZzm = i39;
                                            } else {
                                                iZzm = i38;
                                            }
                                            if (iZzm != i38) {
                                                str = str;
                                                i11 = i11;
                                                i20 = iZzm;
                                                i14 = i47 == true ? 1 : 0;
                                            } else {
                                                str = str;
                                                i11 = i11;
                                                zzapxVar6 = zzapxVar2;
                                                zzasuVar2 = zzasuVar;
                                            }
                                            obj5 = obj2;
                                            i44 = i17;
                                            i43 = i15;
                                            iZzq = i18;
                                            unsafe8 = unsafe;
                                            i45 = i19;
                                            i48 = i16;
                                            break;
                                        case 52:
                                            str = str;
                                            i18 = i94;
                                            i38 = i29;
                                            zzapxVar2 = zzapxVar4;
                                            i19 = i19;
                                            i15 = 3;
                                            zzasuVar = this;
                                            i47 = z14 ? 1 : 0;
                                            obj2 = obj;
                                            unsafe = unsafe;
                                            if (i51 == 5) {
                                                i39 = i38 + 4;
                                                unsafe.putObject(obj2, j2, Float.valueOf(Float.intBitsToFloat(zzapy.zzb(bArr, i38))));
                                                unsafe.putInt(obj2, j4, i19);
                                                iZzm = i39;
                                            } else {
                                                iZzm = i38;
                                            }
                                            if (iZzm != i38) {
                                                str = str;
                                                i11 = i11;
                                                i20 = iZzm;
                                                i14 = i47 == true ? 1 : 0;
                                            } else {
                                                str = str;
                                                i11 = i11;
                                                zzapxVar6 = zzapxVar2;
                                                zzasuVar2 = zzasuVar;
                                            }
                                            obj5 = obj2;
                                            i44 = i17;
                                            i43 = i15;
                                            iZzq = i18;
                                            unsafe8 = unsafe;
                                            i45 = i19;
                                            i48 = i16;
                                            break;
                                        case 53:
                                        case 54:
                                            str = str;
                                            i18 = i94;
                                            i38 = i29;
                                            zzapxVar2 = zzapxVar4;
                                            i19 = i19;
                                            i15 = 3;
                                            zzasuVar = this;
                                            i47 = z14 ? 1 : 0;
                                            obj2 = obj;
                                            unsafe = unsafe;
                                            if (i51 == 0) {
                                                iZzl = zzapy.zzl(bArr, i38, zzapxVar2);
                                                unsafe.putObject(obj2, j2, Long.valueOf(zzapxVar2.zzb));
                                                unsafe.putInt(obj2, j4, i19);
                                                iZzm = iZzl;
                                            } else {
                                                iZzm = i38;
                                            }
                                            if (iZzm != i38) {
                                                str = str;
                                                i11 = i11;
                                                i20 = iZzm;
                                                i14 = i47 == true ? 1 : 0;
                                            } else {
                                                str = str;
                                                i11 = i11;
                                                zzapxVar6 = zzapxVar2;
                                                zzasuVar2 = zzasuVar;
                                            }
                                            obj5 = obj2;
                                            i44 = i17;
                                            i43 = i15;
                                            iZzq = i18;
                                            unsafe8 = unsafe;
                                            i45 = i19;
                                            i48 = i16;
                                            break;
                                        case 55:
                                        case 62:
                                            str = str;
                                            i18 = i94;
                                            i38 = i29;
                                            zzapxVar2 = zzapxVar4;
                                            i19 = i19;
                                            i15 = 3;
                                            zzasuVar = this;
                                            i47 = z14 ? 1 : 0;
                                            obj2 = obj;
                                            unsafe = unsafe;
                                            if (i51 == 0) {
                                                iZzl = zzapy.zzi(bArr, i38, zzapxVar2);
                                                unsafe.putObject(obj2, j2, Integer.valueOf(zzapxVar2.zza));
                                                unsafe.putInt(obj2, j4, i19);
                                                iZzm = iZzl;
                                            } else {
                                                iZzm = i38;
                                            }
                                            if (iZzm != i38) {
                                                str = str;
                                                i11 = i11;
                                                i20 = iZzm;
                                                i14 = i47 == true ? 1 : 0;
                                            } else {
                                                str = str;
                                                i11 = i11;
                                                zzapxVar6 = zzapxVar2;
                                                zzasuVar2 = zzasuVar;
                                            }
                                            obj5 = obj2;
                                            i44 = i17;
                                            i43 = i15;
                                            iZzq = i18;
                                            unsafe8 = unsafe;
                                            i45 = i19;
                                            i48 = i16;
                                            break;
                                        case 56:
                                        case 65:
                                            str = str;
                                            i18 = i94;
                                            i38 = i29;
                                            zzapxVar2 = zzapxVar4;
                                            i19 = i19;
                                            i15 = 3;
                                            zzasuVar = this;
                                            i47 = z14 ? 1 : 0;
                                            obj2 = obj;
                                            unsafe = unsafe;
                                            if (i51 == 1) {
                                                i39 = i38 + 8;
                                                unsafe.putObject(obj2, j2, Long.valueOf(zzapy.zzp(bArr, i38)));
                                                unsafe.putInt(obj2, j4, i19);
                                                iZzm = i39;
                                            } else {
                                                iZzm = i38;
                                            }
                                            if (iZzm != i38) {
                                                str = str;
                                                i11 = i11;
                                                i20 = iZzm;
                                                i14 = i47 == true ? 1 : 0;
                                            } else {
                                                str = str;
                                                i11 = i11;
                                                zzapxVar6 = zzapxVar2;
                                                zzasuVar2 = zzasuVar;
                                            }
                                            obj5 = obj2;
                                            i44 = i17;
                                            i43 = i15;
                                            iZzq = i18;
                                            unsafe8 = unsafe;
                                            i45 = i19;
                                            i48 = i16;
                                            break;
                                        case 57:
                                        case 64:
                                            str = str;
                                            i18 = i94;
                                            i38 = i29;
                                            zzapxVar2 = zzapxVar4;
                                            i19 = i19;
                                            i15 = 3;
                                            zzasuVar = this;
                                            i47 = z14 ? 1 : 0;
                                            obj2 = obj;
                                            unsafe = unsafe;
                                            if (i51 == 5) {
                                                i39 = i38 + 4;
                                                unsafe.putObject(obj2, j2, Integer.valueOf(zzapy.zzb(bArr, i38)));
                                                unsafe.putInt(obj2, j4, i19);
                                                iZzm = i39;
                                            } else {
                                                iZzm = i38;
                                            }
                                            if (iZzm != i38) {
                                                str = str;
                                                i11 = i11;
                                                i20 = iZzm;
                                                i14 = i47 == true ? 1 : 0;
                                            } else {
                                                str = str;
                                                i11 = i11;
                                                zzapxVar6 = zzapxVar2;
                                                zzasuVar2 = zzasuVar;
                                            }
                                            obj5 = obj2;
                                            i44 = i17;
                                            i43 = i15;
                                            iZzq = i18;
                                            unsafe8 = unsafe;
                                            i45 = i19;
                                            i48 = i16;
                                            break;
                                        case 58:
                                            str = str;
                                            i18 = i94;
                                            i38 = i29;
                                            zzapxVar2 = zzapxVar4;
                                            i19 = i19;
                                            i15 = 3;
                                            zzasuVar = this;
                                            i47 = z14 ? 1 : 0;
                                            obj2 = obj;
                                            unsafe = unsafe;
                                            if (i51 == 0) {
                                                iZzl = zzapy.zzl(bArr, i38, zzapxVar2);
                                                unsafe.putObject(obj2, j2, Boolean.valueOf(zzapxVar2.zzb != 0));
                                                unsafe.putInt(obj2, j4, i19);
                                                iZzm = iZzl;
                                            } else {
                                                iZzm = i38;
                                            }
                                            if (iZzm != i38) {
                                                str = str;
                                                i11 = i11;
                                                i20 = iZzm;
                                                i14 = i47 == true ? 1 : 0;
                                            } else {
                                                str = str;
                                                i11 = i11;
                                                zzapxVar6 = zzapxVar2;
                                                zzasuVar2 = zzasuVar;
                                            }
                                            obj5 = obj2;
                                            i44 = i17;
                                            i43 = i15;
                                            iZzq = i18;
                                            unsafe8 = unsafe;
                                            i45 = i19;
                                            i48 = i16;
                                            break;
                                        case 59:
                                            str = str;
                                            i18 = i94;
                                            i38 = i29;
                                            zzapxVar2 = zzapxVar4;
                                            i19 = i19;
                                            i15 = 3;
                                            zzasuVar = this;
                                            i47 = z14 ? 1 : 0;
                                            obj2 = obj;
                                            unsafe = unsafe;
                                            if (i51 == 2) {
                                                iZzi3 = zzapy.zzi(bArr, i38, zzapxVar2);
                                                int i95 = zzapxVar2.zza;
                                                if (i95 == 0) {
                                                    unsafe.putObject(obj2, j2, "");
                                                } else {
                                                    int i96 = iZzi3 + i95;
                                                    if ((i52 & 536870912) != 0 && !zzaue.zzd(bArr, iZzi3, i96)) {
                                                        throw new zzasa("Protocol message had invalid UTF-8.");
                                                    }
                                                    unsafe.putObject(obj2, j2, new String(bArr, iZzi3, i95, StandardCharsets.UTF_8));
                                                    iZzi3 = i96;
                                                }
                                                unsafe.putInt(obj2, j4, i19);
                                                iZzm = iZzi3;
                                                if (iZzm != i38) {
                                                    str = str;
                                                    i11 = i11;
                                                    i20 = iZzm;
                                                    i14 = i47 == true ? 1 : 0;
                                                } else {
                                                    str = str;
                                                    i11 = i11;
                                                    zzapxVar6 = zzapxVar2;
                                                    zzasuVar2 = zzasuVar;
                                                }
                                                obj5 = obj2;
                                                i44 = i17;
                                                i43 = i15;
                                                iZzq = i18;
                                                unsafe8 = unsafe;
                                                i45 = i19;
                                                i48 = i16;
                                            }
                                            i18 = i18;
                                            iZzm = i38;
                                            if (iZzm != i38) {
                                                str = str;
                                                i11 = i11;
                                                i20 = iZzm;
                                                i14 = i47 == true ? 1 : 0;
                                            } else {
                                                str = str;
                                                i11 = i11;
                                                zzapxVar6 = zzapxVar2;
                                                zzasuVar2 = zzasuVar;
                                            }
                                            obj5 = obj2;
                                            i44 = i17;
                                            i43 = i15;
                                            iZzq = i18;
                                            unsafe8 = unsafe;
                                            i45 = i19;
                                            i48 = i16;
                                            break;
                                        case 60:
                                            str = str;
                                            i18 = i94;
                                            i38 = i29;
                                            i19 = i19;
                                            i15 = 3;
                                            zzasuVar = this;
                                            if (i51 == 2) {
                                                Object objZzz = zzasuVar.zzz(obj, i19, i18);
                                                zzate zzateVarZzv3 = zzasuVar.zzv(i18);
                                                zzapxVar2 = zzapxVar4;
                                                i47 = z14 ? 1 : 0;
                                                obj2 = obj;
                                                unsafe = unsafe;
                                                int iZzn2 = zzapy.zzn(objZzz, zzateVarZzv3, bArr, i38, i10, zzapxVar);
                                                zzasuVar.zzI(obj2, i19, i18, objZzz);
                                                iZzm = iZzn2;
                                                i18 = i18;
                                            } else {
                                                unsafe = unsafe;
                                                i47 = z14 ? 1 : 0;
                                                zzapxVar2 = zzapxVar4;
                                                obj2 = obj;
                                                i18 = i18;
                                                iZzm = i38;
                                            }
                                            if (iZzm != i38) {
                                                str = str;
                                                i11 = i11;
                                                i20 = iZzm;
                                                i14 = i47 == true ? 1 : 0;
                                            } else {
                                                str = str;
                                                i11 = i11;
                                                zzapxVar6 = zzapxVar2;
                                                zzasuVar2 = zzasuVar;
                                            }
                                            obj5 = obj2;
                                            i44 = i17;
                                            i43 = i15;
                                            iZzq = i18;
                                            unsafe8 = unsafe;
                                            i45 = i19;
                                            i48 = i16;
                                            break;
                                        case 61:
                                            str = str;
                                            i40 = i94;
                                            i38 = i29;
                                            zzapxVar5 = zzapxVar4;
                                            i19 = i19;
                                            i15 = 3;
                                            zzasuVar = this;
                                            i41 = z14 ? 1 : 0;
                                            if (i51 == 2) {
                                                iZza2 = zzapy.zza(bArr, i38, zzapxVar5);
                                                unsafe.putObject(obj, j2, zzapxVar5.zzc);
                                                unsafe.putInt(obj, j4, i19);
                                                zzapxVar2 = zzapxVar5;
                                                unsafe = unsafe;
                                                iZzm = iZza2;
                                                i18 = i40;
                                                i47 = i41;
                                                obj2 = obj;
                                                if (iZzm != i38) {
                                                    str = str;
                                                    i11 = i11;
                                                    i20 = iZzm;
                                                    i14 = i47 == true ? 1 : 0;
                                                } else {
                                                    str = str;
                                                    i11 = i11;
                                                    zzapxVar6 = zzapxVar2;
                                                    zzasuVar2 = zzasuVar;
                                                }
                                                obj5 = obj2;
                                                i44 = i17;
                                                i43 = i15;
                                                iZzq = i18;
                                                unsafe8 = unsafe;
                                                i45 = i19;
                                                i48 = i16;
                                            } else {
                                                zzapxVar2 = zzapxVar5;
                                                i18 = i40;
                                                i47 = i41 == true ? 1 : 0;
                                                obj2 = obj;
                                                iZzm = i38;
                                                if (iZzm != i38) {
                                                    str = str;
                                                    i11 = i11;
                                                    i20 = iZzm;
                                                    i14 = i47 == true ? 1 : 0;
                                                } else {
                                                    str = str;
                                                    i11 = i11;
                                                    zzapxVar6 = zzapxVar2;
                                                    zzasuVar2 = zzasuVar;
                                                }
                                                obj5 = obj2;
                                                i44 = i17;
                                                i43 = i15;
                                                iZzq = i18;
                                                unsafe8 = unsafe;
                                                i45 = i19;
                                                i48 = i16;
                                            }
                                            break;
                                        case 63:
                                            str = str;
                                            i18 = i94;
                                            i38 = i29;
                                            zzapxVar5 = zzapxVar4;
                                            i19 = i19;
                                            i15 = 3;
                                            zzasuVar = this;
                                            i47 = z14 ? 1 : 0;
                                            if (i51 == 0) {
                                                iZza2 = zzapy.zzi(bArr, i38, zzapxVar5);
                                                int i97 = zzapxVar5.zza;
                                                i40 = i18;
                                                zzarp zzarpVarZzu2 = zzasuVar.zzu(i40);
                                                if (zzarpVarZzu2 == null || zzarpVarZzu2.zza(i97)) {
                                                    i41 = i47 == true ? 1 : 0;
                                                    unsafe.putObject(obj, j2, Integer.valueOf(i97));
                                                    unsafe.putInt(obj, j4, i19);
                                                } else {
                                                    zzatt zzattVarZzd = zzd(obj);
                                                    Long lValueOf = Long.valueOf(i97);
                                                    i41 = i47 == true ? 1 : 0;
                                                    zzattVarZzd.zzj(i41 == true ? 1 : 0, lValueOf);
                                                }
                                                zzapxVar2 = zzapxVar5;
                                                unsafe = unsafe;
                                                iZzm = iZza2;
                                                i18 = i40;
                                                i47 = i41;
                                                obj2 = obj;
                                                if (iZzm != i38) {
                                                    str = str;
                                                    i11 = i11;
                                                    i20 = iZzm;
                                                    i14 = i47 == true ? 1 : 0;
                                                } else {
                                                    str = str;
                                                    i11 = i11;
                                                    zzapxVar6 = zzapxVar2;
                                                    zzasuVar2 = zzasuVar;
                                                }
                                                obj5 = obj2;
                                                i44 = i17;
                                                i43 = i15;
                                                iZzq = i18;
                                                unsafe8 = unsafe;
                                                i45 = i19;
                                                i48 = i16;
                                            }
                                            zzapxVar2 = zzapxVar5;
                                            obj2 = obj;
                                            iZzm = i38;
                                            if (iZzm != i38) {
                                                str = str;
                                                i11 = i11;
                                                i20 = iZzm;
                                                i14 = i47 == true ? 1 : 0;
                                            } else {
                                                str = str;
                                                i11 = i11;
                                                zzapxVar6 = zzapxVar2;
                                                zzasuVar2 = zzasuVar;
                                            }
                                            obj5 = obj2;
                                            i44 = i17;
                                            i43 = i15;
                                            iZzq = i18;
                                            unsafe8 = unsafe;
                                            i45 = i19;
                                            i48 = i16;
                                            break;
                                        case 66:
                                            str = str;
                                            i18 = i94;
                                            i38 = i29;
                                            zzapxVar5 = zzapxVar4;
                                            i19 = i19;
                                            i15 = 3;
                                            zzasuVar = this;
                                            i47 = z14 ? 1 : 0;
                                            if (i51 == 0) {
                                                iZzi3 = zzapy.zzi(bArr, i38, zzapxVar5);
                                                unsafe.putObject(obj, j2, Integer.valueOf(zzaqo.zzH(zzapxVar5.zza)));
                                                unsafe.putInt(obj, j4, i19);
                                                zzapxVar2 = zzapxVar5;
                                                unsafe = unsafe;
                                                obj2 = obj;
                                                iZzm = iZzi3;
                                                if (iZzm != i38) {
                                                    str = str;
                                                    i11 = i11;
                                                    i20 = iZzm;
                                                    i14 = i47 == true ? 1 : 0;
                                                } else {
                                                    str = str;
                                                    i11 = i11;
                                                    zzapxVar6 = zzapxVar2;
                                                    zzasuVar2 = zzasuVar;
                                                }
                                                obj5 = obj2;
                                                i44 = i17;
                                                i43 = i15;
                                                iZzq = i18;
                                                unsafe8 = unsafe;
                                                i45 = i19;
                                                i48 = i16;
                                            }
                                            zzapxVar2 = zzapxVar5;
                                            obj2 = obj;
                                            iZzm = i38;
                                            if (iZzm != i38) {
                                                str = str;
                                                i11 = i11;
                                                i20 = iZzm;
                                                i14 = i47 == true ? 1 : 0;
                                            } else {
                                                str = str;
                                                i11 = i11;
                                                zzapxVar6 = zzapxVar2;
                                                zzasuVar2 = zzasuVar;
                                            }
                                            obj5 = obj2;
                                            i44 = i17;
                                            i43 = i15;
                                            iZzq = i18;
                                            unsafe8 = unsafe;
                                            i45 = i19;
                                            i48 = i16;
                                            break;
                                        case 67:
                                            str = str;
                                            zzapxVar5 = zzapxVar4;
                                            i19 = i19;
                                            i15 = 3;
                                            zzasuVar = this;
                                            if (i51 == 0) {
                                                i38 = i29;
                                                iZzi3 = zzapy.zzl(bArr, i38, zzapxVar5);
                                                i18 = i94;
                                                i47 = z14 ? 1 : 0;
                                                unsafe.putObject(obj, j2, Long.valueOf(zzaqo.zzJ(zzapxVar5.zzb)));
                                                unsafe.putInt(obj, j4, i19);
                                                zzapxVar2 = zzapxVar5;
                                                unsafe = unsafe;
                                                obj2 = obj;
                                                iZzm = iZzi3;
                                                if (iZzm != i38) {
                                                    str = str;
                                                    i11 = i11;
                                                    i20 = iZzm;
                                                    i14 = i47 == true ? 1 : 0;
                                                } else {
                                                    str = str;
                                                    i11 = i11;
                                                    zzapxVar6 = zzapxVar2;
                                                    zzasuVar2 = zzasuVar;
                                                }
                                                obj5 = obj2;
                                                i44 = i17;
                                                i43 = i15;
                                                iZzq = i18;
                                                unsafe8 = unsafe;
                                                i45 = i19;
                                                i48 = i16;
                                            } else {
                                                i38 = i29;
                                                unsafe = unsafe;
                                                obj2 = obj;
                                                i18 = i94;
                                                i47 = z14 ? 1 : 0;
                                                zzapxVar2 = zzapxVar5;
                                                iZzm = i38;
                                                if (iZzm != i38) {
                                                    str = str;
                                                    i11 = i11;
                                                    i20 = iZzm;
                                                    i14 = i47 == true ? 1 : 0;
                                                } else {
                                                    str = str;
                                                    i11 = i11;
                                                    zzapxVar6 = zzapxVar2;
                                                    zzasuVar2 = zzasuVar;
                                                }
                                                obj5 = obj2;
                                                i44 = i17;
                                                i43 = i15;
                                                iZzq = i18;
                                                unsafe8 = unsafe;
                                                i45 = i19;
                                                i48 = i16;
                                            }
                                            break;
                                        case 68:
                                            if (i51 == 3) {
                                                int i98 = ((z14 ? 1 : 0) & (-8)) | 4;
                                                Object objZzz2 = zzz(obj, i19, i94);
                                                i15 = 3;
                                                iZzm = zzapy.zzm(objZzz2, zzv(i94), bArr, i29, i10, i98, zzapxVar);
                                                zzI(obj, i19, i94, objZzz2);
                                                i38 = i29;
                                                unsafe = unsafe;
                                                obj2 = obj;
                                                zzasuVar = this;
                                                i19 = i19;
                                                i18 = i94;
                                                i47 = z14 ? 1 : 0;
                                                zzapxVar2 = zzapxVar4;
                                            } else {
                                                i15 = 3;
                                                str = str;
                                                unsafe = unsafe;
                                                i18 = i94;
                                                i38 = i29;
                                                zzapxVar2 = zzapxVar4;
                                                i19 = i19;
                                                zzasuVar = this;
                                                obj2 = obj;
                                                i47 = z14 ? 1 : 0;
                                                iZzm = i38;
                                            }
                                            if (iZzm != i38) {
                                                str = str;
                                                i11 = i11;
                                                i20 = iZzm;
                                                i14 = i47 == true ? 1 : 0;
                                            } else {
                                                str = str;
                                                i11 = i11;
                                                zzapxVar6 = zzapxVar2;
                                                zzasuVar2 = zzasuVar;
                                            }
                                            obj5 = obj2;
                                            i44 = i17;
                                            i43 = i15;
                                            iZzq = i18;
                                            unsafe8 = unsafe;
                                            i45 = i19;
                                            i48 = i16;
                                            break;
                                        default:
                                            str = str;
                                            i18 = i94;
                                            i38 = i29;
                                            zzapxVar2 = zzapxVar4;
                                            i19 = i19;
                                            i15 = 3;
                                            zzasuVar = this;
                                            i47 = z14 ? 1 : 0;
                                            obj2 = obj;
                                            iZzm = i38;
                                            if (iZzm != i38) {
                                                str = str;
                                                i11 = i11;
                                                i20 = iZzm;
                                                i14 = i47 == true ? 1 : 0;
                                            } else {
                                                str = str;
                                                i11 = i11;
                                                zzapxVar6 = zzapxVar2;
                                                zzasuVar2 = zzasuVar;
                                            }
                                            obj5 = obj2;
                                            i44 = i17;
                                            i43 = i15;
                                            iZzq = i18;
                                            unsafe8 = unsafe;
                                            i45 = i19;
                                            i48 = i16;
                                            break;
                                    }
                                } else if (i51 == 2) {
                                    Object objZzx = zzasuVar2.zzx(i94);
                                    Unsafe unsafe13 = unsafe5;
                                    Object object = unsafe13.getObject(obj, j2);
                                    if (zzasm.zza(object)) {
                                        zzasl zzaslVarZzb = zzasl.zza().zzb();
                                        zzasm.zzb(zzaslVarZzb, object);
                                        unsafe13.putObject(obj, j2, zzaslVarZzb);
                                        object = zzaslVarZzb;
                                    }
                                    zzasj zzasjVarZzc = ((zzask) objZzx).zzc();
                                    zzasl zzaslVar2 = (zzasl) object;
                                    int iZzi18 = zzapy.zzi(bArr, i29, zzapxVar4);
                                    int i99 = zzapxVar4.zza;
                                    if (i99 < 0 || i99 > i10 - iZzi18) {
                                        throw new zzasa("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                    }
                                    int i100 = iZzi18 + i99;
                                    Object obj6 = zzasjVarZzc.zzb;
                                    Object obj7 = zzasjVarZzc.zzd;
                                    Object obj8 = obj7;
                                    while (iZzi18 < i100) {
                                        Object obj9 = obj6;
                                        int iZzj2 = iZzi18 + 1;
                                        int i101 = bArr[iZzi18];
                                        if (i101 < 0) {
                                            z11 = z14;
                                            iZzj2 = zzapy.zzj(i101, bArr, iZzj2, zzapxVar4);
                                            i101 = zzapxVar4.zza;
                                        } else {
                                            z11 = z14;
                                        }
                                        int i102 = i101 >>> 3;
                                        int i103 = i101 & 7;
                                        zzasl zzaslVar3 = zzaslVar2;
                                        if (i102 == 1) {
                                            obj4 = obj7;
                                            boolean z15 = z11;
                                            unsafe7 = unsafe13;
                                            i42 = i94;
                                            zzauf zzaufVar = zzasjVarZzc.zza;
                                            if (i103 == zzaufVar.zza()) {
                                                iZzi18 = zzS(bArr, iZzj2, i10, zzaufVar, null, zzapxVar);
                                                obj6 = zzapxVar4.zzc;
                                                z12 = z15 ? 1 : 0;
                                                zzaslVar2 = zzaslVar3;
                                            } else {
                                                zzaslVar = zzaslVar3;
                                                z13 = z15;
                                            }
                                            i94 = i42;
                                            obj7 = obj4;
                                            unsafe13 = unsafe7;
                                            z11 = z12;
                                        } else if (i102 != 2) {
                                            obj4 = obj7;
                                            z13 = z11;
                                            unsafe7 = unsafe13;
                                            i42 = i94;
                                            zzaslVar = zzaslVar3;
                                        } else {
                                            zzauf zzaufVar2 = zzasjVarZzc.zzc;
                                            if (i103 == zzaufVar2.zza()) {
                                                iZzi18 = zzS(bArr, iZzj2, i10, zzaufVar2, obj7.getClass(), zzapxVar);
                                                Object obj10 = zzapxVar4.zzc;
                                                z12 = z11 ? 1 : 0;
                                                zzaslVar2 = zzaslVar3;
                                                i94 = i94;
                                                obj7 = obj7;
                                                unsafe13 = unsafe13;
                                                obj8 = obj10;
                                                obj6 = obj9;
                                            } else {
                                                obj4 = obj7;
                                                z13 = z11;
                                                unsafe7 = unsafe13;
                                                i42 = i94;
                                                zzaslVar = zzaslVar3;
                                            }
                                            z11 = z12;
                                        }
                                        iZzi18 = zzapy.zzo(i101, bArr, iZzj2, i10, zzapxVar4);
                                        z12 = z13;
                                        zzaslVar2 = zzaslVar;
                                        obj6 = obj9;
                                        i94 = i42;
                                        obj7 = obj4;
                                        unsafe13 = unsafe7;
                                        z11 = z12;
                                    }
                                    z11 = z14;
                                    Object obj11 = obj6;
                                    boolean z16 = z11;
                                    unsafe5 = unsafe13;
                                    iZzq = i94;
                                    zzasl zzaslVar4 = zzaslVar2;
                                    if (iZzi18 != i100) {
                                        throw new zzasa(str);
                                    }
                                    zzaslVar4.put(obj11, obj8);
                                    if (i100 != i29) {
                                        zzasuVar2 = this;
                                        i11 = i11;
                                        i10 = i10;
                                        i43 = 3;
                                        iZzm = i100;
                                        zzapxVar6 = zzapxVar4;
                                        i45 = i19;
                                        i48 = i16;
                                        i44 = -1;
                                        unsafe8 = unsafe5;
                                        obj5 = obj;
                                        i47 = z16 ? 1 : 0;
                                    } else {
                                        i14 = z16 ? 1 : 0;
                                        i15 = 3;
                                        i18 = iZzq;
                                        i20 = i100;
                                        zzapxVar2 = zzapxVar4;
                                        unsafe = unsafe5;
                                        zzasuVar = this;
                                        obj2 = obj;
                                    }
                                } else {
                                    iZzq = i94;
                                    i30 = z14 ? 1 : 0;
                                    str2 = str;
                                    i14 = i30;
                                    str = str2;
                                    i15 = 3;
                                    i18 = iZzq;
                                    i20 = i29;
                                    zzapxVar2 = zzapxVar4;
                                    unsafe = unsafe5;
                                    zzasuVar = this;
                                    obj2 = obj;
                                }
                            }
                        } else if (i51 == 2) {
                            zzart zzartVarZzd2 = (zzart) unsafe12.getObject(obj5, j2);
                            if (!zzartVarZzd2.zzc()) {
                                int size2 = zzartVarZzd2.size();
                                zzartVarZzd2 = zzartVarZzd2.zzd(size2 == 0 ? 10 : size2 + size2);
                                unsafe12.putObject(obj5, j2, zzartVarZzd2);
                            }
                            iZzm = zzapy.zze(zzasuVar2.zzv(iZzq), i47 == true ? 1 : 0, bArr, iZzj, i10, zzartVarZzd2, zzapxVar);
                            i10 = i10;
                            iZzq = iZzq;
                            unsafe8 = unsafe12;
                            zzapxVar6 = zzapxVar7;
                            i45 = i19;
                            i48 = i16;
                            i44 = -1;
                            i43 = 3;
                            i47 = i47 == true ? 1 : 0;
                            i11 = i11;
                        } else {
                            str2 = "Failed to parse the message.";
                            unsafe5 = unsafe12;
                            i29 = iZzj;
                            i30 = i47 == true ? 1 : 0;
                            zzapxVar4 = zzapxVar7;
                            i14 = i30;
                            str = str2;
                            i15 = 3;
                            i18 = iZzq;
                            i20 = i29;
                            zzapxVar2 = zzapxVar4;
                            unsafe = unsafe5;
                            zzasuVar = this;
                            obj2 = obj;
                        }
                    }
                } else {
                    i15 = i43;
                    str = "Failed to parse the message.";
                    zzasuVar = zzasuVar2;
                    i16 = i48;
                    i17 = i44;
                    unsafe = unsafe8;
                    i18 = 0;
                    i19 = i50;
                    zzapxVar2 = zzapxVar6;
                    obj2 = obj5;
                    i20 = iZzj;
                    i11 = i11;
                    i14 = i49;
                }
                if (i14 != i11 || i11 == 0) {
                    if (zzasuVar.zzh) {
                        zzaqy zzaqyVar = zzapxVar2.zzd;
                        int i104 = zzaqy.zzb;
                        int i105 = zzapw.zza;
                        if (zzaqyVar == zzaqy.zza) {
                            iZzh = zzapy.zzh(i14 == true ? 1 : 0 ? 1 : 0, bArr, i20, i10, zzd(obj), zzapxVar);
                        } else {
                            if (zzaqyVar.zzb(zzasuVar.zzg, i19) != null) {
                                throw null;
                            }
                            iZzh = zzapy.zzh(i14 == true ? 1 : 0 ? 1 : 0, bArr, i20, i10, zzd(obj), zzapxVar);
                        }
                    } else {
                        iZzh = zzapy.zzh(i14 == true ? 1 : 0 ? 1 : 0, bArr, i20, i10, zzd(obj), zzapxVar);
                    }
                    iZzm = iZzh;
                    zzapxVar6 = zzapxVar2;
                    i11 = i11;
                    zzasuVar2 = zzasuVar;
                    i47 = i14 == true ? 1 : 0;
                    obj5 = obj2;
                    i44 = i17;
                    i43 = i15;
                    iZzq = i18;
                    unsafe8 = unsafe;
                    i45 = i19;
                    i48 = i16;
                } else {
                    iZzm = i20;
                    i13 = i46;
                    i48 = i16;
                    i12 = 1048575;
                }
            } else {
                str = "Failed to parse the message.";
                zzasuVar = zzasuVar2;
                unsafe = unsafe8;
                i12 = 1048575;
                obj2 = obj5;
                i11 = i11;
                i13 = i46;
                i14 = i47;
            }
        }
        if (i48 != i12) {
            unsafe.putInt(obj2, i48, i13);
        }
        zzatt zzattVar = null;
        for (int i106 = zzasuVar.zzk; i106 < zzasuVar.zzl; i106++) {
            zzattVar = (zzatt) zzw(obj, zzasuVar.zzj[i106], zzattVar, zzasuVar.zzm, obj);
        }
        if (zzattVar != null) {
            zzasuVar.zzm.zzj(obj2, zzattVar);
        }
        if (i11 != 0) {
            String str3 = str;
            if (iZzm > i10 || i14 != i11) {
                throw new zzasa(str3);
            }
        } else if (iZzm != i10) {
            throw new zzasa(str);
        }
        return iZzm;
    }

    @Override // com.google.android.gms.internal.amapi.zzate
    public final Object zze() {
        return ((zzarm) this.zzg).zzav();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006f  */
    /* JADX WARN: Code duplicated, block: B:28:0x0075  */
    /* JADX WARN: Code duplicated, block: B:41:0x0082 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.amapi.zzate
    public final void zzf(Object obj) {
        if (zzO(obj)) {
            if (obj instanceof zzarm) {
                zzarm zzarmVar = (zzarm) obj;
                zzarmVar.zzaI(CborTagType.MAX_VALUE);
                zzarmVar.zza = 0;
                zzarmVar.zzaG();
            }
            int[] iArr = this.zzc;
            for (int i9 = 0; i9 < iArr.length; i9 += 3) {
                int iZzs = zzs(i9);
                int i10 = 1048575 & iZzs;
                int iZzr = zzr(iZzs);
                long j2 = i10;
                if (iZzr != 9) {
                    if (iZzr != 60 && iZzr != 68) {
                        switch (iZzr) {
                            case 17:
                                if (zzL(obj, i9)) {
                                    zzv(i9).zzf(zzb.getObject(obj, j2));
                                }
                                break;
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                            case 35:
                            case 36:
                            case 37:
                            case 38:
                            case 39:
                            case 40:
                            case 41:
                            case 42:
                            case 43:
                            case 44:
                            case 45:
                            case 46:
                            case 47:
                            case 48:
                            case 49:
                                ((zzart) zzatz.zzf(obj, j2)).zzb();
                                break;
                            case 50:
                                Unsafe unsafe = zzb;
                                Object object = unsafe.getObject(obj, j2);
                                if (object != null) {
                                    ((zzasl) object).zzc();
                                    unsafe.putObject(obj, j2, object);
                                }
                                break;
                        }
                    } else if (zzQ(obj, iArr[i9], i9)) {
                        zzv(i9).zzf(zzb.getObject(obj, j2));
                    }
                } else if (zzL(obj, i9)) {
                    zzv(i9).zzf(zzb.getObject(obj, j2));
                }
            }
            this.zzm.zzi(obj);
            if (this.zzh) {
                this.zzn.zza(obj);
            }
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzate
    public final void zzg(Object obj, Object obj2) {
        zzB(obj);
        obj2.getClass();
        int i9 = 0;
        while (true) {
            int[] iArr = this.zzc;
            if (i9 >= iArr.length) {
                zzatf.zzq(this.zzm, obj, obj2);
                if (this.zzh) {
                    zzatf.zzp(this.zzn, obj, obj2);
                    return;
                }
                return;
            }
            int iZzs = zzs(i9);
            int i10 = 1048575 & iZzs;
            int iZzr = zzr(iZzs);
            int i11 = iArr[i9];
            long j2 = i10;
            switch (iZzr) {
                case 0:
                    if (zzL(obj2, i9)) {
                        zzatz.zzo(obj, j2, zzatz.zza(obj2, j2));
                        zzF(obj, i9);
                    }
                    break;
                case 1:
                    if (zzL(obj2, i9)) {
                        zzatz.zzp(obj, j2, zzatz.zzb(obj2, j2));
                        zzF(obj, i9);
                    }
                    break;
                case 2:
                    if (zzL(obj2, i9)) {
                        zzatz.zzr(obj, j2, zzatz.zzd(obj2, j2));
                        zzF(obj, i9);
                    }
                    break;
                case 3:
                    if (zzL(obj2, i9)) {
                        zzatz.zzr(obj, j2, zzatz.zzd(obj2, j2));
                        zzF(obj, i9);
                    }
                    break;
                case 4:
                    if (zzL(obj2, i9)) {
                        zzatz.zzq(obj, j2, zzatz.zzc(obj2, j2));
                        zzF(obj, i9);
                    }
                    break;
                case 5:
                    if (zzL(obj2, i9)) {
                        zzatz.zzr(obj, j2, zzatz.zzd(obj2, j2));
                        zzF(obj, i9);
                    }
                    break;
                case 6:
                    if (zzL(obj2, i9)) {
                        zzatz.zzq(obj, j2, zzatz.zzc(obj2, j2));
                        zzF(obj, i9);
                    }
                    break;
                case 7:
                    if (zzL(obj2, i9)) {
                        zzatz.zzm(obj, j2, zzatz.zzw(obj2, j2));
                        zzF(obj, i9);
                    }
                    break;
                case 8:
                    if (zzL(obj2, i9)) {
                        zzatz.zzs(obj, j2, zzatz.zzf(obj2, j2));
                        zzF(obj, i9);
                    }
                    break;
                case 9:
                    zzC(obj, obj2, i9);
                    break;
                case 10:
                    if (zzL(obj2, i9)) {
                        zzatz.zzs(obj, j2, zzatz.zzf(obj2, j2));
                        zzF(obj, i9);
                    }
                    break;
                case 11:
                    if (zzL(obj2, i9)) {
                        zzatz.zzq(obj, j2, zzatz.zzc(obj2, j2));
                        zzF(obj, i9);
                    }
                    break;
                case 12:
                    if (zzL(obj2, i9)) {
                        zzatz.zzq(obj, j2, zzatz.zzc(obj2, j2));
                        zzF(obj, i9);
                    }
                    break;
                case 13:
                    if (zzL(obj2, i9)) {
                        zzatz.zzq(obj, j2, zzatz.zzc(obj2, j2));
                        zzF(obj, i9);
                    }
                    break;
                case 14:
                    if (zzL(obj2, i9)) {
                        zzatz.zzr(obj, j2, zzatz.zzd(obj2, j2));
                        zzF(obj, i9);
                    }
                    break;
                case 15:
                    if (zzL(obj2, i9)) {
                        zzatz.zzq(obj, j2, zzatz.zzc(obj2, j2));
                        zzF(obj, i9);
                    }
                    break;
                case 16:
                    if (zzL(obj2, i9)) {
                        zzatz.zzr(obj, j2, zzatz.zzd(obj2, j2));
                        zzF(obj, i9);
                    }
                    break;
                case 17:
                    zzC(obj, obj2, i9);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    zzart zzartVarZzd = (zzart) zzatz.zzf(obj, j2);
                    zzart zzartVar = (zzart) zzatz.zzf(obj2, j2);
                    int size = zzartVarZzd.size();
                    int size2 = zzartVar.size();
                    if (size > 0 && size2 > 0) {
                        if (!zzartVarZzd.zzc()) {
                            zzartVarZzd = zzartVarZzd.zzd(size2 + size);
                        }
                        zzartVarZzd.addAll(zzartVar);
                    }
                    if (size > 0) {
                        zzartVar = zzartVarZzd;
                    }
                    zzatz.zzs(obj, j2, zzartVar);
                    break;
                case 50:
                    int i12 = zzatf.zza;
                    zzatz.zzs(obj, j2, zzasm.zzb(zzatz.zzf(obj, j2), zzatz.zzf(obj2, j2)));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (zzQ(obj2, i11, i9)) {
                        zzatz.zzs(obj, j2, zzatz.zzf(obj2, j2));
                        zzG(obj, i11, i9);
                    }
                    break;
                case 60:
                    zzD(obj, obj2, i9);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (zzQ(obj2, i11, i9)) {
                        zzatz.zzs(obj, j2, zzatz.zzf(obj2, j2));
                        zzG(obj, i11, i9);
                    }
                    break;
                case 68:
                    zzD(obj, obj2, i9);
                    break;
            }
            i9 += 3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:140:0x051a  */
    /* JADX WARN: Code duplicated, block: B:320:? A[RETURN, SYNTHETIC] */
    @Override // com.google.android.gms.internal.amapi.zzate
    public final void zzh(Object obj, zzatd zzatdVar, zzaqy zzaqyVar) throws IOException {
        Object objZzw;
        zzaqyVar.getClass();
        zzB(obj);
        zzats zzatsVar = this.zzm;
        Object objZza = null;
        while (true) {
            try {
                int iZzc = zzatdVar.zzc();
                int iZzo = zzo(iZzc);
                if (iZzo >= 0) {
                    int iZzs = zzs(iZzo);
                    try {
                        switch (zzr(iZzs)) {
                            case 0:
                                zzatz.zzo(obj, iZzs & 1048575, zzatdVar.zza());
                                zzF(obj, iZzo);
                                continue;
                            case 1:
                                zzatz.zzp(obj, iZzs & 1048575, zzatdVar.zzb());
                                zzF(obj, iZzo);
                                continue;
                            case 2:
                                zzatz.zzr(obj, iZzs & 1048575, zzatdVar.zzl());
                                zzF(obj, iZzo);
                                continue;
                            case 3:
                                zzatz.zzr(obj, iZzs & 1048575, zzatdVar.zzo());
                                zzF(obj, iZzo);
                                continue;
                            case 4:
                                zzatz.zzq(obj, iZzs & 1048575, zzatdVar.zzg());
                                zzF(obj, iZzo);
                                continue;
                            case 5:
                                zzatz.zzr(obj, iZzs & 1048575, zzatdVar.zzk());
                                zzF(obj, iZzo);
                                continue;
                            case 6:
                                zzatz.zzq(obj, iZzs & 1048575, zzatdVar.zzf());
                                zzF(obj, iZzo);
                                continue;
                            case 7:
                                zzatz.zzm(obj, iZzs & 1048575, zzatdVar.zzO());
                                zzF(obj, iZzo);
                                continue;
                            case 8:
                                zzE(obj, iZzs, zzatdVar);
                                zzF(obj, iZzo);
                                continue;
                            case 9:
                                zzasr zzasrVar = (zzasr) zzy(obj, iZzo);
                                zzatdVar.zzu(zzasrVar, zzv(iZzo), zzaqyVar);
                                zzH(obj, iZzo, zzasrVar);
                                continue;
                            case 10:
                                zzatz.zzs(obj, iZzs & 1048575, zzatdVar.zzp());
                                zzF(obj, iZzo);
                                continue;
                            case 11:
                                zzatz.zzq(obj, iZzs & 1048575, zzatdVar.zzj());
                                zzF(obj, iZzo);
                                continue;
                            case 12:
                                int iZze = zzatdVar.zze();
                                zzarp zzarpVarZzu = zzu(iZzo);
                                if (zzarpVarZzu == null || zzarpVarZzu.zza(iZze)) {
                                    zzatz.zzq(obj, iZzs & 1048575, iZze);
                                    zzF(obj, iZzo);
                                    continue;
                                } else {
                                    objZza = zzatf.zzo(obj, iZzc, iZze, objZza, zzatsVar);
                                }
                                break;
                            case 13:
                                zzatz.zzq(obj, iZzs & 1048575, zzatdVar.zzh());
                                zzF(obj, iZzo);
                                continue;
                            case 14:
                                zzatz.zzr(obj, iZzs & 1048575, zzatdVar.zzm());
                                zzF(obj, iZzo);
                                continue;
                            case 15:
                                zzatz.zzq(obj, iZzs & 1048575, zzatdVar.zzi());
                                zzF(obj, iZzo);
                                continue;
                            case 16:
                                zzatz.zzr(obj, iZzs & 1048575, zzatdVar.zzn());
                                zzF(obj, iZzo);
                                continue;
                            case 17:
                                zzasr zzasrVar2 = (zzasr) zzy(obj, iZzo);
                                zzatdVar.zzt(zzasrVar2, zzv(iZzo), zzaqyVar);
                                zzH(obj, iZzo, zzasrVar2);
                                continue;
                            case 18:
                                zzatdVar.zzx(zzasd.zza(obj, iZzs & 1048575));
                                continue;
                            case 19:
                                zzatdVar.zzB(zzasd.zza(obj, iZzs & 1048575));
                                continue;
                            case 20:
                                zzatdVar.zzE(zzasd.zza(obj, iZzs & 1048575));
                                continue;
                            case 21:
                                zzatdVar.zzN(zzasd.zza(obj, iZzs & 1048575));
                                continue;
                            case 22:
                                zzatdVar.zzD(zzasd.zza(obj, iZzs & 1048575));
                                continue;
                            case 23:
                                zzatdVar.zzA(zzasd.zza(obj, iZzs & 1048575));
                                continue;
                            case 24:
                                zzatdVar.zzz(zzasd.zza(obj, iZzs & 1048575));
                                continue;
                            case 25:
                                zzatdVar.zzv(zzasd.zza(obj, iZzs & 1048575));
                                continue;
                            case 26:
                                if (zzK(iZzs)) {
                                    ((zzaqp) zzatdVar).zzL(zzasd.zza(obj, iZzs & 1048575), true);
                                } else {
                                    ((zzaqp) zzatdVar).zzL(zzasd.zza(obj, iZzs & 1048575), false);
                                    continue;
                                }
                                break;
                            case 27:
                                zzatdVar.zzG(zzasd.zza(obj, iZzs & 1048575), zzv(iZzo), zzaqyVar);
                                continue;
                            case 28:
                                zzatdVar.zzw(zzasd.zza(obj, iZzs & 1048575));
                                continue;
                            case 29:
                                zzatdVar.zzM(zzasd.zza(obj, iZzs & 1048575));
                                continue;
                            case 30:
                                List listZza = zzasd.zza(obj, iZzs & 1048575);
                                zzatdVar.zzy(listZza);
                                objZza = zzatf.zzn(obj, iZzc, listZza, zzu(iZzo), objZza, zzatsVar);
                                continue;
                            case 31:
                                zzatdVar.zzH(zzasd.zza(obj, iZzs & 1048575));
                                continue;
                            case 32:
                                zzatdVar.zzI(zzasd.zza(obj, iZzs & 1048575));
                                continue;
                            case 33:
                                zzatdVar.zzJ(zzasd.zza(obj, iZzs & 1048575));
                                continue;
                            case 34:
                                zzatdVar.zzK(zzasd.zza(obj, iZzs & 1048575));
                                continue;
                            case 35:
                                zzatdVar.zzx(zzasd.zza(obj, iZzs & 1048575));
                                continue;
                            case 36:
                                zzatdVar.zzB(zzasd.zza(obj, iZzs & 1048575));
                                continue;
                            case 37:
                                zzatdVar.zzE(zzasd.zza(obj, iZzs & 1048575));
                                continue;
                            case 38:
                                zzatdVar.zzN(zzasd.zza(obj, iZzs & 1048575));
                                continue;
                            case 39:
                                zzatdVar.zzD(zzasd.zza(obj, iZzs & 1048575));
                                continue;
                            case 40:
                                zzatdVar.zzA(zzasd.zza(obj, iZzs & 1048575));
                                continue;
                            case 41:
                                zzatdVar.zzz(zzasd.zza(obj, iZzs & 1048575));
                                continue;
                            case 42:
                                zzatdVar.zzv(zzasd.zza(obj, iZzs & 1048575));
                                continue;
                            case 43:
                                zzatdVar.zzM(zzasd.zza(obj, iZzs & 1048575));
                                continue;
                            case 44:
                                List listZza2 = zzasd.zza(obj, iZzs & 1048575);
                                zzatdVar.zzy(listZza2);
                                objZza = zzatf.zzn(obj, iZzc, listZza2, zzu(iZzo), objZza, zzatsVar);
                                continue;
                            case 45:
                                zzatdVar.zzH(zzasd.zza(obj, iZzs & 1048575));
                                continue;
                            case 46:
                                zzatdVar.zzI(zzasd.zza(obj, iZzs & 1048575));
                                continue;
                            case 47:
                                zzatdVar.zzJ(zzasd.zza(obj, iZzs & 1048575));
                                continue;
                            case 48:
                                zzatdVar.zzK(zzasd.zza(obj, iZzs & 1048575));
                                continue;
                            case 49:
                                zzatdVar.zzC(zzasd.zza(obj, iZzs & 1048575), zzv(iZzo), zzaqyVar);
                                continue;
                            case 50:
                                Object objZzx = zzx(iZzo);
                                long jZzs = zzs(iZzo) & 1048575;
                                Object objZzf = zzatz.zzf(obj, jZzs);
                                if (objZzf == null) {
                                    objZzf = zzasl.zza().zzb();
                                    zzatz.zzs(obj, jZzs, objZzf);
                                } else if (zzasm.zza(objZzf)) {
                                    Object objZzb = zzasl.zza().zzb();
                                    zzasm.zzb(objZzb, objZzf);
                                    zzatz.zzs(obj, jZzs, objZzb);
                                    objZzf = objZzb;
                                }
                                zzatdVar.zzF((zzasl) objZzf, ((zzask) objZzx).zzc(), zzaqyVar);
                                continue;
                            case 51:
                                zzatz.zzs(obj, iZzs & 1048575, Double.valueOf(zzatdVar.zza()));
                                zzG(obj, iZzc, iZzo);
                                continue;
                            case 52:
                                zzatz.zzs(obj, iZzs & 1048575, Float.valueOf(zzatdVar.zzb()));
                                zzG(obj, iZzc, iZzo);
                                continue;
                            case 53:
                                zzatz.zzs(obj, iZzs & 1048575, Long.valueOf(zzatdVar.zzl()));
                                zzG(obj, iZzc, iZzo);
                                continue;
                            case 54:
                                zzatz.zzs(obj, iZzs & 1048575, Long.valueOf(zzatdVar.zzo()));
                                zzG(obj, iZzc, iZzo);
                                continue;
                            case 55:
                                zzatz.zzs(obj, iZzs & 1048575, Integer.valueOf(zzatdVar.zzg()));
                                zzG(obj, iZzc, iZzo);
                                continue;
                            case 56:
                                zzatz.zzs(obj, iZzs & 1048575, Long.valueOf(zzatdVar.zzk()));
                                zzG(obj, iZzc, iZzo);
                                continue;
                            case 57:
                                zzatz.zzs(obj, iZzs & 1048575, Integer.valueOf(zzatdVar.zzf()));
                                zzG(obj, iZzc, iZzo);
                                continue;
                            case 58:
                                zzatz.zzs(obj, iZzs & 1048575, Boolean.valueOf(zzatdVar.zzO()));
                                zzG(obj, iZzc, iZzo);
                                continue;
                            case 59:
                                zzE(obj, iZzs, zzatdVar);
                                zzG(obj, iZzc, iZzo);
                                continue;
                            case 60:
                                zzasr zzasrVar3 = (zzasr) zzz(obj, iZzc, iZzo);
                                zzatdVar.zzu(zzasrVar3, zzv(iZzo), zzaqyVar);
                                zzI(obj, iZzc, iZzo, zzasrVar3);
                                continue;
                            case 61:
                                zzatz.zzs(obj, iZzs & 1048575, zzatdVar.zzp());
                                zzG(obj, iZzc, iZzo);
                                continue;
                            case 62:
                                zzatz.zzs(obj, iZzs & 1048575, Integer.valueOf(zzatdVar.zzj()));
                                zzG(obj, iZzc, iZzo);
                                continue;
                            case 63:
                                int iZze2 = zzatdVar.zze();
                                zzarp zzarpVarZzu2 = zzu(iZzo);
                                if (zzarpVarZzu2 == null || zzarpVarZzu2.zza(iZze2)) {
                                    zzatz.zzs(obj, iZzs & 1048575, Integer.valueOf(iZze2));
                                    zzG(obj, iZzc, iZzo);
                                    continue;
                                } else {
                                    objZza = zzatf.zzo(obj, iZzc, iZze2, objZza, zzatsVar);
                                }
                                break;
                            case 64:
                                zzatz.zzs(obj, iZzs & 1048575, Integer.valueOf(zzatdVar.zzh()));
                                zzG(obj, iZzc, iZzo);
                                continue;
                            case 65:
                                zzatz.zzs(obj, iZzs & 1048575, Long.valueOf(zzatdVar.zzm()));
                                zzG(obj, iZzc, iZzo);
                                continue;
                            case 66:
                                zzatz.zzs(obj, iZzs & 1048575, Integer.valueOf(zzatdVar.zzi()));
                                zzG(obj, iZzc, iZzo);
                                continue;
                            case 67:
                                zzatz.zzs(obj, iZzs & 1048575, Long.valueOf(zzatdVar.zzn()));
                                zzG(obj, iZzc, iZzo);
                                continue;
                            case 68:
                                zzasr zzasrVar4 = (zzasr) zzz(obj, iZzc, iZzo);
                                zzatdVar.zzt(zzasrVar4, zzv(iZzo), zzaqyVar);
                                zzI(obj, iZzc, iZzo, zzasrVar4);
                                continue;
                            default:
                                if (objZza == null) {
                                    objZza = zzatsVar.zza(obj);
                                }
                                if (!zzatsVar.zzk(objZza, zzatdVar, 0)) {
                                    objZzw = objZza;
                                    for (int i9 = this.zzk; i9 < this.zzl; i9++) {
                                        objZzw = zzw(obj, this.zzj[i9], objZzw, zzatsVar, obj);
                                    }
                                }
                                break;
                        }
                    } catch (zzarz unused) {
                        if (objZza == null) {
                            objZza = zzatsVar.zza(obj);
                        }
                        if (!zzatsVar.zzk(objZza, zzatdVar, 0)) {
                            objZzw = objZza;
                            for (int i10 = this.zzk; i10 < this.zzl; i10++) {
                                objZzw = zzw(obj, this.zzj[i10], objZzw, zzatsVar, obj);
                            }
                            if (objZzw != null) {
                                zzatsVar.zzj(obj, objZzw);
                            }
                        }
                    }
                } else if (iZzc == Integer.MAX_VALUE) {
                    objZzw = objZza;
                    for (int i11 = this.zzk; i11 < this.zzl; i11++) {
                        objZzw = zzw(obj, this.zzj[i11], objZzw, zzatsVar, obj);
                    }
                } else {
                    if ((!this.zzh ? null : zzaqyVar.zzb(this.zzg, iZzc)) != null) {
                        throw null;
                    }
                    if (objZza == null) {
                        objZza = zzatsVar.zza(obj);
                    }
                    if (!zzatsVar.zzk(objZza, zzatdVar, 0)) {
                        objZzw = objZza;
                        for (int i12 = this.zzk; i12 < this.zzl; i12++) {
                            objZzw = zzw(obj, this.zzj[i12], objZzw, zzatsVar, obj);
                        }
                    }
                }
            } catch (Throwable th) {
                Object objZzw2 = objZza;
                for (int i13 = this.zzk; i13 < this.zzl; i13++) {
                    objZzw2 = zzw(obj, this.zzj[i13], objZzw2, zzatsVar, obj);
                }
                if (objZzw2 != null) {
                    zzatsVar.zzj(obj, objZzw2);
                }
                throw th;
            }
        }
        if (objZzw != null) {
            zzatsVar.zzj(obj, objZzw);
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzate
    public final void zzi(Object obj, byte[] bArr, int i9, int i10, zzapx zzapxVar) throws IOException {
        zzc(obj, bArr, i9, i10, 0, zzapxVar);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v20 */
    @Override // com.google.android.gms.internal.amapi.zzate
    public final void zzj(Object obj, zzauh zzauhVar) throws IOException {
        Map.Entry entry;
        int i9;
        int i10;
        int i11;
        int i12;
        Map.Entry entry2;
        int[] iArr;
        ?? r10 = 1;
        if (this.zzh) {
            zzard zzardVar = ((zzarj) obj).zzb;
            if (zzardVar.zza.isEmpty()) {
                entry = null;
            } else {
                entry = (Map.Entry) zzardVar.zzf().next();
            }
        } else {
            entry = null;
        }
        int[] iArr2 = this.zzc;
        Unsafe unsafe = zzb;
        int i13 = 1048575;
        int i14 = 1048575;
        int i15 = 0;
        int i16 = 0;
        while (i16 < iArr2.length) {
            int iZzs = zzs(i16);
            int iZzr = zzr(iZzs);
            int i17 = iArr2[i16];
            if (iZzr <= 17) {
                int i18 = iArr2[i16 + 2];
                int i19 = i18 & i13;
                if (i19 != i14) {
                    i15 = i19 == i13 ? 0 : unsafe.getInt(obj, i19);
                    i14 = i19;
                }
                i10 = i15;
                i11 = r10 << (i18 >>> 20);
                i9 = i14;
            } else {
                i9 = i14;
                i10 = i15;
                i11 = 0;
            }
            if (entry != null) {
                throw null;
            }
            long j2 = iZzs & i13;
            switch (iZzr) {
                case 0:
                    i12 = i16;
                    entry2 = entry;
                    iArr = iArr2;
                    if (zzM(obj, i12, i9, i10, i11)) {
                        zzauhVar.zzf(i17, zzatz.zza(obj, j2));
                    }
                    break;
                case 1:
                    i12 = i16;
                    entry2 = entry;
                    iArr = iArr2;
                    if (zzM(obj, i12, i9, i10, i11)) {
                        zzauhVar.zzo(i17, zzatz.zzb(obj, j2));
                    }
                    break;
                case 2:
                    i12 = i16;
                    entry2 = entry;
                    iArr = iArr2;
                    if (zzM(obj, i12, i9, i10, i11)) {
                        zzauhVar.zzt(i17, unsafe.getLong(obj, j2));
                    }
                    break;
                case 3:
                    i12 = i16;
                    entry2 = entry;
                    iArr = iArr2;
                    if (zzM(obj, i12, i9, i10, i11)) {
                        zzauhVar.zzL(i17, unsafe.getLong(obj, j2));
                    }
                    break;
                case 4:
                    i12 = i16;
                    entry2 = entry;
                    iArr = iArr2;
                    if (zzM(obj, i12, i9, i10, i11)) {
                        zzauhVar.zzr(i17, unsafe.getInt(obj, j2));
                    }
                    break;
                case 5:
                    i12 = i16;
                    entry2 = entry;
                    iArr = iArr2;
                    if (zzM(obj, i12, i9, i10, i11)) {
                        zzauhVar.zzm(i17, unsafe.getLong(obj, j2));
                    }
                    break;
                case 6:
                    i12 = i16;
                    entry2 = entry;
                    iArr = iArr2;
                    if (zzM(obj, i12, i9, i10, i11)) {
                        zzauhVar.zzk(i17, unsafe.getInt(obj, j2));
                    }
                    break;
                case 7:
                    i12 = i16;
                    entry2 = entry;
                    iArr = iArr2;
                    if (zzM(obj, i12, i9, i10, i11)) {
                        zzauhVar.zzb(i17, zzatz.zzw(obj, j2));
                    }
                    break;
                case 8:
                    i12 = i16;
                    entry2 = entry;
                    iArr = iArr2;
                    if (zzM(obj, i12, i9, i10, i11)) {
                        zzT(i17, unsafe.getObject(obj, j2), zzauhVar);
                    }
                    break;
                case 9:
                    i12 = i16;
                    entry2 = entry;
                    iArr = iArr2;
                    if (zzM(obj, i12, i9, i10, i11)) {
                        zzauhVar.zzw(i17, unsafe.getObject(obj, j2), zzv(i12));
                    }
                    break;
                case 10:
                    i12 = i16;
                    entry2 = entry;
                    iArr = iArr2;
                    if (zzM(obj, i12, i9, i10, i11)) {
                        zzauhVar.zzd(i17, (zzaqj) unsafe.getObject(obj, j2));
                    }
                    break;
                case 11:
                    i12 = i16;
                    entry2 = entry;
                    iArr = iArr2;
                    if (zzM(obj, i12, i9, i10, i11)) {
                        zzauhVar.zzJ(i17, unsafe.getInt(obj, j2));
                    }
                    break;
                case 12:
                    i12 = i16;
                    entry2 = entry;
                    iArr = iArr2;
                    if (zzM(obj, i12, i9, i10, i11)) {
                        zzauhVar.zzi(i17, unsafe.getInt(obj, j2));
                    }
                    break;
                case 13:
                    i12 = i16;
                    entry2 = entry;
                    iArr = iArr2;
                    if (zzM(obj, i12, i9, i10, i11)) {
                        zzauhVar.zzy(i17, unsafe.getInt(obj, j2));
                    }
                    break;
                case 14:
                    i12 = i16;
                    entry2 = entry;
                    iArr = iArr2;
                    if (zzM(obj, i12, i9, i10, i11)) {
                        zzauhVar.zzA(i17, unsafe.getLong(obj, j2));
                    }
                    break;
                case 15:
                    i12 = i16;
                    entry2 = entry;
                    iArr = iArr2;
                    if (zzM(obj, i12, i9, i10, i11)) {
                        zzauhVar.zzC(i17, unsafe.getInt(obj, j2));
                    }
                    break;
                case 16:
                    i12 = i16;
                    entry2 = entry;
                    iArr = iArr2;
                    if (zzM(obj, i12, i9, i10, i11)) {
                        zzauhVar.zzE(i17, unsafe.getLong(obj, j2));
                    }
                    break;
                case 17:
                    i12 = i16;
                    if (zzM(obj, i16, i9, i10, i11)) {
                        zzauhVar.zzq(i17, unsafe.getObject(obj, j2), zzv(i12));
                    }
                    entry2 = entry;
                    iArr = iArr2;
                    break;
                case 18:
                    zzatf.zzs(iArr2[i16], (List) unsafe.getObject(obj, j2), zzauhVar, false);
                    i12 = i16;
                    entry2 = entry;
                    iArr = iArr2;
                    break;
                case 19:
                    zzatf.zzw(iArr2[i16], (List) unsafe.getObject(obj, j2), zzauhVar, false);
                    i12 = i16;
                    entry2 = entry;
                    iArr = iArr2;
                    break;
                case 20:
                    zzatf.zzy(iArr2[i16], (List) unsafe.getObject(obj, j2), zzauhVar, false);
                    i12 = i16;
                    entry2 = entry;
                    iArr = iArr2;
                    break;
                case 21:
                    zzatf.zzE(iArr2[i16], (List) unsafe.getObject(obj, j2), zzauhVar, false);
                    i12 = i16;
                    entry2 = entry;
                    iArr = iArr2;
                    break;
                case 22:
                    zzatf.zzx(iArr2[i16], (List) unsafe.getObject(obj, j2), zzauhVar, false);
                    i12 = i16;
                    entry2 = entry;
                    iArr = iArr2;
                    break;
                case 23:
                    zzatf.zzv(iArr2[i16], (List) unsafe.getObject(obj, j2), zzauhVar, false);
                    i12 = i16;
                    entry2 = entry;
                    iArr = iArr2;
                    break;
                case 24:
                    zzatf.zzu(iArr2[i16], (List) unsafe.getObject(obj, j2), zzauhVar, false);
                    i12 = i16;
                    entry2 = entry;
                    iArr = iArr2;
                    break;
                case 25:
                    zzatf.zzr(iArr2[i16], (List) unsafe.getObject(obj, j2), zzauhVar, false);
                    i12 = i16;
                    entry2 = entry;
                    iArr = iArr2;
                    break;
                case 26:
                    int i20 = iArr2[i16];
                    List list = (List) unsafe.getObject(obj, j2);
                    int i21 = zzatf.zza;
                    if (list != null && !list.isEmpty()) {
                        zzauhVar.zzI(i20, list);
                    }
                    i12 = i16;
                    entry2 = entry;
                    iArr = iArr2;
                    break;
                case 27:
                    int i22 = iArr2[i16];
                    List list2 = (List) unsafe.getObject(obj, j2);
                    zzate zzateVarZzv = zzv(i16);
                    int i23 = zzatf.zza;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i24 = 0; i24 < list2.size(); i24 += r10) {
                            ((zzaqu) zzauhVar).zzw(i22, list2.get(i24), zzateVarZzv);
                        }
                    }
                    i12 = i16;
                    entry2 = entry;
                    iArr = iArr2;
                    break;
                case 28:
                    int i25 = iArr2[i16];
                    List list3 = (List) unsafe.getObject(obj, j2);
                    int i26 = zzatf.zza;
                    if (list3 != null && !list3.isEmpty()) {
                        zzauhVar.zze(i25, list3);
                    }
                    i12 = i16;
                    entry2 = entry;
                    iArr = iArr2;
                    break;
                case 29:
                    zzatf.zzD(iArr2[i16], (List) unsafe.getObject(obj, j2), zzauhVar, false);
                    i12 = i16;
                    entry2 = entry;
                    iArr = iArr2;
                    break;
                case 30:
                    zzatf.zzt(iArr2[i16], (List) unsafe.getObject(obj, j2), zzauhVar, false);
                    i12 = i16;
                    entry2 = entry;
                    iArr = iArr2;
                    break;
                case 31:
                    zzatf.zzz(iArr2[i16], (List) unsafe.getObject(obj, j2), zzauhVar, false);
                    i12 = i16;
                    entry2 = entry;
                    iArr = iArr2;
                    break;
                case 32:
                    zzatf.zzA(iArr2[i16], (List) unsafe.getObject(obj, j2), zzauhVar, false);
                    i12 = i16;
                    entry2 = entry;
                    iArr = iArr2;
                    break;
                case 33:
                    zzatf.zzB(iArr2[i16], (List) unsafe.getObject(obj, j2), zzauhVar, false);
                    i12 = i16;
                    entry2 = entry;
                    iArr = iArr2;
                    break;
                case 34:
                    zzatf.zzC(iArr2[i16], (List) unsafe.getObject(obj, j2), zzauhVar, false);
                    i12 = i16;
                    entry2 = entry;
                    iArr = iArr2;
                    break;
                case 35:
                    zzatf.zzs(iArr2[i16], (List) unsafe.getObject(obj, j2), zzauhVar, r10);
                    i12 = i16;
                    entry2 = entry;
                    iArr = iArr2;
                    break;
                case 36:
                    zzatf.zzw(iArr2[i16], (List) unsafe.getObject(obj, j2), zzauhVar, r10);
                    i12 = i16;
                    entry2 = entry;
                    iArr = iArr2;
                    break;
                case 37:
                    zzatf.zzy(iArr2[i16], (List) unsafe.getObject(obj, j2), zzauhVar, r10);
                    i12 = i16;
                    entry2 = entry;
                    iArr = iArr2;
                    break;
                case 38:
                    zzatf.zzE(iArr2[i16], (List) unsafe.getObject(obj, j2), zzauhVar, r10);
                    i12 = i16;
                    entry2 = entry;
                    iArr = iArr2;
                    break;
                case 39:
                    zzatf.zzx(iArr2[i16], (List) unsafe.getObject(obj, j2), zzauhVar, r10);
                    i12 = i16;
                    entry2 = entry;
                    iArr = iArr2;
                    break;
                case 40:
                    zzatf.zzv(iArr2[i16], (List) unsafe.getObject(obj, j2), zzauhVar, r10);
                    i12 = i16;
                    entry2 = entry;
                    iArr = iArr2;
                    break;
                case 41:
                    zzatf.zzu(iArr2[i16], (List) unsafe.getObject(obj, j2), zzauhVar, r10);
                    i12 = i16;
                    entry2 = entry;
                    iArr = iArr2;
                    break;
                case 42:
                    zzatf.zzr(iArr2[i16], (List) unsafe.getObject(obj, j2), zzauhVar, r10);
                    i12 = i16;
                    entry2 = entry;
                    iArr = iArr2;
                    break;
                case 43:
                    zzatf.zzD(iArr2[i16], (List) unsafe.getObject(obj, j2), zzauhVar, r10);
                    i12 = i16;
                    entry2 = entry;
                    iArr = iArr2;
                    break;
                case 44:
                    zzatf.zzt(iArr2[i16], (List) unsafe.getObject(obj, j2), zzauhVar, r10);
                    i12 = i16;
                    entry2 = entry;
                    iArr = iArr2;
                    break;
                case 45:
                    zzatf.zzz(iArr2[i16], (List) unsafe.getObject(obj, j2), zzauhVar, r10);
                    i12 = i16;
                    entry2 = entry;
                    iArr = iArr2;
                    break;
                case 46:
                    zzatf.zzA(iArr2[i16], (List) unsafe.getObject(obj, j2), zzauhVar, r10);
                    i12 = i16;
                    entry2 = entry;
                    iArr = iArr2;
                    break;
                case 47:
                    zzatf.zzB(iArr2[i16], (List) unsafe.getObject(obj, j2), zzauhVar, r10);
                    i12 = i16;
                    entry2 = entry;
                    iArr = iArr2;
                    break;
                case 48:
                    zzatf.zzC(iArr2[i16], (List) unsafe.getObject(obj, j2), zzauhVar, r10);
                    i12 = i16;
                    entry2 = entry;
                    iArr = iArr2;
                    break;
                case 49:
                    int i27 = iArr2[i16];
                    List list4 = (List) unsafe.getObject(obj, j2);
                    zzate zzateVarZzv2 = zzv(i16);
                    int i28 = zzatf.zza;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i29 = 0; i29 < list4.size(); i29 += r10) {
                            ((zzaqu) zzauhVar).zzq(i27, list4.get(i29), zzateVarZzv2);
                        }
                    }
                    i12 = i16;
                    entry2 = entry;
                    iArr = iArr2;
                    break;
                case 50:
                    Object object = unsafe.getObject(obj, j2);
                    if (object != null) {
                        zzauhVar.zzv(i17, ((zzask) zzx(i16)).zzc(), (zzasl) object);
                    }
                    i12 = i16;
                    entry2 = entry;
                    iArr = iArr2;
                    break;
                case 51:
                    if (zzQ(obj, i17, i16)) {
                        zzauhVar.zzf(i17, ((Double) zzatz.zzf(obj, j2)).doubleValue());
                    }
                    i12 = i16;
                    entry2 = entry;
                    iArr = iArr2;
                    break;
                case 52:
                    if (zzQ(obj, i17, i16)) {
                        zzauhVar.zzo(i17, ((Float) zzatz.zzf(obj, j2)).floatValue());
                    }
                    i12 = i16;
                    entry2 = entry;
                    iArr = iArr2;
                    break;
                case 53:
                    if (zzQ(obj, i17, i16)) {
                        zzauhVar.zzt(i17, zzt(obj, j2));
                    }
                    i12 = i16;
                    entry2 = entry;
                    iArr = iArr2;
                    break;
                case 54:
                    if (zzQ(obj, i17, i16)) {
                        zzauhVar.zzL(i17, zzt(obj, j2));
                    }
                    i12 = i16;
                    entry2 = entry;
                    iArr = iArr2;
                    break;
                case 55:
                    if (zzQ(obj, i17, i16)) {
                        zzauhVar.zzr(i17, zzn(obj, j2));
                    }
                    i12 = i16;
                    entry2 = entry;
                    iArr = iArr2;
                    break;
                case 56:
                    if (zzQ(obj, i17, i16)) {
                        zzauhVar.zzm(i17, zzt(obj, j2));
                    }
                    i12 = i16;
                    entry2 = entry;
                    iArr = iArr2;
                    break;
                case 57:
                    if (zzQ(obj, i17, i16)) {
                        zzauhVar.zzk(i17, zzn(obj, j2));
                    }
                    i12 = i16;
                    entry2 = entry;
                    iArr = iArr2;
                    break;
                case 58:
                    if (zzQ(obj, i17, i16)) {
                        zzauhVar.zzb(i17, ((Boolean) zzatz.zzf(obj, j2)).booleanValue());
                    }
                    i12 = i16;
                    entry2 = entry;
                    iArr = iArr2;
                    break;
                case 59:
                    if (zzQ(obj, i17, i16)) {
                        zzT(i17, unsafe.getObject(obj, j2), zzauhVar);
                    }
                    i12 = i16;
                    entry2 = entry;
                    iArr = iArr2;
                    break;
                case 60:
                    if (zzQ(obj, i17, i16)) {
                        zzauhVar.zzw(i17, unsafe.getObject(obj, j2), zzv(i16));
                    }
                    i12 = i16;
                    entry2 = entry;
                    iArr = iArr2;
                    break;
                case 61:
                    if (zzQ(obj, i17, i16)) {
                        zzauhVar.zzd(i17, (zzaqj) unsafe.getObject(obj, j2));
                    }
                    i12 = i16;
                    entry2 = entry;
                    iArr = iArr2;
                    break;
                case 62:
                    if (zzQ(obj, i17, i16)) {
                        zzauhVar.zzJ(i17, zzn(obj, j2));
                    }
                    i12 = i16;
                    entry2 = entry;
                    iArr = iArr2;
                    break;
                case 63:
                    if (zzQ(obj, i17, i16)) {
                        zzauhVar.zzi(i17, zzn(obj, j2));
                    }
                    i12 = i16;
                    entry2 = entry;
                    iArr = iArr2;
                    break;
                case 64:
                    if (zzQ(obj, i17, i16)) {
                        zzauhVar.zzy(i17, zzn(obj, j2));
                    }
                    i12 = i16;
                    entry2 = entry;
                    iArr = iArr2;
                    break;
                case 65:
                    if (zzQ(obj, i17, i16)) {
                        zzauhVar.zzA(i17, zzt(obj, j2));
                    }
                    i12 = i16;
                    entry2 = entry;
                    iArr = iArr2;
                    break;
                case 66:
                    if (zzQ(obj, i17, i16)) {
                        zzauhVar.zzC(i17, zzn(obj, j2));
                    }
                    i12 = i16;
                    entry2 = entry;
                    iArr = iArr2;
                    break;
                case 67:
                    if (zzQ(obj, i17, i16)) {
                        zzauhVar.zzE(i17, zzt(obj, j2));
                    }
                    i12 = i16;
                    entry2 = entry;
                    iArr = iArr2;
                    break;
                case 68:
                    if (zzQ(obj, i17, i16)) {
                        zzauhVar.zzq(i17, unsafe.getObject(obj, j2), zzv(i16));
                    }
                    i12 = i16;
                    entry2 = entry;
                    iArr = iArr2;
                    break;
                default:
                    i12 = i16;
                    entry2 = entry;
                    iArr = iArr2;
                    break;
            }
            i16 = i12 + 3;
            i14 = i9;
            i15 = i10;
            entry = entry2;
            iArr2 = iArr;
            r10 = 1;
            i13 = 1048575;
        }
        Map.Entry entry3 = entry;
        if (entry3 != null) {
            throw null;
        }
        ((zzarm) obj).zzc.zzl(zzauhVar);
    }

    @Override // com.google.android.gms.internal.amapi.zzate
    public final boolean zzk(Object obj, Object obj2) {
        boolean zZzF;
        for (int i9 = 0; i9 < this.zzc.length; i9 += 3) {
            int iZzs = zzs(i9);
            int iZzr = zzr(iZzs);
            if (iZzr <= 50 || iZzr >= 69) {
                long j2 = iZzs & 1048575;
                switch (iZzr) {
                    case 0:
                        if (!zzJ(obj, obj2, i9) || Double.doubleToLongBits(zzatz.zza(obj, j2)) != Double.doubleToLongBits(zzatz.zza(obj2, j2))) {
                            return false;
                        }
                        continue;
                        break;
                    case 1:
                        if (!zzJ(obj, obj2, i9) || Float.floatToIntBits(zzatz.zzb(obj, j2)) != Float.floatToIntBits(zzatz.zzb(obj2, j2))) {
                            return false;
                        }
                        continue;
                        break;
                    case 2:
                        if (!zzJ(obj, obj2, i9) || zzatz.zzd(obj, j2) != zzatz.zzd(obj2, j2)) {
                            return false;
                        }
                        continue;
                        break;
                    case 3:
                        if (!zzJ(obj, obj2, i9) || zzatz.zzd(obj, j2) != zzatz.zzd(obj2, j2)) {
                            return false;
                        }
                        continue;
                        break;
                    case 4:
                        if (!zzJ(obj, obj2, i9) || zzatz.zzc(obj, j2) != zzatz.zzc(obj2, j2)) {
                            return false;
                        }
                        continue;
                        break;
                    case 5:
                        if (!zzJ(obj, obj2, i9) || zzatz.zzd(obj, j2) != zzatz.zzd(obj2, j2)) {
                            return false;
                        }
                        continue;
                        break;
                    case 6:
                        if (!zzJ(obj, obj2, i9) || zzatz.zzc(obj, j2) != zzatz.zzc(obj2, j2)) {
                            return false;
                        }
                        continue;
                        break;
                    case 7:
                        if (!zzJ(obj, obj2, i9) || zzatz.zzw(obj, j2) != zzatz.zzw(obj2, j2)) {
                            return false;
                        }
                        continue;
                        break;
                    case 8:
                        if (!zzJ(obj, obj2, i9) || !zzatf.zzF(zzatz.zzf(obj, j2), zzatz.zzf(obj2, j2))) {
                            return false;
                        }
                        continue;
                        break;
                    case 9:
                        if (!zzJ(obj, obj2, i9) || !zzatf.zzF(zzatz.zzf(obj, j2), zzatz.zzf(obj2, j2))) {
                            return false;
                        }
                        continue;
                        break;
                    case 10:
                        if (!zzJ(obj, obj2, i9) || !zzatf.zzF(zzatz.zzf(obj, j2), zzatz.zzf(obj2, j2))) {
                            return false;
                        }
                        continue;
                        break;
                    case 11:
                        if (!zzJ(obj, obj2, i9) || zzatz.zzc(obj, j2) != zzatz.zzc(obj2, j2)) {
                            return false;
                        }
                        continue;
                        break;
                    case 12:
                        if (!zzJ(obj, obj2, i9) || zzatz.zzc(obj, j2) != zzatz.zzc(obj2, j2)) {
                            return false;
                        }
                        continue;
                        break;
                    case 13:
                        if (!zzJ(obj, obj2, i9) || zzatz.zzc(obj, j2) != zzatz.zzc(obj2, j2)) {
                            return false;
                        }
                        continue;
                        break;
                    case 14:
                        if (!zzJ(obj, obj2, i9) || zzatz.zzd(obj, j2) != zzatz.zzd(obj2, j2)) {
                            return false;
                        }
                        continue;
                        break;
                    case 15:
                        if (!zzJ(obj, obj2, i9) || zzatz.zzc(obj, j2) != zzatz.zzc(obj2, j2)) {
                            return false;
                        }
                        continue;
                        break;
                    case 16:
                        if (!zzJ(obj, obj2, i9) || zzatz.zzd(obj, j2) != zzatz.zzd(obj2, j2)) {
                            return false;
                        }
                        continue;
                        break;
                    case 17:
                        if (!zzJ(obj, obj2, i9) || !zzatf.zzF(zzatz.zzf(obj, j2), zzatz.zzf(obj2, j2))) {
                            return false;
                        }
                        continue;
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                    case 32:
                    case 33:
                    case 34:
                    case 35:
                    case 36:
                    case 37:
                    case 38:
                    case 39:
                    case 40:
                    case 41:
                    case 42:
                    case 43:
                    case 44:
                    case 45:
                    case 46:
                    case 47:
                    case 48:
                    case 49:
                        zZzF = zzatf.zzF(zzatz.zzf(obj, j2), zzatz.zzf(obj2, j2));
                        break;
                    case 50:
                        zZzF = zzatf.zzF(zzatz.zzf(obj, j2), zzatz.zzf(obj2, j2));
                        break;
                    case 51:
                    case 52:
                    case 53:
                    case 54:
                    case 55:
                    case 56:
                    case 57:
                    case 58:
                    case 59:
                    case 60:
                    case 61:
                    case 62:
                    case 63:
                    case 64:
                    case 65:
                    case 66:
                    case 67:
                    case 68:
                        if (!zzP(obj, obj2, i9) || !zzatf.zzF(zzatz.zzf(obj, j2), zzatz.zzf(obj2, j2))) {
                            return false;
                        }
                        continue;
                        break;
                    default:
                        continue;
                }
                if (!zZzF) {
                    return false;
                }
            }
        }
        int i10 = this.zzl;
        while (true) {
            int[] iArr = this.zzj;
            if (i10 >= iArr.length) {
                if (!((zzarm) obj).zzc.equals(((zzarm) obj2).zzc)) {
                    return false;
                }
                if (this.zzh) {
                    return ((zzarj) obj).zzb.equals(((zzarj) obj2).zzb);
                }
                return true;
            }
            int i11 = iArr[i10];
            if (!zzP(obj, obj2, i11)) {
                return false;
            }
            if (!zzQ(obj, 0, i11)) {
                long jZzs = zzs(i11) & 1048575;
                if (!zzatf.zzF(zzatz.zzf(obj, jZzs), zzatz.zzf(obj2, jZzs))) {
                    return false;
                }
            }
            i10++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:51:0x00da  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f0 A[LOOP:2: B:52:0x00df->B:57:0x00f0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:74:0x00ef A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x010d A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.amapi.zzate
    public final boolean zzl(Object obj) {
        int i9;
        int i10;
        List list;
        zzate zzateVarZzv;
        int i11;
        int i12 = 0;
        int i13 = 0;
        int i14 = 1048575;
        while (i13 < this.zzk) {
            int i15 = this.zzj[i13];
            int iZzs = zzs(i15);
            int[] iArr = this.zzc;
            int i16 = iArr[i15 + 2];
            int i17 = i16 & 1048575;
            int i18 = 1 << (i16 >>> 20);
            if (i17 != i14) {
                if (i17 != 1048575) {
                    i12 = zzb.getInt(obj, i17);
                }
                i10 = i12;
                i9 = i17;
            } else {
                i9 = i14;
                i10 = i12;
            }
            if ((268435456 & iZzs) != 0 && !zzM(obj, i15, i9, i10, i18)) {
                return false;
            }
            int iZzr = zzr(iZzs);
            if (iZzr == 9 || iZzr == 17) {
                if (zzM(obj, i15, i9, i10, i18) && !zzN(obj, iZzs, zzv(i15))) {
                    return false;
                }
            } else if (iZzr == 27) {
                list = (List) zzatz.zzf(obj, iZzs & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    zzateVarZzv = zzv(i15);
                    for (i11 = 0; i11 < list.size(); i11++) {
                        if (!zzateVarZzv.zzl(list.get(i11))) {
                            return false;
                        }
                    }
                }
            } else if (iZzr == 60 || iZzr == 68) {
                if (zzQ(obj, iArr[i15], i15) && !zzN(obj, iZzs, zzv(i15))) {
                    return false;
                }
            } else if (iZzr == 49) {
                list = (List) zzatz.zzf(obj, iZzs & 1048575);
                if (list.isEmpty()) {
                    zzateVarZzv = zzv(i15);
                    while (i11 < list.size()) {
                        if (!zzateVarZzv.zzl(list.get(i11))) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            } else if (iZzr != 50) {
                continue;
            } else {
                zzasl zzaslVar = (zzasl) zzatz.zzf(obj, iZzs & 1048575);
                if (!zzaslVar.isEmpty() && ((zzask) zzx(i15)).zzc().zzc.zzb() == zzaug.MESSAGE) {
                    zzate zzateVarZzb = null;
                    for (Object obj2 : zzaslVar.values()) {
                        if (zzateVarZzb == null) {
                            zzateVarZzb = zzata.zza().zzb(obj2.getClass());
                        }
                        if (!zzateVarZzb.zzl(obj2)) {
                            return false;
                        }
                    }
                }
            }
            i13++;
            i14 = i9;
            i12 = i10;
        }
        return !this.zzh || ((zzarj) obj).zzb.zzj();
    }
}
