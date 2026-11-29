package androidx.window.layout;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.IBinder;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.window.core.Version;
import androidx.window.sidecar.SidecarDeviceState;
import androidx.window.sidecar.SidecarDisplayFeature;
import androidx.window.sidecar.SidecarInterface;
import androidx.window.sidecar.SidecarProvider;
import androidx.window.sidecar.SidecarWindowLayoutInfo;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.locks.ReentrantLock;
import ka.i;
import x9.t;

/* JADX INFO: loaded from: classes.dex */
public final class SidecarCompat implements ExtensionInterfaceCompat {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Companion f2397f = new Companion(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SidecarInterface f2398a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SidecarAdapter f2399b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f2400c;
    public final LinkedHashMap d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ExtensionInterfaceCompat.ExtensionCallbackInterface f2401e;

    public static final class Companion {
        public /* synthetic */ Companion(int i7) {
            this();
        }

        public static IBinder a(Activity activity) {
            Window window;
            WindowManager.LayoutParams attributes;
            if (activity == null || (window = activity.getWindow()) == null || (attributes = window.getAttributes()) == null) {
                return null;
            }
            return attributes.token;
        }

        public static SidecarInterface b(Context context) {
            return SidecarProvider.getSidecarImpl(context.getApplicationContext());
        }

        public static Version c() {
            try {
                String apiVersion = SidecarProvider.getApiVersion();
                if (TextUtils.isEmpty(apiVersion)) {
                    return null;
                }
                Version.f2336f.getClass();
                return Version.Companion.a(apiVersion);
            } catch (NoClassDefFoundError | UnsupportedOperationException unused) {
                return null;
            }
        }

        private Companion() {
        }
    }

    public static final class DistinctElementCallback implements ExtensionInterfaceCompat.ExtensionCallbackInterface {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final SidecarWindowBackend.ExtensionListenerImpl f2402a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ReentrantLock f2403b = new ReentrantLock();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final WeakHashMap f2404c = new WeakHashMap();

        public DistinctElementCallback(SidecarWindowBackend.ExtensionListenerImpl extensionListenerImpl) {
            this.f2402a = extensionListenerImpl;
        }

        public final void a(Activity activity, WindowLayoutInfo windowLayoutInfo) {
            i.e(activity, "activity");
            ReentrantLock reentrantLock = this.f2403b;
            reentrantLock.lock();
            WeakHashMap weakHashMap = this.f2404c;
            try {
                if (windowLayoutInfo.equals((WindowLayoutInfo) weakHashMap.get(activity))) {
                    reentrantLock.unlock();
                    return;
                }
                reentrantLock.unlock();
                for (SidecarWindowBackend.WindowLayoutChangeCallbackWrapper windowLayoutChangeCallbackWrapper : SidecarWindowBackend.this.f2417b) {
                    if (windowLayoutChangeCallbackWrapper.f2419a.equals(activity)) {
                        windowLayoutChangeCallbackWrapper.f2421c = windowLayoutInfo;
                        windowLayoutChangeCallbackWrapper.f2420b.accept(windowLayoutInfo);
                    }
                }
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
    }

    public static final class DistinctSidecarElementCallback implements SidecarInterface.SidecarCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final SidecarAdapter f2405a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final SidecarInterface.SidecarCallback f2406b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ReentrantLock f2407c;
        public SidecarDeviceState d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final WeakHashMap f2408e;

        public DistinctSidecarElementCallback(SidecarAdapter sidecarAdapter, SidecarInterface.SidecarCallback sidecarCallback) {
            i.e(sidecarAdapter, "sidecarAdapter");
            this.f2405a = sidecarAdapter;
            this.f2406b = sidecarCallback;
            this.f2407c = new ReentrantLock();
            this.f2408e = new WeakHashMap();
        }

        /* JADX WARN: Code restructure failed: missing block: B:9:0x0028, code lost:
        
            if (androidx.window.layout.SidecarAdapter.Companion.b(r2) == androidx.window.layout.SidecarAdapter.Companion.b(r4)) goto L10;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void onDeviceStateChanged(androidx.window.sidecar.SidecarDeviceState r4) {
            /*
                r3 = this;
                java.lang.String r0 = "newDeviceState"
                ka.i.e(r4, r0)
                java.util.concurrent.locks.ReentrantLock r0 = r3.f2407c
                r0.lock()
                androidx.window.layout.SidecarAdapter r1 = r3.f2405a     // Catch: java.lang.Throwable -> L39
                androidx.window.sidecar.SidecarDeviceState r2 = r3.d     // Catch: java.lang.Throwable -> L39
                r1.getClass()     // Catch: java.lang.Throwable -> L39
                boolean r1 = ka.i.a(r2, r4)     // Catch: java.lang.Throwable -> L39
                if (r1 == 0) goto L18
                goto L2a
            L18:
                if (r2 != 0) goto L1b
                goto L2e
            L1b:
                androidx.window.layout.SidecarAdapter$Companion r1 = androidx.window.layout.SidecarAdapter.f2390b     // Catch: java.lang.Throwable -> L39
                r1.getClass()     // Catch: java.lang.Throwable -> L39
                int r1 = androidx.window.layout.SidecarAdapter.Companion.b(r2)     // Catch: java.lang.Throwable -> L39
                int r2 = androidx.window.layout.SidecarAdapter.Companion.b(r4)     // Catch: java.lang.Throwable -> L39
                if (r1 != r2) goto L2e
            L2a:
                r0.unlock()
                return
            L2e:
                r3.d = r4     // Catch: java.lang.Throwable -> L39
                androidx.window.sidecar.SidecarInterface$SidecarCallback r3 = r3.f2406b     // Catch: java.lang.Throwable -> L39
                r3.onDeviceStateChanged(r4)     // Catch: java.lang.Throwable -> L39
                r0.unlock()
                return
            L39:
                r3 = move-exception
                r0.unlock()
                throw r3
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.window.layout.SidecarCompat.DistinctSidecarElementCallback.onDeviceStateChanged(androidx.window.sidecar.SidecarDeviceState):void");
        }

        public void onWindowLayoutChanged(IBinder iBinder, SidecarWindowLayoutInfo sidecarWindowLayoutInfo) {
            boolean zB;
            i.e(iBinder, "token");
            i.e(sidecarWindowLayoutInfo, "newLayout");
            synchronized (this.f2407c) {
                SidecarWindowLayoutInfo sidecarWindowLayoutInfo2 = (SidecarWindowLayoutInfo) this.f2408e.get(iBinder);
                this.f2405a.getClass();
                if (i.a(sidecarWindowLayoutInfo2, sidecarWindowLayoutInfo)) {
                    zB = true;
                } else if (sidecarWindowLayoutInfo2 == null) {
                    zB = false;
                } else {
                    SidecarAdapter.f2390b.getClass();
                    zB = SidecarAdapter.b(SidecarAdapter.Companion.c(sidecarWindowLayoutInfo2), SidecarAdapter.Companion.c(sidecarWindowLayoutInfo));
                }
                if (zB) {
                    return;
                }
                this.f2406b.onWindowLayoutChanged(iBinder, sidecarWindowLayoutInfo);
            }
        }
    }

    public static final class FirstAttachAdapter implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final SidecarCompat f2409a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final WeakReference f2410b;

        public FirstAttachAdapter(SidecarCompat sidecarCompat, Activity activity) {
            i.e(sidecarCompat, "sidecarCompat");
            this.f2409a = sidecarCompat;
            this.f2410b = new WeakReference(activity);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            i.e(view, "view");
            view.removeOnAttachStateChangeListener(this);
            Activity activity = (Activity) this.f2410b.get();
            SidecarCompat.f2397f.getClass();
            IBinder iBinderA = Companion.a(activity);
            if (activity == null || iBinderA == null) {
                return;
            }
            this.f2409a.c(iBinderA, activity);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            i.e(view, "view");
        }
    }

    public final class TranslatingCallback implements SidecarInterface.SidecarCallback {
        public TranslatingCallback() {
        }

        @SuppressLint({"SyntheticAccessor"})
        public void onDeviceStateChanged(SidecarDeviceState sidecarDeviceState) {
            SidecarInterface sidecarInterface;
            i.e(sidecarDeviceState, "newDeviceState");
            Collection<Activity> collectionValues = SidecarCompat.this.f2400c.values();
            SidecarCompat sidecarCompat = SidecarCompat.this;
            for (Activity activity : collectionValues) {
                SidecarCompat.f2397f.getClass();
                IBinder iBinderA = Companion.a(activity);
                SidecarWindowLayoutInfo windowLayoutInfo = null;
                if (iBinderA != null && (sidecarInterface = sidecarCompat.f2398a) != null) {
                    windowLayoutInfo = sidecarInterface.getWindowLayoutInfo(iBinderA);
                }
                ExtensionInterfaceCompat.ExtensionCallbackInterface extensionCallbackInterface = sidecarCompat.f2401e;
                if (extensionCallbackInterface != null) {
                    ((DistinctElementCallback) extensionCallbackInterface).a(activity, sidecarCompat.f2399b.c(windowLayoutInfo, sidecarDeviceState));
                }
            }
        }

        @SuppressLint({"SyntheticAccessor"})
        public void onWindowLayoutChanged(IBinder iBinder, SidecarWindowLayoutInfo sidecarWindowLayoutInfo) {
            SidecarDeviceState sidecarDeviceState;
            i.e(iBinder, "windowToken");
            i.e(sidecarWindowLayoutInfo, "newLayout");
            Activity activity = (Activity) SidecarCompat.this.f2400c.get(iBinder);
            if (activity == null) {
                Log.w("SidecarCompat", "Unable to resolve activity from window token. Missing a call to #onWindowLayoutChangeListenerAdded()?");
                return;
            }
            SidecarCompat sidecarCompat = SidecarCompat.this;
            SidecarAdapter sidecarAdapter = sidecarCompat.f2399b;
            SidecarInterface sidecarInterface = sidecarCompat.f2398a;
            if (sidecarInterface == null || (sidecarDeviceState = sidecarInterface.getDeviceState()) == null) {
                sidecarDeviceState = new SidecarDeviceState();
            }
            WindowLayoutInfo windowLayoutInfoC = sidecarAdapter.c(sidecarWindowLayoutInfo, sidecarDeviceState);
            ExtensionInterfaceCompat.ExtensionCallbackInterface extensionCallbackInterface = SidecarCompat.this.f2401e;
            if (extensionCallbackInterface != null) {
                ((DistinctElementCallback) extensionCallbackInterface).a(activity, windowLayoutInfoC);
            }
        }
    }

    public SidecarCompat(Context context) {
        f2397f.getClass();
        SidecarInterface sidecarInterfaceB = Companion.b(context);
        SidecarAdapter sidecarAdapter = new SidecarAdapter(0);
        this.f2398a = sidecarInterfaceB;
        this.f2399b = sidecarAdapter;
        this.f2400c = new LinkedHashMap();
        this.d = new LinkedHashMap();
    }

    public final WindowLayoutInfo a(Activity activity) {
        SidecarDeviceState sidecarDeviceState;
        f2397f.getClass();
        IBinder iBinderA = Companion.a(activity);
        if (iBinderA == null) {
            return new WindowLayoutInfo(t.f10713a);
        }
        SidecarInterface sidecarInterface = this.f2398a;
        SidecarWindowLayoutInfo windowLayoutInfo = sidecarInterface != null ? sidecarInterface.getWindowLayoutInfo(iBinderA) : null;
        SidecarInterface sidecarInterface2 = this.f2398a;
        if (sidecarInterface2 == null || (sidecarDeviceState = sidecarInterface2.getDeviceState()) == null) {
            sidecarDeviceState = new SidecarDeviceState();
        }
        return this.f2399b.c(windowLayoutInfo, sidecarDeviceState);
    }

    public final void b(Activity activity) {
        SidecarInterface sidecarInterface;
        f2397f.getClass();
        IBinder iBinderA = Companion.a(activity);
        if (iBinderA == null) {
            return;
        }
        SidecarInterface sidecarInterface2 = this.f2398a;
        if (sidecarInterface2 != null) {
            sidecarInterface2.onWindowLayoutChangeListenerRemoved(iBinderA);
        }
        LinkedHashMap linkedHashMap = this.d;
        activity.unregisterComponentCallbacks((ComponentCallbacks) linkedHashMap.get(activity));
        linkedHashMap.remove(activity);
        LinkedHashMap linkedHashMap2 = this.f2400c;
        boolean z10 = linkedHashMap2.size() == 1;
        linkedHashMap2.remove(iBinderA);
        if (!z10 || (sidecarInterface = this.f2398a) == null) {
            return;
        }
        sidecarInterface.onDeviceStateListenersChanged(true);
    }

    public final void c(IBinder iBinder, final Activity activity) {
        SidecarInterface sidecarInterface;
        LinkedHashMap linkedHashMap = this.f2400c;
        linkedHashMap.put(iBinder, activity);
        SidecarInterface sidecarInterface2 = this.f2398a;
        if (sidecarInterface2 != null) {
            sidecarInterface2.onWindowLayoutChangeListenerAdded(iBinder);
        }
        if (linkedHashMap.size() == 1 && (sidecarInterface = this.f2398a) != null) {
            sidecarInterface.onDeviceStateListenersChanged(false);
        }
        ExtensionInterfaceCompat.ExtensionCallbackInterface extensionCallbackInterface = this.f2401e;
        if (extensionCallbackInterface != null) {
            ((DistinctElementCallback) extensionCallbackInterface).a(activity, a(activity));
        }
        LinkedHashMap linkedHashMap2 = this.d;
        if (linkedHashMap2.get(activity) == null) {
            ComponentCallbacks componentCallbacks = new ComponentCallbacks() { // from class: androidx.window.layout.SidecarCompat$registerConfigurationChangeListener$configChangeObserver$1
                @Override // android.content.ComponentCallbacks
                public final void onConfigurationChanged(Configuration configuration) {
                    i.e(configuration, "newConfig");
                    SidecarCompat sidecarCompat = this.f2412a;
                    ExtensionInterfaceCompat.ExtensionCallbackInterface extensionCallbackInterface2 = sidecarCompat.f2401e;
                    if (extensionCallbackInterface2 != null) {
                        Activity activity2 = activity;
                        ((SidecarCompat.DistinctElementCallback) extensionCallbackInterface2).a(activity2, sidecarCompat.a(activity2));
                    }
                }

                @Override // android.content.ComponentCallbacks
                public final void onLowMemory() {
                }
            };
            linkedHashMap2.put(activity, componentCallbacks);
            activity.registerComponentCallbacks(componentCallbacks);
        }
    }

    public final void d(SidecarWindowBackend.ExtensionListenerImpl extensionListenerImpl) {
        this.f2401e = new DistinctElementCallback(extensionListenerImpl);
        SidecarInterface sidecarInterface = this.f2398a;
        if (sidecarInterface != null) {
            sidecarInterface.setSidecarCallback(new DistinctSidecarElementCallback(this.f2399b, new TranslatingCallback()));
        }
    }

    public final boolean e() {
        Class<?> cls;
        Class<?> cls2;
        Class<?> cls3;
        Class<?> cls4;
        try {
            SidecarInterface sidecarInterface = this.f2398a;
            Method method = (sidecarInterface == null || (cls4 = sidecarInterface.getClass()) == null) ? null : cls4.getMethod("setSidecarCallback", SidecarInterface.SidecarCallback.class);
            Class<?> returnType = method != null ? method.getReturnType() : null;
            Class cls5 = Void.TYPE;
            if (!i.a(returnType, cls5)) {
                throw new NoSuchMethodException("Illegal return type for 'setSidecarCallback': " + returnType);
            }
            SidecarInterface sidecarInterface2 = this.f2398a;
            if (sidecarInterface2 != null) {
                sidecarInterface2.getDeviceState();
            }
            SidecarInterface sidecarInterface3 = this.f2398a;
            if (sidecarInterface3 != null) {
                sidecarInterface3.onDeviceStateListenersChanged(true);
            }
            SidecarInterface sidecarInterface4 = this.f2398a;
            Method method2 = (sidecarInterface4 == null || (cls3 = sidecarInterface4.getClass()) == null) ? null : cls3.getMethod("getWindowLayoutInfo", IBinder.class);
            Class<?> returnType2 = method2 != null ? method2.getReturnType() : null;
            if (!i.a(returnType2, SidecarWindowLayoutInfo.class)) {
                throw new NoSuchMethodException("Illegal return type for 'getWindowLayoutInfo': " + returnType2);
            }
            SidecarInterface sidecarInterface5 = this.f2398a;
            Method method3 = (sidecarInterface5 == null || (cls2 = sidecarInterface5.getClass()) == null) ? null : cls2.getMethod("onWindowLayoutChangeListenerAdded", IBinder.class);
            Class<?> returnType3 = method3 != null ? method3.getReturnType() : null;
            if (!i.a(returnType3, cls5)) {
                throw new NoSuchMethodException("Illegal return type for 'onWindowLayoutChangeListenerAdded': " + returnType3);
            }
            SidecarInterface sidecarInterface6 = this.f2398a;
            Method method4 = (sidecarInterface6 == null || (cls = sidecarInterface6.getClass()) == null) ? null : cls.getMethod("onWindowLayoutChangeListenerRemoved", IBinder.class);
            Class<?> returnType4 = method4 != null ? method4.getReturnType() : null;
            if (!i.a(returnType4, cls5)) {
                throw new NoSuchMethodException("Illegal return type for 'onWindowLayoutChangeListenerRemoved': " + returnType4);
            }
            SidecarDeviceState sidecarDeviceState = new SidecarDeviceState();
            try {
                sidecarDeviceState.posture = 3;
            } catch (NoSuchFieldError unused) {
                SidecarDeviceState.class.getMethod("setPosture", Integer.TYPE).invoke(sidecarDeviceState, 3);
                Object objInvoke = SidecarDeviceState.class.getMethod("getPosture", null).invoke(sidecarDeviceState, null);
                if (objInvoke == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
                }
                if (((Integer) objInvoke).intValue() != 3) {
                    throw new Exception("Invalid device posture getter/setter");
                }
            }
            SidecarDisplayFeature sidecarDisplayFeature = new SidecarDisplayFeature();
            Rect rect = sidecarDisplayFeature.getRect();
            i.d(rect, "displayFeature.rect");
            sidecarDisplayFeature.setRect(rect);
            sidecarDisplayFeature.getType();
            sidecarDisplayFeature.setType(1);
            SidecarWindowLayoutInfo sidecarWindowLayoutInfo = new SidecarWindowLayoutInfo();
            try {
                List list = sidecarWindowLayoutInfo.displayFeatures;
                return true;
            } catch (NoSuchFieldError unused2) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(sidecarDisplayFeature);
                SidecarWindowLayoutInfo.class.getMethod("setDisplayFeatures", List.class).invoke(sidecarWindowLayoutInfo, arrayList);
                Object objInvoke2 = SidecarWindowLayoutInfo.class.getMethod("getDisplayFeatures", null).invoke(sidecarWindowLayoutInfo, null);
                if (objInvoke2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<androidx.window.sidecar.SidecarDisplayFeature>");
                }
                if (arrayList.equals((List) objInvoke2)) {
                    return true;
                }
                throw new Exception("Invalid display feature getter/setter");
            }
        } catch (Throwable unused3) {
            return false;
        }
    }
}
