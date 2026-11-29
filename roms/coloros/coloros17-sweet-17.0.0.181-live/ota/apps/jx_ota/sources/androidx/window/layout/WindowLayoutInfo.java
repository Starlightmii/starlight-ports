package androidx.window.layout;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.n;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/window/layout/WindowLayoutInfo;", "", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class WindowLayoutInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f2528a;

    public WindowLayoutInfo(List displayFeatures) {
        j.g(displayFeatures, "displayFeatures");
        this.f2528a = displayFeatures;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !WindowLayoutInfo.class.equals(obj.getClass())) {
            return false;
        }
        return j.b(this.f2528a, ((WindowLayoutInfo) obj).f2528a);
    }

    public final int hashCode() {
        return this.f2528a.hashCode();
    }

    public final String toString() {
        return n.D0((Iterable) this.f2528a, ", ", "WindowLayoutInfo{ DisplayFeatures[", "] }", null, 56);
    }
}
