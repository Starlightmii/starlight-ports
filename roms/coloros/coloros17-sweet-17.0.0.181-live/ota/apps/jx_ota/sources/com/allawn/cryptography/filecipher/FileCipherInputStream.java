package com.allawn.cryptography.filecipher;

import androidx.view.e;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.SecretKey;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.IvParameterSpec;

/* JADX INFO: loaded from: classes.dex */
public class FileCipherInputStream extends InputStream {
    private final Cipher mCipher;
    private final byte[] mInputBuffer;
    private byte[] mOutputBuffer;
    private final RandomAccessFile mRandomAccessFile;
    private final SecretKey mSecretKey;
    private boolean isFinish = false;
    private int mOutputBufferPos = 0;
    private int mOutputBufferEnd = 0;
    private long mAlreadyReadSize = 0;
    private boolean isClosed = false;

    public FileCipherInputStream(RandomAccessFile randomAccessFile, Cipher cipher, SecretKey secretKey, int i9) {
        this.mRandomAccessFile = randomAccessFile;
        this.mCipher = cipher;
        this.mSecretKey = secretKey;
        this.mInputBuffer = new byte[i9];
    }

    private int readAndDecryptCipherData() throws IOException {
        if (this.isFinish) {
            return -1;
        }
        this.mOutputBufferPos = 0;
        this.mOutputBufferEnd = 0;
        int i9 = this.mRandomAccessFile.read(this.mInputBuffer);
        this.mAlreadyReadSize += (long) i9;
        int outputSize = this.mCipher.getOutputSize(this.mInputBuffer.length);
        byte[] bArr = this.mOutputBuffer;
        if (bArr == null || bArr.length < outputSize || bArr.length < i9) {
            this.mOutputBuffer = new byte[Math.max(outputSize, i9)];
        }
        if (i9 == -1) {
            this.isFinish = true;
            try {
                int iDoFinal = this.mCipher.doFinal(this.mOutputBuffer, 0);
                this.mOutputBufferEnd = iDoFinal;
                if (iDoFinal == 0) {
                    return -1;
                }
            } catch (BadPaddingException | IllegalBlockSizeException e3) {
                this.mOutputBuffer = null;
                throw new IOException(e3);
            } catch (ShortBufferException e10) {
                this.mOutputBuffer = null;
                throw new IllegalStateException("ShortBufferException is not expected", e10);
            }
        } else {
            try {
                this.mOutputBufferEnd = this.mCipher.update(this.mInputBuffer, 0, i9, this.mOutputBuffer);
            } catch (ShortBufferException e11) {
                this.mOutputBuffer = null;
                throw new IllegalStateException("ShortBufferException is not expected", e11);
            }
        }
        return this.mOutputBufferEnd;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.isClosed) {
            return;
        }
        this.isClosed = true;
        this.mRandomAccessFile.close();
        this.mOutputBufferPos = 0;
        this.mOutputBufferEnd = 0;
        this.mAlreadyReadSize = 0L;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (this.mOutputBufferPos >= this.mOutputBufferEnd && readAndDecryptCipherData() == -1) {
            return -1;
        }
        byte[] bArr = this.mOutputBuffer;
        int i9 = this.mOutputBufferPos;
        this.mOutputBufferPos = i9 + 1;
        return bArr[i9] & 255;
    }

    @Override // java.io.InputStream
    public long skip(long j2) throws IOException {
        if (j2 < 0) {
            throw new IOException("Invalid argument");
        }
        if (this.isFinish) {
            return j2;
        }
        int i9 = this.mOutputBufferEnd;
        int i10 = this.mOutputBufferPos;
        long j3 = i9 - i10;
        if (j2 > j3) {
            long j4 = j2 - j3;
            this.mOutputBufferPos = i9;
            long j10 = (this.mAlreadyReadSize + j4) % 16;
            if (j4 > j10) {
                long j11 = j4 - j10;
                RandomAccessFile randomAccessFile = this.mRandomAccessFile;
                randomAccessFile.seek(randomAccessFile.getFilePointer() + j11);
                long j12 = this.mAlreadyReadSize + j11;
                this.mAlreadyReadSize = j12;
                byte[] iv = this.mCipher.getIV();
                FileCipherUtil.ivAdd(iv, j12 / 16);
                try {
                    this.mCipher.init(2, this.mSecretKey, new IvParameterSpec(iv));
                    j4 = j10;
                } catch (InvalidAlgorithmParameterException | InvalidKeyException e3) {
                    throw new IOException(e3);
                }
            }
            if (j4 != 0 && readAndDecryptCipherData() != -1) {
                skip(j4);
            }
        } else {
            this.mOutputBufferPos = (int) (((long) i10) + j2);
        }
        return j2;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return super.read(bArr);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i9, int i10) throws IOException {
        int i11;
        if (bArr != null) {
            if (bArr.length - i9 < i10 || i9 < 0) {
                StringBuilder sb2 = new StringBuilder("Arguments bad format. bLen=");
                e.A(sb2, bArr.length, ", off=", i9, ", len=");
                sb2.append(i10);
                throw new IOException(sb2.toString());
            }
            if (i10 <= 0) {
                return 0;
            }
            if (this.mOutputBufferPos >= this.mOutputBufferEnd && readAndDecryptCipherData() == -1) {
                return -1;
            }
            int i12 = this.mOutputBufferEnd;
            int i13 = this.mOutputBufferPos;
            int i14 = i12 - i13;
            boolean z10 = i10 > i14;
            if (!z10) {
                i14 = i10;
            }
            System.arraycopy(this.mOutputBuffer, i13, bArr, i9, i14);
            this.mOutputBufferPos += i14;
            return (!z10 || this.isFinish || (i11 = read(bArr, i9 + i14, i10 - i14)) == -1) ? i14 : i14 + i11;
        }
        throw new NullPointerException("Attempt to get length of null array");
    }
}
