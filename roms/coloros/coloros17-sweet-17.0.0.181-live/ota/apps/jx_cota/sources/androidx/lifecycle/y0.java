package androidx.lifecycle;

/* JADX INFO: loaded from: classes.dex */
public interface y0 {
    default v0 f(Class cls) {
        throw new UnsupportedOperationException("Factory.create(String) is unsupported.  This Factory requires `CreationExtras` to be passed into `create` method.");
    }

    default v0 o(Class cls, w0.c cVar) {
        return f(cls);
    }
}
