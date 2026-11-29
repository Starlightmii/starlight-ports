package qg;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f12678a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f12678a == ((a) obj).f12678a;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.f12678a));
    }

    public final String toString() {
        return Long.toString(this.f12678a);
    }
}
