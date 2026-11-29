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
    public final y f586a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z f587b;
    public final View c;
    public final FrameLayout d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ImageView f588e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final FrameLayout f589f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public androidx.core.view.f f590g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final w f591h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public d2 f592i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public PopupWindow.OnDismissListener f593j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f594p;

    public static class InnerLayout extends LinearLayout {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final int[] f595a = {R.attr.background};

        public InnerLayout(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            n3 n3VarE = n3.e(context, attributeSet, f595a);
            setBackgroundDrawable(n3VarE.b(0));
            n3VarE.g();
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
                viewTreeObserver.removeGlobalOnLayoutListener(this.f591h);
            }
        }
    }

    public final boolean b() {
        return getListPopupWindow().E.isShowing();
    }

    public u getDataModel() {
        this.f586a.getClass();
        return null;
    }

    public d2 getListPopupWindow() {
        if (this.f592i == null) {
            d2 d2Var = new d2(getContext());
            this.f592i = d2Var;
            d2Var.k(this.f586a);
            d2 d2Var2 = this.f592i;
            d2Var2.f739u = this;
            d2Var2.D = true;
            d2Var2.E.setFocusable(true);
            d2 d2Var3 = this.f592i;
            z zVar = this.f587b;
            d2Var3.f740v = zVar;
            d2Var3.E.setOnDismissListener(zVar);
        }
        return this.f592i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f586a.getClass();
        this.f594p = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f586a.getClass();
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeGlobalOnLayoutListener(this.f591h);
        }
        if (b()) {
            a();
        }
        this.f594p = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i9, int i10, int i11, int i12) {
        this.c.layout(0, 0, i11 - i9, i12 - i10);
        if (b()) {
            return;
        }
        a();
    }

    @Override // android.view.View
    public final void onMeasure(int i9, int i10) {
        if (this.f589f.getVisibility() != 0) {
            i10 = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i10), 1073741824);
        }
        View view = this.c;
        measureChild(view, i9, i10);
        setMeasuredDimension(view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    public void setActivityChooserModel(u uVar) {
        y yVar = this.f586a;
        yVar.f898a.f586a.getClass();
        yVar.notifyDataSetChanged();
        if (b()) {
            a();
            if (b() || !this.f594p) {
                return;
            }
            yVar.getClass();
            throw new IllegalStateException("No data model. Did you call #setDataModel?");
        }
    }

    public void setDefaultActionButtonContentDescription(int i9) {
    }

    public void setExpandActivityOverflowButtonContentDescription(int i9) {
        this.f588e.setContentDescription(getContext().getString(i9));
    }

    public void setExpandActivityOverflowButtonDrawable(Drawable drawable) {
        this.f588e.setImageDrawable(drawable);
    }

    public void setInitialActivityCount(int i9) {
    }

    public void setOnDismissListener(PopupWindow.OnDismissListener onDismissListener) {
        this.f593j = onDismissListener;
    }

    public void setProvider(androidx.core.view.f fVar) {
        this.f590g = fVar;
    }

    public ActivityChooserView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActivityChooserView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        int i10 = 1;
        int i11 = 0;
        new v(this, i11);
        this.f591h = new w(this, i11);
        int[] iArr = R$styleable.ActivityChooserView;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i9, 0);
        WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
        androidx.core.view.q0.c(this, context, iArr, attributeSet, typedArrayObtainStyledAttributes, i9, 0);
        typedArrayObtainStyledAttributes.getInt(R$styleable.ActivityChooserView_initialActivityCount, 4);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R$styleable.ActivityChooserView_expandActivityOverflowButtonDrawable);
        typedArrayObtainStyledAttributes.recycle();
        LayoutInflater.from(getContext()).inflate(R$layout.abc_activity_chooser_view, (ViewGroup) this, true);
        z zVar = new z(this);
        this.f587b = zVar;
        View viewFindViewById = findViewById(R$id.activity_chooser_view_content);
        this.c = viewFindViewById;
        viewFindViewById.getBackground();
        FrameLayout frameLayout = (FrameLayout) findViewById(R$id.default_activity_button);
        this.f589f = frameLayout;
        frameLayout.setOnClickListener(zVar);
        frameLayout.setOnLongClickListener(zVar);
        int i12 = R$id.image;
        FrameLayout frameLayout2 = (FrameLayout) findViewById(R$id.expand_activities_button);
        frameLayout2.setOnClickListener(zVar);
        frameLayout2.setAccessibilityDelegate(new x(0));
        frameLayout2.setOnTouchListener(new j(this, frameLayout2, i10));
        this.d = frameLayout2;
        ImageView imageView = (ImageView) frameLayout2.findViewById(i12);
        this.f588e = imageView;
        imageView.setImageDrawable(drawable);
        y yVar = new y(this);
        this.f586a = yVar;
        yVar.registerDataSetObserver(new v(this, i10));
        Resources resources = context.getResources();
        Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R$dimen.abc_config_prefDialogWidth));
    }
}
