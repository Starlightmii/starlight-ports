package defpackage;

import java.lang.reflect.Type;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class pf {
    public final Class a;
    public final Type b;
    public final int c;

    public pf(Type type) {
        Objects.requireNonNull(type);
        Type typeA = g8.a(type);
        this.b = typeA;
        this.a = g8.y(typeA);
        this.c = typeA.hashCode();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof pf) {
            return g8.f(this.b, ((pf) obj).b);
        }
        return false;
    }

    public final int hashCode() {
        return this.c;
    }

    public final String toString() {
        return g8.K(this.b);
    }
}
