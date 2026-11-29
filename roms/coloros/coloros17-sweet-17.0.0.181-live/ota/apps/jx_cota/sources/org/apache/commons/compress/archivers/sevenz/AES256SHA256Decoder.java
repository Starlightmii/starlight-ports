package org.apache.commons.compress.archivers.sevenz;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.CipherOutputStream;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.apache.commons.compress.PasswordRequiredException;

/* JADX INFO: loaded from: classes.dex */
final class AES256SHA256Decoder extends AbstractCoder {

    public static final class AES256SHA256DecoderInputStream extends InputStream {
        private final String archiveName;
        private CipherInputStream cipherInputStream;
        private final Coder coder;
        private final InputStream in;
        private boolean isInitialized;
        private final byte[] passwordBytes;

        private CipherInputStream init() throws IOException {
            byte[] bArrSha256Password;
            if (this.isInitialized) {
                return this.cipherInputStream;
            }
            byte[] bArr = this.coder.properties;
            if (bArr == null) {
                throw new IOException("Missing AES256 properties in " + this.archiveName);
            }
            if (bArr.length < 2) {
                throw new IOException("AES256 properties too short in " + this.archiveName);
            }
            int i7 = bArr[0];
            int i10 = i7 & 255;
            int i11 = i7 & 63;
            int i12 = bArr[1];
            int i13 = ((i10 >> 6) & 1) + (i12 & 15);
            int i14 = ((i10 >> 7) & 1) + ((i12 & 255) >> 4);
            int i15 = i14 + 2;
            if (i15 + i13 > bArr.length) {
                throw new IOException("Salt size + IV size too long in " + this.archiveName);
            }
            byte[] bArr2 = new byte[i14];
            System.arraycopy(bArr, 2, bArr2, 0, i14);
            byte[] bArr3 = new byte[16];
            System.arraycopy(this.coder.properties, i15, bArr3, 0, i13);
            byte[] bArr4 = this.passwordBytes;
            if (bArr4 == null) {
                throw new PasswordRequiredException(this.archiveName);
            }
            if (i11 == 63) {
                bArrSha256Password = new byte[32];
                System.arraycopy(bArr2, 0, bArrSha256Password, 0, i14);
                byte[] bArr5 = this.passwordBytes;
                System.arraycopy(bArr5, 0, bArrSha256Password, i14, Math.min(bArr5.length, 32 - i14));
            } else {
                bArrSha256Password = AES256SHA256Decoder.sha256Password(bArr4, i11, bArr2);
            }
            SecretKeySpec secretKeySpecNewSecretKeySpec = AES256Options.newSecretKeySpec(bArrSha256Password);
            try {
                Cipher cipher = Cipher.getInstance("AES/CBC/NoPadding");
                cipher.init(2, secretKeySpecNewSecretKeySpec, new IvParameterSpec(bArr3));
                CipherInputStream cipherInputStream = new CipherInputStream(this.in, cipher);
                this.cipherInputStream = cipherInputStream;
                this.isInitialized = true;
                return cipherInputStream;
            } catch (GeneralSecurityException e10) {
                throw new IllegalStateException("Decryption error (do you have the JCE Unlimited Strength Jurisdiction Policy Files installed?)", e10);
            }
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            CipherInputStream cipherInputStream = this.cipherInputStream;
            if (cipherInputStream != null) {
                cipherInputStream.close();
            }
        }

        @Override // java.io.InputStream
        public int read() {
            return init().read();
        }

        private AES256SHA256DecoderInputStream(InputStream inputStream, Coder coder, String str, byte[] bArr) {
            this.in = inputStream;
            this.coder = coder;
            this.archiveName = str;
            this.passwordBytes = bArr;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i7, int i10) {
            return init().read(bArr, i7, i10);
        }
    }

    public static final class AES256SHA256DecoderOutputStream extends OutputStream {
        private final byte[] cipherBlockBuffer;
        private final int cipherBlockSize;
        private final CipherOutputStream cipherOutputStream;
        private int count;

        private void flushBuffer() throws IOException {
            this.cipherOutputStream.write(this.cipherBlockBuffer);
            this.count = 0;
            Arrays.fill(this.cipherBlockBuffer, (byte) 0);
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.count > 0) {
                this.cipherOutputStream.write(this.cipherBlockBuffer);
            }
            this.cipherOutputStream.close();
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() throws IOException {
            this.cipherOutputStream.flush();
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i7, int i10) throws IOException {
            int i11 = this.count;
            int i12 = i10 + i11;
            int i13 = this.cipherBlockSize;
            int i14 = i12 > i13 ? i13 - i11 : i10;
            System.arraycopy(bArr, i7, this.cipherBlockBuffer, i11, i14);
            int i15 = this.count + i14;
            this.count = i15;
            if (i15 == this.cipherBlockSize) {
                flushBuffer();
                int i16 = i10 - i14;
                int i17 = this.cipherBlockSize;
                if (i16 >= i17) {
                    int i18 = (i16 / i17) * i17;
                    this.cipherOutputStream.write(bArr, i7 + i14, i18);
                    i14 += i18;
                }
                int i19 = i10 - i14;
                System.arraycopy(bArr, i7 + i14, this.cipherBlockBuffer, 0, i19);
                this.count = i19;
            }
        }

        private AES256SHA256DecoderOutputStream(AES256Options aES256Options, OutputStream outputStream) {
            this.cipherOutputStream = new CipherOutputStream(outputStream, aES256Options.getCipher());
            int blockSize = aES256Options.getCipher().getBlockSize();
            this.cipherBlockSize = blockSize;
            this.cipherBlockBuffer = new byte[blockSize];
        }

        @Override // java.io.OutputStream
        public void write(int i7) throws IOException {
            byte[] bArr = this.cipherBlockBuffer;
            int i10 = this.count;
            int i11 = i10 + 1;
            this.count = i11;
            bArr[i10] = (byte) i7;
            if (i11 == this.cipherBlockSize) {
                flushBuffer();
            }
        }
    }

    public AES256SHA256Decoder() {
        super(AES256Options.class);
    }

    public static byte[] sha256Password(byte[] bArr, int i7, byte[] bArr2) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            byte[] bArr3 = new byte[8];
            for (long j = 0; j < (1 << i7); j++) {
                messageDigest.update(bArr2);
                messageDigest.update(bArr);
                messageDigest.update(bArr3);
                for (int i10 = 0; i10 < 8; i10++) {
                    byte b10 = (byte) (bArr3[i10] + 1);
                    bArr3[i10] = b10;
                    if (b10 != 0) {
                        break;
                    }
                }
            }
            return messageDigest.digest();
        } catch (NoSuchAlgorithmException e10) {
            throw new IllegalStateException("SHA-256 is unsupported by your Java implementation", e10);
        }
    }

    public static byte[] utf16Decode(char[] cArr) {
        if (cArr == null) {
            return null;
        }
        ByteBuffer byteBufferEncode = StandardCharsets.UTF_16LE.encode(CharBuffer.wrap(cArr));
        if (byteBufferEncode.hasArray()) {
            return byteBufferEncode.array();
        }
        byte[] bArr = new byte[byteBufferEncode.remaining()];
        byteBufferEncode.get(bArr);
        return bArr;
    }

    @Override // org.apache.commons.compress.archivers.sevenz.AbstractCoder
    public InputStream decode(String str, InputStream inputStream, long j, Coder coder, byte[] bArr, int i7) {
        return new AES256SHA256DecoderInputStream(inputStream, coder, str, bArr);
    }

    @Override // org.apache.commons.compress.archivers.sevenz.AbstractCoder
    public OutputStream encode(OutputStream outputStream, Object obj) {
        return new AES256SHA256DecoderOutputStream((AES256Options) obj, outputStream);
    }

    @Override // org.apache.commons.compress.archivers.sevenz.AbstractCoder
    public byte[] getOptionsAsProperties(Object obj) {
        AES256Options aES256Options = (AES256Options) obj;
        byte[] bArr = new byte[aES256Options.getSalt().length + 2 + aES256Options.getIv().length];
        bArr[0] = (byte) (aES256Options.getNumCyclesPower() | (aES256Options.getSalt().length == 0 ? 0 : 128) | (aES256Options.getIv().length == 0 ? 0 : 64));
        if (aES256Options.getSalt().length == 0 && aES256Options.getIv().length == 0) {
            return bArr;
        }
        bArr[1] = (byte) (((aES256Options.getSalt().length == 0 ? 0 : aES256Options.getSalt().length - 1) << 4) | (aES256Options.getIv().length == 0 ? 0 : aES256Options.getIv().length - 1));
        System.arraycopy(aES256Options.getSalt(), 0, bArr, 2, aES256Options.getSalt().length);
        System.arraycopy(aES256Options.getIv(), 0, bArr, aES256Options.getSalt().length + 2, aES256Options.getIv().length);
        return bArr;
    }

    public static byte[] sha256Password(char[] cArr, int i7, byte[] bArr) {
        return sha256Password(utf16Decode(cArr), i7, bArr);
    }
}
