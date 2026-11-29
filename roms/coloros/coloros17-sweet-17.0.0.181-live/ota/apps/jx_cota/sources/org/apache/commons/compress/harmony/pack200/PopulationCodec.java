package org.apache.commons.compress.harmony.pack200;

import java.io.InputStream;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class PopulationCodec extends Codec {
    private int[] favoured;
    private final Codec favouredCodec;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f7652l;
    private Codec tokenCodec;
    private final Codec unfavouredCodec;

    public PopulationCodec(Codec codec, Codec codec2, Codec codec3) {
        this.favouredCodec = codec;
        this.tokenCodec = codec2;
        this.unfavouredCodec = codec3;
    }

    @Override // org.apache.commons.compress.harmony.pack200.Codec
    public int decode(InputStream inputStream) throws Pack200Exception {
        throw new Pack200Exception("Population encoding does not work unless the number of elements are known");
    }

    @Override // org.apache.commons.compress.harmony.pack200.Codec
    public int[] decodeInts(int i7, InputStream inputStream) throws Pack200Exception {
        this.lastBandLength = 0;
        this.favoured = new int[check(i7, inputStream)];
        int i10 = Integer.MAX_VALUE;
        int i11 = 0;
        int i12 = -1;
        while (true) {
            int iDecode = this.favouredCodec.decode(inputStream, i11);
            if (i12 > -1 && (iDecode == i10 || iDecode == i11)) {
                break;
            }
            i12++;
            this.favoured[i12] = iDecode;
            int iAbs = Math.abs(i10);
            int iAbs2 = Math.abs(iDecode);
            if (iAbs > iAbs2) {
                i10 = iDecode;
            } else if (iAbs == iAbs2) {
                i10 = iAbs;
            }
            i11 = iDecode;
        }
        this.lastBandLength += i12;
        if (this.tokenCodec == null) {
            if (i12 < 256) {
                this.tokenCodec = Codec.BYTE1;
            } else {
                int i13 = 1;
                while (true) {
                    i13++;
                    if (i13 >= 5) {
                        break;
                    }
                    BHSDCodec bHSDCodec = new BHSDCodec(i13, 256 - this.f7652l, 0);
                    if (bHSDCodec.encodes(i12)) {
                        this.tokenCodec = bHSDCodec;
                        break;
                    }
                }
                if (this.tokenCodec == null) {
                    StringBuilder sbS = a0.c.s("Cannot calculate token codec from ", i12, " and ");
                    sbS.append(this.f7652l);
                    throw new Pack200Exception(sbS.toString());
                }
            }
        }
        this.lastBandLength += i7;
        int[] iArrDecodeInts = this.tokenCodec.decodeInts(i7, inputStream);
        int iDecode2 = 0;
        for (int i14 = 0; i14 < i7; i14++) {
            int i15 = iArrDecodeInts[i14];
            if (i15 == 0) {
                this.lastBandLength++;
                iDecode2 = this.unfavouredCodec.decode(inputStream, iDecode2);
                iArrDecodeInts[i14] = iDecode2;
            } else {
                iArrDecodeInts[i14] = this.favoured[i15 - 1];
            }
        }
        return iArrDecodeInts;
    }

    @Override // org.apache.commons.compress.harmony.pack200.Codec
    public byte[] encode(int i7) throws Pack200Exception {
        throw new Pack200Exception("Population encoding does not work unless the number of elements are known");
    }

    public int[] getFavoured() {
        return this.favoured;
    }

    public Codec getFavouredCodec() {
        return this.favouredCodec;
    }

    public Codec getTokenCodec() {
        return this.tokenCodec;
    }

    public Codec getUnfavouredCodec() {
        return this.unfavouredCodec;
    }

    @Override // org.apache.commons.compress.harmony.pack200.Codec
    public int decode(InputStream inputStream, long j) throws Pack200Exception {
        throw new Pack200Exception("Population encoding does not work unless the number of elements are known");
    }

    @Override // org.apache.commons.compress.harmony.pack200.Codec
    public byte[] encode(int i7, int i10) throws Pack200Exception {
        throw new Pack200Exception("Population encoding does not work unless the number of elements are known");
    }

    public byte[] encode(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length + 1);
        iArrCopyOf[iArrCopyOf.length - 1] = iArr[iArr.length - 1];
        byte[] bArrEncode = this.favouredCodec.encode(iArrCopyOf);
        byte[] bArrEncode2 = this.tokenCodec.encode(iArr2);
        byte[] bArrEncode3 = this.unfavouredCodec.encode(iArr3);
        byte[] bArr = new byte[bArrEncode.length + bArrEncode2.length + bArrEncode3.length];
        System.arraycopy(bArrEncode, 0, bArr, 0, bArrEncode.length);
        System.arraycopy(bArrEncode2, 0, bArr, bArrEncode.length, bArrEncode2.length);
        System.arraycopy(bArrEncode3, 0, bArr, bArrEncode.length + bArrEncode2.length, bArrEncode3.length);
        return bArr;
    }

    public PopulationCodec(Codec codec, int i7, Codec codec2) {
        if (i7 < 256 && i7 > 0) {
            this.favouredCodec = codec;
            this.f7652l = i7;
            this.unfavouredCodec = codec2;
            return;
        }
        throw new IllegalArgumentException("L must be between 1..255");
    }
}
