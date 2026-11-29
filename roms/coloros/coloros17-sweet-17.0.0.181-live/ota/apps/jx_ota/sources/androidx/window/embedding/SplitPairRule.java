package androidx.window.embedding;

import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/window/embedding/SplitPairRule;", "Landroidx/window/embedding/SplitRule;", "Builder", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SplitPairRule extends SplitRule {

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/window/embedding/SplitPairRule$Builder;", "", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Builder {
    }

    @Override // androidx.window.embedding.SplitRule, androidx.window.embedding.EmbeddingRule
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SplitPairRule) || !super.equals(obj)) {
            return false;
        }
        SplitPairRule splitPairRule = (SplitPairRule) obj;
        splitPairRule.getClass();
        if (!j.b(null, null)) {
            return false;
        }
        splitPairRule.getClass();
        if (!j.b(null, null)) {
            return false;
        }
        splitPairRule.getClass();
        if (!j.b(null, null)) {
            return false;
        }
        splitPairRule.getClass();
        return true;
    }

    @Override // androidx.window.embedding.SplitRule, androidx.window.embedding.EmbeddingRule
    public final int hashCode() {
        throw null;
    }

    @Override // androidx.window.embedding.SplitRule
    public final String toString() {
        return "SplitPairRule{tag=null, defaultSplitAttributes=null, minWidthDp=0, minHeightDp=0, minSmallestWidthDp=0, maxAspectRatioInPortrait=null, maxAspectRatioInLandscape=null, clearTop=false, finishPrimaryWithSecondary=null, finishSecondaryWithPrimary=null, filters=null}";
    }
}
