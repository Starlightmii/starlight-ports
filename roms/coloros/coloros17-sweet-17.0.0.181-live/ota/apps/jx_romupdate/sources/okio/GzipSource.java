package okio;

import defpackage.a9;
import defpackage.k3;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import java.nio.charset.Charset;
import java.util.zip.CRC32;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class GzipSource implements Source {
    public final BufferedSource b;
    public final Inflater c;
    public final InflaterSource d;
    public int a = 0;
    public final CRC32 e = new CRC32();

    public GzipSource(Source source) {
        if (source == null) {
            k3.w("source == null");
            throw null;
        }
        Inflater inflater = new Inflater(true);
        this.c = inflater;
        BufferedSource bufferedSourceC = Okio.c(source);
        this.b = bufferedSourceC;
        InflaterSource inflaterSource = new InflaterSource();
        inflaterSource.a = bufferedSourceC;
        inflaterSource.b = inflater;
        VarHandle.storeStoreFence();
        this.d = inflaterSource;
    }

    public static void x(String str, int i, int i2) throws IOException {
        if (i2 != i) {
            throw new IOException(String.format("%s: actual 0x%08x != expected 0x%08x", str, Integer.valueOf(i2), Integer.valueOf(i)));
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.d.close();
    }

    @Override // okio.Source
    public final long read(Buffer buffer, long j) throws IOException {
        short s;
        RealBufferedSource realBufferedSource;
        Buffer buffer2;
        RealBufferedSource realBufferedSource2;
        long j2;
        GzipSource gzipSource = this;
        long j3 = 0;
        if (j < 0) {
            k3.w(a9.c("byteCount < 0: ", j));
            return 0L;
        }
        if (j == 0) {
            return 0L;
        }
        int i = gzipSource.a;
        CRC32 crc32 = gzipSource.e;
        BufferedSource bufferedSource = gzipSource.b;
        if (i == 0) {
            RealBufferedSource realBufferedSource3 = (RealBufferedSource) bufferedSource;
            realBufferedSource3.q(10L);
            Buffer buffer3 = realBufferedSource3.a;
            byte B = buffer3.B(3L);
            boolean z = ((B >> 1) & 1) == 1;
            if (z) {
                realBufferedSource = realBufferedSource3;
                buffer2 = buffer3;
                gzipSource.y(0L, realBufferedSource3.a, 10L);
            } else {
                realBufferedSource = realBufferedSource3;
                buffer2 = buffer3;
            }
            x("ID1ID2", 8075, realBufferedSource.readShort());
            RealBufferedSource realBufferedSource4 = realBufferedSource;
            realBufferedSource4.skip(8L);
            if (((B >> 2) & 1) == 1) {
                realBufferedSource4.q(2L);
                if (z) {
                    realBufferedSource2 = realBufferedSource4;
                    j2 = 2;
                    s = 65280;
                    y(0L, realBufferedSource4.a, 2L);
                } else {
                    s = 65280;
                    realBufferedSource2 = realBufferedSource4;
                    j2 = 2;
                }
                short s2 = buffer2.readShort();
                Charset charset = Util.a;
                long j4 = ((short) (((s2 & 255) << 8) | ((s2 & s) >>> 8))) & 65535;
                realBufferedSource2.q(j4);
                if (z) {
                    y(0L, realBufferedSource2.a, j4);
                }
                realBufferedSource2.skip(j4);
            } else {
                j3 = 0;
                crc32 = crc32;
                s = 65280;
                realBufferedSource2 = realBufferedSource4;
                j2 = 2;
            }
            if (((B >> 3) & 1) == 1) {
                long jX = realBufferedSource2.x((byte) 0, 0L, Long.MAX_VALUE);
                if (jX == -1) {
                    k3.d();
                    return j3;
                }
                if (z) {
                    y(0L, realBufferedSource2.a, jX + 1);
                }
                realBufferedSource2.skip(jX + 1);
            }
            if (((B >> 4) & 1) == 1) {
                long jX2 = realBufferedSource2.x((byte) 0, 0L, Long.MAX_VALUE);
                if (jX2 == -1) {
                    k3.d();
                    return j3;
                }
                if (z) {
                    gzipSource = this;
                    gzipSource.y(0L, realBufferedSource2.a, jX2 + 1);
                } else {
                    gzipSource = this;
                }
                realBufferedSource2.skip(jX2 + 1);
            } else {
                gzipSource = this;
            }
            if (z) {
                realBufferedSource2.q(j2);
                short s3 = buffer2.readShort();
                Charset charset2 = Util.a;
                x("FHCRC", (short) (((s3 & 255) << 8) | ((s3 & s) >>> 8)), (short) crc32.getValue());
                crc32.reset();
            }
            gzipSource.a = 1;
        } else {
            j3 = 0;
            crc32 = crc32;
            s = 65280;
        }
        if (gzipSource.a == 1) {
            long j5 = buffer.b;
            long j6 = gzipSource.d.read(buffer, j);
            if (j6 != -1) {
                gzipSource.y(j5, buffer, j6);
                return j6;
            }
            gzipSource.a = 2;
        }
        if (gzipSource.a == 2) {
            RealBufferedSource realBufferedSource5 = (RealBufferedSource) bufferedSource;
            realBufferedSource5.q(4L);
            Buffer buffer4 = realBufferedSource5.a;
            int i2 = buffer4.readInt();
            Charset charset3 = Util.a;
            x("CRC", ((i2 & 255) << 24) | ((i2 & (-16777216)) >>> 24) | ((i2 & 16711680) >>> 8) | ((i2 & s) << 8), (int) crc32.getValue());
            realBufferedSource5.q(4L);
            int i3 = buffer4.readInt();
            x("ISIZE", ((i3 & 255) << 24) | ((i3 & (-16777216)) >>> 24) | ((i3 & 16711680) >>> 8) | ((i3 & s) << 8), (int) gzipSource.c.getBytesWritten());
            gzipSource.a = 3;
            if (!realBufferedSource5.j()) {
                k3.y("gzip finished without exhausting source");
                return j3;
            }
        }
        return -1L;
    }

    @Override // okio.Source
    public final Timeout timeout() {
        return ((RealBufferedSource) this.b).b.timeout();
    }

    public final void y(long j, Buffer buffer, long j2) {
        Segment segment = buffer.a;
        while (true) {
            int i = segment.c;
            int i2 = segment.b;
            if (j < i - i2) {
                break;
            }
            j -= (long) (i - i2);
            segment = segment.f;
        }
        while (j2 > 0) {
            int i3 = (int) (((long) segment.b) + j);
            int iMin = (int) Math.min(segment.c - i3, j2);
            this.e.update(segment.a, i3, iMin);
            j2 -= (long) iMin;
            segment = segment.f;
            j = 0;
        }
    }
}
