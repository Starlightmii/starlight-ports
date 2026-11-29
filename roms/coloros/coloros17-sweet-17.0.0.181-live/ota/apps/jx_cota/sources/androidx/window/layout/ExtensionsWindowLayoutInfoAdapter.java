package androidx.window.layout;

import android.app.Activity;
import android.graphics.Rect;
import androidx.window.core.Bounds;
import java.util.ArrayList;
import java.util.List;
import ka.i;

/* JADX INFO: loaded from: classes.dex */
public final class ExtensionsWindowLayoutInfoAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ExtensionsWindowLayoutInfoAdapter f2371a = new ExtensionsWindowLayoutInfoAdapter();

    private ExtensionsWindowLayoutInfoAdapter() {
    }

    public static HardwareFoldingFeature a(Activity activity, androidx.window.extensions.layout.FoldingFeature foldingFeature) {
        HardwareFoldingFeature.Type type;
        FoldingFeature.State state;
        int type2 = foldingFeature.getType();
        if (type2 == 1) {
            HardwareFoldingFeature.Type.f2381b.getClass();
            type = HardwareFoldingFeature.Type.f2382c;
        } else {
            if (type2 != 2) {
                return null;
            }
            HardwareFoldingFeature.Type.f2381b.getClass();
            type = HardwareFoldingFeature.Type.d;
        }
        int state2 = foldingFeature.getState();
        if (state2 == 1) {
            state = FoldingFeature.State.f2375b;
        } else {
            if (state2 != 2) {
                return null;
            }
            state = FoldingFeature.State.f2376c;
        }
        Rect bounds = foldingFeature.getBounds();
        i.d(bounds, "oemFeature.bounds");
        Bounds bounds2 = new Bounds(bounds);
        WindowMetricsCalculatorCompat.f2436a.getClass();
        ActivityCompatHelperApi30.f2360a.getClass();
        Rect bounds3 = activity.getWindowManager().getCurrentWindowMetrics().getBounds();
        i.d(bounds3, "activity.windowManager.currentWindowMetrics.bounds");
        Rect rectC = new WindowMetrics(bounds3).f2434a.c();
        if (bounds2.a() == 0 && bounds2.b() == 0) {
            return null;
        }
        if (bounds2.b() != rectC.width() && bounds2.a() != rectC.height()) {
            return null;
        }
        if (bounds2.b() < rectC.width() && bounds2.a() < rectC.height()) {
            return null;
        }
        if (bounds2.b() == rectC.width() && bounds2.a() == rectC.height()) {
            return null;
        }
        Rect bounds4 = foldingFeature.getBounds();
        i.d(bounds4, "oemFeature.bounds");
        return new HardwareFoldingFeature(new Bounds(bounds4), type, state);
    }

    public static WindowLayoutInfo b(Activity activity, androidx.window.extensions.layout.WindowLayoutInfo windowLayoutInfo) {
        HardwareFoldingFeature hardwareFoldingFeatureA;
        i.e(windowLayoutInfo, "info");
        List<androidx.window.extensions.layout.FoldingFeature> displayFeatures = windowLayoutInfo.getDisplayFeatures();
        i.d(displayFeatures, "info.displayFeatures");
        ArrayList arrayList = new ArrayList();
        for (androidx.window.extensions.layout.FoldingFeature foldingFeature : displayFeatures) {
            if (foldingFeature instanceof androidx.window.extensions.layout.FoldingFeature) {
                i.d(foldingFeature, "feature");
                f2371a.getClass();
                hardwareFoldingFeatureA = a(activity, foldingFeature);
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
