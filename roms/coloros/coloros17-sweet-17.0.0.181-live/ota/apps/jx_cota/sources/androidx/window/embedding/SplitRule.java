package androidx.window.embedding;

import android.graphics.Rect;
import android.view.WindowMetrics;
import androidx.window.core.ExperimentalWindowApi;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import ka.i;

/* JADX INFO: loaded from: classes.dex */
@ExperimentalWindowApi
public class SplitRule extends EmbeddingRule {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f2358a = 0.5f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2359b = 3;

    public static final class Api30Impl {
        static {
            new Api30Impl();
        }

        private Api30Impl() {
        }

        public final Rect a(WindowMetrics windowMetrics) {
            i.e(windowMetrics, "windowMetrics");
            Rect bounds = windowMetrics.getBounds();
            i.d(bounds, "windowMetrics.bounds");
            return bounds;
        }
    }

    public static final class Companion {
        public /* synthetic */ Companion(int i7) {
            this();
        }

        private Companion() {
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface LayoutDir {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface SplitFinishBehavior {
    }

    static {
        new Companion(0);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SplitRule)) {
            return false;
        }
        SplitRule splitRule = (SplitRule) obj;
        splitRule.getClass();
        return this.f2358a == splitRule.f2358a && this.f2359b == splitRule.f2359b;
    }

    public int hashCode() {
        return (Float.hashCode(this.f2358a) * 31) + this.f2359b;
    }
}
