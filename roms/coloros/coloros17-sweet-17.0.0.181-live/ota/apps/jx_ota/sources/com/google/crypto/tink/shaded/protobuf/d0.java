package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public abstract class d0 implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f0 f6816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public f0 f6817b;
    public boolean c = false;

    public d0(f0 f0Var) {
        this.f6816a = f0Var;
        this.f6817b = (f0) f0Var.d(GeneratedMessageLite$MethodToInvoke.NEW_MUTABLE_INSTANCE);
    }

    public static void f(f0 f0Var, f0 f0Var2) {
        e1 e1Var = e1.c;
        e1Var.getClass();
        e1Var.a(f0Var.getClass()).f(f0Var, f0Var2);
    }

    public final f0 b() {
        f0 f0VarC = c();
        if (f0VarC.h()) {
            return f0VarC;
        }
        throw new UninitializedMessageException(f0VarC);
    }

    public final f0 c() {
        if (this.c) {
            return this.f6817b;
        }
        f0 f0Var = this.f6817b;
        f0Var.getClass();
        e1 e1Var = e1.c;
        e1Var.getClass();
        e1Var.a(f0Var.getClass()).d(f0Var);
        this.c = true;
        return this.f6817b;
    }

    public final Object clone() {
        d0 d0Var = (d0) this.f6816a.d(GeneratedMessageLite$MethodToInvoke.NEW_BUILDER);
        f0 f0VarC = c();
        d0Var.d();
        f(d0Var.f6817b, f0VarC);
        return d0Var;
    }

    public final void d() {
        if (this.c) {
            f0 f0Var = (f0) this.f6817b.d(GeneratedMessageLite$MethodToInvoke.NEW_MUTABLE_INSTANCE);
            f(f0Var, this.f6817b);
            this.f6817b = f0Var;
            this.c = false;
        }
    }

    public final d0 e(byte[] bArr) throws InvalidProtocolBufferException {
        int length = bArr.length;
        x xVarA = x.a();
        d();
        try {
            e1 e1Var = e1.c;
            f0 f0Var = this.f6817b;
            e1Var.getClass();
            e1Var.a(f0Var.getClass()).b(this.f6817b, bArr, 0, length, new d(xVarA));
            return this;
        } catch (InvalidProtocolBufferException e3) {
            throw e3;
        } catch (IOException e10) {
            throw new RuntimeException("Reading from byte array should not throw IOException.", e10);
        } catch (IndexOutOfBoundsException unused) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
    }
}
