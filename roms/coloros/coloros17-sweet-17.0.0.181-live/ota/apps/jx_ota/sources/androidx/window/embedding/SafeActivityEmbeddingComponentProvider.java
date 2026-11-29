package androidx.window.embedding;

import android.app.Activity;
import androidx.window.SafeWindowExtensionsProvider;
import androidx.window.core.ConsumerAdapter;
import androidx.window.core.ExtensionsUtil;
import androidx.window.extensions.WindowExtensions;
import androidx.window.extensions.core.util.function.Consumer;
import androidx.window.extensions.core.util.function.Function;
import androidx.window.extensions.embedding.ActivityEmbeddingComponent;
import androidx.window.reflection.ReflectionUtils;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/window/embedding/SafeActivityEmbeddingComponentProvider;", "", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SafeActivityEmbeddingComponentProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ClassLoader f2490a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConsumerAdapter f2491b;
    public final WindowExtensions c;
    public final SafeWindowExtensionsProvider d;

    public SafeActivityEmbeddingComponentProvider(ClassLoader classLoader, ConsumerAdapter consumerAdapter, WindowExtensions windowExtensions) {
        this.f2490a = classLoader;
        this.f2491b = consumerAdapter;
        this.c = windowExtensions;
        this.d = new SafeWindowExtensionsProvider(classLoader);
    }

    public static final Class a(SafeActivityEmbeddingComponentProvider safeActivityEmbeddingComponentProvider) throws ClassNotFoundException {
        Class<?> clsLoadClass = safeActivityEmbeddingComponentProvider.f2490a.loadClass("androidx.window.extensions.embedding.ActivityEmbeddingComponent");
        j.f(clsLoadClass, "loader.loadClass(ACTIVIT…MBEDDING_COMPONENT_CLASS)");
        return clsLoadClass;
    }

    public final ActivityEmbeddingComponent b() {
        boolean zC = false;
        if (this.d.a() && ReflectionUtils.c("WindowExtensions#getActivityEmbeddingComponent is not valid", new sf.a() { // from class: androidx.window.embedding.SafeActivityEmbeddingComponentProvider$isActivityEmbeddingComponentValid$1
            {
                super(0);
            }

            @Override // sf.a
            /* JADX INFO: renamed from: invoke */
            public final Boolean mo43invoke() throws NoSuchMethodException, ClassNotFoundException {
                Class<?> clsLoadClass = this.this$0.d.f2416a.loadClass("androidx.window.extensions.WindowExtensions");
                j.f(clsLoadClass, "loader.loadClass(WindowE….WINDOW_EXTENSIONS_CLASS)");
                Method getActivityEmbeddingComponentMethod = clsLoadClass.getMethod("getActivityEmbeddingComponent", null);
                Class clsA = SafeActivityEmbeddingComponentProvider.a(this.this$0);
                ReflectionUtils reflectionUtils = ReflectionUtils.f2571a;
                j.f(getActivityEmbeddingComponentMethod, "getActivityEmbeddingComponentMethod");
                reflectionUtils.getClass();
                return Boolean.valueOf(Modifier.isPublic(getActivityEmbeddingComponentMethod.getModifiers()) && ReflectionUtils.a(clsA, getActivityEmbeddingComponentMethod));
            }
        })) {
            ExtensionsUtil.f2452a.getClass();
            int iA = ExtensionsUtil.a();
            if (iA == 1) {
                zC = c();
            } else if (2 <= iA && iA <= Integer.MAX_VALUE && c() && ReflectionUtils.c("ActivityEmbeddingComponent#setSplitInfoCallback is not valid", new sf.a() { // from class: androidx.window.embedding.SafeActivityEmbeddingComponentProvider$isMethodSetSplitInfoCallbackWindowConsumerValid$1
                {
                    super(0);
                }

                @Override // sf.a
                /* JADX INFO: renamed from: invoke */
                public final Boolean mo43invoke() throws NoSuchMethodException {
                    Method setSplitInfoCallbackMethod = SafeActivityEmbeddingComponentProvider.a(this.this$0).getMethod("setSplitInfoCallback", Consumer.class);
                    ReflectionUtils reflectionUtils = ReflectionUtils.f2571a;
                    j.f(setSplitInfoCallbackMethod, "setSplitInfoCallbackMethod");
                    reflectionUtils.getClass();
                    return Boolean.valueOf(Modifier.isPublic(setSplitInfoCallbackMethod.getModifiers()));
                }
            }) && ReflectionUtils.c("ActivityEmbeddingComponent#clearSplitInfoCallback is not valid", new sf.a() { // from class: androidx.window.embedding.SafeActivityEmbeddingComponentProvider$isMethodClearSplitInfoCallbackValid$1
                {
                    super(0);
                }

                @Override // sf.a
                /* JADX INFO: renamed from: invoke */
                public final Boolean mo43invoke() throws NoSuchMethodException {
                    Method clearSplitInfoCallbackMethod = SafeActivityEmbeddingComponentProvider.a(this.this$0).getMethod("clearSplitInfoCallback", null);
                    ReflectionUtils reflectionUtils = ReflectionUtils.f2571a;
                    j.f(clearSplitInfoCallbackMethod, "clearSplitInfoCallbackMethod");
                    reflectionUtils.getClass();
                    return Boolean.valueOf(Modifier.isPublic(clearSplitInfoCallbackMethod.getModifiers()));
                }
            }) && ReflectionUtils.c("ActivityEmbeddingComponent#setSplitAttributesCalculator is not valid", new sf.a() { // from class: androidx.window.embedding.SafeActivityEmbeddingComponentProvider$isMethodSplitAttributesCalculatorValid$1
                {
                    super(0);
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0044  */
                @Override // sf.a
                /* JADX INFO: renamed from: invoke */
                public final Boolean mo43invoke() throws NoSuchMethodException {
                    boolean z10;
                    Method setSplitAttributesCalculatorMethod = SafeActivityEmbeddingComponentProvider.a(this.this$0).getMethod("setSplitAttributesCalculator", Function.class);
                    Method clearSplitAttributesCalculatorMethod = SafeActivityEmbeddingComponentProvider.a(this.this$0).getMethod("clearSplitAttributesCalculator", null);
                    ReflectionUtils reflectionUtils = ReflectionUtils.f2571a;
                    j.f(setSplitAttributesCalculatorMethod, "setSplitAttributesCalculatorMethod");
                    reflectionUtils.getClass();
                    if (Modifier.isPublic(setSplitAttributesCalculatorMethod.getModifiers())) {
                        j.f(clearSplitAttributesCalculatorMethod, "clearSplitAttributesCalculatorMethod");
                        if (Modifier.isPublic(clearSplitAttributesCalculatorMethod.getModifiers())) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                    } else {
                        z10 = false;
                    }
                    return Boolean.valueOf(z10);
                }
            })) {
                zC = true;
            }
        }
        if (!zC) {
            return null;
        }
        try {
            return this.c.getActivityEmbeddingComponent();
        } catch (UnsupportedOperationException unused) {
            return null;
        }
    }

    public final boolean c() {
        return ReflectionUtils.c("ActivityEmbeddingComponent#setEmbeddingRules is not valid", new sf.a() { // from class: androidx.window.embedding.SafeActivityEmbeddingComponentProvider$isMethodSetEmbeddingRulesValid$1
            {
                super(0);
            }

            @Override // sf.a
            /* JADX INFO: renamed from: invoke */
            public final Boolean mo43invoke() throws NoSuchMethodException {
                Method setEmbeddingRulesMethod = SafeActivityEmbeddingComponentProvider.a(this.this$0).getMethod("setEmbeddingRules", Set.class);
                ReflectionUtils reflectionUtils = ReflectionUtils.f2571a;
                j.f(setEmbeddingRulesMethod, "setEmbeddingRulesMethod");
                reflectionUtils.getClass();
                return Boolean.valueOf(Modifier.isPublic(setEmbeddingRulesMethod.getModifiers()));
            }
        }) && ReflectionUtils.c("ActivityEmbeddingComponent#isActivityEmbedded is not valid", new sf.a() { // from class: androidx.window.embedding.SafeActivityEmbeddingComponentProvider$isMethodIsActivityEmbeddedValid$1
            {
                super(0);
            }

            @Override // sf.a
            /* JADX INFO: renamed from: invoke */
            public final Boolean mo43invoke() throws NoSuchMethodException {
                Method isActivityEmbeddedMethod = SafeActivityEmbeddingComponentProvider.a(this.this$0).getMethod("isActivityEmbedded", Activity.class);
                ReflectionUtils reflectionUtils = ReflectionUtils.f2571a;
                j.f(isActivityEmbeddedMethod, "isActivityEmbeddedMethod");
                reflectionUtils.getClass();
                return Boolean.valueOf(Modifier.isPublic(isActivityEmbeddedMethod.getModifiers()) && ReflectionUtils.a(Boolean.TYPE, isActivityEmbeddedMethod));
            }
        }) && ReflectionUtils.c("ActivityEmbeddingComponent#setSplitInfoCallback is not valid", new sf.a() { // from class: androidx.window.embedding.SafeActivityEmbeddingComponentProvider$isMethodSetSplitInfoCallbackJavaConsumerValid$1
            {
                super(0);
            }

            @Override // sf.a
            /* JADX INFO: renamed from: invoke */
            public final Boolean mo43invoke() throws NoSuchMethodException {
                Class clsC;
                try {
                    clsC = this.this$0.f2491b.c();
                } catch (ClassNotFoundException unused) {
                    clsC = null;
                }
                if (clsC == null) {
                    return Boolean.FALSE;
                }
                Method setSplitInfoCallbackMethod = SafeActivityEmbeddingComponentProvider.a(this.this$0).getMethod("setSplitInfoCallback", clsC);
                ReflectionUtils reflectionUtils = ReflectionUtils.f2571a;
                j.f(setSplitInfoCallbackMethod, "setSplitInfoCallbackMethod");
                reflectionUtils.getClass();
                return Boolean.valueOf(Modifier.isPublic(setSplitInfoCallbackMethod.getModifiers()));
            }
        });
    }
}
