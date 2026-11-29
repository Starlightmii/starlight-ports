package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public abstract class o2 {
    public static final /* synthetic */ int a = 0;

    static {
        new ThreadLocal();
        new WeakHashMap(0);
    }

    public static Drawable a(Context context, int i) {
        return sc.b().c(context, i);
    }
}
