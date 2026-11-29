package org.apache.commons.compress.utils;

import defpackage.k3;
import defpackage.o5;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class BitInputStream implements Closeable {
    private static final long[] MASKS = new long[64];
    private static final int MAXIMUM_CACHE_SIZE = 63;
    private long bitsCached;
    private int bitsCachedSize;
    private final ByteOrder byteOrder;
    private final o5 in;

    static {
        for (int i = 1; i <= MAXIMUM_CACHE_SIZE; i++) {
            long[] jArr = MASKS;
            jArr[i] = (jArr[i - 1] << 1) + 1;
        }
    }

    public BitInputStream(InputStream inputStream, ByteOrder byteOrder) {
        this.in = new o5(inputStream);
        this.byteOrder = byteOrder;
    }

    private boolean ensureCache(int i) {
        while (true) {
            int i2 = this.bitsCachedSize;
            if (i2 >= i || i2 >= 57) {
                return false;
            }
            long j = this.in.read();
            if (j < 0) {
                return true;
            }
            ByteOrder byteOrder = this.byteOrder;
            ByteOrder byteOrder2 = ByteOrder.LITTLE_ENDIAN;
            long j2 = this.bitsCached;
            if (byteOrder == byteOrder2) {
                this.bitsCached = (j << this.bitsCachedSize) | j2;
            } else {
                this.bitsCached = j | (j2 << 8);
            }
            this.bitsCachedSize += 8;
        }
    }

    private long processBitsGreater57(int i) {
        long j;
        int i2 = i - this.bitsCachedSize;
        int i3 = 8 - i2;
        long j2 = this.in.read();
        if (j2 < 0) {
            return j2;
        }
        if (this.byteOrder == ByteOrder.LITTLE_ENDIAN) {
            long[] jArr = MASKS;
            this.bitsCached = ((jArr[i2] & j2) << this.bitsCachedSize) | this.bitsCached;
            j2 >>>= i2;
            j = jArr[i3];
        } else {
            long j3 = this.bitsCached << i2;
            this.bitsCached = j3;
            long[] jArr2 = MASKS;
            this.bitsCached = j3 | ((j2 >>> i3) & jArr2[i2]);
            j = jArr2[i3];
        }
        long j4 = j2 & j;
        long j5 = this.bitsCached & MASKS[i];
        this.bitsCached = j4;
        this.bitsCachedSize = i3;
        return j5;
    }

    private long readCachedBits(int i) {
        long j;
        ByteOrder byteOrder = this.byteOrder;
        ByteOrder byteOrder2 = ByteOrder.LITTLE_ENDIAN;
        long j2 = this.bitsCached;
        if (byteOrder == byteOrder2) {
            j = MASKS[i] & j2;
            this.bitsCached = j2 >>> i;
        } else {
            j = (j2 >> (this.bitsCachedSize - i)) & MASKS[i];
        }
        this.bitsCachedSize -= i;
        return j;
    }

    public void alignWithByteBoundary() {
        int i = this.bitsCachedSize % 8;
        if (i > 0) {
            readCachedBits(i);
        }
    }

    public long bitsAvailable() {
        return (((long) this.in.available()) * 8) + ((long) this.bitsCachedSize);
    }

    public int bitsCached() {
        return this.bitsCachedSize;
    }

    public void clearBitCache() {
        this.bitsCached = 0L;
        this.bitsCachedSize = 0;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.in.close();
    }

    public long getBytesRead() {
        return this.in.getByteCount();
    }

    public long readBits(int i) throws IOException {
        if (i < 0 || i > MAXIMUM_CACHE_SIZE) {
            k3.y("count must not be negative or greater than 63");
            return 0L;
        }
        if (ensureCache(i)) {
            return -1L;
        }
        return this.bitsCachedSize < i ? processBitsGreater57(i) : readCachedBits(i);
    }
}
