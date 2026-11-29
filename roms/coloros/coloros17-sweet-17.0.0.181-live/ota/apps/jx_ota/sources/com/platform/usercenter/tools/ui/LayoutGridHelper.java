package com.platform.usercenter.tools.ui;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public class LayoutGridHelper {
    public static final int COLUMN_DEFAULT = 4;
    public static final int COLUMN_EXPANDED = 12;
    private static final int COLUMN_GUTTER = 8;
    public static final int COLUMN_MEDIUM = 8;
    public static final int MARGIN_LARGE = 24;
    public static final int MARGIN_SMALL = 16;
    private static final int SCREEN_EXPANDED = 840;
    private static final int SCREEN_MEDIUM = 600;

    public static int getContentWidthPx(Context context, int i9) {
        int iDip2px = DisplayUtil.dip2px(context, 8.0f);
        int gridColumns = getGridColumns(context) - (getMarginColumns(context) * 2);
        return ((gridColumns - 1) * iDip2px) + (oneColumnWidthPx(context, i9) * gridColumns);
    }

    public static int getDefaultContentWidthPx(Context context) {
        return getContentWidthPx(context, DisplayUtil.dip2px(context, 16.0f));
    }

    public static int getDefaultMarginPx(Context context) {
        return getMarginPx(context, DisplayUtil.dip2px(context, 16.0f));
    }

    public static int getGridColumns(Context context) {
        int i9 = context.getResources().getConfiguration().screenWidthDp;
        if (i9 >= SCREEN_EXPANDED) {
            return 12;
        }
        return i9 >= 600 ? 8 : 4;
    }

    public static int getMarginColumns(Context context) {
        int i9 = context.getResources().getConfiguration().screenWidthDp;
        if (i9 >= SCREEN_EXPANDED) {
            return 2;
        }
        return i9 >= 600 ? 1 : 0;
    }

    public static int getMarginPx(Context context, int i9) {
        int iDip2px = DisplayUtil.dip2px(context, 8.0f);
        return ((oneColumnWidthPx(context, i9) + iDip2px) * getMarginColumns(context)) + i9;
    }

    public static int oneColumnWidthPx(Context context, int i9) {
        int iDip2px = DisplayUtil.dip2px(context, context.getResources().getConfiguration().screenWidthDp);
        int iDip2px2 = DisplayUtil.dip2px(context, 8.0f);
        int gridColumns = getGridColumns(context);
        return ((iDip2px - (i9 * 2)) - ((gridColumns - 1) * iDip2px2)) / gridColumns;
    }
}
