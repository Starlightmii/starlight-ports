package ng;

import com.allawn.cryptography.util.cbor.CborTagType;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.function.IntUnaryOperator;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements Closeable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long[] f11918e = new long[64];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ug.b f11919a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ByteOrder f11920b;
    public long c;
    public int d;

    static {
        for (int i9 = 1; i9 <= 63; i9++) {
            long[] jArr = f11918e;
            jArr[i9] = (jArr[i9 - 1] << 1) + 1;
        }
    }

    public a(InputStream inputStream, ByteOrder byteOrder) {
        int i9 = ug.b.f13336i;
        final ug.a aVar = new ug.a();
        Charset.defaultCharset();
        Charset.defaultCharset();
        new IntUnaryOperator() { // from class: pg.c
            @Override // java.util.function.IntUnaryOperator
            public final int applyAsInt(int i10) {
                aVar.getClass();
                if (i10 <= Integer.MAX_VALUE) {
                    return i10;
                }
                throw new IllegalArgumentException(String.format("Request %,d exceeds maximum %,d", Integer.valueOf(i10), Integer.valueOf(CborTagType.MAX_VALUE)));
            }
        };
        aVar.f13333j = -1L;
        aVar.f13334p = tg.a.f13204a;
        aVar.f13335r = true;
        aVar.f12570i = new pg.a(inputStream);
        try {
            this.f11919a = new ug.b(aVar);
            this.f11920b = byteOrder;
        } catch (IOException e3) {
            throw new UncheckedIOException(e3);
        }
    }

    public final long a(int i9) {
        int i10;
        ug.b bVar;
        ByteOrder byteOrder;
        long j2;
        long j3;
        if (i9 < 0 || i9 > 63) {
            throw new IOException("count must not be negative or greater than 63");
        }
        while (true) {
            i10 = this.d;
            bVar = this.f11919a;
            byteOrder = this.f11920b;
            if (i10 >= i9 || i10 >= 57) {
                break;
            }
            long j4 = bVar.read();
            if (j4 < 0) {
                return -1L;
            }
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                this.c |= j4 << this.d;
            } else {
                this.c = (this.c << 8) | j4;
            }
            this.d += 8;
        }
        long[] jArr = f11918e;
        if (i10 >= i9) {
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                long j10 = this.c;
                j2 = jArr[i9] & j10;
                this.c = j10 >>> i9;
            } else {
                j2 = jArr[i9] & (this.c >> (i10 - i9));
            }
            this.d = i10 - i9;
            return j2;
        }
        int i11 = i9 - i10;
        int i12 = 8 - i11;
        long j11 = bVar.read();
        if (j11 < 0) {
            return j11;
        }
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            this.c = ((jArr[i11] & j11) << this.d) | this.c;
            j3 = (j11 >>> i11) & jArr[i12];
        } else {
            long j12 = this.c << i11;
            this.c = j12;
            this.c = j12 | ((j11 >>> i12) & jArr[i11]);
            j3 = jArr[i12] & j11;
        }
        long j13 = this.c & jArr[i9];
        this.c = j3;
        this.d = i12;
        return j13;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f11919a.close();
    }
}
