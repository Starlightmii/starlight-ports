package l5;

import com.google.android.managementapi.environment.model.Environment$AndroidDevicePolicyEnvironment$State;
import com.google.android.managementapi.environment.model.Environment$AndroidDevicePolicyEnvironment$Version;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Environment$AndroidDevicePolicyEnvironment$State f11345a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Environment$AndroidDevicePolicyEnvironment$Version f11346b;

    public f(Environment$AndroidDevicePolicyEnvironment$State environment$AndroidDevicePolicyEnvironment$State, Environment$AndroidDevicePolicyEnvironment$Version environment$AndroidDevicePolicyEnvironment$Version) {
        this.f11345a = environment$AndroidDevicePolicyEnvironment$State;
        this.f11346b = environment$AndroidDevicePolicyEnvironment$Version;
    }

    public static a8.d a() {
        a8.d dVar = new a8.d(13);
        dVar.C(Environment$AndroidDevicePolicyEnvironment$State.STATE_UNSPECIFIED);
        dVar.D(Environment$AndroidDevicePolicyEnvironment$Version.VERSION_UNSPECIFIED);
        return dVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (this.f11345a.equals(fVar.f11345a) && this.f11346b.equals(fVar.f11346b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f11346b.hashCode() ^ ((this.f11345a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        return androidx.view.e.m("AndroidDevicePolicyEnvironment{state=", this.f11345a.toString(), ", version=", this.f11346b.toString(), "}");
    }
}
