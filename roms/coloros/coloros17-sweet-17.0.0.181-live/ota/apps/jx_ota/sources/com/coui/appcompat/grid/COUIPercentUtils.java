package com.coui.appcompat.grid;

import android.content.Context;
import android.content.res.Resources;
import com.support.grid.R$dimen;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class COUIPercentUtils {
    private static final int CARD_LIST_FLAG = 2;
    private static final int LARGE_SCRREN_GRID_SIZE = 12;
    private static final int LARGE_SCRREN_WIDTH_LIMIT = 840;
    private static final int MEDIUM_SCRREN_GRID_SIZE = 8;
    private static final int MEDIUM_SCRREN_WIDTH_LIMIT = 600;
    private static final int PADDING_COUNT = 2;
    private static final int PREFERENCE_FLAG = 1;
    private static final int SMALL_SCRREN_GRID_SIZE = 4;
    private static final int SMALL_SCRREN_WIDTH_LIMIT = 480;

    @Deprecated
    public static float calculateWidth(float f3, int i9, int i10, int i11, Context context) {
        if (i9 <= 0 || i9 > i10) {
            return f3;
        }
        boolean z10 = i11 == 1 || i11 == 2;
        int dimensionPixelOffset = (i11 == 2 ? context.getResources().getDimensionPixelOffset(R$dimen.grid_guide_column_card_margin_start) : context.getResources().getDimensionPixelOffset(R$dimen.grid_guide_column_default_margin_start)) * 2;
        Resources resources = context.getResources();
        int i12 = R$dimen.grid_guide_column_gap;
        return ((((f3 - dimensionPixelOffset) - (resources.getDimensionPixelOffset(i12) * (i10 - 1))) / i10) * i9) + (Math.max(i9 - 1, 0) * context.getResources().getDimensionPixelOffset(i12)) + (z10 ? dimensionPixelOffset : 0);
    }

    @Deprecated
    public static int getTotalGridSize(Context context) {
        int i9 = context.getResources().getConfiguration().screenWidthDp;
        if (i9 < 600) {
            return 4;
        }
        if (i9 < LARGE_SCRREN_WIDTH_LIMIT) {
            return 8;
        }
        return i9 > LARGE_SCRREN_WIDTH_LIMIT ? 12 : 4;
    }
}
