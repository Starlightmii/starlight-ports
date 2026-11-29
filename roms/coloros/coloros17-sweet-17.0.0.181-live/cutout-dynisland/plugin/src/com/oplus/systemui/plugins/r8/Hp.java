package com.oplus.systemui.plugins.r8;

import android.os.Parcel;
import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Hp {
    public final C0668x2 a;
    public final C0668x2 b;
    public final C0668x2 c;

    public Hp(C0668x2 c0668x2, C0668x2 c0668x3, C0668x2 c0668x4) {
        this.a = c0668x2;
        this.b = c0668x3;
        this.c = c0668x4;
    }

    public abstract Ip a();

    public final Class b(Class cls) throws ClassNotFoundException {
        String name = cls.getName();
        C0668x2 c0668x2 = this.c;
        Class cls2 = (Class) c0668x2.get(name);
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(cls.getPackage().getName() + "." + cls.getSimpleName() + "Parcelizer", false, cls.getClassLoader());
        c0668x2.put(cls.getName(), cls3);
        return cls3;
    }

    public final Method c(String str) throws NoSuchMethodException {
        C0668x2 c0668x2 = this.a;
        Method method = (Method) c0668x2.get(str);
        if (method != null) {
            return method;
        }
        System.currentTimeMillis();
        Method declaredMethod = Class.forName(str, true, Hp.class.getClassLoader()).getDeclaredMethod("read", Hp.class);
        c0668x2.put(str, declaredMethod);
        return declaredMethod;
    }

    public final Method d(Class cls) throws NoSuchMethodException, ClassNotFoundException {
        String name = cls.getName();
        C0668x2 c0668x2 = this.b;
        Method method = (Method) c0668x2.get(name);
        if (method != null) {
            return method;
        }
        Class clsB = b(cls);
        System.currentTimeMillis();
        Method declaredMethod = clsB.getDeclaredMethod("write", cls, Hp.class);
        c0668x2.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    public abstract boolean e(int i);

    public final Parcelable f(Parcelable parcelable, int i) {
        if (!e(i)) {
            return parcelable;
        }
        return ((Ip) this).e.readParcelable(Ip.class.getClassLoader());
    }

    public final Jp g() {
        String string = ((Ip) this).e.readString();
        if (string == null) {
            return null;
        }
        try {
            return (Jp) c(string).invoke(null, a());
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e);
        } catch (IllegalAccessException e2) {
            throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e2);
        } catch (NoSuchMethodException e3) {
            throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e3);
        } catch (InvocationTargetException e4) {
            if (e4.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e4.getCause());
            }
            throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e4);
        }
    }

    public abstract void h(int i);

    public final void i(Jp jp) {
        if (jp == null) {
            ((Ip) this).e.writeString(null);
            return;
        }
        try {
            ((Ip) this).e.writeString(b(jp.getClass()).getName());
            Ip ipA = a();
            try {
                d(jp.getClass()).invoke(null, jp, ipA);
                int i = ipA.i;
                if (i >= 0) {
                    int i2 = ipA.d.get(i);
                    Parcel parcel = ipA.e;
                    int iDataPosition = parcel.dataPosition();
                    parcel.setDataPosition(i2);
                    parcel.writeInt(iDataPosition - i2);
                    parcel.setDataPosition(iDataPosition);
                }
            } catch (ClassNotFoundException e) {
                throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e);
            } catch (IllegalAccessException e2) {
                throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e2);
            } catch (NoSuchMethodException e3) {
                throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e3);
            } catch (InvocationTargetException e4) {
                if (!(e4.getCause() instanceof RuntimeException)) {
                    throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e4);
                }
                throw ((RuntimeException) e4.getCause());
            }
        } catch (ClassNotFoundException e5) {
            throw new RuntimeException(jp.getClass().getSimpleName().concat(" does not have a Parcelizer"), e5);
        }
    }
}
