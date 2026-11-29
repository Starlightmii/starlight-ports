package androidx.window.embedding;

import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/window/embedding/ActivityFilter;", "", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ActivityFilter {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActivityFilter)) {
            return false;
        }
        ActivityFilter activityFilter = (ActivityFilter) obj;
        activityFilter.getClass();
        if (!j.b(null, null)) {
            return false;
        }
        activityFilter.getClass();
        return j.b(null, null);
    }

    public final int hashCode() {
        throw null;
    }

    public final String toString() {
        return "ActivityFilter(componentName=null, intentAction=null)";
    }
}
