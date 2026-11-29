package com.coui.appcompat.grid;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.view.e;
import b3.d;
import com.coui.component.responsiveui.ResponsiveUIModel;
import com.coui.component.responsiveui.layoutgrid.MarginType;
import com.coui.component.responsiveui.unit.Dp;
import com.coui.component.responsiveui.window.WindowSizeClass;
import com.coui.component.responsiveui.window.WindowTotalSizeClass;
import com.coui.component.responsiveui.window.WindowWidthSizeClass;
import com.support.responsiveui.R$dimen;
import e2.a;
import java.util.Arrays;
import kotlin.reflect.w;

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
        DEBUG = a.f8630b || Log.isLoggable(TAG, 3);
        sCouiFoldType = -1;
    }

    public static void calculatePadding(ResponsiveUIModel responsiveUIModel, int i9, int i10, boolean z10, float[] fArr) {
        int iMargin = responsiveUIModel.margin();
        int iGutter = responsiveUIModel.gutter();
        int iColumnCount = responsiveUIModel.columnCount();
        int[] iArrColumnWidth = responsiveUIModel.columnWidth();
        int i11 = (iColumnCount - i9) / 2;
        if (z10) {
            iMargin -= i10;
        }
        float f3 = iMargin;
        fArr[1] = f3;
        fArr[0] = f3;
        for (int i12 = 0; i12 < i11; i12++) {
            fArr[0] = fArr[0] + iArrColumnWidth[i12];
            fArr[1] = fArr[1] + iArrColumnWidth[(iColumnCount - i12) - 1];
        }
        float f10 = i11 * iGutter;
        fArr[0] = fArr[0] + f10;
        fArr[1] = fArr[1] + f10;
    }

    public static float calculateWidth(ResponsiveUIModel responsiveUIModel, int i9, int i10, boolean z10) {
        int iColumnCount = (responsiveUIModel.columnCount() - i9) / 2;
        float fWidth = responsiveUIModel.width(iColumnCount, (i9 + iColumnCount) - 1);
        if (DEBUG) {
            Log.d(TAG, "calculateWidth: width = " + fWidth);
        }
        if (!z10) {
            i10 = 0;
        }
        return fWidth + (i10 * 2);
    }

    public static int getChildLayerDefaultTypeMargin(Context context, int i9) {
        return (int) ((isLargeScreen(context, i9) ? 40 : 24) * context.getResources().getDisplayMetrics().density);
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

    public static boolean isLargePadWindow(Context context, int i9, int i10) {
        if (sCouiFoldType == -1) {
            sCouiFoldType = w.A(context) ? 1 : 0;
        }
        return (isLargeScreenDp(i9, i10) || isLargeScreenDp(i10, i9)) && sCouiFoldType != 1;
    }

    @Deprecated
    public static boolean isLargeScreen(Context context, int i9) {
        return WindowWidthSizeClass.INSTANCE.fromWidth(context, i9) == WindowWidthSizeClass.Expanded;
    }

    @Deprecated
    public static boolean isLargeScreenDp(int i9) {
        return WindowWidthSizeClass.INSTANCE.fromWidth(new Dp((float) i9)) == WindowWidthSizeClass.Expanded;
    }

    @Deprecated
    public static boolean isMediumScreen(Context context, int i9) {
        return WindowWidthSizeClass.INSTANCE.fromWidth(context, i9) == WindowWidthSizeClass.Medium;
    }

    @Deprecated
    public static boolean isMediumScreenDp(int i9) {
        return WindowWidthSizeClass.INSTANCE.fromWidth(new Dp((float) i9)) == WindowWidthSizeClass.Medium;
    }

    public static boolean isSmallScreen(Context context, int i9) {
        return WindowWidthSizeClass.INSTANCE.fromWidth(context, i9) == WindowWidthSizeClass.Compact;
    }

    public static boolean isSmallScreenDp(int i9) {
        return WindowWidthSizeClass.INSTANCE.fromWidth(new Dp((float) i9)) == WindowWidthSizeClass.Compact;
    }

    public static void measureChildWithPercent(Context context, View view, int i9, int i10, int i11, int i12, int i13) {
        if (i12 != 0) {
            if (i13 != 0) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                layoutParams.width = (int) calculateWidth(View.MeasureSpec.getSize(i9), i12, i10, i11, context);
                view.setLayoutParams(layoutParams);
            } else {
                int size = (View.MeasureSpec.getSize(i9) - ((int) calculateWidth(View.MeasureSpec.getSize(i9), i12, i10, i11, context))) / 2;
                if (view.getPaddingLeft() == size && view.getPaddingRight() == size) {
                    return;
                }
                view.setPaddingRelative(size, view.getPaddingTop(), size, view.getPaddingBottom());
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x029a  */
    /* JADX WARN: Code duplicated, block: B:103:0x029e  */
    /* JADX WARN: Code duplicated, block: B:106:0x02af  */
    /* JADX WARN: Code duplicated, block: B:109:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:112:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:114:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:117:0x02df A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:83:0x021e  */
    /* JADX WARN: Code duplicated, block: B:85:0x0256  */
    /* JADX WARN: Code duplicated, block: B:87:0x025a  */
    /* JADX WARN: Code duplicated, block: B:89:0x025e  */
    /* JADX WARN: Code duplicated, block: B:92:0x026f  */
    /* JADX WARN: Code duplicated, block: B:95:0x027c  */
    /* JADX WARN: Code duplicated, block: B:96:0x027e  */
    /* JADX WARN: Code duplicated, block: B:98:0x0292 A[PHI: r0
      0x0292: PHI (r0v10 int) = (r0v9 int), (r0v16 int), (r0v16 int) binds: [B:100:0x0298, B:86:0x0258, B:97:0x027f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:99:0x0294  */
    /* JADX WARN: Instruction removed from duplicated block: B:83:0x021e, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v9 */
    public static int measureLayout(View view, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, boolean z10, boolean z11) {
        int i17;
        int iColumnCount;
        ResponsiveUIModel responsiveUIModelChooseMargin;
        int dimensionPixelOffset;
        boolean z12;
        ?? r1;
        int i18;
        int i19;
        char c;
        MarginType marginType = i12 == 1 ? MarginType.MARGIN_SMALL : MarginType.MARGIN_LARGE;
        Rect rect = sRect;
        view.getWindowVisibleDisplayFrame(rect);
        boolean z13 = i11 == 1 || i11 == 2;
        int iF = d.f(view.getContext());
        int iMax = Math.max(i16, 0);
        int mode = View.MeasureSpec.getMode(i9);
        int size = View.MeasureSpec.getSize(i9);
        if (size <= 0 || !(mode == 1073741824 || mode == Integer.MIN_VALUE)) {
            if (DEBUG) {
                Log.d(TAG, "Skip measure because of parent measure unspecific: widthSize = " + size + "widthMode = " + mode);
            }
            return i9;
        }
        if (DEBUG) {
            StringBuilder sb2 = new StringBuilder("\npaddingFlag = ");
            sb2.append(i12 == 0 ? "large margin" : "small margin");
            sb2.append("\n isAddPadding = ");
            sb2.append(z13);
            sb2.append("\n typeFlag = ");
            e.A(sb2, i11, "\n screen width = ", iMax, "\n parent width = ");
            e.A(sb2, size, "\n widthMode = ", mode, "\n widthSize = ");
            sb2.append(size);
            sb2.append("\n getScreenHeightMetrics = ");
            sb2.append(d.f(view.getContext()));
            sb2.append("\n sRect.height() = ");
            sb2.append(rect.height());
            sb2.append("\n windowHeight = ");
            sb2.append(iF);
            sb2.append("\n requestGridNumber = ");
            i17 = i10;
            sb2.append(i17);
            Log.d(TAG, sb2.toString());
        } else {
            i17 = i10;
        }
        boolean z14 = z10 || z11;
        if (z14 && isLargeScreen(view.getContext(), iMax, iF)) {
            responsiveUIModelChooseMargin = new ResponsiveUIModel(view.getContext(), size, iF).chooseMargin(marginType);
            iColumnCount = responsiveUIModelChooseMargin.columnCount();
        } else {
            ResponsiveUIModel responsiveUIModelChooseMargin2 = new ResponsiveUIModel(view.getContext(), size, iF).chooseMargin(marginType);
            iColumnCount = i17;
            responsiveUIModelChooseMargin = responsiveUIModelChooseMargin2;
        }
        int iColumnCount2 = responsiveUIModelChooseMargin.columnCount();
        int childLayerDefaultTypeMargin = (z14 && i11 == 0) ? getChildLayerDefaultTypeMargin(view.getContext(), size, iF) : responsiveUIModelChooseMargin.margin();
        int defaultGridNumbers = iColumnCount == -1 ? getDefaultGridNumbers(responsiveUIModelChooseMargin) : Math.min(iColumnCount, iColumnCount2);
        if (z13) {
            dimensionPixelOffset = i11 == 1 ? view.getContext().getResources().getDimensionPixelOffset(R$dimen.grid_list_special_padding) : view.getContext().getResources().getDimensionPixelOffset(R$dimen.grid_card_special_padding);
        } else {
            dimensionPixelOffset = 0;
        }
        if (DEBUG) {
            StringBuilder sb3 = new StringBuilder("\nisParentChildHierarchy = ");
            sb3.append(z10);
            sb3.append("\n isActivityEmbedded = ");
            sb3.append(z11);
            sb3.append("\n isInPCMode = ");
            sb3.append(z14);
            sb3.append("\n isLargeScreen = ");
            sb3.append(isLargeScreen(view.getContext(), iMax, iF));
            sb3.append("\n columnCount = ");
            e.A(sb3, iColumnCount2, "\n margin = ", childLayerDefaultTypeMargin, "\n grid number = ");
            sb3.append(defaultGridNumbers);
            sb3.append("\n special padding = ");
            sb3.append(dimensionPixelOffset);
            Log.d(TAG, sb3.toString());
        }
        float fCalculateWidth = calculateWidth(responsiveUIModelChooseMargin, defaultGridNumbers, dimensionPixelOffset, z13);
        float[] fArr = new float[2];
        calculatePadding(responsiveUIModelChooseMargin, defaultGridNumbers, dimensionPixelOffset, z13, fArr);
        if (DEBUG) {
            Log.d(TAG, "\nBefore verify, contentWidth = " + fCalculateWidth + "\n padding left = " + fArr[0] + " padding right = " + fArr[1]);
        }
        int i20 = childLayerDefaultTypeMargin * 2;
        float f3 = size - i20;
        if (fCalculateWidth > f3 || (z14 && i11 == 0)) {
            if (DEBUG) {
                Log.d(TAG, "measureLayoutWithPercent: " + size + " " + i20);
            }
            fCalculateWidth = f3;
        }
        int i21 = (iColumnCount2 - defaultGridNumbers) / 2;
        if (!z14 || i11 != 2) {
            z12 = false;
            if (z14 && i11 == 0) {
                float f10 = childLayerDefaultTypeMargin;
                fArr[1] = f10;
                fArr[0] = f10;
            } else if (fArr[0] + fArr[1] + responsiveUIModelChooseMargin.width(i21, (i21 + defaultGridNumbers) - 1) > size) {
                if (z13) {
                    childLayerDefaultTypeMargin -= dimensionPixelOffset;
                }
                float f11 = childLayerDefaultTypeMargin;
                fArr[1] = f11;
                r1 = 0;
                fArr[0] = f11;
            } else {
                r1 = 0;
            }
            if (DEBUG) {
                Log.d(TAG, "\nAfter verify, contentWidth = " + fCalculateWidth + "\n padding left = " + fArr[r1] + " padding right = " + fArr[1] + "\n grid position from " + i21 + " to " + ((i21 + defaultGridNumbers) - 1));
            }
            if (defaultGridNumbers > 0) {
                i18 = i13;
                if (i18 != 0) {
                    i19 = 1;
                } else {
                    if (DEBUG) {
                        Log.d(TAG, "Padding mode");
                    }
                    if (view.getPaddingLeft() == fArr[0]) {
                        c = 1;
                        if (view.getPaddingRight() != fArr[1]) {
                            i19 = 1;
                        }
                    } else {
                        c = 1;
                    }
                    view.setPadding((int) fArr[0], view.getPaddingTop(), (int) fArr[c], view.getPaddingBottom());
                    i19 = 1;
                }
            } else {
                i18 = i13;
                if (i18 == 0) {
                    if (DEBUG) {
                        Log.d(TAG, "Exception Padding mode");
                    }
                    if (view.getPaddingLeft() == fArr[0]) {
                        i19 = 1;
                        if (view.getPaddingRight() != fArr[1]) {
                        }
                    } else {
                        i19 = 1;
                    }
                    view.setPadding(i14, view.getPaddingTop(), i15, view.getPaddingBottom());
                } else {
                    i19 = 1;
                }
            }
            if (i18 == i19) {
                return i9;
            }
            if (DEBUG) {
                Log.d(TAG, "Remeasure mode");
            }
            return View.MeasureSpec.makeMeasureSpec((int) fCalculateWidth, 1073741824);
        }
        float f12 = childLayerDefaultTypeMargin - dimensionPixelOffset;
        z12 = false;
        fArr[0] = f12;
        fArr[1] = f12;
        r1 = z12;
        if (DEBUG) {
            Log.d(TAG, "\nAfter verify, contentWidth = " + fCalculateWidth + "\n padding left = " + fArr[r1] + " padding right = " + fArr[1] + "\n grid position from " + i21 + " to " + ((i21 + defaultGridNumbers) - 1));
        }
        if (defaultGridNumbers > 0) {
            i18 = i13;
            if (i18 != 0) {
                i19 = 1;
            } else {
                if (DEBUG) {
                    Log.d(TAG, "Padding mode");
                }
                if (view.getPaddingLeft() == fArr[0]) {
                    c = 1;
                    if (view.getPaddingRight() != fArr[1]) {
                        i19 = 1;
                    }
                } else {
                    c = 1;
                }
                view.setPadding((int) fArr[0], view.getPaddingTop(), (int) fArr[c], view.getPaddingBottom());
                i19 = 1;
            }
        } else {
            i18 = i13;
            if (i18 == 0) {
                if (DEBUG) {
                    Log.d(TAG, "Exception Padding mode");
                }
                if (view.getPaddingLeft() == fArr[0]) {
                    i19 = 1;
                    if (view.getPaddingRight() != fArr[1]) {
                    }
                } else {
                    i19 = 1;
                }
                view.setPadding(i14, view.getPaddingTop(), i15, view.getPaddingBottom());
            } else {
                i19 = 1;
            }
        }
        if (i18 == i19) {
            return i9;
        }
        if (DEBUG) {
            Log.d(TAG, "Remeasure mode");
        }
        return View.MeasureSpec.makeMeasureSpec((int) fCalculateWidth, 1073741824);
    }

    public static void setDebug(boolean z10) {
        DEBUG = z10;
    }

    public static boolean isLargeScreen(Context context, int i9, int i10) {
        return WindowTotalSizeClass.INSTANCE.fromWidthAndHeight(context, i9, i10) == WindowTotalSizeClass.Expanded;
    }

    public static boolean isLargeScreenDp(int i9, int i10) {
        return WindowTotalSizeClass.INSTANCE.fromWidthAndHeight(new Dp((float) i9), new Dp((float) i10)) == WindowTotalSizeClass.Expanded;
    }

    public static boolean isMediumScreen(Context context, int i9, int i10) {
        WindowTotalSizeClass windowTotalSizeClassFromWidthAndHeight = WindowTotalSizeClass.INSTANCE.fromWidthAndHeight(context, i9, i10);
        return windowTotalSizeClassFromWidthAndHeight == WindowTotalSizeClass.MediumPortrait || windowTotalSizeClassFromWidthAndHeight == WindowTotalSizeClass.MediumLandScape || windowTotalSizeClassFromWidthAndHeight == WindowTotalSizeClass.MediumSquare || windowTotalSizeClassFromWidthAndHeight == WindowTotalSizeClass.ExpandedPortrait || windowTotalSizeClassFromWidthAndHeight == WindowTotalSizeClass.ExpandedLandPortrait;
    }

    @Deprecated
    public static boolean isMediumScreenDp(Context context, int i9) {
        float f3 = i9;
        return WindowSizeClass.INSTANCE.calculateFromSize(new Dp(f3), new Dp(f3)).getWindowWidthSizeClass() == WindowWidthSizeClass.Medium;
    }

    @Deprecated
    public static boolean isSmallScreenDp(Context context, int i9) {
        float f3 = i9;
        return WindowSizeClass.INSTANCE.calculateFromSize(new Dp(f3), new Dp(f3)).getWindowWidthSizeClass() == WindowWidthSizeClass.Compact;
    }

    public static int getChildLayerDefaultTypeMargin(Context context, int i9, int i10) {
        float f3;
        float f10;
        if (isLargeScreen(context, i9, i10)) {
            f3 = context.getResources().getDisplayMetrics().density;
            f10 = 40.0f;
        } else {
            f3 = context.getResources().getDisplayMetrics().density;
            f10 = 24.0f;
        }
        return (int) (f3 * f10);
    }

    @Deprecated
    public static boolean isLargeScreenDp(Context context, int i9) {
        float f3 = i9;
        return WindowSizeClass.INSTANCE.calculateFromSize(new Dp(f3), new Dp(f3)).getWindowWidthSizeClass() == WindowWidthSizeClass.Expanded;
    }

    public static boolean isMediumScreenDp(int i9, int i10) {
        WindowTotalSizeClass windowTotalSizeClassFromWidthAndHeight = WindowTotalSizeClass.INSTANCE.fromWidthAndHeight(new Dp(i9), new Dp(i10));
        return windowTotalSizeClassFromWidthAndHeight == WindowTotalSizeClass.MediumPortrait || windowTotalSizeClassFromWidthAndHeight == WindowTotalSizeClass.MediumLandScape || windowTotalSizeClassFromWidthAndHeight == WindowTotalSizeClass.MediumSquare || windowTotalSizeClassFromWidthAndHeight == WindowTotalSizeClass.ExpandedPortrait;
    }

    @Deprecated
    public static float calculateWidth(float f3, int i9, int i10, int i11, Context context) {
        return calculateWidth(f3, context instanceof Activity ? getScreenPhysicalHeight((Activity) context) : 0, i9, i10, i11, context);
    }

    public static float calculateWidth(float f3, float f10, int i9, int i10, int i11, Context context) {
        int dimensionPixelOffset;
        MarginType marginType = i11 == 1 ? MarginType.MARGIN_SMALL : MarginType.MARGIN_LARGE;
        boolean z10 = i10 == 1 || i10 == 2;
        ResponsiveUIModel responsiveUIModelChooseMargin = new ResponsiveUIModel(context, (int) f3, (int) f10).chooseMargin(marginType);
        int iMargin = responsiveUIModelChooseMargin.margin();
        int iColumnCount = responsiveUIModelChooseMargin.columnCount();
        if (DEBUG) {
            Log.d(TAG, "calculateWidth: responsiveUIProxy.columnCount() = " + responsiveUIModelChooseMargin.columnCount() + " gridNumber = " + i9 + " screenSize = " + f3);
        }
        int defaultGridNumbers = i9 == -1 ? getDefaultGridNumbers(responsiveUIModelChooseMargin) : Math.min(i9, iColumnCount);
        float fCalculateGridWidth = responsiveUIModelChooseMargin.calculateGridWidth(defaultGridNumbers);
        if (DEBUG) {
            Log.d(TAG, "calculateWidth = " + fCalculateGridWidth + " gridNumber = " + defaultGridNumbers + " getColumnsCount = " + responsiveUIModelChooseMargin.columnCount() + " width = " + fCalculateGridWidth + " margin = " + iMargin + " screenWidth = " + f3 + " columnWidth = " + Arrays.toString(responsiveUIModelChooseMargin.columnWidth()) + " typeFlag = " + i10 + "isAddPadding = " + z10);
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
    public static int measureLayout(View view, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, boolean z10, boolean z11) {
        return measureLayout(view, i9, i11, i12, i13, i14, i15, i16, i17, z10, z11);
    }
}
