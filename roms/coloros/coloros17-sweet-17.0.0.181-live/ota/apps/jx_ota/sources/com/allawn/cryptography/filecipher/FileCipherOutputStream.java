package com.allawn.cryptography.filecipher;

import androidx.view.e;
import java.io.IOException;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.nio.BufferOverflowException;
import javax.crypto.Cipher;

/* JADX INFO: loaded from: classes.dex */
public class FileCipherOutputStream extends OutputStream {
    private boolean isClose;
    private final Cipher mCipher;
    private byte[] mCipherBuffer;
    private final byte[] mInputBuffer;
    private int mInputBufferPos;
    private final RandomAccessFile mRandomAccessFile;

    public FileCipherOutputStream(RandomAccessFile randomAccessFile, Cipher cipher, int i9) {
        this(randomAccessFile, cipher, null, i9);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.isClose) {
            return;
        }
        try {
            this.mCipherBuffer = this.mCipher.doFinal(this.mInputBuffer, 0, this.mInputBufferPos);
            try {
                flush();
            } catch (IOException unused) {
            }
            this.mRandomAccessFile.close();
            this.isClose = true;
        } catch (Exception e3) {
            this.mCipherBuffer = null;
            throw new IOException(e3);
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        byte[] bArr = this.mCipherBuffer;
        if (bArr != null) {
            this.mRandomAccessFile.write(bArr);
            this.mCipherBuffer = null;
        }
    }

    @Override // java.io.OutputStream
    public void write(int i9) throws IOException {
        write(new byte[]{(byte) i9});
    }

    public FileCipherOutputStream(RandomAccessFile randomAccessFile, Cipher cipher, byte[] bArr, int i9) {
        this.mInputBufferPos = 0;
        this.isClose = false;
        this.mRandomAccessFile = randomAccessFile;
        this.mCipher = cipher;
        byte[] bArr2 = new byte[i9];
        this.mInputBuffer = bArr2;
        if (bArr != null) {
            if (bArr.length > i9) {
                throw new BufferOverflowException();
            }
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            this.mInputBufferPos = bArr.length;
        }
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        if (bArr == null) {
            return;
        }
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i9, int i10) throws IOException {
        if (bArr == null || i10 == 0) {
            return;
        }
        if (bArr.length - i9 >= i10 && i9 >= 0) {
            int i11 = this.mInputBufferPos;
            int i12 = i11 + i10;
            byte[] bArr2 = this.mInputBuffer;
            if (i12 > bArr2.length) {
                byte[] bArrUpdate = this.mCipher.update(bArr2, 0, i11);
                this.mCipherBuffer = bArrUpdate;
                if (bArrUpdate != null) {
                    this.mRandomAccessFile.write(bArrUpdate);
                    this.mCipherBuffer = null;
                }
                this.mInputBufferPos = 0;
            }
            byte[] bArr3 = this.mInputBuffer;
            if (i10 > bArr3.length) {
                byte[] bArrUpdate2 = this.mCipher.update(bArr, i9, i10);
                if (bArrUpdate2 != null) {
                    this.mRandomAccessFile.write(bArrUpdate2);
                    return;
                }
                return;
            }
            System.arraycopy(bArr, i9, bArr3, this.mInputBufferPos, i10);
            this.mInputBufferPos += i10;
            return;
        }
        StringBuilder sb2 = new StringBuilder("Arguments bad format. bLen=");
        e.A(sb2, bArr.length, ", off=", i9, ", len=");
        sb2.append(i10);
        throw new IOException(sb2.toString());
    }
}
