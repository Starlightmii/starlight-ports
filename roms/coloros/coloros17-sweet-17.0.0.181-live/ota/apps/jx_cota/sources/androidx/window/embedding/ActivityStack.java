package androidx.window.embedding;

import androidx.window.core.ExperimentalWindowApi;
import java.util.List;
import ka.i;

/* JADX INFO: loaded from: classes.dex */
@ExperimentalWindowApi
public final class ActivityStack {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f2343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f2344b;

    public ActivityStack(List list, boolean z10) {
        this.f2343a = list;
        this.f2344b = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActivityStack)) {
            return false;
        }
        ActivityStack activityStack = (ActivityStack) obj;
        return (i.a(this.f2343a, activityStack.f2343a) || this.f2344b == activityStack.f2344b) ? false : true;
    }

    public final int hashCode() {
        return this.f2343a.hashCode() + ((this.f2344b ? 1 : 0) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ActivityStack{");
        sb.append("activities=" + this.f2343a);
        sb.append("isEmpty=" + this.f2344b + '}');
        String string = sb.toString();
        i.d(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
