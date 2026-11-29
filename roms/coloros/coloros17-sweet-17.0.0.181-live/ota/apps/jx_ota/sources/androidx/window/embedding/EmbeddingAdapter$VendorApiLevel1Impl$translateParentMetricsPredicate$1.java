package androidx.window.embedding;

import android.content.Context;
import android.graphics.Rect;
import android.view.WindowMetrics;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "windowMetrics", "Landroid/view/WindowMetrics;", "invoke", "(Landroid/view/WindowMetrics;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class EmbeddingAdapter$VendorApiLevel1Impl$translateParentMetricsPredicate$1 extends Lambda implements sf.b {
    final /* synthetic */ Context $context;
    final /* synthetic */ SplitRule $splitRule;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmbeddingAdapter$VendorApiLevel1Impl$translateParentMetricsPredicate$1(SplitRule splitRule, Context context) {
        super(1);
        this.$splitRule = splitRule;
        this.$context = context;
    }

    @Override // sf.b
    public final Boolean invoke(WindowMetrics windowMetrics) {
        boolean z10;
        j.g(windowMetrics, "windowMetrics");
        SplitRule splitRule = this.$splitRule;
        Context context = this.$context;
        splitRule.getClass();
        j.g(context, "context");
        Rect bounds = SplitRule.Api30Impl.f2509a.a(windowMetrics);
        SplitRule.Api34Impl.f2510a.a(windowMetrics, context);
        j.g(bounds, "bounds");
        int iWidth = bounds.width();
        int iHeight = bounds.height();
        if (iWidth == 0 || iHeight == 0) {
            z10 = false;
        } else {
            if (iHeight >= iWidth) {
                if (!j.b(null, EmbeddingAspectRatio.c)) {
                    throw null;
                }
            } else if (!j.b(null, EmbeddingAspectRatio.c)) {
                throw null;
            }
            z10 = true;
        }
        return Boolean.valueOf(z10);
    }
}
