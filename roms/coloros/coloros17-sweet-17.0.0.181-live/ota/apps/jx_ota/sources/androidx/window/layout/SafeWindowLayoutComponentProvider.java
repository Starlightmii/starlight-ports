package androidx.window.layout;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import androidx.window.SafeWindowExtensionsProvider;
import androidx.window.core.ConsumerAdapter;
import androidx.window.core.ExtensionsUtil;
import androidx.window.extensions.WindowExtensionsProvider;
import androidx.window.extensions.core.util.function.Consumer;
import androidx.window.extensions.layout.WindowLayoutComponent;
import androidx.window.reflection.ReflectionUtils;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import kotlin.Metadata;
import kotlin.jvm.internal.e;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/window/layout/SafeWindowLayoutComponentProvider;", "", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SafeWindowLayoutComponentProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ClassLoader f2522a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConsumerAdapter f2523b;
    public final SafeWindowExtensionsProvider c;

    public SafeWindowLayoutComponentProvider(ClassLoader classLoader, ConsumerAdapter consumerAdapter) {
        this.f2522a = classLoader;
        this.f2523b = consumerAdapter;
        this.c = new SafeWindowExtensionsProvider(classLoader);
    }

    public final WindowLayoutComponent a() {
        boolean zB = false;
        if (this.c.a() && ReflectionUtils.c("WindowExtensions#getWindowLayoutComponent is not valid", new sf.a() { // from class: androidx.window.layout.SafeWindowLayoutComponentProvider$isWindowLayoutProviderValid$1
            {
                super(0);
            }

            @Override // sf.a
            /* JADX INFO: renamed from: invoke */
            public final Boolean mo43invoke() throws NoSuchMethodException, ClassNotFoundException {
                Class<?> clsLoadClass = this.this$0.c.f2416a.loadClass("androidx.window.extensions.WindowExtensions");
                j.f(clsLoadClass, "loader.loadClass(WindowE….WINDOW_EXTENSIONS_CLASS)");
                Method getWindowLayoutComponentMethod = clsLoadClass.getMethod("getWindowLayoutComponent", null);
                Class<?> clsLoadClass2 = this.this$0.f2522a.loadClass("androidx.window.extensions.layout.WindowLayoutComponent");
                j.f(clsLoadClass2, "loader.loadClass(WINDOW_LAYOUT_COMPONENT_CLASS)");
                ReflectionUtils reflectionUtils = ReflectionUtils.f2571a;
                j.f(getWindowLayoutComponentMethod, "getWindowLayoutComponentMethod");
                reflectionUtils.getClass();
                return Boolean.valueOf(Modifier.isPublic(getWindowLayoutComponentMethod.getModifiers()) && ReflectionUtils.a(clsLoadClass2, getWindowLayoutComponentMethod));
            }
        }) && ReflectionUtils.c("FoldingFeature class is not valid", new sf.a() { // from class: androidx.window.layout.SafeWindowLayoutComponentProvider$isFoldingFeatureValid$1
            {
                super(0);
            }

            /* JADX WARN: Code duplicated, block: B:15:0x0078  */
            @Override // sf.a
            /* JADX INFO: renamed from: invoke */
            public final Boolean mo43invoke() throws NoSuchMethodException, ClassNotFoundException {
                boolean z10;
                Class<?> clsLoadClass = this.this$0.f2522a.loadClass("androidx.window.extensions.layout.FoldingFeature");
                j.f(clsLoadClass, "loader.loadClass(FOLDING_FEATURE_CLASS)");
                Method getBoundsMethod = clsLoadClass.getMethod("getBounds", null);
                Method getTypeMethod = clsLoadClass.getMethod("getType", null);
                Method getStateMethod = clsLoadClass.getMethod("getState", null);
                ReflectionUtils reflectionUtils = ReflectionUtils.f2571a;
                j.f(getBoundsMethod, "getBoundsMethod");
                e eVarA = l.a(Rect.class);
                reflectionUtils.getClass();
                if (ReflectionUtils.b(getBoundsMethod, eVarA) && Modifier.isPublic(getBoundsMethod.getModifiers())) {
                    j.f(getTypeMethod, "getTypeMethod");
                    Class cls = Integer.TYPE;
                    if (ReflectionUtils.b(getTypeMethod, l.a(cls)) && Modifier.isPublic(getTypeMethod.getModifiers())) {
                        j.f(getStateMethod, "getStateMethod");
                        if (ReflectionUtils.b(getStateMethod, l.a(cls)) && Modifier.isPublic(getStateMethod.getModifiers())) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                    } else {
                        z10 = false;
                    }
                } else {
                    z10 = false;
                }
                return Boolean.valueOf(z10);
            }
        })) {
            ExtensionsUtil.f2452a.getClass();
            int iA = ExtensionsUtil.a();
            if (iA == 1) {
                zB = b();
            } else if (2 <= iA && iA <= Integer.MAX_VALUE && b()) {
                if (ReflectionUtils.c("WindowLayoutComponent#addWindowLayoutInfoListener(" + Context.class.getName() + ", androidx.window.extensions.core.util.function.Consumer) is not valid", new sf.a() { // from class: androidx.window.layout.SafeWindowLayoutComponentProvider$isMethodWindowLayoutInfoListenerWindowConsumerValid$1
                    {
                        super(0);
                    }

                    /* JADX WARN: Code duplicated, block: B:7:0x004c  */
                    @Override // sf.a
                    /* JADX INFO: renamed from: invoke */
                    public final Boolean mo43invoke() throws NoSuchMethodException, ClassNotFoundException {
                        boolean z10;
                        Class<?> clsLoadClass = this.this$0.f2522a.loadClass("androidx.window.extensions.layout.WindowLayoutComponent");
                        j.f(clsLoadClass, "loader.loadClass(WINDOW_LAYOUT_COMPONENT_CLASS)");
                        Method addListenerMethod = clsLoadClass.getMethod("addWindowLayoutInfoListener", Context.class, Consumer.class);
                        Method removeListenerMethod = clsLoadClass.getMethod("removeWindowLayoutInfoListener", Consumer.class);
                        ReflectionUtils reflectionUtils = ReflectionUtils.f2571a;
                        j.f(addListenerMethod, "addListenerMethod");
                        reflectionUtils.getClass();
                        if (Modifier.isPublic(addListenerMethod.getModifiers())) {
                            j.f(removeListenerMethod, "removeListenerMethod");
                            if (Modifier.isPublic(removeListenerMethod.getModifiers())) {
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
                    zB = true;
                }
            }
        }
        if (!zB) {
            return null;
        }
        try {
            return WindowExtensionsProvider.getWindowExtensions().getWindowLayoutComponent();
        } catch (UnsupportedOperationException unused) {
            return null;
        }
    }

    public final boolean b() {
        return ReflectionUtils.c("WindowLayoutComponent#addWindowLayoutInfoListener(" + Activity.class.getName() + ", java.util.function.Consumer) is not valid", new sf.a() { // from class: androidx.window.layout.SafeWindowLayoutComponentProvider$isMethodWindowLayoutInfoListenerJavaConsumerValid$1
            {
                super(0);
            }

            /* JADX WARN: Code duplicated, block: B:14:0x0059  */
            @Override // sf.a
            /* JADX INFO: renamed from: invoke */
            public final Boolean mo43invoke() throws NoSuchMethodException, ClassNotFoundException {
                Class clsC;
                boolean z10;
                try {
                    clsC = this.this$0.f2523b.c();
                } catch (ClassNotFoundException unused) {
                    clsC = null;
                }
                if (clsC == null) {
                    return Boolean.FALSE;
                }
                Class<?> clsLoadClass = this.this$0.f2522a.loadClass("androidx.window.extensions.layout.WindowLayoutComponent");
                j.f(clsLoadClass, "loader.loadClass(WINDOW_LAYOUT_COMPONENT_CLASS)");
                Method addListenerMethod = clsLoadClass.getMethod("addWindowLayoutInfoListener", Activity.class, clsC);
                Method removeListenerMethod = clsLoadClass.getMethod("removeWindowLayoutInfoListener", clsC);
                ReflectionUtils reflectionUtils = ReflectionUtils.f2571a;
                j.f(addListenerMethod, "addListenerMethod");
                reflectionUtils.getClass();
                if (Modifier.isPublic(addListenerMethod.getModifiers())) {
                    j.f(removeListenerMethod, "removeListenerMethod");
                    if (Modifier.isPublic(removeListenerMethod.getModifiers())) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                } else {
                    z10 = false;
                }
                return Boolean.valueOf(z10);
            }
        });
    }
}
