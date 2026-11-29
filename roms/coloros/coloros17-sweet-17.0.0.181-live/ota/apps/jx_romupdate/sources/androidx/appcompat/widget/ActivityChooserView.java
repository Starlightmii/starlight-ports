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
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import defpackage.ac;
import defpackage.d1;
import defpackage.e1;
import defpackage.f1;
import defpackage.g1;
import defpackage.h1;
import defpackage.mg;
import defpackage.ng;
import defpackage.o2;
import defpackage.v0;
import java.lang.invoke.VarHandle;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class ActivityChooserView extends ViewGroup {
    public final g1 a;
    public final h1 b;
    public final View c;
    public final FrameLayout d;
    public final FrameLayout e;
    public final e1 f;
    public ListPopupWindow g;
    public boolean h;

    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    @RestrictTo
    public static class InnerLayout extends LinearLayout {
        public static final int[] a = {R.attr.background};

        public InnerLayout(Context context, AttributeSet attributeSet) {
            int resourceId;
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a);
            setBackgroundDrawable((!typedArrayObtainStyledAttributes.hasValue(0) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0)) == 0) ? typedArrayObtainStyledAttributes.getDrawable(0) : o2.a(context, resourceId));
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public ActivityChooserView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        int i2 = 0;
        new d1(this, i2);
        e1 e1Var = new e1(i2);
        e1Var.b = this;
        VarHandle.storeStoreFence();
        this.f = e1Var;
        int[] iArr = ac.e;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i, 0);
        WeakHashMap weakHashMap = ng.a;
        mg.a(this, context, iArr, attributeSet, typedArrayObtainStyledAttributes, i, 0);
        typedArrayObtainStyledAttributes.getInt(1, 4);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
        typedArrayObtainStyledAttributes.recycle();
        LayoutInflater.from(getContext()).inflate(com.oplus.romupdate.R.layout.abc_activity_chooser_view, (ViewGroup) this, true);
        h1 h1Var = new h1();
        h1Var.a = this;
        VarHandle.storeStoreFence();
        this.b = h1Var;
        View viewFindViewById = findViewById(com.oplus.romupdate.R.id.activity_chooser_view_content);
        this.c = viewFindViewById;
        viewFindViewById.getBackground();
        FrameLayout frameLayout = (FrameLayout) findViewById(com.oplus.romupdate.R.id.default_activity_button);
        this.e = frameLayout;
        frameLayout.setOnClickListener(h1Var);
        frameLayout.setOnLongClickListener(h1Var);
        FrameLayout frameLayout2 = (FrameLayout) findViewById(com.oplus.romupdate.R.id.expand_activities_button);
        frameLayout2.setOnClickListener(h1Var);
        frameLayout2.setAccessibilityDelegate(new f1());
        frameLayout2.setOnTouchListener(new v0(this, frameLayout2, 2));
        this.d = frameLayout2;
        ((ImageView) frameLayout2.findViewById(com.oplus.romupdate.R.id.image)).setImageDrawable(drawable);
        g1 g1Var = new g1(this);
        this.a = g1Var;
        g1Var.registerDataSetObserver(new d1(this, 1));
        Resources resources = context.getResources();
        Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(com.oplus.romupdate.R.dimen.abc_config_prefDialogWidth));
    }

    public final void a() {
        if (b().y.isShowing()) {
            b().dismiss();
            ViewTreeObserver viewTreeObserver = getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeGlobalOnLayoutListener(this.f);
            }
        }
    }

    public final ListPopupWindow b() {
        if (this.g == null) {
            ListPopupWindow listPopupWindow = new ListPopupWindow(getContext(), null, com.oplus.romupdate.R.attr.listPopupWindowStyle);
            this.g = listPopupWindow;
            listPopupWindow.o(this.a);
            ListPopupWindow listPopupWindow2 = this.g;
            listPopupWindow2.o = this;
            listPopupWindow2.x = true;
            listPopupWindow2.y.setFocusable(true);
            ListPopupWindow listPopupWindow3 = this.g;
            h1 h1Var = this.b;
            listPopupWindow3.p = h1Var;
            listPopupWindow3.y.setOnDismissListener(h1Var);
        }
        return this.g;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.getClass();
        this.h = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.getClass();
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeGlobalOnLayoutListener(this.f);
        }
        if (b().y.isShowing()) {
            a();
        }
        this.h = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.c.layout(0, 0, i3 - i, i4 - i2);
        if (b().y.isShowing()) {
            return;
        }
        a();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.e.getVisibility() != 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 1073741824);
        }
        View view = this.c;
        measureChild(view, i, i2);
        setMeasuredDimension(view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    public ActivityChooserView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
