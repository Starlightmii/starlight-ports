package androidx.lifecycle;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
public class w0 implements y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final w0 f1756a = new w0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final w0 f1757b = new w0();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static w0 f1758c;

    @Override // androidx.lifecycle.y0
    public v0 f(Class cls) throws InvocationTargetException {
        try {
            Object objNewInstance = cls.getDeclaredConstructor(null).newInstance(null);
            ka.i.d(objNewInstance, "{\n                modelC…wInstance()\n            }");
            return (v0) objNewInstance;
        } catch (IllegalAccessException e10) {
            throw new RuntimeException("Cannot create an instance of " + cls, e10);
        } catch (InstantiationException e11) {
            throw new RuntimeException("Cannot create an instance of " + cls, e11);
        } catch (NoSuchMethodException e12) {
            throw new RuntimeException("Cannot create an instance of " + cls, e12);
        }
    }
}
