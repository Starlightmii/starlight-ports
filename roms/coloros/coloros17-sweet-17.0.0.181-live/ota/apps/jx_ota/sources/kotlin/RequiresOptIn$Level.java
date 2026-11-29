package kotlin;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"kotlin/RequiresOptIn$Level", "", "Lkotlin/RequiresOptIn$Level;", "WARNING", "ERROR", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class RequiresOptIn$Level {
    public static final RequiresOptIn$Level ERROR;
    public static final RequiresOptIn$Level WARNING;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ RequiresOptIn$Level[] f10846a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ kotlin.enums.a f10847b;

    static {
        RequiresOptIn$Level requiresOptIn$Level = new RequiresOptIn$Level("WARNING", 0);
        WARNING = requiresOptIn$Level;
        RequiresOptIn$Level requiresOptIn$Level2 = new RequiresOptIn$Level("ERROR", 1);
        ERROR = requiresOptIn$Level2;
        RequiresOptIn$Level[] requiresOptIn$LevelArr = {requiresOptIn$Level, requiresOptIn$Level2};
        f10846a = requiresOptIn$LevelArr;
        f10847b = kotlin.enums.b.a(requiresOptIn$LevelArr);
    }

    public static kotlin.enums.a getEntries() {
        return f10847b;
    }

    public static RequiresOptIn$Level valueOf(String str) {
        return (RequiresOptIn$Level) Enum.valueOf(RequiresOptIn$Level.class, str);
    }

    public static RequiresOptIn$Level[] values() {
        return (RequiresOptIn$Level[]) f10846a.clone();
    }
}
