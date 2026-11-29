package androidx.window.embedding;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/window/embedding/ActivityStack;", "", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ActivityStack {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f2469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f2470b;

    public ActivityStack(List list, boolean z10) {
        this.f2469a = list;
        this.f2470b = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActivityStack)) {
            return false;
        }
        ActivityStack activityStack = (ActivityStack) obj;
        return j.b(this.f2469a, activityStack.f2469a) && this.f2470b == activityStack.f2470b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f2470b) + (this.f2469a.hashCode() * 31);
    }

    public final String toString() {
        return "ActivityStack{activitiesInProcess=" + this.f2469a + ", isEmpty=" + this.f2470b + '}';
    }
}
