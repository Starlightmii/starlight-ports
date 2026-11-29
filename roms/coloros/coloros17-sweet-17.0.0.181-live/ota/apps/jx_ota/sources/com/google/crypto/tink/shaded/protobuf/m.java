package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f6839a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f6840b;

    public m(int i9) {
        byte[] bArr = new byte[i9];
        this.f6840b = bArr;
        this.f6839a = new t(bArr, i9);
    }

    public final ByteString a() {
        t tVar = this.f6839a;
        if (tVar.c - tVar.d == 0) {
            return new ByteString.LiteralByteString(this.f6840b);
        }
        throw new IllegalStateException("Did not write as much data as expected.");
    }
}
