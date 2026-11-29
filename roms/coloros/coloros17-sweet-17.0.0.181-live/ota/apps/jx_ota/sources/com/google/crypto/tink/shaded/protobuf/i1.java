package com.google.crypto.tink.shaded.protobuf;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class i1 extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j1 f6827a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public l f6828b;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.google.crypto.tink.shaded.protobuf.l] */
    /* JADX WARN: Type inference failed for: r2v6 */
    public i1(RopeByteString ropeByteString) {
        j1 j1Var = new j1(ropeByteString);
        this.f6827a = j1Var;
        this.f6828b = j1Var.hasNext() ? j1Var.next().iterator2() : 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [com.google.crypto.tink.shaded.protobuf.l] */
    /* JADX WARN: Type inference failed for: r1v7 */
    @Override // com.google.crypto.tink.shaded.protobuf.l
    public final byte b() {
        l lVar = this.f6828b;
        if (lVar == null) {
            throw new NoSuchElementException();
        }
        byte b4 = lVar.b();
        if (!this.f6828b.hasNext()) {
            j1 j1Var = this.f6827a;
            this.f6828b = j1Var.hasNext() ? j1Var.next().iterator2() : 0;
        }
        return b4;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f6828b != null;
    }
}
