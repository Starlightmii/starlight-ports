package androidx.window.embedding;

import androidx.window.core.ExperimentalWindowApi;
import java.util.concurrent.locks.ReentrantLock;
import ka.i;

/* JADX INFO: loaded from: classes.dex */
@ExperimentalWindowApi
public final class SplitController {

    public static final class Companion {
        public /* synthetic */ Companion(int i7) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
        new ReentrantLock();
    }

    private SplitController() {
        ExtensionEmbeddingBackend.f2350b.getClass();
        if (ExtensionEmbeddingBackend.f2351c == null) {
            ReentrantLock reentrantLock = ExtensionEmbeddingBackend.d;
            reentrantLock.lock();
            try {
                if (ExtensionEmbeddingBackend.f2351c == null) {
                    ExtensionEmbeddingBackend.f2351c = new ExtensionEmbeddingBackend(ExtensionEmbeddingBackend.Companion.a());
                }
                reentrantLock.unlock();
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
        i.b(ExtensionEmbeddingBackend.f2351c);
    }
}
