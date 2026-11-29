package df;

import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.view.k;
import com.customer.feedback.sdk.util.LogUtil;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {
    public static final OnBackInvokedCallback a(Runnable runnable) {
        j.g(runnable, "runnable");
        return new k(runnable, 1);
    }

    public static final void b(Object obj, int i9, Object obj2) {
        LogUtil.d("OnBackInvokedImpl", "registerOnBackInvokedCallback: " + obj2);
        OnBackInvokedDispatcher onBackInvokedDispatcher = obj instanceof OnBackInvokedDispatcher ? (OnBackInvokedDispatcher) obj : null;
        OnBackInvokedCallback onBackInvokedCallback = obj2 instanceof OnBackInvokedCallback ? (OnBackInvokedCallback) obj2 : null;
        if (onBackInvokedCallback == null || onBackInvokedDispatcher == null) {
            return;
        }
        onBackInvokedDispatcher.registerOnBackInvokedCallback(i9, onBackInvokedCallback);
    }

    public static final void c(Object obj, Object obj2) {
        LogUtil.d("OnBackInvokedImpl", "unregisterOnBackInvokedCallback: " + obj2);
        OnBackInvokedDispatcher onBackInvokedDispatcher = obj instanceof OnBackInvokedDispatcher ? (OnBackInvokedDispatcher) obj : null;
        OnBackInvokedCallback onBackInvokedCallback = obj2 instanceof OnBackInvokedCallback ? (OnBackInvokedCallback) obj2 : null;
        if (onBackInvokedCallback == null || onBackInvokedDispatcher == null) {
            return;
        }
        onBackInvokedDispatcher.unregisterOnBackInvokedCallback(onBackInvokedCallback);
    }
}
