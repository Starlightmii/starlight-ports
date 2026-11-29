package f5;

import com.google.android.managementapi.commands.model.Command$RequestDeviceInfoStatus$DeviceInfoCase$Kind;

/* JADX INFO: loaded from: classes.dex */
public final class k extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f8831a = new k();

    @Override // f5.l
    public final Command$RequestDeviceInfoStatus$DeviceInfoCase$Kind b() {
        return Command$RequestDeviceInfoStatus$DeviceInfoCase$Kind.NONE;
    }

    public final boolean equals(Object obj) {
        return obj == this;
    }

    public final int hashCode() {
        return System.identityHashCode(this);
    }

    public final String toString() {
        return "DeviceInfoCase{none}";
    }
}
