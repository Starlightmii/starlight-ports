package com.oplus.systemui.plugins.r8;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.widget.NestedScrollView;
import androidx.lifecycle.Lifecycle$Event;
import com.oplus.systemui.plugins.R;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.v0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class DialogC0610v0 extends Dialog implements DialogInterface, InterfaceC0457pe {
    public C0512re b;
    public final C0667x1 c;
    public LayoutInflaterFactory2C0332l1 d;
    public final C0360m1 e;
    public final C0582u0 f;

    public DialogC0610v0(ContextThemeWrapper context, int i) {
        int i2;
        int iG = g(context, i);
        if (iG == 0) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue, true);
            i2 = typedValue.resourceId;
        } else {
            i2 = iG;
        }
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, i2);
        this.c = new C0667x1(new com.oplus.systemui.livealert.seedling.origin.x(7, this));
        this.e = new C0360m1(this);
        Z0 z0C = c();
        if (iG == 0) {
            TypedValue typedValue2 = new TypedValue();
            context.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue2, true);
            iG = typedValue2.resourceId;
        }
        ((LayoutInflaterFactory2C0332l1) z0C).N = iG;
        z0C.a();
        this.f = new C0582u0(getContext(), this, getWindow());
    }

    public static void b(DialogC0610v0 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        super.onBackPressed();
    }

    public static int g(Context context, int i) {
        if (((i >>> 24) & 255) >= 1) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0457pe
    public final C0512re a() {
        C0512re c0512re = this.b;
        if (c0512re != null) {
            return c0512re;
        }
        C0512re c0512re2 = new C0512re(this);
        this.b = c0512re2;
        return c0512re2;
    }

    @Override // android.app.Dialog
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        LayoutInflaterFactory2C0332l1 layoutInflaterFactory2C0332l1 = (LayoutInflaterFactory2C0332l1) c();
        layoutInflaterFactory2C0332l1.m();
        ((ViewGroup) layoutInflaterFactory2C0332l1.u.findViewById(android.R.id.content)).addView(view, layoutParams);
        layoutInflaterFactory2C0332l1.h.a(layoutInflaterFactory2C0332l1.g.getCallback());
    }

    public final Z0 c() {
        if (this.d == null) {
            int i = Z0.b;
            this.d = new LayoutInflaterFactory2C0332l1(this, this);
        }
        return this.d;
    }

    public final void d(Bundle bundle) {
        LayoutInflaterFactory2C0332l1 layoutInflaterFactory2C0332l1 = (LayoutInflaterFactory2C0332l1) c();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(layoutInflaterFactory2C0332l1.f);
        if (layoutInflaterFrom.getFactory() == null) {
            layoutInflaterFrom.setFactory2(layoutInflaterFactory2C0332l1);
        } else if (!(layoutInflaterFrom.getFactory2() instanceof LayoutInflaterFactory2C0332l1)) {
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
        e(bundle);
        c().a();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        super.dismiss();
        LayoutInflaterFactory2C0332l1 layoutInflaterFactory2C0332l1 = (LayoutInflaterFactory2C0332l1) c();
        Dialog dialog = layoutInflaterFactory2C0332l1.e;
        if (layoutInflaterFactory2C0332l1.S) {
            layoutInflaterFactory2C0332l1.g.getDecorView().removeCallbacks(layoutInflaterFactory2C0332l1.U);
        }
        layoutInflaterFactory2C0332l1.K = true;
        if (layoutInflaterFactory2C0332l1.M != -100) {
            Dialog dialog2 = layoutInflaterFactory2C0332l1.e;
        }
        LayoutInflaterFactory2C0332l1.b0.remove(layoutInflaterFactory2C0332l1.e.getClass().getName());
        C0221h1 c0221h1 = layoutInflaterFactory2C0332l1.Q;
        if (c0221h1 != null) {
            c0221h1.c();
        }
        C0221h1 c0221h2 = layoutInflaterFactory2C0332l1.R;
        if (c0221h2 != null) {
            c0221h2.c();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        getWindow().getDecorView();
        C0360m1 c0360m1 = this.e;
        if (c0360m1 == null) {
            return false;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    public final void e(Bundle bundle) {
        super.onCreate(bundle);
        getOnBackInvokedDispatcher();
        C0667x1 c0667x1 = this.c;
        c0667x1.getClass();
        Iterator itDescendingIterator = ((ArrayDeque) c0667x1.d).descendingIterator();
        if (itDescendingIterator.hasNext()) {
            itDescendingIterator.next().getClass();
            throw new ClassCastException();
        }
        C0512re c0512re = this.b;
        if (c0512re == null) {
            c0512re = new C0512re(this);
            this.b = c0512re;
        }
        c0512re.d(Lifecycle$Event.ON_CREATE);
    }

    public final void f() {
        C0512re c0512re = this.b;
        if (c0512re == null) {
            c0512re = new C0512re(this);
            this.b = c0512re;
        }
        c0512re.d(Lifecycle$Event.ON_DESTROY);
        this.b = null;
        super.onStop();
    }

    @Override // android.app.Dialog
    public final View findViewById(int i) {
        LayoutInflaterFactory2C0332l1 layoutInflaterFactory2C0332l1 = (LayoutInflaterFactory2C0332l1) c();
        layoutInflaterFactory2C0332l1.m();
        return layoutInflaterFactory2C0332l1.g.findViewById(i);
    }

    public final void h(CharSequence charSequence) {
        super.setTitle(charSequence);
        LayoutInflaterFactory2C0332l1 layoutInflaterFactory2C0332l1 = (LayoutInflaterFactory2C0332l1) c();
        layoutInflaterFactory2C0332l1.j = charSequence;
        InterfaceC0479q8 interfaceC0479q8 = layoutInflaterFactory2C0332l1.k;
        if (interfaceC0479q8 != null) {
            interfaceC0479q8.setWindowTitle(charSequence);
            return;
        }
        Lq lq = layoutInflaterFactory2C0332l1.i;
        if (lq == null) {
            TextView textView = layoutInflaterFactory2C0332l1.v;
            if (textView != null) {
                textView.setText(charSequence);
                return;
            }
            return;
        }
        Sn sn = (Sn) lq.e1;
        if (sn.g) {
            return;
        }
        sn.h = charSequence;
        if ((sn.b & 8) != 0) {
            Toolbar toolbar = sn.a;
            toolbar.setTitle(charSequence);
            if (sn.g) {
                Yp.f(toolbar.getRootView(), charSequence);
            }
        }
    }

    @Override // android.app.Dialog
    public final void invalidateOptionsMenu() {
        LayoutInflaterFactory2C0332l1 layoutInflaterFactory2C0332l1 = (LayoutInflaterFactory2C0332l1) c();
        if (layoutInflaterFactory2C0332l1.i != null) {
            layoutInflaterFactory2C0332l1.r().getClass();
            layoutInflaterFactory2C0332l1.s(0);
        }
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        C0667x1 c0667x1 = this.c;
        Iterator itDescendingIterator = ((ArrayDeque) c0667x1.d).descendingIterator();
        if (itDescendingIterator.hasNext()) {
            itDescendingIterator.next().getClass();
            throw new ClassCastException();
        }
        com.oplus.systemui.livealert.seedling.origin.x xVar = (com.oplus.systemui.livealert.seedling.origin.x) c0667x1.c;
        if (xVar != null) {
            xVar.run();
        }
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        int i;
        ListAdapter listAdapter;
        View viewFindViewById;
        d(bundle);
        C0582u0 c0582u0 = this.f;
        c0582u0.b.setContentView(c0582u0.q);
        Window window = c0582u0.c;
        View viewFindViewById2 = window.findViewById(R.id.parentPanel);
        View viewFindViewById3 = viewFindViewById2.findViewById(R.id.topPanel);
        View viewFindViewById4 = viewFindViewById2.findViewById(R.id.contentPanel);
        View viewFindViewById5 = viewFindViewById2.findViewById(R.id.buttonPanel);
        ViewGroup viewGroup = (ViewGroup) viewFindViewById2.findViewById(R.id.customPanel);
        window.setFlags(131072, 131072);
        viewGroup.setVisibility(8);
        View viewFindViewById6 = viewGroup.findViewById(R.id.topPanel);
        View viewFindViewById7 = viewGroup.findViewById(R.id.contentPanel);
        View viewFindViewById8 = viewGroup.findViewById(R.id.buttonPanel);
        ViewGroup viewGroupA = C0582u0.a(viewFindViewById6, viewFindViewById3);
        ViewGroup viewGroupA2 = C0582u0.a(viewFindViewById7, viewFindViewById4);
        ViewGroup viewGroupA3 = C0582u0.a(viewFindViewById8, viewFindViewById5);
        NestedScrollView nestedScrollView = (NestedScrollView) window.findViewById(R.id.scrollView);
        c0582u0.i = nestedScrollView;
        nestedScrollView.setFocusable(false);
        c0582u0.i.setNestedScrollingEnabled(false);
        TextView textView = (TextView) viewGroupA2.findViewById(android.R.id.message);
        c0582u0.m = textView;
        if (textView != null) {
            textView.setVisibility(8);
            c0582u0.i.removeView(c0582u0.m);
            if (c0582u0.e != null) {
                ViewGroup viewGroup2 = (ViewGroup) c0582u0.i.getParent();
                int iIndexOfChild = viewGroup2.indexOfChild(c0582u0.i);
                viewGroup2.removeViewAt(iIndexOfChild);
                viewGroup2.addView(c0582u0.e, iIndexOfChild, new ViewGroup.LayoutParams(-1, -1));
            } else {
                viewGroupA2.setVisibility(8);
            }
        }
        Button button = (Button) viewGroupA3.findViewById(android.R.id.button1);
        c0582u0.f = button;
        W w = c0582u0.w;
        button.setOnClickListener(w);
        if (TextUtils.isEmpty(null)) {
            c0582u0.f.setVisibility(8);
            i = 0;
        } else {
            c0582u0.f.setText((CharSequence) null);
            c0582u0.f.setVisibility(0);
            i = 1;
        }
        Button button2 = (Button) viewGroupA3.findViewById(android.R.id.button2);
        c0582u0.g = button2;
        button2.setOnClickListener(w);
        if (TextUtils.isEmpty(null)) {
            c0582u0.g.setVisibility(8);
        } else {
            c0582u0.g.setText((CharSequence) null);
            c0582u0.g.setVisibility(0);
            i |= 2;
        }
        Button button3 = (Button) viewGroupA3.findViewById(android.R.id.button3);
        c0582u0.h = button3;
        button3.setOnClickListener(w);
        if (TextUtils.isEmpty(null)) {
            c0582u0.h.setVisibility(8);
        } else {
            c0582u0.h.setText((CharSequence) null);
            c0582u0.h.setVisibility(0);
            i |= 4;
        }
        TypedValue typedValue = new TypedValue();
        c0582u0.a.getTheme().resolveAttribute(R.attr.alertDialogCenterButtons, typedValue, true);
        if (typedValue.data != 0) {
            if (i == 1) {
                Button button4 = c0582u0.f;
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button4.getLayoutParams();
                layoutParams.gravity = 1;
                layoutParams.weight = 0.5f;
                button4.setLayoutParams(layoutParams);
            } else if (i == 2) {
                Button button5 = c0582u0.g;
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) button5.getLayoutParams();
                layoutParams2.gravity = 1;
                layoutParams2.weight = 0.5f;
                button5.setLayoutParams(layoutParams2);
            } else if (i == 4) {
                Button button6 = c0582u0.h;
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) button6.getLayoutParams();
                layoutParams3.gravity = 1;
                layoutParams3.weight = 0.5f;
                button6.setLayoutParams(layoutParams3);
            }
        }
        if (i == 0) {
            viewGroupA3.setVisibility(8);
        }
        if (c0582u0.n != null) {
            viewGroupA.addView(c0582u0.n, 0, new ViewGroup.LayoutParams(-1, -2));
            window.findViewById(R.id.title_template).setVisibility(8);
        } else {
            c0582u0.k = (ImageView) window.findViewById(android.R.id.icon);
            if (TextUtils.isEmpty(c0582u0.d) || !c0582u0.u) {
                window.findViewById(R.id.title_template).setVisibility(8);
                c0582u0.k.setVisibility(8);
                viewGroupA.setVisibility(8);
            } else {
                TextView textView2 = (TextView) window.findViewById(R.id.alertTitle);
                c0582u0.l = textView2;
                textView2.setText(c0582u0.d);
                Drawable drawable = c0582u0.j;
                if (drawable != null) {
                    c0582u0.k.setImageDrawable(drawable);
                } else {
                    c0582u0.l.setPadding(c0582u0.k.getPaddingLeft(), c0582u0.k.getPaddingTop(), c0582u0.k.getPaddingRight(), c0582u0.k.getPaddingBottom());
                    c0582u0.k.setVisibility(8);
                }
            }
        }
        boolean z = viewGroup.getVisibility() != 8;
        int i2 = (viewGroupA == null || viewGroupA.getVisibility() == 8) ? 0 : 1;
        boolean z2 = viewGroupA3.getVisibility() != 8;
        if (!z2 && (viewFindViewById = viewGroupA2.findViewById(R.id.textSpacerNoButtons)) != null) {
            viewFindViewById.setVisibility(0);
        }
        if (i2 != 0) {
            NestedScrollView nestedScrollView2 = c0582u0.i;
            if (nestedScrollView2 != null) {
                nestedScrollView2.setClipToPadding(true);
            }
            View viewFindViewById9 = c0582u0.e != null ? viewGroupA.findViewById(R.id.titleDividerNoCustom) : null;
            if (viewFindViewById9 != null) {
                viewFindViewById9.setVisibility(0);
            }
        } else {
            View viewFindViewById10 = viewGroupA2.findViewById(R.id.textSpacerNoTitle);
            if (viewFindViewById10 != null) {
                viewFindViewById10.setVisibility(0);
            }
        }
        AlertController$RecycleListView alertController$RecycleListView = c0582u0.e;
        if (alertController$RecycleListView != null && (!z2 || i2 == 0)) {
            alertController$RecycleListView.setPadding(alertController$RecycleListView.getPaddingLeft(), i2 != 0 ? alertController$RecycleListView.getPaddingTop() : alertController$RecycleListView.b, alertController$RecycleListView.getPaddingRight(), z2 ? alertController$RecycleListView.getPaddingBottom() : alertController$RecycleListView.c);
        }
        if (!z) {
            View view = c0582u0.e;
            if (view == null) {
                view = c0582u0.i;
            }
            if (view != null) {
                int i3 = (z2 ? 2 : 0) | i2;
                View viewFindViewById11 = window.findViewById(R.id.scrollIndicatorUp);
                View viewFindViewById12 = window.findViewById(R.id.scrollIndicatorDown);
                WeakHashMap weakHashMap = Yp.a;
                Rp.d(view, i3, 3);
                if (viewFindViewById11 != null) {
                    viewGroupA2.removeView(viewFindViewById11);
                }
                if (viewFindViewById12 != null) {
                    viewGroupA2.removeView(viewFindViewById12);
                }
            }
        }
        AlertController$RecycleListView alertController$RecycleListView2 = c0582u0.e;
        if (alertController$RecycleListView2 == null || (listAdapter = c0582u0.o) == null) {
            return;
        }
        alertController$RecycleListView2.setAdapter(listAdapter);
        int i4 = c0582u0.p;
        if (i4 > -1) {
            alertController$RecycleListView2.setItemChecked(i4, true);
            alertController$RecycleListView2.setSelection(i4);
        }
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f.i;
        if (nestedScrollView == null || !nestedScrollView.j(keyEvent)) {
            return super.onKeyDown(i, keyEvent);
        }
        return true;
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f.i;
        if (nestedScrollView == null || !nestedScrollView.j(keyEvent)) {
            return super.onKeyUp(i, keyEvent);
        }
        return true;
    }

    @Override // android.app.Dialog
    public final void onStart() {
        super.onStart();
        C0512re c0512re = this.b;
        if (c0512re == null) {
            c0512re = new C0512re(this);
            this.b = c0512re;
        }
        c0512re.d(Lifecycle$Event.ON_RESUME);
    }

    @Override // android.app.Dialog
    public final void onStop() {
        C0552sq c0552sq;
        f();
        Lq lqR = ((LayoutInflaterFactory2C0332l1) c()).r();
        if (lqR == null || (c0552sq = lqR.s1) == null) {
            return;
        }
        c0552sq.a();
    }

    @Override // android.app.Dialog
    public final void setContentView(int i) {
        LayoutInflaterFactory2C0332l1 layoutInflaterFactory2C0332l1 = (LayoutInflaterFactory2C0332l1) c();
        layoutInflaterFactory2C0332l1.m();
        ViewGroup viewGroup = (ViewGroup) layoutInflaterFactory2C0332l1.u.findViewById(android.R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(layoutInflaterFactory2C0332l1.f).inflate(i, viewGroup);
        layoutInflaterFactory2C0332l1.h.a(layoutInflaterFactory2C0332l1.g.getCallback());
    }

    @Override // android.app.Dialog
    public final void setTitle(int i) {
        super.setTitle(i);
        Z0 z0C = c();
        String string = getContext().getString(i);
        LayoutInflaterFactory2C0332l1 layoutInflaterFactory2C0332l1 = (LayoutInflaterFactory2C0332l1) z0C;
        layoutInflaterFactory2C0332l1.j = string;
        InterfaceC0479q8 interfaceC0479q8 = layoutInflaterFactory2C0332l1.k;
        if (interfaceC0479q8 != null) {
            interfaceC0479q8.setWindowTitle(string);
            return;
        }
        Lq lq = layoutInflaterFactory2C0332l1.i;
        if (lq == null) {
            TextView textView = layoutInflaterFactory2C0332l1.v;
            if (textView != null) {
                textView.setText(string);
                return;
            }
            return;
        }
        Sn sn = (Sn) lq.e1;
        if (sn.g) {
            return;
        }
        sn.h = string;
        if ((sn.b & 8) != 0) {
            Toolbar toolbar = sn.a;
            toolbar.setTitle(string);
            if (sn.g) {
                Yp.f(toolbar.getRootView(), string);
            }
        }
    }

    @Override // android.app.Dialog
    public final void setContentView(View view) {
        LayoutInflaterFactory2C0332l1 layoutInflaterFactory2C0332l1 = (LayoutInflaterFactory2C0332l1) c();
        layoutInflaterFactory2C0332l1.m();
        ViewGroup viewGroup = (ViewGroup) layoutInflaterFactory2C0332l1.u.findViewById(android.R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        layoutInflaterFactory2C0332l1.h.a(layoutInflaterFactory2C0332l1.g.getCallback());
    }

    @Override // android.app.Dialog
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        LayoutInflaterFactory2C0332l1 layoutInflaterFactory2C0332l1 = (LayoutInflaterFactory2C0332l1) c();
        layoutInflaterFactory2C0332l1.m();
        ViewGroup viewGroup = (ViewGroup) layoutInflaterFactory2C0332l1.u.findViewById(android.R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        layoutInflaterFactory2C0332l1.h.a(layoutInflaterFactory2C0332l1.g.getCallback());
    }

    @Override // android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        h(charSequence);
        C0582u0 c0582u0 = this.f;
        c0582u0.d = charSequence;
        TextView textView = c0582u0.l;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }
}
