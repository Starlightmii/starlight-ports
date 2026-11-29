package androidx.recyclerview.widget;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class ConcatAdapter$Config$StableIdMode {
    public static final ConcatAdapter$Config$StableIdMode ISOLATED_STABLE_IDS;
    public static final ConcatAdapter$Config$StableIdMode NO_STABLE_IDS;
    public static final ConcatAdapter$Config$StableIdMode SHARED_STABLE_IDS;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ ConcatAdapter$Config$StableIdMode[] f1988a;

    static {
        ConcatAdapter$Config$StableIdMode concatAdapter$Config$StableIdMode = new ConcatAdapter$Config$StableIdMode("NO_STABLE_IDS", 0);
        NO_STABLE_IDS = concatAdapter$Config$StableIdMode;
        ConcatAdapter$Config$StableIdMode concatAdapter$Config$StableIdMode2 = new ConcatAdapter$Config$StableIdMode("ISOLATED_STABLE_IDS", 1);
        ISOLATED_STABLE_IDS = concatAdapter$Config$StableIdMode2;
        ConcatAdapter$Config$StableIdMode concatAdapter$Config$StableIdMode3 = new ConcatAdapter$Config$StableIdMode("SHARED_STABLE_IDS", 2);
        SHARED_STABLE_IDS = concatAdapter$Config$StableIdMode3;
        f1988a = new ConcatAdapter$Config$StableIdMode[]{concatAdapter$Config$StableIdMode, concatAdapter$Config$StableIdMode2, concatAdapter$Config$StableIdMode3};
    }

    public static ConcatAdapter$Config$StableIdMode valueOf(String str) {
        return (ConcatAdapter$Config$StableIdMode) Enum.valueOf(ConcatAdapter$Config$StableIdMode.class, str);
    }

    public static ConcatAdapter$Config$StableIdMode[] values() {
        return (ConcatAdapter$Config$StableIdMode[]) f1988a.clone();
    }
}
