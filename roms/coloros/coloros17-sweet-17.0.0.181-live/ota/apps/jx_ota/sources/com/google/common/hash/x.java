package com.google.common.hash;

import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class x extends a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final MessageDigest f6617j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f6618k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f6619l;

    public x(MessageDigest messageDigest, int i9) {
        this.f6617j = messageDigest;
        this.f6618k = i9;
    }

    @Override // com.google.common.hash.a
    public final void g0(byte b4) {
        com.google.common.base.y.p("Cannot re-use a Hasher after calling hash() on it", !this.f6619l);
        this.f6617j.update(b4);
    }

    @Override // com.google.common.hash.l
    public final j h() {
        com.google.common.base.y.p("Cannot re-use a Hasher after calling hash() on it", !this.f6619l);
        this.f6619l = true;
        MessageDigest messageDigest = this.f6617j;
        int digestLength = messageDigest.getDigestLength();
        int i9 = this.f6618k;
        return i9 == digestLength ? j.fromBytesNoCopy(messageDigest.digest()) : j.fromBytesNoCopy(Arrays.copyOf(messageDigest.digest(), i9));
    }

    @Override // com.google.common.hash.a
    public final void h0(ByteBuffer byteBuffer) {
        com.google.common.base.y.p("Cannot re-use a Hasher after calling hash() on it", !this.f6619l);
        this.f6617j.update(byteBuffer);
    }

    @Override // com.google.common.hash.a
    public final void j0(byte[] bArr, int i9, int i10) {
        com.google.common.base.y.p("Cannot re-use a Hasher after calling hash() on it", !this.f6619l);
        this.f6617j.update(bArr, i9, i10);
    }
}
