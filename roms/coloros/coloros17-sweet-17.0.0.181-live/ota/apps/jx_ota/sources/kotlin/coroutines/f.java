package kotlin.coroutines;

import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
public abstract class f {
    public static g a(g gVar, h key) {
        j.g(key, "key");
        if (j.b(gVar.getKey(), key)) {
            return gVar;
        }
        return null;
    }

    public static i b(g gVar, h key) {
        j.g(key, "key");
        return j.b(gVar.getKey(), key) ? EmptyCoroutineContext.INSTANCE : gVar;
    }

    public static i c(i context, g gVar) {
        j.g(context, "context");
        return context == EmptyCoroutineContext.INSTANCE ? gVar : (i) context.fold(gVar, CoroutineContext$plus$1.INSTANCE);
    }
}
