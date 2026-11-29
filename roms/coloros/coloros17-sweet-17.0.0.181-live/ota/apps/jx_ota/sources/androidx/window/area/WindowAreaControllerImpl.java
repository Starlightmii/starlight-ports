package androidx.window.area;

import android.app.Activity;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Log;
import androidx.core.view.e1;
import androidx.core.view.n1;
import androidx.window.area.utils.DeviceMetrics;
import androidx.window.area.utils.DeviceUtils;
import androidx.window.core.Bounds;
import androidx.window.core.BuildConfig;
import androidx.window.core.ExperimentalWindowApi;
import androidx.window.core.VerificationMode;
import androidx.window.extensions.area.WindowAreaComponent;
import androidx.window.extensions.core.util.function.Consumer;
import androidx.window.layout.WindowMetrics;
import androidx.window.layout.WindowMetricsCalculator;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes.dex */
@ExperimentalWindowApi
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Landroidx/window/area/WindowAreaControllerImpl;", "Landroidx/window/area/WindowAreaController;", "Companion", "RearDisplayPresentationSessionConsumer", "RearDisplaySessionConsumer", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class WindowAreaControllerImpl implements WindowAreaController {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f2425b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WindowAreaCapability.Status f2426a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Landroidx/window/area/WindowAreaControllerImpl$Companion;", "", "()V", "REAR_DISPLAY_BINDER_DESCRIPTOR", "", "TAG", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i9) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/window/area/WindowAreaControllerImpl$RearDisplayPresentationSessionConsumer;", "Landroidx/window/extensions/core/util/function/Consumer;", "", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class RearDisplayPresentationSessionConsumer implements Consumer<Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Executor f2427a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final WindowAreaPresentationSessionCallback f2428b;
        public int c;

        public RearDisplayPresentationSessionConsumer(Executor executor, WindowAreaPresentationSessionCallback windowAreaPresentationSessionCallback) {
            j.g(executor, "executor");
            j.g(windowAreaPresentationSessionCallback, "windowAreaPresentationSessionCallback");
            j.g(null, "windowAreaComponent");
            this.f2427a = executor;
            this.f2428b = windowAreaPresentationSessionCallback;
        }

        public static final void a(int i9, int i10, RearDisplayPresentationSessionConsumer this$0) {
            j.g(this$0, "this$0");
            WindowAreaPresentationSessionCallback windowAreaPresentationSessionCallback = this$0.f2428b;
            if (i9 == 0) {
                windowAreaPresentationSessionCallback.a();
                return;
            }
            if (i9 == 1) {
                if (i10 == 2) {
                    windowAreaPresentationSessionCallback.b();
                    return;
                } else {
                    WindowAreaComponent windowAreaComponent = null;
                    windowAreaComponent.getRearDisplayPresentation();
                    throw null;
                }
            }
            if (i9 == 2) {
                windowAreaPresentationSessionCallback.b();
                return;
            }
            Log.e(WindowAreaControllerImpl.f2425b, "Invalid session state value received: " + i9);
        }

        @Override // androidx.window.extensions.core.util.function.Consumer
        public final void accept(Integer num) {
            final int iIntValue = num.intValue();
            final int i9 = this.c;
            this.c = iIntValue;
            this.f2427a.execute(new Runnable() { // from class: androidx.window.area.a
                @Override // java.lang.Runnable
                public final void run() {
                    WindowAreaControllerImpl.RearDisplayPresentationSessionConsumer.a(iIntValue, i9, this);
                }
            });
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/window/area/WindowAreaControllerImpl$RearDisplaySessionConsumer;", "Landroidx/window/extensions/core/util/function/Consumer;", "", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class RearDisplaySessionConsumer implements Consumer<Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Executor f2429a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final WindowAreaSessionCallback f2430b;

        public RearDisplaySessionConsumer(Executor executor, WindowAreaSessionCallback appCallback) {
            j.g(executor, "executor");
            j.g(appCallback, "appCallback");
            j.g(null, "extensionsComponent");
            this.f2429a = executor;
            this.f2430b = appCallback;
        }

        @Override // androidx.window.extensions.core.util.function.Consumer
        public final void accept(Integer num) {
            int iIntValue = num.intValue();
            Executor executor = this.f2429a;
            if (iIntValue == 0) {
                executor.execute(new b(this));
                return;
            }
            if (iIntValue == 1) {
                j.g(null, "windowAreaComponent");
                executor.execute(new b(this, new RearDisplaySessionImpl()));
                return;
            }
            BuildConfig.f2445a.getClass();
            if (BuildConfig.f2446b == VerificationMode.STRICT) {
                Log.d(WindowAreaControllerImpl.f2425b, "Received an unknown session status value: " + iIntValue);
            }
            executor.execute(new b(this));
        }
    }

    static {
        new Companion(0);
        f2425b = l.a(WindowAreaControllerImpl.class).b();
    }

    public static final void c(WindowAreaControllerImpl windowAreaControllerImpl, int i9) {
        Object next;
        WindowAreaCapability.Status status;
        windowAreaControllerImpl.getClass();
        DeviceUtils deviceUtils = DeviceUtils.f2438a;
        String MANUFACTURER = Build.MANUFACTURER;
        j.f(MANUFACTURER, "MANUFACTURER");
        String MODEL = Build.MODEL;
        j.f(MODEL, "MODEL");
        deviceUtils.getClass();
        Iterator it = DeviceUtils.f2439b.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            ((DeviceMetrics) next).getClass();
            Locale US = Locale.US;
            j.f(US, "US");
            String lowerCase = MANUFACTURER.toLowerCase(US);
            j.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            if ("google".equals(lowerCase)) {
                String lowerCase2 = MODEL.toLowerCase(US);
                j.f(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
                if ("pixel fold".equals(lowerCase2)) {
                    break;
                }
            }
        }
        DeviceMetrics deviceMetrics = (DeviceMetrics) next;
        DisplayMetrics displayMetrics = deviceMetrics != null ? deviceMetrics.f2437a : null;
        if (displayMetrics == null) {
            throw new IllegalArgumentException("DeviceUtils rear display metrics entry should not be null");
        }
        WindowMetricsCalculator.f2531a.getClass();
        Bounds bounds = new Bounds(0, 0, displayMetrics.widthPixels, displayMetrics.heightPixels);
        n1 n1VarB = new e1().b();
        j.f(n1VarB, "Builder().build()");
        new WindowMetrics(bounds, n1VarB);
        WindowAreaAdapter.f2420a.getClass();
        if (i9 == 0) {
            status = WindowAreaCapability.Status.f2422b;
        } else if (i9 == 1) {
            status = WindowAreaCapability.Status.c;
        } else if (i9 != 2) {
            status = i9 != 3 ? WindowAreaCapability.Status.f2422b : WindowAreaCapability.Status.f2423e;
        } else {
            status = WindowAreaCapability.Status.d;
        }
        windowAreaControllerImpl.f2426a = status;
        int i10 = WindowAreaCapability.Operation.f2421a;
        throw null;
    }

    public final void d(Activity activity, Executor executor, WindowAreaSessionCallback windowAreaSessionCallback) {
        if (j.b(this.f2426a, WindowAreaCapability.Status.f2423e)) {
            new IllegalStateException("The WindowArea feature is currently active, WindowAreaInfo#getActiveSessioncan be used to get an instance of the current active session");
            windowAreaSessionCallback.a();
        } else if (!j.b(this.f2426a, WindowAreaCapability.Status.d)) {
            new IllegalStateException("The WindowArea feature is currently not available to be entered");
            windowAreaSessionCallback.a();
        } else {
            RearDisplaySessionConsumer rearDisplaySessionConsumer = new RearDisplaySessionConsumer(executor, windowAreaSessionCallback);
            WindowAreaComponent windowAreaComponent = null;
            windowAreaComponent.startRearDisplaySession(activity, rearDisplaySessionConsumer);
            throw null;
        }
    }

    public final void e(Activity activity, Executor executor, WindowAreaPresentationSessionCallback windowAreaPresentationSessionCallback) {
        WindowAreaComponent windowAreaComponent = null;
        if (j.b(null, WindowAreaCapability.Status.d)) {
            windowAreaComponent.startRearDisplayPresentationSession(activity, new RearDisplayPresentationSessionConsumer(executor, windowAreaPresentationSessionCallback));
            throw null;
        }
        new IllegalStateException("The WindowArea feature is currently not available to be entered");
        windowAreaPresentationSessionCallback.a();
    }
}
