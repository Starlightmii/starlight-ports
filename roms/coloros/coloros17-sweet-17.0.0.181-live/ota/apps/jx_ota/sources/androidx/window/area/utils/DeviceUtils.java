package androidx.window.area.utils;

import android.util.DisplayMetrics;
import java.util.List;
import kotlin.Metadata;
import o9.e;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/window/area/utils/DeviceUtils;", "", "<init>", "()V", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class DeviceUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final DeviceUtils f2438a = new DeviceUtils();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final List f2439b;

    static {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        displayMetrics.widthPixels = 1080;
        displayMetrics.heightPixels = 2092;
        displayMetrics.density = 2.625f;
        displayMetrics.densityDpi = 420;
        f2439b = e.E(new DeviceMetrics(displayMetrics));
    }

    private DeviceUtils() {
    }
}
