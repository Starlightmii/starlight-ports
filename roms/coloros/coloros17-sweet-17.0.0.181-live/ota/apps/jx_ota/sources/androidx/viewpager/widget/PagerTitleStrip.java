package androidx.viewpager.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import java.util.ArrayList;
import p0.c;
import p0.d;
import p0.e;
import p0.i;

/* JADX INFO: loaded from: classes.dex */
@e
public class PagerTitleStrip extends ViewGroup {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int[] f2339t = {R.attr.textAppearance, R.attr.textSize, R.attr.textColor, R.attr.gravity};

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int[] f2340u = {R.attr.textAllCaps};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ViewPager f2341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f2342b;
    public final TextView c;
    public final TextView d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2343e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f2344f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f2345g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2346h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2347i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f2348j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final c f2349p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f2350r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f2351s;

    public PagerTitleStrip(Context context) {
        this(context, null);
    }

    private static void setSingleLineAllCaps(TextView textView) {
        Context context = textView.getContext();
        d dVar = new d();
        dVar.f12495a = context.getResources().getConfiguration().locale;
        textView.setTransformationMethod(dVar);
    }

    public final void a() {
        ViewPager viewPager = this.f2341a;
        if (viewPager != null) {
            this.f2343e = -1;
            this.f2344f = -1.0f;
            b(viewPager.getCurrentItem());
            requestLayout();
        }
    }

    public final void b(int i9) {
        this.f2347i = true;
        TextView textView = this.f2342b;
        textView.setText((CharSequence) null);
        TextView textView2 = this.c;
        textView2.setText((CharSequence) null);
        TextView textView3 = this.d;
        textView3.setText((CharSequence) null);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, (int) (((getWidth() - getPaddingLeft()) - getPaddingRight()) * 0.8f)), Integer.MIN_VALUE);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(Math.max(0, (getHeight() - getPaddingTop()) - getPaddingBottom()), Integer.MIN_VALUE);
        textView.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        textView2.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        textView3.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        this.f2343e = i9;
        if (!this.f2348j) {
            c(i9, this.f2344f, false);
        }
        this.f2347i = false;
    }

    public void c(int i9, float f3, boolean z10) {
        int i10;
        int i11;
        int i12;
        int i13;
        if (i9 != this.f2343e) {
            this.f2341a.getAdapter();
            b(i9);
        } else if (!z10 && f3 == this.f2344f) {
            return;
        }
        this.f2348j = true;
        TextView textView = this.f2342b;
        int measuredWidth = textView.getMeasuredWidth();
        TextView textView2 = this.c;
        int measuredWidth2 = textView2.getMeasuredWidth();
        TextView textView3 = this.d;
        int measuredWidth3 = textView3.getMeasuredWidth();
        int i14 = measuredWidth2 / 2;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i15 = paddingRight + i14;
        int i16 = (width - (paddingLeft + i14)) - i15;
        float f10 = f3 + 0.5f;
        if (f10 > 1.0f) {
            f10 -= 1.0f;
        }
        int i17 = ((width - i15) - ((int) (i16 * f10))) - i14;
        int i18 = measuredWidth2 + i17;
        int baseline = textView.getBaseline();
        int baseline2 = textView2.getBaseline();
        int baseline3 = textView3.getBaseline();
        int iMax = Math.max(Math.max(baseline, baseline2), baseline3);
        int i19 = iMax - baseline;
        int i20 = iMax - baseline2;
        int i21 = iMax - baseline3;
        int iMax2 = Math.max(Math.max(textView.getMeasuredHeight() + i19, textView2.getMeasuredHeight() + i20), textView3.getMeasuredHeight() + i21);
        int i22 = this.f2346h & 112;
        if (i22 != 16) {
            if (i22 != 80) {
                i11 = i19 + paddingTop;
                i12 = i20 + paddingTop;
                i13 = paddingTop + i21;
            } else {
                i10 = (height - paddingBottom) - iMax2;
            }
            textView2.layout(i17, i12, i18, textView2.getMeasuredHeight() + i12);
            int iMin = Math.min(paddingLeft, (i17 - this.f2345g) - measuredWidth);
            textView.layout(iMin, i11, measuredWidth + iMin, textView.getMeasuredHeight() + i11);
            int iMax3 = Math.max((width - paddingRight) - measuredWidth3, i18 + this.f2345g);
            textView3.layout(iMax3, i13, iMax3 + measuredWidth3, textView3.getMeasuredHeight() + i13);
            this.f2344f = f3;
            this.f2348j = false;
        }
        i10 = (((height - paddingTop) - paddingBottom) - iMax2) / 2;
        i11 = i19 + i10;
        i12 = i20 + i10;
        i13 = i10 + i21;
        textView2.layout(i17, i12, i18, textView2.getMeasuredHeight() + i12);
        int iMin2 = Math.min(paddingLeft, (i17 - this.f2345g) - measuredWidth);
        textView.layout(iMin2, i11, measuredWidth + iMin2, textView.getMeasuredHeight() + i11);
        int iMax4 = Math.max((width - paddingRight) - measuredWidth3, i18 + this.f2345g);
        textView3.layout(iMax4, i13, iMax4 + measuredWidth3, textView3.getMeasuredHeight() + i13);
        this.f2344f = f3;
        this.f2348j = false;
    }

    public int getMinHeight() {
        Drawable background = getBackground();
        if (background != null) {
            return background.getIntrinsicHeight();
        }
        return 0;
    }

    public int getTextSpacing() {
        return this.f2345g;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        if (!(parent instanceof ViewPager)) {
            throw new IllegalStateException("PagerTitleStrip must be a direct child of a ViewPager.");
        }
        ViewPager viewPager = (ViewPager) parent;
        viewPager.getAdapter();
        c cVar = this.f2349p;
        viewPager.L = cVar;
        if (viewPager.M == null) {
            viewPager.M = new ArrayList();
        }
        viewPager.M.add(cVar);
        this.f2341a = viewPager;
        a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ViewPager viewPager = this.f2341a;
        if (viewPager != null) {
            viewPager.getAdapter();
            a();
            ViewPager viewPager2 = this.f2341a;
            i iVar = viewPager2.L;
            viewPager2.L = null;
            ArrayList arrayList = viewPager2.M;
            if (arrayList != null) {
                arrayList.remove(this.f2349p);
            }
            this.f2341a = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i9, int i10, int i11, int i12) {
        if (this.f2341a != null) {
            float f3 = this.f2344f;
            if (f3 < 0.0f) {
                f3 = 0.0f;
            }
            c(this.f2343e, f3, true);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i9, int i10) {
        int iMax;
        if (View.MeasureSpec.getMode(i9) != 1073741824) {
            throw new IllegalStateException("Must measure with an exact width");
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i10, paddingBottom, -2);
        int size = View.MeasureSpec.getSize(i9);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i9, (int) (size * 0.2f), -2);
        this.f2342b.measure(childMeasureSpec2, childMeasureSpec);
        TextView textView = this.c;
        textView.measure(childMeasureSpec2, childMeasureSpec);
        this.d.measure(childMeasureSpec2, childMeasureSpec);
        if (View.MeasureSpec.getMode(i10) == 1073741824) {
            iMax = View.MeasureSpec.getSize(i10);
        } else {
            iMax = Math.max(getMinHeight(), textView.getMeasuredHeight() + paddingBottom);
        }
        setMeasuredDimension(size, View.resolveSizeAndState(iMax, i10, textView.getMeasuredState() << 16));
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.f2347i) {
            return;
        }
        super.requestLayout();
    }

    public void setGravity(int i9) {
        this.f2346h = i9;
        requestLayout();
    }

    public void setNonPrimaryAlpha(float f3) {
        int i9 = ((int) (f3 * 255.0f)) & 255;
        this.f2350r = i9;
        int i10 = (i9 << 24) | (this.f2351s & 16777215);
        this.f2342b.setTextColor(i10);
        this.d.setTextColor(i10);
    }

    public void setTextColor(int i9) {
        this.f2351s = i9;
        this.c.setTextColor(i9);
        int i10 = (this.f2350r << 24) | (this.f2351s & 16777215);
        this.f2342b.setTextColor(i10);
        this.d.setTextColor(i10);
    }

    public void setTextSpacing(int i9) {
        this.f2345g = i9;
        requestLayout();
    }

    public PagerTitleStrip(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2343e = -1;
        this.f2344f = -1.0f;
        this.f2349p = new c(this);
        TextView textView = new TextView(context);
        this.f2342b = textView;
        addView(textView);
        TextView textView2 = new TextView(context);
        this.c = textView2;
        addView(textView2);
        TextView textView3 = new TextView(context);
        this.d = textView3;
        addView(textView3);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f2339t);
        boolean z10 = false;
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        if (resourceId != 0) {
            textView.setTextAppearance(resourceId);
            textView2.setTextAppearance(resourceId);
            textView3.setTextAppearance(resourceId);
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        if (dimensionPixelSize != 0) {
            float f3 = dimensionPixelSize;
            textView.setTextSize(0, f3);
            textView2.setTextSize(0, f3);
            textView3.setTextSize(0, f3);
        }
        if (typedArrayObtainStyledAttributes.hasValue(2)) {
            int color = typedArrayObtainStyledAttributes.getColor(2, 0);
            textView.setTextColor(color);
            textView2.setTextColor(color);
            textView3.setTextColor(color);
        }
        this.f2346h = typedArrayObtainStyledAttributes.getInteger(3, 80);
        typedArrayObtainStyledAttributes.recycle();
        this.f2351s = textView2.getTextColors().getDefaultColor();
        setNonPrimaryAlpha(0.6f);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView2.setEllipsize(truncateAt);
        textView3.setEllipsize(truncateAt);
        if (resourceId != 0) {
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(resourceId, f2340u);
            z10 = typedArrayObtainStyledAttributes2.getBoolean(0, false);
            typedArrayObtainStyledAttributes2.recycle();
        }
        if (z10) {
            setSingleLineAllCaps(textView);
            setSingleLineAllCaps(textView2);
            setSingleLineAllCaps(textView3);
        } else {
            textView.setSingleLine();
            textView2.setSingleLine();
            textView3.setSingleLine();
        }
        this.f2345g = (int) (context.getResources().getDisplayMetrics().density * 16.0f);
    }
}
