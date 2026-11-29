package com.squareup.wire;

import java.io.IOException;
import okio.BufferedSink;
import okio.ByteString;

/* JADX INFO: loaded from: classes2.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BufferedSink f8473a;

    public j(BufferedSink bufferedSink) {
        this.f8473a = bufferedSink;
    }

    public static int a(int i9) {
        if ((i9 & (-128)) == 0) {
            return 1;
        }
        if ((i9 & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i9) == 0) {
            return 3;
        }
        return (i9 & (-268435456)) == 0 ? 4 : 5;
    }

    public static int b(long j2) {
        if (((-128) & j2) == 0) {
            return 1;
        }
        if (((-16384) & j2) == 0) {
            return 2;
        }
        if (((-2097152) & j2) == 0) {
            return 3;
        }
        if (((-268435456) & j2) == 0) {
            return 4;
        }
        if (((-34359738368L) & j2) == 0) {
            return 5;
        }
        if (((-4398046511104L) & j2) == 0) {
            return 6;
        }
        if (((-562949953421312L) & j2) == 0) {
            return 7;
        }
        if (((-72057594037927936L) & j2) == 0) {
            return 8;
        }
        return (j2 & Long.MIN_VALUE) == 0 ? 9 : 10;
    }

    public final void c(ByteString byteString) {
        this.f8473a.write(byteString);
    }

    public final void d(int i9) {
        while (true) {
            int i10 = i9 & (-128);
            BufferedSink bufferedSink = this.f8473a;
            if (i10 == 0) {
                bufferedSink.writeByte(i9);
                return;
            } else {
                bufferedSink.writeByte((i9 & 127) | 128);
                i9 >>>= 7;
            }
        }
    }

    public final void e(long j2) throws IOException {
        while (true) {
            long j3 = (-128) & j2;
            BufferedSink bufferedSink = this.f8473a;
            if (j3 == 0) {
                bufferedSink.writeByte((int) j2);
                return;
            } else {
                bufferedSink.writeByte((((int) j2) & 127) | 128);
                j2 >>>= 7;
            }
        }
    }
}
