package com.allawn.cryptography.ec;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes.dex */
public class QuadraticResidue {
    private BigInteger mA;
    private BigInteger mN;
    private BigInteger mP;

    public static class Expnum {
        private final BigInteger mA;
        private final BigInteger mB;

        public Expnum(BigInteger bigInteger, BigInteger bigInteger2) {
            this.mA = bigInteger;
            this.mB = bigInteger2;
        }

        public BigInteger getA() {
            return this.mA;
        }

        public BigInteger getB() {
            return this.mB;
        }
    }

    private BigInteger findA(BigInteger bigInteger, BigInteger bigInteger2) {
        BigInteger bigIntegerAdd = BigInteger.ZERO;
        while (bigIntegerAdd.compareTo(bigInteger2) < 0) {
            BigInteger bigIntegerLegendre = legendre(bigIntegerAdd.multiply(bigIntegerAdd).subtract(bigInteger), bigInteger2);
            BigInteger bigInteger3 = BigInteger.ONE;
            if (bigIntegerLegendre.compareTo(bigInteger2.subtract(bigInteger3)) == 0) {
                return bigIntegerAdd;
            }
            bigIntegerAdd = bigIntegerAdd.add(bigInteger3);
        }
        return BigInteger.valueOf(-1L);
    }

    private BigInteger legendre(BigInteger bigInteger, BigInteger bigInteger2) {
        return qpow(mod(bigInteger, bigInteger2), bigInteger2.subtract(BigInteger.ONE).divide(BigInteger.valueOf(2L)), bigInteger2);
    }

    private BigInteger mod(BigInteger bigInteger, BigInteger bigInteger2) {
        return bigInteger.mod(bigInteger2).add(bigInteger2).mod(bigInteger2);
    }

    private Expnum mul(Expnum expnum, Expnum expnum2) {
        BigInteger bigInteger = this.mA;
        return new Expnum(expnum.getA().multiply(expnum2.getA()).add(expnum.getB().multiply(expnum2.getB()).mod(this.mP).multiply(bigInteger.multiply(bigInteger).subtract(this.mN))).mod(this.mP), expnum.getB().multiply(expnum2.getA()).add(expnum.getA().multiply(expnum2.getB())).mod(this.mP));
    }

    private Expnum qpow(Expnum expnum, BigInteger bigInteger) {
        Expnum expnum2 = new Expnum(BigInteger.ONE, BigInteger.ZERO);
        while (true) {
            BigInteger bigInteger2 = BigInteger.ZERO;
            if (bigInteger.compareTo(bigInteger2) == 0) {
                return expnum2;
            }
            if (bigInteger.and(BigInteger.ONE).compareTo(bigInteger2) != 0) {
                expnum2 = mul(expnum2, expnum);
            }
            expnum = mul(expnum, expnum);
            bigInteger = bigInteger.shiftRight(1);
        }
    }

    public BigInteger cul(BigInteger bigInteger, BigInteger bigInteger2) {
        BigInteger bigIntegerMod = bigInteger.mod(bigInteger2);
        BigInteger bigInteger3 = BigInteger.ZERO;
        if (bigIntegerMod.compareTo(bigInteger3) == 0) {
            return bigInteger3;
        }
        BigInteger bigIntegerLegendre = legendre(bigInteger, bigInteger2);
        BigInteger bigInteger4 = BigInteger.ONE;
        if (bigIntegerLegendre.compareTo(bigInteger4) != 0) {
            return BigInteger.valueOf(-1L);
        }
        this.mN = bigInteger;
        this.mP = bigInteger2;
        BigInteger bigIntegerFindA = findA(bigInteger, bigInteger2);
        this.mA = bigIntegerFindA;
        return mod(qpow(new Expnum(bigIntegerFindA, bigInteger4), bigInteger2.add(bigInteger4).divide(BigInteger.valueOf(2L))).getA(), bigInteger2);
    }

    private BigInteger qpow(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        BigInteger bigIntegerMod = BigInteger.ONE;
        BigInteger bigIntegerMod2 = bigInteger.mod(bigInteger3);
        while (true) {
            BigInteger bigInteger4 = BigInteger.ZERO;
            if (bigInteger2.compareTo(bigInteger4) == 0) {
                return bigIntegerMod;
            }
            if (bigInteger2.and(BigInteger.ONE).compareTo(bigInteger4) != 0) {
                bigIntegerMod = bigIntegerMod.multiply(bigIntegerMod2).mod(bigInteger3);
            }
            bigIntegerMod2 = bigIntegerMod2.multiply(bigIntegerMod2).mod(bigInteger3);
            bigInteger2 = bigInteger2.shiftRight(1);
        }
    }
}
