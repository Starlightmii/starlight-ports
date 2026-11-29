package androidx.appcompat.widget;

import android.content.Context;
import android.content.ContextWrapper;

/* JADX INFO: loaded from: classes.dex */
public abstract class k3 extends ContextWrapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f804a = null;

    public static void a(Context context) {
        if (context.getResources() instanceof m3) {
            return;
        }
        context.getResources();
        int i9 = a4.f695a;
    }
}
