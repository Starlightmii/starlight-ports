package com.google.crypto.tink.shaded.protobuf;

import java.io.ObjectStreamException;
import java.io.Serializable;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public final class GeneratedMessageLite$SerializedForm implements Serializable {
    private static final long serialVersionUID = 0;
    private final byte[] asBytes;
    private final Class<?> messageClass;
    private final String messageClassName;

    public GeneratedMessageLite$SerializedForm(w0 w0Var) {
        Class<?> cls = w0Var.getClass();
        this.messageClass = cls;
        this.messageClassName = cls.getName();
        this.asBytes = ((a) w0Var).b();
    }

    public static GeneratedMessageLite$SerializedForm of(w0 w0Var) {
        return new GeneratedMessageLite$SerializedForm(w0Var);
    }

    public Object readResolve() throws ObjectStreamException {
        try {
            try {
                Class<?> cls = this.messageClass;
                if (cls == null) {
                    cls = Class.forName(this.messageClassName);
                }
                Field declaredField = cls.getDeclaredField("DEFAULT_INSTANCE");
                declaredField.setAccessible(true);
                d0 d0Var = (d0) ((f0) ((w0) declaredField.get(null))).d(GeneratedMessageLite$MethodToInvoke.NEW_BUILDER);
                d0Var.e(this.asBytes);
                return d0Var.c();
            } catch (InvalidProtocolBufferException e3) {
                throw new RuntimeException("Unable to understand proto buffer", e3);
            } catch (ClassNotFoundException e10) {
                throw new RuntimeException("Unable to find proto buffer class: " + this.messageClassName, e10);
            } catch (IllegalAccessException e11) {
                throw new RuntimeException("Unable to call parsePartialFrom", e11);
            } catch (NoSuchFieldException e12) {
                throw new RuntimeException("Unable to find defaultInstance in " + this.messageClassName, e12);
            } catch (SecurityException e13) {
                throw new RuntimeException("Unable to call defaultInstance in " + this.messageClassName, e13);
            }
        } catch (InvalidProtocolBufferException e14) {
            throw new RuntimeException("Unable to understand proto buffer", e14);
        } catch (ClassNotFoundException e15) {
            throw new RuntimeException("Unable to find proto buffer class: " + this.messageClassName, e15);
        } catch (IllegalAccessException e16) {
            throw new RuntimeException("Unable to call parsePartialFrom", e16);
        } catch (NoSuchFieldException unused) {
            Class<?> cls2 = this.messageClass;
            if (cls2 == null) {
                cls2 = Class.forName(this.messageClassName);
            }
            Field declaredField2 = cls2.getDeclaredField("defaultInstance");
            declaredField2.setAccessible(true);
            d0 d0Var2 = (d0) ((f0) ((w0) declaredField2.get(null))).d(GeneratedMessageLite$MethodToInvoke.NEW_BUILDER);
            d0Var2.e(this.asBytes);
            return d0Var2.c();
        } catch (SecurityException e17) {
            throw new RuntimeException("Unable to call DEFAULT_INSTANCE in " + this.messageClassName, e17);
        }
    }
}
