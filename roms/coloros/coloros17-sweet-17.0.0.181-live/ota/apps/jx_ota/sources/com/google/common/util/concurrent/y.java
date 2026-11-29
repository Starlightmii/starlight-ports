package com.google.common.util.concurrent;

import com.google.common.collect.j7;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j7 f6774a;

    static {
        final int i9 = 0;
        final int i10 = 1;
        j7 j7VarReverse = j7.natural().onResultOf(new com.google.common.base.o() { // from class: com.google.common.util.concurrent.x
            @Override // com.google.common.base.o
            public final Object apply(Object obj) {
                switch (i9) {
                    case 0:
                        return Boolean.valueOf(((List) obj).contains(String.class));
                    case 1:
                        return Boolean.valueOf(((List) obj).contains(Throwable.class));
                    default:
                        return Arrays.asList(((Constructor) obj).getParameterTypes());
                }
            }
        }).compound(j7.natural().onResultOf(new com.google.common.base.o() { // from class: com.google.common.util.concurrent.x
            @Override // com.google.common.base.o
            public final Object apply(Object obj) {
                switch (i10) {
                    case 0:
                        return Boolean.valueOf(((List) obj).contains(String.class));
                    case 1:
                        return Boolean.valueOf(((List) obj).contains(Throwable.class));
                    default:
                        return Arrays.asList(((Constructor) obj).getParameterTypes());
                }
            }
        })).reverse();
        final int i11 = 2;
        f6774a = j7VarReverse.onResultOf(new com.google.common.base.o() { // from class: com.google.common.util.concurrent.x
            @Override // com.google.common.base.o
            public final Object apply(Object obj) {
                switch (i11) {
                    case 0:
                        return Boolean.valueOf(((List) obj).contains(String.class));
                    case 1:
                        return Boolean.valueOf(((List) obj).contains(Throwable.class));
                    default:
                        return Arrays.asList(((Constructor) obj).getParameterTypes());
                }
            }
        });
    }

    public static void a(Class cls, Exception exc) {
        Object objNewInstance;
        for (Constructor constructor : f6774a.sortedCopy(Arrays.asList(cls.getConstructors()))) {
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            Object[] objArr = new Object[parameterTypes.length];
            int i9 = 0;
            while (true) {
                objNewInstance = null;
                if (i9 < parameterTypes.length) {
                    Class<?> cls2 = parameterTypes[i9];
                    if (cls2.equals(String.class)) {
                        objArr[i9] = exc.toString();
                    } else if (!cls2.equals(Throwable.class)) {
                        break;
                    } else {
                        objArr[i9] = exc;
                    }
                    i9++;
                } else {
                    try {
                        objNewInstance = constructor.newInstance(objArr);
                        break;
                    } catch (IllegalAccessException | IllegalArgumentException | InstantiationException | InvocationTargetException unused) {
                    }
                }
            }
            Exception exc2 = (Exception) objNewInstance;
            if (exc2 != null) {
                if (exc2.getCause() == null) {
                    exc2.initCause(exc);
                    return;
                }
                return;
            }
        }
        throw new IllegalArgumentException("No appropriate constructor for exception of type " + cls + " in response to chained exception", exc);
    }
}
