package androidx.window.core;

import android.content.ComponentName;
import androidx.view.e;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/window/core/ActivityComponentInfo;", "", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ActivityComponentInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2440a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2441b;

    public ActivityComponentInfo(ComponentName componentName) {
        String packageName = componentName.getPackageName();
        j.f(packageName, "componentName.packageName");
        String className = componentName.getClassName();
        j.f(className, "componentName.className");
        this.f2440a = packageName;
        this.f2441b = className;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!ActivityComponentInfo.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        j.e(obj, "null cannot be cast to non-null type androidx.window.core.ActivityComponentInfo");
        ActivityComponentInfo activityComponentInfo = (ActivityComponentInfo) obj;
        return j.b(this.f2440a, activityComponentInfo.f2440a) && j.b(this.f2441b, activityComponentInfo.f2441b);
    }

    public final int hashCode() {
        return this.f2441b.hashCode() + (this.f2440a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ClassInfo { packageName: ");
        sb2.append(this.f2440a);
        sb2.append(", className: ");
        return e.p(sb2, this.f2441b, " }");
    }
}
