package t5;

import android.content.Context;
import android.graphics.PorterDuff;
import android.util.SparseArray;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final WeakHashMap f9386c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f9387a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public SparseArray f9388b;

    static {
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        f9386c = new WeakHashMap();
        new LinkedHashMap(0, 0.75f, true);
    }

    public a(Context context) {
        this.f9387a = new WeakReference(context);
    }
}
