package com.oplus.systemui.plugins.shared.template.component.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.r8.C0448p5;
import com.oplus.systemui.plugins.r8.H4;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class IconLabelView extends LinearLayout {
    public static final int v = Color.parseColor("#80000000");
    public Shape b;
    public float c;
    public boolean d;
    public boolean e;
    public com.heytap.log.util.e f;
    public final CustomLottieView g;
    public final ContentSwitchView h;
    public C0448p5 i;
    public final CustomLottieView j;
    public final InterfaceC0206ge k;
    public boolean l;
    public State m;
    public int n;
    public IconPosition o;
    public int p;
    public int q;
    public com.oplus.systemui.plugins.shared.template.action.c r;
    public final b s;
    public final H4 t;
    public boolean u;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class IconPosition {
        public static final IconPosition b;
        public static final IconPosition c;
        public static final IconPosition d;
        public static final IconPosition e;
        public static final /* synthetic */ IconPosition[] f;

        static {
            IconPosition iconPosition = new IconPosition("LEFT", 0);
            b = iconPosition;
            IconPosition iconPosition2 = new IconPosition("RIGHT", 1);
            c = iconPosition2;
            IconPosition iconPosition3 = new IconPosition("TOP", 2);
            d = iconPosition3;
            IconPosition iconPosition4 = new IconPosition("BOTTOM", 3);
            e = iconPosition4;
            IconPosition[] iconPositionArr = {iconPosition, iconPosition2, iconPosition3, iconPosition4};
            f = iconPositionArr;
            kotlin.enums.a.a(iconPositionArr);
        }

        public static IconPosition valueOf(String str) {
            return (IconPosition) Enum.valueOf(IconPosition.class, str);
        }

        public static IconPosition[] values() {
            return (IconPosition[]) f.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Shape {
        public static final Shape b;
        public static final Shape c;
        public static final Shape d;
        public static final /* synthetic */ Shape[] e;

        static {
            Shape shape = new Shape("NONE", 0);
            b = shape;
            Shape shape2 = new Shape("CIRCLE", 1);
            c = shape2;
            Shape shape3 = new Shape("ROUND_RECT", 2);
            d = shape3;
            Shape[] shapeArr = {shape, shape2, shape3};
            e = shapeArr;
            kotlin.enums.a.a(shapeArr);
        }

        public static Shape valueOf(String str) {
            return (Shape) Enum.valueOf(Shape.class, str);
        }

        public static Shape[] values() {
            return (Shape[]) e.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class State {
        public static final State b;
        public static final State c;
        public static final State d;
        public static final State e;
        public static final /* synthetic */ State[] f;

        static {
            State state = new State("ON", 0);
            b = state;
            State state2 = new State("OFF", 1);
            c = state2;
            State state3 = new State("DISABLED", 2);
            d = state3;
            State state4 = new State("DEFAULT", 3);
            e = state4;
            State[] stateArr = {state, state2, state3, state4};
            f = stateArr;
            kotlin.enums.a.a(stateArr);
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public static State[] values() {
            return (State[]) f.clone();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IconLabelView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final GradientDrawable getDimOverlay() {
        return (GradientDrawable) this.k.getValue();
    }

    private final boolean getEnableFeedback() {
        if (this.m != State.d) {
            return this.u;
        }
        return false;
    }

    private final void setupAttributes(AttributeSet attributeSet) {
        IconPosition iconPosition;
        State state;
        Shape shape;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int[] IconLabelView = com.oplus.systemui.plugins.shared.a.d;
        Intrinsics.checkNotNullExpressionValue(IconLabelView, "IconLabelView");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, IconLabelView, 0, 0);
        setIconLabelViewClickable(typedArrayObtainStyledAttributes.getBoolean(6, false));
        int i = typedArrayObtainStyledAttributes.getInt(2, 0);
        if (i == 1) {
            iconPosition = IconPosition.c;
        } else if (i != 2) {
            iconPosition = i != 3 ? IconPosition.b : IconPosition.e;
        } else {
            iconPosition = IconPosition.d;
        }
        this.o = iconPosition;
        typedArrayObtainStyledAttributes.getDimensionPixelSize(4, -2);
        typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -2);
        this.n = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        int i2 = typedArrayObtainStyledAttributes.getInt(5, 1);
        if (i2 != 0) {
            state = i2 != 2 ? State.c : State.d;
        } else {
            state = State.b;
        }
        this.m = state;
        this.q = typedArrayObtainStyledAttributes.getResourceId(8, 0);
        int i3 = typedArrayObtainStyledAttributes.getInt(9, 0);
        if (i3 != 1) {
            shape = i3 != 2 ? Shape.c : Shape.d;
        } else {
            shape = Shape.b;
        }
        this.b = shape;
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void a() {
        GradientDrawable dimOverlay;
        if (this.d && this.m != State.d && !this.l && this.e) {
            com.heytap.log.util.e eVar = this.f;
            if (eVar == null) {
                eVar = new com.heytap.log.util.e(this);
                this.f = eVar;
            }
            eVar.b(true, this.b == Shape.c);
            return;
        }
        com.heytap.log.util.e eVar2 = this.f;
        if (eVar2 != null) {
            eVar2.b(false, true);
        }
        if (this.l && this.e) {
            dimOverlay = getDimOverlay();
            int iOrdinal = this.b.ordinal();
            if (iOrdinal == 0) {
                dimOverlay.setShape(0);
                dimOverlay.setCornerRadius(this.c);
            } else if (iOrdinal != 1) {
                if (iOrdinal != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                dimOverlay.setShape(0);
                dimOverlay.setCornerRadius(this.c);
            } else {
                dimOverlay.setShape(1);
            }
        } else {
            dimOverlay = null;
        }
        setForeground(dimOverlay);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0019  */
    public final void b() {
        int i;
        int iOrdinal = this.o.ordinal();
        if (iOrdinal != 0) {
            i = 1;
            if (iOrdinal == 1) {
                i = 0;
            } else if (iOrdinal != 2 && iOrdinal != 3) {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            i = 0;
        }
        setOrientation(i);
        setGravity(17);
        ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        View view = this.g;
        view.setLayoutParams(layoutParams);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        ContentSwitchView contentSwitchView = this.h;
        contentSwitchView.setLayoutParams(layoutParams2);
        contentSwitchView.getCurrentView().setGravity(17);
        contentSwitchView.getTargetView().setGravity(17);
        contentSwitchView.getCurrentView().setIncludeFontPadding(false);
        contentSwitchView.getTargetView().setIncludeFontPadding(false);
        if (this.q != 0) {
            contentSwitchView.getCurrentView().setTextAppearance(this.q);
            contentSwitchView.getTargetView().setTextAppearance(this.q);
        }
        setIconMargin(this.n);
        addView(this.j);
        IconPosition iconPosition = this.o;
        if (iconPosition == IconPosition.c || iconPosition == IconPosition.e) {
            addView(contentSwitchView);
            addView(view);
        } else {
            addView(view);
            addView(contentSwitchView);
        }
    }

    public final CustomLottieView getBgView() {
        return this.j;
    }

    public final State getCurrentState() {
        return this.m;
    }

    public final CustomLottieView getIconView() {
        return this.g;
    }

    public final C0448p5 getOrCreateSwitch() {
        if (this.i == null) {
            C0448p5 c0448p5 = new C0448p5(new ContextThemeWrapper(getContext(), R.style.Theme_COUI_Dark));
            addView(c0448p5);
            this.i = c0448p5;
        }
        C0448p5 c0448p6 = this.i;
        Intrinsics.checkNotNull(c0448p6);
        return c0448p6;
    }

    public final C0448p5 getSwitch() {
        return this.i;
    }

    public final ContentSwitchView getTextView() {
        return this.h;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.p != Integer.MAX_VALUE) {
            int mode = View.MeasureSpec.getMode(i);
            int size = View.MeasureSpec.getSize(i);
            int i3 = this.p;
            if (size > i3) {
                size = i3;
            }
            i = View.MeasureSpec.makeMeasureSpec(size, mode);
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (isClickable()) {
            Integer numValueOf = motionEvent != null ? Integer.valueOf(motionEvent.getAction()) : null;
            H4 h4 = this.t;
            if (numValueOf != null && numValueOf.intValue() == 0) {
                if (getEnableFeedback()) {
                    h4.j(true);
                }
            } else if (((numValueOf != null && numValueOf.intValue() == 1) || (numValueOf != null && numValueOf.intValue() == 3)) && getEnableFeedback()) {
                h4.j(false);
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public final void setColorLabelBackground(int i) {
        setBackground(null);
        a();
        setBackgroundColor(i);
    }

    public final void setCornerRadius(float f) {
        this.c = f;
        invalidate();
    }

    public final void setDimEnabled(boolean z) {
        this.l = z;
        a();
    }

    public final void setEnableStrokeLight(boolean z) {
        this.d = z;
        a();
    }

    public final void setIconLabelViewClickable(boolean z) {
        setOnClickListener(z ? this.s : null);
        setClickable(z);
    }

    public final void setIconMargin(int i) {
        this.n = i;
        ViewGroup.LayoutParams layoutParams = this.g.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        layoutParams2.setMarginStart(0);
        layoutParams2.setMarginEnd(0);
        layoutParams2.topMargin = 0;
        layoutParams2.bottomMargin = 0;
        int iOrdinal = this.o.ordinal();
        if (iOrdinal == 0) {
            layoutParams2.setMarginEnd(this.n);
        } else if (iOrdinal == 1) {
            layoutParams2.setMarginStart(this.n);
        } else if (iOrdinal == 2) {
            layoutParams2.bottomMargin = this.n;
        } else {
            if (iOrdinal != 3) {
                throw new NoWhenBranchMatchedException();
            }
            layoutParams2.topMargin = this.n;
        }
        ViewGroup.LayoutParams layoutParams3 = this.h.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) layoutParams3;
        layoutParams4.setMarginStart(0);
        layoutParams4.setMarginEnd(0);
        layoutParams4.topMargin = 0;
        layoutParams4.bottomMargin = 0;
        requestLayout();
        invalidate();
    }

    public final void setIconPosition(IconPosition position) {
        Intrinsics.checkNotNullParameter(position, "position");
        if (this.o != position) {
            this.o = position;
            removeAllViews();
            b();
            requestLayout();
            invalidate();
        }
    }

    public final void setIsButton(boolean z) {
        this.e = z;
        a();
    }

    public final void setMaxWidth(int i) {
        if (this.p != i) {
            this.p = i;
            requestLayout();
        }
    }

    public final void setOnStateChangeListener(e listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    public final void setOnViewClickListener(com.oplus.systemui.plugins.shared.template.action.c cVar) {
        this.r = cVar;
    }

    public final void setState(State state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (this.m != state) {
            this.m = state;
            setEnabled(state != State.d);
            a();
        }
    }

    public final void setViewMode(boolean z) {
        this.u = !z;
        ContentSwitchView contentSwitchView = this.h;
        CustomLottieView customLottieView = this.g;
        if (!z) {
            customLottieView.setVisibility(0);
            contentSwitchView.setVisibility(0);
            C0448p5 c0448p5 = this.i;
            if (c0448p5 != null) {
                c0448p5.setVisibility(8);
                return;
            }
            return;
        }
        setBackground(null);
        setMinimumWidth(0);
        setPaddingRelative(0, 0, 0, 0);
        customLottieView.setVisibility(8);
        contentSwitchView.setVisibility(8);
        C0448p5 c0448p6 = this.i;
        if (c0448p6 != null) {
            c0448p6.setVisibility(0);
        }
    }

    public final void setViewShape(Shape shape) {
        Intrinsics.checkNotNullParameter(shape, "shape");
        this.b = shape;
        setOutlineProvider(new f(this));
        setClipToOutline(this.b != Shape.b);
        a();
        invalidate();
    }

    public final void setViewSize(Integer num) {
        if (num != null) {
            int iIntValue = num.intValue();
            getLayoutParams().width = iIntValue;
            getLayoutParams().height = iIntValue;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public IconLabelView(Context context, AttributeSet attributeSet, int i) {
        AttributeSet attributeSet2 = null;
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        Shape shape = Shape.b;
        this.b = shape;
        int i2 = 6;
        this.g = new CustomLottieView(context, attributeSet2, i2, 0 == true ? 1 : 0);
        this.h = new ContentSwitchView(context, null, 6);
        CustomLottieView customLottieView = new CustomLottieView(context, attributeSet2, i2, 0 == true ? 1 : 0);
        customLottieView.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        customLottieView.setScaleType(ImageView.ScaleType.FIT_XY);
        customLottieView.setVisibility(8);
        customLottieView.setClickable(false);
        customLottieView.setFocusable(false);
        this.j = customLottieView;
        this.k = kotlin.a.b(new com.oplus.systemui.plugins.seedling.notification.rule.c(20));
        this.m = State.e;
        this.o = IconPosition.b;
        this.p = IntCompanionObject.MAX_VALUE;
        this.s = new b(1, this);
        this.t = new H4(this);
        this.u = true;
        setupAttributes(attributeSet);
        b();
        setOutlineProvider(new f(this));
        setClipToOutline(this.b != shape);
    }
}
