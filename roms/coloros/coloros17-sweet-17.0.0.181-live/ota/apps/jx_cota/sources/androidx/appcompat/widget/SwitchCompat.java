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
import android.text.InputFilter;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$string;
import androidx.appcompat.R$styleable;
import androidx.core.R$id;
import java.util.WeakHashMap;
import org.apache.commons.compress.archivers.tar.TarArchiveEntry;

/* JADX INFO: loaded from: classes.dex */
public class SwitchCompat extends CompoundButton {
    public static final f3 R = new f3(Float.class, "thumbPos", 0);
    public static final int[] S = {R.attr.state_checked};
    public int A;
    public int B;
    public int C;
    public int D;
    public int E;
    public int F;
    public int G;
    public boolean H;
    public final TextPaint I;
    public final ColorStateList J;
    public StaticLayout K;
    public StaticLayout L;
    public final f.a M;
    public ObjectAnimator N;
    public h0 O;
    public g3 P;
    public final Rect Q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Drawable f611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ColorStateList f612b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public PorterDuff.Mode f613c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f614e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Drawable f615f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ColorStateList f616g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public PorterDuff.Mode f617h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f618i;
    public boolean j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f619k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f620l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f621m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f622n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public CharSequence f623o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public CharSequence f624p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public CharSequence f625q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public CharSequence f626r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f627s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f628t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f629u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f630v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public float f631w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final VelocityTracker f632x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f633y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public float f634z;

    public SwitchCompat(Context context) {
        this(context, null);
    }

    private h0 getEmojiTextViewHelper() {
        if (this.O == null) {
            this.O = new h0(this);
        }
        return this.O;
    }

    private boolean getTargetCheckedState() {
        return this.f634z > 0.5f;
    }

    private int getThumbOffset() {
        return (int) (((getLayoutDirection() == 1 ? 1.0f - this.f634z : this.f634z) * getThumbScrollRange()) + 0.5f);
    }

    private int getThumbScrollRange() {
        Drawable drawable = this.f615f;
        if (drawable == null) {
            return 0;
        }
        Rect rect = this.Q;
        drawable.getPadding(rect);
        Drawable drawable2 = this.f611a;
        Rect rectA = drawable2 != null ? l1.a(drawable2) : l1.f787a;
        return ((((this.A - this.C) - rect.left) - rect.right) - rectA.left) - rectA.right;
    }

    private void setTextOffInternal(CharSequence charSequence) {
        this.f625q = charSequence;
        h0 emojiTextViewHelper = getEmojiTextViewHelper();
        TransformationMethod transformationMethodX = ((z7.d) emojiTextViewHelper.f750b.f7224b).x(this.M);
        if (transformationMethodX != null) {
            charSequence = transformationMethodX.getTransformation(charSequence, this);
        }
        this.f626r = charSequence;
        this.L = null;
        if (this.f627s) {
            d();
        }
    }

    private void setTextOnInternal(CharSequence charSequence) {
        this.f623o = charSequence;
        h0 emojiTextViewHelper = getEmojiTextViewHelper();
        TransformationMethod transformationMethodX = ((z7.d) emojiTextViewHelper.f750b.f7224b).x(this.M);
        if (transformationMethodX != null) {
            charSequence = transformationMethodX.getTransformation(charSequence, this);
        }
        this.f624p = charSequence;
        this.K = null;
        if (this.f627s) {
            d();
        }
    }

    public final void a() {
        Drawable drawable = this.f611a;
        if (drawable != null) {
            if (this.d || this.f614e) {
                Drawable drawableMutate = drawable.mutate();
                this.f611a = drawableMutate;
                if (this.d) {
                    b0.a.h(drawableMutate, this.f612b);
                }
                if (this.f614e) {
                    b0.a.i(this.f611a, this.f613c);
                }
                if (this.f611a.isStateful()) {
                    this.f611a.setState(getDrawableState());
                }
            }
        }
    }

    public final void b() {
        Drawable drawable = this.f615f;
        if (drawable != null) {
            if (this.f618i || this.j) {
                Drawable drawableMutate = drawable.mutate();
                this.f615f = drawableMutate;
                if (this.f618i) {
                    b0.a.h(drawableMutate, this.f616g);
                }
                if (this.j) {
                    b0.a.i(this.f615f, this.f617h);
                }
                if (this.f615f.isStateful()) {
                    this.f615f.setState(getDrawableState());
                }
            }
        }
    }

    public final void c() {
        setTextOnInternal(this.f623o);
        setTextOffInternal(this.f625q);
        requestLayout();
    }

    public final void d() {
        if (this.P == null && ((z7.d) this.O.f750b.f7224b).k() && androidx.emoji2.text.i.f1383k != null) {
            androidx.emoji2.text.i iVarA = androidx.emoji2.text.i.a();
            int iB = iVarA.b();
            if (iB == 3 || iB == 0) {
                g3 g3Var = new g3(this);
                this.P = g3Var;
                iVarA.f(g3Var);
            }
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int i7;
        int i10;
        int i11 = this.D;
        int i12 = this.E;
        int i13 = this.F;
        int i14 = this.G;
        int thumbOffset = getThumbOffset() + i11;
        Drawable drawable = this.f611a;
        Rect rectA = drawable != null ? l1.a(drawable) : l1.f787a;
        Drawable drawable2 = this.f615f;
        Rect rect = this.Q;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            int i15 = rect.left;
            thumbOffset += i15;
            if (rectA != null) {
                int i16 = rectA.left;
                if (i16 > i15) {
                    i11 += i16 - i15;
                }
                int i17 = rectA.top;
                int i18 = rect.top;
                i7 = i17 > i18 ? (i17 - i18) + i12 : i12;
                int i19 = rectA.right;
                int i20 = rect.right;
                if (i19 > i20) {
                    i13 -= i19 - i20;
                }
                int i21 = rectA.bottom;
                int i22 = rect.bottom;
                if (i21 > i22) {
                    i10 = i14 - (i21 - i22);
                }
                this.f615f.setBounds(i11, i7, i13, i10);
            } else {
                i7 = i12;
            }
            i10 = i14;
            this.f615f.setBounds(i11, i7, i13, i10);
        }
        Drawable drawable3 = this.f611a;
        if (drawable3 != null) {
            drawable3.getPadding(rect);
            int i23 = thumbOffset - rect.left;
            int i24 = thumbOffset + this.C + rect.right;
            this.f611a.setBounds(i23, i12, i24, i14);
            Drawable background = getBackground();
            if (background != null) {
                b0.a.f(background, i23, i12, i24, i14);
            }
        }
        super.draw(canvas);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableHotspotChanged(float f2, float f10) {
        super.drawableHotspotChanged(f2, f10);
        Drawable drawable = this.f611a;
        if (drawable != null) {
            b0.a.e(drawable, f2, f10);
        }
        Drawable drawable2 = this.f615f;
        if (drawable2 != null) {
            b0.a.e(drawable2, f2, f10);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f611a;
        boolean state = (drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState);
        Drawable drawable2 = this.f615f;
        if (drawable2 != null && drawable2.isStateful()) {
            state |= drawable2.setState(drawableState);
        }
        if (state) {
            invalidate();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        if (getLayoutDirection() != 1) {
            return super.getCompoundPaddingLeft();
        }
        int compoundPaddingLeft = super.getCompoundPaddingLeft() + this.A;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingLeft + this.f621m : compoundPaddingLeft;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingRight() {
        if (getLayoutDirection() == 1) {
            return super.getCompoundPaddingRight();
        }
        int compoundPaddingRight = super.getCompoundPaddingRight() + this.A;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingRight + this.f621m : compoundPaddingRight;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return super.getCustomSelectionActionModeCallback();
    }

    public boolean getShowText() {
        return this.f627s;
    }

    public boolean getSplitTrack() {
        return this.f622n;
    }

    public int getSwitchMinWidth() {
        return this.f620l;
    }

    public int getSwitchPadding() {
        return this.f621m;
    }

    public CharSequence getTextOff() {
        return this.f625q;
    }

    public CharSequence getTextOn() {
        return this.f623o;
    }

    public Drawable getThumbDrawable() {
        return this.f611a;
    }

    public final float getThumbPosition() {
        return this.f634z;
    }

    public int getThumbTextPadding() {
        return this.f619k;
    }

    public ColorStateList getThumbTintList() {
        return this.f612b;
    }

    public PorterDuff.Mode getThumbTintMode() {
        return this.f613c;
    }

    public Drawable getTrackDrawable() {
        return this.f615f;
    }

    public ColorStateList getTrackTintList() {
        return this.f616g;
    }

    public PorterDuff.Mode getTrackTintMode() {
        return this.f617h;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f611a;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f615f;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        ObjectAnimator objectAnimator = this.N;
        if (objectAnimator == null || !objectAnimator.isStarted()) {
            return;
        }
        this.N.end();
        this.N = null;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i7) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i7 + 1);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, S);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        int width;
        super.onDraw(canvas);
        Drawable drawable = this.f615f;
        Rect rect = this.Q;
        if (drawable != null) {
            drawable.getPadding(rect);
        } else {
            rect.setEmpty();
        }
        int i7 = this.E;
        int i10 = this.G;
        int i11 = i7 + rect.top;
        int i12 = i10 - rect.bottom;
        Drawable drawable2 = this.f611a;
        if (drawable != null) {
            if (!this.f622n || drawable2 == null) {
                drawable.draw(canvas);
            } else {
                Rect rectA = l1.a(drawable2);
                drawable2.copyBounds(rect);
                rect.left += rectA.left;
                rect.right -= rectA.right;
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
        StaticLayout staticLayout = getTargetCheckedState() ? this.K : this.L;
        if (staticLayout != null) {
            int[] drawableState = getDrawableState();
            ColorStateList colorStateList = this.J;
            TextPaint textPaint = this.I;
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
            canvas.translate((width / 2) - (staticLayout.getWidth() / 2), ((i11 + i12) / 2) - (staticLayout.getHeight() / 2));
            staticLayout.draw(canvas);
        }
        canvas.restoreToCount(iSave2);
    }

    public CharSequence onDump() {
        return toString();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("android.widget.Switch");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Switch");
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z10, int i7, int i10, int i11, int i12) {
        int iMax;
        int iA;
        int paddingLeft;
        int height;
        int paddingTop;
        super.onLayout(z10, i7, i10, i11, i12);
        int iMax2 = 0;
        if (this.f611a != null) {
            Drawable drawable = this.f615f;
            Rect rect = this.Q;
            if (drawable != null) {
                drawable.getPadding(rect);
            } else {
                rect.setEmpty();
            }
            Rect rectA = l1.a(this.f611a);
            iMax = Math.max(0, rectA.left - rect.left);
            iMax2 = Math.max(0, rectA.right - rect.right);
        } else {
            iMax = 0;
        }
        if (getLayoutDirection() == 1) {
            paddingLeft = getPaddingLeft() + iMax;
            iA = a0.c.A(paddingLeft, this.A, iMax, iMax2);
        } else {
            int width = (getWidth() - getPaddingRight()) - iMax2;
            int i13 = iMax2 + (width - this.A) + iMax;
            iA = width;
            paddingLeft = i13;
        }
        int gravity = getGravity() & 112;
        if (gravity == 16) {
            int height2 = ((getHeight() + getPaddingTop()) - getPaddingBottom()) / 2;
            int i14 = this.B;
            int i15 = height2 - (i14 / 2);
            height = i14 + i15;
            paddingTop = i15;
        } else if (gravity != 80) {
            paddingTop = getPaddingTop();
            height = this.B + paddingTop;
        } else {
            height = getHeight() - getPaddingBottom();
            paddingTop = height - this.B;
        }
        this.D = paddingLeft;
        this.E = paddingTop;
        this.G = height;
        this.F = iA;
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i7, int i10) {
        int intrinsicWidth;
        int intrinsicHeight;
        int iMax;
        int intrinsicHeight2 = 0;
        if (this.f627s) {
            StaticLayout staticLayout = this.K;
            TextPaint textPaint = this.I;
            if (staticLayout == null) {
                CharSequence charSequence = this.f624p;
                this.K = new StaticLayout(charSequence, textPaint, charSequence != null ? (int) Math.ceil(Layout.getDesiredWidth(charSequence, textPaint)) : 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
            }
            if (this.L == null) {
                CharSequence charSequence2 = this.f626r;
                this.L = new StaticLayout(charSequence2, textPaint, charSequence2 != null ? (int) Math.ceil(Layout.getDesiredWidth(charSequence2, textPaint)) : 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
            }
        }
        Drawable drawable = this.f611a;
        Rect rect = this.Q;
        if (drawable != null) {
            drawable.getPadding(rect);
            intrinsicWidth = (this.f611a.getIntrinsicWidth() - rect.left) - rect.right;
            intrinsicHeight = this.f611a.getIntrinsicHeight();
        } else {
            intrinsicWidth = 0;
            intrinsicHeight = 0;
        }
        if (this.f627s) {
            iMax = (this.f619k * 2) + Math.max(this.K.getWidth(), this.L.getWidth());
        } else {
            iMax = 0;
        }
        this.C = Math.max(iMax, intrinsicWidth);
        Drawable drawable2 = this.f615f;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            intrinsicHeight2 = this.f615f.getIntrinsicHeight();
        } else {
            rect.setEmpty();
        }
        int iMax2 = rect.left;
        int iMax3 = rect.right;
        Drawable drawable3 = this.f611a;
        if (drawable3 != null) {
            Rect rectA = l1.a(drawable3);
            iMax2 = Math.max(iMax2, rectA.left);
            iMax3 = Math.max(iMax3, rectA.right);
        }
        int iMax4 = this.H ? Math.max(this.f620l, (this.C * 2) + iMax2 + iMax3) : this.f620l;
        int iMax5 = Math.max(intrinsicHeight2, intrinsicHeight);
        this.A = iMax4;
        this.B = iMax5;
        super.onMeasure(i7, i10);
        if (getMeasuredHeight() < iMax5) {
            setMeasuredDimension(getMeasuredWidthAndState(), iMax5);
        }
    }

    @Override // android.view.View
    public final void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        CharSequence charSequence = isChecked() ? this.f623o : this.f625q;
        if (charSequence != null) {
            accessibilityEvent.getText().add(charSequence);
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x008c  */
    /* JADX WARN: Code duplicated, block: B:42:0x0091  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:52:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:61:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ee  */
    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        boolean zIsChecked;
        boolean targetCheckedState;
        float xVelocity;
        float f2;
        VelocityTracker velocityTracker = this.f632x;
        velocityTracker.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int i7 = this.f629u;
        if (actionMasked != 0) {
            float f10 = 0.0f;
            if (actionMasked == 1) {
                if (this.f628t == 2) {
                    this.f628t = 0;
                    if (motionEvent.getAction() == 1 || !isEnabled()) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                    zIsChecked = isChecked();
                    if (z10) {
                        velocityTracker.computeCurrentVelocity(TarArchiveEntry.MILLIS_PER_SECOND);
                        xVelocity = velocityTracker.getXVelocity();
                        if (Math.abs(xVelocity) <= this.f633y) {
                            targetCheckedState = getLayoutDirection() == 1 ? xVelocity > 0.0f : xVelocity < 0.0f;
                        } else {
                            targetCheckedState = getTargetCheckedState();
                        }
                    } else {
                        targetCheckedState = zIsChecked;
                    }
                    if (targetCheckedState != zIsChecked) {
                        playSoundEffect(0);
                    }
                    setChecked(targetCheckedState);
                    MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                    motionEventObtain.setAction(3);
                    super.onTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                    super.onTouchEvent(motionEvent);
                    return true;
                }
                this.f628t = 0;
                velocityTracker.clear();
            } else if (actionMasked == 2) {
                int i10 = this.f628t;
                if (i10 == 1) {
                    float x5 = motionEvent.getX();
                    float y5 = motionEvent.getY();
                    float f11 = i7;
                    if (Math.abs(x5 - this.f630v) > f11 || Math.abs(y5 - this.f631w) > f11) {
                        this.f628t = 2;
                        getParent().requestDisallowInterceptTouchEvent(true);
                        this.f630v = x5;
                        this.f631w = y5;
                        return true;
                    }
                } else if (i10 == 2) {
                    float x7 = motionEvent.getX();
                    int thumbScrollRange = getThumbScrollRange();
                    float f12 = x7 - this.f630v;
                    if (thumbScrollRange != 0) {
                        f2 = f12 / thumbScrollRange;
                    } else {
                        f2 = f12 > 0.0f ? 1.0f : -1.0f;
                    }
                    if (getLayoutDirection() == 1) {
                        f2 = -f2;
                    }
                    float f13 = this.f634z;
                    float f14 = f2 + f13;
                    if (f14 >= 0.0f) {
                        f10 = f14 > 1.0f ? 1.0f : f14;
                    }
                    if (f10 != f13) {
                        this.f630v = x7;
                        setThumbPosition(f10);
                    }
                    return true;
                }
            } else if (actionMasked == 3) {
                if (this.f628t == 2) {
                    this.f628t = 0;
                    if (motionEvent.getAction() == 1) {
                        z10 = false;
                    } else {
                        z10 = false;
                    }
                    zIsChecked = isChecked();
                    if (z10) {
                        velocityTracker.computeCurrentVelocity(TarArchiveEntry.MILLIS_PER_SECOND);
                        xVelocity = velocityTracker.getXVelocity();
                        if (Math.abs(xVelocity) <= this.f633y) {
                            targetCheckedState = getTargetCheckedState();
                        } else if (getLayoutDirection() == 1) {
                        }
                    } else {
                        targetCheckedState = zIsChecked;
                    }
                    if (targetCheckedState != zIsChecked) {
                        playSoundEffect(0);
                    }
                    setChecked(targetCheckedState);
                    MotionEvent motionEventObtain2 = MotionEvent.obtain(motionEvent);
                    motionEventObtain2.setAction(3);
                    super.onTouchEvent(motionEventObtain2);
                    motionEventObtain2.recycle();
                    super.onTouchEvent(motionEvent);
                    return true;
                }
                this.f628t = 0;
                velocityTracker.clear();
            }
        } else {
            float x10 = motionEvent.getX();
            float y6 = motionEvent.getY();
            if (isEnabled() && this.f611a != null) {
                int thumbOffset = getThumbOffset();
                Drawable drawable = this.f611a;
                Rect rect = this.Q;
                drawable.getPadding(rect);
                int i11 = this.E - i7;
                int i12 = (this.D + thumbOffset) - i7;
                int i13 = this.C + i12 + rect.left + rect.right + i7;
                int i14 = this.G + i7;
                if (x10 > i12 && x10 < i13 && y6 > i11 && y6 < i14) {
                    this.f628t = 1;
                    this.f630v = x10;
                    this.f631w = y6;
                }
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z10) {
        super.setAllCaps(z10);
        getEmojiTextViewHelper().c(z10);
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z10) {
        super.setChecked(z10);
        boolean zIsChecked = isChecked();
        if (zIsChecked) {
            Object string = this.f623o;
            if (string == null) {
                string = getResources().getString(R$string.abc_capital_on);
            }
            Object obj = string;
            WeakHashMap weakHashMap = i0.o0.f6329a;
            new i0.a0(R$id.tag_state_description, CharSequence.class, 64, 30, 1).f(this, obj);
        } else {
            Object string2 = this.f625q;
            if (string2 == null) {
                string2 = getResources().getString(R$string.abc_capital_off);
            }
            Object obj2 = string2;
            WeakHashMap weakHashMap2 = i0.o0.f6329a;
            new i0.a0(R$id.tag_state_description, CharSequence.class, 64, 30, 1).f(this, obj2);
        }
        if (getWindowToken() == null || !isLaidOut()) {
            ObjectAnimator objectAnimator = this.N;
            if (objectAnimator != null) {
                objectAnimator.cancel();
            }
            setThumbPosition(zIsChecked ? 1.0f : 0.0f);
            return;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, R, zIsChecked ? 1.0f : 0.0f);
        this.N = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setDuration(250L);
        this.N.setAutoCancel(true);
        this.N.start();
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(callback);
    }

    public void setEmojiCompatEnabled(boolean z10) {
        getEmojiTextViewHelper().d(z10);
        setTextOnInternal(this.f623o);
        setTextOffInternal(this.f625q);
        requestLayout();
    }

    public final void setEnforceSwitchWidth(boolean z10) {
        this.H = z10;
        invalidate();
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    public void setShowText(boolean z10) {
        if (this.f627s != z10) {
            this.f627s = z10;
            requestLayout();
            if (z10) {
                d();
            }
        }
    }

    public void setSplitTrack(boolean z10) {
        this.f622n = z10;
        invalidate();
    }

    public void setSwitchMinWidth(int i7) {
        this.f620l = i7;
        requestLayout();
    }

    public void setSwitchPadding(int i7) {
        this.f621m = i7;
        requestLayout();
    }

    public void setSwitchTypeface(Typeface typeface) {
        TextPaint textPaint = this.I;
        if ((textPaint.getTypeface() == null || textPaint.getTypeface().equals(typeface)) && (textPaint.getTypeface() != null || typeface == null)) {
            return;
        }
        textPaint.setTypeface(typeface);
        requestLayout();
        invalidate();
    }

    public void setTextOff(CharSequence charSequence) {
        setTextOffInternal(charSequence);
        requestLayout();
        if (isChecked()) {
            return;
        }
        Object string = this.f625q;
        if (string == null) {
            string = getResources().getString(R$string.abc_capital_off);
        }
        WeakHashMap weakHashMap = i0.o0.f6329a;
        new i0.a0(R$id.tag_state_description, CharSequence.class, 64, 30, 1).f(this, string);
    }

    public void setTextOn(CharSequence charSequence) {
        setTextOnInternal(charSequence);
        requestLayout();
        if (isChecked()) {
            Object string = this.f623o;
            if (string == null) {
                string = getResources().getString(R$string.abc_capital_on);
            }
            WeakHashMap weakHashMap = i0.o0.f6329a;
            new i0.a0(R$id.tag_state_description, CharSequence.class, 64, 30, 1).f(this, string);
        }
    }

    public void setThumbDrawable(Drawable drawable) {
        Drawable drawable2 = this.f611a;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f611a = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setThumbPosition(float f2) {
        this.f634z = f2;
        invalidate();
    }

    public void setThumbResource(int i7) {
        setThumbDrawable(pa.e.n(getContext(), i7));
    }

    public void setThumbTextPadding(int i7) {
        this.f619k = i7;
        requestLayout();
    }

    public void setThumbTintList(ColorStateList colorStateList) {
        this.f612b = colorStateList;
        this.d = true;
        a();
    }

    public void setThumbTintMode(PorterDuff.Mode mode) {
        this.f613c = mode;
        this.f614e = true;
        a();
    }

    public void setTrackDrawable(Drawable drawable) {
        Drawable drawable2 = this.f615f;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f615f = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setTrackResource(int i7) {
        setTrackDrawable(pa.e.n(getContext(), i7));
    }

    public void setTrackTintList(ColorStateList colorStateList) {
        this.f616g = colorStateList;
        this.f618i = true;
        b();
    }

    public void setTrackTintMode(PorterDuff.Mode mode) {
        this.f617h = mode;
        this.j = true;
        b();
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final void toggle() {
        setChecked(!isChecked());
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f611a || drawable == this.f615f;
    }

    public SwitchCompat(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.switchStyle);
    }

    public SwitchCompat(Context context, AttributeSet attributeSet, int i7) {
        Typeface typeface;
        Typeface typefaceCreate;
        int resourceId;
        super(context, attributeSet, i7);
        this.f612b = null;
        this.f613c = null;
        this.d = false;
        this.f614e = false;
        this.f616g = null;
        this.f617h = null;
        this.f618i = false;
        this.j = false;
        this.f632x = VelocityTracker.obtain();
        this.H = true;
        this.Q = new Rect();
        h3.a(getContext(), this);
        TextPaint textPaint = new TextPaint(1);
        this.I = textPaint;
        textPaint.density = getResources().getDisplayMetrics().density;
        int[] iArr = R$styleable.SwitchCompat;
        l3 l3VarF = l3.f(context, attributeSet, iArr, i7, 0);
        WeakHashMap weakHashMap = i0.o0.f6329a;
        i0.l0.d(this, context, iArr, attributeSet, l3VarF.f796b, i7, 0);
        Drawable drawableB = l3VarF.b(R$styleable.SwitchCompat_android_thumb);
        this.f611a = drawableB;
        if (drawableB != null) {
            drawableB.setCallback(this);
        }
        Drawable drawableB2 = l3VarF.b(R$styleable.SwitchCompat_track);
        this.f615f = drawableB2;
        if (drawableB2 != null) {
            drawableB2.setCallback(this);
        }
        int i10 = R$styleable.SwitchCompat_android_textOn;
        TypedArray typedArray = l3VarF.f796b;
        setTextOnInternal(typedArray.getText(i10));
        setTextOffInternal(typedArray.getText(R$styleable.SwitchCompat_android_textOff));
        this.f627s = typedArray.getBoolean(R$styleable.SwitchCompat_showText, true);
        this.f619k = typedArray.getDimensionPixelSize(R$styleable.SwitchCompat_thumbTextPadding, 0);
        this.f620l = typedArray.getDimensionPixelSize(R$styleable.SwitchCompat_switchMinWidth, 0);
        this.f621m = typedArray.getDimensionPixelSize(R$styleable.SwitchCompat_switchPadding, 0);
        this.f622n = typedArray.getBoolean(R$styleable.SwitchCompat_splitTrack, false);
        ColorStateList colorStateListA = l3VarF.a(R$styleable.SwitchCompat_thumbTint);
        if (colorStateListA != null) {
            this.f612b = colorStateListA;
            this.d = true;
        }
        PorterDuff.Mode modeB = l1.b(typedArray.getInt(R$styleable.SwitchCompat_thumbTintMode, -1), null);
        if (this.f613c != modeB) {
            this.f613c = modeB;
            this.f614e = true;
        }
        if (this.d || this.f614e) {
            a();
        }
        ColorStateList colorStateListA2 = l3VarF.a(R$styleable.SwitchCompat_trackTint);
        if (colorStateListA2 != null) {
            this.f616g = colorStateListA2;
            this.f618i = true;
        }
        PorterDuff.Mode modeB2 = l1.b(typedArray.getInt(R$styleable.SwitchCompat_trackTintMode, -1), null);
        if (this.f617h != modeB2) {
            this.f617h = modeB2;
            this.j = true;
        }
        if (this.f618i || this.j) {
            b();
        }
        int resourceId2 = typedArray.getResourceId(R$styleable.SwitchCompat_switchTextAppearance, 0);
        if (resourceId2 != 0) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(resourceId2, R$styleable.TextAppearance);
            int i11 = R$styleable.TextAppearance_android_textColor;
            ColorStateList colorStateList = (!typedArrayObtainStyledAttributes.hasValue(i11) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(i11, 0)) == 0 || (colorStateList = x1.d.q(context, resourceId)) == null) ? typedArrayObtainStyledAttributes.getColorStateList(i11) : colorStateList;
            if (colorStateList != null) {
                this.J = colorStateList;
            } else {
                this.J = getTextColors();
            }
            int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.TextAppearance_android_textSize, 0);
            if (dimensionPixelSize != 0) {
                float f2 = dimensionPixelSize;
                if (f2 != textPaint.getTextSize()) {
                    textPaint.setTextSize(f2);
                    requestLayout();
                }
            }
            int i12 = typedArrayObtainStyledAttributes.getInt(R$styleable.TextAppearance_android_typeface, -1);
            int i13 = typedArrayObtainStyledAttributes.getInt(R$styleable.TextAppearance_android_textStyle, -1);
            if (i12 == 1) {
                typeface = Typeface.SANS_SERIF;
            } else if (i12 != 2) {
                typeface = i12 != 3 ? null : Typeface.MONOSPACE;
            } else {
                typeface = Typeface.SERIF;
            }
            if (i13 > 0) {
                if (typeface == null) {
                    typefaceCreate = Typeface.defaultFromStyle(i13);
                } else {
                    typefaceCreate = Typeface.create(typeface, i13);
                }
                setSwitchTypeface(typefaceCreate);
                int i14 = (~(typefaceCreate != null ? typefaceCreate.getStyle() : 0)) & i13;
                textPaint.setFakeBoldText((i14 & 1) != 0);
                textPaint.setTextSkewX((i14 & 2) != 0 ? -0.25f : 0.0f);
            } else {
                textPaint.setFakeBoldText(false);
                textPaint.setTextSkewX(0.0f);
                setSwitchTypeface(typeface);
            }
            if (typedArrayObtainStyledAttributes.getBoolean(R$styleable.TextAppearance_textAllCaps, false)) {
                Context context2 = getContext();
                f.a aVar = new f.a();
                aVar.f5634a = context2.getResources().getConfiguration().locale;
                this.M = aVar;
            } else {
                this.M = null;
            }
            setTextOnInternal(this.f623o);
            setTextOffInternal(this.f625q);
            typedArrayObtainStyledAttributes.recycle();
        }
        new a1(this).f(attributeSet, i7);
        l3VarF.g();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f629u = viewConfiguration.getScaledTouchSlop();
        this.f633y = viewConfiguration.getScaledMinimumFlingVelocity();
        getEmojiTextViewHelper().b(attributeSet, i7);
        refreshDrawableState();
        setChecked(isChecked());
    }
}
