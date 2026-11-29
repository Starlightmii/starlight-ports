package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class f0 extends a {
    private static Map<Object, f0> defaultInstanceMap = new ConcurrentHashMap();
    protected int memoizedSerializedSize;
    protected o1 unknownFields;

    public f0() {
        this.memoizedHashCode = 0;
        this.unknownFields = o1.f6852f;
        this.memoizedSerializedSize = -1;
    }

    public static f0 e(Class cls) {
        f0 f0Var = defaultInstanceMap.get(cls);
        if (f0Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                f0Var = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e3) {
                throw new IllegalStateException("Class initialization cannot fail.", e3);
            }
        }
        if (f0Var == null) {
            f0Var = (f0) ((f0) x1.a(cls)).d(GeneratedMessageLite$MethodToInvoke.GET_DEFAULT_INSTANCE);
            if (f0Var == null) {
                throw new IllegalStateException();
            }
            defaultInstanceMap.put(cls, f0Var);
        }
        return f0Var;
    }

    public static Object g(Method method, w0 w0Var, Object... objArr) {
        try {
            return method.invoke(w0Var, objArr);
        } catch (IllegalAccessException e3) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e3);
        } catch (InvocationTargetException e10) {
            Throwable cause = e10.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    public static f0 i(f0 f0Var, ByteString byteString, x xVar) throws InvalidProtocolBufferException {
        r rVarNewCodedInput = byteString.newCodedInput();
        f0 f0Var2 = (f0) f0Var.d(GeneratedMessageLite$MethodToInvoke.NEW_MUTABLE_INSTANCE);
        try {
            e1 e1Var = e1.c;
            e1Var.getClass();
            l1 l1VarA = e1Var.a(f0Var2.getClass());
            s sVar = rVarNewCodedInput.f6872b;
            if (sVar == null) {
                sVar = new s(rVarNewCodedInput);
            }
            l1VarA.c(f0Var2, sVar, xVar);
            l1VarA.d(f0Var2);
            try {
                rVarNewCodedInput.a(0);
                if (f0Var2.h()) {
                    return f0Var2;
                }
                throw new UninitializedMessageException(f0Var2).asInvalidProtocolBufferException().setUnfinishedMessage(f0Var2);
            } catch (InvalidProtocolBufferException e3) {
                throw e3.setUnfinishedMessage(f0Var2);
            }
        } catch (IOException e10) {
            if (e10.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e10.getCause());
            }
            throw new InvalidProtocolBufferException(e10.getMessage()).setUnfinishedMessage(f0Var2);
        } catch (RuntimeException e11) {
            if (e11.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e11.getCause());
            }
            throw e11;
        }
    }

    public static f0 j(f0 f0Var, byte[] bArr, x xVar) throws InvalidProtocolBufferException {
        int length = bArr.length;
        f0 f0Var2 = (f0) f0Var.d(GeneratedMessageLite$MethodToInvoke.NEW_MUTABLE_INSTANCE);
        try {
            e1 e1Var = e1.c;
            e1Var.getClass();
            l1 l1VarA = e1Var.a(f0Var2.getClass());
            l1VarA.b(f0Var2, bArr, 0, length, new d(xVar));
            l1VarA.d(f0Var2);
            if (f0Var2.memoizedHashCode != 0) {
                throw new RuntimeException();
            }
            if (f0Var2.h()) {
                return f0Var2;
            }
            throw new UninitializedMessageException(f0Var2).asInvalidProtocolBufferException().setUnfinishedMessage(f0Var2);
        } catch (IOException e3) {
            if (e3.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e3.getCause());
            }
            throw new InvalidProtocolBufferException(e3.getMessage()).setUnfinishedMessage(f0Var2);
        } catch (IndexOutOfBoundsException unused) {
            throw InvalidProtocolBufferException.truncatedMessage().setUnfinishedMessage(f0Var2);
        }
    }

    public static void k(Class cls, f0 f0Var) {
        defaultInstanceMap.put(cls, f0Var);
    }

    public final d0 c() {
        return (d0) d(GeneratedMessageLite$MethodToInvoke.NEW_BUILDER);
    }

    public abstract Object d(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!((f0) d(GeneratedMessageLite$MethodToInvoke.GET_DEFAULT_INSTANCE)).getClass().isInstance(obj)) {
            return false;
        }
        e1 e1Var = e1.c;
        e1Var.getClass();
        return e1Var.a(getClass()).g(this, (f0) obj);
    }

    public final int f() {
        if (this.memoizedSerializedSize == -1) {
            e1 e1Var = e1.c;
            e1Var.getClass();
            this.memoizedSerializedSize = e1Var.a(getClass()).e(this);
        }
        return this.memoizedSerializedSize;
    }

    public final boolean h() {
        byte bByteValue = ((Byte) d(GeneratedMessageLite$MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        e1 e1Var = e1.c;
        e1Var.getClass();
        boolean zA = e1Var.a(getClass()).a(this);
        d(GeneratedMessageLite$MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED);
        return zA;
    }

    public final int hashCode() {
        int i9 = this.memoizedHashCode;
        if (i9 != 0) {
            return i9;
        }
        e1 e1Var = e1.c;
        e1Var.getClass();
        int iJ = e1Var.a(getClass()).j(this);
        this.memoizedHashCode = iJ;
        return iJ;
    }

    public final void l(t tVar) {
        e1 e1Var = e1.c;
        e1Var.getClass();
        l1 l1VarA = e1Var.a(getClass());
        u uVar = tVar.f6880a;
        if (uVar == null) {
            uVar = new u(tVar);
        }
        l1VarA.h(this, uVar);
    }

    public final String toString() {
        String string = super.toString();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("# ");
        sb2.append(string);
        y1.Z(this, sb2, 0);
        return sb2.toString();
    }
}
