package androidx.window.embedding;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;
import androidx.window.core.BuildConfig;
import androidx.window.core.ConsumerAdapter;
import androidx.window.core.ExtensionsUtil;
import androidx.window.core.PredicateAdapter;
import androidx.window.core.VerificationMode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.locks.ReentrantLock;
import k.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006¨\u0006\u0007"}, d2 = {"Landroidx/window/embedding/ExtensionEmbeddingBackend;", "Landroidx/window/embedding/EmbeddingBackend;", "Api31Impl", "Companion", "EmbeddingCallbackImpl", "RuleTracker", "SplitListenerWrapper", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ExtensionEmbeddingBackend implements EmbeddingBackend {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static volatile ExtensionEmbeddingBackend f2482g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f2484b;
    public final EmbeddingCompat c;
    public final CopyOnWriteArrayList d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Lazy f2485e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Companion f2481f = new Companion(0);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ReentrantLock f2483h = new ReentrantLock();

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/window/embedding/ExtensionEmbeddingBackend$Api31Impl;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroidx/window/embedding/SplitController$SplitSupportStatus;", "a", "(Landroid/content/Context;)Landroidx/window/embedding/SplitController$SplitSupportStatus;", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Api31Impl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Api31Impl f2486a = new Api31Impl();

        private Api31Impl() {
        }

        public final SplitController.SplitSupportStatus a(Context context) {
            j.g(context, "context");
            try {
                PackageManager.Property property = context.getPackageManager().getProperty("android.window.PROPERTY_ACTIVITY_EMBEDDING_SPLITS_ENABLED", context.getPackageName());
                j.f(property, "try {\n                co…OT_DECLARED\n            }");
                if (property.isBoolean()) {
                    return property.getBoolean() ? SplitController.SplitSupportStatus.f2505b : SplitController.SplitSupportStatus.c;
                }
                BuildConfig.f2445a.getClass();
                if (BuildConfig.f2446b == VerificationMode.LOG) {
                    Log.w("EmbeddingBackend", "android.window.PROPERTY_ACTIVITY_EMBEDDING_SPLITS_ENABLED must have a boolean value");
                }
                return SplitController.SplitSupportStatus.d;
            } catch (PackageManager.NameNotFoundException unused) {
                BuildConfig.f2445a.getClass();
                if (BuildConfig.f2446b == VerificationMode.LOG) {
                    Log.w("EmbeddingBackend", "android.window.PROPERTY_ACTIVITY_EMBEDDING_SPLITS_ENABLED must be set and enabled in AndroidManifest.xml to use splits APIs.");
                }
                return SplitController.SplitSupportStatus.d;
            } catch (Exception e3) {
                BuildConfig.f2445a.getClass();
                if (BuildConfig.f2446b == VerificationMode.LOG) {
                    Log.e("EmbeddingBackend", "PackageManager.getProperty is not supported", e3);
                }
                return SplitController.SplitSupportStatus.d;
            }
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/window/embedding/ExtensionEmbeddingBackend$Companion;", "", "<init>", "()V", "", "TAG", "Ljava/lang/String;", "Landroidx/window/embedding/ExtensionEmbeddingBackend;", "globalInstance", "Landroidx/window/embedding/ExtensionEmbeddingBackend;", "Ljava/util/concurrent/locks/ReentrantLock;", "globalLock", "Ljava/util/concurrent/locks/ReentrantLock;", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i9) {
            this();
        }

        public static EmbeddingCompat a(Context context) {
            ClassLoader classLoader;
            EmbeddingCompat embeddingCompat = null;
            try {
                ExtensionsUtil.f2452a.getClass();
                if (ExtensionsUtil.a() >= 1) {
                    EmbeddingCompat.d.getClass();
                    if (EmbeddingCompat.Companion.c() && (classLoader = EmbeddingBackend.class.getClassLoader()) != null) {
                        embeddingCompat = new EmbeddingCompat(EmbeddingCompat.Companion.a(), new EmbeddingAdapter(new PredicateAdapter()), new ConsumerAdapter(classLoader), context);
                    }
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

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0080\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/window/embedding/ExtensionEmbeddingBackend$EmbeddingCallbackImpl;", "Landroidx/window/embedding/EmbeddingInterfaceCompat$EmbeddingCallbackInterface;", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class EmbeddingCallbackImpl implements EmbeddingInterfaceCompat.EmbeddingCallbackInterface {
        public EmbeddingCallbackImpl() {
        }

        @Override // androidx.window.embedding.EmbeddingInterfaceCompat.EmbeddingCallbackInterface
        public final void a(ArrayList arrayList) {
            for (SplitListenerWrapper splitListenerWrapper : ExtensionEmbeddingBackend.this.d) {
                splitListenerWrapper.getClass();
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                if (it.hasNext()) {
                    ((SplitInfo) it.next()).getClass();
                    throw null;
                }
                if (!arrayList2.equals(splitListenerWrapper.f2488a)) {
                    splitListenerWrapper.f2488a = arrayList2;
                    throw null;
                }
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/window/embedding/ExtensionEmbeddingBackend$RuleTracker;", "", "<init>", "()V", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class RuleTracker {
        public RuleTracker() {
            new c(0);
            new HashMap();
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/window/embedding/ExtensionEmbeddingBackend$SplitListenerWrapper;", "", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class SplitListenerWrapper {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ArrayList f2488a;
    }

    public ExtensionEmbeddingBackend(Context context, EmbeddingCompat embeddingCompat) {
        this.f2484b = context;
        this.c = embeddingCompat;
        EmbeddingCallbackImpl embeddingCallbackImpl = new EmbeddingCallbackImpl();
        this.d = new CopyOnWriteArrayList();
        if (embeddingCompat != null) {
            embeddingCompat.c(embeddingCallbackImpl);
        }
        new RuleTracker();
        this.f2485e = LazyKt.lazy(new sf.a() { // from class: androidx.window.embedding.ExtensionEmbeddingBackend$splitSupportStatus$2
            {
                super(0);
            }

            @Override // sf.a
            /* JADX INFO: renamed from: invoke */
            public final SplitController.SplitSupportStatus mo43invoke() {
                ExtensionEmbeddingBackend extensionEmbeddingBackend = this.this$0;
                return extensionEmbeddingBackend.c != null ? ExtensionEmbeddingBackend.Api31Impl.f2486a.a(extensionEmbeddingBackend.f2484b) : SplitController.SplitSupportStatus.c;
            }
        });
    }

    @Override // androidx.window.embedding.EmbeddingBackend
    public final boolean a(Activity activity) {
        EmbeddingCompat embeddingCompat = this.c;
        if (embeddingCompat != null) {
            return embeddingCompat.b(activity);
        }
        return false;
    }
}
