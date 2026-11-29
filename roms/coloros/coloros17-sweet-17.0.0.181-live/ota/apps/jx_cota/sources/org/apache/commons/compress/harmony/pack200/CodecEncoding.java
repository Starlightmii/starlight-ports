package org.apache.commons.compress.harmony.pack200;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: loaded from: classes.dex */
public class CodecEncoding {
    private static final int[] EMPTY_INT_ARRAY = new int[0];
    private static final BHSDCodec[] canonicalCodec;
    private static Map<BHSDCodec, Integer> canonicalCodecsToSpecifiers;

    static {
        BHSDCodec[] bHSDCodecArr = {null, new BHSDCodec(1, CpioConstants.C_IRUSR), new BHSDCodec(1, CpioConstants.C_IRUSR, 1), new BHSDCodec(1, CpioConstants.C_IRUSR, 0, 1), new BHSDCodec(1, CpioConstants.C_IRUSR, 1, 1), new BHSDCodec(2, CpioConstants.C_IRUSR), new BHSDCodec(2, CpioConstants.C_IRUSR, 1), new BHSDCodec(2, CpioConstants.C_IRUSR, 0, 1), new BHSDCodec(2, CpioConstants.C_IRUSR, 1, 1), new BHSDCodec(3, CpioConstants.C_IRUSR), new BHSDCodec(3, CpioConstants.C_IRUSR, 1), new BHSDCodec(3, CpioConstants.C_IRUSR, 0, 1), new BHSDCodec(3, CpioConstants.C_IRUSR, 1, 1), new BHSDCodec(4, CpioConstants.C_IRUSR), new BHSDCodec(4, CpioConstants.C_IRUSR, 1), new BHSDCodec(4, CpioConstants.C_IRUSR, 0, 1), new BHSDCodec(4, CpioConstants.C_IRUSR, 1, 1), new BHSDCodec(5, 4), new BHSDCodec(5, 4, 1), new BHSDCodec(5, 4, 2), new BHSDCodec(5, 16), new BHSDCodec(5, 16, 1), new BHSDCodec(5, 16, 2), new BHSDCodec(5, 32), new BHSDCodec(5, 32, 1), new BHSDCodec(5, 32, 2), new BHSDCodec(5, 64), new BHSDCodec(5, 64, 1), new BHSDCodec(5, 64, 2), new BHSDCodec(5, 128), new BHSDCodec(5, 128, 1), new BHSDCodec(5, 128, 2), new BHSDCodec(5, 4, 0, 1), new BHSDCodec(5, 4, 1, 1), new BHSDCodec(5, 4, 2, 1), new BHSDCodec(5, 16, 0, 1), new BHSDCodec(5, 16, 1, 1), new BHSDCodec(5, 16, 2, 1), new BHSDCodec(5, 32, 0, 1), new BHSDCodec(5, 32, 1, 1), new BHSDCodec(5, 32, 2, 1), new BHSDCodec(5, 64, 0, 1), new BHSDCodec(5, 64, 1, 1), new BHSDCodec(5, 64, 2, 1), new BHSDCodec(5, 128, 0, 1), new BHSDCodec(5, 128, 1, 1), new BHSDCodec(5, 128, 2, 1), new BHSDCodec(2, 192), new BHSDCodec(2, 224), new BHSDCodec(2, 240), new BHSDCodec(2, 248), new BHSDCodec(2, 252), new BHSDCodec(2, 8, 0, 1), new BHSDCodec(2, 8, 1, 1), new BHSDCodec(2, 16, 0, 1), new BHSDCodec(2, 16, 1, 1), new BHSDCodec(2, 32, 0, 1), new BHSDCodec(2, 32, 1, 1), new BHSDCodec(2, 64, 0, 1), new BHSDCodec(2, 64, 1, 1), new BHSDCodec(2, 128, 0, 1), new BHSDCodec(2, 128, 1, 1), new BHSDCodec(2, 192, 0, 1), new BHSDCodec(2, 192, 1, 1), new BHSDCodec(2, 224, 0, 1), new BHSDCodec(2, 224, 1, 1), new BHSDCodec(2, 240, 0, 1), new BHSDCodec(2, 240, 1, 1), new BHSDCodec(2, 248, 0, 1), new BHSDCodec(2, 248, 1, 1), new BHSDCodec(3, 192), new BHSDCodec(3, 224), new BHSDCodec(3, 240), new BHSDCodec(3, 248), new BHSDCodec(3, 252), new BHSDCodec(3, 8, 0, 1), new BHSDCodec(3, 8, 1, 1), new BHSDCodec(3, 16, 0, 1), new BHSDCodec(3, 16, 1, 1), new BHSDCodec(3, 32, 0, 1), new BHSDCodec(3, 32, 1, 1), new BHSDCodec(3, 64, 0, 1), new BHSDCodec(3, 64, 1, 1), new BHSDCodec(3, 128, 0, 1), new BHSDCodec(3, 128, 1, 1), new BHSDCodec(3, 192, 0, 1), new BHSDCodec(3, 192, 1, 1), new BHSDCodec(3, 224, 0, 1), new BHSDCodec(3, 224, 1, 1), new BHSDCodec(3, 240, 0, 1), new BHSDCodec(3, 240, 1, 1), new BHSDCodec(3, 248, 0, 1), new BHSDCodec(3, 248, 1, 1), new BHSDCodec(4, 192), new BHSDCodec(4, 224), new BHSDCodec(4, 240), new BHSDCodec(4, 248), new BHSDCodec(4, 252), new BHSDCodec(4, 8, 0, 1), new BHSDCodec(4, 8, 1, 1), new BHSDCodec(4, 16, 0, 1), new BHSDCodec(4, 16, 1, 1), new BHSDCodec(4, 32, 0, 1), new BHSDCodec(4, 32, 1, 1), new BHSDCodec(4, 64, 0, 1), new BHSDCodec(4, 64, 1, 1), new BHSDCodec(4, 128, 0, 1), new BHSDCodec(4, 128, 1, 1), new BHSDCodec(4, 192, 0, 1), new BHSDCodec(4, 192, 1, 1), new BHSDCodec(4, 224, 0, 1), new BHSDCodec(4, 224, 1, 1), new BHSDCodec(4, 240, 0, 1), new BHSDCodec(4, 240, 1, 1), new BHSDCodec(4, 248, 0, 1), new BHSDCodec(4, 248, 1, 1)};
        canonicalCodec = bHSDCodecArr;
        HashMap map = new HashMap(bHSDCodecArr.length);
        int i7 = 0;
        while (true) {
            BHSDCodec[] bHSDCodecArr2 = canonicalCodec;
            if (i7 >= bHSDCodecArr2.length) {
                canonicalCodecsToSpecifiers = map;
                return;
            } else {
                map.put(bHSDCodecArr2[i7], Integer.valueOf(i7));
                i7++;
            }
        }
    }

    public static BHSDCodec getCanonicalCodec(int i7) {
        return canonicalCodec[i7];
    }

    public static Codec getCodec(int i7, InputStream inputStream, Codec codec) throws IOException {
        boolean z10;
        BHSDCodec[] bHSDCodecArr = canonicalCodec;
        if (bHSDCodecArr.length != 116) {
            throw new Error("Canonical encodings have been incorrectly modified");
        }
        if (i7 < 0) {
            throw new IllegalArgumentException("Encoding cannot be less than zero");
        }
        if (i7 == 0) {
            return codec;
        }
        if (i7 <= 115) {
            return bHSDCodecArr[i7];
        }
        if (i7 == 116) {
            int i10 = inputStream.read();
            if (i10 == -1) {
                throw new EOFException("End of buffer read whilst trying to decode codec");
            }
            int i11 = i10 & 1;
            int i12 = (i10 >> 1) & 3;
            int i13 = ((i10 >> 3) & 7) + 1;
            int i14 = inputStream.read();
            if (i14 != -1) {
                return new BHSDCodec(i13, i14 + 1, i12, i11);
            }
            throw new EOFException("End of buffer read whilst trying to decode codec");
        }
        if (i7 >= 117 && i7 <= 140) {
            int i15 = i7 - 117;
            int i16 = i15 & 3;
            boolean z11 = ((i15 >> 2) & 1) == 1;
            boolean z12 = ((i15 >> 3) & 1) == 1;
            z10 = ((i15 >> 4) & 1) == 1;
            if (z12 && z10) {
                throw new Pack200Exception("ADef and BDef should never both be true");
            }
            int iPow = ((z11 ? inputStream.read() : 3) + 1) * ((int) Math.pow(16.0d, i16));
            Codec codec2 = z12 ? codec : getCodec(inputStream.read(), inputStream, codec);
            if (!z10) {
                codec = getCodec(inputStream.read(), inputStream, codec);
            }
            return new RunCodec(iPow, codec2, codec);
        }
        if (i7 < 141 || i7 > 188) {
            throw new Pack200Exception(a0.c.l("Invalid codec encoding byte (", i7, ") found"));
        }
        int i17 = i7 - 141;
        boolean z13 = (i17 & 1) == 1;
        boolean z14 = ((i17 >> 1) & 1) == 1;
        int i18 = i17 >> 2;
        z10 = i18 != 0;
        int i19 = new int[]{0, 4, 8, 16, 32, 64, 128, 192, 224, 240, 248, 252}[i18];
        if (z10) {
            Codec codec3 = z13 ? codec : getCodec(inputStream.read(), inputStream, codec);
            if (!z14) {
                codec = getCodec(inputStream.read(), inputStream, codec);
            }
            return new PopulationCodec(codec3, i19, codec);
        }
        Codec codec4 = z13 ? codec : getCodec(inputStream.read(), inputStream, codec);
        Codec codec5 = getCodec(inputStream.read(), inputStream, codec);
        if (!z14) {
            codec = getCodec(inputStream.read(), inputStream, codec);
        }
        return new PopulationCodec(codec4, codec5, codec);
    }

    /* JADX WARN: Code duplicated, block: B:67:0x010c  */
    public static int[] getSpecifier(Codec codec, Codec codec2) {
        int iBinarySearch;
        int i7;
        int i10;
        int i11 = 2;
        if (canonicalCodecsToSpecifiers.containsKey(codec)) {
            return new int[]{canonicalCodecsToSpecifiers.get(codec).intValue()};
        }
        if (codec instanceof BHSDCodec) {
            BHSDCodec bHSDCodec = (BHSDCodec) codec;
            return new int[]{116, ((bHSDCodec.getB() - 1) * 8) + (bHSDCodec.getS() * 2) + (bHSDCodec.isDelta() ? 1 : 0), bHSDCodec.getH() - 1};
        }
        int i12 = 0;
        if (codec instanceof RunCodec) {
            RunCodec runCodec = (RunCodec) codec;
            int k8 = runCodec.getK();
            if (k8 <= 256) {
                i7 = k8 - 1;
                i10 = 0;
            } else if (k8 <= 4096) {
                i7 = (k8 / 16) - 1;
                i10 = 1;
            } else if (k8 <= 65536) {
                i7 = (k8 / CpioConstants.C_IRUSR) - 1;
                i10 = 2;
            } else {
                i7 = (k8 / 4096) - 1;
                i10 = 3;
            }
            Codec aCodec = runCodec.getACodec();
            Codec bCodec = runCodec.getBCodec();
            int i13 = aCodec.equals(codec2) ? 1 : bCodec.equals(codec2) ? 2 : 0;
            int i14 = (i13 * 8) + i10 + 117 + (i7 == 3 ? 0 : 4);
            int[] specifier = i13 == 1 ? EMPTY_INT_ARRAY : getSpecifier(aCodec, codec2);
            int[] specifier2 = i13 == 2 ? EMPTY_INT_ARRAY : getSpecifier(bCodec, codec2);
            int[] iArr = new int[(i7 == 3 ? 0 : 1) + 1 + specifier.length + specifier2.length];
            iArr[0] = i14;
            if (i7 != 3) {
                iArr[1] = i7;
            } else {
                i11 = 1;
            }
            for (int i15 : specifier) {
                iArr[i11] = i15;
                i11++;
            }
            int length = specifier2.length;
            while (i12 < length) {
                iArr[i11] = specifier2[i12];
                i11++;
                i12++;
            }
            return iArr;
        }
        if (!(codec instanceof PopulationCodec)) {
            return null;
        }
        PopulationCodec populationCodec = (PopulationCodec) codec;
        Codec tokenCodec = populationCodec.getTokenCodec();
        Codec favouredCodec = populationCodec.getFavouredCodec();
        Codec unfavouredCodec = populationCodec.getUnfavouredCodec();
        boolean zEquals = favouredCodec.equals(codec2);
        boolean zEquals2 = unfavouredCodec.equals(codec2);
        if (populationCodec.getFavoured() == null) {
            iBinarySearch = 0;
        } else if (tokenCodec == Codec.BYTE1) {
            iBinarySearch = 1;
        } else if (tokenCodec instanceof BHSDCodec) {
            BHSDCodec bHSDCodec2 = (BHSDCodec) tokenCodec;
            if (bHSDCodec2.getS() != 0 || (iBinarySearch = Arrays.binarySearch(new int[]{4, 8, 16, 32, 64, 128, 192, 224, 240, 248, 252}, CpioConstants.C_IRUSR - bHSDCodec2.getH())) == -1) {
                iBinarySearch = 0;
            }
        } else {
            iBinarySearch = 0;
        }
        int i16 = (4 * iBinarySearch) + (2 * (zEquals2 ? 1 : 0)) + (zEquals ? 1 : 0) + 141;
        int[] specifier3 = zEquals ? EMPTY_INT_ARRAY : getSpecifier(favouredCodec, codec2);
        int[] specifier4 = iBinarySearch != 0 ? EMPTY_INT_ARRAY : getSpecifier(tokenCodec, codec2);
        int[] specifier5 = zEquals2 ? EMPTY_INT_ARRAY : getSpecifier(unfavouredCodec, codec2);
        int[] iArr2 = new int[specifier3.length + 1 + specifier5.length + specifier4.length];
        iArr2[0] = i16;
        int i17 = 1;
        for (int i18 : specifier3) {
            iArr2[i17] = i18;
            i17++;
        }
        for (int i19 : specifier4) {
            iArr2[i17] = i19;
            i17++;
        }
        int length2 = specifier5.length;
        while (i12 < length2) {
            iArr2[i17] = specifier5[i12];
            i17++;
            i12++;
        }
        return iArr2;
    }

    public static int getSpecifierForDefaultCodec(BHSDCodec bHSDCodec) {
        return getSpecifier(bHSDCodec, null)[0];
    }
}
