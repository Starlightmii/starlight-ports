package androidx.window.layout;

import android.app.Activity;
import android.os.IBinder;
import androidx.fragment.app.z;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.locks.ReentrantLock;
import ka.i;
import x9.t;
import y0.a;

/* JADX INFO: loaded from: classes.dex */
public final class SidecarWindowBackend implements WindowBackend {
    public static volatile SidecarWindowBackend d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SidecarCompat f2416a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArrayList f2417b = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Companion f2414c = new Companion(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ReentrantLock f2415e = new ReentrantLock();

    public static final class Companion {
        public /* synthetic */ Companion(int i7) {
            this();
        }

        private Companion() {
        }
    }

    public final class ExtensionListenerImpl implements ExtensionInterfaceCompat.ExtensionCallbackInterface {
        public ExtensionListenerImpl() {
        }
    }

    public static final class WindowLayoutChangeCallbackWrapper {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Activity f2419a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final z f2420b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public WindowLayoutInfo f2421c;

        public WindowLayoutChangeCallbackWrapper(Activity activity, a aVar, z zVar) {
            this.f2419a = activity;
            this.f2420b = zVar;
        }
    }

    public SidecarWindowBackend(SidecarCompat sidecarCompat) {
        this.f2416a = sidecarCompat;
        if (sidecarCompat != null) {
            sidecarCompat.d(new ExtensionListenerImpl());
        }
    }

    @Override // androidx.window.layout.WindowBackend
    public final void a(Activity activity, a aVar, z zVar) {
        Object next;
        ReentrantLock reentrantLock = f2415e;
        reentrantLock.lock();
        try {
            SidecarCompat sidecarCompat = this.f2416a;
            if (sidecarCompat == null) {
                zVar.accept(new WindowLayoutInfo(t.f10713a));
                return;
            }
            CopyOnWriteArrayList copyOnWriteArrayList = this.f2417b;
            boolean z10 = false;
            if (copyOnWriteArrayList == null || !copyOnWriteArrayList.isEmpty()) {
                Iterator it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    if (((WindowLayoutChangeCallbackWrapper) it.next()).f2419a.equals(activity)) {
                        z10 = true;
                        break;
                    }
                }
            }
            WindowLayoutChangeCallbackWrapper windowLayoutChangeCallbackWrapper = new WindowLayoutChangeCallbackWrapper(activity, aVar, zVar);
            copyOnWriteArrayList.add(windowLayoutChangeCallbackWrapper);
            if (z10) {
                Iterator it2 = copyOnWriteArrayList.iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (!activity.equals(((WindowLayoutChangeCallbackWrapper) next).f2419a));
                WindowLayoutChangeCallbackWrapper windowLayoutChangeCallbackWrapper2 = (WindowLayoutChangeCallbackWrapper) next;
                WindowLayoutInfo windowLayoutInfo = windowLayoutChangeCallbackWrapper2 != null ? windowLayoutChangeCallbackWrapper2.f2421c : null;
                if (windowLayoutInfo != null) {
                    windowLayoutChangeCallbackWrapper.f2421c = windowLayoutInfo;
                    windowLayoutChangeCallbackWrapper.f2420b.accept(windowLayoutInfo);
                }
            } else {
                SidecarCompat.f2397f.getClass();
                IBinder iBinderA = SidecarCompat.Companion.a(activity);
                if (iBinderA != null) {
                    sidecarCompat.c(iBinderA, activity);
                } else {
                    activity.getWindow().getDecorView().addOnAttachStateChangeListener(new SidecarCompat.FirstAttachAdapter(sidecarCompat, activity));
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // androidx.window.layout.WindowBackend
    public final void b(h0.a aVar) {
        i.e(aVar, "callback");
        synchronized (f2415e) {
            try {
                if (this.f2416a == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                for (WindowLayoutChangeCallbackWrapper windowLayoutChangeCallbackWrapper : this.f2417b) {
                    if (windowLayoutChangeCallbackWrapper.f2420b == aVar) {
                        arrayList.add(windowLayoutChangeCallbackWrapper);
                    }
                }
                this.f2417b.removeAll(arrayList);
                int size = arrayList.size();
                int i7 = 0;
                while (i7 < size) {
                    Object obj = arrayList.get(i7);
                    i7++;
                    Activity activity = ((WindowLayoutChangeCallbackWrapper) obj).f2419a;
                    CopyOnWriteArrayList copyOnWriteArrayList = this.f2417b;
                    if (copyOnWriteArrayList == null || !copyOnWriteArrayList.isEmpty()) {
                        Iterator it = copyOnWriteArrayList.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (((WindowLayoutChangeCallbackWrapper) it.next()).f2419a.equals(activity)) {
                                }
                            }
                        }
                    }
                    SidecarCompat sidecarCompat = this.f2416a;
                    if (sidecarCompat != null) {
                        sidecarCompat.b(activity);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
