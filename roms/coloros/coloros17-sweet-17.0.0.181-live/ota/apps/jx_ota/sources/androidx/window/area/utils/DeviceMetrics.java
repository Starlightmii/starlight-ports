package androidx.window.area.utils;

import android.util.DisplayMetrics;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0001\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/window/area/utils/DeviceMetrics;", "", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class DeviceMetrics {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DisplayMetrics f2437a;

    public DeviceMetrics(DisplayMetrics displayMetrics) {
        this.f2437a = displayMetrics;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof DeviceMetrics) {
            DeviceMetrics deviceMetrics = (DeviceMetrics) obj;
            deviceMetrics.getClass();
            if (this.f2437a.equals(deviceMetrics.f2437a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f2437a.hashCode() - 564489730;
    }

    public final String toString() {
        return "DeviceMetrics{ Manufacturer: google, model: pixel fold, Rear display metrics: " + this.f2437a + " }";
    }
}
