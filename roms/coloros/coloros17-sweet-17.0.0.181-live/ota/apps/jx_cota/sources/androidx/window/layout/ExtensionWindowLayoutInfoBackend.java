package androidx.window.layout;

import android.app.Activity;
import androidx.fragment.app.z;
import androidx.window.core.ConsumerAdapter;
import androidx.window.extensions.layout.WindowLayoutComponent;
import h0.a;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.concurrent.locks.ReentrantLock;
import ka.i;
import ka.p;
import w9.k;

/* JADX INFO: loaded from: classes.dex */
public final class ExtensionWindowLayoutInfoBackend implements WindowBackend {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WindowLayoutComponent f2362a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConsumerAdapter f2363b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ReentrantLock f2364c = new ReentrantLock();
    public final LinkedHashMap d = new LinkedHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashMap f2365e = new LinkedHashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinkedHashMap f2366f = new LinkedHashMap();

    public static final class MulticastConsumer implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Activity f2367a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public WindowLayoutInfo f2369c;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ReentrantLock f2368b = new ReentrantLock();
        public final LinkedHashSet d = new LinkedHashSet();

        public MulticastConsumer(Activity activity) {
            this.f2367a = activity;
        }

        @Override // h0.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(androidx.window.extensions.layout.WindowLayoutInfo windowLayoutInfo) {
            i.e(windowLayoutInfo, "value");
            ReentrantLock reentrantLock = this.f2368b;
            reentrantLock.lock();
            try {
                ExtensionsWindowLayoutInfoAdapter extensionsWindowLayoutInfoAdapter = ExtensionsWindowLayoutInfoAdapter.f2371a;
                Activity activity = this.f2367a;
                extensionsWindowLayoutInfoAdapter.getClass();
                this.f2369c = ExtensionsWindowLayoutInfoAdapter.b(activity, windowLayoutInfo);
                Iterator it = this.d.iterator();
                while (it.hasNext()) {
                    ((a) it.next()).accept(this.f2369c);
                }
                reentrantLock.unlock();
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }

        public final void b(z zVar) {
            ReentrantLock reentrantLock = this.f2368b;
            reentrantLock.lock();
            try {
                WindowLayoutInfo windowLayoutInfo = this.f2369c;
                if (windowLayoutInfo != null) {
                    zVar.accept(windowLayoutInfo);
                }
                this.d.add(zVar);
            } finally {
                reentrantLock.unlock();
            }
        }
    }

    public ExtensionWindowLayoutInfoBackend(WindowLayoutComponent windowLayoutComponent, ConsumerAdapter consumerAdapter) {
        this.f2362a = windowLayoutComponent;
        this.f2363b = consumerAdapter;
    }

    @Override // androidx.window.layout.WindowBackend
    public final void a(Activity activity, y0.a aVar, z zVar) {
        k kVar;
        ReentrantLock reentrantLock = this.f2364c;
        reentrantLock.lock();
        LinkedHashMap linkedHashMap = this.d;
        try {
            MulticastConsumer multicastConsumer = (MulticastConsumer) linkedHashMap.get(activity);
            LinkedHashMap linkedHashMap2 = this.f2365e;
            if (multicastConsumer != null) {
                multicastConsumer.b(zVar);
                linkedHashMap2.put(zVar, activity);
                kVar = k.f10214a;
            } else {
                kVar = null;
            }
            if (kVar == null) {
                MulticastConsumer multicastConsumer2 = new MulticastConsumer(activity);
                linkedHashMap.put(activity, multicastConsumer2);
                linkedHashMap2.put(zVar, activity);
                multicastConsumer2.b(zVar);
                this.f2366f.put(multicastConsumer2, this.f2363b.b(this.f2362a, p.a(androidx.window.extensions.layout.WindowLayoutInfo.class), activity, new ExtensionWindowLayoutInfoBackend$registerLayoutChangeCallback$1$2$disposableToken$1(multicastConsumer2)));
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // androidx.window.layout.WindowBackend
    public final void b(a aVar) {
        i.e(aVar, "callback");
        ReentrantLock reentrantLock = this.f2364c;
        reentrantLock.lock();
        LinkedHashMap linkedHashMap = this.f2365e;
        try {
            Activity activity = (Activity) linkedHashMap.get(aVar);
            if (activity == null) {
                reentrantLock.unlock();
                return;
            }
            LinkedHashMap linkedHashMap2 = this.d;
            MulticastConsumer multicastConsumer = (MulticastConsumer) linkedHashMap2.get(activity);
            if (multicastConsumer == null) {
                reentrantLock.unlock();
                return;
            }
            ReentrantLock reentrantLock2 = multicastConsumer.f2368b;
            reentrantLock2.lock();
            LinkedHashSet linkedHashSet = multicastConsumer.d;
            try {
                linkedHashSet.remove(aVar);
                reentrantLock2.unlock();
                if (linkedHashSet.isEmpty()) {
                    ConsumerAdapter.Subscription subscription = (ConsumerAdapter.Subscription) this.f2366f.remove(multicastConsumer);
                    if (subscription != null) {
                        subscription.a();
                    }
                    linkedHashMap.remove(aVar);
                    linkedHashMap2.remove(activity);
                }
                reentrantLock.unlock();
            } catch (Throwable th) {
                reentrantLock2.unlock();
                throw th;
            }
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }
}
