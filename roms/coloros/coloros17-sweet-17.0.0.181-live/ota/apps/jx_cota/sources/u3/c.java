package u3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f9572a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f9573b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c f9574c;
    public static final c d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ c[] f9575e;

    static {
        c cVar = new c("TYPE_NO_EFFECT", 0);
        f9572a = cVar;
        c cVar2 = new c("TYPE_FRAMEWORK_TOP_BAR", 1);
        f9573b = cVar2;
        c cVar3 = new c("TYPE_FRAMEWORK_BOTTOM_BAR", 2);
        c cVar4 = new c("TYPE_CONTENT_SECONDARY_BUTTON", 3);
        f9574c = cVar4;
        c cVar5 = new c("TYPE_CONTENT_TRANSPARENT_BUTTON", 4);
        d = cVar5;
        f9575e = new c[]{cVar, cVar2, cVar3, cVar4, cVar5, new c("TYPE_CONTENT_SEGMENT_BUTTON", 5), new c("TYPE_CONTENT_CHIP_TAB", 6)};
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f9575e.clone();
    }
}
