package org.apache.commons.compress.harmony.pack200;

import java.io.InputStream;
import java.util.Arrays;
import org.apache.commons.compress.utils.ExactMath;

/* JADX INFO: loaded from: classes.dex */
public class RunCodec extends Codec {
    private final Codec aCodec;
    private final Codec bCodec;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f7653k;
    private int last;

    public RunCodec(int i7, Codec codec, Codec codec2) throws Pack200Exception {
        if (i7 <= 0) {
            throw new Pack200Exception("Cannot have a RunCodec for a negative number of numbers");
        }
        if (codec == null || codec2 == null) {
            throw new Pack200Exception("Must supply both codecs for a RunCodec");
        }
        this.f7653k = i7;
        this.aCodec = codec;
        this.bCodec = codec2;
    }

    private int normalise(int i7, Codec codec) {
        if (codec instanceof BHSDCodec) {
            BHSDCodec bHSDCodec = (BHSDCodec) codec;
            if (bHSDCodec.isDelta()) {
                long jCardinality = bHSDCodec.cardinality();
                while (true) {
                    long j = i7;
                    if (j <= bHSDCodec.largest()) {
                        break;
                    }
                    i7 = (int) (j - jCardinality);
                }
                while (i7 < bHSDCodec.smallest()) {
                    i7 = ExactMath.add(i7, jCardinality);
                }
            }
        }
        return i7;
    }

    @Override // org.apache.commons.compress.harmony.pack200.Codec
    public int decode(InputStream inputStream) {
        return decode(inputStream, this.last);
    }

    @Override // org.apache.commons.compress.harmony.pack200.Codec
    public int[] decodeInts(int i7, InputStream inputStream) {
        int[] iArrDecodeInts = this.aCodec.decodeInts(this.f7653k, inputStream);
        normalise(iArrDecodeInts, this.aCodec);
        int[] iArrDecodeInts2 = this.bCodec.decodeInts(i7 - this.f7653k, inputStream);
        normalise(iArrDecodeInts2, this.bCodec);
        int[] iArr = new int[check(i7, inputStream)];
        System.arraycopy(iArrDecodeInts, 0, iArr, 0, this.f7653k);
        int i10 = this.f7653k;
        System.arraycopy(iArrDecodeInts2, 0, iArr, i10, i7 - i10);
        this.lastBandLength = this.aCodec.lastBandLength + this.bCodec.lastBandLength;
        return iArr;
    }

    @Override // org.apache.commons.compress.harmony.pack200.Codec
    public byte[] encode(int i7) throws Pack200Exception {
        throw new Pack200Exception("Must encode entire band at once with a RunCodec");
    }

    public Codec getACodec() {
        return this.aCodec;
    }

    public Codec getBCodec() {
        return this.bCodec;
    }

    public int getK() {
        return this.f7653k;
    }

    public String toString() {
        return "RunCodec[k=" + this.f7653k + ";aCodec=" + this.aCodec + "bCodec=" + this.bCodec + "]";
    }

    @Override // org.apache.commons.compress.harmony.pack200.Codec
    public int decode(InputStream inputStream, long j) {
        int i7 = this.f7653k - 1;
        this.f7653k = i7;
        if (i7 >= 0) {
            int iDecode = this.aCodec.decode(inputStream, this.last);
            this.last = this.f7653k == 0 ? 0 : iDecode;
            return normalise(iDecode, this.aCodec);
        }
        int iDecode2 = this.bCodec.decode(inputStream, this.last);
        this.last = iDecode2;
        return normalise(iDecode2, this.bCodec);
    }

    @Override // org.apache.commons.compress.harmony.pack200.Codec
    public byte[] encode(int i7, int i10) throws Pack200Exception {
        throw new Pack200Exception("Must encode entire band at once with a RunCodec");
    }

    private void normalise(int[] iArr, Codec codec) {
        int i7 = 0;
        if (codec instanceof BHSDCodec) {
            BHSDCodec bHSDCodec = (BHSDCodec) codec;
            if (bHSDCodec.isDelta()) {
                long jCardinality = bHSDCodec.cardinality();
                while (i7 < iArr.length) {
                    while (iArr[i7] > bHSDCodec.largest()) {
                        iArr[i7] = (int) (((long) iArr[i7]) - jCardinality);
                    }
                    while (iArr[i7] < bHSDCodec.smallest()) {
                        iArr[i7] = ExactMath.add(iArr[i7], jCardinality);
                    }
                    i7++;
                }
                return;
            }
            return;
        }
        if (codec instanceof PopulationCodec) {
            PopulationCodec populationCodec = (PopulationCodec) codec;
            int[] iArr2 = (int[]) populationCodec.getFavoured().clone();
            Arrays.sort(iArr2);
            while (i7 < iArr.length) {
                Codec favouredCodec = Arrays.binarySearch(iArr2, iArr[i7]) > -1 ? populationCodec.getFavouredCodec() : populationCodec.getUnfavouredCodec();
                if (favouredCodec instanceof BHSDCodec) {
                    BHSDCodec bHSDCodec2 = (BHSDCodec) favouredCodec;
                    if (bHSDCodec2.isDelta()) {
                        long jCardinality2 = bHSDCodec2.cardinality();
                        while (iArr[i7] > bHSDCodec2.largest()) {
                            iArr[i7] = (int) (((long) iArr[i7]) - jCardinality2);
                        }
                        while (iArr[i7] < bHSDCodec2.smallest()) {
                            iArr[i7] = ExactMath.add(iArr[i7], jCardinality2);
                        }
                    }
                }
                i7++;
            }
        }
    }
}
