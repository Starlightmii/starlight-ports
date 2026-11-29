package org.apache.commons.compress.archivers.sevenz;

import defpackage.k3;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.apache.commons.compress.MemoryLimitException;
import org.apache.commons.compress.utils.ByteUtils;
import org.apache.commons.compress.utils.FlushShieldFilterOutputStream;
import org.tukaani.xz.LZMA2Options;
import org.tukaani.xz.LZMAInputStream;
import org.tukaani.xz.LZMAOutputStream;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class i extends defpackage.k {
    public i() {
        super(LZMA2Options.class, Number.class);
    }

    private int getDictionarySize(d dVar) {
        return (int) ByteUtils.fromLittleEndian(dVar.properties, 1, 4);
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
        byte[] bArr2 = dVar.properties;
        if (bArr2 == null) {
            k3.y("Missing LZMA properties");
            return null;
        }
        if (bArr2.length < 1) {
            k3.y("LZMA properties too short");
            return null;
        }
        byte b = bArr2[0];
        int dictionarySize = getDictionarySize(dVar);
        if (dictionarySize > 2147483632) {
            k3.v(str, "Dictionary larger than 4GiB maximum size used in ");
            return null;
        }
        int memoryUsage = LZMAInputStream.getMemoryUsage(dictionarySize, b);
        if (memoryUsage > i) {
            throw new MemoryLimitException(memoryUsage, i);
        }
        LZMAInputStream lZMAInputStream = new LZMAInputStream(inputStream, j, b, dictionarySize);
        lZMAInputStream.enableRelaxedEndCondition();
        return lZMAInputStream;
    }

    @Override // defpackage.k
    public OutputStream encode(OutputStream outputStream, Object obj) {
        return new FlushShieldFilterOutputStream(new LZMAOutputStream(outputStream, getOptions(obj), false));
    }

    @Override // defpackage.k
    public byte[] getOptionsAsProperties(Object obj) {
        LZMA2Options options = getOptions(obj);
        byte pb = (byte) ((((options.getPb() * 5) + options.getLp()) * 9) + options.getLc());
        int dictSize = options.getDictSize();
        byte[] bArr = new byte[5];
        bArr[0] = pb;
        ByteUtils.toLittleEndian(bArr, dictSize, 1, 4);
        return bArr;
    }

    @Override // defpackage.k
    public Object getOptionsFromCoder(d dVar, InputStream inputStream) throws IOException {
        byte[] bArr = dVar.properties;
        if (bArr == null) {
            k3.y("Missing LZMA properties");
            return null;
        }
        if (bArr.length < 1) {
            k3.y("LZMA properties too short");
            return null;
        }
        int i = bArr[0] & 255;
        int i2 = i / 45;
        int i3 = i - (i2 * 45);
        int i4 = i3 / 9;
        LZMA2Options lZMA2Options = new LZMA2Options();
        lZMA2Options.setPb(i2);
        lZMA2Options.setLcLp(i3 - (i4 * 9), i4);
        lZMA2Options.setDictSize(getDictionarySize(dVar));
        return lZMA2Options;
    }
}
