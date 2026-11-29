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

/* JADX INFO: loaded from: classes.dex */
public class SwitchCompat extends CompoundButton {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final g3 f664a0 = new g3(Float.class, "thumbPos", 0);

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final int[] f665b0 = {R.attr.state_checked};
    public final int A;
    public float B;
    public float C;
    public final VelocityTracker D;
    public final int E;
    public float F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public boolean N;
    public final TextPaint O;
    public final ColorStateList P;
    public StaticLayout Q;
    public StaticLayout R;
    public final f.a S;
    public ObjectAnimator T;
    public f0 U;
    public i3 V;
    public final Rect W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Drawable f666a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ColorStateList f667b;
    public PorterDuff.Mode c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f668e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Drawable f669f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ColorStateList f670g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public PorterDuff.Mode f671h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f672i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f673j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f674p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f675r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f676s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f677t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public CharSequence f678u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public CharSequence f679v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public CharSequence f680w;
    public CharSequence x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f681y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f682z;

    public SwitchCompat(Context context) {
        this(context, null);
    }

    private f0 getEmojiTextViewHelper() {
        if (this.U == null) {
            this.U = new f0(this);
        }
        return this.U;
    }

    private boolean getTargetCheckedState() {
        return this.F > 0.5f;
    }

    private int getThumbOffset() {
        return (int) (((c4.a(this) ? 1.0f - this.F : this.F) * getThumbScrollRange()) + 0.5f);
    }

    private int getThumbScrollRange() {
        Drawable drawable = this.f669f;
        if (drawable == null) {
            return 0;
        }
        Rect rect = this.W;
        drawable.getPadding(rect);
        Drawable drawable2 = this.f666a;
        Rect rectA = drawable2 != null ? l1.a(drawable2) : l1.f806a;
        return ((((this.G - this.I) - rect.left) - rect.right) - rectA.left) - rectA.right;
    }

    private void setTextOffInternal(CharSequence charSequence) {
        this.f680w = charSequence;
        f0 emojiTextViewHelper = getEmojiTextViewHelper();
        TransformationMethod transformationMethodD0 = ((u4.d) emojiTextViewHelper.f753b.f11912a).d0(this.S);
        if (transformationMethodD0 != null) {
            charSequence = transformationMethodD0.getTransformation(charSequence, this);
        }
        this.x = charSequence;
        this.R = null;
        if (this.f681y) {
            d();
        }
    }

    private void setTextOnInternal(CharSequence charSequence) {
        this.f678u = charSequence;
        f0 emojiTextViewHelper = getEmojiTextViewHelper();
        TransformationMethod transformationMethodD0 = ((u4.d) emojiTextViewHelper.f753b.f11912a).d0(this.S);
        if (transformationMethodD0 != null) {
            charSequence = transformationMethodD0.getTransformation(charSequence, this);
        }
        this.f679v = charSequence;
        this.Q = null;
        if (this.f681y) {
            d();
        }
    }

    public final void a() {
        Drawable drawable = this.f666a;
        if (drawable != null) {
            if (this.d || this.f668e) {
                Drawable drawableMutate = drawable.mutate();
                this.f666a = drawableMutate;
                if (this.d) {
                    v.b.h(drawableMutate, this.f667b);
                }
                if (this.f668e) {
                    v.b.i(this.f666a, this.c);
                }
                if (this.f666a.isStateful()) {
                    this.f666a.setState(getDrawableState());
                }
            }
        }
    }

    public final void b() {
        Drawable drawable = this.f669f;
        if (drawable != null) {
            if (this.f672i || this.f673j) {
                Drawable drawableMutate = drawable.mutate();
                this.f669f = drawableMutate;
                if (this.f672i) {
                    v.b.h(drawableMutate, this.f670g);
                }
                if (this.f673j) {
                    v.b.i(this.f669f, this.f671h);
                }
                if (this.f669f.isStateful()) {
                    this.f669f.setState(getDrawableState());
                }
            }
        }
    }

    public final void c() {
        setTextOnInternal(this.f678u);
        setTextOffInternal(this.f680w);
        requestLayout();
    }

    public final void d() {
        if (this.V == null && ((u4.d) this.U.f753b.f11912a).P() && androidx.emoji2.text.j.f1558j != null) {
            androidx.emoji2.text.j jVarA = androidx.emoji2.text.j.a();
            int iB = jVarA.b();
            if (iB == 3 || iB == 0) {
                i3 i3Var = new i3(this);
                this.V = i3Var;
                jVarA.f(i3Var);
            }
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int i9;
        int i10;
        int i11 = this.J;
        int i12 = this.K;
        int i13 = this.L;
        int i14 = this.M;
        int thumbOffset = getThumbOffset() + i11;
        Drawable drawable = this.f666a;
        Rect rectA = drawable != null ? l1.a(drawable) : l1.f806a;
        Drawable drawable2 = this.f669f;
        Rect rect = this.W;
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
                i9 = i17 > i18 ? (i17 - i18) + i12 : i12;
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
                this.f669f.setBounds(i11, i9, i13, i10);
            } else {
                i9 = i12;
            }
            i10 = i14;
            this.f669f.setBounds(i11, i9, i13, i10);
        }
        Drawable drawable3 = this.f666a;
        if (drawable3 != null) {
            drawable3.getPadding(rect);
            int i23 = thumbOffset - rect.left;
            int i24 = thumbOffset + this.I + rect.right;
            this.f666a.setBounds(i23, i12, i24, i14);
            Drawable background = getBackground();
            if (background != null) {
                v.b.f(background, i23, i12, i24, i14);
            }
        }
        super.draw(canvas);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableHotspotChanged(float f3, float f10) {
        super.drawableHotspotChanged(f3, f10);
        Drawable drawable = this.f666a;
        if (drawable != null) {
            v.b.e(drawable, f3, f10);
        }
        Drawable drawable2 = this.f669f;
        if (drawable2 != null) {
            v.b.e(drawable2, f3, f10);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f666a;
        boolean state = (drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState);
        Drawable drawable2 = this.f669f;
        if (drawable2 != null && drawable2.isStateful()) {
            state |= drawable2.setState(drawableState);
        }
        if (state) {
            invalidate();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        if (!c4.a(this)) {
            return super.getCompoundPaddingLeft();
        }
        int compoundPaddingLeft = super.getCompoundPaddingLeft() + this.G;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingLeft + this.f676s : compoundPaddingLeft;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingRight() {
        if (c4.a(this)) {
            return super.getCompoundPaddingRight();
        }
        int compoundPaddingRight = super.getCompoundPaddingRight() + this.G;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingRight + this.f676s : compoundPaddingRight;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return super.getCustomSelectionActionModeCallback();
    }

    public boolean getShowText() {
        return this.f681y;
    }

    public boolean getSplitTrack() {
        return this.f677t;
    }

    public int getSwitchMinWidth() {
        return this.f675r;
    }

    public int getSwitchPadding() {
        return this.f676s;
    }

    public CharSequence getTextOff() {
        return this.f680w;
    }

    public CharSequence getTextOn() {
        return this.f678u;
    }

    public Drawable getThumbDrawable() {
        return this.f666a;
    }

    public final float getThumbPosition() {
        return this.F;
    }

    public int getThumbTextPadding() {
        return this.f674p;
    }

    public ColorStateList getThumbTintList() {
        return this.f667b;
    }

    public PorterDuff.Mode getThumbTintMode() {
        return this.c;
    }

    public Drawable getTrackDrawable() {
        return this.f669f;
    }

    public ColorStateList getTrackTintList() {
        return this.f670g;
    }

    public PorterDuff.Mode getTrackTintMode() {
        return this.f671h;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f666a;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f669f;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        ObjectAnimator objectAnimator = this.T;
        if (objectAnimator == null || !objectAnimator.isStarted()) {
            return;
        }
        this.T.end();
        this.T = null;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i9) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i9 + 1);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f665b0);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        int width;
        super.onDraw(canvas);
        Drawable drawable = this.f669f;
        Rect rect = this.W;
        if (drawable != null) {
            drawable.getPadding(rect);
        } else {
            rect.setEmpty();
        }
        int i9 = this.K;
        int i10 = this.M;
        int i11 = i9 + rect.top;
        int i12 = i10 - rect.bottom;
        Drawable drawable2 = this.f666a;
        if (drawable != null) {
            if (!this.f677t || drawable2 == null) {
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
        StaticLayout staticLayout = getTargetCheckedState() ? this.Q : this.R;
        if (staticLayout != null) {
            int[] drawableState = getDrawableState();
            ColorStateList colorStateList = this.P;
            TextPaint textPaint = this.O;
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
    public final void onLayout(boolean z10, int i9, int i10, int i11, int i12) {
        int iMax;
        int width;
        int paddingLeft;
        int height;
        int paddingTop;
        super.onLayout(z10, i9, i10, i11, i12);
        int iMax2 = 0;
        if (this.f666a != null) {
            Drawable drawable = this.f669f;
            Rect rect = this.W;
            if (drawable != null) {
                drawable.getPadding(rect);
            } else {
                rect.setEmpty();
            }
            Rect rectA = l1.a(this.f666a);
            iMax = Math.max(0, rectA.left - rect.left);
            iMax2 = Math.max(0, rectA.right - rect.right);
        } else {
            iMax = 0;
        }
        if (c4.a(this)) {
            paddingLeft = getPaddingLeft() + iMax;
            width = ((this.G + paddingLeft) - iMax) - iMax2;
        } else {
            width = (getWidth() - getPaddingRight()) - iMax2;
            paddingLeft = (width - this.G) + iMax + iMax2;
        }
        int gravity = getGravity() & 112;
        if (gravity == 16) {
            int height2 = ((getHeight() + getPaddingTop()) - getPaddingBottom()) / 2;
            int i13 = this.H;
            int i14 = height2 - (i13 / 2);
            height = i13 + i14;
            paddingTop = i14;
        } else if (gravity != 80) {
            paddingTop = getPaddingTop();
            height = this.H + paddingTop;
        } else {
            height = getHeight() - getPaddingBottom();
            paddingTop = height - this.H;
        }
        this.J = paddingLeft;
        this.K = paddingTop;
        this.M = height;
        this.L = width;
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i9, int i10) {
        int intrinsicWidth;
        int intrinsicHeight;
        int iMax;
        int intrinsicHeight2 = 0;
        if (this.f681y) {
            StaticLayout staticLayout = this.Q;
            TextPaint textPaint = this.O;
            if (staticLayout == null) {
                CharSequence charSequence = this.f679v;
                this.Q = new StaticLayout(charSequence, textPaint, charSequence != null ? (int) Math.ceil(Layout.getDesiredWidth(charSequence, textPaint)) : 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
            }
            if (this.R == null) {
                CharSequence charSequence2 = this.x;
                this.R = new StaticLayout(charSequence2, textPaint, charSequence2 != null ? (int) Math.ceil(Layout.getDesiredWidth(charSequence2, textPaint)) : 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
            }
        }
        Drawable drawable = this.f666a;
        Rect rect = this.W;
        if (drawable != null) {
            drawable.getPadding(rect);
            intrinsicWidth = (this.f666a.getIntrinsicWidth() - rect.left) - rect.right;
            intrinsicHeight = this.f666a.getIntrinsicHeight();
        } else {
            intrinsicWidth = 0;
            intrinsicHeight = 0;
        }
        if (this.f681y) {
            iMax = (this.f674p * 2) + Math.max(this.Q.getWidth(), this.R.getWidth());
        } else {
            iMax = 0;
        }
        this.I = Math.max(iMax, intrinsicWidth);
        Drawable drawable2 = this.f669f;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            intrinsicHeight2 = this.f669f.getIntrinsicHeight();
        } else {
            rect.setEmpty();
        }
        int iMax2 = rect.left;
        int iMax3 = rect.right;
        Drawable drawable3 = this.f666a;
        if (drawable3 != null) {
            Rect rectA = l1.a(drawable3);
            iMax2 = Math.max(iMax2, rectA.left);
            iMax3 = Math.max(iMax3, rectA.right);
        }
        int iMax4 = this.N ? Math.max(this.f675r, (this.I * 2) + iMax2 + iMax3) : this.f675r;
        int iMax5 = Math.max(intrinsicHeight2, intrinsicHeight);
        this.G = iMax4;
        this.H = iMax5;
        super.onMeasure(i9, i10);
        if (getMeasuredHeight() < iMax5) {
            setMeasuredDimension(getMeasuredWidthAndState(), iMax5);
        }
    }

    @Override // android.view.View
    public final void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        CharSequence charSequence = isChecked() ? this.f678u : this.f680w;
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
        float f3;
        VelocityTracker velocityTracker = this.D;
        velocityTracker.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int i9 = this.A;
        if (actionMasked != 0) {
            float f10 = 0.0f;
            if (actionMasked == 1) {
                if (this.f682z == 2) {
                    this.f682z = 0;
                    if (motionEvent.getAction() == 1 || !isEnabled()) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                    zIsChecked = isChecked();
                    if (z10) {
                        velocityTracker.computeCurrentVelocity(1000);
                        xVelocity = velocityTracker.getXVelocity();
                        if (Math.abs(xVelocity) <= this.E) {
                            targetCheckedState = c4.a(this) ? xVelocity > 0.0f : xVelocity < 0.0f;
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
                this.f682z = 0;
                velocityTracker.clear();
            } else if (actionMasked == 2) {
                int i10 = this.f682z;
                if (i10 == 1) {
                    float x = motionEvent.getX();
                    float y6 = motionEvent.getY();
                    float f11 = i9;
                    if (Math.abs(x - this.B) > f11 || Math.abs(y6 - this.C) > f11) {
                        this.f682z = 2;
                        getParent().requestDisallowInterceptTouchEvent(true);
                        this.B = x;
                        this.C = y6;
                        return true;
                    }
                } else if (i10 == 2) {
                    float x2 = motionEvent.getX();
                    int thumbScrollRange = getThumbScrollRange();
                    float f12 = x2 - this.B;
                    if (thumbScrollRange != 0) {
                        f3 = f12 / thumbScrollRange;
                    } else {
                        f3 = f12 > 0.0f ? 1.0f : -1.0f;
                    }
                    if (c4.a(this)) {
                        f3 = -f3;
                    }
                    float f13 = this.F;
                    float f14 = f3 + f13;
                    if (f14 >= 0.0f) {
                        f10 = f14 > 1.0f ? 1.0f : f14;
                    }
                    if (f10 != f13) {
                        this.B = x2;
                        setThumbPosition(f10);
                    }
                    return true;
                }
            } else if (actionMasked == 3) {
                if (this.f682z == 2) {
                    this.f682z = 0;
                    if (motionEvent.getAction() == 1) {
                        z10 = false;
                    } else {
                        z10 = false;
                    }
                    zIsChecked = isChecked();
                    if (z10) {
                        velocityTracker.computeCurrentVelocity(1000);
                        xVelocity = velocityTracker.getXVelocity();
                        if (Math.abs(xVelocity) <= this.E) {
                            targetCheckedState = getTargetCheckedState();
                        } else if (c4.a(this)) {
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
                this.f682z = 0;
                velocityTracker.clear();
            }
        } else {
            float x4 = motionEvent.getX();
            float y9 = motionEvent.getY();
            if (isEnabled() && this.f666a != null) {
                int thumbOffset = getThumbOffset();
                Drawable drawable = this.f666a;
                Rect rect = this.W;
                drawable.getPadding(rect);
                int i11 = this.K - i9;
                int i12 = (this.J + thumbOffset) - i9;
                int i13 = this.I + i12 + rect.left + rect.right + i9;
                int i14 = this.M + i9;
                if (x4 > i12 && x4 < i13 && y9 > i11 && y9 < i14) {
                    this.f682z = 1;
                    this.B = x4;
                    this.C = y9;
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
            Object string = this.f678u;
            if (string == null) {
                string = getResources().getString(R$string.abc_capital_on);
            }
            Object obj = string;
            WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
            new androidx.core.view.a0(R$id.tag_state_description, CharSequence.class, 64, 30, 1).g(this, obj);
        } else {
            Object string2 = this.f680w;
            if (string2 == null) {
                string2 = getResources().getString(R$string.abc_capital_off);
            }
            Object obj2 = string2;
            WeakHashMap weakHashMap2 = androidx.core.view.t0.f1408a;
            new androidx.core.view.a0(R$id.tag_state_description, CharSequence.class, 64, 30, 1).g(this, obj2);
        }
        if (getWindowToken() == null || !androidx.core.view.h0.c(this)) {
            ObjectAnimator objectAnimator = this.T;
            if (objectAnimator != null) {
                objectAnimator.cancel();
            }
            setThumbPosition(zIsChecked ? 1.0f : 0.0f);
            return;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, f664a0, zIsChecked ? 1.0f : 0.0f);
        this.T = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setDuration(250L);
        h3.a(this.T, true);
        this.T.start();
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(callback);
    }

    public void setEmojiCompatEnabled(boolean z10) {
        getEmojiTextViewHelper().d(z10);
        setTextOnInternal(this.f678u);
        setTextOffInternal(this.f680w);
        requestLayout();
    }

    public final void setEnforceSwitchWidth(boolean z10) {
        this.N = z10;
        invalidate();
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    public void setShowText(boolean z10) {
        if (this.f681y != z10) {
            this.f681y = z10;
            requestLayout();
            if (z10) {
                d();
            }
        }
    }

    public void setSplitTrack(boolean z10) {
        this.f677t = z10;
        invalidate();
    }

    public void setSwitchMinWidth(int i9) {
        this.f675r = i9;
        requestLayout();
    }

    public void setSwitchPadding(int i9) {
        this.f676s = i9;
        requestLayout();
    }

    public void setSwitchTypeface(Typeface typeface) {
        TextPaint textPaint = this.O;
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
        Object string = this.f680w;
        if (string == null) {
            string = getResources().getString(R$string.abc_capital_off);
        }
        WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
        new androidx.core.view.a0(R$id.tag_state_description, CharSequence.class, 64, 30, 1).g(this, string);
    }

    public void setTextOn(CharSequence charSequence) {
        setTextOnInternal(charSequence);
        requestLayout();
        if (isChecked()) {
            Object string = this.f678u;
            if (string == null) {
                string = getResources().getString(R$string.abc_capital_on);
            }
            WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
            new androidx.core.view.a0(R$id.tag_state_description, CharSequence.class, 64, 30, 1).g(this, string);
        }
    }

    public void setThumbDrawable(Drawable drawable) {
        Drawable drawable2 = this.f666a;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f666a = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setThumbPosition(float f3) {
        this.F = f3;
        invalidate();
    }

    public void setThumbResource(int i9) {
        setThumbDrawable(hg.c.s(getContext(), i9));
    }

    public void setThumbTextPadding(int i9) {
        this.f674p = i9;
        requestLayout();
    }

    public void setThumbTintList(ColorStateList colorStateList) {
        this.f667b = colorStateList;
        this.d = true;
        a();
    }

    public void setThumbTintMode(PorterDuff.Mode mode) {
        this.c = mode;
        this.f668e = true;
        a();
    }

    public void setTrackDrawable(Drawable drawable) {
        Drawable drawable2 = this.f669f;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f669f = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setTrackResource(int i9) {
        setTrackDrawable(hg.c.s(getContext(), i9));
    }

    public void setTrackTintList(ColorStateList colorStateList) {
        this.f670g = colorStateList;
        this.f672i = true;
        b();
    }

    public void setTrackTintMode(PorterDuff.Mode mode) {
        this.f671h = mode;
        this.f673j = true;
        b();
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final void toggle() {
        setChecked(!isChecked());
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f666a || drawable == this.f669f;
    }

    public SwitchCompat(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.switchStyle);
    }

    public SwitchCompat(Context context, AttributeSet attributeSet, int i9) {
        Typeface typeface;
        Typeface typefaceCreate;
        int resourceId;
        super(context, attributeSet, i9);
        this.f667b = null;
        this.c = null;
        this.d = false;
        this.f668e = false;
        this.f670g = null;
        this.f671h = null;
        this.f672i = false;
        this.f673j = false;
        this.D = VelocityTracker.obtain();
        this.N = true;
        this.W = new Rect();
        j3.a(getContext(), this);
        TextPaint textPaint = new TextPaint(1);
        this.O = textPaint;
        textPaint.density = getResources().getDisplayMetrics().density;
        int[] iArr = R$styleable.SwitchCompat;
        n3 n3VarF = n3.f(context, attributeSet, iArr, i9, 0);
        WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
        androidx.core.view.q0.c(this, context, iArr, attributeSet, n3VarF.f820b, i9, 0);
        Drawable drawableB = n3VarF.b(R$styleable.SwitchCompat_android_thumb);
        this.f666a = drawableB;
        if (drawableB != null) {
            drawableB.setCallback(this);
        }
        Drawable drawableB2 = n3VarF.b(R$styleable.SwitchCompat_track);
        this.f669f = drawableB2;
        if (drawableB2 != null) {
            drawableB2.setCallback(this);
        }
        int i10 = R$styleable.SwitchCompat_android_textOn;
        TypedArray typedArray = n3VarF.f820b;
        setTextOnInternal(typedArray.getText(i10));
        setTextOffInternal(typedArray.getText(R$styleable.SwitchCompat_android_textOff));
        this.f681y = typedArray.getBoolean(R$styleable.SwitchCompat_showText, true);
        this.f674p = typedArray.getDimensionPixelSize(R$styleable.SwitchCompat_thumbTextPadding, 0);
        this.f675r = typedArray.getDimensionPixelSize(R$styleable.SwitchCompat_switchMinWidth, 0);
        this.f676s = typedArray.getDimensionPixelSize(R$styleable.SwitchCompat_switchPadding, 0);
        this.f677t = typedArray.getBoolean(R$styleable.SwitchCompat_splitTrack, false);
        ColorStateList colorStateListA = n3VarF.a(R$styleable.SwitchCompat_thumbTint);
        if (colorStateListA != null) {
            this.f667b = colorStateListA;
            this.d = true;
        }
        PorterDuff.Mode modeB = l1.b(typedArray.getInt(R$styleable.SwitchCompat_thumbTintMode, -1), null);
        if (this.c != modeB) {
            this.c = modeB;
            this.f668e = true;
        }
        if (this.d || this.f668e) {
            a();
        }
        ColorStateList colorStateListA2 = n3VarF.a(R$styleable.SwitchCompat_trackTint);
        if (colorStateListA2 != null) {
            this.f670g = colorStateListA2;
            this.f672i = true;
        }
        PorterDuff.Mode modeB2 = l1.b(typedArray.getInt(R$styleable.SwitchCompat_trackTintMode, -1), null);
        if (this.f671h != modeB2) {
            this.f671h = modeB2;
            this.f673j = true;
        }
        if (this.f672i || this.f673j) {
            b();
        }
        int resourceId2 = typedArray.getResourceId(R$styleable.SwitchCompat_switchTextAppearance, 0);
        if (resourceId2 != 0) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(resourceId2, R$styleable.TextAppearance);
            int i11 = R$styleable.TextAppearance_android_textColor;
            ColorStateList colorStateList = (!typedArrayObtainStyledAttributes.hasValue(i11) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(i11, 0)) == 0 || (colorStateList = r.g.c(resourceId, context)) == null) ? typedArrayObtainStyledAttributes.getColorStateList(i11) : colorStateList;
            if (colorStateList != null) {
                this.P = colorStateList;
            } else {
                this.P = getTextColors();
            }
            int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.TextAppearance_android_textSize, 0);
            if (dimensionPixelSize != 0) {
                float f3 = dimensionPixelSize;
                if (f3 != textPaint.getTextSize()) {
                    textPaint.setTextSize(f3);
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
                aVar.f8769a = context2.getResources().getConfiguration().locale;
                this.S = aVar;
            } else {
                this.S = null;
            }
            setTextOnInternal(this.f678u);
            setTextOffInternal(this.f680w);
            typedArrayObtainStyledAttributes.recycle();
        }
        new b1(this).f(attributeSet, i9);
        n3VarF.g();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.A = viewConfiguration.getScaledTouchSlop();
        this.E = viewConfiguration.getScaledMinimumFlingVelocity();
        getEmojiTextViewHelper().b(attributeSet, i9);
        refreshDrawableState();
        setChecked(isChecked());
    }
}
