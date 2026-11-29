package com.platform.usercenter.tools.ui;

import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import com.platform.usercenter.tools.UCBasicUtils;

/* JADX INFO: loaded from: classes2.dex */
public final class SizeUtils {

    public interface OnGetSizeListener {
        void onGetSize(View view);
    }

    private SizeUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    public static float applyDimension(float f3, int i9) {
        float f10;
        DisplayMetrics displayMetrics = Resources.getSystem().getDisplayMetrics();
        if (i9 == 0) {
            return f3;
        }
        if (i9 == 1) {
            f10 = displayMetrics.density;
        } else if (i9 == 2) {
            f10 = displayMetrics.scaledDensity;
        } else if (i9 == 3) {
            f3 *= displayMetrics.xdpi;
            f10 = 0.013888889f;
        } else if (i9 == 4) {
            f10 = displayMetrics.xdpi;
        } else {
            if (i9 != 5) {
                return 0.0f;
            }
            f3 *= displayMetrics.xdpi;
            f10 = 0.03937008f;
        }
        return f3 * f10;
    }

    public static int dp2px(float f3) {
        return getPxValue(f3, Resources.getSystem().getDisplayMetrics().density);
    }

    public static void forceGetViewSize(final View view, final OnGetSizeListener onGetSizeListener) {
        view.post(new Runnable() { // from class: com.platform.usercenter.tools.ui.SizeUtils.1
            @Override // java.lang.Runnable
            public void run() {
                OnGetSizeListener onGetSizeListener2 = onGetSizeListener;
                if (onGetSizeListener2 != null) {
                    onGetSizeListener2.onGetSize(view);
                }
            }
        });
    }

    private static int getDpValue(float f3, float f10) {
        return (int) ((f3 / f10) + 0.5f);
    }

    public static int getMeasuredHeight(View view) {
        return measureView(view)[1];
    }

    public static int getMeasuredWidth(View view) {
        return measureView(view)[0];
    }

    private static int getPtValue(float f3) {
        return (int) (((double) ((f3 * 72.0f) / UCBasicUtils.sContext.getResources().getDisplayMetrics().xdpi)) + 0.5d);
    }

    private static int getPxValue(float f3, float f10) {
        return (int) ((f3 * f10) + 0.5f);
    }

    public static int[] measureView(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-1, -2);
        }
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(0, 0, layoutParams.width);
        int i9 = layoutParams.height;
        view.measure(childMeasureSpec, i9 > 0 ? View.MeasureSpec.makeMeasureSpec(i9, 1073741824) : View.MeasureSpec.makeMeasureSpec(0, 0));
        return new int[]{view.getMeasuredWidth(), view.getMeasuredHeight()};
    }

    public static int pt2Px(float f3) {
        return (int) (((double) ((f3 * UCBasicUtils.sContext.getResources().getDisplayMetrics().xdpi) / 72.0f)) + 0.5d);
    }

    public static int px2Pt(float f3) {
        return getPtValue(f3);
    }

    public static int px2dp(float f3) {
        return getDpValue(f3, Resources.getSystem().getDisplayMetrics().density);
    }

    public static int px2sp(float f3) {
        return getDpValue(f3, Resources.getSystem().getDisplayMetrics().scaledDensity);
    }

    public static int sp2px(float f3) {
        return getPxValue(f3, Resources.getSystem().getDisplayMetrics().density);
    }
}
