package com.google.android.gms.internal.amapi;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'zzd' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
public final class zzalk {
    public static final zzalk zza;
    public static final zzalk zzb;
    public static final zzalk zzc;
    public static final zzalk zzd;
    public static final zzalk zze;
    public static final zzalk zzf;
    public static final zzalk zzg;
    public static final zzalk zzh;
    public static final zzalk zzi;
    public static final zzalk zzj;
    private static final zzalk[] zzk;
    private static final /* synthetic */ zzalk[] zzl;
    private final char zzm;
    private final zzalm zzn;
    private final int zzo;
    private final String zzp;

    static {
        zzalk zzalkVar = new zzalk("STRING", 0, 's', zzalm.GENERAL, "-#", true);
        zza = zzalkVar;
        zzalk zzalkVar2 = new zzalk("BOOLEAN", 1, 'b', zzalm.BOOLEAN, "-", true);
        zzb = zzalkVar2;
        zzalk zzalkVar3 = new zzalk("CHAR", 2, 'c', zzalm.CHARACTER, "-", true);
        zzc = zzalkVar3;
        zzalm zzalmVar = zzalm.INTEGRAL;
        zzalk zzalkVar4 = new zzalk("DECIMAL", 3, 'd', zzalmVar, "-0+ ,(", false);
        zzd = zzalkVar4;
        zzalk zzalkVar5 = new zzalk("OCTAL", 4, 'o', zzalmVar, "-#0(", false);
        zze = zzalkVar5;
        zzalk zzalkVar6 = new zzalk("HEX", 5, 'x', zzalmVar, "-#0(", true);
        zzf = zzalkVar6;
        zzalm zzalmVar2 = zzalm.FLOAT;
        zzalk zzalkVar7 = new zzalk("FLOAT", 6, 'f', zzalmVar2, "-#0+ ,(", false);
        zzg = zzalkVar7;
        zzalk zzalkVar8 = new zzalk("EXPONENT", 7, 'e', zzalmVar2, "-#0+ (", true);
        zzh = zzalkVar8;
        zzalk zzalkVar9 = new zzalk("GENERAL", 8, 'g', zzalmVar2, "-0+ ,(", true);
        zzi = zzalkVar9;
        zzalk zzalkVar10 = new zzalk("EXPONENT_HEX", 9, 'a', zzalmVar2, "-#0+ ", true);
        zzj = zzalkVar10;
        zzl = new zzalk[]{zzalkVar, zzalkVar2, zzalkVar3, zzalkVar4, zzalkVar5, zzalkVar6, zzalkVar7, zzalkVar8, zzalkVar9, zzalkVar10};
        zzk = new zzalk[26];
        for (zzalk zzalkVar11 : values()) {
            zzk[zzf(zzalkVar11.zzm)] = zzalkVar11;
        }
    }

    private zzalk(String str, int i9, char c, zzalm zzalmVar, String str2, boolean z10) {
        super(str, i9);
        this.zzm = c;
        this.zzn = zzalmVar;
        this.zzo = zzall.zzd(str2, z10);
        this.zzp = "%" + c;
    }

    public static zzalk[] values() {
        return (zzalk[]) zzl.clone();
    }

    public static zzalk zzc(char c) {
        zzalk zzalkVar = zzk[zzf(c)];
        if ((c & ' ') != 0) {
            return zzalkVar;
        }
        if (zzalkVar == null || (zzalkVar.zzo & 128) == 0) {
            return null;
        }
        return zzalkVar;
    }

    private static int zzf(char c) {
        return (c | ' ') - 97;
    }

    public final char zza() {
        return this.zzm;
    }

    public final int zzb() {
        return this.zzo;
    }

    public final zzalm zzd() {
        return this.zzn;
    }

    public final String zze() {
        return this.zzp;
    }
}
