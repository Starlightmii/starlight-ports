package androidx.window.embedding;

import android.util.Log;
import androidx.window.core.ConsumerAdapter;
import androidx.window.core.ExperimentalWindowApi;
import androidx.window.extensions.embedding.ActivityEmbeddingComponent;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.locks.ReentrantLock;
import ka.e;
import ka.p;

/* JADX INFO: loaded from: classes.dex */
@ExperimentalWindowApi
public final class ExtensionEmbeddingBackend implements EmbeddingBackend {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile ExtensionEmbeddingBackend f2351c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CopyOnWriteArrayList f2352a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Companion f2350b = new Companion(0);
    public static final ReentrantLock d = new ReentrantLock();

    public static final class Companion {
        public /* synthetic */ Companion(int i7) {
            this();
        }

        public static EmbeddingCompat a() {
            ClassLoader classLoader;
            EmbeddingCompat embeddingCompat = null;
            try {
                EmbeddingCompat.d.getClass();
                Integer numB = EmbeddingCompat.Companion.b();
                if (numB != null && numB.intValue() >= 1 && EmbeddingCompat.Companion.c() && (classLoader = EmbeddingBackend.class.getClassLoader()) != null) {
                    embeddingCompat = new EmbeddingCompat(EmbeddingCompat.Companion.a(), new EmbeddingAdapter(), new ConsumerAdapter(classLoader));
                }
            } catch (Throwable th) {
                Log.d("EmbeddingBackend", "Failed to load embedding extension: " + th);
            }
            if (embeddingCompat == null) {
                Log.d("EmbeddingBackend", "No supported embedding extension found");
            }
            return embeddingCompat;
        }

        private Companion() {
        }
    }

    public final class EmbeddingCallbackImpl implements EmbeddingInterfaceCompat.EmbeddingCallbackInterface {
        public EmbeddingCallbackImpl() {
        }
    }

    public static final class SplitListenerWrapper {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ArrayList f2354a;
    }

    public ExtensionEmbeddingBackend(EmbeddingCompat embeddingCompat) throws IllegalAccessException, InvocationTargetException {
        EmbeddingCallbackImpl embeddingCallbackImpl = new EmbeddingCallbackImpl();
        this.f2352a = new CopyOnWriteArrayList();
        if (embeddingCompat != null) {
            ActivityEmbeddingComponent activityEmbeddingComponent = embeddingCompat.f2345a;
            e eVarA = p.a(List.class);
            EmbeddingCompat$setEmbeddingCallback$1 embeddingCompat$setEmbeddingCallback$1 = new EmbeddingCompat$setEmbeddingCallback$1(embeddingCallbackImpl, embeddingCompat);
            ConsumerAdapter consumerAdapter = embeddingCompat.f2347c;
            activityEmbeddingComponent.getClass().getMethod("setSplitInfoCallback", consumerAdapter.c()).invoke(activityEmbeddingComponent, consumerAdapter.a(eVarA, embeddingCompat$setEmbeddingCallback$1));
        }
        new CopyOnWriteArraySet();
    }
}
