package androidx.window.embedding;

import android.app.Activity;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "activity", "Landroid/app/Activity;", "invoke", "(Landroid/app/Activity;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class EmbeddingAdapter$VendorApiLevel1Impl$translateActivityPredicates$1 extends Lambda implements sf.b {
    final /* synthetic */ Set<ActivityFilter> $activityFilters;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmbeddingAdapter$VendorApiLevel1Impl$translateActivityPredicates$1(Set<ActivityFilter> set) {
        super(1);
        this.$activityFilters = set;
    }

    @Override // sf.b
    public final Boolean invoke(Activity activity) {
        j.g(activity, "activity");
        Set<ActivityFilter> set = this.$activityFilters;
        if (set == null || !set.isEmpty()) {
            Iterator<T> it = set.iterator();
            if (it.hasNext()) {
                ((ActivityFilter) it.next()).getClass();
                MatcherUtils.f2489a.getClass();
                MatcherUtils.b(activity);
                throw null;
            }
        }
        return false;
    }
}
