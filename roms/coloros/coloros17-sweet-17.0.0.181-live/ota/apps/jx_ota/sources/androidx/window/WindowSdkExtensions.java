package androidx.window;

import androidx.window.core.ExtensionsUtil;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Landroidx/window/WindowSdkExtensions;", "", "<init>", "()V", "Companion", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class WindowSdkExtensions {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Companion f2417b = new Companion(0);
    public static final WindowSdkExtensionsDecorator c = EmptyDecoratorWindowSdk.f2415a;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2418a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/window/WindowSdkExtensions$Companion;", "", "<init>", "()V", "Landroidx/window/WindowSdkExtensionsDecorator;", "decorator", "Landroidx/window/WindowSdkExtensionsDecorator;", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i9) {
            this();
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [androidx.window.WindowSdkExtensions$Companion$getInstance$1] */
        public static WindowSdkExtensions$Companion$getInstance$1 a() {
            WindowSdkExtensionsDecorator windowSdkExtensionsDecorator = WindowSdkExtensions.c;
            ?? r1 = new WindowSdkExtensions() { // from class: androidx.window.WindowSdkExtensions$Companion$getInstance$1
            };
            ((EmptyDecoratorWindowSdk) windowSdkExtensionsDecorator).getClass();
            return r1;
        }

        private Companion() {
        }
    }

    public WindowSdkExtensions() {
        ExtensionsUtil.f2452a.getClass();
        this.f2418a = ExtensionsUtil.a();
    }
}
