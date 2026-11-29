package org.apache.commons.compress.harmony.pack200;

import java.io.EOFException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.function.IntToLongFunction;
import org.apache.commons.compress.utils.ExactMath;

/* JADX INFO: loaded from: classes.dex */
public final class BHSDCodec extends Codec {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f7648b;
    private long cardinality;
    private final int d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f7649h;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f7650l;
    private final long largest;
    private final long[] powers;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int f7651s;
    private final long smallest;

    public BHSDCodec(int i7, int i10) {
        this(i7, i10, 0, 0);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0045  */
    /* JADX WARN: Code duplicated, block: B:20:0x004b  */
    private long calculateLargest() {
        long jCardinality;
        long jCardinality2;
        long j;
        if (this.d == 1) {
            return new BHSDCodec(this.f7648b, this.f7649h).largest();
        }
        int i7 = this.f7651s;
        if (i7 != 0) {
            if (i7 == 1) {
                jCardinality = cardinality() / 2;
            } else {
                if (i7 != 2) {
                    throw new Error("Unknown s value");
                }
                jCardinality2 = ((cardinality() * 3) / 4) - 1;
            }
            if (this.f7651s == 0) {
                j = 4294967294L;
            } else {
                j = 2147483647L;
            }
            return Math.min(j - 1, jCardinality2);
        }
        jCardinality = cardinality();
        jCardinality2 = jCardinality - 1;
        if (this.f7651s == 0) {
            j = 4294967294L;
        } else {
            j = 2147483647L;
        }
        return Math.min(j - 1, jCardinality2);
    }

    private long calculateSmallest() {
        if (this.d == 1 || !isSigned()) {
            return this.cardinality >= 4294967296L ? -2147483648L : 0L;
        }
        return Math.max(-2147483648L, (-cardinality()) / ((long) (1 << this.f7651s)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ long lambda$new$0(int i7, int i10) {
        return (long) Math.pow(i7, i10);
    }

    public long cardinality() {
        return this.cardinality;
    }

    @Override // org.apache.commons.compress.harmony.pack200.Codec
    public int decode(InputStream inputStream) throws Pack200Exception {
        if (this.d == 0) {
            return decode(inputStream, 0L);
        }
        throw new Pack200Exception("Delta encoding used without passing in last value; this is a coding error");
    }

    @Override // org.apache.commons.compress.harmony.pack200.Codec
    public int[] decodeInts(int i7, InputStream inputStream) {
        int[] iArrDecodeInts = super.decodeInts(i7, inputStream);
        if (isDelta()) {
            for (int i10 = 0; i10 < iArrDecodeInts.length; i10++) {
                while (true) {
                    int i11 = iArrDecodeInts[i10];
                    if (i11 <= this.largest) {
                        break;
                    }
                    iArrDecodeInts[i10] = (int) (((long) i11) - this.cardinality);
                }
                while (true) {
                    int i12 = iArrDecodeInts[i10];
                    if (i12 < this.smallest) {
                        iArrDecodeInts[i10] = ExactMath.add(i12, this.cardinality);
                    }
                }
            }
        }
        return iArrDecodeInts;
    }

    @Override // org.apache.commons.compress.harmony.pack200.Codec
    public byte[] encode(int i7) {
        return encode(i7, 0);
    }

    public boolean encodes(long j) {
        return j >= this.smallest && j <= this.largest;
    }

    public boolean equals(Object obj) {
        if (obj instanceof BHSDCodec) {
            BHSDCodec bHSDCodec = (BHSDCodec) obj;
            if (bHSDCodec.f7648b == this.f7648b && bHSDCodec.f7649h == this.f7649h && bHSDCodec.f7651s == this.f7651s && bHSDCodec.d == this.d) {
                return true;
            }
        }
        return false;
    }

    public int getB() {
        return this.f7648b;
    }

    public int getH() {
        return this.f7649h;
    }

    public int getL() {
        return this.f7650l;
    }

    public int getS() {
        return this.f7651s;
    }

    public int hashCode() {
        return (((((this.f7648b * 37) + this.f7649h) * 37) + this.f7651s) * 37) + this.d;
    }

    public boolean isDelta() {
        return this.d != 0;
    }

    public boolean isSigned() {
        return this.f7651s != 0;
    }

    public long largest() {
        return this.largest;
    }

    public long smallest() {
        return this.smallest;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(11);
        sb.append('(');
        sb.append(this.f7648b);
        sb.append(',');
        sb.append(this.f7649h);
        if (this.f7651s != 0 || this.d != 0) {
            sb.append(',');
            sb.append(this.f7651s);
        }
        if (this.d != 0) {
            sb.append(',');
            sb.append(this.d);
        }
        sb.append(')');
        return sb.toString();
    }

    public BHSDCodec(int i7, int i10, int i11) {
        this(i7, i10, i11, 0);
    }

    @Override // org.apache.commons.compress.harmony.pack200.Codec
    public byte[] encode(int i7, int i10) throws Pack200Exception {
        long j;
        long jMin = i7;
        if (!encodes(jMin)) {
            throw new Pack200Exception("The codec " + this + " does not encode the value " + i7);
        }
        if (isDelta()) {
            jMin -= (long) i10;
        }
        if (isSigned()) {
            if (jMin < -2147483648L) {
                jMin += 4294967296L;
            } else if (jMin > 2147483647L) {
                jMin -= 4294967296L;
            }
            if (jMin < 0) {
                jMin = ((-jMin) << this.f7651s) - 1;
            } else {
                int i11 = this.f7651s;
                jMin = i11 == 1 ? jMin << i11 : jMin + ((jMin - (jMin % 3)) / 3);
            }
        } else if (jMin < 0) {
            jMin += Math.min(this.cardinality, 4294967296L);
        }
        if (jMin < 0) {
            throw new Pack200Exception("unable to encode");
        }
        ArrayList arrayList = new ArrayList();
        for (int i12 = 0; i12 < this.f7648b; i12++) {
            if (jMin < this.f7650l) {
                j = jMin;
            } else {
                j = jMin % ((long) this.f7649h);
                while (j < this.f7650l) {
                    j += (long) this.f7649h;
                }
            }
            arrayList.add(Byte.valueOf((byte) j));
            if (j < this.f7650l) {
                break;
            }
            jMin = (jMin - j) / ((long) this.f7649h);
        }
        int size = arrayList.size();
        byte[] bArr = new byte[size];
        for (int i13 = 0; i13 < size; i13++) {
            bArr[i13] = ((Byte) arrayList.get(i13)).byteValue();
        }
        return bArr;
    }

    public BHSDCodec(int i7, final int i10, int i11, int i12) {
        if (i7 < 1 || i7 > 5) {
            throw new IllegalArgumentException("1<=b<=5");
        }
        if (i10 < 1 || i10 > 256) {
            throw new IllegalArgumentException("1<=h<=256");
        }
        if (i11 < 0 || i11 > 2) {
            throw new IllegalArgumentException("0<=s<=2");
        }
        if (i12 < 0 || i12 > 1) {
            throw new IllegalArgumentException("0<=d<=1");
        }
        if (i7 == 1 && i10 != 256) {
            throw new IllegalArgumentException("b=1 -> h=256");
        }
        if (i10 == 256 && i7 == 5) {
            throw new IllegalArgumentException("h=256 -> b!=5");
        }
        this.f7648b = i7;
        this.f7649h = i10;
        this.f7651s = i11;
        this.d = i12;
        int i13 = 256 - i10;
        this.f7650l = i13;
        if (i10 == 1) {
            this.cardinality = (i7 * 255) + 1;
        } else {
            double d = i10;
            double d2 = i7;
            this.cardinality = (long) (Math.pow(d, d2) + ((long) (((1.0d - Math.pow(d, d2)) * ((double) i13)) / ((double) (1 - i10)))));
        }
        this.smallest = calculateSmallest();
        this.largest = calculateLargest();
        long[] jArr = new long[i7];
        this.powers = jArr;
        Arrays.setAll(jArr, new IntToLongFunction() { // from class: org.apache.commons.compress.harmony.pack200.c
            @Override // java.util.function.IntToLongFunction
            public final long applyAsLong(int i14) {
                return BHSDCodec.lambda$new$0(i10, i14);
            }
        });
    }

    @Override // org.apache.commons.compress.harmony.pack200.Codec
    public int decode(InputStream inputStream, long j) throws EOFException {
        long j3;
        int i7 = 0;
        long j4 = 0;
        do {
            j3 = inputStream.read();
            this.lastBandLength++;
            j4 += this.powers[i7] * j3;
            i7++;
            if (j3 < this.f7650l) {
                break;
            }
        } while (i7 < this.f7648b);
        if (j3 != -1) {
            if (isSigned()) {
                int i10 = this.f7651s;
                long j6 = (1 << i10) - 1;
                j4 = (j4 & j6) == j6 ? ~(j4 >>> i10) : j4 - (j4 >>> i10);
            }
            if (isDelta()) {
                j4 += j;
            }
            return (int) j4;
        }
        throw new EOFException("End of stream reached whilst decoding");
    }

    @Override // org.apache.commons.compress.harmony.pack200.Codec
    public int[] decodeInts(int i7, InputStream inputStream, int i10) {
        int[] iArrDecodeInts = super.decodeInts(i7, inputStream, i10);
        if (isDelta()) {
            for (int i11 = 0; i11 < iArrDecodeInts.length; i11++) {
                while (true) {
                    int i12 = iArrDecodeInts[i11];
                    if (i12 <= this.largest) {
                        break;
                    }
                    iArrDecodeInts[i11] = (int) (((long) i12) - this.cardinality);
                }
                while (true) {
                    int i13 = iArrDecodeInts[i11];
                    if (i13 < this.smallest) {
                        iArrDecodeInts[i11] = ExactMath.add(i13, this.cardinality);
                    }
                }
            }
        }
        return iArrDecodeInts;
    }
}
