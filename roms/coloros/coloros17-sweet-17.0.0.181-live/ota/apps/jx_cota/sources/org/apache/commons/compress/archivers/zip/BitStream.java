package org.apache.commons.compress.archivers.zip;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteOrder;
import org.apache.commons.compress.utils.BitInputStream;

/* JADX INFO: loaded from: classes.dex */
final class BitStream extends BitInputStream {
    public BitStream(InputStream inputStream) {
        super(inputStream, ByteOrder.LITTLE_ENDIAN);
    }

    public int nextBit() {
        return (int) readBits(1);
    }

    public long nextBits(int i7) throws IOException {
        if (i7 < 0 || i7 > 8) {
            throw new IOException(a0.c.l("Trying to read ", i7, " bits, at most 8 are allowed"));
        }
        return readBits(i7);
    }

    public int nextByte() {
        return (int) readBits(8);
    }
}
