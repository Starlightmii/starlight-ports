package com.coui.appcompat.panel;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.Choreographer;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.animation.PathInterpolator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.customview.view.AbsSavedState;
import com.bumptech.glide.manager.n;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.oplus.flexiblewindow.FlexibleWindowManager;
import com.support.panel.R$id;
import g9.e;
import g9.f;
import g9.g;
import i0.f0;
import i0.g0;
import i0.i1;
import i0.o0;
import j0.j;
import j0.r;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import org.apache.commons.compress.archivers.tar.TarArchiveEntry;
import w6.m;
import y3.h;
import y3.i;

/* JADX INFO: loaded from: classes.dex */
public class COUIBottomSheetBehavior<V extends View> extends BottomSheetBehavior<V> implements g9.a, g9.b {
    private static final int BOTTOM_DISPLAY_VIEW_HEIGHT_LONG_TO_SHORT = 1;
    private static final int BOTTOM_DISPLAY_VIEW_HEIGHT_SHORT_TO_LONG = 2;
    private static final int CENTER_DISPLAY_VIEW_HEIGHT_LONG_TO_SHORT = 3;
    private static final int CENTER_DISPLAY_VIEW_HEIGHT_SHORT_TO_LONG = 4;
    private static final int CORNER_ANIMATION_DURATION = 500;
    private static boolean DEBUG = false;
    private static final int DEFAULT_DISPLAY = 0;
    private static final float DEFAULT_PHYSICS_DAMPING_RATIO = 0.6f;
    private static final float DEFAULT_PHYSICS_FREQUENCY = 16.0f;
    private static final float DEFAULT_TRANSLATE_HIDING_ANIMATOR_DURATION = 333.0f;
    private static final int DEF_STYLE_RES;
    private static final int DRAG_TO_HIDDEN_SPEED_THRESHOLD = 5000;
    private static final float HIDE_FRICTION = 0.1f;
    private static final float HIDE_THRESHOLD = 0.5f;
    public static final int PEEK_HEIGHT_AUTO = -1;
    private static final float PHYSICS_UNSET = Float.MIN_VALUE;
    private static final String PROPERTY_OFFSET_TOP_AND_BOTTOM = "offsetTopAndBottom";
    private static final int PULL_UP_DY_THRESHOLD = -100;
    private static final float PULL_UP_FRICTION = 0.5f;
    private static final int PULL_UP_SPEED_THRESHOLD = 10000;
    public static final int SAVE_ALL = -1;
    public static final int SAVE_FIT_TO_CONTENTS = 2;
    public static final int SAVE_HIDEABLE = 4;
    public static final int SAVE_NONE = 0;
    public static final int SAVE_PEEK_HEIGHT = 1;
    public static final int SAVE_SKIP_COLLAPSED = 8;
    private static final int SDK_SUB_VERSION_FOR_FLEXIBLE = 12;
    private static final int SDK_VERSION_FOR_FLEXIBLE = 34;
    private static final float SETTLE_ANIM_SPRING_BOUNCE = 0.0f;
    private static final float SETTLE_ANIM_SPRING_RESPONSE = 0.4f;
    private static final int SHAKE_HAND_MOVING_BASE_DOWN_VELOCITY = 100;
    private static final int SHAKE_HAND_MOVING_BASE_UP_VELOCITY = -100;
    private static final int SHAKE_HAND_MOVING_DIRECTION_DEFAULT = 0;
    private static final int SHAKE_HAND_MOVING_DIRECTION_DOWN = 2;
    private static final int SHAKE_HAND_MOVING_DIRECTION_UP = 1;
    private static final float SHAKE_HAND_MOVING_FACTOR = 0.4f;
    private static final int SIGNIFICANT_VEL_THRESHOLD = 500;
    public static final int STATE_COLLAPSED = 4;
    public static final int STATE_DRAGGING = 1;
    public static final int STATE_EXPANDED = 3;
    public static final int STATE_HALF_EXPANDED = 6;
    public static final int STATE_HIDDEN = 5;
    public static final int STATE_SETTLING = 2;
    private static final String TAG = "BottomSheetBehavior";
    private static final int VERTICAL_SLIDING_PARAMETER_THRESHOLD = 2;
    int activePointerId;
    private float alphaRadio;
    private final ArrayList<COUIBottomSheetCallback> callbacks;
    int collapsedOffset;
    private final COUIViewDragHelper.Callback dragCallback;
    private boolean draggable;
    float elevation;
    int expandedOffset;
    private boolean fitToContents;
    int fitToContentsOffset;
    private boolean gestureInsetBottomIgnored;
    int halfExpandedOffset;
    float halfExpandedRatio;
    boolean hideable;
    private boolean ignoreEvents;
    private Map<View, Integer> importantForAccessibilityMap;
    private int initialX;
    private int initialY;
    private ValueAnimator interpolatorAnimator;
    private boolean isShapeExpanded;
    private int lastNestedScrollDy;
    private Rect mBarRect;
    COUIPanelDragListener mCOUIPanelDragListener;
    private boolean mCanHideKeyboard;
    private Context mContext;
    private int mCurTop;
    private int mCurrentHeightChangeAnimToken;
    private int mDialogMaxHeight;
    private e mDragBehavior;
    private View mDragChild;
    private float mDragCurrentValue;
    private float mDragDampingRatio;
    private float mDragFrequency;
    private f mDragValueHolder;
    private boolean mGlobalDrag;
    boolean mHalfExpandOffsetUseParentRootViewHeight;
    private boolean mIsHandlePanel;
    private boolean mIsIgnoreExpandedOffsetChange;
    private boolean mIsInTinyScreen;
    private boolean mIsNestedScrollingCheckEnabled;
    private int mLastMeasureHeight;
    private int mLastOffsetInFling;
    private int mLastOrientation;
    private boolean mLayoutAtMaxHeight;
    private int mLayoutBottom;
    private Rect mLayoutRect;
    private OnNestedScrollingChild mOnNestedScrollingChild;
    private h mPanelHeightChangeAnim;
    private OnPanelHeightChangeAnimListener mPanelHeightChangeAnimListener;
    private i mPanelHeightSpringForce;
    private int mPanelPaddingBottom;
    private Rect mParentRect;
    private g mPhysicalAnimator;
    private boolean mPhysicsEnable;
    int mPressDownState;
    private COUIPanelPullUpListener mPullUpListener;
    private PullUpToDismissPanelListener mPullUpToDismissPanelListener;
    private int mRunningHeightChangeAnimToken;
    private int mSettleTargetState;
    private int mShakeHandMovingDirection;
    private boolean mStartHeightChangeAnim;
    private int mStartTopValue;
    private int mTargetState;
    private int mViewHeightType;
    private int mWantTop;
    private float mYVelocity;
    private w6.h materialShapeDrawable;
    private float maximumVelocity;
    private boolean nestedScrolled;
    WeakReference<View> nestedScrollingChildRef;
    int parentHeight;
    int parentMarginTop;
    int parentRootViewHeight;
    int parentWidth;
    private int peekHeight;
    private boolean peekHeightAuto;
    private int peekHeightMin;
    private int saveFlags;
    private m shapeAppearanceModelDefault;
    private boolean shapeThemingEnabled;
    private boolean skipCollapsed;
    int state;
    boolean touchingScrollingChild;
    private boolean updateImportantForAccessibilityOnSiblings;
    private VelocityTracker velocityTracker;
    COUIViewDragHelper viewDragHelper;
    WeakReference<V> viewRef;

    public static abstract class COUIBottomSheetCallback {
        public abstract void onSlide(View view, float f2);

        public abstract void onStateChanged(View view, int i7);
    }

    public interface OnNestedScrollingChild {
        View getNestedScrollingChild();
    }

    public interface OnPanelHeightChangeAnimListener {
        default void onAnimationEnd(y3.g gVar, boolean z10, float f2) {
        }

        default void onAnimationStart() {
        }

        default void onAnimationUpdate(y3.g gVar, float f2, float f10) {
        }
    }

    public interface PullUpToDismissPanelListener {
        void onPullUpDismiss();
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface SaveFlags {
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: com.coui.appcompat.panel.COUIBottomSheetBehavior.SavedState.1
            @Override // android.os.Parcelable.Creator
            public SavedState[] newArray(int i7) {
                return new SavedState[i7];
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.ClassLoaderCreator
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, (ClassLoader) null);
            }
        };
        boolean fitToContents;
        boolean hideable;
        int peekHeight;
        boolean skipCollapsed;
        final int state;

        public SavedState(Parcel parcel) {
            this(parcel, (ClassLoader) null);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i7) {
            super.writeToParcel(parcel, i7);
            parcel.writeInt(this.state);
            parcel.writeInt(this.peekHeight);
            parcel.writeInt(this.fitToContents ? 1 : 0);
            parcel.writeInt(this.hideable ? 1 : 0);
            parcel.writeInt(this.skipCollapsed ? 1 : 0);
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.state = parcel.readInt();
            this.peekHeight = parcel.readInt();
            this.fitToContents = parcel.readInt() == 1;
            this.hideable = parcel.readInt() == 1;
            this.skipCollapsed = parcel.readInt() == 1;
        }

        public SavedState(Parcelable parcelable, COUIBottomSheetBehavior<?> cOUIBottomSheetBehavior) {
            super(parcelable);
            this.state = cOUIBottomSheetBehavior.state;
            this.peekHeight = ((COUIBottomSheetBehavior) cOUIBottomSheetBehavior).peekHeight;
            this.fitToContents = ((COUIBottomSheetBehavior) cOUIBottomSheetBehavior).fitToContents;
            this.hideable = cOUIBottomSheetBehavior.hideable;
            this.skipCollapsed = ((COUIBottomSheetBehavior) cOUIBottomSheetBehavior).skipCollapsed;
        }

        @Deprecated
        public SavedState(Parcelable parcelable, int i7) {
            super(parcelable);
            this.state = i7;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface State {
    }

    static {
        DEBUG = w4.a.f10032b || Log.isLoggable(TAG, 3);
        DEF_STYLE_RES = R$style.Widget_Design_BottomSheet_Modal;
    }

    public COUIBottomSheetBehavior(Context context, AttributeSet attributeSet) {
        int i7;
        int resourceId;
        ColorStateList colorStateListQ;
        super(context, attributeSet);
        this.saveFlags = 0;
        this.fitToContents = true;
        this.updateImportantForAccessibilityOnSiblings = false;
        this.halfExpandedRatio = 0.5f;
        this.elevation = -1.0f;
        this.draggable = true;
        this.state = 4;
        this.mPressDownState = 4;
        this.mYVelocity = SETTLE_ANIM_SPRING_BOUNCE;
        this.mLayoutAtMaxHeight = true;
        this.mLastOrientation = -1;
        this.mShakeHandMovingDirection = 0;
        this.mViewHeightType = 0;
        this.mParentRect = new Rect();
        this.mLayoutRect = new Rect();
        this.mHalfExpandOffsetUseParentRootViewHeight = true;
        this.callbacks = new ArrayList<>();
        this.mLastOffsetInFling = 0;
        this.alphaRadio = SETTLE_ANIM_SPRING_BOUNCE;
        this.mDragFrequency = DEFAULT_PHYSICS_FREQUENCY;
        this.mDragDampingRatio = DEFAULT_PHYSICS_DAMPING_RATIO;
        this.mPhysicsEnable = false;
        this.mDragChild = null;
        this.mIsInTinyScreen = false;
        this.mIsHandlePanel = false;
        this.mBarRect = new Rect();
        this.mGlobalDrag = true;
        this.mIsNestedScrollingCheckEnabled = false;
        this.mCurrentHeightChangeAnimToken = 0;
        this.mRunningHeightChangeAnimToken = -1;
        this.mTargetState = 0;
        this.dragCallback = new COUIViewDragHelper.Callback() { // from class: com.coui.appcompat.panel.COUIBottomSheetBehavior.7
            private boolean releasedLow(View view) {
                int top = view.getTop();
                COUIBottomSheetBehavior cOUIBottomSheetBehavior = COUIBottomSheetBehavior.this;
                return top > (cOUIBottomSheetBehavior.getExpandedOffset() + cOUIBottomSheetBehavior.parentHeight) / 2;
            }

            @Override // com.coui.appcompat.panel.COUIViewDragHelper.Callback
            public int clampViewPositionHorizontal(View view, int i10, int i11) {
                return view.getLeft();
            }

            @Override // com.coui.appcompat.panel.COUIViewDragHelper.Callback
            public int clampViewPositionVertical(View view, int i10, int i11) {
                if (COUIBottomSheetBehavior.this.mPullUpListener != null) {
                    COUIBottomSheetBehavior.this.mPullUpListener.onDraggingPanel();
                }
                COUIBottomSheetBehavior cOUIBottomSheetBehavior = COUIBottomSheetBehavior.this;
                int iOnDragging = 0;
                if (cOUIBottomSheetBehavior.state == 1) {
                    if (cOUIBottomSheetBehavior.isPanelHeightChangeAnimRunning()) {
                        COUIBottomSheetBehavior.this.mPanelHeightChangeAnim.c();
                    }
                    if (view.getTop() <= COUIBottomSheetBehavior.this.getExpandedOffset()) {
                        if (COUIBottomSheetBehavior.this.mPhysicsEnable && COUIBottomSheetBehavior.this.mDragBehavior.f6092n) {
                            COUIBottomSheetBehavior.this.mDragBehavior.e();
                            COUIBottomSheetBehavior.this.mDragChild = null;
                        }
                        if (COUIBottomSheetBehavior.this.mPullUpListener != null && COUIBottomSheetBehavior.this.getExpandedOffset() > 0) {
                            COUIBottomSheetBehavior.this.mIsIgnoreExpandedOffsetChange = true;
                            if (i11 < 0) {
                                i11 = Math.max(i11, (view.getMeasuredHeight() - COUIBottomSheetBehavior.this.mPanelPaddingBottom) - COUIBottomSheetBehavior.this.mDialogMaxHeight);
                            }
                            if (i11 != 0) {
                                iOnDragging = COUIBottomSheetBehavior.this.mPullUpListener.onDragging(i11, COUIBottomSheetBehavior.this.getExpandedOffset());
                            }
                        }
                    } else {
                        int top = view.getTop();
                        if (COUIBottomSheetBehavior.this.mPhysicsEnable) {
                            COUIBottomSheetBehavior.this.dragToNewTop(view, top + i11);
                        } else if (COUIBottomSheetBehavior.this.getYVelocity() > 10000.0f) {
                            i10 = ((int) ((i11 * 0.5f) + 0.5f)) + top;
                        }
                    }
                }
                COUIBottomSheetBehavior.this.calculatePanelOutsideAlpha(view);
                int expandedOffset = COUIBottomSheetBehavior.this.getExpandedOffset() - iOnDragging;
                COUIBottomSheetBehavior cOUIBottomSheetBehavior2 = COUIBottomSheetBehavior.this;
                return t2.d.f(i10, expandedOffset, cOUIBottomSheetBehavior2.hideable ? cOUIBottomSheetBehavior2.parentHeight : cOUIBottomSheetBehavior2.collapsedOffset);
            }

            @Override // com.coui.appcompat.panel.COUIViewDragHelper.Callback
            public int getViewVerticalDragRange(View view) {
                COUIBottomSheetBehavior cOUIBottomSheetBehavior = COUIBottomSheetBehavior.this;
                return cOUIBottomSheetBehavior.hideable ? cOUIBottomSheetBehavior.parentHeight : cOUIBottomSheetBehavior.collapsedOffset;
            }

            @Override // com.coui.appcompat.panel.COUIViewDragHelper.Callback
            public void onViewDragStateChanged(int i10) {
                if (i10 == 1 && COUIBottomSheetBehavior.this.draggable) {
                    COUIBottomSheetBehavior.this.setStateInternal(1);
                }
            }

            @Override // com.coui.appcompat.panel.COUIViewDragHelper.Callback
            public void onViewPositionChanged(View view, int i10, int i11, int i12, int i13) {
                COUIBottomSheetBehavior.this.dispatchOnSlide(i11);
            }

            @Override // com.coui.appcompat.panel.COUIViewDragHelper.Callback
            public void onViewReleased(View view, float f2, float f10) {
                int i10;
                if (COUIBottomSheetBehavior.this.mPhysicsEnable && COUIBottomSheetBehavior.this.mDragBehavior.f6092n) {
                    COUIBottomSheetBehavior.this.mDragBehavior.e();
                    COUIBottomSheetBehavior.this.mDragChild = null;
                }
                boolean z10 = false;
                COUIBottomSheetBehavior.this.mIsIgnoreExpandedOffsetChange = false;
                if (COUIBottomSheetBehavior.this.mPullUpListener != null) {
                    COUIBottomSheetBehavior.this.mPullUpListener.onReleasedDrag();
                    float ratio = view instanceof COUIPanelPercentFrameLayout ? ((COUIPanelPercentFrameLayout) view).getRatio() : 1.0f;
                    COUIBottomSheetBehavior cOUIBottomSheetBehavior = COUIBottomSheetBehavior.this;
                    if (((int) (((cOUIBottomSheetBehavior.parentHeight - cOUIBottomSheetBehavior.getMarginBottom(view)) / ratio) - ((view.getHeight() - COUIBottomSheetBehavior.this.mPanelPaddingBottom) / ratio))) <= COUIBottomSheetBehavior.this.getExpandedOffset() && view.getTop() < COUIBottomSheetBehavior.this.getExpandedOffset()) {
                        COUIBottomSheetBehavior.this.mPullUpListener.onReleased(COUIBottomSheetBehavior.this.getExpandedOffset());
                        return;
                    }
                }
                int i11 = 6;
                if (f10 < COUIBottomSheetBehavior.SETTLE_ANIM_SPRING_BOUNCE) {
                    if (COUIBottomSheetBehavior.this.fitToContents) {
                        i10 = COUIBottomSheetBehavior.this.fitToContentsOffset;
                    } else {
                        int top = view.getTop();
                        COUIBottomSheetBehavior cOUIBottomSheetBehavior2 = COUIBottomSheetBehavior.this;
                        int i12 = cOUIBottomSheetBehavior2.halfExpandedOffset;
                        if (top > i12) {
                            i10 = i12;
                        } else {
                            i10 = cOUIBottomSheetBehavior2.expandedOffset;
                        }
                    }
                    i11 = 3;
                } else {
                    COUIBottomSheetBehavior cOUIBottomSheetBehavior3 = COUIBottomSheetBehavior.this;
                    if (cOUIBottomSheetBehavior3.hideable && cOUIBottomSheetBehavior3.shouldHide(view, f10)) {
                        COUIPanelDragListener cOUIPanelDragListener = COUIBottomSheetBehavior.this.mCOUIPanelDragListener;
                        if (cOUIPanelDragListener != null && cOUIPanelDragListener.onDragWhileEditing()) {
                            COUIBottomSheetBehavior cOUIBottomSheetBehavior4 = COUIBottomSheetBehavior.this;
                            int i13 = cOUIBottomSheetBehavior4.fitToContentsOffset;
                            cOUIBottomSheetBehavior4.mCanHideKeyboard = false;
                            i10 = i13;
                        } else if ((Math.abs(f2) < Math.abs(f10) && f10 > 500.0f) || releasedLow(view)) {
                            COUIBottomSheetBehavior cOUIBottomSheetBehavior5 = COUIBottomSheetBehavior.this;
                            int i14 = cOUIBottomSheetBehavior5.parentRootViewHeight;
                            cOUIBottomSheetBehavior5.mCanHideKeyboard = true;
                            i10 = i14;
                            i11 = 5;
                        } else if (COUIBottomSheetBehavior.this.fitToContents) {
                            i10 = COUIBottomSheetBehavior.this.fitToContentsOffset;
                        } else if (Math.abs(view.getTop() - COUIBottomSheetBehavior.this.expandedOffset) < Math.abs(view.getTop() - COUIBottomSheetBehavior.this.halfExpandedOffset)) {
                            i10 = COUIBottomSheetBehavior.this.expandedOffset;
                        } else {
                            i10 = COUIBottomSheetBehavior.this.halfExpandedOffset;
                        }
                        i11 = 3;
                    } else if (f10 == COUIBottomSheetBehavior.SETTLE_ANIM_SPRING_BOUNCE || Math.abs(f2) > Math.abs(f10)) {
                        int top2 = view.getTop();
                        if (!COUIBottomSheetBehavior.this.fitToContents) {
                            COUIBottomSheetBehavior cOUIBottomSheetBehavior6 = COUIBottomSheetBehavior.this;
                            int i15 = cOUIBottomSheetBehavior6.halfExpandedOffset;
                            if (top2 < i15) {
                                if (top2 < Math.abs(top2 - cOUIBottomSheetBehavior6.collapsedOffset)) {
                                    i10 = COUIBottomSheetBehavior.this.expandedOffset;
                                    i11 = 3;
                                } else {
                                    i10 = COUIBottomSheetBehavior.this.halfExpandedOffset;
                                }
                            } else if (Math.abs(top2 - i15) < Math.abs(top2 - COUIBottomSheetBehavior.this.collapsedOffset)) {
                                i10 = COUIBottomSheetBehavior.this.halfExpandedOffset;
                            } else {
                                i10 = COUIBottomSheetBehavior.this.collapsedOffset;
                                i11 = 4;
                            }
                        } else if (Math.abs(top2 - COUIBottomSheetBehavior.this.fitToContentsOffset) < Math.abs(top2 - COUIBottomSheetBehavior.this.collapsedOffset)) {
                            i10 = COUIBottomSheetBehavior.this.fitToContentsOffset;
                            i11 = 3;
                        } else {
                            i10 = COUIBottomSheetBehavior.this.collapsedOffset;
                            i11 = 4;
                        }
                    } else {
                        if (COUIBottomSheetBehavior.this.fitToContents) {
                            COUIBottomSheetBehavior cOUIBottomSheetBehavior7 = COUIBottomSheetBehavior.this;
                            COUIPanelDragListener cOUIPanelDragListener2 = cOUIBottomSheetBehavior7.mCOUIPanelDragListener;
                            if (cOUIPanelDragListener2 == null) {
                                i10 = cOUIBottomSheetBehavior7.collapsedOffset;
                            } else if (cOUIPanelDragListener2.onDragWhileEditing()) {
                                i10 = COUIBottomSheetBehavior.this.fitToContentsOffset;
                                i11 = 3;
                            } else {
                                i10 = COUIBottomSheetBehavior.this.parentRootViewHeight;
                                i11 = 5;
                            }
                        } else {
                            int top3 = view.getTop();
                            COUIBottomSheetBehavior cOUIBottomSheetBehavior8 = COUIBottomSheetBehavior.this;
                            int i16 = cOUIBottomSheetBehavior8.halfExpandedOffset;
                            if (top3 > i16 && top3 < cOUIBottomSheetBehavior8.collapsedOffset) {
                                z10 = true;
                            }
                            if (cOUIBottomSheetBehavior8.mPressDownState == 6 && z10) {
                                i10 = cOUIBottomSheetBehavior8.collapsedOffset;
                            } else if (Math.abs(top3 - i16) < Math.abs(top3 - COUIBottomSheetBehavior.this.collapsedOffset)) {
                                i10 = COUIBottomSheetBehavior.this.halfExpandedOffset;
                            } else {
                                i10 = COUIBottomSheetBehavior.this.collapsedOffset;
                            }
                        }
                        i11 = 4;
                    }
                }
                COUIBottomSheetBehavior.this.startSettlingAnimation(view, i11, i10, true);
            }

            @Override // com.coui.appcompat.panel.COUIViewDragHelper.Callback
            public boolean tryCaptureView(View view, int i10) {
                COUIBottomSheetBehavior cOUIBottomSheetBehavior = COUIBottomSheetBehavior.this;
                int i11 = cOUIBottomSheetBehavior.state;
                if (i11 == 1 || cOUIBottomSheetBehavior.touchingScrollingChild) {
                    return false;
                }
                if (i11 == 3 && cOUIBottomSheetBehavior.activePointerId == i10) {
                    WeakReference<View> weakReference = cOUIBottomSheetBehavior.nestedScrollingChildRef;
                    View view2 = weakReference != null ? weakReference.get() : null;
                    if (view2 != null && view2.canScrollVertically(-1)) {
                        return false;
                    }
                }
                WeakReference<V> weakReference2 = COUIBottomSheetBehavior.this.viewRef;
                return weakReference2 != null && weakReference2.get() == view;
            }
        };
        this.mContext = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.BottomSheetBehavior_Layout);
        this.shapeThemingEnabled = typedArrayObtainStyledAttributes.hasValue(R$styleable.BottomSheetBehavior_Layout_shapeAppearance);
        int i10 = R$styleable.BottomSheetBehavior_Layout_backgroundTint;
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(i10);
        if (zHasValue) {
            createMaterialShapeDrawable(context, attributeSet, zHasValue, (!typedArrayObtainStyledAttributes.hasValue(i10) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(i10, 0)) == 0 || (colorStateListQ = x1.d.q(context, resourceId)) == null) ? typedArrayObtainStyledAttributes.getColorStateList(i10) : colorStateListQ);
        } else {
            createMaterialShapeDrawable(context, attributeSet, zHasValue);
        }
        createShapeValueAnimator();
        this.elevation = typedArrayObtainStyledAttributes.getDimension(R$styleable.BottomSheetBehavior_Layout_android_elevation, -1.0f);
        int i11 = R$styleable.BottomSheetBehavior_Layout_behavior_peekHeight;
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(i11);
        if (typedValuePeekValue == null || (i7 = typedValuePeekValue.data) != -1) {
            setPanelPeekHeight(typedArrayObtainStyledAttributes.getDimensionPixelSize(i11, -1));
        } else {
            setPanelPeekHeight(i7);
        }
        setHideable(typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_behavior_hideable, false));
        setGestureInsetBottomIgnored(typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_gestureInsetBottomIgnored, false));
        setFitToContents(typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_behavior_fitToContents, true));
        setPanelSkipCollapsed(typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_behavior_skipCollapsed, false));
        setDraggable(typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_behavior_draggable, true));
        setSaveFlags(typedArrayObtainStyledAttributes.getInt(R$styleable.BottomSheetBehavior_Layout_behavior_saveFlags, -1));
        setHalfExpandedRatio(typedArrayObtainStyledAttributes.getFloat(R$styleable.BottomSheetBehavior_Layout_behavior_halfExpandedRatio, 0.5f));
        int i12 = R$styleable.BottomSheetBehavior_Layout_behavior_expandedOffset;
        TypedValue typedValuePeekValue2 = typedArrayObtainStyledAttributes.peekValue(i12);
        if (typedValuePeekValue2 == null || typedValuePeekValue2.type != 16) {
            setExpandedOffset(typedArrayObtainStyledAttributes.getDimensionPixelOffset(i12, 0));
        } else {
            setExpandedOffset(typedValuePeekValue2.data);
        }
        typedArrayObtainStyledAttributes.recycle();
        this.maximumVelocity = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        this.mCanHideKeyboard = false;
    }

    private void addAccessibilityActionForState(V v10, j0.b bVar, final int i7) {
        o0.i(v10, bVar, new r() { // from class: com.coui.appcompat.panel.COUIBottomSheetBehavior.8
            @Override // j0.r
            public boolean perform(View view, j jVar) {
                COUIBottomSheetBehavior.this.setPanelState(i7);
                return true;
            }
        });
    }

    private void calculateCollapsedOffset() {
        int iCalculatePeekHeight = calculatePeekHeight();
        if (this.fitToContents) {
            this.collapsedOffset = Math.max(this.parentHeight - iCalculatePeekHeight, this.fitToContentsOffset);
        } else {
            this.collapsedOffset = this.parentHeight - iCalculatePeekHeight;
        }
    }

    private void calculateHalfExpandedOffset() {
        this.halfExpandedOffset = (int) ((1.0f - this.halfExpandedRatio) * this.parentHeight);
        if (DEBUG) {
            StringBuilder sb = new StringBuilder("calculateHalfExpandedOffset: halfExpandedRatio=");
            sb.append(this.halfExpandedRatio);
            sb.append(" halfExpandedOffset=");
            a0.c.y(sb, this.halfExpandedOffset, TAG);
        }
        if (this.mHalfExpandOffsetUseParentRootViewHeight && this.mIsHandlePanel && this.halfExpandedRatio == 0.5f) {
            this.halfExpandedOffset = (this.parentRootViewHeight / 2) - this.parentMarginTop;
            if (DEBUG) {
                a0.c.y(new StringBuilder("calculateHalfExpandedOffset: modified halfExpandedOffset="), this.halfExpandedOffset, TAG);
            }
        }
        if (this.mIsHandlePanel) {
            this.halfExpandedOffset = Math.max(this.halfExpandedOffset, getExpandedOffset());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void calculatePanelOutsideAlpha(View view) {
        float top = 1.0f - ((view.getTop() - getExpandedOffset()) / this.parentHeight);
        this.alphaRadio = top;
        COUIPanelPullUpListener cOUIPanelPullUpListener = this.mPullUpListener;
        if (cOUIPanelPullUpListener != null) {
            cOUIPanelPullUpListener.onOffsetChanged(top);
        }
    }

    private int calculatePeekHeight() {
        return this.peekHeightAuto ? Math.max(this.peekHeightMin, this.parentHeight - ((this.parentWidth * 9) / 16)) : this.peekHeight;
    }

    private void checkOrientationChange() {
        int i7 = this.mContext.getResources().getConfiguration().orientation;
        int i10 = this.mLastOrientation;
        if (i10 != -1 && i10 != i7 && this.mStartHeightChangeAnim) {
            this.mStartHeightChangeAnim = false;
        }
        this.mLastOrientation = i7;
    }

    private void createMaterialShapeDrawable(Context context, AttributeSet attributeSet, boolean z10) {
        createMaterialShapeDrawable(context, attributeSet, z10, null);
    }

    private void createPanelHeightChangeAnim() {
        q0.h hVar = new q0.h(SETTLE_ANIM_SPRING_BOUNCE);
        i iVar = new i();
        this.mPanelHeightSpringForce = iVar;
        iVar.a(SETTLE_ANIM_SPRING_BOUNCE);
        h hVar2 = new h(hVar);
        hVar2.f10778y = this.mPanelHeightSpringForce;
        this.mPanelHeightChangeAnim = hVar2;
        hVar2.b(new y3.f() { // from class: com.coui.appcompat.panel.COUIBottomSheetBehavior.1
            @Override // y3.f
            public void onAnimationUpdate(y3.g gVar, float f2, float f10) {
                if (COUIBottomSheetBehavior.this.mViewHeightType == 0) {
                    COUIBottomSheetBehavior.this.panelHeightVerticalMoving(f2);
                } else {
                    COUIBottomSheetBehavior.this.panelHeightAdaptive(gVar, f2, f10);
                }
            }
        });
        this.mPanelHeightChangeAnim.a(new y3.e() { // from class: com.coui.appcompat.panel.COUIBottomSheetBehavior.2
            @Override // y3.e
            public void onAnimationEnd(y3.g gVar, boolean z10, float f2, float f10) {
                if (COUIBottomSheetBehavior.this.mViewHeightType == 0) {
                    COUIBottomSheetBehavior cOUIBottomSheetBehavior = COUIBottomSheetBehavior.this;
                    cOUIBottomSheetBehavior.setStateInternal(cOUIBottomSheetBehavior.mSettleTargetState);
                    COUIBottomSheetBehavior.this.viewDragHelper.setDragState(0);
                    return;
                }
                if (COUIBottomSheetBehavior.this.mPanelHeightChangeAnimListener != null) {
                    COUIBottomSheetBehavior.this.mPanelHeightChangeAnimListener.onAnimationEnd(gVar, z10, f10);
                }
                COUIBottomSheetBehavior.this.mViewHeightType = 0;
                if (COUIBottomSheetBehavior.this.mRunningHeightChangeAnimToken == COUIBottomSheetBehavior.this.mCurrentHeightChangeAnimToken) {
                    COUIBottomSheetBehavior.this.mStartHeightChangeAnim = false;
                }
                WeakReference<V> weakReference = COUIBottomSheetBehavior.this.viewRef;
                if (weakReference == null || weakReference.get() == null) {
                    return;
                }
                COUIBottomSheetBehavior.this.setOutlineBottomOffset(0);
                COUIBottomSheetBehavior.this.viewRef.get().requestLayout();
            }
        });
    }

    private void createShapeValueAnimator() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(SETTLE_ANIM_SPRING_BOUNCE, 1.0f);
        this.interpolatorAnimator = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(500L);
        this.interpolatorAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.panel.COUIBottomSheetBehavior.4
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (COUIBottomSheetBehavior.this.materialShapeDrawable != null) {
                    COUIBottomSheetBehavior.this.materialShapeDrawable.m(fFloatValue);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dragToNewTop(View view, float f2) {
        g9.a aVar;
        e eVar = this.mDragBehavior;
        if (eVar.f6092n) {
            f9.a aVar2 = eVar.j;
            if (aVar2 != null) {
                b4.d dVar = eVar.f6084g.f6105c;
                float f10 = z7.d.d;
                float f11 = SETTLE_ANIM_SPRING_BOUNCE / f10;
                dVar.f2545b = f2 / f10;
                dVar.f2546c = f11;
                aVar2.f5779p.c(dVar);
                f9.a aVar3 = eVar.f6091m;
                if (aVar3 != null) {
                    aVar3.f5779p.c(eVar.f6084g.f6105c);
                    return;
                }
                return;
            }
            return;
        }
        this.mDragChild = view;
        int top = view.getTop();
        f fVar = this.mDragValueHolder;
        float f12 = top;
        fVar.f6093a = f12;
        fVar.f6094b = true;
        e eVar2 = this.mDragBehavior;
        e9.a aVar4 = eVar2.f6085h;
        float f13 = z7.d.d;
        float f14 = SETTLE_ANIM_SPRING_BOUNCE / f13;
        b4.d dVar2 = aVar4.d;
        dVar2.f2545b = (f12 - f12) / f13;
        dVar2.f2546c = f14;
        b4.d dVar3 = aVar4.f5614e;
        dVar3.f2545b = SETTLE_ANIM_SPRING_BOUNCE;
        dVar3.f2546c = SETTLE_ANIM_SPRING_BOUNCE;
        e9.a aVar5 = eVar2.f6089k;
        if (aVar5 != null) {
            b4.d dVar4 = aVar5.f5614e;
            dVar4.f2545b = SETTLE_ANIM_SPRING_BOUNCE;
            dVar4.f2546c = SETTLE_ANIM_SPRING_BOUNCE;
        }
        b4.d dVar5 = eVar2.f6084g.f6105c;
        float f15 = f12 / f13;
        float f16 = SETTLE_ANIM_SPRING_BOUNCE / f13;
        dVar5.f2545b = f15;
        dVar5.f2546c = f16;
        b4.d dVar6 = aVar4.f5611a;
        dVar6.f2545b = f15;
        dVar6.f2546c = f16;
        b4.d dVar7 = aVar4.f5613c;
        dVar7.f2545b = dVar5.f2545b;
        dVar7.f2546c = dVar5.f2546c;
        dVar7.a(aVar4.f5612b);
        e9.a aVar6 = eVar2.f6089k;
        if (aVar6 != null) {
            b4.d dVar8 = aVar6.f5611a;
            dVar8.f2545b = dVar5.f2545b;
            dVar8.f2546c = dVar5.f2546c;
            b4.d dVar9 = aVar6.f5613c;
            dVar9.f2545b = dVar5.f2545b;
            dVar9.f2546c = dVar5.f2546c;
            dVar9.a(aVar6.f5612b);
        }
        eVar2.f6092n = true;
        if (!eVar2.f6081c) {
            HashMap map = eVar2.f6082e;
            if (map == null) {
                g9.h hVar = eVar2.f6084g;
                b4.d dVar10 = hVar.f6108g;
                float f17 = dVar10.f2545b;
                float f18 = dVar10.f2546c;
                b4.d dVar11 = hVar.d;
                dVar11.f2545b = f17;
                dVar11.f2546c = f18;
            } else {
                for (f fVar2 : map.values()) {
                    if (fVar2 != null) {
                        g9.h hVar2 = eVar2.f6084g;
                        if (!fVar2.f6094b) {
                            fVar2.f6093a = fVar2.f6095c;
                        }
                        hVar2.d.f2545b = fVar2.f6093a;
                    }
                }
            }
            eVar2.b();
            eVar2.f6083f.getClass();
            g.b(eVar2);
            g gVar = eVar2.f6083f;
            l.c cVar = gVar.f6096a;
            if (!cVar.contains(eVar2) || !gVar.f6098c) {
                for (int i7 = 0; i7 < cVar.f6842c; i7++) {
                }
                cVar.add(eVar2);
                if (!gVar.f6098c) {
                    n nVar = gVar.f6100f;
                    if (!nVar.f2987a && ((g) nVar.d) != null) {
                        ((Choreographer) nVar.f2988b).postFrameCallback((g9.d) nVar.f2989c);
                        nVar.f2987a = true;
                    }
                    gVar.f6098c = true;
                }
                HashMap map2 = gVar.d;
                if (map2 != null && (aVar = (g9.a) map2.get(eVar2)) != null) {
                    aVar.onAnimationStart(eVar2);
                }
            }
            eVar2.f6081c = true;
        }
        f9.b bVar = eVar2.f6086i;
        if (!eVar2.f6080b) {
            f9.a aVarA = eVar2.a(bVar, eVar2.f6085h);
            eVar2.j = aVarA;
            if (aVarA != null) {
                eVar2.f6080b = true;
                aVarA.f5779p.c(eVar2.f6084g.f6105c);
                f9.a aVarA2 = eVar2.a(eVar2.f6090l, eVar2.f6089k);
                eVar2.f6091m = aVarA2;
                if (aVarA2 != null) {
                    aVarA2.f5779p.c(eVar2.f6084g.f6105c);
                    eVar2.f6089k.f5618i = true;
                }
            }
        }
        this.mDragCurrentValue = f12;
    }

    public static <V extends View> COUIBottomSheetBehavior<V> from(V v10) {
        ViewGroup.LayoutParams layoutParams = v10.getLayoutParams();
        if (!(layoutParams instanceof v.e)) {
            throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
        }
        v.b bVar = ((v.e) layoutParams).f9690a;
        if (bVar instanceof COUIBottomSheetBehavior) {
            return (COUIBottomSheetBehavior) bVar;
        }
        throw new IllegalArgumentException("The view is not associated with COUIBottomSheetBehavior");
    }

    private Rect getLayoutRect(CoordinatorLayout coordinatorLayout, View view, int i7) {
        v.e eVar = (v.e) view.getLayoutParams();
        this.mParentRect.set(coordinatorLayout.getPaddingLeft() + ((ViewGroup.MarginLayoutParams) eVar).leftMargin, coordinatorLayout.getPaddingTop() + ((ViewGroup.MarginLayoutParams) eVar).topMargin, (coordinatorLayout.getWidth() - coordinatorLayout.getPaddingRight()) - ((ViewGroup.MarginLayoutParams) eVar).rightMargin, (coordinatorLayout.getHeight() - coordinatorLayout.getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) eVar).bottomMargin);
        i1 lastWindowInsets = coordinatorLayout.getLastWindowInsets();
        if (lastWindowInsets != null) {
            WeakHashMap weakHashMap = o0.f6329a;
            if (coordinatorLayout.getFitsSystemWindows() && !view.getFitsSystemWindows()) {
                Rect rect = this.mParentRect;
                rect.left = lastWindowInsets.b() + rect.left;
                Rect rect2 = this.mParentRect;
                rect2.top = lastWindowInsets.d() + rect2.top;
                this.mParentRect.right -= lastWindowInsets.c();
                this.mParentRect.bottom -= lastWindowInsets.a();
            }
        }
        Gravity.apply(resolveGravity(eVar.f9692c), view.getMeasuredWidth(), view.getMeasuredHeight(), this.mParentRect, this.mLayoutRect, i7);
        return this.mLayoutRect;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getMarginBottom(View view) {
        if (view == null) {
            return 0;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        }
        return 0;
    }

    private int getTargetTopForState(int i7) {
        if (i7 == 3) {
            return getExpandedOffset();
        }
        if (i7 == 4) {
            return this.collapsedOffset;
        }
        if (i7 == 5) {
            return this.parentRootViewHeight;
        }
        if (i7 != 6) {
            return -1;
        }
        return this.halfExpandedOffset;
    }

    private View getVisiblePanelContentLayout(ViewGroup viewGroup) {
        if (viewGroup == null) {
            return null;
        }
        for (int i7 = 0; i7 < viewGroup.getChildCount(); i7++) {
            View childAt = viewGroup.getChildAt(i7);
            if ((childAt instanceof COUIPanelContentLayout) && childAt.getVisibility() == 0) {
                return childAt;
            }
        }
        return null;
    }

    private int getWantTop(V v10, int i7) {
        float ratio;
        boolean hasAnchor;
        if (v10 instanceof COUIPanelPercentFrameLayout) {
            COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = (COUIPanelPercentFrameLayout) v10;
            ratio = cOUIPanelPercentFrameLayout.getRatio();
            hasAnchor = cOUIPanelPercentFrameLayout.getHasAnchor();
        } else {
            ratio = 1.0f;
            hasAnchor = false;
        }
        if (!this.mIsIgnoreExpandedOffsetChange) {
            int marginBottom = getMarginBottom(v10);
            if (hasAnchor) {
                this.fitToContentsOffset = 0;
            } else {
                this.fitToContentsOffset = (int) Math.max(SETTLE_ANIM_SPRING_BOUNCE, ((this.parentHeight - marginBottom) / ratio) - ((i7 - this.mPanelPaddingBottom) / ratio));
            }
            if (this.mIsHandlePanel) {
                this.expandedOffset = this.fitToContentsOffset;
            }
        }
        return getExpandedOffset();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getYVelocity() {
        VelocityTracker velocityTracker = this.velocityTracker;
        if (velocityTracker == null) {
            return SETTLE_ANIM_SPRING_BOUNCE;
        }
        velocityTracker.computeCurrentVelocity(TarArchiveEntry.MILLIS_PER_SECOND, this.maximumVelocity);
        return this.velocityTracker.getYVelocity(this.activePointerId);
    }

    private boolean ifInTopOfMultiWindowMode() {
        Activity activityD = v5.f.d(this.mContext);
        if (activityD == null) {
            return false;
        }
        View decorView = activityD.getWindow().getDecorView();
        int[] iArr = new int[2];
        decorView.getLocationInWindow(iArr);
        int i7 = iArr[1];
        decorView.getLocationOnScreen(iArr);
        return activityD.isInMultiWindowMode() && iArr[1] == i7;
    }

    private boolean isClickedOnBar(View view, int i7, int i10) {
        View viewFindViewById;
        if (!(view instanceof COUIPanelPercentFrameLayout) || (viewFindViewById = view.findViewById(R$id.panel_drag_bar)) == null) {
            return false;
        }
        viewFindViewById.getHitRect(this.mBarRect);
        return this.mBarRect.contains(i7, i10);
    }

    private boolean isImeVisible(View view) {
        try {
            WeakHashMap weakHashMap = o0.f6329a;
            i1 i1VarA = g0.a(view);
            return i1VarA != null && i1VarA.f6318a.m(8);
        } catch (Exception e10) {
            Log.e(TAG, "isImeVisible exception: " + e10.getMessage());
            return false;
        }
    }

    private boolean isInFreeFormModeWindowMode() {
        Activity activityD = v5.f.d(this.mContext);
        return activityD != null && pa.d.a(34, 12) && FlexibleWindowManager.getInstance().getFlexibleWindowState(activityD) == 1;
    }

    private boolean isPanelCenterDisplay() {
        return (COUIPanelMultiWindowUtils.isSmallScreen(this.mContext, null) || this.mIsHandlePanel) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void panelHeightAdaptive(y3.g gVar, float f2, float f10) {
        WeakReference<V> weakReference = this.viewRef;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        int i7 = this.mCurTop;
        int i10 = this.mWantTop;
        float fAbs = Math.abs((f2 - this.mCurTop) / (i7 - i10 == 0 ? 1 : Math.abs(i7 - i10)));
        OnPanelHeightChangeAnimListener onPanelHeightChangeAnimListener = this.mPanelHeightChangeAnimListener;
        if (onPanelHeightChangeAnimListener != null) {
            onPanelHeightChangeAnimListener.onAnimationUpdate(gVar, fAbs, f10);
        }
        int i11 = (int) f2;
        int top = i11 - this.viewRef.get().getTop();
        if (top != 0) {
            V v10 = this.viewRef.get();
            WeakHashMap weakHashMap = o0.f6329a;
            v10.offsetTopAndBottom(top);
            if (isPanelCenterDisplay()) {
                int i12 = this.mViewHeightType;
                if (i12 == 3) {
                    setOutlineBottomOffset(Math.abs(getExpandedOffset() - i11) * (-2));
                    this.viewRef.get().invalidateOutline();
                } else if (i12 == 4) {
                    setOutlineBottomOffset(Math.abs(i11 - this.mWantTop) * (-2));
                    this.viewRef.get().invalidateOutline();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:27:0x003a A[PHI: r0
      0x003a: PHI (r0v14 int) = (r0v13 int), (r0v16 int) binds: [B:33:0x004b, B:26:0x0038] A[DONT_GENERATE, DONT_INLINE]] */
    public void panelHeightVerticalMoving(float f2) {
        float expandedOffset;
        int expandedOffset2;
        int i7;
        COUIViewDragHelper cOUIViewDragHelper = this.viewDragHelper;
        if (cOUIViewDragHelper == null || cOUIViewDragHelper.getCapturedView() == null) {
            return;
        }
        int i10 = (int) f2;
        int i11 = this.mSettleTargetState;
        if (i11 != 3) {
            if (i11 != 4) {
                if (i11 == 6) {
                    int i12 = this.mShakeHandMovingDirection;
                    if (i12 == 1 && i10 < (expandedOffset2 = this.halfExpandedOffset) && this.mStartTopValue > expandedOffset2) {
                        expandedOffset = expandedOffset2;
                        i10 = (int) (expandedOffset - ((expandedOffset2 - i10) * 0.4f));
                    } else if (i12 == 2 && i10 > (i7 = this.halfExpandedOffset) && this.mStartTopValue < i7) {
                        i10 = (int) (((i10 - i7) * 0.4f) + i7);
                    }
                }
            } else if (this.mShakeHandMovingDirection == 2 && i10 > (i7 = this.collapsedOffset) && this.mStartTopValue < i7) {
                i10 = (int) (((i10 - i7) * 0.4f) + i7);
            }
        } else if (this.mShakeHandMovingDirection == 1 && i10 < getExpandedOffset() && this.mStartTopValue > getExpandedOffset()) {
            expandedOffset = getExpandedOffset();
            expandedOffset2 = getExpandedOffset();
            i10 = (int) (expandedOffset - ((expandedOffset2 - i10) * 0.4f));
        }
        int i13 = i10;
        calculatePanelOutsideAlpha(this.viewDragHelper.getCapturedView());
        int top = i13 - this.viewDragHelper.getCapturedView().getTop();
        if (top != 0) {
            View capturedView = this.viewDragHelper.getCapturedView();
            WeakHashMap weakHashMap = o0.f6329a;
            capturedView.offsetTopAndBottom(top);
            this.dragCallback.onViewPositionChanged(this.viewDragHelper.getCapturedView(), 0, i13, 0, top);
        }
    }

    private void reset() {
        this.activePointerId = -1;
        VelocityTracker velocityTracker = this.velocityTracker;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.velocityTracker = null;
        }
    }

    private int resolveGravity(int i7) {
        if ((i7 & 7) == 0) {
            i7 |= 8388611;
        }
        return (i7 & 112) == 0 ? i7 | 48 : i7;
    }

    private void restoreOptionalState(SavedState savedState) {
        int i7 = this.saveFlags;
        if (i7 == 0) {
            return;
        }
        if (i7 == -1 || (i7 & 1) == 1) {
            this.peekHeight = savedState.peekHeight;
        }
        if (i7 == -1 || (i7 & 2) == 2) {
            this.fitToContents = savedState.fitToContents;
        }
        if (i7 == -1 || (i7 & 4) == 4) {
            this.hideable = savedState.hideable;
        }
        if (i7 == -1 || (i7 & 8) == 8) {
            this.skipCollapsed = savedState.skipCollapsed;
        }
    }

    private void setFragmentPanelViewBottom(View view) {
        View viewFindViewById = view.findViewById(R$id.bottom_sheet_dialog);
        if (viewFindViewById == null) {
            return;
        }
        viewFindViewById.setBottom(view.getHeight() - view.getPaddingBottom());
        View viewFindViewById2 = viewFindViewById.findViewById(R$id.first_panel_container);
        if (viewFindViewById2 == null || !(viewFindViewById2 instanceof ViewGroup)) {
            return;
        }
        viewFindViewById2.setBottom(viewFindViewById.getHeight());
        View visiblePanelContentLayout = getVisiblePanelContentLayout((ViewGroup) viewFindViewById2);
        if (visiblePanelContentLayout != null) {
            visiblePanelContentLayout.setBottom(viewFindViewById2.getHeight());
        }
    }

    private void setNormalPanelViewBottom(View view, View view2) {
        view2.setBottom(view.getHeight() - view.getPaddingBottom());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOutlineBottomOffset(int i7) {
        WeakReference<V> weakReference = this.viewRef;
        if (weakReference == null || !(weakReference.get() instanceof COUIPanelPercentFrameLayout)) {
            return;
        }
        ((COUIPanelPercentFrameLayout) this.viewRef.get()).setOutlineBottomOffset(i7);
    }

    private void setShakeHandMovingDirection(float f2) {
        if (f2 > 100.0f) {
            this.mShakeHandMovingDirection = 2;
        } else if (f2 < -100.0f) {
            this.mShakeHandMovingDirection = 1;
        } else {
            this.mShakeHandMovingDirection = 0;
        }
    }

    private void setSystemGestureInsets(CoordinatorLayout coordinatorLayout) {
        WindowInsets rootWindowInsets;
        if (isGestureInsetBottomIgnored() || (rootWindowInsets = coordinatorLayout.getRootWindowInsets()) == null) {
            return;
        }
        this.peekHeight += rootWindowInsets.getSystemGestureInsets().bottom;
    }

    private void settleToStatePendingLayout(final int i7) {
        final V v10 = this.viewRef.get();
        if (v10 == null) {
            return;
        }
        ViewParent parent = v10.getParent();
        if (parent != null && parent.isLayoutRequested()) {
            WeakHashMap weakHashMap = o0.f6329a;
            if (v10.isAttachedToWindow()) {
                v10.post(new Runnable() { // from class: com.coui.appcompat.panel.COUIBottomSheetBehavior.3
                    @Override // java.lang.Runnable
                    public void run() {
                        COUIBottomSheetBehavior.this.settleToState(v10, i7);
                    }
                });
                return;
            }
        }
        settleToState(v10, i7);
    }

    private void startHeightChangeAnimation(int i7, int i10) {
        OnPanelHeightChangeAnimListener onPanelHeightChangeAnimListener = this.mPanelHeightChangeAnimListener;
        if (onPanelHeightChangeAnimListener != null) {
            onPanelHeightChangeAnimListener.onAnimationStart();
        }
        this.mRunningHeightChangeAnimToken = this.mCurrentHeightChangeAnimToken;
        this.mPanelHeightChangeAnim.j(i7);
        this.mPanelHeightChangeAnim.k(i10);
    }

    private void startPanelTranslateAnimation(final View view, int i7, int i10, float f2, PathInterpolator pathInterpolator) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(i7, i10);
        valueAnimatorOfFloat.setDuration((long) f2);
        valueAnimatorOfFloat.setInterpolator(pathInterpolator);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.panel.COUIBottomSheetBehavior.5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                int iFloatValue = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                view.offsetTopAndBottom(iFloatValue - COUIBottomSheetBehavior.this.mLastOffsetInFling);
                COUIBottomSheetBehavior.this.dispatchOnSlide(view.getTop());
                COUIBottomSheetBehavior.this.mLastOffsetInFling = iFloatValue;
                if (COUIBottomSheetBehavior.this.mPullUpListener != null) {
                    COUIBottomSheetBehavior.this.calculatePanelOutsideAlpha(view);
                }
            }
        });
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.coui.appcompat.panel.COUIBottomSheetBehavior.6
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                COUIBottomSheetBehavior.this.setStateInternal(5);
            }
        });
        this.mLastOffsetInFling = view.getTop();
        view.offsetTopAndBottom(view.getTop());
        valueAnimatorOfFloat.start();
    }

    private void updateAccessibilityActions() {
        V v10;
        WeakReference<V> weakReference = this.viewRef;
        if (weakReference == null || (v10 = weakReference.get()) == null) {
            return;
        }
        o0.h(v10, 524288);
        o0.e(v10, 0);
        o0.h(v10, 262144);
        o0.e(v10, 0);
        o0.h(v10, 1048576);
        o0.e(v10, 0);
        if (this.hideable && this.state != 5) {
            addAccessibilityActionForState(v10, j0.b.f6399l, 5);
        }
        int i7 = this.state;
        if (i7 == 3) {
            addAccessibilityActionForState(v10, j0.b.f6398k, this.fitToContents ? 4 : 6);
            return;
        }
        if (i7 == 4) {
            addAccessibilityActionForState(v10, j0.b.j, this.fitToContents ? 3 : 6);
        } else {
            if (i7 != 6) {
                return;
            }
            addAccessibilityActionForState(v10, j0.b.f6398k, 4);
            addAccessibilityActionForState(v10, j0.b.j, 3);
        }
    }

    private void updateDrawableForTargetState(int i7) {
        ValueAnimator valueAnimator;
        if (i7 == 2) {
            return;
        }
        boolean z10 = i7 == 3;
        if (this.isShapeExpanded != z10) {
            this.isShapeExpanded = z10;
            if (this.materialShapeDrawable == null || (valueAnimator = this.interpolatorAnimator) == null) {
                return;
            }
            if (valueAnimator.isRunning()) {
                this.interpolatorAnimator.reverse();
                return;
            }
            float f2 = z10 ? SETTLE_ANIM_SPRING_BOUNCE : 1.0f;
            this.interpolatorAnimator.setFloatValues(1.0f - f2, f2);
            this.interpolatorAnimator.start();
        }
    }

    private void updateImportantForAccessibility(boolean z10) {
        Map<View, Integer> map;
        WeakReference<V> weakReference = this.viewRef;
        if (weakReference == null) {
            return;
        }
        ViewParent parent = weakReference.get().getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z10) {
                if (this.importantForAccessibilityMap != null) {
                    return;
                } else {
                    this.importantForAccessibilityMap = new HashMap(childCount);
                }
            }
            for (int i7 = 0; i7 < childCount; i7++) {
                View childAt = coordinatorLayout.getChildAt(i7);
                if (childAt != this.viewRef.get()) {
                    if (z10) {
                        this.importantForAccessibilityMap.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                        if (this.updateImportantForAccessibilityOnSiblings) {
                            WeakHashMap weakHashMap = o0.f6329a;
                            childAt.setImportantForAccessibility(4);
                        }
                    } else if (this.updateImportantForAccessibilityOnSiblings && (map = this.importantForAccessibilityMap) != null && map.containsKey(childAt)) {
                        int iIntValue = this.importantForAccessibilityMap.get(childAt).intValue();
                        WeakHashMap weakHashMap2 = o0.f6329a;
                        childAt.setImportantForAccessibility(iIntValue);
                    }
                }
            }
            if (z10) {
                return;
            }
            this.importantForAccessibilityMap = null;
        }
    }

    public void addBottomSheetCallback(COUIBottomSheetCallback cOUIBottomSheetCallback) {
        if (this.callbacks.contains(cOUIBottomSheetCallback)) {
            return;
        }
        this.callbacks.add(cOUIBottomSheetCallback);
    }

    public void applyPhysics(float f2, float f10) {
        l.c cVar;
        int i7 = 0;
        if (f2 == PHYSICS_UNSET || f10 == PHYSICS_UNSET) {
            this.mPhysicsEnable = false;
            return;
        }
        this.mPhysicsEnable = true;
        this.mDragFrequency = f2;
        this.mDragDampingRatio = f10;
        this.mPhysicalAnimator = new g(this.mContext);
        f fVar = new f();
        fVar.f6094b = false;
        fVar.f6095c = SETTLE_ANIM_SPRING_BOUNCE;
        this.mDragValueHolder = fVar;
        e eVar = new e();
        eVar.f6079a = 1.0f;
        eVar.f6080b = false;
        eVar.f6081c = false;
        eVar.d = null;
        eVar.f6083f = null;
        eVar.j = null;
        eVar.f6092n = false;
        f9.b bVar = new f9.b();
        eVar.f6086i = bVar;
        bVar.d = 4.0f;
        bVar.f5786e = 0.2f;
        f9.b bVar2 = new f9.b();
        eVar.f6090l = bVar2;
        bVar2.d = 2000000.0f;
        bVar2.f5786e = 100.0f;
        f fVar2 = new f[]{this.mDragValueHolder}[0];
        if (eVar.f6082e == null) {
            eVar.f6082e = new HashMap(1);
        }
        if (eVar.d == null) {
            eVar.d = fVar2;
            eVar.d();
        }
        HashMap map = eVar.f6082e;
        fVar2.getClass();
        map.put("floatValue", fVar2);
        float f11 = eVar.f6079a;
        eVar.f6079a = f11 < 1.0f ? f11 : 1.0f;
        float f12 = this.mDragFrequency;
        float f13 = this.mDragDampingRatio;
        f9.b bVar3 = eVar.f6086i;
        if (bVar3 != null) {
            bVar3.d = f12;
            bVar3.f5786e = f13;
            f9.a aVar = eVar.j;
            if (aVar != null) {
                aVar.f5770f = f12;
                aVar.f5771g = f13;
            }
        }
        eVar.d();
        this.mDragBehavior = eVar;
        g gVar = this.mPhysicalAnimator;
        gVar.getClass();
        eVar.f6083f = gVar;
        eVar.d();
        e9.a aVar2 = eVar.f6083f.f6102h;
        f9.b bVar4 = eVar.f6086i;
        if (bVar4 != null) {
            bVar4.f5783a = aVar2;
            aVar2.f5618i = true;
        }
        bVar2.f5783a = aVar2;
        while (true) {
            cVar = gVar.f6097b;
            if (i7 >= cVar.f6842c) {
                break;
            }
            i7++;
        }
        cVar.add(eVar);
        g gVar2 = this.mPhysicalAnimator;
        e eVar2 = this.mDragBehavior;
        if (gVar2.d == null) {
            gVar2.d = new HashMap(1);
        }
        gVar2.d.put(eVar2, this);
        g gVar3 = this.mPhysicalAnimator;
        e eVar3 = this.mDragBehavior;
        if (gVar3.f6099e == null) {
            gVar3.f6099e = new HashMap(1);
        }
        gVar3.f6099e.put(eVar3, this);
    }

    public void disableShapeAnimations() {
        this.interpolatorAnimator = null;
    }

    public void dispatchOnSlide(int i7) {
        float f2;
        float expandedOffset;
        V v10 = this.viewRef.get();
        if (v10 == null || this.callbacks.isEmpty()) {
            return;
        }
        int i10 = this.collapsedOffset;
        if (i7 > i10 || i10 == getExpandedOffset()) {
            int i11 = this.collapsedOffset;
            f2 = i11 - i7;
            expandedOffset = this.parentHeight - i11;
        } else {
            int i12 = this.collapsedOffset;
            f2 = i12 - i7;
            expandedOffset = i12 - getExpandedOffset();
        }
        float f10 = f2 / expandedOffset;
        for (int i13 = 0; i13 < this.callbacks.size(); i13++) {
            this.callbacks.get(i13).onSlide(v10, f10);
        }
    }

    public View findScrollingChild(View view) {
        WeakHashMap weakHashMap = o0.f6329a;
        if (f0.p(view) && view.getVisibility() == 0) {
            return view;
        }
        if (!(view instanceof ViewGroup) || view.getVisibility() != 0) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            View viewFindScrollingChild = findScrollingChild(viewGroup.getChildAt(i7));
            if (viewFindScrollingChild != null) {
                return viewFindScrollingChild;
            }
        }
        return null;
    }

    public void forceSetPanelState(int i7) {
        WeakReference<V> weakReference;
        int targetTopForState;
        if (isPanelHeightChangeAnimRunning() && this.mPanelHeightChangeAnim != null && (targetTopForState = getTargetTopForState(i7)) != -1) {
            this.mSettleTargetState = i7;
            this.mPanelHeightChangeAnim.k(targetTopForState);
            this.mTargetState = i7;
            updateDrawableForTargetState(i7);
            return;
        }
        if (this.state == 2 && (weakReference = this.viewRef) != null && weakReference.get() != null) {
            int top = this.viewRef.get().getTop();
            if (top <= getExpandedOffset()) {
                this.state = 3;
            } else if (top >= this.collapsedOffset) {
                this.state = 4;
            } else if (Math.abs(top - this.halfExpandedOffset) < Math.abs(top - getExpandedOffset())) {
                this.state = 6;
            } else {
                this.state = 3;
            }
        }
        setPanelState(i7);
    }

    public COUIPanelDragListener getCOUIPanelDragListener() {
        return this.mCOUIPanelDragListener;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior
    public int getExpandedOffset() {
        return this.fitToContents ? this.fitToContentsOffset : this.expandedOffset;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior
    public float getHalfExpandedRatio() {
        return this.halfExpandedRatio;
    }

    public int getPeekHeight() {
        if (this.peekHeightAuto) {
            return -1;
        }
        return this.peekHeight;
    }

    public int getPeekHeightMin() {
        return this.peekHeightMin;
    }

    public int getSaveFlags() {
        return this.saveFlags;
    }

    public boolean getSkipCollapsed() {
        return this.skipCollapsed;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior
    @SuppressLint({"WrongConstant"})
    public int getState() {
        return this.state;
    }

    public int getTargetState() {
        return (this.state == 2 || isPanelHeightChangeAnimRunning()) ? this.mSettleTargetState : this.state;
    }

    public boolean isCanHideKeyboard() {
        return this.mCanHideKeyboard;
    }

    public boolean isDraggable() {
        return this.draggable;
    }

    public boolean isFitToContents() {
        return this.fitToContents;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior
    public boolean isGestureInsetBottomIgnored() {
        return this.gestureInsetBottomIgnored;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior
    public boolean isHideable() {
        return this.hideable;
    }

    public boolean isPanelHeightChangeAnimRunning() {
        h hVar = this.mPanelHeightChangeAnim;
        if (hVar != null) {
            return hVar.f10770h;
        }
        return false;
    }

    public void onAnimationCancel(g9.c cVar) {
    }

    @Override // g9.a
    public void onAnimationEnd(g9.c cVar) {
    }

    @Override // g9.a
    public void onAnimationStart(g9.c cVar) {
    }

    @Override // g9.b
    public void onAnimationUpdate(g9.c cVar) {
        Float fValueOf;
        f fVar = cVar.d;
        Float fValueOf2 = null;
        if (fVar == null) {
            g9.h hVar = cVar.f6084g;
            if ((hVar != null ? hVar.f6108g : null) != null) {
                fValueOf = Float.valueOf((hVar != null ? hVar.f6108g : null).f2545b);
            } else {
                fValueOf = null;
            }
        } else {
            fValueOf = Float.valueOf(fVar.f6095c);
        }
        if (fValueOf != null) {
            f fVar2 = cVar.d;
            if (fVar2 == null) {
                g9.h hVar2 = cVar.f6084g;
                if ((hVar2 != null ? hVar2.f6108g : null) != null) {
                    fValueOf2 = Float.valueOf((hVar2 != null ? hVar2.f6108g : null).f2545b);
                }
            } else {
                fValueOf2 = Float.valueOf(fVar2.f6095c);
            }
            this.mDragCurrentValue = fValueOf2.floatValue();
        }
        View view = this.mDragChild;
        if (view != null) {
            int top = (int) (view.getTop() - this.mDragCurrentValue);
            WeakHashMap weakHashMap = o0.f6329a;
            this.mDragChild.offsetTopAndBottom(-top);
            dispatchOnSlide(this.mDragChild.getTop());
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, v.b
    public void onAttachedToLayoutParams(v.e eVar) {
        super.onAttachedToLayoutParams(eVar);
        this.viewRef = null;
        this.viewDragHelper = null;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, v.b
    public void onDetachedFromLayoutParams() {
        super.onDetachedFromLayoutParams();
        this.viewRef = null;
        this.viewDragHelper = null;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, v.b
    public boolean onInterceptTouchEvent(CoordinatorLayout coordinatorLayout, V v10, MotionEvent motionEvent) {
        COUIViewDragHelper cOUIViewDragHelper;
        if (!v10.isShown() || !this.draggable) {
            this.ignoreEvents = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            h hVar = this.mPanelHeightChangeAnim;
            this.mPressDownState = (hVar == null || !hVar.f10770h) ? getState() : this.mSettleTargetState;
            reset();
        }
        if (this.velocityTracker == null) {
            this.velocityTracker = VelocityTracker.obtain();
        }
        this.velocityTracker.addMovement(motionEvent);
        if (actionMasked == 0) {
            this.initialX = (int) motionEvent.getX();
            int y5 = (int) motionEvent.getY();
            this.initialY = y5;
            if (!this.mGlobalDrag && !isClickedOnBar(v10, this.initialX, y5)) {
                this.ignoreEvents = true;
                return false;
            }
            this.ignoreEvents = false;
            if (this.state != 2) {
                OnNestedScrollingChild onNestedScrollingChild = this.mOnNestedScrollingChild;
                if (onNestedScrollingChild != null && (this.nestedScrollingChildRef == null || onNestedScrollingChild.getNestedScrollingChild() != this.nestedScrollingChildRef.get())) {
                    this.nestedScrollingChildRef = new WeakReference<>(this.mOnNestedScrollingChild.getNestedScrollingChild());
                }
                WeakReference<View> weakReference = this.nestedScrollingChildRef;
                View view = weakReference != null ? weakReference.get() : null;
                if (view != null && coordinatorLayout.u(view, this.initialX, this.initialY)) {
                    this.activePointerId = motionEvent.getPointerId(v5.f.e(motionEvent, motionEvent.getActionIndex()));
                    this.touchingScrollingChild = true;
                }
            }
            this.ignoreEvents = this.activePointerId == -1 && !coordinatorLayout.u(v10, this.initialX, this.initialY);
        } else if (actionMasked == 1) {
            COUIPanelPullUpListener cOUIPanelPullUpListener = this.mPullUpListener;
            if (cOUIPanelPullUpListener != null) {
                cOUIPanelPullUpListener.onCancel();
            }
        } else if (actionMasked == 3) {
            this.touchingScrollingChild = false;
            this.activePointerId = -1;
            if (this.ignoreEvents) {
                this.ignoreEvents = false;
                return false;
            }
        }
        if (this.ignoreEvents || (cOUIViewDragHelper = this.viewDragHelper) == null || !cOUIViewDragHelper.shouldInterceptTouchEvent(motionEvent)) {
            WeakReference<View> weakReference2 = this.nestedScrollingChildRef;
            View view2 = weakReference2 != null ? weakReference2.get() : null;
            if (view2 == null ? actionMasked != 2 || this.ignoreEvents || this.state == 1 || this.viewDragHelper == null || Math.abs(this.initialY - motionEvent.getY()) <= this.viewDragHelper.getTouchSlop() : actionMasked != 2 || this.ignoreEvents || this.state == 1 || coordinatorLayout.u(view2, this.initialX, this.initialY) || this.viewDragHelper == null || Math.abs(this.initialY - motionEvent.getY()) <= this.viewDragHelper.getTouchSlop()) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, v.b
    public boolean onLayoutChild(CoordinatorLayout coordinatorLayout, V v10, int i7) {
        boolean hasAnchor;
        w6.h hVar;
        h hVar2;
        if (this.mTargetState == 5 && (hVar2 = this.mPanelHeightChangeAnim) != null && hVar2.f10770h) {
            Log.w(TAG, "onLayoutChild，mTargetState == STATE_HIDDEN return!");
            return true;
        }
        WeakHashMap weakHashMap = o0.f6329a;
        if (coordinatorLayout.getFitsSystemWindows() && !v10.getFitsSystemWindows()) {
            v10.setFitsSystemWindows(true);
        }
        float ratio = 1.0f;
        if (this.viewRef == null) {
            this.peekHeightMin = coordinatorLayout.getResources().getDimensionPixelSize(R$dimen.design_bottom_sheet_peek_height_min);
            this.mDialogMaxHeight = this.mContext.getResources().getDimensionPixelOffset(com.support.panel.R$dimen.coui_panel_max_height);
            setSystemGestureInsets(coordinatorLayout);
            this.viewRef = new WeakReference<>(v10);
            if (this.shapeThemingEnabled && (hVar = this.materialShapeDrawable) != null) {
                v10.setBackground(hVar);
            }
            w6.h hVar3 = this.materialShapeDrawable;
            if (hVar3 != null) {
                float fI = this.elevation;
                if (fI == -1.0f) {
                    fI = f0.i(v10);
                }
                hVar3.k(fI);
                boolean z10 = this.state == 3;
                this.isShapeExpanded = z10;
                this.materialShapeDrawable.m(z10 ? 0.0f : 1.0f);
            }
            updateAccessibilityActions();
            if (v10.getImportantForAccessibility() == 0) {
                v10.setImportantForAccessibility(1);
            }
        }
        if (this.viewDragHelper == null) {
            this.viewDragHelper = COUIViewDragHelper.create(coordinatorLayout, this.dragCallback);
        }
        int top = v10.getTop();
        int i10 = this.mViewHeightType;
        if (i10 == 1 || i10 == 3) {
            getLayoutRect(coordinatorLayout, v10, i7);
            Rect rect = this.mLayoutRect;
            v10.layout(rect.left, rect.top, rect.right, this.mLayoutBottom);
            View viewFindViewById = v10.findViewById(R$id.coui_panel_content_layout);
            if (viewFindViewById != null) {
                if (viewFindViewById.getParent() == v10) {
                    setNormalPanelViewBottom(v10, viewFindViewById);
                } else {
                    setFragmentPanelViewBottom(v10);
                }
            }
        } else {
            coordinatorLayout.w(v10, i7);
        }
        this.parentWidth = coordinatorLayout.getWidth();
        this.parentHeight = coordinatorLayout.getHeight();
        if (ifInTopOfMultiWindowMode() && isImeVisible(v10)) {
            this.parentRootViewHeight = Math.max(this.parentRootViewHeight, v5.f.h(this.mContext));
        } else {
            this.parentRootViewHeight = coordinatorLayout.getRootView().getHeight();
        }
        this.parentMarginTop = COUIViewMarginUtil.getMargin(coordinatorLayout, 1);
        if (DEBUG) {
            StringBuilder sb = new StringBuilder("onLayoutChild: parentHeight=");
            sb.append(this.parentHeight);
            sb.append(" parentRootViewHeight=");
            sb.append(this.parentRootViewHeight);
            sb.append(" marginTop=");
            a0.c.y(sb, this.parentMarginTop, TAG);
        }
        if (v10 instanceof COUIPanelPercentFrameLayout) {
            COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = (COUIPanelPercentFrameLayout) v10;
            ratio = cOUIPanelPercentFrameLayout.getRatio();
            hasAnchor = cOUIPanelPercentFrameLayout.getHasAnchor();
        } else {
            hasAnchor = false;
        }
        if (!this.mIsIgnoreExpandedOffsetChange) {
            int marginBottom = getMarginBottom(v10);
            if (hasAnchor) {
                this.fitToContentsOffset = 0;
            } else {
                this.fitToContentsOffset = (int) Math.max(SETTLE_ANIM_SPRING_BOUNCE, ((this.parentHeight - marginBottom) / ratio) - ((v10.getHeight() - this.mPanelPaddingBottom) / ratio));
            }
            if (this.mIsHandlePanel) {
                this.expandedOffset = this.fitToContentsOffset;
            }
        }
        if (DEBUG) {
            Log.d(TAG, "updateFollowHandPanelLocation fitToContentsOffset:" + this.fitToContentsOffset + " expandOffset=" + this.expandedOffset + " mIsHandlePanel=" + this.mIsHandlePanel);
        }
        this.mIsIgnoreExpandedOffsetChange = false;
        calculateHalfExpandedOffset();
        calculateCollapsedOffset();
        int i11 = this.state;
        if (i11 == 3) {
            int i12 = this.mViewHeightType;
            if (i12 == 1) {
                v10.offsetTopAndBottom(isPanelHeightChangeAnimRunning() ? this.mCurTop : getExpandedOffset());
            } else if (i12 == 2) {
                v10.offsetTopAndBottom(this.mCurTop);
            } else if (i12 == 3) {
                v10.offsetTopAndBottom(isPanelHeightChangeAnimRunning() ? this.mCurTop : getExpandedOffset());
                if (isPanelHeightChangeAnimRunning()) {
                    setOutlineBottomOffset(Math.abs(getExpandedOffset() - this.mCurTop) * (-2));
                    v10.invalidateOutline();
                }
            } else if (i12 != 4) {
                v10.offsetTopAndBottom(getExpandedOffset());
            } else {
                v10.offsetTopAndBottom(this.mCurTop);
                setOutlineBottomOffset(Math.abs(this.mWantTop - this.mCurTop) * (-2));
                v10.invalidateOutline();
            }
        } else if (i11 == 6) {
            v10.offsetTopAndBottom(this.halfExpandedOffset);
        } else if (this.hideable && i11 == 5) {
            v10.offsetTopAndBottom(this.parentHeight);
        } else if (i11 == 4) {
            v10.offsetTopAndBottom(this.collapsedOffset);
        } else if (i11 == 1 || i11 == 2) {
            v10.offsetTopAndBottom(top - v10.getTop());
        }
        if (DEBUG) {
            Log.e(TAG, "behavior parentHeight: " + this.parentHeight + " marginBottom: " + getMarginBottom(v10) + "\n mDesignBottomSheetFrameLayout.getRatio()" + ratio + " fitToContentsOffset: " + this.fitToContentsOffset + " H: " + v10.getMeasuredHeight() + "\n Y: " + v10.getY() + " getExpandedOffset" + getExpandedOffset());
        }
        this.nestedScrollingChildRef = new WeakReference<>(findScrollingChild(v10));
        return true;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, v.b
    public boolean onMeasureChild(CoordinatorLayout coordinatorLayout, V v10, int i7, int i10, int i11, int i12) {
        checkOrientationChange();
        boolean zOnMeasureChild = super.onMeasureChild(coordinatorLayout, v10, i7, i10, View.MeasureSpec.makeMeasureSpec(v10.getPaddingBottom() + View.MeasureSpec.getSize(i11), View.MeasureSpec.getMode(i11)), i12);
        int measuredHeight = v10.getMeasuredHeight();
        this.mCurTop = v10.getTop();
        if (this.mStartHeightChangeAnim && getState() == 3 && !this.mLayoutAtMaxHeight && measuredHeight != this.mLastMeasureHeight) {
            if (this.mPanelHeightChangeAnim == null) {
                createPanelHeightChangeAnim();
            }
            this.mPanelHeightSpringForce.b(0.4f);
            if (!isPanelHeightChangeAnimRunning()) {
                setOutlineBottomOffset(0);
            }
            this.mWantTop = getWantTop(v10, measuredHeight);
            int i13 = this.mLastMeasureHeight;
            if (measuredHeight < i13) {
                this.mLayoutBottom = i13;
                if (isPanelCenterDisplay()) {
                    this.mViewHeightType = 3;
                } else {
                    this.mViewHeightType = 1;
                }
                startHeightChangeAnimation(this.mCurTop, this.mWantTop);
            } else if (measuredHeight > i13) {
                if (isPanelCenterDisplay()) {
                    this.mViewHeightType = 4;
                } else {
                    this.mViewHeightType = 2;
                }
                startHeightChangeAnimation(this.mCurTop, this.mWantTop);
            }
        }
        this.mLastMeasureHeight = measuredHeight;
        return zOnMeasureChild;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, v.b
    public boolean onNestedPreFling(CoordinatorLayout coordinatorLayout, V v10, View view, float f2, float f10) {
        WeakReference<View> weakReference;
        this.mYVelocity = -f10;
        return !this.mIsNestedScrollingCheckEnabled && (weakReference = this.nestedScrollingChildRef) != null && view == weakReference.get() && (this.state != 3 || super.onNestedPreFling(coordinatorLayout, v10, view, f2, f10));
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, v.b
    public void onNestedPreScroll(CoordinatorLayout coordinatorLayout, V v10, View view, int i7, int i10, int[] iArr, int i11) {
        if (i11 == 1 || isPanelHeightChangeAnimRunning() || this.mIsNestedScrollingCheckEnabled) {
            return;
        }
        WeakReference<View> weakReference = this.nestedScrollingChildRef;
        if (view != (weakReference != null ? weakReference.get() : null)) {
            return;
        }
        int top = v10.getTop();
        int i12 = top - i10;
        if (i10 > 0) {
            if (i12 < getExpandedOffset()) {
                iArr[1] = top - getExpandedOffset();
                calculatePanelOutsideAlpha(v10);
                if (this.mPhysicsEnable) {
                    dragToNewTop(v10, getExpandedOffset());
                } else {
                    int i13 = -iArr[1];
                    WeakHashMap weakHashMap = o0.f6329a;
                    v10.offsetTopAndBottom(i13);
                }
                setStateInternal(3);
            } else {
                if (!this.draggable) {
                    return;
                }
                calculatePanelOutsideAlpha(v10);
                iArr[1] = i10;
                if (this.mPhysicsEnable) {
                    dragToNewTop(v10, i12);
                } else {
                    WeakHashMap weakHashMap2 = o0.f6329a;
                    v10.offsetTopAndBottom(-i10);
                }
                setStateInternal(1);
            }
        } else if (i10 < 0 && !view.canScrollVertically(-1)) {
            if (i12 > this.collapsedOffset && !this.hideable) {
                calculatePanelOutsideAlpha(v10);
                int i14 = this.collapsedOffset;
                int i15 = top - i14;
                iArr[1] = i15;
                if (this.mPhysicsEnable) {
                    dragToNewTop(v10, i14);
                } else {
                    int i16 = -i15;
                    WeakHashMap weakHashMap3 = o0.f6329a;
                    v10.offsetTopAndBottom(i16);
                }
                setStateInternal(4);
            } else {
                if (!this.draggable) {
                    return;
                }
                iArr[1] = i10;
                if (i10 < -100) {
                    i10 = (int) (i10 * 0.5f);
                }
                calculatePanelOutsideAlpha(v10);
                if (this.mPhysicsEnable) {
                    dragToNewTop(v10, i12);
                } else {
                    WeakHashMap weakHashMap4 = o0.f6329a;
                    v10.offsetTopAndBottom(-i10);
                }
                setStateInternal(1);
            }
        }
        if (!this.mPhysicsEnable) {
            dispatchOnSlide(v10.getTop());
        }
        this.lastNestedScrollDy = i10;
        this.nestedScrolled = true;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, v.b
    public void onNestedScroll(CoordinatorLayout coordinatorLayout, V v10, View view, int i7, int i10, int i11, int i12, int i13, int[] iArr) {
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, v.b
    public void onRestoreInstanceState(CoordinatorLayout coordinatorLayout, V v10, Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(coordinatorLayout, v10, savedState.getSuperState());
        restoreOptionalState(savedState);
        int i7 = savedState.state;
        if (i7 == 1 || i7 == 2) {
            this.state = 4;
        } else {
            this.state = i7;
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, v.b
    public Parcelable onSaveInstanceState(CoordinatorLayout coordinatorLayout, V v10) {
        return new SavedState(super.onSaveInstanceState(coordinatorLayout, v10), (COUIBottomSheetBehavior<?>) this);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, v.b
    public boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, V v10, View view, View view2, int i7, int i10) {
        this.lastNestedScrollDy = 0;
        this.nestedScrolled = false;
        return (i7 & 2) != 0;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, v.b
    public void onStopNestedScroll(CoordinatorLayout coordinatorLayout, V v10, View view, int i7) {
        int i10;
        if (this.mPhysicsEnable) {
            e eVar = this.mDragBehavior;
            if (eVar.f6092n) {
                eVar.e();
                this.mDragChild = null;
            }
        }
        int i11 = 3;
        if (v10.getTop() == getExpandedOffset()) {
            setStateInternal(3);
            return;
        }
        WeakReference<View> weakReference = this.nestedScrollingChildRef;
        if (weakReference != null && view == weakReference.get() && this.nestedScrolled) {
            if (this.lastNestedScrollDy <= 0) {
                if (this.hideable && shouldHide(v10, getYVelocity())) {
                    COUIPanelDragListener cOUIPanelDragListener = this.mCOUIPanelDragListener;
                    if (cOUIPanelDragListener == null || !cOUIPanelDragListener.onDragWhileEditing()) {
                        i10 = this.parentRootViewHeight;
                        this.mCanHideKeyboard = true;
                        i11 = 5;
                    } else {
                        i10 = this.fitToContentsOffset;
                        this.mCanHideKeyboard = false;
                    }
                } else if (this.lastNestedScrollDy == 0) {
                    int top = v10.getTop();
                    if (!this.fitToContents) {
                        int i12 = this.halfExpandedOffset;
                        if (top < i12) {
                            if (top < Math.abs(top - this.collapsedOffset)) {
                                i10 = this.expandedOffset;
                            } else {
                                i10 = this.halfExpandedOffset;
                            }
                        } else if (Math.abs(top - i12) < Math.abs(top - this.collapsedOffset)) {
                            i10 = this.halfExpandedOffset;
                        } else {
                            i10 = this.collapsedOffset;
                            i11 = 4;
                        }
                        i11 = 6;
                    } else if (Math.abs(top - this.fitToContentsOffset) < Math.abs(top - this.collapsedOffset)) {
                        i10 = this.fitToContentsOffset;
                    } else {
                        i10 = this.collapsedOffset;
                        i11 = 4;
                    }
                } else {
                    if (this.fitToContents) {
                        COUIPanelDragListener cOUIPanelDragListener2 = this.mCOUIPanelDragListener;
                        if (cOUIPanelDragListener2 == null) {
                            i10 = this.collapsedOffset;
                        } else if (cOUIPanelDragListener2.onDragWhileEditing()) {
                            i10 = this.fitToContentsOffset;
                        } else {
                            i10 = this.parentRootViewHeight;
                            i11 = 5;
                        }
                    } else {
                        int top2 = v10.getTop();
                        int i13 = this.halfExpandedOffset;
                        boolean z10 = top2 > i13 && top2 < this.collapsedOffset;
                        if (!(this.mPressDownState == 6 && z10) && Math.abs(top2 - i13) < Math.abs(top2 - this.collapsedOffset)) {
                            i10 = this.halfExpandedOffset;
                            i11 = 6;
                        } else {
                            i10 = this.collapsedOffset;
                        }
                    }
                    i11 = 4;
                }
            } else if (this.fitToContents) {
                i10 = this.fitToContentsOffset;
            } else {
                int top3 = v10.getTop();
                int i14 = this.halfExpandedOffset;
                if (top3 > i14) {
                    i11 = 6;
                    i10 = i14;
                } else {
                    i10 = this.expandedOffset;
                }
            }
            startSettlingAnimation(v10, i11, i10, false);
            this.nestedScrolled = false;
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, v.b
    public boolean onTouchEvent(CoordinatorLayout coordinatorLayout, V v10, MotionEvent motionEvent) {
        if (!v10.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.state == 1 && actionMasked == 0) {
            return true;
        }
        COUIViewDragHelper cOUIViewDragHelper = this.viewDragHelper;
        if (cOUIViewDragHelper != null) {
            try {
                cOUIViewDragHelper.processTouchEvent(motionEvent);
            } catch (Exception e10) {
                e10.printStackTrace();
                return true;
            }
        }
        if (actionMasked == 0) {
            reset();
        }
        if (this.velocityTracker == null) {
            this.velocityTracker = VelocityTracker.obtain();
        }
        this.velocityTracker.addMovement(motionEvent);
        this.mYVelocity = getYVelocity();
        if (actionMasked == 2 && !this.ignoreEvents && this.viewDragHelper != null && Math.abs(this.initialY - motionEvent.getY()) > this.viewDragHelper.getTouchSlop()) {
            this.viewDragHelper.captureChildView(v10, motionEvent.getPointerId(v5.f.e(motionEvent, motionEvent.getActionIndex())));
        }
        return !this.ignoreEvents;
    }

    public void removeBottomSheetCallback(COUIBottomSheetCallback cOUIBottomSheetCallback) {
        this.callbacks.remove(cOUIBottomSheetCallback);
    }

    @Deprecated
    public void setBottomSheetCallback(COUIBottomSheetCallback cOUIBottomSheetCallback) {
        if (DEBUG) {
            Log.w(TAG, "BottomSheetBehavior now supports multiple callbacks. `setBottomSheetCallback()` removes all existing callbacks, including ones set internally by library authors, which may result in unintended behavior. This may change in the future. Please use `addBottomSheetCallback()` and `removeBottomSheetCallback()` instead to set your own callbacks.");
        }
        this.callbacks.clear();
        if (cOUIBottomSheetCallback != null) {
            this.callbacks.add(cOUIBottomSheetCallback);
        }
    }

    public void setCanHideKeyboard(boolean z10) {
        this.mCanHideKeyboard = z10;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior
    public void setDraggable(boolean z10) {
        this.draggable = z10;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior
    public void setExpandedOffset(int i7) {
        if (i7 < 0) {
            throw new IllegalArgumentException("offset must be greater than or equal to 0");
        }
        this.expandedOffset = i7;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior
    public void setFitToContents(boolean z10) {
        if (this.fitToContents == z10) {
            return;
        }
        this.fitToContents = z10;
        if (this.viewRef != null) {
            calculateCollapsedOffset();
        }
        setStateInternal((this.fitToContents && this.state == 6) ? 3 : this.state);
        updateAccessibilityActions();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior
    public void setGestureInsetBottomIgnored(boolean z10) {
        this.gestureInsetBottomIgnored = z10;
    }

    public void setGlobalDrag(boolean z10) {
        this.mGlobalDrag = z10;
    }

    public void setHalfExpandOffsetUseParentRootViewHeight(boolean z10) {
        this.mHalfExpandOffsetUseParentRootViewHeight = z10;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior
    public void setHalfExpandedRatio(float f2) {
        if (f2 <= SETTLE_ANIM_SPRING_BOUNCE || f2 >= 1.0f) {
            throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
        }
        this.halfExpandedRatio = f2;
        if (this.viewRef != null) {
            calculateHalfExpandedOffset();
        }
    }

    public void setHeightChangeAnim(boolean z10) {
        WeakReference<V> weakReference;
        this.mStartHeightChangeAnim = z10;
        if (z10) {
            if (this.mCurrentHeightChangeAnimToken == Integer.MAX_VALUE) {
                this.mCurrentHeightChangeAnimToken = 0;
                this.mRunningHeightChangeAnimToken = -1;
            }
            this.mCurrentHeightChangeAnimToken++;
        }
        if (z10 && isPanelCenterDisplay() && (weakReference = this.viewRef) != null && (weakReference.get() instanceof COUIPanelPercentFrameLayout)) {
            ((COUIPanelPercentFrameLayout) this.viewRef.get()).updateClipToOutline(true);
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior
    @SuppressLint({"WrongConstant"})
    public void setHideable(boolean z10) {
        if (this.hideable != z10) {
            this.hideable = z10;
            if (!z10 && this.state == 5) {
                setPanelState(4);
            }
            updateAccessibilityActions();
        }
    }

    public void setIsHandlePanel(boolean z10) {
        this.mIsHandlePanel = z10;
    }

    public void setIsInTinyScreen(boolean z10) {
        this.mIsInTinyScreen = z10;
    }

    public void setIsNestedScrollingCheckEnabled(boolean z10) {
        this.mIsNestedScrollingCheckEnabled = z10;
    }

    public void setLayoutAtMaxHeight(boolean z10) {
        this.mLayoutAtMaxHeight = z10;
    }

    public void setOnNestedScrollingChild(OnNestedScrollingChild onNestedScrollingChild) {
        this.mOnNestedScrollingChild = onNestedScrollingChild;
    }

    public void setOnPanelHeightChangeAnimListener(OnPanelHeightChangeAnimListener onPanelHeightChangeAnimListener) {
        this.mPanelHeightChangeAnimListener = onPanelHeightChangeAnimListener;
    }

    public void setPanelDragListener(COUIPanelDragListener cOUIPanelDragListener) {
        this.mCOUIPanelDragListener = cOUIPanelDragListener;
    }

    public void setPanelPaddingBottom(int i7) {
        this.mPanelPaddingBottom = i7;
    }

    public void setPanelPeekHeight(int i7) {
        setPanelPeekHeight(i7, false);
    }

    public void setPanelSkipCollapsed(boolean z10) {
        this.skipCollapsed = z10;
    }

    public void setPanelState(int i7) {
        if (i7 == this.state) {
            return;
        }
        if (this.viewRef != null) {
            settleToStatePendingLayout(i7);
            return;
        }
        if (i7 == 4 || i7 == 3 || i7 == 6 || (this.hideable && i7 == 5)) {
            this.state = i7;
        }
    }

    public void setPullUpListener(COUIPanelPullUpListener cOUIPanelPullUpListener) {
        this.mPullUpListener = cOUIPanelPullUpListener;
    }

    public void setPullUpToDismissPanelListener(PullUpToDismissPanelListener pullUpToDismissPanelListener) {
        this.mPullUpToDismissPanelListener = pullUpToDismissPanelListener;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior
    public void setSaveFlags(int i7) {
        this.saveFlags = i7;
    }

    public void setStateInternal(int i7) {
        V v10;
        if (this.state == i7) {
            return;
        }
        this.state = i7;
        WeakReference<V> weakReference = this.viewRef;
        if (weakReference == null || (v10 = weakReference.get()) == null) {
            return;
        }
        if (i7 == 3) {
            updateImportantForAccessibility(true);
        } else if (i7 == 6 || i7 == 5 || i7 == 4) {
            updateImportantForAccessibility(false);
        }
        updateDrawableForTargetState(i7);
        for (int i10 = 0; i10 < this.callbacks.size(); i10++) {
            this.callbacks.get(i10).onStateChanged(v10, i7);
        }
        updateAccessibilityActions();
    }

    public void setUpdateImportantForAccessibilityOnSiblings(boolean z10) {
        this.updateImportantForAccessibilityOnSiblings = z10;
    }

    public void settleToState(View view, int i7) {
        int expandedOffset;
        int i10;
        if (i7 == 4) {
            expandedOffset = this.collapsedOffset;
        } else if (i7 == 6) {
            expandedOffset = this.halfExpandedOffset;
            if (this.fitToContents && expandedOffset <= (i10 = this.fitToContentsOffset)) {
                i7 = 3;
                expandedOffset = i10;
            }
        } else if (i7 == 3) {
            expandedOffset = getExpandedOffset();
        } else {
            if (!this.hideable || i7 != 5) {
                throw new IllegalArgumentException(okio.a.f(i7, "Illegal state argument: "));
            }
            expandedOffset = this.parentRootViewHeight;
        }
        startSettlingAnimation(view, i7, expandedOffset, false);
    }

    public boolean shouldHide(View view, float f2) {
        if (this.skipCollapsed) {
            return true;
        }
        if (view.getTop() < this.collapsedOffset) {
            return false;
        }
        return Math.abs(((f2 * HIDE_FRICTION) + ((float) view.getTop())) - ((float) this.collapsedOffset)) / ((float) calculatePeekHeight()) > 0.5f;
    }

    public void startSettleRunnable(View view, int i7, int i10) {
        if (this.mPanelHeightChangeAnim == null) {
            createPanelHeightChangeAnim();
        }
        if (i7 == 5) {
            float top = this.parentHeight - view.getTop();
            float f2 = this.parentHeight;
            float f10 = SETTLE_ANIM_SPRING_BOUNCE;
            if (top > SETTLE_ANIM_SPRING_BOUNCE && f2 != SETTLE_ANIM_SPRING_BOUNCE) {
                f10 = top / f2;
            }
            this.mPanelHeightSpringForce.b((0.19f * f10) + 0.18f);
        } else {
            this.mPanelHeightSpringForce.b(0.4f);
        }
        if (this.mPanelHeightChangeAnim.f10770h) {
            this.mSettleTargetState = i7;
            return;
        }
        this.mSettleTargetState = i7;
        COUIViewDragHelper cOUIViewDragHelper = this.viewDragHelper;
        if (cOUIViewDragHelper == null || cOUIViewDragHelper.getCapturedView() == null || this.viewDragHelper.getViewDragState() != 2) {
            setStateInternal(this.mSettleTargetState);
            return;
        }
        setShakeHandMovingDirection(this.mYVelocity);
        int top2 = this.viewDragHelper.getCapturedView().getTop();
        this.mStartTopValue = top2;
        this.mPanelHeightChangeAnim.j(top2);
        h hVar = this.mPanelHeightChangeAnim;
        hVar.f10766c = this.mYVelocity;
        hVar.k(i10);
    }

    public void startSettlingAnimation(View view, int i7, int i10, boolean z10) {
        COUIBottomSheetBehavior<V> cOUIBottomSheetBehavior;
        if ((z10 && getState() == 1) ? this.viewDragHelper.settleCapturedViewAt(view.getLeft(), i10) : this.viewDragHelper.smoothSlideViewTo(view, view.getLeft(), i10)) {
            setStateInternal(2);
            updateDrawableForTargetState(i7);
            getYVelocity();
            if (!this.mIsInTinyScreen) {
                cOUIBottomSheetBehavior = this;
                if (i7 == 5 && cOUIBottomSheetBehavior.isImeVisible(view) && cOUIBottomSheetBehavior.isInFreeFormModeWindowMode()) {
                    i10 += v5.f.h(cOUIBottomSheetBehavior.mContext);
                }
                cOUIBottomSheetBehavior.startSettleRunnable(view, i7, i10);
            } else if (i7 == 5) {
                cOUIBottomSheetBehavior = this;
                cOUIBottomSheetBehavior.startPanelTranslateAnimation(view, 0, this.mContext.getResources().getDimensionPixelOffset(com.support.panel.R$dimen.coui_panel_max_height_tiny_screen), DEFAULT_TRANSLATE_HIDING_ANIMATOR_DURATION, new x3.b(3));
            } else {
                cOUIBottomSheetBehavior = this;
                cOUIBottomSheetBehavior.startSettleRunnable(view, i7, i10);
            }
            cOUIBottomSheetBehavior.mTargetState = i7;
        } else {
            cOUIBottomSheetBehavior = this;
            cOUIBottomSheetBehavior.setStateInternal(i7);
        }
        PullUpToDismissPanelListener pullUpToDismissPanelListener = cOUIBottomSheetBehavior.mPullUpToDismissPanelListener;
        if (pullUpToDismissPanelListener == null || i7 != 5) {
            return;
        }
        pullUpToDismissPanelListener.onPullUpDismiss();
    }

    public void stopSettlingAnimationIfRunning() {
        h hVar = this.mPanelHeightChangeAnim;
        if (hVar == null || !hVar.f10770h) {
            return;
        }
        hVar.c();
    }

    private void createMaterialShapeDrawable(Context context, AttributeSet attributeSet, boolean z10, ColorStateList colorStateList) {
        if (this.shapeThemingEnabled) {
            this.shapeAppearanceModelDefault = m.b(context, attributeSet, R$attr.bottomSheetStyle, DEF_STYLE_RES).a();
            w6.h hVar = new w6.h(this.shapeAppearanceModelDefault);
            this.materialShapeDrawable = hVar;
            hVar.j(context);
            if (z10 && colorStateList != null) {
                this.materialShapeDrawable.l(colorStateList);
                return;
            }
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(R.attr.colorBackground, typedValue, true);
            this.materialShapeDrawable.setTint(typedValue.data);
        }
    }

    private void setPanelPeekHeight(int i7, boolean z10) {
        V v10;
        if (i7 == -1) {
            if (this.peekHeightAuto) {
                return;
            } else {
                this.peekHeightAuto = true;
            }
        } else {
            if (!this.peekHeightAuto && this.peekHeight == i7) {
                return;
            }
            this.peekHeightAuto = false;
            this.peekHeight = Math.max(0, i7);
        }
        if (this.viewRef != null) {
            calculateCollapsedOffset();
            if (this.state != 4 || (v10 = this.viewRef.get()) == null) {
                return;
            }
            if (z10) {
                settleToStatePendingLayout(this.state);
            } else {
                v10.requestLayout();
            }
        }
    }
}
