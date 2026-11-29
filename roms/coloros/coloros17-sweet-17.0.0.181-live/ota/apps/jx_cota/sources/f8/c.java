package f8;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f5728a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f5729b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c f5730c;
    public static final c d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ c[] f5731e;

    static {
        c cVar = new c("CARRIER", 0);
        f5728a = cVar;
        c cVar2 = new c("PAC", 1);
        f5729b = cVar2;
        c cVar3 = new c("COMPANY", 2);
        f5730c = cVar3;
        c cVar4 = new c("LowerBattery", 3);
        d = cVar4;
        f5731e = new c[]{cVar, cVar2, cVar3, cVar4};
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f5731e.clone();
    }
}
