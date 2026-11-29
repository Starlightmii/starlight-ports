package com.oplus.systemui.plugins.r8;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
public final class G9 {
    public static final ThreadLocal d = new ThreadLocal();
    public final int a;
    public final R7 b;
    public volatile int c = 0;

    public G9(R7 r7, int i) {
        this.b = r7;
        this.a = i;
    }

    public final int a(int i) {
        Bg bgB = b();
        int iA = bgB.a(16);
        if (iA == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = (ByteBuffer) bgB.e;
        int i2 = iA + bgB.b;
        return byteBuffer.getInt((i * 4) + byteBuffer.getInt(i2) + i2 + 4);
    }

    public final Bg b() {
        ThreadLocal threadLocal = d;
        Bg bg = (Bg) threadLocal.get();
        if (bg == null) {
            bg = new Bg();
            threadLocal.set(bg);
        }
        Cg cg = (Cg) this.b.a;
        int iA = cg.a(6);
        if (iA != 0) {
            int i = iA + cg.b;
            int i2 = (this.a * 4) + ((ByteBuffer) cg.e).getInt(i) + i + 4;
            int i3 = ((ByteBuffer) cg.e).getInt(i2) + i2;
            ByteBuffer byteBuffer = (ByteBuffer) cg.e;
            bg.e = byteBuffer;
            if (byteBuffer != null) {
                bg.b = i3;
                int i4 = i3 - byteBuffer.getInt(i3);
                bg.c = i4;
                bg.d = ((ByteBuffer) bg.e).getShort(i4);
                return bg;
            }
            bg.b = 0;
            bg.c = 0;
            bg.d = 0;
        }
        return bg;
    }

    public final String toString() {
        int i;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        Bg bgB = b();
        int iA = bgB.a(4);
        sb.append(Integer.toHexString(iA != 0 ? ((ByteBuffer) bgB.e).getInt(iA + bgB.b) : 0));
        sb.append(", codepoints:");
        Bg bgB2 = b();
        int iA2 = bgB2.a(16);
        if (iA2 != 0) {
            int i2 = iA2 + bgB2.b;
            i = ((ByteBuffer) bgB2.e).getInt(((ByteBuffer) bgB2.e).getInt(i2) + i2);
        } else {
            i = 0;
        }
        for (int i3 = 0; i3 < i; i3++) {
            sb.append(Integer.toHexString(a(i3)));
            sb.append(" ");
        }
        return sb.toString();
    }
}
