package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: loaded from: classes.dex */
public abstract class n1 {
    public final boolean a(Object obj, h1 h1Var) throws InvalidProtocolBufferException {
        int iE = h1Var.e();
        int i9 = iE >>> 3;
        int i10 = iE & 7;
        if (i10 == 0) {
            ((o1) obj).c(i9 << 3, Long.valueOf(h1Var.H()));
            return true;
        }
        if (i10 == 1) {
            ((o1) obj).c((i9 << 3) | 1, Long.valueOf(h1Var.h()));
            return true;
        }
        if (i10 == 2) {
            ((o1) obj).c((i9 << 3) | 2, h1Var.x());
            return true;
        }
        if (i10 != 3) {
            if (i10 == 4) {
                return false;
            }
            if (i10 != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            ((o1) obj).c(5 | (i9 << 3), Integer.valueOf(h1Var.q()));
            return true;
        }
        o1 o1VarB = o1.b();
        int i11 = i9 << 3;
        int i12 = i11 | 4;
        while (h1Var.s() != Integer.MAX_VALUE && a(o1VarB, h1Var)) {
        }
        if (i12 != h1Var.e()) {
            throw InvalidProtocolBufferException.invalidEndTag();
        }
        o1VarB.f6855e = false;
        ((o1) obj).c(i11 | 3, o1VarB);
        return true;
    }

    public abstract o1 b();
}
