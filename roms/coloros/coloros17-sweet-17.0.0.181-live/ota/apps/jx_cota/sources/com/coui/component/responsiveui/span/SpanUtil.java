package com.coui.component.responsiveui.span;

import com.coui.component.responsiveui.unit.Dp;
import ka.f;
import ka.i;

/* JADX INFO: loaded from: classes.dex */
public final class SpanUtil {
    public static final int DEFAULT_COLUMNS_PER_SPAN = 4;
    public static final Companion Companion = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Dp f4154a = new Dp(360);

    public static final class Companion {
        public Companion(f fVar) {
        }

        public static /* synthetic */ float calculateGapBetweenSpans$default(Companion companion, int i7, int i10, int i11, int i12, int i13, int i14, Object obj) {
            if ((i14 & 16) != 0) {
                i13 = 1;
            }
            return companion.calculateGapBetweenSpans(i7, i10, i11, i12, i13);
        }

        public static /* synthetic */ int calculateSpanCount$default(Companion companion, Dp dp, int i7, Dp dp2, int i10, int i11, Object obj) {
            if ((i11 & 8) != 0) {
                i10 = i7;
            }
            return companion.calculateSpanCount(dp, i7, dp2, i10);
        }

        public final float calculateGapBetweenSpans(int i7, int i10, int i11, int i12, int i13) {
            if (i10 <= 1) {
                throw new IllegalArgumentException("spanCounts must be greater than 1");
            }
            if (i13 < 0) {
                throw new IllegalArgumentException("minGap must be equal or greater than 0");
            }
            float f2 = ((i7 - (i12 * 2)) - (i11 * i10)) / (i10 - 1.0f);
            float f10 = i13;
            return f2 < f10 ? f10 : f2;
        }

        public final int calculateSpanCount(int i7, int i10) {
            if (i7 <= 0) {
                throw new IllegalArgumentException("totalColumns must be positive");
            }
            if (i10 <= 0) {
                throw new IllegalArgumentException("columnsPerSpan must be positive");
            }
            if (i10 <= i7) {
                return i7 / i10;
            }
            throw new IllegalArgumentException("totalColumns must be equal or greater than columnsPerSpan");
        }

        public final Dp getDEFAULT_BASE_WIDTH() {
            return SpanUtil.f4154a;
        }

        public final int calculateSpanCount(Dp dp, int i7, Dp dp2, int i10) {
            i.e(dp, "baseWidth");
            i.e(dp2, "layoutGridWindowWidth");
            if (i7 >= 1) {
                int value = (int) (dp2.div(dp).getValue() * i7);
                return value < i10 ? i10 : value;
            }
            throw new IllegalArgumentException("spanCountPerBaseWidth must be equal or greater than 1");
        }
    }
}
