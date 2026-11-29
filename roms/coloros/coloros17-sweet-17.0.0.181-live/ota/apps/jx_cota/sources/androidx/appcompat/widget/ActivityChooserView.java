package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import androidx.appcompat.R$dimen;
import androidx.appcompat.R$id;
import androidx.appcompat.R$layout;
import androidx.appcompat.R$styleable;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class ActivityChooserView extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a0 f513a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b0 f514b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f515c;
    public final FrameLayout d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ImageView f516e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final FrameLayout f517f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public i0.e f518g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final y f519h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public d2 f520i;
    public PopupWindow.OnDismissListener j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f521k;

    public static class InnerLayout extends LinearLayout {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final int[] f522a = {R.attr.background};

        public InnerLayout(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            l3 l3VarE = l3.e(context, attributeSet, f522a);
            setBackgroundDrawable(l3VarE.b(0));
            l3VarE.g();
        }
    }

    public ActivityChooserView(Context context) {
        this(context, null);
    }

    public final void a() {
        if (b()) {
            getListPopupWindow().dismiss();
            ViewTreeObserver viewTreeObserver = getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeGlobalOnLayoutListener(this.f519h);
            }
        }
    }

    public final boolean b() {
        return getListPopupWindow().f706y.isShowing();
    }

    public w getDataModel() {
        this.f513a.getClass();
        return null;
    }

    public d2 getListPopupWindow() {
        if (this.f520i == null) {
            d2 d2Var = new d2(getContext());
            this.f520i = d2Var;
            d2Var.k(this.f513a);
            d2 d2Var2 = this.f520i;
            d2Var2.f696o = this;
            d2Var2.f705x = true;
            d2Var2.f706y.setFocusable(true);
            d2 d2Var3 = this.f520i;
            b0 b0Var = this.f514b;
            d2Var3.f697p = b0Var;
            d2Var3.f706y.setOnDismissListener(b0Var);
        }
        return this.f520i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f513a.getClass();
        this.f521k = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f513a.getClass();
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeGlobalOnLayoutListener(this.f519h);
        }
        if (b()) {
            a();
        }
        this.f521k = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i7, int i10, int i11, int i12) {
        this.f515c.layout(0, 0, i11 - i7, i12 - i10);
        if (b()) {
            return;
        }
        a();
    }

    @Override // android.view.View
    public final void onMeasure(int i7, int i10) {
        if (this.f517f.getVisibility() != 0) {
            i10 = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i10), 1073741824);
        }
        View view = this.f515c;
        measureChild(view, i7, i10);
        setMeasuredDimension(view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    public void setActivityChooserModel(w wVar) {
        a0 a0Var = this.f513a;
        a0Var.f643a.f513a.getClass();
        a0Var.notifyDataSetChanged();
        if (b()) {
            a();
            if (b() || !this.f521k) {
                return;
            }
            a0Var.getClass();
            throw new IllegalStateException("No data model. Did you call #setDataModel?");
        }
    }

    public void setDefaultActionButtonContentDescription(int i7) {
    }

    public void setExpandActivityOverflowButtonContentDescription(int i7) {
        this.f516e.setContentDescription(getContext().getString(i7));
    }

    public void setExpandActivityOverflowButtonDrawable(Drawable drawable) {
        this.f516e.setImageDrawable(drawable);
    }

    public void setInitialActivityCount(int i7) {
    }

    public void setOnDismissListener(PopupWindow.OnDismissListener onDismissListener) {
        this.j = onDismissListener;
    }

    public void setProvider(i0.e eVar) {
        this.f518g = eVar;
    }

    public ActivityChooserView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActivityChooserView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        int i10 = 1;
        int i11 = 0;
        new x(this, i11);
        this.f519h = new y(i11, this);
        int[] iArr = R$styleable.ActivityChooserView;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i7, 0);
        WeakHashMap weakHashMap = i0.o0.f6329a;
        i0.l0.d(this, context, iArr, attributeSet, typedArrayObtainStyledAttributes, i7, 0);
        typedArrayObtainStyledAttributes.getInt(R$styleable.ActivityChooserView_initialActivityCount, 4);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R$styleable.ActivityChooserView_expandActivityOverflowButtonDrawable);
        typedArrayObtainStyledAttributes.recycle();
        LayoutInflater.from(getContext()).inflate(R$layout.abc_activity_chooser_view, (ViewGroup) this, true);
        b0 b0Var = new b0(this);
        this.f514b = b0Var;
        View viewFindViewById = findViewById(R$id.activity_chooser_view_content);
        this.f515c = viewFindViewById;
        viewFindViewById.getBackground();
        FrameLayout frameLayout = (FrameLayout) findViewById(R$id.default_activity_button);
        this.f517f = frameLayout;
        frameLayout.setOnClickListener(b0Var);
        frameLayout.setOnLongClickListener(b0Var);
        int i12 = R$id.image;
        FrameLayout frameLayout2 = (FrameLayout) findViewById(R$id.expand_activities_button);
        frameLayout2.setOnClickListener(b0Var);
        frameLayout2.setAccessibilityDelegate(new z(0));
        frameLayout2.setOnTouchListener(new l(this, frameLayout2, i10));
        this.d = frameLayout2;
        ImageView imageView = (ImageView) frameLayout2.findViewById(i12);
        this.f516e = imageView;
        imageView.setImageDrawable(drawable);
        a0 a0Var = new a0(this);
        this.f513a = a0Var;
        a0Var.registerDataSetObserver(new x(this, i10));
        Resources resources = context.getResources();
        Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R$dimen.abc_config_prefDialogWidth));
    }
}
