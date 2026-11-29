package androidx.window.layout.adapter.extensions;

import android.content.Context;
import android.graphics.Rect;
import android.view.WindowManager;
import androidx.core.view.n1;
import androidx.window.core.Bounds;
import androidx.window.extensions.layout.FoldingFeature;
import androidx.window.layout.HardwareFoldingFeature;
import androidx.window.layout.WindowLayoutInfo;
import androidx.window.layout.WindowMetrics;
import androidx.window.layout.WindowMetricsCalculatorCompat;
import androidx.window.layout.util.ContextCompatHelperApi30;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/window/layout/adapter/extensions/ExtensionsWindowLayoutInfoAdapter;", "", "<init>", "()V", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ExtensionsWindowLayoutInfoAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ExtensionsWindowLayoutInfoAdapter f2543a = new ExtensionsWindowLayoutInfoAdapter();

    private ExtensionsWindowLayoutInfoAdapter() {
    }

    public static HardwareFoldingFeature a(WindowMetrics windowMetrics, FoldingFeature foldingFeature) {
        HardwareFoldingFeature.Type typeA;
        androidx.window.layout.FoldingFeature.State state;
        int type = foldingFeature.getType();
        if (type == 1) {
            HardwareFoldingFeature.Type.f2520b.getClass();
            typeA = HardwareFoldingFeature.Type.Companion.a();
        } else {
            if (type != 2) {
                return null;
            }
            HardwareFoldingFeature.Type.f2520b.getClass();
            typeA = HardwareFoldingFeature.Type.Companion.b();
        }
        int state2 = foldingFeature.getState();
        if (state2 == 1) {
            state = androidx.window.layout.FoldingFeature.State.f2516b;
        } else {
            if (state2 != 2) {
                return null;
            }
            state = androidx.window.layout.FoldingFeature.State.c;
        }
        Rect bounds = foldingFeature.getBounds();
        j.f(bounds, "oemFeature.bounds");
        Bounds bounds2 = new Bounds(bounds);
        Bounds bounds3 = windowMetrics.f2529a;
        bounds3.getClass();
        Rect rect = new Rect(bounds3.f2443a, bounds3.f2444b, bounds3.c, bounds3.d);
        if (bounds2.a() == 0 && bounds2.b() == 0) {
            return null;
        }
        if (bounds2.b() != rect.width() && bounds2.a() != rect.height()) {
            return null;
        }
        if (bounds2.b() < rect.width() && bounds2.a() < rect.height()) {
            return null;
        }
        if (bounds2.b() == rect.width() && bounds2.a() == rect.height()) {
            return null;
        }
        Rect bounds4 = foldingFeature.getBounds();
        j.f(bounds4, "oemFeature.bounds");
        return new HardwareFoldingFeature(new Bounds(bounds4), typeA, state);
    }

    public static WindowLayoutInfo b(Context context, androidx.window.extensions.layout.WindowLayoutInfo info) {
        j.g(context, "context");
        j.g(info, "info");
        WindowMetricsCalculatorCompat.f2533b.getClass();
        ContextCompatHelperApi30.f2570a.getClass();
        WindowManager windowManager = (WindowManager) context.getSystemService(WindowManager.class);
        n1 n1VarF = n1.f(windowManager.getCurrentWindowMetrics().getWindowInsets(), null);
        Rect bounds = windowManager.getCurrentWindowMetrics().getBounds();
        j.f(bounds, "wm.currentWindowMetrics.bounds");
        return c(new WindowMetrics(new Bounds(bounds), n1VarF), info);
    }

    public static WindowLayoutInfo c(WindowMetrics windowMetrics, androidx.window.extensions.layout.WindowLayoutInfo info) {
        HardwareFoldingFeature hardwareFoldingFeatureA;
        j.g(info, "info");
        List<FoldingFeature> displayFeatures = info.getDisplayFeatures();
        j.f(displayFeatures, "info.displayFeatures");
        ArrayList arrayList = new ArrayList();
        for (FoldingFeature feature : displayFeatures) {
            if (feature instanceof FoldingFeature) {
                j.f(feature, "feature");
                f2543a.getClass();
                hardwareFoldingFeatureA = a(windowMetrics, feature);
            } else {
                hardwareFoldingFeatureA = null;
            }
            if (hardwareFoldingFeatureA != null) {
                arrayList.add(hardwareFoldingFeatureA);
            }
        }
        return new WindowLayoutInfo(arrayList);
    }
}
