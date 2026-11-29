package org.apache.commons.compress.archivers.sevenz;

import defpackage.k3;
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
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class a extends defpackage.k {
    public a() {
        super(defpackage.d.class);
    }

    public static byte[] sha256Password(byte[] bArr, int i, byte[] bArr2) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            byte[] bArr3 = new byte[8];
            for (long j = 0; j < (1 << i); j++) {
                messageDigest.update(bArr2);
                messageDigest.update(bArr);
                messageDigest.update(bArr3);
                for (int i2 = 0; i2 < 8; i2++) {
                    byte b2 = (byte) (bArr3[i2] + 1);
                    bArr3[i2] = b2;
                    if (b2 != 0) {
                        break;
                    }
                }
            }
            return messageDigest.digest();
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 is unsupported by your Java implementation", e);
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

    @Override // defpackage.k
    public InputStream decode(String str, InputStream inputStream, long j, d dVar, byte[] bArr, int i) {
        return new C0002a(inputStream, dVar, str, bArr);
    }

    @Override // defpackage.k
    public OutputStream encode(OutputStream outputStream, Object obj) {
        return new b((defpackage.d) obj, outputStream);
    }

    @Override // defpackage.k
    public byte[] getOptionsAsProperties(Object obj) {
        defpackage.d dVar = (defpackage.d) obj;
        byte[] bArr = new byte[dVar.getSalt().length + 2 + dVar.getIv().length];
        bArr[0] = (byte) (dVar.getNumCyclesPower() | (dVar.getSalt().length == 0 ? 0 : CpioConstants.C_IWUSR) | (dVar.getIv().length == 0 ? 0 : 64));
        if (dVar.getSalt().length == 0 && dVar.getIv().length == 0) {
            return bArr;
        }
        bArr[1] = (byte) (((dVar.getSalt().length == 0 ? 0 : dVar.getSalt().length - 1) << 4) | (dVar.getIv().length == 0 ? 0 : dVar.getIv().length - 1));
        System.arraycopy(dVar.getSalt(), 0, bArr, 2, dVar.getSalt().length);
        System.arraycopy(dVar.getIv(), 0, bArr, dVar.getSalt().length + 2, dVar.getIv().length);
        return bArr;
    }

    /* JADX INFO: renamed from: org.apache.commons.compress.archivers.sevenz.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    public static final class C0002a extends InputStream {
        private final String archiveName;
        private CipherInputStream cipherInputStream;
        private final d coder;
        private final InputStream in;
        private boolean isInitialized;
        private final byte[] passwordBytes;

        private C0002a(InputStream inputStream, d dVar, String str, byte[] bArr) {
            this.in = inputStream;
            this.coder = dVar;
            this.archiveName = str;
            this.passwordBytes = bArr;
        }

        private CipherInputStream init() throws IOException {
            byte[] bArrSha256Password;
            if (this.isInitialized) {
                return this.cipherInputStream;
            }
            byte[] bArr = this.coder.properties;
            if (bArr == null) {
                k3.z(this.archiveName, "Missing AES256 properties in ");
                return null;
            }
            if (bArr.length < 2) {
                k3.z(this.archiveName, "AES256 properties too short in ");
                return null;
            }
            int i = bArr[0];
            int i2 = i & 255;
            int i3 = i & 63;
            int i4 = bArr[1];
            int i5 = ((i2 >> 6) & 1) + (i4 & 15);
            int i6 = ((i2 >> 7) & 1) + ((i4 & 255) >> 4);
            int i7 = i6 + 2;
            if (i7 + i5 > bArr.length) {
                k3.z(this.archiveName, "Salt size + IV size too long in ");
                return null;
            }
            byte[] bArr2 = new byte[i6];
            System.arraycopy(bArr, 2, bArr2, 0, i6);
            byte[] bArr3 = new byte[16];
            System.arraycopy(this.coder.properties, i7, bArr3, 0, i5);
            byte[] bArr4 = this.passwordBytes;
            if (bArr4 == null) {
                throw new PasswordRequiredException(this.archiveName);
            }
            if (i3 == 63) {
                bArrSha256Password = new byte[32];
                System.arraycopy(bArr2, 0, bArrSha256Password, 0, i6);
                byte[] bArr5 = this.passwordBytes;
                System.arraycopy(bArr5, 0, bArrSha256Password, i6, Math.min(bArr5.length, 32 - i6));
            } else {
                bArrSha256Password = a.sha256Password(bArr4, i3, bArr2);
            }
            SecretKeySpec secretKeySpecNewSecretKeySpec = defpackage.d.newSecretKeySpec(bArrSha256Password);
            try {
                Cipher cipher = Cipher.getInstance("AES/CBC/NoPadding");
                cipher.init(2, secretKeySpecNewSecretKeySpec, new IvParameterSpec(bArr3));
                CipherInputStream cipherInputStream = new CipherInputStream(this.in, cipher);
                this.cipherInputStream = cipherInputStream;
                this.isInitialized = true;
                return cipherInputStream;
            } catch (GeneralSecurityException e) {
                throw new IllegalStateException("Decryption error (do you have the JCE Unlimited Strength Jurisdiction Policy Files installed?)", e);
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

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) {
            return init().read(bArr, i, i2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    public static final class b extends OutputStream {
        private final byte[] cipherBlockBuffer;
        private final int cipherBlockSize;
        private final CipherOutputStream cipherOutputStream;
        private int count;

        private b(defpackage.d dVar, OutputStream outputStream) {
            this.cipherOutputStream = new CipherOutputStream(outputStream, dVar.getCipher());
            int blockSize = dVar.getCipher().getBlockSize();
            this.cipherBlockSize = blockSize;
            this.cipherBlockBuffer = new byte[blockSize];
        }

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
        public void write(byte[] bArr, int i, int i2) throws IOException {
            int i3 = this.count;
            int i4 = i2 + i3;
            int i5 = this.cipherBlockSize;
            int i6 = i4 > i5 ? i5 - i3 : i2;
            System.arraycopy(bArr, i, this.cipherBlockBuffer, i3, i6);
            int i7 = this.count + i6;
            this.count = i7;
            if (i7 == this.cipherBlockSize) {
                flushBuffer();
                int i8 = i2 - i6;
                int i9 = this.cipherBlockSize;
                if (i8 >= i9) {
                    int i10 = (i8 / i9) * i9;
                    this.cipherOutputStream.write(bArr, i + i6, i10);
                    i6 += i10;
                }
                int i11 = i2 - i6;
                System.arraycopy(bArr, i + i6, this.cipherBlockBuffer, 0, i11);
                this.count = i11;
            }
        }

        @Override // java.io.OutputStream
        public void write(int i) throws IOException {
            byte[] bArr = this.cipherBlockBuffer;
            int i2 = this.count;
            int i3 = i2 + 1;
            this.count = i3;
            bArr[i2] = (byte) i;
            if (i3 == this.cipherBlockSize) {
                flushBuffer();
            }
        }
    }

    public static byte[] sha256Password(char[] cArr, int i, byte[] bArr) {
        return sha256Password(utf16Decode(cArr), i, bArr);
    }
}
