package z2;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o3.f f10991a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f10992b;

    public p(o3.f fVar, Executor executor) {
        this.f10991a = fVar;
        this.f10992b = executor;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof p) {
            return this.f10991a.equals(((p) obj).f10991a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f10991a.hashCode();
    }
}
