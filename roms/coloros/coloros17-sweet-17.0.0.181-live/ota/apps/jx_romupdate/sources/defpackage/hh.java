package defpackage;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class hh {
    public final ih a;

    public hh(@NonNull ih ihVar) {
        this.a = ihVar;
    }

    @NonNull
    public ih a() {
        return this.a;
    }

    @NonNull
    public ih b() {
        return this.a;
    }

    @NonNull
    public ih c() {
        return this.a;
    }

    @Nullable
    public c6 d() {
        return null;
    }

    @NonNull
    public j8 e() {
        return j8.e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hh)) {
            return false;
        }
        hh hhVar = (hh) obj;
        return i() == hhVar.i() && h() == hhVar.h() && Objects.equals(f(), hhVar.f()) && Objects.equals(e(), hhVar.e()) && Objects.equals(d(), hhVar.d());
    }

    @NonNull
    public j8 f() {
        return j8.e;
    }

    @NonNull
    public ih g(int i, int i2, int i3, int i4) {
        return ih.b;
    }

    public boolean h() {
        return false;
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(i()), Boolean.valueOf(h()), f(), e(), d());
    }

    public boolean i() {
        return false;
    }
}
