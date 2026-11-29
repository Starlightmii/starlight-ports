package org.apache.commons.lang3.math;

import java.math.BigInteger;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class Fraction extends Number implements Comparable<Fraction> {
    private static final long serialVersionUID = 65382027393090L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient int f12369a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient String f12370b;
    public transient String c;
    private final int denominator;
    private final int numerator;
    public static final Fraction ZERO = new Fraction(0, 1);
    public static final Fraction ONE = new Fraction(1, 1);
    public static final Fraction ONE_HALF = new Fraction(1, 2);
    public static final Fraction ONE_THIRD = new Fraction(1, 3);
    public static final Fraction TWO_THIRDS = new Fraction(2, 3);
    public static final Fraction ONE_QUARTER = new Fraction(1, 4);
    public static final Fraction TWO_QUARTERS = new Fraction(2, 4);
    public static final Fraction THREE_QUARTERS = new Fraction(3, 4);
    public static final Fraction ONE_FIFTH = new Fraction(1, 5);
    public static final Fraction TWO_FIFTHS = new Fraction(2, 5);
    public static final Fraction THREE_FIFTHS = new Fraction(3, 5);
    public static final Fraction FOUR_FIFTHS = new Fraction(4, 5);

    public Fraction(int i9, int i10) {
        this.numerator = i9;
        this.denominator = i10;
    }

    public static int b(int i9, int i10) {
        int i11;
        if (i9 == 0 || i10 == 0) {
            if (i9 == Integer.MIN_VALUE || i10 == Integer.MIN_VALUE) {
                throw new ArithmeticException("overflow: gcd is 2^31");
            }
            return Math.abs(i10) + Math.abs(i9);
        }
        if (Math.abs(i9) == 1 || Math.abs(i10) == 1) {
            return 1;
        }
        if (i9 > 0) {
            i9 = -i9;
        }
        if (i10 > 0) {
            i10 = -i10;
        }
        int i12 = 0;
        while (true) {
            i11 = i9 & 1;
            if (i11 != 0 || (i10 & 1) != 0 || i12 >= 31) {
                break;
            }
            i9 /= 2;
            i10 /= 2;
            i12++;
        }
        if (i12 == 31) {
            throw new ArithmeticException("overflow: gcd is 2^31");
        }
        int i13 = i11 == 1 ? i10 : -(i9 / 2);
        while (true) {
            if ((i13 & 1) == 0) {
                i13 /= 2;
            } else {
                if (i13 > 0) {
                    i9 = -i13;
                } else {
                    i10 = i13;
                }
                i13 = (i10 - i9) / 2;
                if (i13 == 0) {
                    return (-i9) * (1 << i12);
                }
            }
        }
    }

    public static int c(int i9, int i10) {
        long j2 = ((long) i9) * ((long) i10);
        if (j2 < -2147483648L || j2 > 2147483647L) {
            throw new ArithmeticException("overflow: mul");
        }
        return (int) j2;
    }

    public static int d(int i9, int i10) {
        long j2 = ((long) i9) * ((long) i10);
        if (j2 <= 2147483647L) {
            return (int) j2;
        }
        throw new ArithmeticException("overflow: mulPos");
    }

    public static Fraction getFraction(double d) {
        int i9;
        int i10 = d < 0.0d ? -1 : 1;
        double dAbs = Math.abs(d);
        if (dAbs > 2.147483647E9d || Double.isNaN(dAbs)) {
            throw new ArithmeticException("The value must not be greater than Integer.MAX_VALUE or NaN");
        }
        int i11 = (int) dAbs;
        double d10 = dAbs - ((double) i11);
        int i12 = (int) d10;
        double d11 = d10 - ((double) i12);
        double d12 = d10;
        double d13 = Double.MAX_VALUE;
        int i13 = 1;
        int i14 = 1;
        double d14 = 1.0d;
        int i15 = 0;
        int i16 = 0;
        int i17 = 1;
        while (true) {
            int i18 = (int) (d14 / d11);
            double d15 = d14 - (((double) i18) * d11);
            int i19 = (i12 * i17) + i15;
            int i20 = (i12 * i16) + i13;
            double d16 = d11;
            double d17 = d12;
            double dAbs2 = Math.abs(d17 - (((double) i19) / ((double) i20)));
            i9 = i14 + 1;
            if (d13 <= dAbs2 || i20 > 10000 || i20 <= 0 || i9 >= 25) {
                break;
            }
            d13 = dAbs2;
            d12 = d17;
            i13 = i16;
            i14 = i9;
            d11 = d15;
            i16 = i20;
            i12 = i18;
            i15 = i17;
            i17 = i19;
            d14 = d16;
        }
        if (i9 != 25) {
            return getReducedFraction(((i11 * i16) + i17) * i10, i16);
        }
        throw new ArithmeticException("Unable to convert double to fraction");
    }

    public static Fraction getReducedFraction(int i9, int i10) {
        if (i10 == 0) {
            throw new ArithmeticException("The denominator must not be zero");
        }
        if (i9 == 0) {
            return ZERO;
        }
        if (i10 == Integer.MIN_VALUE && (i9 & 1) == 0) {
            i9 /= 2;
            i10 /= 2;
        }
        if (i10 < 0) {
            if (i9 == Integer.MIN_VALUE || i10 == Integer.MIN_VALUE) {
                throw new ArithmeticException("overflow: can't negate");
            }
            i9 = -i9;
            i10 = -i10;
        }
        int iB = b(i9, i10);
        return new Fraction(i9 / iB, i10 / iB);
    }

    public final Fraction a(Fraction fraction, boolean z10) {
        long j2;
        Objects.requireNonNull(fraction, "fraction");
        if (this.numerator == 0) {
            return z10 ? fraction : fraction.negate();
        }
        if (fraction.numerator == 0) {
            return this;
        }
        int iB = b(this.denominator, fraction.denominator);
        if (iB != 1) {
            BigInteger bigIntegerMultiply = BigInteger.valueOf(this.numerator).multiply(BigInteger.valueOf(fraction.denominator / iB));
            BigInteger bigIntegerMultiply2 = BigInteger.valueOf(fraction.numerator).multiply(BigInteger.valueOf(this.denominator / iB));
            BigInteger bigIntegerAdd = z10 ? bigIntegerMultiply.add(bigIntegerMultiply2) : bigIntegerMultiply.subtract(bigIntegerMultiply2);
            int iIntValue = bigIntegerAdd.mod(BigInteger.valueOf(iB)).intValue();
            int iB2 = iIntValue == 0 ? iB : b(iIntValue, iB);
            BigInteger bigIntegerDivide = bigIntegerAdd.divide(BigInteger.valueOf(iB2));
            if (bigIntegerDivide.bitLength() <= 31) {
                return new Fraction(bigIntegerDivide.intValue(), d(this.denominator / iB, fraction.denominator / iB2));
            }
            throw new ArithmeticException("overflow: numerator too large after multiply");
        }
        int iC = c(this.numerator, fraction.denominator);
        int iC2 = c(fraction.numerator, this.denominator);
        if (z10) {
            j2 = ((long) iC) + ((long) iC2);
            if (j2 < -2147483648L || j2 > 2147483647L) {
                throw new ArithmeticException("overflow: add");
            }
        } else {
            j2 = ((long) iC) - ((long) iC2);
            if (j2 < -2147483648L || j2 > 2147483647L) {
                throw new ArithmeticException("overflow: add");
            }
        }
        return new Fraction((int) j2, d(this.denominator, fraction.denominator));
    }

    public Fraction abs() {
        return this.numerator >= 0 ? this : negate();
    }

    public Fraction add(Fraction fraction) {
        return a(fraction, true);
    }

    public Fraction divideBy(Fraction fraction) {
        Objects.requireNonNull(fraction, "fraction");
        if (fraction.numerator != 0) {
            return multiplyBy(fraction.invert());
        }
        throw new ArithmeticException("The fraction to divide by must not be zero");
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return ((double) this.numerator) / ((double) this.denominator);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Fraction)) {
            return false;
        }
        Fraction fraction = (Fraction) obj;
        return getNumerator() == fraction.getNumerator() && getDenominator() == fraction.getDenominator();
    }

    @Override // java.lang.Number
    public float floatValue() {
        return this.numerator / this.denominator;
    }

    public int getDenominator() {
        return this.denominator;
    }

    public int getNumerator() {
        return this.numerator;
    }

    public int getProperNumerator() {
        return Math.abs(this.numerator % this.denominator);
    }

    public int getProperWhole() {
        return this.numerator / this.denominator;
    }

    public int hashCode() {
        if (this.f12369a == 0) {
            this.f12369a = Objects.hash(Integer.valueOf(this.denominator), Integer.valueOf(this.numerator));
        }
        return this.f12369a;
    }

    @Override // java.lang.Number
    public int intValue() {
        return this.numerator / this.denominator;
    }

    public Fraction invert() {
        int i9 = this.numerator;
        if (i9 == 0) {
            throw new ArithmeticException("Unable to invert zero.");
        }
        if (i9 != Integer.MIN_VALUE) {
            return i9 < 0 ? new Fraction(-this.denominator, -i9) : new Fraction(this.denominator, i9);
        }
        throw new ArithmeticException("overflow: can't negate numerator");
    }

    @Override // java.lang.Number
    public long longValue() {
        return ((long) this.numerator) / ((long) this.denominator);
    }

    public Fraction multiplyBy(Fraction fraction) {
        Objects.requireNonNull(fraction, "fraction");
        int i9 = this.numerator;
        if (i9 == 0 || fraction.numerator == 0) {
            return ZERO;
        }
        int iB = b(i9, fraction.denominator);
        int iB2 = b(fraction.numerator, this.denominator);
        return getReducedFraction(c(this.numerator / iB, fraction.numerator / iB2), d(this.denominator / iB2, fraction.denominator / iB));
    }

    public Fraction negate() {
        int i9 = this.numerator;
        if (i9 != Integer.MIN_VALUE) {
            return new Fraction(-i9, this.denominator);
        }
        throw new ArithmeticException("overflow: too large to negate");
    }

    public Fraction pow(int i9) {
        if (i9 == 1) {
            return this;
        }
        if (i9 == 0) {
            return ONE;
        }
        if (i9 < 0) {
            return i9 == Integer.MIN_VALUE ? invert().pow(2).pow(-(i9 / 2)) : invert().pow(-i9);
        }
        Fraction fractionMultiplyBy = multiplyBy(this);
        return i9 % 2 == 0 ? fractionMultiplyBy.pow(i9 / 2) : fractionMultiplyBy.pow(i9 / 2).multiplyBy(this);
    }

    public Fraction reduce() {
        int i9 = this.numerator;
        if (i9 == 0) {
            Fraction fraction = ZERO;
            return equals(fraction) ? this : fraction;
        }
        int iB = b(Math.abs(i9), this.denominator);
        return iB == 1 ? this : getFraction(this.numerator / iB, this.denominator / iB);
    }

    public Fraction subtract(Fraction fraction) {
        return a(fraction, false);
    }

    public String toProperString() {
        if (this.c == null) {
            int i9 = this.numerator;
            if (i9 == 0) {
                this.c = "0";
            } else {
                int i10 = this.denominator;
                if (i9 == i10) {
                    this.c = "1";
                } else if (i9 == i10 * (-1)) {
                    this.c = "-1";
                } else {
                    if (i9 > 0) {
                        i9 = -i9;
                    }
                    if (i9 < (-i10)) {
                        int properNumerator = getProperNumerator();
                        if (properNumerator == 0) {
                            this.c = Integer.toString(getProperWhole());
                        } else {
                            this.c = getProperWhole() + " " + properNumerator + "/" + getDenominator();
                        }
                    } else {
                        this.c = getNumerator() + "/" + getDenominator();
                    }
                }
            }
        }
        return this.c;
    }

    public String toString() {
        if (this.f12370b == null) {
            this.f12370b = getNumerator() + "/" + getDenominator();
        }
        return this.f12370b;
    }

    @Override // java.lang.Comparable
    public int compareTo(Fraction fraction) {
        if (this == fraction) {
            return 0;
        }
        int i9 = this.numerator;
        int i10 = fraction.numerator;
        if (i9 == i10 && this.denominator == fraction.denominator) {
            return 0;
        }
        return Long.compare(((long) i9) * ((long) fraction.denominator), ((long) i10) * ((long) this.denominator));
    }

    public static Fraction getFraction(int i9, int i10) {
        if (i10 != 0) {
            if (i10 < 0) {
                if (i9 == Integer.MIN_VALUE || i10 == Integer.MIN_VALUE) {
                    throw new ArithmeticException("overflow: can't negate");
                }
                i9 = -i9;
                i10 = -i10;
            }
            return new Fraction(i9, i10);
        }
        throw new ArithmeticException("The denominator must not be zero");
    }

    public static Fraction getFraction(int i9, int i10, int i11) {
        if (i11 == 0) {
            throw new ArithmeticException("The denominator must not be zero");
        }
        if (i11 < 0) {
            throw new ArithmeticException("The denominator must not be negative");
        }
        if (i10 < 0) {
            throw new ArithmeticException("The numerator must not be negative");
        }
        long j2 = i9 < 0 ? (((long) i9) * ((long) i11)) - ((long) i10) : (((long) i9) * ((long) i11)) + ((long) i10);
        if (j2 >= -2147483648L && j2 <= 2147483647L) {
            return new Fraction((int) j2, i11);
        }
        throw new ArithmeticException("Numerator too large to represent as an Integer.");
    }

    public static Fraction getFraction(String str) {
        Objects.requireNonNull(str, "str");
        if (str.indexOf(46) >= 0) {
            return getFraction(Double.parseDouble(str));
        }
        int iIndexOf = str.indexOf(32);
        if (iIndexOf > 0) {
            int i9 = Integer.parseInt(str.substring(0, iIndexOf));
            String strSubstring = str.substring(iIndexOf + 1);
            int iIndexOf2 = strSubstring.indexOf(47);
            if (iIndexOf2 >= 0) {
                return getFraction(i9, Integer.parseInt(strSubstring.substring(0, iIndexOf2)), Integer.parseInt(strSubstring.substring(iIndexOf2 + 1)));
            }
            throw new NumberFormatException("The fraction could not be parsed as the format X Y/Z");
        }
        int iIndexOf3 = str.indexOf(47);
        if (iIndexOf3 < 0) {
            return getFraction(Integer.parseInt(str), 1);
        }
        return getFraction(Integer.parseInt(str.substring(0, iIndexOf3)), Integer.parseInt(str.substring(iIndexOf3 + 1)));
    }
}
