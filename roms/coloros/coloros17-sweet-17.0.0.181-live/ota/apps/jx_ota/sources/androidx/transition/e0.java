package androidx.transition;

import android.view.ViewGroup;
import android.view.WindowId;

/* JADX INFO: loaded from: classes.dex */
public final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WindowId f2304a;

    public e0(ViewGroup viewGroup) {
        this.f2304a = viewGroup.getWindowId();
    }

    public final boolean equals(Object obj) {
        return (obj instanceof e0) && ((e0) obj).f2304a.equals(this.f2304a);
    }

    public final int hashCode() {
        return this.f2304a.hashCode();
    }
}
