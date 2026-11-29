package com.coui.appcompat.grid;

import a0.c;
import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.coui.component.responsiveui.ResponsiveUIModel;
import com.coui.component.responsiveui.layoutgrid.MarginType;
import com.coui.component.responsiveui.unit.Dp;
import com.coui.component.responsiveui.window.WindowSizeClass;
import com.coui.component.responsiveui.window.WindowTotalSizeClass;
import com.coui.component.responsiveui.window.WindowWidthSizeClass;
import com.support.responsiveui.R$dimen;
import java.util.Arrays;
import org.apache.commons.lang3.StringUtils;
import ra.i;
import v5.f;
import w4.a;

/* JADX INFO: loaded from: classes.dex */
public class COUIResponsiveUtils {
    private static final int AUTO_GRID_NUMBER = -1;
    private static final int CARD_LIST_FLAG = 2;
    private static boolean DEBUG = false;
    private static final int DEFAULT_COLUMNS_FOR_CHILD = 8;
    private static final int DEFAULT_COLUMNS_FOR_COMPAT = 4;
    private static final int DEFAULT_COLUMNS_FOR_EXPANDED = 8;
    private static final int DEFAULT_COLUMNS_FOR_MEDIUM = 6;
    private static final int DEFAULT_FLAG = 0;
    private static final int LARGE_PADDING = 0;
    private static final int LIST_FLAG = 1;
    private static final int MARGIN_LARGE_DP_IN_LARGE_SCREEN = 40;
    private static final int MARGIN_LARGE_DP_IN_NON_LARGE_SCREEN = 24;
    private static final int PADDING_COUNT = 2;
    private static final int PADDING_MODE = 0;
    private static final int REMEASURE_MODE = 1;
    private static final int SMALL_PADDING = 1;
    private static final String TAG = "COUIResponsiveUtils";
    private static int sCouiFoldType;
    private static final Rect sRect = new Rect();
    private static final Point sPoint = new Point();

    static {
        DEBUG = a.f10032b || Log.isLoggable(TAG, 3);
        sCouiFoldType = -1;
    }

    public static void calculatePadding(ResponsiveUIModel responsiveUIModel, int i7, int i10, boolean z10, float[] fArr) {
        int iMargin = responsiveUIModel.margin();
        int iGutter = responsiveUIModel.gutter();
        int iColumnCount = responsiveUIModel.columnCount();
        int[] iArrColumnWidth = responsiveUIModel.columnWidth();
        int i11 = (iColumnCount - i7) / 2;
        if (z10) {
            iMargin -= i10;
        }
        float f2 = iMargin;
        fArr[1] = f2;
        fArr[0] = f2;
        for (int i12 = 0; i12 < i11; i12++) {
            fArr[0] = fArr[0] + iArrColumnWidth[i12];
            fArr[1] = fArr[1] + iArrColumnWidth[(iColumnCount - i12) - 1];
        }
        float f10 = i11 * iGutter;
        fArr[0] = fArr[0] + f10;
        fArr[1] = fArr[1] + f10;
    }

    public static float calculateWidth(ResponsiveUIModel responsiveUIModel, int i7, int i10, boolean z10) {
        int iColumnCount = (responsiveUIModel.columnCount() - i7) / 2;
        float fWidth = responsiveUIModel.width(iColumnCount, (i7 + iColumnCount) - 1);
        if (DEBUG) {
            Log.d(TAG, "calculateWidth: width = " + fWidth);
        }
        if (!z10) {
            i10 = 0;
        }
        return fWidth + (i10 * 2);
    }

    public static int getChildLayerDefaultTypeMargin(Context context, int i7) {
        return (int) ((isLargeScreen(context, i7) ? 40 : 24) * context.getResources().getDisplayMetrics().density);
    }

    public static int getDefaultGridNumbers(ResponsiveUIModel responsiveUIModel) {
        WindowTotalSizeClass windowTotalSizeClass = responsiveUIModel.windowSizeClass().getWindowTotalSizeClass();
        if (windowTotalSizeClass.equals(WindowTotalSizeClass.Compact)) {
            return 4;
        }
        if (windowTotalSizeClass.equals(WindowTotalSizeClass.Expanded)) {
            return 8;
        }
        return (windowTotalSizeClass.equals(WindowTotalSizeClass.MediumLandScape) || windowTotalSizeClass.equals(WindowTotalSizeClass.MediumPortrait) || windowTotalSizeClass.equals(WindowTotalSizeClass.MediumSquare) || windowTotalSizeClass.equals(WindowTotalSizeClass.ExpandedLandPortrait) || windowTotalSizeClass.equals(WindowTotalSizeClass.ExpandedPortrait)) ? 6 : 4;
    }

    public static int getScreenPhysicalHeight(Activity activity) {
        return activity.getWindowManager().getMaximumWindowMetrics().getBounds().height();
    }

    public static int getScreenPhysicalWidth(Activity activity) {
        return activity.getWindowManager().getMaximumWindowMetrics().getBounds().width();
    }

    @Deprecated
    public static boolean isActivityEmbedded(Context context) {
        return false;
    }

    public static boolean isLargePadWindow(Context context, int i7, int i10) {
        if (sCouiFoldType == -1) {
            sCouiFoldType = i.d(context) ? 1 : 0;
        }
        return (isLargeScreenDp(i7, i10) || isLargeScreenDp(i10, i7)) && sCouiFoldType != 1;
    }

    @Deprecated
    public static boolean isLargeScreen(Context context, int i7) {
        return WindowWidthSizeClass.Companion.fromWidth(context, i7) == WindowWidthSizeClass.Expanded;
    }

    @Deprecated
    public static boolean isLargeScreenDp(int i7) {
        return WindowWidthSizeClass.Companion.fromWidth(new Dp((float) i7)) == WindowWidthSizeClass.Expanded;
    }

    @Deprecated
    public static boolean isMediumScreen(Context context, int i7) {
        return WindowWidthSizeClass.Companion.fromWidth(context, i7) == WindowWidthSizeClass.Medium;
    }

    @Deprecated
    public static boolean isMediumScreenDp(int i7) {
        return WindowWidthSizeClass.Companion.fromWidth(new Dp((float) i7)) == WindowWidthSizeClass.Medium;
    }

    public static boolean isSmallScreen(Context context, int i7) {
        return WindowWidthSizeClass.Companion.fromWidth(context, i7) == WindowWidthSizeClass.Compact;
    }

    public static boolean isSmallScreenDp(int i7) {
        return WindowWidthSizeClass.Companion.fromWidth(new Dp((float) i7)) == WindowWidthSizeClass.Compact;
    }

    public static void measureChildWithPercent(Context context, View view, int i7, int i10, int i11, int i12, int i13) {
        if (i12 != 0) {
            if (i13 != 0) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                layoutParams.width = (int) calculateWidth(View.MeasureSpec.getSize(i7), i12, i10, i11, context);
                view.setLayoutParams(layoutParams);
            } else {
                int size = (View.MeasureSpec.getSize(i7) - ((int) calculateWidth(View.MeasureSpec.getSize(i7), i12, i10, i11, context))) / 2;
                if (view.getPaddingLeft() == size && view.getPaddingRight() == size) {
                    return;
                }
                view.setPaddingRelative(size, view.getPaddingTop(), size, view.getPaddingBottom());
            }
        }
    }

    public static int measureLayout(View view, int i7, int i10, int i11, int i12, int i13, int i14, int i15, int i16, boolean z10, boolean z11) {
        int i17;
        int iColumnCount;
        ResponsiveUIModel responsiveUIModelChooseMargin;
        int dimensionPixelOffset;
        int i18;
        char c5;
        MarginType marginType = i12 == 1 ? MarginType.MARGIN_SMALL : MarginType.MARGIN_LARGE;
        Rect rect = sRect;
        view.getWindowVisibleDisplayFrame(rect);
        boolean z12 = i11 == 1 || i11 == 2;
        int iH = f.h(view.getContext());
        int iMax = Math.max(i16, 0);
        int mode = View.MeasureSpec.getMode(i7);
        int size = View.MeasureSpec.getSize(i7);
        if (size > 0 && (mode == 1073741824 || mode == Integer.MIN_VALUE)) {
            if (DEBUG) {
                StringBuilder sb = new StringBuilder("\npaddingFlag = ");
                sb.append(i12 == 0 ? "large margin" : "small margin");
                sb.append("\n isAddPadding = ");
                sb.append(z12);
                sb.append("\n typeFlag = ");
                okio.a.t(sb, i11, "\n screen width = ", iMax, "\n parent width = ");
                okio.a.t(sb, size, "\n widthMode = ", mode, "\n widthSize = ");
                sb.append(size);
                sb.append("\n getScreenHeightMetrics = ");
                sb.append(f.h(view.getContext()));
                sb.append("\n sRect.height() = ");
                sb.append(rect.height());
                sb.append("\n windowHeight = ");
                sb.append(iH);
                sb.append("\n requestGridNumber = ");
                i17 = i10;
                c.y(sb, i17, TAG);
            } else {
                i17 = i10;
            }
            boolean z13 = z10 || z11;
            if (z13 && isLargeScreen(view.getContext(), iMax, iH)) {
                responsiveUIModelChooseMargin = new ResponsiveUIModel(view.getContext(), size, iH).chooseMargin(marginType);
                iColumnCount = responsiveUIModelChooseMargin.columnCount();
            } else {
                ResponsiveUIModel responsiveUIModelChooseMargin2 = new ResponsiveUIModel(view.getContext(), size, iH).chooseMargin(marginType);
                iColumnCount = i17;
                responsiveUIModelChooseMargin = responsiveUIModelChooseMargin2;
            }
            int iColumnCount2 = responsiveUIModelChooseMargin.columnCount();
            int childLayerDefaultTypeMargin = (z13 && i11 == 0) ? getChildLayerDefaultTypeMargin(view.getContext(), size, iH) : responsiveUIModelChooseMargin.margin();
            int defaultGridNumbers = iColumnCount == -1 ? getDefaultGridNumbers(responsiveUIModelChooseMargin) : Math.min(iColumnCount, iColumnCount2);
            if (z12) {
                dimensionPixelOffset = i11 == 1 ? view.getContext().getResources().getDimensionPixelOffset(R$dimen.grid_list_special_padding) : view.getContext().getResources().getDimensionPixelOffset(R$dimen.grid_card_special_padding);
            } else {
                dimensionPixelOffset = 0;
            }
            if (DEBUG) {
                StringBuilder sb2 = new StringBuilder("\nisParentChildHierarchy = ");
                sb2.append(z10);
                sb2.append("\n isActivityEmbedded = ");
                sb2.append(z11);
                sb2.append("\n isInPCMode = ");
                sb2.append(z13);
                sb2.append("\n isLargeScreen = ");
                sb2.append(isLargeScreen(view.getContext(), iMax, iH));
                sb2.append("\n columnCount = ");
                okio.a.t(sb2, iColumnCount2, "\n margin = ", childLayerDefaultTypeMargin, "\n grid number = ");
                sb2.append(defaultGridNumbers);
                sb2.append("\n special padding = ");
                sb2.append(dimensionPixelOffset);
                Log.d(TAG, sb2.toString());
            }
            float fCalculateWidth = calculateWidth(responsiveUIModelChooseMargin, defaultGridNumbers, dimensionPixelOffset, z12);
            float[] fArr = new float[2];
            calculatePadding(responsiveUIModelChooseMargin, defaultGridNumbers, dimensionPixelOffset, z12, fArr);
            if (DEBUG) {
                Log.d(TAG, "\nBefore verify, contentWidth = " + fCalculateWidth + "\n padding left = " + fArr[0] + " padding right = " + fArr[1]);
            }
            int i19 = childLayerDefaultTypeMargin * 2;
            float f2 = size - i19;
            if (fCalculateWidth > f2 || (z13 && i11 == 0)) {
                if (DEBUG) {
                    Log.d(TAG, "measureLayoutWithPercent: " + size + StringUtils.SPACE + i19);
                }
                fCalculateWidth = f2;
            } else {
                dimensionPixelOffset = dimensionPixelOffset;
            }
            int i20 = (iColumnCount2 - defaultGridNumbers) / 2;
            if (z13 && i11 == 2) {
                float f10 = childLayerDefaultTypeMargin - dimensionPixelOffset;
                fArr[0] = f10;
                fArr[1] = f10;
            } else if (z13 && i11 == 0) {
                float f11 = childLayerDefaultTypeMargin;
                fArr[1] = f11;
                fArr[0] = f11;
            } else if (fArr[0] + fArr[1] + responsiveUIModelChooseMargin.width(i20, (i20 + defaultGridNumbers) - 1) > size) {
                if (z12) {
                    childLayerDefaultTypeMargin -= dimensionPixelOffset;
                }
                float f12 = childLayerDefaultTypeMargin;
                fArr[1] = f12;
                fArr[0] = f12;
            }
            if (DEBUG) {
                StringBuilder sb3 = new StringBuilder("\nAfter verify, contentWidth = ");
                sb3.append(fCalculateWidth);
                sb3.append("\n padding left = ");
                sb3.append(fArr[0]);
                sb3.append(" padding right = ");
                sb3.append(fArr[1]);
                sb3.append("\n grid position from ");
                sb3.append(i20);
                sb3.append(" to ");
                c.y(sb3, (i20 + defaultGridNumbers) - 1, TAG);
            }
            if (defaultGridNumbers > 0) {
                if (i13 != 0) {
                    i18 = 1;
                } else {
                    if (DEBUG) {
                        Log.d(TAG, "Padding mode");
                    }
                    if (view.getPaddingLeft() == fArr[0]) {
                        c5 = 1;
                        if (view.getPaddingRight() == fArr[1]) {
                            i18 = 1;
                        }
                    } else {
                        c5 = 1;
                    }
                    view.setPadding((int) fArr[0], view.getPaddingTop(), (int) fArr[c5], view.getPaddingBottom());
                    i18 = 1;
                }
            } else if (i13 == 0) {
                if (DEBUG) {
                    Log.d(TAG, "Exception Padding mode");
                }
                if (view.getPaddingLeft() == fArr[0]) {
                    i18 = 1;
                    if (view.getPaddingRight() != fArr[1]) {
                    }
                } else {
                    i18 = 1;
                }
                view.setPadding(i14, view.getPaddingTop(), i15, view.getPaddingBottom());
            } else {
                i18 = 1;
            }
            if (i13 == i18) {
                if (DEBUG) {
                    Log.d(TAG, "Remeasure mode");
                }
                return View.MeasureSpec.makeMeasureSpec((int) fCalculateWidth, 1073741824);
            }
        } else if (DEBUG) {
            Log.d(TAG, "Skip measure because of parent measure unspecific: widthSize = " + size + "widthMode = " + mode);
        }
        return i7;
    }

    public static void setDebug(boolean z10) {
        DEBUG = z10;
    }

    public static boolean isLargeScreen(Context context, int i7, int i10) {
        return WindowTotalSizeClass.Companion.fromWidthAndHeight(context, i7, i10) == WindowTotalSizeClass.Expanded;
    }

    public static boolean isLargeScreenDp(int i7, int i10) {
        return WindowTotalSizeClass.Companion.fromWidthAndHeight(new Dp((float) i7), new Dp((float) i10)) == WindowTotalSizeClass.Expanded;
    }

    public static boolean isMediumScreen(Context context, int i7, int i10) {
        WindowTotalSizeClass windowTotalSizeClassFromWidthAndHeight = WindowTotalSizeClass.Companion.fromWidthAndHeight(context, i7, i10);
        return windowTotalSizeClassFromWidthAndHeight == WindowTotalSizeClass.MediumPortrait || windowTotalSizeClassFromWidthAndHeight == WindowTotalSizeClass.MediumLandScape || windowTotalSizeClassFromWidthAndHeight == WindowTotalSizeClass.MediumSquare || windowTotalSizeClassFromWidthAndHeight == WindowTotalSizeClass.ExpandedPortrait || windowTotalSizeClassFromWidthAndHeight == WindowTotalSizeClass.ExpandedLandPortrait;
    }

    @Deprecated
    public static boolean isMediumScreenDp(Context context, int i7) {
        float f2 = i7;
        return WindowSizeClass.Companion.calculateFromSize(new Dp(f2), new Dp(f2)).getWindowWidthSizeClass() == WindowWidthSizeClass.Medium;
    }

    @Deprecated
    public static boolean isSmallScreenDp(Context context, int i7) {
        float f2 = i7;
        return WindowSizeClass.Companion.calculateFromSize(new Dp(f2), new Dp(f2)).getWindowWidthSizeClass() == WindowWidthSizeClass.Compact;
    }

    public static int getChildLayerDefaultTypeMargin(Context context, int i7, int i10) {
        float f2;
        float f10;
        if (isLargeScreen(context, i7, i10)) {
            f2 = context.getResources().getDisplayMetrics().density;
            f10 = 40.0f;
        } else {
            f2 = context.getResources().getDisplayMetrics().density;
            f10 = 24.0f;
        }
        return (int) (f2 * f10);
    }

    @Deprecated
    public static boolean isLargeScreenDp(Context context, int i7) {
        float f2 = i7;
        return WindowSizeClass.Companion.calculateFromSize(new Dp(f2), new Dp(f2)).getWindowWidthSizeClass() == WindowWidthSizeClass.Expanded;
    }

    public static boolean isMediumScreenDp(int i7, int i10) {
        WindowTotalSizeClass windowTotalSizeClassFromWidthAndHeight = WindowTotalSizeClass.Companion.fromWidthAndHeight(new Dp(i7), new Dp(i10));
        return windowTotalSizeClassFromWidthAndHeight == WindowTotalSizeClass.MediumPortrait || windowTotalSizeClassFromWidthAndHeight == WindowTotalSizeClass.MediumLandScape || windowTotalSizeClassFromWidthAndHeight == WindowTotalSizeClass.MediumSquare || windowTotalSizeClassFromWidthAndHeight == WindowTotalSizeClass.ExpandedPortrait;
    }

    @Deprecated
    public static float calculateWidth(float f2, int i7, int i10, int i11, Context context) {
        return calculateWidth(f2, context instanceof Activity ? getScreenPhysicalHeight((Activity) context) : 0, i7, i10, i11, context);
    }

    public static float calculateWidth(float f2, float f10, int i7, int i10, int i11, Context context) {
        int dimensionPixelOffset;
        MarginType marginType = i11 == 1 ? MarginType.MARGIN_SMALL : MarginType.MARGIN_LARGE;
        boolean z10 = i10 == 1 || i10 == 2;
        ResponsiveUIModel responsiveUIModelChooseMargin = new ResponsiveUIModel(context, (int) f2, (int) f10).chooseMargin(marginType);
        int iMargin = responsiveUIModelChooseMargin.margin();
        int iColumnCount = responsiveUIModelChooseMargin.columnCount();
        if (DEBUG) {
            Log.d(TAG, "calculateWidth: responsiveUIProxy.columnCount() = " + responsiveUIModelChooseMargin.columnCount() + " gridNumber = " + i7 + " screenSize = " + f2);
        }
        int defaultGridNumbers = i7 == -1 ? getDefaultGridNumbers(responsiveUIModelChooseMargin) : Math.min(i7, iColumnCount);
        float fCalculateGridWidth = responsiveUIModelChooseMargin.calculateGridWidth(defaultGridNumbers);
        if (DEBUG) {
            Log.d(TAG, "calculateWidth = " + fCalculateGridWidth + " gridNumber = " + defaultGridNumbers + " getColumnsCount = " + responsiveUIModelChooseMargin.columnCount() + " width = " + fCalculateGridWidth + " margin = " + iMargin + " screenWidth = " + f2 + " columnWidth = " + Arrays.toString(responsiveUIModelChooseMargin.columnWidth()) + " typeFlag = " + i10 + "isAddPadding = " + z10);
        }
        if (!z10) {
            dimensionPixelOffset = 0;
        } else if (i10 == 1) {
            dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R$dimen.grid_list_special_padding);
        } else {
            dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R$dimen.grid_card_special_padding);
        }
        return fCalculateGridWidth + ((z10 ? dimensionPixelOffset : 0) * 2);
    }

    @Deprecated
    public static int measureLayout(View view, int i7, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, boolean z10, boolean z11) {
        return measureLayout(view, i7, i11, i12, i13, i14, i15, i16, i17, z10, z11);
    }
}
