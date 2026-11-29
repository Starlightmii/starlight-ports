package androidx.window.embedding;

import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b&\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/window/embedding/EmbeddingRule;", "", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class EmbeddingRule {
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EmbeddingRule)) {
            return false;
        }
        ((EmbeddingRule) obj).getClass();
        return j.b(null, null);
    }

    public int hashCode() {
        return 0;
    }
}
