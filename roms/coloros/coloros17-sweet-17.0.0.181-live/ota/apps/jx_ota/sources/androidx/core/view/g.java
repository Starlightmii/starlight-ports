package androidx.core.view;

import android.view.DisplayCutout;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DisplayCutout f1386a;

    public g(DisplayCutout displayCutout) {
        this.f1386a = displayCutout;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || g.class != obj.getClass()) {
            return false;
        }
        return androidx.core.util.b.a(this.f1386a, ((g) obj).f1386a);
    }

    public final int hashCode() {
        DisplayCutout displayCutout = this.f1386a;
        if (displayCutout == null) {
            return 0;
        }
        return displayCutout.hashCode();
    }

    public final String toString() {
        return "DisplayCutoutCompat{" + this.f1386a + "}";
    }
}
