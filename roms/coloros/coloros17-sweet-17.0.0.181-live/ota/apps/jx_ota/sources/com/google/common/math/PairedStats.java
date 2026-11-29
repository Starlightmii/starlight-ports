package com.google.common.math;

import com.google.common.base.y;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class PairedStats implements Serializable {
    private static final long serialVersionUID = 0;
    private final double sumOfProductsOfDeltas;
    private final Stats xStats;
    private final Stats yStats;

    public PairedStats(Stats stats, Stats stats2, double d) {
        this.xStats = stats;
        this.yStats = stats2;
        this.sumOfProductsOfDeltas = d;
    }

    public static PairedStats fromByteArray(byte[] bArr) {
        bArr.getClass();
        y.d("Expected PairedStats.BYTES = %s, got %s", 88, bArr.length, bArr.length == 88);
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
        return new PairedStats(Stats.readFrom(byteBufferOrder), Stats.readFrom(byteBufferOrder), byteBufferOrder.getDouble());
    }

    public long count() {
        return this.xStats.count();
    }

    public boolean equals(Object obj) {
        if (obj == null || PairedStats.class != obj.getClass()) {
            return false;
        }
        PairedStats pairedStats = (PairedStats) obj;
        return this.xStats.equals(pairedStats.xStats) && this.yStats.equals(pairedStats.yStats) && Double.doubleToLongBits(this.sumOfProductsOfDeltas) == Double.doubleToLongBits(pairedStats.sumOfProductsOfDeltas);
    }

    public int hashCode() {
        return Objects.hash(this.xStats, this.yStats, Double.valueOf(this.sumOfProductsOfDeltas));
    }

    public g leastSquaresFit() {
        boolean z10 = false;
        y.q(count() > 1);
        if (Double.isNaN(this.sumOfProductsOfDeltas)) {
            return d.f6644a;
        }
        double dSumOfSquaresOfDeltas = this.xStats.sumOfSquaresOfDeltas();
        if (dSumOfSquaresOfDeltas <= 0.0d) {
            y.q(this.yStats.sumOfSquaresOfDeltas() > 0.0d);
            double dMean = this.xStats.mean();
            y.g(v6.a.B(dMean));
            return new f(dMean);
        }
        if (this.yStats.sumOfSquaresOfDeltas() <= 0.0d) {
            double dMean2 = this.yStats.mean();
            y.g(v6.a.B(dMean2));
            return new e(0.0d, dMean2);
        }
        double dMean3 = this.xStats.mean();
        double dMean4 = this.yStats.mean();
        if (v6.a.B(dMean3) && v6.a.B(dMean4)) {
            z10 = true;
        }
        y.g(z10);
        double d = this.sumOfProductsOfDeltas / dSumOfSquaresOfDeltas;
        y.g(!Double.isNaN(d));
        return v6.a.B(d) ? new e(d, dMean4 - (dMean3 * d)) : new f(dMean3);
    }

    public double pearsonsCorrelationCoefficient() {
        y.q(count() > 1);
        if (Double.isNaN(this.sumOfProductsOfDeltas)) {
            return Double.NaN;
        }
        double dSumOfSquaresOfDeltas = xStats().sumOfSquaresOfDeltas();
        double dSumOfSquaresOfDeltas2 = yStats().sumOfSquaresOfDeltas();
        y.q(dSumOfSquaresOfDeltas > 0.0d);
        y.q(dSumOfSquaresOfDeltas2 > 0.0d);
        double d = dSumOfSquaresOfDeltas * dSumOfSquaresOfDeltas2;
        if (d <= 0.0d) {
            d = Double.MIN_VALUE;
        }
        double dSqrt = this.sumOfProductsOfDeltas / Math.sqrt(d);
        double d10 = 1.0d;
        if (dSqrt < 1.0d) {
            d10 = -1.0d;
            if (dSqrt > -1.0d) {
                return dSqrt;
            }
        }
        return d10;
    }

    public double populationCovariance() {
        y.q(count() != 0);
        return this.sumOfProductsOfDeltas / count();
    }

    public double sampleCovariance() {
        y.q(count() > 1);
        return this.sumOfProductsOfDeltas / (count() - 1);
    }

    public double sumOfProductsOfDeltas() {
        return this.sumOfProductsOfDeltas;
    }

    public byte[] toByteArray() {
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(88).order(ByteOrder.LITTLE_ENDIAN);
        this.xStats.writeTo(byteBufferOrder);
        this.yStats.writeTo(byteBufferOrder);
        byteBufferOrder.putDouble(this.sumOfProductsOfDeltas);
        return byteBufferOrder.array();
    }

    public String toString() {
        if (count() <= 0) {
            com.coui.appcompat.poplist.d dVarE = y.E(this);
            dVarE.b(this.xStats, "xStats");
            dVarE.b(this.yStats, "yStats");
            return dVarE.toString();
        }
        com.coui.appcompat.poplist.d dVarE2 = y.E(this);
        dVarE2.b(this.xStats, "xStats");
        dVarE2.b(this.yStats, "yStats");
        dVarE2.c("populationCovariance", populationCovariance());
        return dVarE2.toString();
    }

    public Stats xStats() {
        return this.xStats;
    }

    public Stats yStats() {
        return this.yStats;
    }
}
