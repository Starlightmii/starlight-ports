package h5;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f6213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f6214b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ c[] f6215c;

    static {
        c cVar = new c("SHADOW_STYLE_0", 0);
        f6213a = cVar;
        c cVar2 = new c("SHADOW_STYLE_1", 1);
        c cVar3 = new c("SHADOW_STYLE_2", 2);
        f6214b = cVar3;
        f6215c = new c[]{cVar, cVar2, cVar3};
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f6215c.clone();
    }
}
