package org.apache.commons.codec.binary;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: loaded from: classes.dex */
public class BaseNCodecInputStream extends FilterInputStream {
    private final BaseNCodec baseNCodec;
    private final boolean doEncode;
    private final byte[] singleByte;

    public BaseNCodecInputStream(InputStream inputStream, BaseNCodec baseNCodec, boolean z10) {
        super(inputStream);
        this.singleByte = new byte[1];
        this.doEncode = z10;
        this.baseNCodec = baseNCodec;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        int i7 = read(this.singleByte, 0, 1);
        while (i7 == 0) {
            i7 = read(this.singleByte, 0, 1);
        }
        if (i7 <= 0) {
            return -1;
        }
        byte b10 = this.singleByte[0];
        return b10 < 0 ? b10 + TarConstants.LF_OLDNORM : b10;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i7, int i10) throws IOException {
        bArr.getClass();
        if (i7 >= 0 && i10 >= 0) {
            if (i7 > bArr.length || i7 + i10 > bArr.length) {
                throw new IndexOutOfBoundsException();
            }
            if (i10 == 0) {
                return 0;
            }
            int results = 0;
            while (results == 0) {
                if (!this.baseNCodec.hasData()) {
                    byte[] bArr2 = new byte[this.doEncode ? 4096 : 8192];
                    int i11 = ((FilterInputStream) this).in.read(bArr2);
                    if (this.doEncode) {
                        this.baseNCodec.encode(bArr2, 0, i11);
                    } else {
                        this.baseNCodec.decode(bArr2, 0, i11);
                    }
                }
                results = this.baseNCodec.readResults(bArr, i7, i10);
            }
            return results;
        }
        throw new IndexOutOfBoundsException();
    }
}
