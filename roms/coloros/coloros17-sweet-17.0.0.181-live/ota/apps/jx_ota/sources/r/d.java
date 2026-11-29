package r;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    public static int a(Context context, int i9) {
        return context.getColor(i9);
    }

    public static <T> T b(Context context, Class<T> cls) {
        return (T) context.getSystemService(cls);
    }

    public static String c(Context context, Class<?> cls) {
        return context.getSystemServiceName(cls);
    }
}
