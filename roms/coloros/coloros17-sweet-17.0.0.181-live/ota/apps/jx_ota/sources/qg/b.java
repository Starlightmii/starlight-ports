package qg;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f12679a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f12680b;
    public final a c;

    public b() {
        a aVar = new a();
        a aVar2 = new a();
        a aVar3 = new a();
        this.f12679a = aVar;
        this.f12680b = aVar2;
        this.c = aVar3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Objects.equals(this.f12679a, bVar.f12679a) && Objects.equals(this.f12680b, bVar.f12680b) && Objects.equals(this.c, bVar.c);
    }

    public final int hashCode() {
        return Objects.hash(this.f12679a, this.f12680b, this.c);
    }

    public final String toString() {
        return String.format("%,d files, %,d directories, %,d bytes", Long.valueOf(this.c.f12678a), Long.valueOf(this.f12680b.f12678a), Long.valueOf(this.f12679a.f12678a));
    }
}
