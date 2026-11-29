package androidx.window.embedding;

import android.app.Activity;
import android.content.Context;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/window/embedding/ActivityEmbeddingController;", "", "Companion", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ActivityEmbeddingController {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Companion f2467b = new Companion(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EmbeddingBackend f2468a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/window/embedding/ActivityEmbeddingController$Companion;", "", "<init>", "()V", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i9) {
            this();
        }

        private Companion() {
        }
    }

    public ActivityEmbeddingController(EmbeddingBackend backend) {
        j.g(backend, "backend");
        this.f2468a = backend;
    }

    public static final ActivityEmbeddingController a(Activity activity) {
        f2467b.getClass();
        EmbeddingBackend.f2476a.getClass();
        sf.b bVar = EmbeddingBackend.Companion.f2478b;
        ExtensionEmbeddingBackend.f2481f.getClass();
        if (ExtensionEmbeddingBackend.f2482g == null) {
            ReentrantLock reentrantLock = ExtensionEmbeddingBackend.f2483h;
            reentrantLock.lock();
            try {
                if (ExtensionEmbeddingBackend.f2482g == null) {
                    Context applicationContext = activity.getApplicationContext();
                    j.f(applicationContext, "applicationContext");
                    ExtensionEmbeddingBackend.f2482g = new ExtensionEmbeddingBackend(applicationContext, ExtensionEmbeddingBackend.Companion.a(applicationContext));
                }
                reentrantLock.unlock();
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
        ExtensionEmbeddingBackend extensionEmbeddingBackend = ExtensionEmbeddingBackend.f2482g;
        j.d(extensionEmbeddingBackend);
        return new ActivityEmbeddingController((EmbeddingBackend) bVar.invoke(extensionEmbeddingBackend));
    }
}
