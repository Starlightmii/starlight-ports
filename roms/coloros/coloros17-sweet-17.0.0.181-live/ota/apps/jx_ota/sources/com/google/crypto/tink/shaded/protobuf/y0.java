package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: loaded from: classes.dex */
public final class y0 implements l1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w0 f6912a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n1 f6913b;
    public final y c;

    public y0(n1 n1Var, y yVar, w0 w0Var) {
        this.f6913b = n1Var;
        yVar.getClass();
        this.c = yVar;
        this.f6912a = w0Var;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.l1
    public final boolean a(Object obj) {
        this.c.getClass();
        androidx.view.e.y(obj);
        throw null;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.l1
    public final void b(Object obj, byte[] bArr, int i9, int i10, d dVar) {
        f0 f0Var = (f0) obj;
        if (f0Var.unknownFields == o1.f6852f) {
            f0Var.unknownFields = o1.b();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.l1
    public final void c(Object obj, h1 h1Var, x xVar) {
        ((p1) this.f6913b).getClass();
        f0 f0Var = (f0) obj;
        if (f0Var.unknownFields == o1.f6852f) {
            f0Var.unknownFields = o1.b();
        }
        this.c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.l1
    public final void d(Object obj) {
        ((p1) this.f6913b).getClass();
        ((f0) obj).unknownFields.f6855e = false;
        this.c.getClass();
        androidx.view.e.y(obj);
        throw null;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.l1
    public final int e(a aVar) {
        ((p1) this.f6913b).getClass();
        o1 o1Var = ((f0) aVar).unknownFields;
        int i9 = o1Var.d;
        if (i9 != -1) {
            return i9;
        }
        int iB = 0;
        for (int i10 = 0; i10 < o1Var.f6853a; i10++) {
            int i11 = o1Var.f6854b[i10] >>> 3;
            iB += t.b(3, (ByteString) o1Var.c[i10]) + t.t(2, i11) + (t.s(1) * 2);
        }
        o1Var.d = iB;
        return iB;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.l1
    public final void f(f0 f0Var, f0 f0Var2) {
        m1.B(this.f6913b, f0Var, f0Var2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.l1
    public final boolean g(f0 f0Var, Object obj) {
        p1 p1Var = (p1) this.f6913b;
        p1Var.getClass();
        o1 o1Var = f0Var.unknownFields;
        p1Var.getClass();
        return o1Var.equals(((f0) obj).unknownFields);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.l1
    public final void h(Object obj, u uVar) {
        this.c.getClass();
        androidx.view.e.y(obj);
        throw null;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.l1
    public final Object i() {
        return ((d0) ((f0) this.f6912a).d(GeneratedMessageLite$MethodToInvoke.NEW_BUILDER)).c();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.l1
    public final int j(f0 f0Var) {
        ((p1) this.f6913b).getClass();
        return f0Var.unknownFields.hashCode();
    }
}
