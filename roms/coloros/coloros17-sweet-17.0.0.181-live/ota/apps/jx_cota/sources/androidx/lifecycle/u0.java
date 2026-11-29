package androidx.lifecycle;

import android.app.Application;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f1742a = x9.j.z(new Class[]{Application.class, o0.class});

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final List f1743b = t2.d.n(o0.class);

    public static final Constructor a(Class cls, List list) {
        ka.i.e(list, "signature");
        Constructor<?>[] constructors = cls.getConstructors();
        ka.i.d(constructors, "modelClass.constructors");
        for (Constructor<?> constructor : constructors) {
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            ka.i.d(parameterTypes, "constructor.parameterTypes");
            List listJ = x9.j.J(parameterTypes);
            if (list.equals(listJ)) {
                return constructor;
            }
            if (list.size() == listJ.size() && listJ.containsAll(list)) {
                throw new UnsupportedOperationException("Class " + cls.getSimpleName() + " must have parameters in the proper order: " + list);
            }
        }
        return null;
    }

    public static final v0 b(Class cls, Constructor constructor, Object... objArr) {
        try {
            return (v0) constructor.newInstance(Arrays.copyOf(objArr, objArr.length));
        } catch (IllegalAccessException e10) {
            throw new RuntimeException("Failed to access " + cls, e10);
        } catch (InstantiationException e11) {
            throw new RuntimeException("A " + cls + " cannot be instantiated.", e11);
        } catch (InvocationTargetException e12) {
            throw new RuntimeException("An exception happened in constructor of " + cls, e12.getCause());
        }
    }
}
