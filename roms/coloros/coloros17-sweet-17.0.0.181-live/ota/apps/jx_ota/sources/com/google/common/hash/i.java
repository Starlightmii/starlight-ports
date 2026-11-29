package com.google.common.hash;

import java.util.zip.Checksum;

/* JADX INFO: loaded from: classes.dex */
public final class i extends a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Checksum f6611j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ ChecksumHashFunction f6612k;

    public i(ChecksumHashFunction checksumHashFunction, Checksum checksum) {
        this.f6612k = checksumHashFunction;
        checksum.getClass();
        this.f6611j = checksum;
    }

    @Override // com.google.common.hash.a
    public final void g0(byte b4) {
        this.f6611j.update(b4);
    }

    @Override // com.google.common.hash.l
    public final j h() {
        long value = this.f6611j.getValue();
        return this.f6612k.bits == 32 ? j.fromInt((int) value) : j.fromLong(value);
    }

    @Override // com.google.common.hash.a
    public final void j0(byte[] bArr, int i9, int i10) {
        this.f6611j.update(bArr, i9, i10);
    }
}
