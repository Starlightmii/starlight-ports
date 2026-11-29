package androidx.window.layout.adapter.extensions;

import android.content.Context;
import androidx.core.util.a;
import androidx.window.extensions.core.util.function.Consumer;
import androidx.window.extensions.layout.WindowLayoutInfo;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003¨\u0006\u0004"}, d2 = {"Landroidx/window/layout/adapter/extensions/MulticastConsumer;", "Landroidx/core/util/a;", "Landroidx/window/extensions/layout/WindowLayoutInfo;", "Landroidx/window/extensions/core/util/function/Consumer;", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MulticastConsumer implements a, Consumer<WindowLayoutInfo> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f2544a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ReentrantLock f2545b;
    public androidx.window.layout.WindowLayoutInfo c;
    public final LinkedHashSet d;

    public MulticastConsumer(Context context) {
        j.g(context, "context");
        this.f2544a = context;
        this.f2545b = new ReentrantLock();
        this.d = new LinkedHashSet();
    }

    @Override // androidx.core.util.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void accept(WindowLayoutInfo value) {
        j.g(value, "value");
        ReentrantLock reentrantLock = this.f2545b;
        reentrantLock.lock();
        try {
            ExtensionsWindowLayoutInfoAdapter extensionsWindowLayoutInfoAdapter = ExtensionsWindowLayoutInfoAdapter.f2543a;
            Context context = this.f2544a;
            extensionsWindowLayoutInfoAdapter.getClass();
            this.c = ExtensionsWindowLayoutInfoAdapter.b(context, value);
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                ((a) it.next()).accept(this.c);
            }
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void b(a aVar) {
        ReentrantLock reentrantLock = this.f2545b;
        reentrantLock.lock();
        try {
            androidx.window.layout.WindowLayoutInfo windowLayoutInfo = this.c;
            if (windowLayoutInfo != null) {
                aVar.accept(windowLayoutInfo);
            }
            this.d.add(aVar);
        } finally {
            reentrantLock.unlock();
        }
    }

    public final boolean c() {
        return this.d.isEmpty();
    }

    public final void d(a listener) {
        j.g(listener, "listener");
        ReentrantLock reentrantLock = this.f2545b;
        reentrantLock.lock();
        try {
            this.d.remove(listener);
        } finally {
            reentrantLock.unlock();
        }
    }
}
