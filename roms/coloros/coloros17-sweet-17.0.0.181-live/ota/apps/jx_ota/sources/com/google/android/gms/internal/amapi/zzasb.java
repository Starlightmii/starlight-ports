package com.google.android.gms.internal.amapi;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'zzb' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
public final class zzasb {
    public static final zzasb zza;
    public static final zzasb zzb;
    public static final zzasb zzc;
    public static final zzasb zzd;
    public static final zzasb zze;
    public static final zzasb zzf;
    public static final zzasb zzg;
    public static final zzasb zzh;
    public static final zzasb zzi;
    public static final zzasb zzj;
    private static final /* synthetic */ zzasb[] zzk;
    private final Class zzl;

    static {
        zzasb zzasbVar = new zzasb("VOID", 0, Void.class, Void.class, null);
        zza = zzasbVar;
        Class cls = Integer.TYPE;
        zzasb zzasbVar2 = new zzasb("INT", 1, cls, Integer.class, 0);
        zzb = zzasbVar2;
        zzasb zzasbVar3 = new zzasb("LONG", 2, Long.TYPE, Long.class, 0L);
        zzc = zzasbVar3;
        zzasb zzasbVar4 = new zzasb("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        zzd = zzasbVar4;
        zzasb zzasbVar5 = new zzasb("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        zze = zzasbVar5;
        zzasb zzasbVar6 = new zzasb("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        zzf = zzasbVar6;
        zzasb zzasbVar7 = new zzasb("STRING", 6, String.class, String.class, "");
        zzg = zzasbVar7;
        zzasb zzasbVar8 = new zzasb("BYTE_STRING", 7, zzaqj.class, zzaqj.class, zzaqj.zza);
        zzh = zzasbVar8;
        zzasb zzasbVar9 = new zzasb("ENUM", 8, cls, Integer.class, null);
        zzi = zzasbVar9;
        zzasb zzasbVar10 = new zzasb("MESSAGE", 9, Object.class, Object.class, null);
        zzj = zzasbVar10;
        zzk = new zzasb[]{zzasbVar, zzasbVar2, zzasbVar3, zzasbVar4, zzasbVar5, zzasbVar6, zzasbVar7, zzasbVar8, zzasbVar9, zzasbVar10};
    }

    private zzasb(String str, int i9, Class cls, Class cls2, Object obj) {
        super(str, i9);
        this.zzl = cls2;
    }

    public static zzasb[] values() {
        return (zzasb[]) zzk.clone();
    }

    public final Class zza() {
        return this.zzl;
    }
}
