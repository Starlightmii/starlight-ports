package androidx.window.layout.util;

import android.content.Context;
import android.view.WindowInsets;
import android.view.WindowManager;
import androidx.core.view.n1;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/window/layout/util/ContextCompatHelperApi30;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroidx/core/view/n1;", "a", "(Landroid/content/Context;)Landroidx/core/view/n1;", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ContextCompatHelperApi30 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ContextCompatHelperApi30 f2570a = new ContextCompatHelperApi30();

    private ContextCompatHelperApi30() {
    }

    public final n1 a(Context context) {
        j.g(context, "context");
        WindowInsets windowInsets = ((WindowManager) context.getSystemService(WindowManager.class)).getCurrentWindowMetrics().getWindowInsets();
        j.f(windowInsets, "context.getSystemService…indowMetrics.windowInsets");
        return n1.f(windowInsets, null);
    }
}
