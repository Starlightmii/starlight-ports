package com.google.crypto.tink.shaded.protobuf;

import java.io.OutputStream;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class n extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6844a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f6845b;
    public int c;
    public byte[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6846e;

    public n(int i9) {
        if (i9 < 0) {
            throw new IllegalArgumentException("Buffer size < 0");
        }
        this.f6844a = i9;
        this.f6845b = new ArrayList();
        this.d = new byte[i9];
    }

    public final void a(int i9) {
        this.f6845b.add(new ByteString.LiteralByteString(this.d));
        int length = this.c + this.d.length;
        this.c = length;
        this.d = new byte[Math.max(this.f6844a, Math.max(i9, length >>> 1))];
        this.f6846e = 0;
    }

    public final String toString() {
        int i9;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        synchronized (this) {
            i9 = this.c + this.f6846e;
        }
        return String.format("<ByteString.Output@%s size=%d>", hexString, Integer.valueOf(i9));
    }

    @Override // java.io.OutputStream
    public final synchronized void write(int i9) {
        try {
            if (this.f6846e == this.d.length) {
                a(1);
            }
            byte[] bArr = this.d;
            int i10 = this.f6846e;
            this.f6846e = i10 + 1;
            bArr[i10] = (byte) i9;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.io.OutputStream
    public final synchronized void write(byte[] bArr, int i9, int i10) {
        try {
            byte[] bArr2 = this.d;
            int length = bArr2.length;
            int i11 = this.f6846e;
            if (i10 <= length - i11) {
                System.arraycopy(bArr, i9, bArr2, i11, i10);
                this.f6846e += i10;
            } else {
                int length2 = bArr2.length - i11;
                System.arraycopy(bArr, i9, bArr2, i11, length2);
                int i12 = i10 - length2;
                a(i12);
                System.arraycopy(bArr, i9 + length2, this.d, 0, i12);
                this.f6846e = i12;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
