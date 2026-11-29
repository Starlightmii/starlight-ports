package androidx.window.embedding;

import androidx.window.core.ExperimentalWindowApi;

/* JADX INFO: loaded from: classes.dex */
@ExperimentalWindowApi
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
        activityFilter.getClass();
        return true;
    }

    public final int hashCode() {
        throw null;
    }

    public final String toString() {
        return "ActivityFilter(componentName=null, intentAction=null)";
    }
}
