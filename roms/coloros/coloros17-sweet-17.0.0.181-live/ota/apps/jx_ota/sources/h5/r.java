package h5;

import com.google.android.managementapi.device.model.SoftwareInfo$SecurityPatchInfo$SecurityPatchLevel$ValueCase$Kind;

/* JADX INFO: loaded from: classes.dex */
public final class r extends t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r f9423a = new r();

    @Override // h5.t
    public final SoftwareInfo$SecurityPatchInfo$SecurityPatchLevel$ValueCase$Kind a() {
        return SoftwareInfo$SecurityPatchInfo$SecurityPatchLevel$ValueCase$Kind.NONE;
    }

    public final boolean equals(Object obj) {
        return obj == this;
    }

    public final int hashCode() {
        return System.identityHashCode(this);
    }

    public final String toString() {
        return "ValueCase{none}";
    }
}
