package f5;

import com.google.android.managementapi.commands.model.Command$StatusCase$Kind;

/* JADX INFO: loaded from: classes.dex */
public final class o extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o f8836a = new o();

    @Override // f5.p
    public final Command$StatusCase$Kind b() {
        return Command$StatusCase$Kind.NONE;
    }

    public final boolean equals(Object obj) {
        return obj == this;
    }

    public final int hashCode() {
        return System.identityHashCode(this);
    }

    public final String toString() {
        return "StatusCase{none}";
    }
}
