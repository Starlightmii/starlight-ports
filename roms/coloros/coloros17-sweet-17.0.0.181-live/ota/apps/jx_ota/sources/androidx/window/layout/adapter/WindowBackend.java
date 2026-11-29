package androidx.window.layout.adapter;

import android.content.Context;
import androidx.core.util.a;
import java.util.concurrent.Executor;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b`\u0018\u00002\u00020\u0001ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0002À\u0006\u0001"}, d2 = {"Landroidx/window/layout/adapter/WindowBackend;", "", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface WindowBackend {
    void a(a aVar);

    void b(Context context, Executor executor, a aVar);
}
