package com.coui.appcompat.lockview;

import a0.c;
import a0.e;
import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import androidx.core.view.t0;
import com.heytap.backup.sdk.common.utils.ModuleType;
import com.support.lockview.R$attr;
import com.support.lockview.R$dimen;
import com.support.lockview.R$drawable;
import com.support.lockview.R$string;
import com.support.lockview.R$style;
import com.support.lockview.R$styleable;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class COUILockPatternView extends View {
    public static final long ALPHA_DELAY = 166;
    public static final long ALPHA_DURATION = 167;
    public static final long ALPHA_OFFSET = 16;
    private static final int ASPECT_LOCK_HEIGHT = 2;
    private static final int ASPECT_LOCK_WIDTH = 1;
    private static final int ASPECT_SQUARE = 0;
    public static final boolean DEBUG_A11Y = false;
    private static final float DRAG_THRESHHOLD = 0.0f;
    private static final int FEEDBACK_MIN_SIZE = 1;
    private static final float MAX_ALPHA = 255.0f;
    private static final int MILLIS_PER_CIRCLE_ANIMATING = 700;
    private static final boolean PROFILE_DRAWING = false;
    private static final String TAG = "COUILockPatternView";
    public static final long TRANSLATE_Y_DURATION = 500;
    public static final long TRANSLATE_Y_OFFSET = 16;
    public static final int VIRTUAL_BASE_VIEW_ID = 1;
    private AccessibilityManager mAccessibilityManagerService;
    private Interpolator mAlphaInterpolator;
    private long mAnimatingPeriodStart;
    private final CellState[][] mCellStates;
    private Context mContext;
    private final Path mCurrentPath;
    private int mDefaultHeight;
    private int mDefaultWidth;
    private boolean mDrawingProfilingStarted;
    private boolean mEnableHapticFeedback;
    private int mErrorColor;
    private PatternExploreByTouchHelper mExploreByTouchHelper;
    private final Interpolator mFastOutSlowInInterpolator;
    private float mHitFactor;
    private float mInProgressX;
    private float mInProgressY;
    private boolean mInStealthMode;
    private Drawable mInnerDrawable;
    private boolean mInputEnabled;
    private final Rect mInvalidate;
    private boolean mIsLinearMotorVersion;
    private boolean mIsSetPassword;
    private int mMaxTranslateY;
    private OnPatternListener mOnPatternListener;
    private float mOuterCircleMaxAlpha;
    private Drawable mOuterDrawable;
    private final Paint mPaint;
    private float mPathAlpha;
    private final Paint mPathPaint;
    private final int mPathWidth;
    private final ArrayList<Cell> mPattern;
    private DisplayMode mPatternDisplayMode;
    private final boolean[][] mPatternDrawLookup;
    private boolean mPatternInProgress;
    private int mRegularColor;
    private float mSquareHeight;
    private float mSquareWidth;
    private int mStyle;
    private int mSuccessColor;
    private final Rect mTmpInvalidateRect;
    private Interpolator mTranslateYInterpolator;
    private AnimatorListenerAdapter mWongAnimatorListener;
    private ValueAnimator mWrongAnimator;

    public static final class Cell {
        private static final Cell[][] sCells = createCells();
        private final int column;
        private final int row;

        private Cell(int i9, int i10) {
            checkRange(i9, i10);
            this.row = i9;
            this.column = i10;
        }

        private static void checkRange(int i9, int i10) {
            if (i9 < 0 || i9 > 2) {
                throw new IllegalArgumentException("row must be in range 0-2");
            }
            if (i10 < 0 || i10 > 2) {
                throw new IllegalArgumentException("column must be in range 0-2");
            }
        }

        private static Cell[][] createCells() {
            Cell[][] cellArr = (Cell[][]) Array.newInstance((Class<?>) Cell.class, 3, 3);
            for (int i9 = 0; i9 < 3; i9++) {
                for (int i10 = 0; i10 < 3; i10++) {
                    cellArr[i9][i10] = new Cell(i9, i10);
                }
            }
            return cellArr;
        }

        public static Cell of(int i9, int i10) {
            checkRange(i9, i10);
            return sCells[i9][i10];
        }

        public int getColumn() {
            return this.column;
        }

        public int getRow() {
            return this.row;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("(row=");
            sb2.append(this.row);
            sb2.append(",clmn=");
            return dc.a.h(sb2, this.column, ")");
        }
    }

    public static class CellState {
        float alpha;
        OnCellDrawListener cellDrawListener;
        int col;
        float innerCircleAlpha;
        float innerCircleScale;
        public ValueAnimator lineAnimator;
        public float lineEndX = Float.MIN_VALUE;
        public float lineEndY = Float.MIN_VALUE;
        boolean needDrawCircle;
        float outerCircleAlpha;
        float outerCircleScale;
        float radius;
        int row;
        float translationX;
        float translationY;

        public void setCellDrawListener(OnCellDrawListener onCellDrawListener) {
            this.cellDrawListener = onCellDrawListener;
        }

        public void setCellNumberAlpha(float f3) {
            this.alpha = f3;
            this.cellDrawListener.drawCell();
        }

        public void setCellNumberTranslateX(int i9) {
            this.translationX = i9;
            this.cellDrawListener.drawCell();
        }

        public void setCellNumberTranslateY(int i9) {
            this.translationY = i9;
            this.cellDrawListener.drawCell();
        }
    }

    public enum DisplayMode {
        Correct,
        Animate,
        Wrong,
        FingerprintMatch,
        FingerprintNoMatch
    }

    public interface OnCellDrawListener {
        void drawCell();
    }

    public interface OnPatternListener {
        void onPatternCellAdded(List<Cell> list);

        void onPatternCleared();

        void onPatternDetected(List<Cell> list);

        void onPatternStart();
    }

    public final class PatternExploreByTouchHelper extends androidx.customview.widget.b {
        private final SparseArray<VirtualViewContainer> mItems;
        private Rect mTempRect;

        public class VirtualViewContainer {
            CharSequence description;

            public VirtualViewContainer(CharSequence charSequence) {
                this.description = charSequence;
            }
        }

        public PatternExploreByTouchHelper(View view) {
            super(view);
            this.mTempRect = new Rect();
            this.mItems = new SparseArray<>();
            for (int i9 = 1; i9 < 10; i9++) {
                this.mItems.put(i9, new VirtualViewContainer(getTextForVirtualView(i9)));
            }
        }

        private Rect getBoundsForVirtualView(int i9) {
            int i10 = i9 - 1;
            Rect rect = this.mTempRect;
            int i11 = i10 / 3;
            float centerXForColumn = COUILockPatternView.this.getCenterXForColumn(i10 % 3);
            float centerYForRow = COUILockPatternView.this.getCenterYForRow(i11);
            float f3 = COUILockPatternView.this.mHitFactor * COUILockPatternView.this.mSquareHeight * 0.5f;
            float f10 = COUILockPatternView.this.mHitFactor * COUILockPatternView.this.mSquareWidth * 0.5f;
            rect.left = (int) (centerXForColumn - f10);
            rect.right = (int) (centerXForColumn + f10);
            rect.top = (int) (centerYForRow - f3);
            rect.bottom = (int) (centerYForRow + f3);
            return rect;
        }

        private CharSequence getTextForVirtualView(int i9) {
            return COUILockPatternView.this.getResources().getString(R$string.lockscreen_access_pattern_cell_added_verbose, String.valueOf(i9));
        }

        private int getVirtualViewIdForHit(float f3, float f10) {
            int columnHit;
            int rowHit = COUILockPatternView.this.getRowHit(f10);
            if (rowHit < 0 || (columnHit = COUILockPatternView.this.getColumnHit(f3)) < 0) {
                return Integer.MIN_VALUE;
            }
            boolean z10 = COUILockPatternView.this.mPatternDrawLookup[rowHit][columnHit];
            int i9 = (rowHit * 3) + columnHit + 1;
            if (z10) {
                return i9;
            }
            return Integer.MIN_VALUE;
        }

        private boolean isClickable(int i9) {
            if (i9 == Integer.MIN_VALUE || i9 == Integer.MAX_VALUE) {
                return false;
            }
            int i10 = i9 - 1;
            return !COUILockPatternView.this.mPatternDrawLookup[i10 / 3][i10 % 3];
        }

        @Override // androidx.customview.widget.b
        public int getVirtualViewAt(float f3, float f10) {
            return getVirtualViewIdForHit(f3, f10);
        }

        @Override // androidx.customview.widget.b
        public void getVisibleVirtualViews(List<Integer> list) {
            if (COUILockPatternView.this.mPatternInProgress) {
                for (int i9 = 1; i9 < 10; i9++) {
                    list.add(Integer.valueOf(i9));
                }
            }
        }

        public boolean onItemClicked(int i9) {
            invalidateVirtualView(i9);
            sendEventForVirtualView(i9, 1);
            return true;
        }

        @Override // androidx.customview.widget.b
        public boolean onPerformActionForVirtualView(int i9, int i10, Bundle bundle) {
            if (i10 != 16) {
                return false;
            }
            return onItemClicked(i9);
        }

        @Override // androidx.core.view.c
        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onPopulateAccessibilityEvent(view, accessibilityEvent);
            if (COUILockPatternView.this.mPatternInProgress) {
                return;
            }
            accessibilityEvent.setContentDescription(COUILockPatternView.this.getContext().getText(R$string.lockscreen_access_pattern_area));
        }

        @Override // androidx.customview.widget.b
        public void onPopulateEventForVirtualView(int i9, AccessibilityEvent accessibilityEvent) {
            VirtualViewContainer virtualViewContainer = this.mItems.get(i9);
            if (virtualViewContainer != null) {
                accessibilityEvent.getText().add(virtualViewContainer.description);
            }
        }

        @Override // androidx.customview.widget.b
        public void onPopulateNodeForVirtualView(int i9, e eVar) {
            eVar.l(getTextForVirtualView(i9));
            eVar.j(getTextForVirtualView(i9));
            if (COUILockPatternView.this.mPatternInProgress) {
                AccessibilityNodeInfo accessibilityNodeInfo = eVar.f32a;
                accessibilityNodeInfo.setFocusable(true);
                if (isClickable(i9)) {
                    eVar.b(c.f20g);
                    accessibilityNodeInfo.setClickable(isClickable(i9));
                }
            }
            eVar.g(getBoundsForVirtualView(i9));
        }
    }

    public COUILockPatternView(Context context) {
        this(context, null);
    }

    private void addCellToPattern(Cell cell) {
        this.mPatternDrawLookup[cell.getRow()][cell.getColumn()] = true;
        this.mPattern.add(cell);
        if (!this.mInStealthMode) {
            startCellActivatedAnimation(cell);
        }
        notifyCellAdded();
    }

    private float calculateLastSegmentAlpha(float f3, float f10, float f11, float f12) {
        float f13 = f3 - f11;
        float f14 = f10 - f12;
        return Math.min(1.0f, Math.max(DRAG_THRESHHOLD, ((((float) Math.sqrt((f14 * f14) + (f13 * f13))) / this.mSquareWidth) - 0.3f) * 4.0f));
    }

    private void cancelLineAnimations() {
        for (int i9 = 0; i9 < 3; i9++) {
            for (int i10 = 0; i10 < 3; i10++) {
                CellState cellState = this.mCellStates[i9][i10];
                ValueAnimator valueAnimator = cellState.lineAnimator;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    cellState.lineEndX = Float.MIN_VALUE;
                    cellState.lineEndY = Float.MIN_VALUE;
                }
            }
        }
    }

    private Cell checkForNewHit(float f3, float f10) {
        int columnHit;
        int rowHit = getRowHit(f10);
        if (rowHit >= 0 && (columnHit = getColumnHit(f3)) >= 0 && !this.mPatternDrawLookup[rowHit][columnHit]) {
            return Cell.of(rowHit, columnHit);
        }
        return null;
    }

    private void clearPatternDrawLookup() {
        for (int i9 = 0; i9 < 3; i9++) {
            for (int i10 = 0; i10 < 3; i10++) {
                this.mPatternDrawLookup[i9][i10] = false;
            }
        }
    }

    private Cell detectAndAddHit(float f3, float f10) {
        Cell cellCheckForNewHit = checkForNewHit(f3, f10);
        Cell cellOf = null;
        if (cellCheckForNewHit == null) {
            return null;
        }
        ArrayList<Cell> arrayList = this.mPattern;
        if (!arrayList.isEmpty()) {
            Cell cell = arrayList.get(arrayList.size() - 1);
            int i9 = cellCheckForNewHit.row - cell.row;
            int i10 = cellCheckForNewHit.column - cell.column;
            int i11 = cell.row;
            int i12 = cell.column;
            if (Math.abs(i9) == 2 && Math.abs(i10) != 1) {
                i11 = cell.row + (i9 > 0 ? 1 : -1);
            }
            if (Math.abs(i10) == 2 && Math.abs(i9) != 1) {
                i12 = cell.column + (i10 <= 0 ? -1 : 1);
            }
            cellOf = Cell.of(i11, i12);
        }
        if (cellOf != null && !this.mPatternDrawLookup[cellOf.row][cellOf.column]) {
            addCellToPattern(cellOf);
        }
        addCellToPattern(cellCheckForNewHit);
        if (this.mEnableHapticFeedback) {
            performHitFeedback();
        }
        return cellCheckForNewHit;
    }

    private void drawCircle(Canvas canvas, float f3, float f10, float f11, boolean z10, float f12) {
        this.mPaint.setColor(this.mRegularColor);
        this.mPaint.setAlpha((int) (f12 * 255.0f));
        canvas.drawCircle(f3, f10, f11, this.mPaint);
    }

    private void drawCircleDrawable(Canvas canvas, float f3, float f10, float f11, float f12, float f13, float f14) {
        canvas.save();
        int intrinsicWidth = this.mInnerDrawable.getIntrinsicWidth();
        float f15 = intrinsicWidth / 2;
        int i9 = (int) (f3 - f15);
        int i10 = (int) (f10 - f15);
        canvas.scale(f11, f11, f3, f10);
        this.mInnerDrawable.setTint(getCurrentColor(true));
        this.mInnerDrawable.setBounds(i9, i10, i9 + intrinsicWidth, intrinsicWidth + i10);
        this.mInnerDrawable.setAlpha((int) (f12 * 255.0f));
        this.mInnerDrawable.draw(canvas);
        canvas.restore();
        canvas.save();
        int intrinsicWidth2 = this.mOuterDrawable.getIntrinsicWidth();
        float f16 = intrinsicWidth2 / 2;
        int i11 = (int) (f3 - f16);
        int i12 = (int) (f10 - f16);
        canvas.scale(f13, f13, f3, f10);
        this.mOuterDrawable.setTint(getCurrentColor(true));
        this.mOuterDrawable.setBounds(i11, i12, i11 + intrinsicWidth2, intrinsicWidth2 + i12);
        this.mOuterDrawable.setAlpha((int) (f14 * 255.0f));
        this.mOuterDrawable.draw(canvas);
        canvas.restore();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getCenterXForColumn(int i9) {
        float paddingLeft = getPaddingLeft();
        float f3 = this.mSquareWidth;
        return (f3 / 2.0f) + (i9 * f3) + paddingLeft;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getCenterYForRow(int i9) {
        float paddingTop = getPaddingTop();
        float f3 = this.mSquareHeight;
        return (f3 / 2.0f) + (i9 * f3) + paddingTop;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getColumnHit(float f3) {
        float f10 = this.mSquareWidth;
        float f11 = this.mHitFactor * f10;
        float paddingLeft = ((f10 - f11) / 2.0f) + getPaddingLeft();
        for (int i9 = 0; i9 < 3; i9++) {
            float f12 = (i9 * f10) + paddingLeft;
            if (f3 >= f12 && f3 <= f12 + f11) {
                return i9;
            }
        }
        return -1;
    }

    private int getCurrentColor(boolean z10) {
        DisplayMode displayMode = this.mPatternDisplayMode;
        if (displayMode == DisplayMode.Wrong || displayMode == DisplayMode.FingerprintNoMatch) {
            return this.mErrorColor;
        }
        if (displayMode == DisplayMode.Correct || displayMode == DisplayMode.Animate || displayMode == DisplayMode.FingerprintMatch) {
            return this.mSuccessColor;
        }
        if (!z10 || this.mInStealthMode || this.mPatternInProgress) {
            return this.mRegularColor;
        }
        throw new IllegalStateException("unknown display mode " + this.mPatternDisplayMode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getRowHit(float f3) {
        float f10 = this.mSquareHeight;
        float f11 = this.mHitFactor * f10;
        float paddingTop = ((f10 - f11) / 2.0f) + getPaddingTop();
        for (int i9 = 0; i9 < 3; i9++) {
            float f12 = (i9 * f10) + paddingTop;
            if (f3 >= f12 && f3 <= f12 + f11) {
                return i9;
            }
        }
        return -1;
    }

    private void handleActionDown(MotionEvent motionEvent) {
        this.mPathAlpha = 1.0f;
        resetPattern();
        float x = motionEvent.getX();
        float y6 = motionEvent.getY();
        Cell cellDetectAndAddHit = detectAndAddHit(x, y6);
        if (cellDetectAndAddHit != null) {
            setPatternInProgress(true);
            this.mPatternDisplayMode = DisplayMode.Correct;
            notifyPatternStarted();
        } else if (this.mPatternInProgress) {
            setPatternInProgress(false);
            notifyPatternCleared();
        }
        if (cellDetectAndAddHit != null) {
            float centerXForColumn = getCenterXForColumn(cellDetectAndAddHit.column);
            float centerYForRow = getCenterYForRow(cellDetectAndAddHit.row);
            float f3 = this.mSquareWidth / 2.0f;
            float f10 = this.mSquareHeight / 2.0f;
            invalidate((int) (centerXForColumn - f3), (int) (centerYForRow - f10), (int) (centerXForColumn + f3), (int) (centerYForRow + f10));
        }
        this.mInProgressX = x;
        this.mInProgressY = y6;
    }

    private void handleActionMove(MotionEvent motionEvent) {
        float f3 = this.mPathWidth;
        int historySize = motionEvent.getHistorySize();
        this.mTmpInvalidateRect.setEmpty();
        int i9 = 0;
        boolean z10 = false;
        while (i9 < historySize + 1) {
            float historicalX = i9 < historySize ? motionEvent.getHistoricalX(i9) : motionEvent.getX();
            float historicalY = i9 < historySize ? motionEvent.getHistoricalY(i9) : motionEvent.getY();
            Cell cellDetectAndAddHit = detectAndAddHit(historicalX, historicalY);
            int size = this.mPattern.size();
            if (cellDetectAndAddHit != null && size == 1) {
                setPatternInProgress(true);
                notifyPatternStarted();
            }
            float fAbs = Math.abs(historicalX - this.mInProgressX);
            float fAbs2 = Math.abs(historicalY - this.mInProgressY);
            if (fAbs > DRAG_THRESHHOLD || fAbs2 > DRAG_THRESHHOLD) {
                z10 = true;
            }
            if (this.mPatternInProgress && size > 0) {
                Cell cell = this.mPattern.get(size - 1);
                float centerXForColumn = getCenterXForColumn(cell.column);
                float centerYForRow = getCenterYForRow(cell.row);
                float fMin = Math.min(centerXForColumn, historicalX) - f3;
                float fMax = Math.max(centerXForColumn, historicalX) + f3;
                float fMin2 = Math.min(centerYForRow, historicalY) - f3;
                float fMax2 = Math.max(centerYForRow, historicalY) + f3;
                if (cellDetectAndAddHit != null) {
                    float f10 = this.mSquareWidth * 0.5f;
                    float f11 = this.mSquareHeight * 0.5f;
                    float centerXForColumn2 = getCenterXForColumn(cellDetectAndAddHit.column);
                    float centerYForRow2 = getCenterYForRow(cellDetectAndAddHit.row);
                    fMin = Math.min(centerXForColumn2 - f10, fMin);
                    fMax = Math.max(centerXForColumn2 + f10, fMax);
                    fMin2 = Math.min(centerYForRow2 - f11, fMin2);
                    fMax2 = Math.max(centerYForRow2 + f11, fMax2);
                }
                this.mTmpInvalidateRect.union(Math.round(fMin), Math.round(fMin2), Math.round(fMax), Math.round(fMax2));
            }
            i9++;
        }
        this.mInProgressX = motionEvent.getX();
        this.mInProgressY = motionEvent.getY();
        if (z10) {
            this.mInvalidate.union(this.mTmpInvalidateRect);
            invalidate(this.mInvalidate);
            this.mInvalidate.set(this.mTmpInvalidateRect);
        }
    }

    private void handleActionUp() {
        if (this.mPattern.isEmpty()) {
            return;
        }
        setPatternInProgress(false);
        cancelLineAnimations();
        notifyPatternDetected();
        invalidate();
    }

    private void initCellAnim(CellState cellState, List<Animator> list, int i9) {
        cellState.setCellNumberAlpha(DRAG_THRESHHOLD);
        cellState.setCellNumberTranslateY(this.mMaxTranslateY);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(cellState, "cellNumberAlpha", DRAG_THRESHHOLD, Color.alpha(this.mRegularColor) / 255.0f);
        long j2 = ((long) i9) * 16;
        objectAnimatorOfFloat.setStartDelay(166 + j2);
        objectAnimatorOfFloat.setDuration(167L);
        objectAnimatorOfFloat.setInterpolator(this.mAlphaInterpolator);
        list.add(objectAnimatorOfFloat);
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(cellState, "cellNumberTranslateY", this.mMaxTranslateY, 0);
        objectAnimatorOfInt.setStartDelay(j2);
        objectAnimatorOfInt.setDuration(500L);
        objectAnimatorOfInt.setInterpolator(this.mTranslateYInterpolator);
        list.add(objectAnimatorOfInt);
    }

    private void notifyCellAdded() {
        OnPatternListener onPatternListener = this.mOnPatternListener;
        if (onPatternListener != null) {
            onPatternListener.onPatternCellAdded(this.mPattern);
        }
        this.mExploreByTouchHelper.invalidateRoot();
    }

    private void notifyPatternCleared() {
        sendAccessEvent(R$string.lockscreen_access_pattern_cleared);
        OnPatternListener onPatternListener = this.mOnPatternListener;
        if (onPatternListener != null) {
            onPatternListener.onPatternCleared();
        }
    }

    private void notifyPatternDetected() {
        sendAccessEvent(R$string.lockscreen_access_pattern_detected);
        OnPatternListener onPatternListener = this.mOnPatternListener;
        if (onPatternListener != null) {
            onPatternListener.onPatternDetected(this.mPattern);
        }
    }

    private void notifyPatternStarted() {
        sendAccessEvent(R$string.lockscreen_access_pattern_start);
        OnPatternListener onPatternListener = this.mOnPatternListener;
        if (onPatternListener != null) {
            onPatternListener.onPatternStart();
        }
    }

    private void performHitFeedback() {
        if (this.mIsLinearMotorVersion) {
            performHapticFeedback(302);
        } else {
            performHapticFeedback(1);
        }
    }

    private void performWrongModeFeedback() {
        if (this.mEnableHapticFeedback) {
            if (this.mIsLinearMotorVersion) {
                performHapticFeedback(ModuleType.TYPE_BROWSER, 3);
            } else {
                performHapticFeedback(300, 3);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resetPattern() {
        this.mPattern.clear();
        clearPatternDrawLookup();
        this.mPatternDisplayMode = DisplayMode.Correct;
        invalidate();
    }

    private int resolveMeasured(int i9, int i10) {
        int size = View.MeasureSpec.getSize(i9);
        int mode = View.MeasureSpec.getMode(i9);
        if (mode != Integer.MIN_VALUE) {
            return mode != 0 ? size : i10;
        }
        return Math.max(size, i10);
    }

    private void sendAccessEvent(int i9) {
        announceForAccessibility(this.mContext.getString(i9));
    }

    private void setPatternInProgress(boolean z10) {
        this.mPatternInProgress = z10;
        this.mExploreByTouchHelper.invalidateRoot();
    }

    private void startCellActivatedAnimation(Cell cell) {
        CellState cellState = this.mCellStates[cell.row][cell.column];
        startOuterAnimation(cellState);
        startInnerAnimation(cellState);
        startLineEndAnimation(cellState, this.mInProgressX, this.mInProgressY, getCenterXForColumn(cell.column), getCenterYForRow(cell.row));
    }

    private void startFingerprintNoMatchAnimator() {
        ValueAnimator valueAnimatorOfPropertyValuesHolder = ValueAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofKeyframe("pathAlpha", Keyframe.ofFloat(DRAG_THRESHHOLD, 1.0f), Keyframe.ofFloat(0.2f, 0.35f), Keyframe.ofFloat(0.4f, 1.0f), Keyframe.ofFloat(0.6f, 0.15f), Keyframe.ofFloat(0.8f, 0.5f), Keyframe.ofFloat(1.0f, DRAG_THRESHHOLD)));
        valueAnimatorOfPropertyValuesHolder.setDuration(1000L);
        valueAnimatorOfPropertyValuesHolder.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.lockview.COUILockPatternView.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                for (int i9 = 0; i9 < 3; i9++) {
                    for (int i10 = 0; i10 < 3; i10++) {
                        CellState cellState = COUILockPatternView.this.mCellStates[i9][i10];
                        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        cellState.innerCircleAlpha = fFloatValue;
                        cellState.needDrawCircle = fFloatValue <= 0.1f;
                    }
                }
                COUILockPatternView.this.invalidate();
            }
        });
        valueAnimatorOfPropertyValuesHolder.start();
    }

    private void startInnerAnimation(final CellState cellState) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(DRAG_THRESHHOLD, 1.0f);
        valueAnimatorOfFloat.setInterpolator(new com.coui.appcompat.animation.b(0));
        valueAnimatorOfFloat.setDuration(230L);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.lockview.COUILockPatternView.9
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                cellState.innerCircleAlpha = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            }
        });
        valueAnimatorOfFloat.start();
    }

    private void startLineEndAnimation(final CellState cellState, final float f3, final float f10, final float f11, final float f12) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(DRAG_THRESHHOLD, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.lockview.COUILockPatternView.5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                CellState cellState2 = cellState;
                float f13 = 1.0f - fFloatValue;
                cellState2.lineEndX = (f11 * fFloatValue) + (f3 * f13);
                cellState2.lineEndY = (fFloatValue * f12) + (f13 * f10);
                COUILockPatternView.this.invalidate();
            }
        });
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.coui.appcompat.lockview.COUILockPatternView.6
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                cellState.lineAnimator = null;
            }
        });
        valueAnimatorOfFloat.setInterpolator(this.mFastOutSlowInInterpolator);
        valueAnimatorOfFloat.setDuration(100L);
        valueAnimatorOfFloat.start();
        cellState.lineAnimator = valueAnimatorOfFloat;
    }

    private void startOuterAnimation(final CellState cellState) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(460L);
        animatorSet.setInterpolator(new com.coui.appcompat.animation.b(1));
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 7.0f);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.lockview.COUILockPatternView.7
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                cellState.outerCircleScale = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                COUILockPatternView.this.invalidate();
            }
        });
        ValueAnimator valueAnimatorOfPropertyValuesHolder = ValueAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofKeyframe("alpha", Keyframe.ofFloat(DRAG_THRESHHOLD, DRAG_THRESHHOLD), Keyframe.ofFloat(0.5f, this.mOuterCircleMaxAlpha), Keyframe.ofFloat(1.0f, DRAG_THRESHHOLD)));
        valueAnimatorOfPropertyValuesHolder.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.lockview.COUILockPatternView.8
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                cellState.outerCircleAlpha = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                COUILockPatternView.this.invalidate();
            }
        });
        animatorSet.play(valueAnimatorOfFloat).with(valueAnimatorOfPropertyValuesHolder);
        animatorSet.start();
    }

    private void startWrongAnimator() {
        ValueAnimator valueAnimatorOfPropertyValuesHolder = ValueAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofKeyframe("pathAlpha", Keyframe.ofFloat(DRAG_THRESHHOLD, 1.0f), Keyframe.ofFloat(0.2f, 0.35f), Keyframe.ofFloat(0.4f, 1.0f), Keyframe.ofFloat(0.6f, 0.15f), Keyframe.ofFloat(0.8f, 0.5f), Keyframe.ofFloat(1.0f, DRAG_THRESHHOLD)));
        this.mWrongAnimator = valueAnimatorOfPropertyValuesHolder;
        valueAnimatorOfPropertyValuesHolder.setDuration(1000L);
        this.mWrongAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.lockview.COUILockPatternView.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                COUILockPatternView.this.mPathAlpha = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                for (Cell cell : COUILockPatternView.this.mPattern) {
                    CellState cellState = COUILockPatternView.this.mCellStates[cell.row][cell.column];
                    cellState.innerCircleAlpha = COUILockPatternView.this.mPathAlpha;
                    cellState.needDrawCircle = COUILockPatternView.this.mPathAlpha <= 0.1f;
                }
                COUILockPatternView.this.invalidate();
            }
        });
        this.mWrongAnimator.start();
    }

    @Deprecated
    public void clearPattern(boolean z10) {
    }

    public void disableInput() {
        this.mInputEnabled = false;
    }

    @Override // android.view.View
    public boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return this.mExploreByTouchHelper.dispatchHoverEvent(motionEvent) | super.dispatchHoverEvent(motionEvent);
    }

    public void enableInput() {
        this.mInputEnabled = true;
    }

    public CellState[][] getCellStates() {
        return this.mCellStates;
    }

    public AnimatorSet getEnterAnim() {
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        for (int i9 = 0; i9 < 3; i9++) {
            for (int i10 = 0; i10 < 3; i10++) {
                initCellAnim(this.mCellStates[i9][i10], arrayList, (i9 * 3) + i10);
            }
        }
        animatorSet.playTogether(arrayList);
        return animatorSet;
    }

    @Deprecated
    public Animator getFailAnimator() {
        return ValueAnimator.ofFloat(DRAG_THRESHHOLD, 1.0f);
    }

    @Deprecated
    public Animator getSuccessAnimator() {
        return ValueAnimator.ofInt(255, 0);
    }

    public boolean isInStealthMode() {
        return this.mInStealthMode;
    }

    public boolean isSetLockPassword() {
        return this.mIsSetPassword;
    }

    public boolean isTactileFeedbackEnabled() {
        return this.mEnableHapticFeedback;
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.mWrongAnimator;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
            this.mWrongAnimator.removeAllListeners();
            this.mWrongAnimator = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00f1  */
    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        COUILockPatternView cOUILockPatternView = this;
        ArrayList<Cell> arrayList = cOUILockPatternView.mPattern;
        int size = arrayList.size();
        boolean[][] zArr = cOUILockPatternView.mPatternDrawLookup;
        if (cOUILockPatternView.mPatternDisplayMode == DisplayMode.Animate) {
            int iElapsedRealtime = ((int) (SystemClock.elapsedRealtime() - cOUILockPatternView.mAnimatingPeriodStart)) % ((size + 1) * MILLIS_PER_CIRCLE_ANIMATING);
            int i9 = iElapsedRealtime / MILLIS_PER_CIRCLE_ANIMATING;
            clearPatternDrawLookup();
            for (int i10 = 0; i10 < i9; i10++) {
                Cell cell = arrayList.get(i10);
                zArr[cell.getRow()][cell.getColumn()] = true;
            }
            if (i9 > 0 && i9 < size) {
                float f3 = (iElapsedRealtime % MILLIS_PER_CIRCLE_ANIMATING) / 700.0f;
                Cell cell2 = arrayList.get(i9 - 1);
                float centerXForColumn = cOUILockPatternView.getCenterXForColumn(cell2.column);
                float centerYForRow = cOUILockPatternView.getCenterYForRow(cell2.row);
                Cell cell3 = arrayList.get(i9);
                float centerXForColumn2 = (cOUILockPatternView.getCenterXForColumn(cell3.column) - centerXForColumn) * f3;
                float centerYForRow2 = (cOUILockPatternView.getCenterYForRow(cell3.row) - centerYForRow) * f3;
                cOUILockPatternView.mInProgressX = centerXForColumn + centerXForColumn2;
                cOUILockPatternView.mInProgressY = centerYForRow + centerYForRow2;
            }
            invalidate();
        }
        Path path = cOUILockPatternView.mCurrentPath;
        path.rewind();
        if (!cOUILockPatternView.mInStealthMode) {
            cOUILockPatternView.mPathPaint.setColor(cOUILockPatternView.getCurrentColor(true));
            cOUILockPatternView.mPathPaint.setAlpha((int) (cOUILockPatternView.mPathAlpha * 255.0f));
            float centerXForColumn3 = DRAG_THRESHHOLD;
            float centerYForRow3 = 0.0f;
            int i11 = 0;
            boolean z10 = false;
            while (i11 < size) {
                Cell cell4 = arrayList.get(i11);
                if (!zArr[cell4.row][cell4.column]) {
                    break;
                }
                centerXForColumn3 = cOUILockPatternView.getCenterXForColumn(cell4.column);
                centerYForRow3 = cOUILockPatternView.getCenterYForRow(cell4.row);
                if (i11 == 0) {
                    path.rewind();
                    path.moveTo(centerXForColumn3, centerYForRow3);
                }
                if (i11 != 0) {
                    CellState cellState = cOUILockPatternView.mCellStates[cell4.row][cell4.column];
                    float f10 = cellState.lineEndX;
                    if (f10 != Float.MIN_VALUE) {
                        float f11 = cellState.lineEndY;
                        if (f11 != Float.MIN_VALUE) {
                            path.lineTo(f10, f11);
                        } else {
                            path.lineTo(centerXForColumn3, centerYForRow3);
                        }
                    } else {
                        path.lineTo(centerXForColumn3, centerYForRow3);
                    }
                }
                i11++;
                z10 = true;
            }
            if ((cOUILockPatternView.mPatternInProgress || cOUILockPatternView.mPatternDisplayMode == DisplayMode.Animate) && z10) {
                path.moveTo(centerXForColumn3, centerYForRow3);
                path.lineTo(cOUILockPatternView.mInProgressX, cOUILockPatternView.mInProgressY);
            }
            canvas.drawPath(path, cOUILockPatternView.mPathPaint);
        }
        int i12 = 0;
        while (true) {
            int i13 = 3;
            if (i12 >= 3) {
                return;
            }
            float centerYForRow4 = cOUILockPatternView.getCenterYForRow(i12);
            int i14 = 0;
            while (i14 < i13) {
                CellState cellState2 = cOUILockPatternView.mCellStates[i12][i14];
                float centerXForColumn4 = cOUILockPatternView.getCenterXForColumn(i14);
                float f12 = cellState2.translationY;
                float f13 = cellState2.translationX;
                boolean z11 = zArr[i12][i14];
                if (z11 || cOUILockPatternView.mPatternDisplayMode == DisplayMode.FingerprintNoMatch) {
                    drawCircleDrawable(canvas, ((int) centerXForColumn4) + f13, ((int) centerYForRow4) + f12, cellState2.innerCircleScale, cellState2.innerCircleAlpha, cellState2.outerCircleScale, cellState2.outerCircleAlpha);
                }
                if (cellState2.needDrawCircle) {
                    drawCircle(canvas, ((int) centerXForColumn4) + f13, ((int) centerYForRow4) + f12, cellState2.radius, z11, cellState2.alpha);
                }
                i14++;
                i13 = 3;
                cOUILockPatternView = this;
            }
            i12++;
            cOUILockPatternView = this;
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        if (this.mAccessibilityManagerService.isTouchExplorationEnabled()) {
            int action = motionEvent.getAction();
            if (action == 7) {
                motionEvent.setAction(2);
            } else if (action == 9) {
                motionEvent.setAction(0);
            } else if (action == 10) {
                motionEvent.setAction(1);
            }
            onTouchEvent(motionEvent);
            motionEvent.setAction(action);
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public void onMeasure(int i9, int i10) {
        int mode = View.MeasureSpec.getMode(i9);
        int size = View.MeasureSpec.getSize(i9);
        int mode2 = View.MeasureSpec.getMode(i10);
        int size2 = View.MeasureSpec.getSize(i10);
        if (mode == Integer.MIN_VALUE) {
            size = this.mDefaultWidth;
        }
        if (mode2 == Integer.MIN_VALUE) {
            size2 = this.mDefaultHeight;
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setPattern(DisplayMode.Correct, COUILockPatternUtils.stringToPattern(savedState.getSerializedPattern()));
        this.mPatternDisplayMode = DisplayMode.values()[savedState.getDisplayMode()];
        this.mInputEnabled = savedState.isInputEnabled();
        this.mInStealthMode = savedState.isInStealthMode();
        this.mEnableHapticFeedback = savedState.isTactileFeedbackEnabled();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        return new SavedState(super.onSaveInstanceState(), COUILockPatternUtils.patternToString(this.mPattern), this.mPatternDisplayMode.ordinal(), this.mInputEnabled, this.mInStealthMode, this.mEnableHapticFeedback);
    }

    @Override // android.view.View
    public void onSizeChanged(int i9, int i10, int i11, int i12) {
        this.mSquareWidth = ((i9 - getPaddingLeft()) - getPaddingRight()) / 3.0f;
        this.mSquareHeight = ((i10 - getPaddingTop()) - getPaddingBottom()) / 3.0f;
        this.mExploreByTouchHelper.invalidateRoot();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.mInputEnabled || !isEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            ValueAnimator valueAnimator = this.mWrongAnimator;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.mWrongAnimator.end();
            }
            handleActionDown(motionEvent);
            return true;
        }
        if (action == 1) {
            handleActionUp();
            return true;
        }
        if (action == 2) {
            handleActionMove(motionEvent);
            return true;
        }
        if (action != 3) {
            return false;
        }
        if (this.mPatternInProgress) {
            setPatternInProgress(false);
            resetPattern();
            notifyPatternCleared();
        }
        return true;
    }

    public void refresh() {
        String resourceTypeName = getResources().getResourceTypeName(this.mStyle);
        TypedArray typedArrayObtainStyledAttributes = null;
        if ("attr".equals(resourceTypeName)) {
            typedArrayObtainStyledAttributes = this.mContext.obtainStyledAttributes(null, R$styleable.COUILockPatternView, this.mStyle, 0);
        } else if ("style".equals(resourceTypeName)) {
            typedArrayObtainStyledAttributes = this.mContext.obtainStyledAttributes(null, R$styleable.COUILockPatternView, 0, this.mStyle);
        }
        if (typedArrayObtainStyledAttributes != null) {
            this.mRegularColor = typedArrayObtainStyledAttributes.getColor(R$styleable.COUILockPatternView_couiRegularColor, 0);
            this.mErrorColor = typedArrayObtainStyledAttributes.getColor(R$styleable.COUILockPatternView_couiErrorColor, 0);
            this.mSuccessColor = typedArrayObtainStyledAttributes.getColor(R$styleable.COUILockPatternView_couiSuccessColor, 0);
            this.mPathPaint.setColor(typedArrayObtainStyledAttributes.getColor(R$styleable.COUILockPatternView_couiPathColor, this.mRegularColor));
            this.mOuterCircleMaxAlpha = typedArrayObtainStyledAttributes.getFloat(R$styleable.COUILockPatternView_couiOuterCircleMaxAlpha, DRAG_THRESHHOLD);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public void setDisplayMode(DisplayMode displayMode) {
        setDisplayMode(displayMode, true);
    }

    public void setErrorColor(int i9) {
        this.mErrorColor = i9;
    }

    public void setInStealthMode(boolean z10) {
        this.mInStealthMode = z10;
    }

    public void setLockPassword(boolean z10) {
        this.mIsSetPassword = z10;
    }

    public void setOnPatternListener(OnPatternListener onPatternListener) {
        this.mOnPatternListener = onPatternListener;
    }

    public void setOuterCircleMaxAlpha(int i9) {
        this.mOuterCircleMaxAlpha = i9;
    }

    public void setPathColor(int i9) {
        this.mPathPaint.setColor(i9);
    }

    public void setPattern(DisplayMode displayMode, List<Cell> list) {
        this.mPattern.clear();
        this.mPattern.addAll(list);
        clearPatternDrawLookup();
        for (Cell cell : list) {
            this.mPatternDrawLookup[cell.getRow()][cell.getColumn()] = true;
        }
        setDisplayMode(displayMode);
    }

    public void setRegularColor(int i9) {
        this.mRegularColor = i9;
    }

    public void setSuccessColor(int i9) {
        this.mSuccessColor = i9;
    }

    @Deprecated
    public void setSuccessFinger() {
    }

    public void setTactileFeedbackEnabled(boolean z10) {
        this.mEnableHapticFeedback = z10;
    }

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: com.coui.appcompat.lockview.COUILockPatternView.SavedState.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState[] newArray(int i9) {
                return new SavedState[i9];
            }
        };
        private final int mDisplayMode;
        private final boolean mInStealthMode;
        private final boolean mInputEnabled;
        private final String mSerializedPattern;
        private final boolean mTactileFeedbackEnabled;

        public int getDisplayMode() {
            return this.mDisplayMode;
        }

        public String getSerializedPattern() {
            return this.mSerializedPattern;
        }

        public boolean isInStealthMode() {
            return this.mInStealthMode;
        }

        public boolean isInputEnabled() {
            return this.mInputEnabled;
        }

        public boolean isTactileFeedbackEnabled() {
            return this.mTactileFeedbackEnabled;
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i9) {
            super.writeToParcel(parcel, i9);
            parcel.writeString(this.mSerializedPattern);
            parcel.writeInt(this.mDisplayMode);
            parcel.writeValue(Boolean.valueOf(this.mInputEnabled));
            parcel.writeValue(Boolean.valueOf(this.mInStealthMode));
            parcel.writeValue(Boolean.valueOf(this.mTactileFeedbackEnabled));
        }

        private SavedState(Parcelable parcelable, String str, int i9, boolean z10, boolean z11, boolean z12) {
            super(parcelable);
            this.mSerializedPattern = str;
            this.mDisplayMode = i9;
            this.mInputEnabled = z10;
            this.mInStealthMode = z11;
            this.mTactileFeedbackEnabled = z12;
        }

        private SavedState(Parcel parcel) {
            super(parcel);
            this.mSerializedPattern = parcel.readString();
            this.mDisplayMode = parcel.readInt();
            this.mInputEnabled = ((Boolean) parcel.readValue(null)).booleanValue();
            this.mInStealthMode = ((Boolean) parcel.readValue(null)).booleanValue();
            this.mTactileFeedbackEnabled = ((Boolean) parcel.readValue(null)).booleanValue();
        }
    }

    public COUILockPatternView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mPathAlpha = 1.0f;
        this.mDrawingProfilingStarted = false;
        Paint paint = new Paint();
        this.mPaint = paint;
        Paint paint2 = new Paint();
        this.mPathPaint = paint2;
        this.mPattern = new ArrayList<>(9);
        this.mPatternDrawLookup = (boolean[][]) Array.newInstance((Class<?>) Boolean.TYPE, 3, 3);
        this.mInProgressX = -1.0f;
        this.mInProgressY = -1.0f;
        this.mPatternDisplayMode = DisplayMode.Correct;
        this.mInputEnabled = true;
        this.mInStealthMode = false;
        this.mEnableHapticFeedback = true;
        this.mPatternInProgress = false;
        this.mHitFactor = 0.6f;
        this.mCurrentPath = new Path();
        this.mInvalidate = new Rect();
        this.mTmpInvalidateRect = new Rect();
        this.mIsSetPassword = false;
        this.mAlphaInterpolator = new com.coui.appcompat.animation.b(0);
        this.mTranslateYInterpolator = new com.coui.appcompat.animation.b(1);
        this.mWongAnimatorListener = new AnimatorListenerAdapter() { // from class: com.coui.appcompat.lockview.COUILockPatternView.4
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                COUILockPatternView.this.resetPattern();
                if (COUILockPatternView.this.mWrongAnimator != null) {
                    COUILockPatternView.this.mWrongAnimator.removeAllListeners();
                }
            }
        };
        if (attributeSet == null || attributeSet.getStyleAttribute() == 0) {
            this.mStyle = R$attr.couiLockPatternViewStyle;
        } else {
            this.mStyle = attributeSet.getStyleAttribute();
        }
        this.mContext = context;
        setForceDarkAllowed(false);
        this.mContext = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUILockPatternView, R$attr.couiLockPatternViewStyle, a8.e.E(context) ? R$style.Widget_COUI_COUILockPatternView_Dark : R$style.Widget_COUI_COUILockPatternView);
        setClickable(true);
        paint2.setAntiAlias(true);
        paint2.setDither(true);
        this.mRegularColor = typedArrayObtainStyledAttributes.getColor(R$styleable.COUILockPatternView_couiRegularColor, 0);
        this.mErrorColor = typedArrayObtainStyledAttributes.getColor(R$styleable.COUILockPatternView_couiErrorColor, 0);
        this.mSuccessColor = typedArrayObtainStyledAttributes.getColor(R$styleable.COUILockPatternView_couiSuccessColor, 0);
        paint2.setColor(typedArrayObtainStyledAttributes.getColor(R$styleable.COUILockPatternView_couiPathColor, this.mRegularColor));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeJoin(Paint.Join.ROUND);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.lock_pattern_dot_line_width);
        this.mPathWidth = dimensionPixelSize;
        paint2.setStrokeWidth(dimensionPixelSize);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R$dimen.lock_pattern_dot_size);
        paint.setAntiAlias(true);
        paint.setDither(true);
        this.mMaxTranslateY = getResources().getDimensionPixelSize(R$dimen.color_lock_pattern_view_max_translate_y);
        this.mCellStates = (CellState[][]) Array.newInstance((Class<?>) CellState.class, 3, 3);
        for (int i9 = 0; i9 < 3; i9++) {
            for (int i10 = 0; i10 < 3; i10++) {
                this.mCellStates[i9][i10] = new CellState();
                CellState cellState = this.mCellStates[i9][i10];
                cellState.radius = dimensionPixelSize2 / 2;
                cellState.row = i9;
                cellState.col = i10;
                cellState.alpha = Color.alpha(this.mRegularColor) / 255.0f;
                CellState cellState2 = this.mCellStates[i9][i10];
                cellState2.innerCircleAlpha = DRAG_THRESHHOLD;
                cellState2.innerCircleScale = 1.0f;
                cellState2.outerCircleAlpha = DRAG_THRESHHOLD;
                cellState2.outerCircleScale = 1.0f;
                cellState2.needDrawCircle = true;
                cellState2.setCellDrawListener(new OnCellDrawListener() { // from class: com.coui.appcompat.lockview.COUILockPatternView.1
                    @Override // com.coui.appcompat.lockview.COUILockPatternView.OnCellDrawListener
                    public void drawCell() {
                        COUILockPatternView.this.invalidate();
                    }
                });
            }
        }
        this.mInnerDrawable = getResources().getDrawable(R$drawable.coui_lock_pattern_inner_circle);
        this.mOuterDrawable = getResources().getDrawable(R$drawable.coui_lock_pattern_outer_circle);
        this.mDefaultWidth = getResources().getDimensionPixelSize(R$dimen.coui_lock_pattern_view_width);
        this.mDefaultHeight = getResources().getDimensionPixelSize(R$dimen.coui_lock_pattern_view_height);
        this.mOuterCircleMaxAlpha = typedArrayObtainStyledAttributes.getFloat(R$styleable.COUILockPatternView_couiOuterCircleMaxAlpha, DRAG_THRESHHOLD);
        this.mFastOutSlowInInterpolator = AnimationUtils.loadInterpolator(context, R.interpolator.fast_out_slow_in);
        PatternExploreByTouchHelper patternExploreByTouchHelper = new PatternExploreByTouchHelper(this);
        this.mExploreByTouchHelper = patternExploreByTouchHelper;
        t0.j(this, patternExploreByTouchHelper);
        this.mAccessibilityManagerService = (AccessibilityManager) this.mContext.getSystemService("accessibility");
        typedArrayObtainStyledAttributes.recycle();
        this.mIsLinearMotorVersion = d3.a.a();
    }

    public void clearPattern() {
        ValueAnimator valueAnimator = this.mWrongAnimator;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            resetPattern();
        } else {
            this.mWrongAnimator.addListener(this.mWongAnimatorListener);
        }
    }

    public void setDisplayMode(DisplayMode displayMode, boolean z10) {
        this.mPatternDisplayMode = displayMode;
        if (displayMode == DisplayMode.Animate) {
            if (this.mPattern.size() == 0) {
                throw new IllegalStateException("you must have a pattern to animate if you want to set the display mode to animate");
            }
            this.mAnimatingPeriodStart = SystemClock.elapsedRealtime();
            Cell cell = this.mPattern.get(0);
            this.mInProgressX = getCenterXForColumn(cell.getColumn());
            this.mInProgressY = getCenterYForRow(cell.getRow());
            clearPatternDrawLookup();
        }
        if (displayMode == DisplayMode.Wrong) {
            if (z10 && this.mPattern.size() > 1) {
                performWrongModeFeedback();
            }
            startWrongAnimator();
        }
        if (displayMode == DisplayMode.FingerprintNoMatch) {
            startFingerprintNoMatchAnimator();
        }
        invalidate();
    }
}
