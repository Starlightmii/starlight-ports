package org.apache.commons.compress.archivers.sevenz;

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

/* JADX INFO: loaded from: classes.dex */
final class Coders {
    private static final Map<SevenZMethod, AbstractCoder> CODER_MAP = new HashMap<SevenZMethod, AbstractCoder>() { // from class: org.apache.commons.compress.archivers.sevenz.Coders.1
        private static final long serialVersionUID = 1664829131806520867L;

        {
            put(SevenZMethod.COPY, new CopyDecoder());
            put(SevenZMethod.LZMA, new LZMADecoder());
            put(SevenZMethod.LZMA2, new LZMA2Decoder());
            put(SevenZMethod.DEFLATE, new DeflateDecoder());
            put(SevenZMethod.DEFLATE64, new Deflate64Decoder());
            put(SevenZMethod.BZIP2, new BZIP2Decoder());
            put(SevenZMethod.AES256SHA256, new AES256SHA256Decoder());
            put(SevenZMethod.BCJ_X86_FILTER, new BCJDecoder(new X86Options()));
            put(SevenZMethod.BCJ_PPC_FILTER, new BCJDecoder(new PowerPCOptions()));
            put(SevenZMethod.BCJ_IA64_FILTER, new BCJDecoder(new IA64Options()));
            put(SevenZMethod.BCJ_ARM_FILTER, new BCJDecoder(new ARMOptions()));
            put(SevenZMethod.BCJ_ARM_THUMB_FILTER, new BCJDecoder(new ARMThumbOptions()));
            put(SevenZMethod.BCJ_SPARC_FILTER, new BCJDecoder(new SPARCOptions()));
            put(SevenZMethod.DELTA_FILTER, new DeltaDecoder());
        }
    };

    public static class BCJDecoder extends AbstractCoder {
        private final FilterOptions opts;

        public BCJDecoder(FilterOptions filterOptions) {
            super(new Class[0]);
            this.opts = filterOptions;
        }

        @Override // org.apache.commons.compress.archivers.sevenz.AbstractCoder
        public InputStream decode(String str, InputStream inputStream, long j, Coder coder, byte[] bArr, int i7) throws IOException {
            try {
                return this.opts.getInputStream(inputStream);
            } catch (AssertionError e10) {
                throw new IOException(a0.c.o("BCJ filter used in ", str, " needs XZ for Java > 1.4 - see https://commons.apache.org/proper/commons-compress/limitations.html#7Z"), e10);
            }
        }

        @Override // org.apache.commons.compress.archivers.sevenz.AbstractCoder
        public OutputStream encode(OutputStream outputStream, Object obj) {
            return new FlushShieldFilterOutputStream(this.opts.getOutputStream(new FinishableWrapperOutputStream(outputStream)));
        }
    }

    public static class BZIP2Decoder extends AbstractCoder {
        public BZIP2Decoder() {
            super(Number.class);
        }

        @Override // org.apache.commons.compress.archivers.sevenz.AbstractCoder
        public InputStream decode(String str, InputStream inputStream, long j, Coder coder, byte[] bArr, int i7) {
            return new BZip2CompressorInputStream(inputStream);
        }

        @Override // org.apache.commons.compress.archivers.sevenz.AbstractCoder
        public OutputStream encode(OutputStream outputStream, Object obj) {
            return new BZip2CompressorOutputStream(outputStream, AbstractCoder.toInt(obj, 9));
        }
    }

    public static class CopyDecoder extends AbstractCoder {
        public CopyDecoder() {
            super(new Class[0]);
        }

        @Override // org.apache.commons.compress.archivers.sevenz.AbstractCoder
        public InputStream decode(String str, InputStream inputStream, long j, Coder coder, byte[] bArr, int i7) {
            return inputStream;
        }

        @Override // org.apache.commons.compress.archivers.sevenz.AbstractCoder
        public OutputStream encode(OutputStream outputStream, Object obj) {
            return outputStream;
        }
    }

    public static class Deflate64Decoder extends AbstractCoder {
        public Deflate64Decoder() {
            super(Number.class);
        }

        @Override // org.apache.commons.compress.archivers.sevenz.AbstractCoder
        public InputStream decode(String str, InputStream inputStream, long j, Coder coder, byte[] bArr, int i7) {
            return new Deflate64CompressorInputStream(inputStream);
        }
    }

    public static class DeflateDecoder extends AbstractCoder {
        private static final byte[] ONE_ZERO_BYTE = new byte[1];

        public static class DeflateDecoderInputStream extends FilterInputStream {
            Inflater inflater;

            public DeflateDecoderInputStream(InflaterInputStream inflaterInputStream, Inflater inflater) {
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

        public static class DeflateDecoderOutputStream extends OutputStream {
            Deflater deflater;
            final DeflaterOutputStream deflaterOutputStream;

            public DeflateDecoderOutputStream(DeflaterOutputStream deflaterOutputStream, Deflater deflater) {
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
            public void write(byte[] bArr, int i7, int i10) throws IOException {
                this.deflaterOutputStream.write(bArr, i7, i10);
            }

            @Override // java.io.OutputStream
            public void write(int i7) throws IOException {
                this.deflaterOutputStream.write(i7);
            }
        }

        public DeflateDecoder() {
            super(Number.class);
        }

        @Override // org.apache.commons.compress.archivers.sevenz.AbstractCoder
        public InputStream decode(String str, InputStream inputStream, long j, Coder coder, byte[] bArr, int i7) {
            Inflater inflater = new Inflater(true);
            return new DeflateDecoderInputStream(new InflaterInputStream(new SequenceInputStream(inputStream, new ByteArrayInputStream(ONE_ZERO_BYTE)), inflater), inflater);
        }

        @Override // org.apache.commons.compress.archivers.sevenz.AbstractCoder
        public OutputStream encode(OutputStream outputStream, Object obj) {
            Deflater deflater = new Deflater(AbstractCoder.toInt(obj, 9), true);
            return new DeflateDecoderOutputStream(new DeflaterOutputStream(outputStream, deflater), deflater);
        }
    }

    public static InputStream addDecoder(String str, InputStream inputStream, long j, Coder coder, byte[] bArr, int i7) {
        AbstractCoder abstractCoderFindByMethod = findByMethod(SevenZMethod.byId(coder.decompressionMethodId));
        if (abstractCoderFindByMethod != null) {
            return abstractCoderFindByMethod.decode(str, inputStream, j, coder, bArr, i7);
        }
        throw new IOException("Unsupported compression method " + Arrays.toString(coder.decompressionMethodId) + " used in " + str);
    }

    public static OutputStream addEncoder(OutputStream outputStream, SevenZMethod sevenZMethod, Object obj) {
        AbstractCoder abstractCoderFindByMethod = findByMethod(sevenZMethod);
        if (abstractCoderFindByMethod != null) {
            return abstractCoderFindByMethod.encode(outputStream, obj);
        }
        throw new IOException("Unsupported compression method " + sevenZMethod);
    }

    public static AbstractCoder findByMethod(SevenZMethod sevenZMethod) {
        return CODER_MAP.get(sevenZMethod);
    }
}
