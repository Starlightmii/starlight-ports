package g5;

import com.google.android.managementapi.common.model.Role$RoleType;

/* JADX INFO: loaded from: classes.dex */
public final class g extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Role$RoleType f9151a;

    public g(Role$RoleType role$RoleType) {
        this.f9151a = role$RoleType;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        return this.f9151a.equals(((g) ((a) obj)).f9151a);
    }

    public final int hashCode() {
        return this.f9151a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return dc.a.u("Role{roleType=", this.f9151a.toString(), "}");
    }
}
