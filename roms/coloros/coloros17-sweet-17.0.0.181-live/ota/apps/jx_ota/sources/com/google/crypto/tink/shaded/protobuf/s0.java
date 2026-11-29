package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: loaded from: classes.dex */
public final class s0 implements v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public v0[] f6876a;

    @Override // com.google.crypto.tink.shaded.protobuf.v0
    public final g1 a(Class cls) {
        for (v0 v0Var : this.f6876a) {
            if (v0Var.b(cls)) {
                return v0Var.a(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.v0
    public final boolean b(Class cls) {
        for (v0 v0Var : this.f6876a) {
            if (v0Var.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
