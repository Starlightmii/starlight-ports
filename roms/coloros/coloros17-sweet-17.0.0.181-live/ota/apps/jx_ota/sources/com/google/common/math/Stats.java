package com.google.common.math;

import com.google.common.base.y;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Iterator;
import java.util.Objects;
import java.util.stream.Collector;
import java.util.stream.DoubleStream;
import java.util.stream.IntStream;
import java.util.stream.LongStream;

/* JADX INFO: loaded from: classes.dex */
public final class Stats implements Serializable {
    static final int BYTES = 40;
    private static final long serialVersionUID = 0;
    private final long count;
    private final double max;
    private final double mean;
    private final double min;
    private final double sumOfSquaresOfDeltas;

    public Stats(long j2, double d, double d10, double d11, double d12) {
        this.count = j2;
        this.mean = d;
        this.sumOfSquaresOfDeltas = d10;
        this.min = d11;
        this.max = d12;
    }

    public static Stats fromByteArray(byte[] bArr) {
        bArr.getClass();
        y.d("Expected Stats.BYTES = %s remaining , got %s", 40, bArr.length, bArr.length == 40);
        return readFrom(ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN));
    }

    public static double meanOf(Iterable<? extends Number> iterable) {
        return meanOf(iterable.iterator());
    }

    public static Stats of(Iterable<? extends Number> iterable) {
        double dC;
        double d;
        Iterator<? extends Number> it = iterable.iterator();
        long j2 = 0;
        long j3 = 0;
        double d10 = 0.0d;
        double d11 = 0.0d;
        double dMax = Double.NaN;
        double d12 = Double.NaN;
        while (it.hasNext()) {
            double dDoubleValue = it.next().doubleValue();
            if (j3 != j2) {
                j3++;
                if (Double.isFinite(dDoubleValue) && Double.isFinite(d10)) {
                    double d13 = dDoubleValue - d10;
                    dC = (d13 / j3) + d10;
                    d = ((dDoubleValue - dC) * d13) + d11;
                } else {
                    dC = p.c(d10, dDoubleValue);
                    d = Double.NaN;
                }
                double dMin = Math.min(d12, dDoubleValue);
                dMax = Math.max(dMax, dDoubleValue);
                d12 = dMin;
                d11 = d;
                d10 = dC;
            } else if (Double.isFinite(dDoubleValue)) {
                dMax = dDoubleValue;
                d10 = dMax;
                d12 = d10;
                j3 = 1;
            } else {
                dMax = dDoubleValue;
                d10 = dMax;
                d12 = d10;
                j3 = 1;
                d11 = Double.NaN;
            }
            j2 = 0;
        }
        return new Stats(j3, d10, d11, d12, dMax);
    }

    public static Stats readFrom(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        y.d("Expected at least Stats.BYTES = %s remaining , got %s", 40, byteBuffer.remaining(), byteBuffer.remaining() >= 40);
        return new Stats(byteBuffer.getLong(), byteBuffer.getDouble(), byteBuffer.getDouble(), byteBuffer.getDouble(), byteBuffer.getDouble());
    }

    public static Collector<Number, p, Stats> toStats() {
        return Collector.of(new i(0), new k(1), new n(), new o(0), Collector.Characteristics.UNORDERED);
    }

    public long count() {
        return this.count;
    }

    public boolean equals(Object obj) {
        if (obj == null || Stats.class != obj.getClass()) {
            return false;
        }
        Stats stats = (Stats) obj;
        return this.count == stats.count && Double.doubleToLongBits(this.mean) == Double.doubleToLongBits(stats.mean) && Double.doubleToLongBits(this.sumOfSquaresOfDeltas) == Double.doubleToLongBits(stats.sumOfSquaresOfDeltas) && Double.doubleToLongBits(this.min) == Double.doubleToLongBits(stats.min) && Double.doubleToLongBits(this.max) == Double.doubleToLongBits(stats.max);
    }

    public int hashCode() {
        return Objects.hash(Long.valueOf(this.count), Double.valueOf(this.mean), Double.valueOf(this.sumOfSquaresOfDeltas), Double.valueOf(this.min), Double.valueOf(this.max));
    }

    public double max() {
        y.q(this.count != 0);
        return this.max;
    }

    public double mean() {
        y.q(this.count != 0);
        return this.mean;
    }

    public double min() {
        y.q(this.count != 0);
        return this.min;
    }

    public double populationStandardDeviation() {
        return Math.sqrt(populationVariance());
    }

    public double populationVariance() {
        y.q(this.count > 0);
        if (Double.isNaN(this.sumOfSquaresOfDeltas)) {
            return Double.NaN;
        }
        if (this.count == 1) {
            return 0.0d;
        }
        double d = this.sumOfSquaresOfDeltas;
        y.g(!Double.isNaN(d));
        return Math.max(d, 0.0d) / count();
    }

    public double sampleStandardDeviation() {
        return Math.sqrt(sampleVariance());
    }

    public double sampleVariance() {
        y.q(this.count > 1);
        if (Double.isNaN(this.sumOfSquaresOfDeltas)) {
            return Double.NaN;
        }
        double d = this.sumOfSquaresOfDeltas;
        y.g(!Double.isNaN(d));
        return Math.max(d, 0.0d) / (this.count - 1);
    }

    public double sum() {
        return this.mean * this.count;
    }

    public double sumOfSquaresOfDeltas() {
        return this.sumOfSquaresOfDeltas;
    }

    public byte[] toByteArray() {
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(40).order(ByteOrder.LITTLE_ENDIAN);
        writeTo(byteBufferOrder);
        return byteBufferOrder.array();
    }

    public String toString() {
        if (count() <= 0) {
            com.coui.appcompat.poplist.d dVarE = y.E(this);
            dVarE.d("count", this.count);
            return dVarE.toString();
        }
        com.coui.appcompat.poplist.d dVarE2 = y.E(this);
        dVarE2.d("count", this.count);
        dVarE2.c("mean", this.mean);
        dVarE2.c("populationStandardDeviation", populationStandardDeviation());
        dVarE2.c("min", this.min);
        dVarE2.c("max", this.max);
        return dVarE2.toString();
    }

    public void writeTo(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        y.d("Expected at least Stats.BYTES = %s remaining , got %s", 40, byteBuffer.remaining(), byteBuffer.remaining() >= 40);
        byteBuffer.putLong(this.count).putDouble(this.mean).putDouble(this.sumOfSquaresOfDeltas).putDouble(this.min).putDouble(this.max);
    }

    public static double meanOf(Iterator<? extends Number> it) {
        y.g(it.hasNext());
        double dDoubleValue = it.next().doubleValue();
        long j2 = 1;
        while (it.hasNext()) {
            double dDoubleValue2 = it.next().doubleValue();
            j2++;
            dDoubleValue = (Double.isFinite(dDoubleValue2) && Double.isFinite(dDoubleValue)) ? ((dDoubleValue2 - dDoubleValue) / j2) + dDoubleValue : p.c(dDoubleValue, dDoubleValue2);
        }
        return dDoubleValue;
    }

    public static double meanOf(double... dArr) {
        y.g(dArr.length > 0);
        double dC = dArr[0];
        for (int i9 = 1; i9 < dArr.length; i9++) {
            double d = dArr[i9];
            dC = (Double.isFinite(d) && Double.isFinite(dC)) ? ((d - dC) / ((double) (i9 + 1))) + dC : p.c(dC, d);
        }
        return dC;
    }

    public static Stats of(Iterator<? extends Number> it) {
        double dC;
        double d;
        long j2 = 0;
        long j3 = 0;
        double d10 = 0.0d;
        double d11 = 0.0d;
        double dMax = Double.NaN;
        double d12 = Double.NaN;
        while (it.hasNext()) {
            double dDoubleValue = it.next().doubleValue();
            if (j3 == j2) {
                if (Double.isFinite(dDoubleValue)) {
                    dMax = dDoubleValue;
                    d10 = dMax;
                    d12 = d10;
                    j3 = 1;
                } else {
                    dMax = dDoubleValue;
                    d10 = dMax;
                    d12 = d10;
                    j3 = 1;
                    d11 = Double.NaN;
                }
            } else {
                j3++;
                if (Double.isFinite(dDoubleValue) && Double.isFinite(d10)) {
                    double d13 = dDoubleValue - d10;
                    dC = (d13 / j3) + d10;
                    d = ((dDoubleValue - dC) * d13) + d11;
                } else {
                    dC = p.c(d10, dDoubleValue);
                    d = Double.NaN;
                }
                double dMin = Math.min(d12, dDoubleValue);
                dMax = Math.max(dMax, dDoubleValue);
                d12 = dMin;
                d11 = d;
                d10 = dC;
            }
            j2 = 0;
        }
        return new Stats(j3, d10, d11, d12, dMax);
    }

    public static double meanOf(int... iArr) {
        y.g(iArr.length > 0);
        double dC = iArr[0];
        for (int i9 = 1; i9 < iArr.length; i9++) {
            double d = iArr[i9];
            dC = (Double.isFinite(d) && Double.isFinite(dC)) ? ((d - dC) / ((double) (i9 + 1))) + dC : p.c(dC, d);
        }
        return dC;
    }

    public static Stats of(double... dArr) {
        double dC;
        double d;
        int length = dArr.length;
        long j2 = 0;
        int i9 = 0;
        long j3 = 0;
        double d10 = 0.0d;
        double d11 = 0.0d;
        double dMax = Double.NaN;
        double dMin = Double.NaN;
        while (i9 < length) {
            int i10 = length;
            double d12 = dMax;
            double d13 = dArr[i9];
            if (j3 == j2) {
                dMin = d13;
                d10 = dMin;
                j3 = 1;
                if (!Double.isFinite(d13)) {
                    d11 = Double.NaN;
                }
                dMax = d10;
            } else {
                j3++;
                if (Double.isFinite(d13) && Double.isFinite(d10)) {
                    double d14 = d13 - d10;
                    dC = (d14 / j3) + d10;
                    d = ((d13 - dC) * d14) + d11;
                } else {
                    dC = p.c(d10, d13);
                    d = Double.NaN;
                }
                dMin = Math.min(dMin, d13);
                d11 = d;
                d10 = dC;
                dMax = Math.max(d12, d13);
            }
            i9++;
            length = i10;
            j2 = 0;
        }
        return new Stats(j3, d10, d11, dMin, dMax);
    }

    public static double meanOf(long... jArr) {
        y.g(jArr.length > 0);
        double dC = jArr[0];
        for (int i9 = 1; i9 < jArr.length; i9++) {
            double d = jArr[i9];
            dC = (Double.isFinite(d) && Double.isFinite(dC)) ? ((d - dC) / ((double) (i9 + 1))) + dC : p.c(dC, d);
        }
        return dC;
    }

    public static Stats of(int... iArr) {
        double dC;
        double d;
        int[] iArr2 = iArr;
        int length = iArr2.length;
        long j2 = 0;
        int i9 = 0;
        long j3 = 0;
        double d10 = 0.0d;
        double d11 = 0.0d;
        double dMax = Double.NaN;
        double dMin = Double.NaN;
        while (i9 < length) {
            int i10 = length;
            double d12 = iArr2[i9];
            if (j3 == j2) {
                if (Double.isFinite(d12)) {
                    dMax = d12;
                    dMin = dMax;
                    d10 = dMin;
                    j3 = 1;
                } else {
                    dMax = d12;
                    dMin = dMax;
                    d10 = dMin;
                    j3 = 1;
                    d11 = Double.NaN;
                }
            } else {
                j3++;
                if (Double.isFinite(d12) && Double.isFinite(d10)) {
                    double d13 = d12 - d10;
                    dC = (d13 / j3) + d10;
                    d = ((d12 - dC) * d13) + d11;
                } else {
                    dC = p.c(d10, d12);
                    d = Double.NaN;
                }
                dMin = Math.min(dMin, d12);
                dMax = Math.max(dMax, d12);
                d11 = d;
                d10 = dC;
            }
            i9++;
            iArr2 = iArr;
            length = i10;
            j2 = 0;
        }
        return new Stats(j3, d10, d11, dMin, dMax);
    }

    public static Stats of(long... jArr) {
        double dC;
        double d;
        long[] jArr2 = jArr;
        int length = jArr2.length;
        int i9 = 0;
        double d10 = 0.0d;
        double d11 = 0.0d;
        double dMax = Double.NaN;
        double dMin = Double.NaN;
        long j2 = 0;
        while (i9 < length) {
            double d12 = jArr2[i9];
            if (j2 == 0) {
                length = length;
                if (Double.isFinite(d12)) {
                    dMax = d12;
                    dMin = dMax;
                    d10 = dMin;
                    j2 = 1;
                } else {
                    dMax = d12;
                    dMin = dMax;
                    d10 = dMin;
                    j2 = 1;
                    d11 = Double.NaN;
                }
            } else {
                j2++;
                if (Double.isFinite(d12) && Double.isFinite(d10)) {
                    double d13 = d12 - d10;
                    dC = (d13 / j2) + d10;
                    d = ((d12 - dC) * d13) + d11;
                } else {
                    dC = p.c(d10, d12);
                    d = Double.NaN;
                }
                dMin = Math.min(dMin, d12);
                dMax = Math.max(dMax, d12);
                d11 = d;
                d10 = dC;
            }
            i9++;
            jArr2 = jArr;
            length = length;
        }
        return new Stats(j2, d10, d11, dMin, dMax);
    }

    public static Stats of(DoubleStream doubleStream) {
        return ((p) doubleStream.collect(new i(0), new m(), new k(0))).d();
    }

    public static Stats of(IntStream intStream) {
        return ((p) intStream.collect(new i(0), new l(), new k(0))).d();
    }

    public static Stats of(LongStream longStream) {
        return ((p) longStream.collect(new i(0), new j(), new k(0))).d();
    }
}
