package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteOrder;
import org.apache.commons.compress.utils.BitInputStream;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class i4 extends BitInputStream {
    public i4(InputStream inputStream) {
        super(inputStream, ByteOrder.LITTLE_ENDIAN);
    }

    public int nextBit() {
        return (int) readBits(1);
    }

    public long nextBits(int i) throws IOException {
        if (i >= 0 && i <= 8) {
            return readBits(i);
        }
        k3.y(a9.b("Trying to read ", i, " bits, at most 8 are allowed"));
        return 0L;
    }

    public int nextByte() {
        return (int) readBits(8);
    }
}
