package kotlin.reflect;

import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"kotlin/reflect/KParameter$Kind", "", "Lkotlin/reflect/KParameter$Kind;", "INSTANCE", "EXTENSION_RECEIVER", "VALUE", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class KParameter$Kind {
    public static final KParameter$Kind EXTENSION_RECEIVER;
    public static final KParameter$Kind INSTANCE;
    public static final KParameter$Kind VALUE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ KParameter$Kind[] f10935a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ kotlin.enums.a f10936b;

    static {
        KParameter$Kind kParameter$Kind = new KParameter$Kind("INSTANCE", 0);
        INSTANCE = kParameter$Kind;
        KParameter$Kind kParameter$Kind2 = new KParameter$Kind("EXTENSION_RECEIVER", 1);
        EXTENSION_RECEIVER = kParameter$Kind2;
        KParameter$Kind kParameter$Kind3 = new KParameter$Kind("VALUE", 2);
        VALUE = kParameter$Kind3;
        KParameter$Kind[] kParameter$KindArr = {kParameter$Kind, kParameter$Kind2, kParameter$Kind3};
        f10935a = kParameter$KindArr;
        f10936b = kotlin.enums.b.a(kParameter$KindArr);
    }

    public static kotlin.enums.a getEntries() {
        return f10936b;
    }

    public static KParameter$Kind valueOf(String str) {
        return (KParameter$Kind) Enum.valueOf(KParameter$Kind.class, str);
    }

    public static KParameter$Kind[] values() {
        return (KParameter$Kind[]) f10935a.clone();
    }
}
