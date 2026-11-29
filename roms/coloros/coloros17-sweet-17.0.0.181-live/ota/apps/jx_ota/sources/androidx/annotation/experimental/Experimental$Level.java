package androidx.annotation.experimental;

import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"androidx/annotation/experimental/Experimental$Level", "", "Landroidx/annotation/experimental/Experimental$Level;", "WARNING", "ERROR", "annotation-experimental_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class Experimental$Level {
    public static final Experimental$Level ERROR;
    public static final Experimental$Level WARNING;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ Experimental$Level[] f370a;

    static {
        Experimental$Level experimental$Level = new Experimental$Level("WARNING", 0);
        WARNING = experimental$Level;
        Experimental$Level experimental$Level2 = new Experimental$Level("ERROR", 1);
        ERROR = experimental$Level2;
        f370a = new Experimental$Level[]{experimental$Level, experimental$Level2};
    }

    public static Experimental$Level valueOf(String str) {
        return (Experimental$Level) Enum.valueOf(Experimental$Level.class, str);
    }

    public static Experimental$Level[] values() {
        return (Experimental$Level[]) f370a.clone();
    }
}
