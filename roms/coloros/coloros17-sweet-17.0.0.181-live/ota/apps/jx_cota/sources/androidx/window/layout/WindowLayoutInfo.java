package androidx.window.layout;

import java.util.Collection;
import java.util.List;
import x9.l;

/* JADX INFO: loaded from: classes.dex */
public final class WindowLayoutInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f2433a;

    public WindowLayoutInfo(List list) {
        this.f2433a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !WindowLayoutInfo.class.equals(obj.getClass())) {
            return false;
        }
        return this.f2433a.equals(((WindowLayoutInfo) obj).f2433a);
    }

    public final int hashCode() {
        return this.f2433a.hashCode();
    }

    public final String toString() {
        return l.D((Collection) this.f2433a, "WindowLayoutInfo{ DisplayFeatures[", "] }", null, 56);
    }
}
