package com.google.android.gms.internal.auth;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'zzc' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
public final class zzhn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ zzhn[] f5234a;
    public static final zzhn zza;
    public static final zzhn zzb;
    public static final zzhn zzc;
    public static final zzhn zzd;
    public static final zzhn zze;
    public static final zzhn zzf;
    public static final zzhn zzg;
    public static final zzhn zzh;
    public static final zzhn zzi;
    public static final zzhn zzj;
    public static final zzhn zzk;
    public static final zzhn zzl;
    public static final zzhn zzm;
    public static final zzhn zzn;
    public static final zzhn zzo;
    public static final zzhn zzp;
    public static final zzhn zzq;
    public static final zzhn zzr;
    private final zzho zzt;

    static {
        zzhn zzhnVar = new zzhn("DOUBLE", 0, zzho.DOUBLE);
        zza = zzhnVar;
        zzhn zzhnVar2 = new zzhn("FLOAT", 1, zzho.FLOAT);
        zzb = zzhnVar2;
        zzho zzhoVar = zzho.LONG;
        zzhn zzhnVar3 = new zzhn("INT64", 2, zzhoVar);
        zzc = zzhnVar3;
        zzhn zzhnVar4 = new zzhn("UINT64", 3, zzhoVar);
        zzd = zzhnVar4;
        zzho zzhoVar2 = zzho.INT;
        zzhn zzhnVar5 = new zzhn("INT32", 4, zzhoVar2);
        zze = zzhnVar5;
        zzhn zzhnVar6 = new zzhn("FIXED64", 5, zzhoVar);
        zzf = zzhnVar6;
        zzhn zzhnVar7 = new zzhn("FIXED32", 6, zzhoVar2);
        zzg = zzhnVar7;
        zzhn zzhnVar8 = new zzhn("BOOL", 7, zzho.BOOLEAN);
        zzh = zzhnVar8;
        zzhn zzhnVar9 = new zzhn("STRING", 8, zzho.STRING);
        zzi = zzhnVar9;
        zzho zzhoVar3 = zzho.MESSAGE;
        zzhn zzhnVar10 = new zzhn("GROUP", 9, zzhoVar3);
        zzj = zzhnVar10;
        zzhn zzhnVar11 = new zzhn("MESSAGE", 10, zzhoVar3);
        zzk = zzhnVar11;
        zzhn zzhnVar12 = new zzhn("BYTES", 11, zzho.BYTE_STRING);
        zzl = zzhnVar12;
        zzhn zzhnVar13 = new zzhn("UINT32", 12, zzhoVar2);
        zzm = zzhnVar13;
        zzhn zzhnVar14 = new zzhn("ENUM", 13, zzho.ENUM);
        zzn = zzhnVar14;
        zzhn zzhnVar15 = new zzhn("SFIXED32", 14, zzhoVar2);
        zzo = zzhnVar15;
        zzhn zzhnVar16 = new zzhn("SFIXED64", 15, zzhoVar);
        zzp = zzhnVar16;
        zzhn zzhnVar17 = new zzhn("SINT32", 16, zzhoVar2);
        zzq = zzhnVar17;
        zzhn zzhnVar18 = new zzhn("SINT64", 17, zzhoVar);
        zzr = zzhnVar18;
        f5234a = new zzhn[]{zzhnVar, zzhnVar2, zzhnVar3, zzhnVar4, zzhnVar5, zzhnVar6, zzhnVar7, zzhnVar8, zzhnVar9, zzhnVar10, zzhnVar11, zzhnVar12, zzhnVar13, zzhnVar14, zzhnVar15, zzhnVar16, zzhnVar17, zzhnVar18};
    }

    public zzhn(String str, int i9, zzho zzhoVar) {
        super(str, i9);
        this.zzt = zzhoVar;
    }

    public static zzhn[] values() {
        return (zzhn[]) f5234a.clone();
    }

    public final zzho zza() {
        return this.zzt;
    }
}
