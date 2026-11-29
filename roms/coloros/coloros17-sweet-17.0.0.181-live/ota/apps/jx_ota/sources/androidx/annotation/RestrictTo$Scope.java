package androidx.annotation;

import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"androidx/annotation/RestrictTo$Scope", "", "Landroidx/annotation/RestrictTo$Scope;", "LIBRARY", "LIBRARY_GROUP", "LIBRARY_GROUP_PREFIX", "GROUP_ID", "TESTS", "SUBCLASSES", "annotation"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class RestrictTo$Scope {
    public static final RestrictTo$Scope GROUP_ID;
    public static final RestrictTo$Scope LIBRARY;
    public static final RestrictTo$Scope LIBRARY_GROUP;
    public static final RestrictTo$Scope LIBRARY_GROUP_PREFIX;
    public static final RestrictTo$Scope SUBCLASSES;
    public static final RestrictTo$Scope TESTS;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ RestrictTo$Scope[] f369a;

    static {
        RestrictTo$Scope restrictTo$Scope = new RestrictTo$Scope("LIBRARY", 0);
        LIBRARY = restrictTo$Scope;
        RestrictTo$Scope restrictTo$Scope2 = new RestrictTo$Scope("LIBRARY_GROUP", 1);
        LIBRARY_GROUP = restrictTo$Scope2;
        RestrictTo$Scope restrictTo$Scope3 = new RestrictTo$Scope("LIBRARY_GROUP_PREFIX", 2);
        LIBRARY_GROUP_PREFIX = restrictTo$Scope3;
        RestrictTo$Scope restrictTo$Scope4 = new RestrictTo$Scope("GROUP_ID", 3);
        GROUP_ID = restrictTo$Scope4;
        RestrictTo$Scope restrictTo$Scope5 = new RestrictTo$Scope("TESTS", 4);
        TESTS = restrictTo$Scope5;
        RestrictTo$Scope restrictTo$Scope6 = new RestrictTo$Scope("SUBCLASSES", 5);
        SUBCLASSES = restrictTo$Scope6;
        f369a = new RestrictTo$Scope[]{restrictTo$Scope, restrictTo$Scope2, restrictTo$Scope3, restrictTo$Scope4, restrictTo$Scope5, restrictTo$Scope6};
    }

    public static RestrictTo$Scope valueOf(String str) {
        return (RestrictTo$Scope) Enum.valueOf(RestrictTo$Scope.class, str);
    }

    public static RestrictTo$Scope[] values() {
        return (RestrictTo$Scope[]) f369a.clone();
    }
}
