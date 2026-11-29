package androidx.window.embedding;

import android.app.Activity;
import android.content.ComponentName;
import androidx.window.core.ActivityComponentInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/window/embedding/MatcherUtils;", "", "<init>", "()V", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MatcherUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final MatcherUtils f2489a = new MatcherUtils();

    private MatcherUtils() {
    }

    public static boolean a(ActivityComponentInfo activityComponentInfo) {
        j.g(null, "ruleComponent");
        throw null;
    }

    public static boolean b(Activity activity) {
        j.g(activity, "activity");
        j.g(null, "ruleComponent");
        ComponentName componentName = activity.getComponentName();
        j.f(componentName, "activity.componentName");
        a(new ActivityComponentInfo(componentName));
        throw null;
    }
}
