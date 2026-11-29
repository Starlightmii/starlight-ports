package io.protostuff.runtime;

import java.lang.reflect.Constructor;
import sun.reflect.ReflectionFactory;

/* JADX INFO: loaded from: classes2.dex */
public abstract class p0 {
    public static Constructor a(Class cls, Constructor constructor) {
        return ReflectionFactory.getReflectionFactory().newConstructorForSerialization(cls, constructor);
    }
}
