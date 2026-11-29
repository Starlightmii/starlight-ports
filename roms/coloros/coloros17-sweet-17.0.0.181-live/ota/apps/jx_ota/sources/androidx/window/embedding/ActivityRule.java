package androidx.window.embedding;

import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/window/embedding/ActivityRule;", "Landroidx/window/embedding/EmbeddingRule;", "Builder", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ActivityRule extends EmbeddingRule {

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/window/embedding/ActivityRule$Builder;", "", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Builder {
    }

    @Override // androidx.window.embedding.EmbeddingRule
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActivityRule) || !super.equals(obj)) {
            return false;
        }
        ActivityRule activityRule = (ActivityRule) obj;
        activityRule.getClass();
        if (!j.b(null, null)) {
            return false;
        }
        activityRule.getClass();
        return true;
    }

    @Override // androidx.window.embedding.EmbeddingRule
    public final int hashCode() {
        throw null;
    }

    public final String toString() {
        return "ActivityRule:{tag={null},filters={null}, alwaysExpand={false}}";
    }
}
