package org.apache.commons.compress.archivers.sevenz;

import defpackage.a9;
import defpackage.k3;
import java.io.ByteArrayInputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.SequenceInputStream;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;
import org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream;
import org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream;
import org.apache.commons.compress.compressors.deflate64.Deflate64CompressorInputStream;
import org.apache.commons.compress.utils.FlushShieldFilterOutputStream;
import org.tukaani.xz.ARMOptions;
import org.tukaani.xz.ARMThumbOptions;
import org.tukaani.xz.FilterOptions;
import org.tukaani.xz.FinishableWrapperOutputStream;
import org.tukaani.xz.IA64Options;
import org.tukaani.xz.PowerPCOptions;
import org.tukaani.xz.SPARCOptions;
import org.tukaani.xz.X86Options;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class e {
    private static final Map<SevenZMethod, defpackage.k> CODER_MAP = new a();

    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    public class a extends HashMap {
        private static final long serialVersionUID = 1664829131806520867L;

        public a() {
            put(SevenZMethod.COPY, new d());
            put(SevenZMethod.LZMA, new i());
            put(SevenZMethod.LZMA2, new h());
            put(SevenZMethod.DEFLATE, new f());
            put(SevenZMethod.DEFLATE64, new C0003e());
            put(SevenZMethod.BZIP2, new c());
            put(SevenZMethod.AES256SHA256, new org.apache.commons.compress.archivers.sevenz.a());
            put(SevenZMethod.BCJ_X86_FILTER, new b(new X86Options()));
            put(SevenZMethod.BCJ_PPC_FILTER, new b(new PowerPCOptions()));
            put(SevenZMethod.BCJ_IA64_FILTER, new b(new IA64Options()));
            put(SevenZMethod.BCJ_ARM_FILTER, new b(new ARMOptions()));
            put(SevenZMethod.BCJ_ARM_THUMB_FILTER, new b(new ARMThumbOptions()));
            put(SevenZMethod.BCJ_SPARC_FILTER, new b(new SPARCOptions()));
            put(SevenZMethod.DELTA_FILTER, new org.apache.commons.compress.archivers.sevenz.f());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    public static class b extends defpackage.k {
        private final FilterOptions opts;

        public b(FilterOptions filterOptions) {
            super(new Class[0]);
            this.opts = filterOptions;
        }

        @Override // defpackage.k
        public InputStream decode(String str, InputStream inputStream, long j, org.apache.commons.compress.archivers.sevenz.d dVar, byte[] bArr, int i) throws IOException {
            try {
                return this.opts.getInputStream(inputStream);
            } catch (AssertionError e) {
                throw new IOException(a9.d("BCJ filter used in ", str, " needs XZ for Java > 1.4 - see https://commons.apache.org/proper/commons-compress/limitations.html#7Z"), e);
            }
        }

        @Override // defpackage.k
        public OutputStream encode(OutputStream outputStream, Object obj) {
            return new FlushShieldFilterOutputStream(this.opts.getOutputStream(new FinishableWrapperOutputStream(outputStream)));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    public static class c extends defpackage.k {
        public c() {
            super(Number.class);
        }

        @Override // defpackage.k
        public InputStream decode(String str, InputStream inputStream, long j, org.apache.commons.compress.archivers.sevenz.d dVar, byte[] bArr, int i) {
            return new BZip2CompressorInputStream(inputStream);
        }

        @Override // defpackage.k
        public OutputStream encode(OutputStream outputStream, Object obj) {
            return new BZip2CompressorOutputStream(outputStream, defpackage.k.toInt(obj, 9));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    public static class d extends defpackage.k {
        public d() {
            super(new Class[0]);
        }

        @Override // defpackage.k
        public InputStream decode(String str, InputStream inputStream, long j, org.apache.commons.compress.archivers.sevenz.d dVar, byte[] bArr, int i) {
            return inputStream;
        }

        @Override // defpackage.k
        public OutputStream encode(OutputStream outputStream, Object obj) {
            return outputStream;
        }
    }

    /* JADX INFO: renamed from: org.apache.commons.compress.archivers.sevenz.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    public static class C0003e extends defpackage.k {
        public C0003e() {
            super(Number.class);
        }

        @Override // defpackage.k
        public InputStream decode(String str, InputStream inputStream, long j, org.apache.commons.compress.archivers.sevenz.d dVar, byte[] bArr, int i) {
            return new Deflate64CompressorInputStream(inputStream);
        }
    }

    public static InputStream addDecoder(String str, InputStream inputStream, long j, org.apache.commons.compress.archivers.sevenz.d dVar, byte[] bArr, int i) {
        defpackage.k kVarFindByMethod = findByMethod(SevenZMethod.byId(dVar.decompressionMethodId));
        if (kVarFindByMethod != null) {
            return kVarFindByMethod.decode(str, inputStream, j, dVar, bArr, i);
        }
        throw new IOException("Unsupported compression method " + Arrays.toString(dVar.decompressionMethodId) + " used in " + str);
    }

    public static OutputStream addEncoder(OutputStream outputStream, SevenZMethod sevenZMethod, Object obj) {
        defpackage.k kVarFindByMethod = findByMethod(sevenZMethod);
        if (kVarFindByMethod != null) {
            return kVarFindByMethod.encode(outputStream, obj);
        }
        k3.v(sevenZMethod, "Unsupported compression method ");
        return null;
    }

    public static defpackage.k findByMethod(SevenZMethod sevenZMethod) {
        return CODER_MAP.get(sevenZMethod);
    }

    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    public static class f extends defpackage.k {
        private static final byte[] ONE_ZERO_BYTE = new byte[1];

        /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
        public static class a extends FilterInputStream {
            Inflater inflater;

            public a(InflaterInputStream inflaterInputStream, Inflater inflater) {
                super(inflaterInputStream);
                this.inflater = inflater;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                try {
                    super.close();
                } finally {
                    this.inflater.end();
                }
            }
        }

        public f() {
            super(Number.class);
        }

        @Override // defpackage.k
        public InputStream decode(String str, InputStream inputStream, long j, org.apache.commons.compress.archivers.sevenz.d dVar, byte[] bArr, int i) {
            Inflater inflater = new Inflater(true);
            return new a(new InflaterInputStream(new SequenceInputStream(inputStream, new ByteArrayInputStream(ONE_ZERO_BYTE)), inflater), inflater);
        }

        @Override // defpackage.k
        public OutputStream encode(OutputStream outputStream, Object obj) {
            Deflater deflater = new Deflater(defpackage.k.toInt(obj, 9), true);
            return new b(new DeflaterOutputStream(outputStream, deflater), deflater);
        }

        /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
        public static class b extends OutputStream {
            Deflater deflater;
            final DeflaterOutputStream deflaterOutputStream;

            public b(DeflaterOutputStream deflaterOutputStream, Deflater deflater) {
                this.deflaterOutputStream = deflaterOutputStream;
                this.deflater = deflater;
            }

            @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                try {
                    this.deflaterOutputStream.close();
                } finally {
                    this.deflater.end();
                }
            }

            @Override // java.io.OutputStream
            public void write(byte[] bArr) throws IOException {
                this.deflaterOutputStream.write(bArr);
            }

            @Override // java.io.OutputStream
            public void write(byte[] bArr, int i, int i2) throws IOException {
                this.deflaterOutputStream.write(bArr, i, i2);
            }

            @Override // java.io.OutputStream
            public void write(int i) throws IOException {
                this.deflaterOutputStream.write(i);
            }
        }
    }
}
