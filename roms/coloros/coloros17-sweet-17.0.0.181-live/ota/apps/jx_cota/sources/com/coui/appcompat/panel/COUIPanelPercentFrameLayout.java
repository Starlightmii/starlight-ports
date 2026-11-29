package com.coui.appcompat.panel;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.WindowInsets;
import com.coui.appcompat.grid.COUIPercentWidthFrameLayout;
import com.coui.appcompat.grid.COUIResponsiveUtils;
import com.oplus.graphics.OplusOutline;
import com.oplus.graphics.OplusOutlineAdapter;
import com.support.appcompat.R$attr;
import com.support.appcompat.R$dimen;
import com.support.panel.R$styleable;
import ra.i;
import v5.f;
import x1.j;

/* JADX INFO: loaded from: classes.dex */
public class COUIPanelPercentFrameLayout extends COUIPercentWidthFrameLayout {
    private static final int MAX_ALPHA = 255;
    public static final float MEDIUM_AND_LARGE_SCREEN = 2.0f;
    public static final float SMALL_SCREEN = 1.0f;
    private static final String TAG = "COUIPanelPercentFrameLayout";
    private static final int UNSET_WIDTH = -1;
    private Bitmap mBitmap;
    private int mBottomDiff;
    private final Paint mClipPaint;
    private boolean mHasAnchor;
    private boolean mIsHandlePanel;
    private boolean mIsSupportSmoothRoundCorner;
    private int mMaxHeight;
    private int mMaxHeightOfAttr;
    private int mMaxWidth;
    private final Rect mMeasureRect;
    private Rect mOplusOutLineRect;
    private ViewOutlineProvider mOutlineProvider;
    private int mPanelMaxWidthPx;
    private final Path mPath;
    private int mPreferWidth;
    private float mRadius;
    private float mRatio;
    private final RectF mRectF;
    private boolean mUseBackgroundBlur;
    private boolean mUseNormalSmoothCorner;
    private float mWeight;
    private float mWeightForOS16_1;

    public COUIPanelPercentFrameLayout(Context context) {
        this(context, null);
    }

    private Bitmap createClipSmoothRoundBitmap() {
        if (this.mRectF.width() <= 0.0f || this.mRectF.height() <= 0.0f) {
            w4.a.c(TAG, "createClipSmoothRoundBitmap return for width and height must be > 0");
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int) this.mRectF.width(), (int) this.mRectF.height(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(1);
        paint.setColor(-1);
        canvas.drawPath(this.mPath, paint);
        return bitmapCreateBitmap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void enforceChangeScreenWidth() {
        if (this.mPreferWidth == -1) {
            return;
        }
        try {
            Resources resources = getContext().getResources();
            Configuration configuration = resources.getConfiguration();
            int i7 = configuration.screenWidthDp;
            int i10 = this.mPreferWidth;
            if (i7 == i10) {
                return;
            }
            configuration.screenWidthDp = i10;
            resources.updateConfiguration(configuration, resources.getDisplayMetrics());
            Log.d(TAG, "enforceChangeScreenWidth : PreferWidth:" + this.mPreferWidth);
        } catch (Exception unused) {
            Log.d(TAG, "enforceChangeScreenWidth : failed to updateConfiguration");
        }
    }

    private void initAttr(AttributeSet attributeSet) {
        if (getContext() != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.COUIPanelPercentFrameLayout);
            this.mMaxHeight = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.COUIPanelPercentFrameLayout_maxPanelHeight, 0);
            typedArrayObtainStyledAttributes.recycle();
        }
        this.mMaxHeightOfAttr = this.mMaxHeight;
        this.mWeightForOS16_1 = getResources().getFloat(R$dimen.weight_16_1_large);
        this.mPanelMaxWidthPx = getResources().getDimensionPixelSize(com.support.panel.R$dimen.coui_panel_max_width);
        this.mRatio = COUIPanelMultiWindowUtils.isSmallScreen(getContext(), null) ? 1.0f : 2.0f;
        initRadiusAndWeight();
    }

    private void initRadiusAndWeight() {
        boolean z10 = i.g() && i.h() && !this.mUseNormalSmoothCorner;
        this.mIsSupportSmoothRoundCorner = z10;
        if (!z10) {
            this.mRadius = j.f(getContext(), R$attr.couiRoundCornerXXXXL);
            this.mWeight = 0.0f;
            updateClipToOutline(true);
        } else if (i.b() == 0) {
            this.mRadius = j.f(getContext(), R$attr.couiRoundCornerXXXXLRadius);
            this.mWeight = j.g(getContext(), R$attr.couiRoundCornerXXXXLWeight);
        } else if (i.b() == 1) {
            updateClipToOutline(false);
            if (pa.d.l() > 37) {
                this.mRadius = getResources().getDimension(R$dimen.coui_round_corner_xxxxl_radius_large_16_1);
                this.mWeight = this.mWeightForOS16_1;
            } else {
                this.mRadius = j.f(getContext(), R$attr.couiRoundCornerXXXXL);
                this.mWeight = 0.0f;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int updateBottomCornerRadius() {
        if (this.mIsHandlePanel) {
            return getContext().getResources().getDimensionPixelOffset(com.support.panel.R$dimen.coui_bottom_sheet_bg_top_corner_radius);
        }
        int dimensionPixelOffset = getContext().getResources().getDimensionPixelOffset(com.support.panel.R$dimen.coui_bottom_sheet_bg_bottom_corner_radius);
        Activity activityD = f.d(getContext());
        if (activityD != null) {
            int requestedOrientation = activityD.getRequestedOrientation();
            if (requestedOrientation == 1 && (activityD.getResources().getConfiguration().screenLayout & 48) == 32) {
                return getContext().getResources().getDimensionPixelOffset(com.support.panel.R$dimen.coui_bottom_sheet_bg_top_corner_radius);
            }
            if (requestedOrientation == 0) {
                return 0;
            }
        }
        return dimensionPixelOffset;
    }

    private void updatePath() {
        this.mPath.reset();
        if (updateBottomCornerRadius() == 0) {
            b5.b.c(this.mPath, this.mRectF, this.mRadius, this.mWeight, true, true);
        } else {
            b5.b.c(this.mPath, this.mRectF, this.mRadius, this.mWeight, false, false);
        }
    }

    public void delPreferWidth() {
        this.mPreferWidth = -1;
        Log.d(TAG, "delPreferWidth");
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        if (getClipToOutline()) {
            super.draw(canvas);
            return;
        }
        if (this.mBitmap == null || pa.d.l() >= 37) {
            canvas.save();
            canvas.clipPath(this.mPath);
            super.draw(canvas);
            canvas.restore();
            return;
        }
        int iSaveLayer = canvas.saveLayer(null, null);
        super.draw(canvas);
        canvas.drawBitmap(this.mBitmap, 0.0f, 0.0f, this.mClipPaint);
        canvas.restoreToCount(iSaveLayer);
    }

    public int getGridNumber() {
        return this.mGridNumber;
    }

    public boolean getHasAnchor() {
        return this.mHasAnchor;
    }

    public int getPaddingSize() {
        return this.mPaddingSize;
    }

    public int getPaddingType() {
        return this.mPaddingType;
    }

    public float getRatio() {
        if (this.mIsHandlePanel) {
            return 1.0f;
        }
        return this.mRatio;
    }

    public boolean isIsHandlePanel() {
        return this.mIsHandlePanel;
    }

    @Override // android.view.View
    public WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        int paddingBottom = getPaddingBottom();
        WindowInsets windowInsetsOnApplyWindowInsets = super.onApplyWindowInsets(windowInsets);
        if (paddingBottom != 0 && getPaddingBottom() == 0) {
            setPaddingRelative(getPaddingStart(), getPaddingTop(), getPaddingEnd(), paddingBottom);
        }
        return windowInsetsOnApplyWindowInsets;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mRatio = COUIPanelMultiWindowUtils.isSmallScreen(getContext(), null) ? 1.0f : 2.0f;
    }

    @Override // com.coui.appcompat.grid.COUIPercentWidthFrameLayout, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i7, int i10) {
        getWindowVisibleDisplayFrame(this.mMeasureRect);
        int iHeight = this.mMeasureRect.height();
        int i11 = this.mMaxHeight;
        if (iHeight > i11 && i11 > 0 && i11 < View.MeasureSpec.getSize(i10)) {
            i10 = View.MeasureSpec.makeMeasureSpec(this.mMaxHeight, View.MeasureSpec.getMode(i10));
        }
        if (this.mMaxWidth != 0) {
            setPercentIndentEnabled(false);
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.mMaxWidth, View.MeasureSpec.getMode(i7)), i10);
            return;
        }
        setPercentIndentEnabled((COUIPanelMultiWindowUtils.isSmallScreen(getContext(), null) || View.MeasureSpec.getSize(i7) >= this.mMeasureRect.width()) && !COUIResponsiveUtils.isSmallScreen(getContext(), this.mMeasureRect.width()) && this.mMaxWidth == 0);
        super.onMeasure(i7, i10);
        if (getMeasuredWidth() > this.mPanelMaxWidthPx) {
            setPercentIndentEnabled(false);
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.mPanelMaxWidthPx, 1073741824), i10);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i7, int i10, int i11, int i12) {
        super.onSizeChanged(i7, i10, i11, i12);
        enforceChangeScreenWidth();
        if (getClipToOutline()) {
            return;
        }
        this.mRectF.set(0.0f, 0.0f, i7, i10);
        updatePath();
        if (this.mIsSupportSmoothRoundCorner) {
            if (!(this.mBitmap != null && i7 == i11 && i10 == i12) && pa.d.l() < 37) {
                this.mBitmap = createClipSmoothRoundBitmap();
            }
        }
    }

    public void restoreDefaultMaxSize() {
        if (this.mMaxWidth == 0) {
            return;
        }
        this.mMaxWidth = 0;
        this.mMaxHeight = this.mMaxHeightOfAttr;
        requestLayout();
    }

    @Override // android.view.View
    public void setAlpha(float f2) {
        super.setAlpha(f2);
        if (!this.mUseBackgroundBlur || getBackground() == null) {
            return;
        }
        getBackground().setAlpha((int) (f2 * 255.0f));
    }

    public void setHasAnchor(boolean z10) {
        if (this.mHasAnchor != z10) {
            this.mHasAnchor = z10;
            updateClipToOutline(z10);
        }
    }

    public void setIsHandlePanel(boolean z10) {
        this.mIsHandlePanel = z10;
    }

    public void setMaxHeight(int i7) {
        if (this.mMaxHeight != i7) {
            this.mMaxHeight = i7;
            requestLayout();
        }
    }

    public void setMaxSize(int i7, int i10) {
        if (i10 == this.mMaxHeight && i7 == this.mMaxWidth) {
            return;
        }
        this.mMaxWidth = i7;
        this.mMaxHeight = i10;
        requestLayout();
    }

    public void setOutlineBottomOffset(int i7) {
        this.mBottomDiff = i7;
    }

    @Override // android.view.View
    public void setOutlineProvider(ViewOutlineProvider viewOutlineProvider) {
    }

    public void setPreferWidth(int i7) {
        this.mPreferWidth = i7;
        a0.c.y(new StringBuilder("setPreferWidth =："), this.mPreferWidth, TAG);
    }

    public void setUseBackgroundBlur(boolean z10) {
        this.mUseBackgroundBlur = z10;
    }

    public void setUseNormalSmoothCorner(boolean z10) {
        if (this.mUseNormalSmoothCorner != z10) {
            this.mUseNormalSmoothCorner = z10;
            initRadiusAndWeight();
        }
    }

    public void updateClipToOutline(boolean z10) {
        w4.a.c(TAG, "updateClipToOutline setOutlineProvider=" + z10);
        if (z10) {
            super.setOutlineProvider(this.mOutlineProvider);
            setClipToOutline(true);
        } else {
            super.setOutlineProvider(null);
            setClipToOutline(false);
        }
    }

    public void updateLayoutWhileConfigChange(Configuration configuration) {
        this.mRatio = COUIPanelMultiWindowUtils.isSmallScreen(getContext(), configuration) ? 1.0f : 2.0f;
    }

    public COUIPanelPercentFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUIPanelPercentFrameLayout(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.mPath = new Path();
        this.mRectF = new RectF();
        Paint paint = new Paint(1);
        this.mClipPaint = paint;
        this.mRatio = 1.0f;
        this.mHasAnchor = false;
        this.mPreferWidth = -1;
        this.mIsSupportSmoothRoundCorner = false;
        this.mBitmap = null;
        this.mOplusOutLineRect = new Rect();
        this.mOutlineProvider = new ViewOutlineProvider() { // from class: com.coui.appcompat.panel.COUIPanelPercentFrameLayout.1
            @Override // android.view.ViewOutlineProvider
            public void getOutline(View view, Outline outline) {
                COUIPanelPercentFrameLayout.this.enforceChangeScreenWidth();
                int iUpdateBottomCornerRadius = COUIPanelPercentFrameLayout.this.updateBottomCornerRadius();
                int height = COUIPanelPercentFrameLayout.this.mBottomDiff + view.getHeight();
                if (!COUIPanelPercentFrameLayout.this.mIsSupportSmoothRoundCorner) {
                    outline.setRoundRect(0, 0, view.getWidth(), height + iUpdateBottomCornerRadius, COUIPanelPercentFrameLayout.this.mRadius);
                    return;
                }
                if (i.b() == 0) {
                    new OplusOutline(outline).setSmoothRoundRect(0, 0, view.getWidth(), height + iUpdateBottomCornerRadius, COUIPanelPercentFrameLayout.this.mRadius, COUIPanelPercentFrameLayout.this.mWeight);
                    return;
                }
                if (i.b() == 1) {
                    OplusOutlineAdapter oplusOutlineAdapter = new OplusOutlineAdapter(outline, i.b());
                    COUIPanelPercentFrameLayout.this.mOplusOutLineRect.left = 0;
                    COUIPanelPercentFrameLayout.this.mOplusOutLineRect.top = 0;
                    COUIPanelPercentFrameLayout.this.mOplusOutLineRect.right = view.getWidth();
                    COUIPanelPercentFrameLayout.this.mOplusOutLineRect.bottom = height + iUpdateBottomCornerRadius;
                    if (pa.d.l() > 37) {
                        oplusOutlineAdapter.setSmoothRoundRect(COUIPanelPercentFrameLayout.this.mOplusOutLineRect, COUIPanelPercentFrameLayout.this.mRadius, COUIPanelPercentFrameLayout.this.mWeight);
                    } else {
                        oplusOutlineAdapter.setSmoothRoundRect(COUIPanelPercentFrameLayout.this.mOplusOutLineRect, COUIPanelPercentFrameLayout.this.mRadius);
                    }
                }
            }
        };
        initAttr(attributeSet);
        this.mMeasureRect = new Rect();
        if (pa.d.l() < 37) {
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        }
    }
}
