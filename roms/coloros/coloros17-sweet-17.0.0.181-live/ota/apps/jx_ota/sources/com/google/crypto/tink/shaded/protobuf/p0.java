package com.google.crypto.tink.shaded.protobuf;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class p0 extends q0 {
    @Override // com.google.crypto.tink.shaded.protobuf.q0
    public final void a(Object obj, long j2) {
        ((b) ((k0) x1.d.l(obj, j2))).f6808a = false;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.q0
    public final void b(f0 f0Var, f0 f0Var2, long j2) {
        w1 w1Var = x1.d;
        k0 k0VarC = (k0) w1Var.l(f0Var, j2);
        k0 k0Var = (k0) w1Var.l(f0Var2, j2);
        int size = k0VarC.size();
        int size2 = k0Var.size();
        if (size > 0 && size2 > 0) {
            if (!((b) k0VarC).f6808a) {
                k0VarC = k0VarC.c(size2 + size);
            }
            k0VarC.addAll(k0Var);
        }
        if (size > 0) {
            k0Var = k0VarC;
        }
        x1.u(f0Var, j2, k0Var);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.q0
    public final List c(Object obj, long j2) {
        k0 k0Var = (k0) x1.d.l(obj, j2);
        if (((b) k0Var).f6808a) {
            return k0Var;
        }
        int size = k0Var.size();
        k0 k0VarC = k0Var.c(size == 0 ? 10 : size * 2);
        x1.u(obj, j2, k0VarC);
        return k0VarC;
    }
}
