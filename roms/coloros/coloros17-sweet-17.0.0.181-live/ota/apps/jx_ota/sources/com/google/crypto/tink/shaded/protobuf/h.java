package com.google.crypto.tink.shaded.protobuf;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class h extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6825a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6826b;
    public final /* synthetic */ ByteString c;

    public h(ByteString byteString) {
        this.c = byteString;
        this.f6826b = byteString.size();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.l
    public final byte b() {
        int i9 = this.f6825a;
        if (i9 >= this.f6826b) {
            throw new NoSuchElementException();
        }
        this.f6825a = i9 + 1;
        return this.c.internalByteAt(i9);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f6825a < this.f6826b;
    }
}
