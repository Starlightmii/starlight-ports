package com.coui.component.responsiveui.span;

import com.coui.component.responsiveui.unit.Dp;
import hg.c;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/coui/component/responsiveui/span/SpanUtil;", "", "Companion", "coui-support-responsiveui_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class SpanUtil {
    public static final int DEFAULT_COLUMNS_PER_SPAN = 4;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Dp f4875a = new Dp(360);

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001J\u001d\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J/\u0010\u0005\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\fJ7\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0015\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/coui/component/responsiveui/span/SpanUtil$Companion;", "", "", "totalColumns", "columnsPerSpan", "calculateSpanCount", "(II)I", "Lcom/coui/component/responsiveui/unit/Dp;", "baseWidth", "spanCountPerBaseWidth", "layoutGridWindowWidth", "minSpanCount", "(Lcom/coui/component/responsiveui/unit/Dp;ILcom/coui/component/responsiveui/unit/Dp;I)I", "windowWidth", "spanCounts", "spanWidth", "margin", "minGap", "", "calculateGapBetweenSpans", "(IIIII)F", "DEFAULT_BASE_WIDTH", "Lcom/coui/component/responsiveui/unit/Dp;", "getDEFAULT_BASE_WIDTH", "()Lcom/coui/component/responsiveui/unit/Dp;", "DEFAULT_COLUMNS_PER_SPAN", "I", "coui-support-responsiveui_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public Companion(f fVar) {
        }

        public static /* synthetic */ float calculateGapBetweenSpans$default(Companion companion, int i9, int i10, int i11, int i12, int i13, int i14, Object obj) {
            if ((i14 & 16) != 0) {
                i13 = 1;
            }
            return companion.calculateGapBetweenSpans(i9, i10, i11, i12, i13);
        }

        public static /* synthetic */ int calculateSpanCount$default(Companion companion, Dp dp, int i9, Dp dp2, int i10, int i11, Object obj) {
            if ((i11 & 8) != 0) {
                i10 = i9;
            }
            return companion.calculateSpanCount(dp, i9, dp2, i10);
        }

        public final float calculateGapBetweenSpans(int windowWidth, int spanCounts, int spanWidth, int margin, int minGap) {
            if (spanCounts <= 1) {
                throw new IllegalArgumentException("spanCounts must be greater than 1");
            }
            if (minGap >= 0) {
                return c.g(((windowWidth - (margin * 2)) - (spanWidth * spanCounts)) / (spanCounts - 1.0f), minGap);
            }
            throw new IllegalArgumentException("minGap must be equal or greater than 0");
        }

        public final int calculateSpanCount(int totalColumns, int columnsPerSpan) {
            if (totalColumns <= 0) {
                throw new IllegalArgumentException("totalColumns must be positive");
            }
            if (columnsPerSpan <= 0) {
                throw new IllegalArgumentException("columnsPerSpan must be positive");
            }
            if (columnsPerSpan <= totalColumns) {
                return totalColumns / columnsPerSpan;
            }
            throw new IllegalArgumentException("totalColumns must be equal or greater than columnsPerSpan");
        }

        public final Dp getDEFAULT_BASE_WIDTH() {
            return SpanUtil.f4875a;
        }

        public final int calculateSpanCount(Dp baseWidth, int spanCountPerBaseWidth, Dp layoutGridWindowWidth, int minSpanCount) {
            j.g(baseWidth, "baseWidth");
            j.g(layoutGridWindowWidth, "layoutGridWindowWidth");
            if (spanCountPerBaseWidth >= 1) {
                int value = (int) (layoutGridWindowWidth.div(baseWidth).getValue() * spanCountPerBaseWidth);
                return value < minSpanCount ? minSpanCount : value;
            }
            throw new IllegalArgumentException("spanCountPerBaseWidth must be equal or greater than 1");
        }
    }
}
