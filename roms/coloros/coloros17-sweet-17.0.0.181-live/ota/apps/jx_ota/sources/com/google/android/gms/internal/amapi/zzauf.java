package com.google.android.gms.internal.amapi;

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
public final class zzauf {
    public static final zzauf zza;
    public static final zzauf zzb;
    public static final zzauf zzc;
    public static final zzauf zzd;
    public static final zzauf zze;
    public static final zzauf zzf;
    public static final zzauf zzg;
    public static final zzauf zzh;
    public static final zzauf zzi;
    public static final zzauf zzj;
    public static final zzauf zzk;
    public static final zzauf zzl;
    public static final zzauf zzm;
    public static final zzauf zzn;
    public static final zzauf zzo;
    public static final zzauf zzp;
    public static final zzauf zzq;
    public static final zzauf zzr;
    private static final /* synthetic */ zzauf[] zzs;
    private final zzaug zzt;
    private final int zzu;

    static {
        zzauf zzaufVar = new zzauf("DOUBLE", 0, zzaug.DOUBLE, 1);
        zza = zzaufVar;
        zzauf zzaufVar2 = new zzauf("FLOAT", 1, zzaug.FLOAT, 5);
        zzb = zzaufVar2;
        zzaug zzaugVar = zzaug.LONG;
        zzauf zzaufVar3 = new zzauf("INT64", 2, zzaugVar, 0);
        zzc = zzaufVar3;
        zzauf zzaufVar4 = new zzauf("UINT64", 3, zzaugVar, 0);
        zzd = zzaufVar4;
        zzaug zzaugVar2 = zzaug.INT;
        zzauf zzaufVar5 = new zzauf("INT32", 4, zzaugVar2, 0);
        zze = zzaufVar5;
        zzauf zzaufVar6 = new zzauf("FIXED64", 5, zzaugVar, 1);
        zzf = zzaufVar6;
        zzauf zzaufVar7 = new zzauf("FIXED32", 6, zzaugVar2, 5);
        zzg = zzaufVar7;
        zzauf zzaufVar8 = new zzauf("BOOL", 7, zzaug.BOOLEAN, 0);
        zzh = zzaufVar8;
        zzauf zzaufVar9 = new zzauf("STRING", 8, zzaug.STRING, 2);
        zzi = zzaufVar9;
        zzaug zzaugVar3 = zzaug.MESSAGE;
        zzauf zzaufVar10 = new zzauf("GROUP", 9, zzaugVar3, 3);
        zzj = zzaufVar10;
        zzauf zzaufVar11 = new zzauf("MESSAGE", 10, zzaugVar3, 2);
        zzk = zzaufVar11;
        zzauf zzaufVar12 = new zzauf("BYTES", 11, zzaug.BYTE_STRING, 2);
        zzl = zzaufVar12;
        zzauf zzaufVar13 = new zzauf("UINT32", 12, zzaugVar2, 0);
        zzm = zzaufVar13;
        zzauf zzaufVar14 = new zzauf("ENUM", 13, zzaug.ENUM, 0);
        zzn = zzaufVar14;
        zzauf zzaufVar15 = new zzauf("SFIXED32", 14, zzaugVar2, 5);
        zzo = zzaufVar15;
        zzauf zzaufVar16 = new zzauf("SFIXED64", 15, zzaugVar, 1);
        zzp = zzaufVar16;
        zzauf zzaufVar17 = new zzauf("SINT32", 16, zzaugVar2, 0);
        zzq = zzaufVar17;
        zzauf zzaufVar18 = new zzauf("SINT64", 17, zzaugVar, 0);
        zzr = zzaufVar18;
        zzs = new zzauf[]{zzaufVar, zzaufVar2, zzaufVar3, zzaufVar4, zzaufVar5, zzaufVar6, zzaufVar7, zzaufVar8, zzaufVar9, zzaufVar10, zzaufVar11, zzaufVar12, zzaufVar13, zzaufVar14, zzaufVar15, zzaufVar16, zzaufVar17, zzaufVar18};
    }

    private zzauf(String str, int i9, zzaug zzaugVar, int i10) {
        super(str, i9);
        this.zzt = zzaugVar;
        this.zzu = i10;
    }

    public static zzauf[] values() {
        return (zzauf[]) zzs.clone();
    }

    public final int zza() {
        return this.zzu;
    }

    public final zzaug zzb() {
        return this.zzt;
    }
}
