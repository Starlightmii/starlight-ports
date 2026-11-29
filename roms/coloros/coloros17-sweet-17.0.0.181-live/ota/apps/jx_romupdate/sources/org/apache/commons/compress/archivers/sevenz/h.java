package org.apache.commons.compress.archivers.sevenz;

import defpackage.k3;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.apache.commons.compress.MemoryLimitException;
import org.tukaani.xz.FinishableWrapperOutputStream;
import org.tukaani.xz.LZMA2InputStream;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class h extends defpackage.k {
    public h() {
        super(LZMA2Options.class, Number.class);
    }

    private int getDictSize(Object obj) {
        return obj instanceof LZMA2Options ? ((LZMA2Options) obj).getDictSize() : numberOptionOrDefault(obj);
    }

    private int getDictionarySize(d dVar) throws IOException {
        byte[] bArr = dVar.properties;
        if (bArr == null) {
            k3.y("Missing LZMA2 properties");
            return 0;
        }
        if (bArr.length < 1) {
            k3.y("LZMA2 properties too short");
            return 0;
        }
        byte b = bArr[0];
        int i = b & 255;
        if ((b & 192) != 0) {
            k3.y("Unsupported LZMA2 property bits");
            return 0;
        }
        if (i > 40) {
            k3.y("Dictionary larger than 4GiB maximum size");
            return 0;
        }
        if (i == 40) {
            return -1;
        }
        return ((b & 1) | 2) << ((i / 2) + 11);
    }

    private LZMA2Options getOptions(Object obj) {
        if (obj instanceof LZMA2Options) {
            return (LZMA2Options) obj;
        }
        LZMA2Options lZMA2Options = new LZMA2Options();
        lZMA2Options.setDictSize(numberOptionOrDefault(obj));
        return lZMA2Options;
    }

    private int numberOptionOrDefault(Object obj) {
        return defpackage.k.toInt(obj, 8388608);
    }

    @Override // defpackage.k
    public InputStream decode(String str, InputStream inputStream, long j, d dVar, byte[] bArr, int i) throws IOException {
        try {
            int dictionarySize = getDictionarySize(dVar);
            int memoryUsage = LZMA2InputStream.getMemoryUsage(dictionarySize);
            if (memoryUsage <= i) {
                return new LZMA2InputStream(inputStream, dictionarySize);
            }
            throw new MemoryLimitException(memoryUsage, i);
        } catch (IllegalArgumentException e) {
            throw new IOException(e);
        }
    }

    @Override // defpackage.k
    public OutputStream encode(OutputStream outputStream, Object obj) {
        return getOptions(obj).getOutputStream(new FinishableWrapperOutputStream(outputStream));
    }

    @Override // defpackage.k
    public byte[] getOptionsAsProperties(Object obj) {
        int dictSize = getDictSize(obj);
        int iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(dictSize);
        return new byte[]{(byte) (((19 - iNumberOfLeadingZeros) * 2) + ((dictSize >>> (30 - iNumberOfLeadingZeros)) - 2))};
    }

    @Override // defpackage.k
    public Object getOptionsFromCoder(d dVar, InputStream inputStream) {
        return Integer.valueOf(getDictionarySize(dVar));
    }
}
