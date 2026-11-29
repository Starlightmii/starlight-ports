package com.google.common.hash;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.math.RoundingMode;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLongArray;
import java.util.function.Supplier;
import java.util.stream.Collector;

/* JADX INFO: loaded from: classes.dex */
public final class BloomFilter<T> implements com.google.common.base.w, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final double f6578a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final double f6579b;
    public static final /* synthetic */ int c = 0;
    private static final long serialVersionUID = 912559;
    private final h bits;
    private final Funnel<? super T> funnel;
    private final int numHashFunctions;
    private final Strategy strategy;

    public static final class SerialForm<T> implements Serializable {
        private static final long serialVersionUID = 1;
        final long[] data;
        final Funnel<? super T> funnel;
        final int numHashFunctions;
        final Strategy strategy;

        public SerialForm(BloomFilter<T> bloomFilter) {
            this.data = h.e(((BloomFilter) bloomFilter).bits.f6609a);
            this.numHashFunctions = ((BloomFilter) bloomFilter).numHashFunctions;
            this.funnel = ((BloomFilter) bloomFilter).funnel;
            this.strategy = ((BloomFilter) bloomFilter).strategy;
        }

        public Object readResolve() {
            return new BloomFilter(new h(this.data), this.numHashFunctions, this.funnel, this.strategy);
        }
    }

    public interface Strategy extends Serializable {
        <T> boolean mightContain(T t4, Funnel<? super T> funnel, int i9, h hVar);

        int ordinal();

        <T> boolean put(T t4, Funnel<? super T> funnel, int i9, h hVar);
    }

    static {
        double dLog = Math.log(2.0d);
        f6578a = dLog;
        f6579b = dLog * dLog;
    }

    public static <T> BloomFilter<T> create(Funnel<? super T> funnel, int i9, double d) {
        return create(funnel, i9, d);
    }

    public static long optimalNumOfBits(long j2, double d) {
        if (d == 0.0d) {
            d = Double.MIN_VALUE;
        }
        return (long) ((Math.log(d) * (-j2)) / f6579b);
    }

    public static int optimalNumOfHashFunctions(double d) {
        return Math.max(1, (int) Math.round((-Math.log(d)) / f6578a));
    }

    public static <T> BloomFilter<T> readFrom(InputStream inputStream, Funnel<? super T> funnel) throws IOException {
        int i9;
        int unsignedInt;
        com.google.common.base.y.l(inputStream, "InputStream");
        com.google.common.base.y.l(funnel, "Funnel");
        int i10 = -1;
        try {
            try {
                DataInputStream dataInputStream = new DataInputStream(inputStream);
                byte b4 = dataInputStream.readByte();
                try {
                    unsignedInt = Byte.toUnsignedInt(dataInputStream.readByte());
                    try {
                        i10 = dataInputStream.readInt();
                        BloomFilterStrategies bloomFilterStrategies = BloomFilterStrategies.values()[b4];
                        h hVar = new h(Math.multiplyExact(i10, 64L));
                        for (int i11 = 0; i11 < i10; i11++) {
                            hVar.c(i11, dataInputStream.readLong());
                        }
                        return new BloomFilter<>(hVar, unsignedInt, funnel, bloomFilterStrategies);
                    } catch (Exception e3) {
                        e = e3;
                        int i12 = i10;
                        i10 = b4;
                        i9 = i12;
                        StringBuilder sbT = androidx.view.e.t("Unable to deserialize BloomFilter from InputStream. strategyOrdinal: ", i10, " numHashFunctions: ", unsignedInt, " dataLength: ");
                        sbT.append(i9);
                        throw new IOException(sbT.toString(), e);
                    }
                } catch (Exception e10) {
                    e = e10;
                    unsignedInt = -1;
                    i10 = b4;
                    i9 = -1;
                }
            } catch (IOException e11) {
                throw e11;
            }
        } catch (Exception e12) {
            e = e12;
            i9 = -1;
            unsignedInt = -1;
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static <T> Collector<T, ?, BloomFilter<T>> toBloomFilter(Funnel<? super T> funnel, long j2) {
        return toBloomFilter(funnel, j2, 0.03d);
    }

    private Object writeReplace() {
        return new SerialForm(this);
    }

    @Override // com.google.common.base.w
    @Deprecated
    public boolean apply(T t4) {
        return mightContain(t4);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:42:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b8  */
    /* JADX WARN: Instruction removed from duplicated block: B:51:0x00b8, please report this as an issue */
    public long approximateElementCount() {
        double dRint;
        long j2;
        boolean z10;
        double dA = this.bits.a();
        double d = ((-Math.log1p(-(this.bits.f6610b.sum() / dA))) * dA) / ((double) this.numHashFunctions);
        RoundingMode roundingMode = RoundingMode.HALF_UP;
        int i9 = com.google.common.math.b.f6642a;
        if (!v6.a.B(d)) {
            throw new ArithmeticException("input is infinite or NaN");
        }
        switch (com.google.common.math.a.f6641a[roundingMode.ordinal()]) {
            case 1:
                if (!com.google.common.math.b.a(d)) {
                    throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
                }
                dRint = d;
                if ((-9.223372036854776E18d) - dRint < 1.0d) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10 && (dRint < 9.223372036854776E18d)) {
                    return (long) dRint;
                }
                throw new ArithmeticException("rounded value is out of range for input " + d + " and rounding mode " + roundingMode);
            case 2:
                if (d >= 0.0d || com.google.common.math.b.a(d)) {
                    dRint = d;
                } else {
                    j2 = ((long) d) - 1;
                    dRint = j2;
                }
                if ((-9.223372036854776E18d) - dRint < 1.0d) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10 && (dRint < 9.223372036854776E18d)) {
                    return (long) dRint;
                }
                throw new ArithmeticException("rounded value is out of range for input " + d + " and rounding mode " + roundingMode);
            case 3:
                if (d <= 0.0d || com.google.common.math.b.a(d)) {
                    dRint = d;
                } else {
                    j2 = ((long) d) + 1;
                    dRint = j2;
                }
                if ((-9.223372036854776E18d) - dRint < 1.0d) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10 && (dRint < 9.223372036854776E18d)) {
                    return (long) dRint;
                }
                throw new ArithmeticException("rounded value is out of range for input " + d + " and rounding mode " + roundingMode);
            case 4:
                dRint = d;
                if ((-9.223372036854776E18d) - dRint < 1.0d) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10 && (dRint < 9.223372036854776E18d)) {
                    return (long) dRint;
                }
                throw new ArithmeticException("rounded value is out of range for input " + d + " and rounding mode " + roundingMode);
            case 5:
                if (com.google.common.math.b.a(d)) {
                    dRint = d;
                } else {
                    dRint = ((long) d) + ((long) (d > 0.0d ? 1 : -1));
                }
                if ((-9.223372036854776E18d) - dRint < 1.0d) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10 && (dRint < 9.223372036854776E18d)) {
                    return (long) dRint;
                }
                throw new ArithmeticException("rounded value is out of range for input " + d + " and rounding mode " + roundingMode);
            case 6:
                dRint = Math.rint(d);
                if ((-9.223372036854776E18d) - dRint < 1.0d) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10 && (dRint < 9.223372036854776E18d)) {
                    return (long) dRint;
                }
                throw new ArithmeticException("rounded value is out of range for input " + d + " and rounding mode " + roundingMode);
            case 7:
                dRint = Math.rint(d);
                if (Math.abs(d - dRint) == 0.5d) {
                    dRint = Math.copySign(0.5d, d) + d;
                }
                if ((-9.223372036854776E18d) - dRint < 1.0d) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10 && (dRint < 9.223372036854776E18d)) {
                    return (long) dRint;
                }
                throw new ArithmeticException("rounded value is out of range for input " + d + " and rounding mode " + roundingMode);
            case 8:
                dRint = Math.rint(d);
                if (Math.abs(d - dRint) == 0.5d) {
                    dRint = d;
                }
                if ((-9.223372036854776E18d) - dRint < 1.0d) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10 && (dRint < 9.223372036854776E18d)) {
                    return (long) dRint;
                }
                throw new ArithmeticException("rounded value is out of range for input " + d + " and rounding mode " + roundingMode);
            default:
                throw new AssertionError();
        }
    }

    public long bitSize() {
        return this.bits.a();
    }

    public BloomFilter<T> copy() {
        return new BloomFilter<>(new h(h.e(this.bits.f6609a)), this.numHashFunctions, this.funnel, this.strategy);
    }

    @Override // com.google.common.base.w
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BloomFilter)) {
            return false;
        }
        BloomFilter bloomFilter = (BloomFilter) obj;
        return this.numHashFunctions == bloomFilter.numHashFunctions && this.funnel.equals(bloomFilter.funnel) && this.bits.equals(bloomFilter.bits) && this.strategy.equals(bloomFilter.strategy);
    }

    public double expectedFpp() {
        return Math.pow(this.bits.f6610b.sum() / bitSize(), this.numHashFunctions);
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.numHashFunctions), this.funnel, this.strategy, this.bits);
    }

    public boolean isCompatible(BloomFilter<T> bloomFilter) {
        bloomFilter.getClass();
        return this != bloomFilter && this.numHashFunctions == bloomFilter.numHashFunctions && bitSize() == bloomFilter.bitSize() && this.strategy.equals(bloomFilter.strategy) && this.funnel.equals(bloomFilter.funnel);
    }

    public boolean mightContain(T t4) {
        return this.strategy.mightContain(t4, this.funnel, this.numHashFunctions, this.bits);
    }

    public boolean put(T t4) {
        return this.strategy.put(t4, this.funnel, this.numHashFunctions, this.bits);
    }

    public void putAll(BloomFilter<T> bloomFilter) {
        bloomFilter.getClass();
        com.google.common.base.y.f("Cannot combine a BloomFilter with itself.", this != bloomFilter);
        int i9 = this.numHashFunctions;
        int i10 = bloomFilter.numHashFunctions;
        com.google.common.base.y.d("BloomFilters must have the same number of hash functions (%s != %s)", i9, i10, i9 == i10);
        boolean z10 = bitSize() == bloomFilter.bitSize();
        long jBitSize = bitSize();
        long jBitSize2 = bloomFilter.bitSize();
        if (!z10) {
            throw new IllegalArgumentException(com.google.common.base.y.y("BloomFilters must have the same size underlying bit arrays (%s != %s)", Long.valueOf(jBitSize), Long.valueOf(jBitSize2)));
        }
        com.google.common.base.y.j(this.strategy.equals(bloomFilter.strategy), "BloomFilters must have equal strategies (%s != %s)", this.strategy, bloomFilter.strategy);
        com.google.common.base.y.j(this.funnel.equals(bloomFilter.funnel), "BloomFilters must have equal funnels (%s != %s)", this.funnel, bloomFilter.funnel);
        h hVar = this.bits;
        h hVar2 = bloomFilter.bits;
        AtomicLongArray atomicLongArray = hVar.f6609a;
        boolean z11 = atomicLongArray.length() == hVar2.f6609a.length();
        int length = atomicLongArray.length();
        AtomicLongArray atomicLongArray2 = hVar2.f6609a;
        com.google.common.base.y.d("BitArrays must be of equal length (%s != %s)", length, atomicLongArray2.length(), z11);
        for (int i11 = 0; i11 < atomicLongArray.length(); i11++) {
            hVar.c(i11, atomicLongArray2.get(i11));
        }
    }

    public void writeTo(OutputStream outputStream) throws IOException {
        DataOutputStream dataOutputStream = new DataOutputStream(outputStream);
        long jOrdinal = this.strategy.ordinal();
        byte b4 = (byte) jOrdinal;
        com.google.common.base.y.h(((long) b4) == jOrdinal, "Out of range: %s", jOrdinal);
        dataOutputStream.writeByte(b4);
        long j2 = this.numHashFunctions;
        com.google.common.base.y.h((j2 >> 8) == 0, "out of range: %s", j2);
        dataOutputStream.writeByte((byte) j2);
        dataOutputStream.writeInt(this.bits.f6609a.length());
        for (int i9 = 0; i9 < this.bits.f6609a.length(); i9++) {
            dataOutputStream.writeLong(this.bits.f6609a.get(i9));
        }
    }

    public BloomFilter(h hVar, int i9, Funnel funnel, Strategy strategy) {
        com.google.common.base.y.e("numHashFunctions (%s) must be > 0", i9, i9 > 0);
        com.google.common.base.y.e("numHashFunctions (%s) must be <= 255", i9, i9 <= 255);
        hVar.getClass();
        this.bits = hVar;
        this.numHashFunctions = i9;
        funnel.getClass();
        this.funnel = funnel;
        strategy.getClass();
        this.strategy = strategy;
    }

    public static <T> BloomFilter<T> create(Funnel<? super T> funnel, long j2, double d) {
        return create(funnel, j2, d, BloomFilterStrategies.MURMUR128_MITZ_64);
    }

    public static <T> Collector<T, ?, BloomFilter<T>> toBloomFilter(final Funnel<? super T> funnel, final long j2, final double d) {
        funnel.getClass();
        com.google.common.base.y.h(j2 >= 0, "Expected insertions (%s) must be >= 0", j2);
        com.google.common.base.y.i(d > 0.0d, "False positive probability (%s) must be > 0.0", Double.valueOf(d));
        com.google.common.base.y.i(d < 1.0d, "False positive probability (%s) must be < 1.0", Double.valueOf(d));
        return Collector.of(new Supplier() { // from class: com.google.common.hash.d
            @Override // java.util.function.Supplier
            public final Object get() {
                return BloomFilter.create(funnel, j2, d);
            }
        }, new e(), new f(), Collector.Characteristics.UNORDERED, Collector.Characteristics.CONCURRENT);
    }

    public static <T> BloomFilter<T> create(Funnel<? super T> funnel, int i9) {
        return create(funnel, i9);
    }

    public static <T> BloomFilter<T> create(Funnel<? super T> funnel, long j2) {
        return create(funnel, j2, 0.03d);
    }

    public static <T> BloomFilter<T> create(Funnel<? super T> funnel, long j2, double d, Strategy strategy) {
        funnel.getClass();
        com.google.common.base.y.h(j2 >= 0, "Expected insertions (%s) must be >= 0", j2);
        com.google.common.base.y.i(d > 0.0d, "False positive probability (%s) must be > 0.0", Double.valueOf(d));
        com.google.common.base.y.i(d < 1.0d, "False positive probability (%s) must be < 1.0", Double.valueOf(d));
        strategy.getClass();
        if (j2 == 0) {
            j2 = 1;
        }
        long jOptimalNumOfBits = optimalNumOfBits(j2, d);
        try {
            return new BloomFilter<>(new h(jOptimalNumOfBits), optimalNumOfHashFunctions(d), funnel, strategy);
        } catch (IllegalArgumentException e3) {
            throw new IllegalArgumentException("Could not create BloomFilter of " + jOptimalNumOfBits + " bits", e3);
        }
    }
}
