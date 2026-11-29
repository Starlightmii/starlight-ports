package z2;

import android.content.Context;
import android.graphics.PorterDuff;
import android.util.SparseArray;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final WeakHashMap c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f13711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public SparseArray f13712b;

    static {
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        c = new WeakHashMap();
        new LinkedHashMap(0, 0.75f, true);
    }

    public a(Context context) {
        this.f13711a = new WeakReference(context);
    }
}
