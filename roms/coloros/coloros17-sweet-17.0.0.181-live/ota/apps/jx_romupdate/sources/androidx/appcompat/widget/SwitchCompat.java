package androidx.appcompat.widget;

import android.R;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import defpackage.ac;
import defpackage.cf;
import defpackage.d6;
import defpackage.mg;
import defpackage.ng;
import defpackage.o2;
import defpackage.qe;
import defpackage.t1;
import defpackage.ue;
import defpackage.wg;
import defpackage.y2;
import java.util.WeakHashMap;
import org.apache.commons.compress.archivers.tar.TarArchiveEntry;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class SwitchCompat extends CompoundButton {
    public static final qe M = new qe(Float.class, "thumbPos");
    public static final int[] N = {R.attr.state_checked};
    public int A;
    public int B;
    public int C;
    public int D;
    public int E;
    public final TextPaint F;
    public final ColorStateList G;
    public StaticLayout H;
    public StaticLayout I;
    public final t1 J;
    public ObjectAnimator K;
    public final Rect L;
    public final Drawable a;
    public final ColorStateList b;
    public final PorterDuff.Mode c;
    public final boolean d;
    public final boolean e;
    public final Drawable f;
    public final ColorStateList g;
    public final PorterDuff.Mode h;
    public final boolean i;
    public final boolean j;
    public final int k;
    public final int l;
    public final int m;
    public final boolean n;
    public final CharSequence o;
    public final CharSequence p;
    public final boolean q;
    public int r;
    public final int s;
    public float t;
    public float u;
    public final VelocityTracker v;
    public final int w;
    public float x;
    public int y;
    public int z;

    /* JADX WARN: Code duplicated, block: B:61:0x0165  */
    public SwitchCompat(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        ColorStateList colorStateList;
        Typeface typeface;
        int resourceId;
        super(context, attributeSet, i);
        this.b = null;
        this.c = null;
        this.d = false;
        this.e = false;
        this.g = null;
        this.h = null;
        this.i = false;
        this.j = false;
        this.v = VelocityTracker.obtain();
        this.L = new Rect();
        ue.a(this, getContext());
        TextPaint textPaint = new TextPaint(1);
        this.F = textPaint;
        textPaint.density = getResources().getDisplayMetrics().density;
        int[] iArr = ac.x;
        cf cfVarE = cf.e(context, attributeSet, iArr, i);
        TypedArray typedArray = cfVarE.b;
        WeakHashMap weakHashMap = ng.a;
        mg.a(this, context, iArr, attributeSet, typedArray, i, 0);
        Drawable drawableB = cfVarE.b(2);
        this.a = drawableB;
        if (drawableB != null) {
            drawableB.setCallback(this);
        }
        Drawable drawableB2 = cfVarE.b(11);
        this.f = drawableB2;
        if (drawableB2 != null) {
            drawableB2.setCallback(this);
        }
        this.o = typedArray.getText(0);
        this.p = typedArray.getText(1);
        this.q = typedArray.getBoolean(3, true);
        this.k = typedArray.getDimensionPixelSize(8, 0);
        this.l = typedArray.getDimensionPixelSize(5, 0);
        this.m = typedArray.getDimensionPixelSize(6, 0);
        this.n = typedArray.getBoolean(4, false);
        ColorStateList colorStateListA = cfVarE.a(9);
        if (colorStateListA != null) {
            this.b = colorStateListA;
            this.d = true;
        }
        PorterDuff.Mode modeC = d6.c(typedArray.getInt(10, -1), null);
        if (modeC != null) {
            this.c = modeC;
            this.e = true;
        }
        boolean z = this.d;
        if (z || this.e) {
            boolean z2 = this.e;
            Drawable drawable = this.a;
            if (drawable != null && (z || z2)) {
                Drawable drawableMutate = drawable.mutate();
                this.a = drawableMutate;
                if (z) {
                    drawableMutate.setTintList(this.b);
                }
                if (z2) {
                    this.a.setTintMode(this.c);
                }
                if (this.a.isStateful()) {
                    this.a.setState(getDrawableState());
                }
            }
        }
        ColorStateList colorStateListA2 = cfVarE.a(12);
        if (colorStateListA2 != null) {
            this.g = colorStateListA2;
            this.i = true;
        }
        PorterDuff.Mode modeC2 = d6.c(typedArray.getInt(13, -1), null);
        if (modeC2 != null) {
            this.h = modeC2;
            this.j = true;
        }
        boolean z3 = this.i;
        if (z3 || this.j) {
            boolean z4 = this.j;
            Drawable drawable2 = this.f;
            if (drawable2 != null && (z3 || z4)) {
                Drawable drawableMutate2 = drawable2.mutate();
                this.f = drawableMutate2;
                if (z3) {
                    drawableMutate2.setTintList(this.g);
                }
                if (z4) {
                    this.f.setTintMode(this.h);
                }
                if (this.f.isStateful()) {
                    this.f.setState(getDrawableState());
                }
            }
        }
        int resourceId2 = typedArray.getResourceId(7, 0);
        if (resourceId2 != 0) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(resourceId2, ac.y);
            if (typedArrayObtainStyledAttributes.hasValue(3) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(3, 0)) != 0) {
                int i2 = o2.a;
                colorStateList = context.getColorStateList(resourceId);
                colorStateList = colorStateList == null ? typedArrayObtainStyledAttributes.getColorStateList(3) : colorStateList;
            }
            if (colorStateList != null) {
                this.G = colorStateList;
            } else {
                this.G = getTextColors();
            }
            int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
            if (dimensionPixelSize != 0) {
                float f = dimensionPixelSize;
                if (f != textPaint.getTextSize()) {
                    textPaint.setTextSize(f);
                    requestLayout();
                }
            }
            int i3 = typedArrayObtainStyledAttributes.getInt(1, -1);
            int i4 = typedArrayObtainStyledAttributes.getInt(2, -1);
            if (i3 == 1) {
                typeface = Typeface.SANS_SERIF;
            } else if (i3 != 2) {
                typeface = i3 != 3 ? null : Typeface.MONOSPACE;
            } else {
                typeface = Typeface.SERIF;
            }
            if (i4 > 0) {
                Typeface typefaceDefaultFromStyle = typeface == null ? Typeface.defaultFromStyle(i4) : Typeface.create(typeface, i4);
                c(typefaceDefaultFromStyle);
                int i5 = (~(typefaceDefaultFromStyle != null ? typefaceDefaultFromStyle.getStyle() : 0)) & i4;
                textPaint.setFakeBoldText((i5 & 1) != 0);
                textPaint.setTextSkewX((2 & i5) != 0 ? -0.25f : 0.0f);
            } else {
                textPaint.setFakeBoldText(false);
                textPaint.setTextSkewX(0.0f);
                c(typeface);
            }
            if (typedArrayObtainStyledAttributes.getBoolean(14, false)) {
                Context context2 = getContext();
                t1 t1Var = new t1();
                t1Var.a = context2.getResources().getConfiguration().locale;
                this.J = t1Var;
            } else {
                this.J = null;
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        new y2(this).d(attributeSet, i);
        cfVarE.f();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.s = viewConfiguration.getScaledTouchSlop();
        this.w = viewConfiguration.getScaledMinimumFlingVelocity();
        refreshDrawableState();
        setChecked(isChecked());
    }

    public final int a() {
        Drawable drawable = this.f;
        if (drawable == null) {
            return 0;
        }
        Rect rect = this.L;
        drawable.getPadding(rect);
        Drawable drawable2 = this.a;
        Rect rectB = drawable2 != null ? d6.b(drawable2) : d6.a;
        return ((((this.y - this.A) - rect.left) - rect.right) - rectB.left) - rectB.right;
    }

    public final StaticLayout b(CharSequence charSequence) {
        t1 t1Var = this.J;
        if (t1Var != null) {
            charSequence = t1Var.getTransformation(charSequence, this);
        }
        CharSequence charSequence2 = charSequence;
        TextPaint textPaint = this.F;
        return new StaticLayout(charSequence2, textPaint, charSequence2 != null ? (int) Math.ceil(Layout.getDesiredWidth(charSequence2, textPaint)) : 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
    }

    public final void c(Typeface typeface) {
        TextPaint textPaint = this.F;
        if ((textPaint.getTypeface() == null || textPaint.getTypeface().equals(typeface)) && (textPaint.getTypeface() != null || typeface == null)) {
            return;
        }
        textPaint.setTypeface(typeface);
        requestLayout();
        invalidate();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int i;
        int i2;
        int i3 = this.B;
        int i4 = this.C;
        int i5 = this.D;
        int i6 = this.E;
        boolean zA = wg.a(this);
        float f = this.x;
        if (zA) {
            f = 1.0f - f;
        }
        int iA = ((int) ((f * a()) + 0.5f)) + i3;
        Drawable drawable = this.a;
        Rect rectB = drawable != null ? d6.b(drawable) : d6.a;
        Drawable drawable2 = this.f;
        Rect rect = this.L;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            int i7 = rect.left;
            iA += i7;
            if (rectB != null) {
                int i8 = rectB.left;
                if (i8 > i7) {
                    i3 += i8 - i7;
                }
                int i9 = rectB.top;
                int i10 = rect.top;
                i = i9 > i10 ? (i9 - i10) + i4 : i4;
                int i11 = rectB.right;
                int i12 = rect.right;
                if (i11 > i12) {
                    i5 -= i11 - i12;
                }
                int i13 = rectB.bottom;
                int i14 = rect.bottom;
                if (i13 > i14) {
                    i2 = i6 - (i13 - i14);
                }
                drawable2.setBounds(i3, i, i5, i2);
            } else {
                i = i4;
            }
            i2 = i6;
            drawable2.setBounds(i3, i, i5, i2);
        }
        if (drawable != null) {
            drawable.getPadding(rect);
            int i15 = iA - rect.left;
            int i16 = iA + this.A + rect.right;
            drawable.setBounds(i15, i4, i16, i6);
            Drawable background = getBackground();
            if (background != null) {
                background.setHotspotBounds(i15, i4, i16, i6);
            }
        }
        super.draw(canvas);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableHotspotChanged(float f, float f2) {
        super.drawableHotspotChanged(f, f2);
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.setHotspot(f, f2);
        }
        Drawable drawable2 = this.f;
        if (drawable2 != null) {
            drawable2.setHotspot(f, f2);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.a;
        boolean state = (drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState);
        Drawable drawable2 = this.f;
        if (drawable2 != null && drawable2.isStateful()) {
            state |= drawable2.setState(drawableState);
        }
        if (state) {
            invalidate();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public final int getCompoundPaddingLeft() {
        if (!wg.a(this)) {
            return super.getCompoundPaddingLeft();
        }
        int compoundPaddingLeft = super.getCompoundPaddingLeft() + this.y;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingLeft + this.m : compoundPaddingLeft;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public final int getCompoundPaddingRight() {
        if (wg.a(this)) {
            return super.getCompoundPaddingRight();
        }
        int compoundPaddingRight = super.getCompoundPaddingRight() + this.y;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingRight + this.m : compoundPaddingRight;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        ObjectAnimator objectAnimator = this.K;
        if (objectAnimator == null || !objectAnimator.isStarted()) {
            return;
        }
        this.K.end();
        this.K = null;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 1);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, N);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        int width;
        super.onDraw(canvas);
        Rect rect = this.L;
        Drawable drawable = this.f;
        if (drawable != null) {
            drawable.getPadding(rect);
        } else {
            rect.setEmpty();
        }
        int i = this.C;
        int i2 = this.E;
        int i3 = i + rect.top;
        int i4 = i2 - rect.bottom;
        Drawable drawable2 = this.a;
        if (drawable != null) {
            if (!this.n || drawable2 == null) {
                drawable.draw(canvas);
            } else {
                Rect rectB = d6.b(drawable2);
                drawable2.copyBounds(rect);
                rect.left += rectB.left;
                rect.right -= rectB.right;
                int iSave = canvas.save();
                canvas.clipRect(rect, Region.Op.DIFFERENCE);
                drawable.draw(canvas);
                canvas.restoreToCount(iSave);
            }
        }
        int iSave2 = canvas.save();
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        StaticLayout staticLayout = this.x > 0.5f ? this.H : this.I;
        if (staticLayout != null) {
            int[] drawableState = getDrawableState();
            TextPaint textPaint = this.F;
            ColorStateList colorStateList = this.G;
            if (colorStateList != null) {
                textPaint.setColor(colorStateList.getColorForState(drawableState, 0));
            }
            textPaint.drawableState = drawableState;
            if (drawable2 != null) {
                Rect bounds = drawable2.getBounds();
                width = bounds.left + bounds.right;
            } else {
                width = getWidth();
            }
            canvas.translate((width / 2) - (staticLayout.getWidth() / 2), ((i3 + i4) / 2) - (staticLayout.getHeight() / 2));
            staticLayout.draw(canvas);
        }
        canvas.restoreToCount(iSave2);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("android.widget.Switch");
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Switch");
        CharSequence charSequence = isChecked() ? this.o : this.p;
        if (TextUtils.isEmpty(charSequence)) {
            return;
        }
        CharSequence text = accessibilityNodeInfo.getText();
        if (TextUtils.isEmpty(text)) {
            accessibilityNodeInfo.setText(charSequence);
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(text);
        sb.append(' ');
        sb.append(charSequence);
        accessibilityNodeInfo.setText(sb);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int iMax;
        int width;
        int paddingLeft;
        int height;
        int paddingTop;
        super.onLayout(z, i, i2, i3, i4);
        int iMax2 = 0;
        Drawable drawable = this.a;
        if (drawable != null) {
            Rect rect = this.L;
            Drawable drawable2 = this.f;
            if (drawable2 != null) {
                drawable2.getPadding(rect);
            } else {
                rect.setEmpty();
            }
            Rect rectB = d6.b(drawable);
            iMax = Math.max(0, rectB.left - rect.left);
            iMax2 = Math.max(0, rectB.right - rect.right);
        } else {
            iMax = 0;
        }
        if (wg.a(this)) {
            paddingLeft = getPaddingLeft() + iMax;
            width = ((this.y + paddingLeft) - iMax) - iMax2;
        } else {
            width = (getWidth() - getPaddingRight()) - iMax2;
            paddingLeft = (width - this.y) + iMax + iMax2;
        }
        int gravity = getGravity() & 112;
        if (gravity == 16) {
            int height2 = ((getHeight() + getPaddingTop()) - getPaddingBottom()) / 2;
            int i5 = this.z;
            int i6 = height2 - (i5 / 2);
            height = i5 + i6;
            paddingTop = i6;
        } else if (gravity != 80) {
            paddingTop = getPaddingTop();
            height = this.z + paddingTop;
        } else {
            height = getHeight() - getPaddingBottom();
            paddingTop = height - this.z;
        }
        this.B = paddingLeft;
        this.C = paddingTop;
        this.E = height;
        this.D = width;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        int intrinsicWidth;
        int intrinsicHeight;
        int iMax;
        boolean z = this.q;
        if (z) {
            if (this.H == null) {
                this.H = b(this.o);
            }
            if (this.I == null) {
                this.I = b(this.p);
            }
        }
        Drawable drawable = this.a;
        int intrinsicHeight2 = 0;
        Rect rect = this.L;
        if (drawable != null) {
            drawable.getPadding(rect);
            intrinsicWidth = (drawable.getIntrinsicWidth() - rect.left) - rect.right;
            intrinsicHeight = drawable.getIntrinsicHeight();
        } else {
            intrinsicWidth = 0;
            intrinsicHeight = 0;
        }
        if (z) {
            iMax = (this.k * 2) + Math.max(this.H.getWidth(), this.I.getWidth());
        } else {
            iMax = 0;
        }
        this.A = Math.max(iMax, intrinsicWidth);
        Drawable drawable2 = this.f;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            intrinsicHeight2 = drawable2.getIntrinsicHeight();
        } else {
            rect.setEmpty();
        }
        int iMax2 = rect.left;
        int iMax3 = rect.right;
        if (drawable != null) {
            Rect rectB = d6.b(drawable);
            iMax2 = Math.max(iMax2, rectB.left);
            iMax3 = Math.max(iMax3, rectB.right);
        }
        int iMax4 = Math.max(this.l, (this.A * 2) + iMax2 + iMax3);
        int iMax5 = Math.max(intrinsicHeight2, intrinsicHeight);
        this.y = iMax4;
        this.z = iMax5;
        super.onMeasure(i, i2);
        if (getMeasuredHeight() < iMax5) {
            setMeasuredDimension(getMeasuredWidthAndState(), iMax5);
        }
    }

    @Override // android.view.View
    public final void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        CharSequence charSequence = isChecked() ? this.o : this.p;
        if (charSequence != null) {
            accessibilityEvent.getText().add(charSequence);
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0090  */
    /* JADX WARN: Code duplicated, block: B:42:0x0095  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:64:0x00da  */
    /* JADX WARN: Code duplicated, block: B:66:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:69:0x00f4  */
    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Drawable drawable;
        boolean z;
        boolean zIsChecked;
        boolean z2;
        float f;
        VelocityTracker velocityTracker = this.v;
        velocityTracker.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        float f2 = 1.0f;
        int i = this.s;
        if (actionMasked == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (isEnabled() && (drawable = this.a) != null) {
                boolean zA = wg.a(this);
                float f3 = this.x;
                if (zA) {
                    f3 = 1.0f - f3;
                }
                int iA = (int) ((f3 * a()) + 0.5f);
                Rect rect = this.L;
                drawable.getPadding(rect);
                int i2 = this.C - i;
                int i3 = (this.B + iA) - i;
                int i4 = this.A + i3 + rect.left + rect.right + i;
                int i5 = this.E + i;
                if (x > i3 && x < i4 && y > i2 && y < i5) {
                    this.r = 1;
                    this.t = x;
                    this.u = y;
                }
            }
        } else if (actionMasked == 1) {
            if (this.r == 2) {
                this.r = 0;
                if (motionEvent.getAction() == 1 || !isEnabled()) {
                    z = false;
                } else {
                    z = true;
                }
                zIsChecked = isChecked();
                if (z) {
                    velocityTracker.computeCurrentVelocity(TarArchiveEntry.MILLIS_PER_SECOND);
                    float xVelocity = velocityTracker.getXVelocity();
                    z2 = Math.abs(xVelocity) > ((float) this.w) ? this.x > 0.5f : !(!wg.a(this) ? xVelocity > 0.0f : xVelocity < 0.0f);
                } else {
                    z2 = zIsChecked;
                }
                if (z2 != zIsChecked) {
                    playSoundEffect(0);
                }
                setChecked(z2);
                MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                motionEventObtain.setAction(3);
                super.onTouchEvent(motionEventObtain);
                motionEventObtain.recycle();
                super.onTouchEvent(motionEvent);
                return true;
            }
            this.r = 0;
            velocityTracker.clear();
        } else if (actionMasked == 2) {
            int i6 = this.r;
            if (i6 == 1) {
                float x2 = motionEvent.getX();
                float y2 = motionEvent.getY();
                float f4 = i;
                if (Math.abs(x2 - this.t) > f4 || Math.abs(y2 - this.u) > f4) {
                    this.r = 2;
                    getParent().requestDisallowInterceptTouchEvent(true);
                    this.t = x2;
                    this.u = y2;
                    return true;
                }
            } else if (i6 == 2) {
                float x3 = motionEvent.getX();
                int iA2 = a();
                float f5 = x3 - this.t;
                if (iA2 != 0) {
                    f = f5 / iA2;
                } else {
                    f = f5 > 0.0f ? 1.0f : -1.0f;
                }
                if (wg.a(this)) {
                    f = -f;
                }
                float f6 = this.x;
                float f7 = f + f6;
                if (f7 < 0.0f) {
                    f2 = 0.0f;
                } else if (f7 <= 1.0f) {
                    f2 = f7;
                }
                if (f2 != f6) {
                    this.t = x3;
                    this.x = f2;
                    invalidate();
                }
                return true;
            }
        } else if (actionMasked == 3) {
            if (this.r == 2) {
                this.r = 0;
                if (motionEvent.getAction() == 1) {
                    z = false;
                } else {
                    z = false;
                }
                zIsChecked = isChecked();
                if (z) {
                    velocityTracker.computeCurrentVelocity(TarArchiveEntry.MILLIS_PER_SECOND);
                    float xVelocity2 = velocityTracker.getXVelocity();
                    if (Math.abs(xVelocity2) > ((float) this.w)) {
                    }
                } else {
                    z2 = zIsChecked;
                }
                if (z2 != zIsChecked) {
                    playSoundEffect(0);
                }
                setChecked(z2);
                MotionEvent motionEventObtain2 = MotionEvent.obtain(motionEvent);
                motionEventObtain2.setAction(3);
                super.onTouchEvent(motionEventObtain2);
                motionEventObtain2.recycle();
                super.onTouchEvent(motionEvent);
                return true;
            }
            this.r = 0;
            velocityTracker.clear();
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final void setChecked(boolean z) {
        super.setChecked(z);
        boolean zIsChecked = isChecked();
        if (getWindowToken() != null) {
            WeakHashMap weakHashMap = ng.a;
            if (isLaidOut()) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, M, zIsChecked ? 1.0f : 0.0f);
                this.K = objectAnimatorOfFloat;
                objectAnimatorOfFloat.setDuration(250L);
                this.K.setAutoCancel(true);
                this.K.start();
                return;
            }
        }
        ObjectAnimator objectAnimator = this.K;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        this.x = zIsChecked ? 1.0f : 0.0f;
        invalidate();
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final void toggle() {
        setChecked(!isChecked());
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.a || drawable == this.f;
    }

    public SwitchCompat(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, com.oplus.romupdate.R.attr.switchStyle);
    }
}
