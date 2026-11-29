package org.apache.commons.compress.compressors.lz77support;

import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: loaded from: classes.dex */
public final class Parameters {
    public static final int TRUE_MIN_BACK_REFERENCE_LENGTH = 3;
    private final boolean lazyMatching;
    private final int lazyThreshold;
    private final int maxBackReferenceLength;
    private final int maxCandidates;
    private final int maxLiteralLength;
    private final int maxOffset;
    private final int minBackReferenceLength;
    private final int niceBackReferenceLength;
    private final int windowSize;

    public static class Builder {
        private Boolean lazyMatches;
        private Integer lazyThreshold;
        private int maxBackReferenceLength;
        private Integer maxCandidates;
        private int maxLiteralLength;
        private int maxOffset;
        private int minBackReferenceLength;
        private Integer niceBackReferenceLength;
        private final int windowSize;

        public Parameters build() {
            int iIntValue;
            int i7;
            Integer num = this.niceBackReferenceLength;
            int iIntValue2 = num != null ? num.intValue() : Math.max(this.minBackReferenceLength, this.maxBackReferenceLength / 2);
            Integer num2 = this.maxCandidates;
            int iIntValue3 = num2 != null ? num2.intValue() : Math.max(CpioConstants.C_IRUSR, this.windowSize / 128);
            Boolean bool = this.lazyMatches;
            boolean z10 = bool == null || bool.booleanValue();
            if (z10) {
                Integer num3 = this.lazyThreshold;
                if (num3 != null) {
                    iIntValue = num3.intValue();
                } else {
                    i7 = iIntValue2;
                }
                return new Parameters(this.windowSize, this.minBackReferenceLength, this.maxBackReferenceLength, this.maxOffset, this.maxLiteralLength, iIntValue2, iIntValue3, z10, i7);
            }
            iIntValue = this.minBackReferenceLength;
            i7 = iIntValue;
            return new Parameters(this.windowSize, this.minBackReferenceLength, this.maxBackReferenceLength, this.maxOffset, this.maxLiteralLength, iIntValue2, iIntValue3, z10, i7);
        }

        public Builder tunedForCompressionRatio() {
            Integer numValueOf = Integer.valueOf(this.maxBackReferenceLength);
            this.lazyThreshold = numValueOf;
            this.niceBackReferenceLength = numValueOf;
            this.maxCandidates = Integer.valueOf(Math.max(32, this.windowSize / 16));
            this.lazyMatches = Boolean.TRUE;
            return this;
        }

        public Builder tunedForSpeed() {
            this.niceBackReferenceLength = Integer.valueOf(Math.max(this.minBackReferenceLength, this.maxBackReferenceLength / 8));
            this.maxCandidates = Integer.valueOf(Math.max(32, this.windowSize / 1024));
            this.lazyMatches = Boolean.FALSE;
            this.lazyThreshold = Integer.valueOf(this.minBackReferenceLength);
            return this;
        }

        public Builder withLazyMatching(boolean z10) {
            this.lazyMatches = Boolean.valueOf(z10);
            return this;
        }

        public Builder withLazyThreshold(int i7) {
            this.lazyThreshold = Integer.valueOf(i7);
            return this;
        }

        public Builder withMaxBackReferenceLength(int i7) {
            int iMin = this.minBackReferenceLength;
            if (i7 >= iMin) {
                iMin = Math.min(i7, this.windowSize - 1);
            }
            this.maxBackReferenceLength = iMin;
            return this;
        }

        public Builder withMaxLiteralLength(int i7) {
            this.maxLiteralLength = i7 < 1 ? this.windowSize : Math.min(i7, this.windowSize);
            return this;
        }

        public Builder withMaxNumberOfCandidates(int i7) {
            this.maxCandidates = Integer.valueOf(i7);
            return this;
        }

        public Builder withMaxOffset(int i7) {
            this.maxOffset = i7 < 1 ? this.windowSize - 1 : Math.min(i7, this.windowSize - 1);
            return this;
        }

        public Builder withMinBackReferenceLength(int i7) {
            int iMax = Math.max(3, i7);
            this.minBackReferenceLength = iMax;
            if (this.windowSize < iMax) {
                throw new IllegalArgumentException("minBackReferenceLength can't be bigger than windowSize");
            }
            if (this.maxBackReferenceLength < iMax) {
                this.maxBackReferenceLength = iMax;
            }
            return this;
        }

        public Builder withNiceBackReferenceLength(int i7) {
            this.niceBackReferenceLength = Integer.valueOf(i7);
            return this;
        }

        private Builder(int i7) {
            if (i7 < 2 || !Parameters.isPowerOfTwo(i7)) {
                throw new IllegalArgumentException("windowSize must be a power of two");
            }
            this.windowSize = i7;
            this.minBackReferenceLength = 3;
            int i10 = i7 - 1;
            this.maxBackReferenceLength = i10;
            this.maxOffset = i10;
            this.maxLiteralLength = i7;
        }
    }

    public static Builder builder(int i7) {
        return new Builder(i7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isPowerOfTwo(int i7) {
        return (i7 & (i7 + (-1))) == 0;
    }

    public boolean getLazyMatching() {
        return this.lazyMatching;
    }

    public int getLazyMatchingThreshold() {
        return this.lazyThreshold;
    }

    public int getMaxBackReferenceLength() {
        return this.maxBackReferenceLength;
    }

    public int getMaxCandidates() {
        return this.maxCandidates;
    }

    public int getMaxLiteralLength() {
        return this.maxLiteralLength;
    }

    public int getMaxOffset() {
        return this.maxOffset;
    }

    public int getMinBackReferenceLength() {
        return this.minBackReferenceLength;
    }

    public int getNiceBackReferenceLength() {
        return this.niceBackReferenceLength;
    }

    public int getWindowSize() {
        return this.windowSize;
    }

    private Parameters(int i7, int i10, int i11, int i12, int i13, int i14, int i15, boolean z10, int i16) {
        this.windowSize = i7;
        this.minBackReferenceLength = i10;
        this.maxBackReferenceLength = i11;
        this.maxOffset = i12;
        this.maxLiteralLength = i13;
        this.niceBackReferenceLength = i14;
        this.maxCandidates = i15;
        this.lazyMatching = z10;
        this.lazyThreshold = i16;
    }
}
