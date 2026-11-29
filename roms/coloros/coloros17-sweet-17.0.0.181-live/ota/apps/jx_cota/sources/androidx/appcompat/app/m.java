package androidx.appcompat.app;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$id;
import androidx.appcompat.widget.v1;
import androidx.core.widget.NestedScrollView;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class m extends n0 implements DialogInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f400a;

    public m(ContextThemeWrapper contextThemeWrapper, int i7) {
        super(contextThemeWrapper, resolveDialogTheme(contextThemeWrapper, i7));
        this.f400a = new k(getContext(), this, getWindow());
    }

    public static int resolveDialogTheme(Context context, int i7) {
        if (((i7 >>> 24) & 255) >= 1) {
            return i7;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R$attr.alertDialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    @Override // androidx.appcompat.app.n0, androidx.activity.k, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        char c5;
        int i7;
        View view;
        int i10;
        int i11;
        ListAdapter listAdapter;
        View viewFindViewById;
        super.onCreate(bundle);
        k kVar = this.f400a;
        kVar.f351b.setContentView(kVar.J);
        int i12 = R$id.parentPanel;
        Window window = kVar.f352c;
        View viewFindViewById2 = window.findViewById(i12);
        int i13 = R$id.topPanel;
        View viewFindViewById3 = viewFindViewById2.findViewById(i13);
        int i14 = R$id.contentPanel;
        View viewFindViewById4 = viewFindViewById2.findViewById(i14);
        int i15 = R$id.buttonPanel;
        View viewFindViewById5 = viewFindViewById2.findViewById(i15);
        ViewGroup viewGroup = (ViewGroup) viewFindViewById2.findViewById(R$id.customPanel);
        View viewInflate = kVar.f356h;
        Context context = kVar.f350a;
        if (viewInflate == null) {
            viewInflate = kVar.f357i != 0 ? LayoutInflater.from(context).inflate(kVar.f357i, viewGroup, false) : null;
        }
        boolean z10 = viewInflate != null;
        if (z10 && k.a(viewInflate)) {
            c5 = 4;
        } else {
            c5 = 4;
            window.setFlags(131072, 131072);
        }
        if (z10) {
            FrameLayout frameLayout = (FrameLayout) window.findViewById(R$id.custom);
            frameLayout.addView(viewInflate, new ViewGroup.LayoutParams(-1, -1));
            if (kVar.f361n) {
                frameLayout.setPadding(kVar.j, kVar.f358k, kVar.f359l, kVar.f360m);
            }
            if (kVar.f355g != null) {
                ((LinearLayout.LayoutParams) ((v1) viewGroup.getLayoutParams())).weight = 0.0f;
            }
        } else {
            viewGroup.setVisibility(8);
        }
        View viewFindViewById6 = viewGroup.findViewById(i13);
        View viewFindViewById7 = viewGroup.findViewById(i14);
        View viewFindViewById8 = viewGroup.findViewById(i15);
        ViewGroup viewGroupB = k.b(viewFindViewById6, viewFindViewById3);
        ViewGroup viewGroupB2 = k.b(viewFindViewById7, viewFindViewById4);
        ViewGroup viewGroupB3 = k.b(viewFindViewById8, viewFindViewById5);
        NestedScrollView nestedScrollView = (NestedScrollView) window.findViewById(R$id.scrollView);
        kVar.A = nestedScrollView;
        nestedScrollView.setFocusable(false);
        kVar.A.setNestedScrollingEnabled(false);
        TextView textView = (TextView) viewGroupB2.findViewById(R.id.message);
        kVar.F = textView;
        if (textView != null) {
            CharSequence charSequence = kVar.f354f;
            if (charSequence != null) {
                textView.setText(charSequence);
            } else {
                textView.setVisibility(8);
                kVar.A.removeView(kVar.F);
                if (kVar.f355g != null) {
                    ViewGroup viewGroup2 = (ViewGroup) kVar.A.getParent();
                    int iIndexOfChild = viewGroup2.indexOfChild(kVar.A);
                    viewGroup2.removeViewAt(iIndexOfChild);
                    viewGroup2.addView(kVar.f355g, iIndexOfChild, new ViewGroup.LayoutParams(-1, -1));
                } else {
                    viewGroupB2.setVisibility(8);
                }
            }
        }
        Button button = (Button) viewGroupB3.findViewById(R.id.button1);
        kVar.f362o = button;
        a8.b0 b0Var = kVar.Q;
        button.setOnClickListener(b0Var);
        boolean zIsEmpty = TextUtils.isEmpty(kVar.f363p);
        int i16 = kVar.d;
        if (zIsEmpty && kVar.f365r == null) {
            kVar.f362o.setVisibility(8);
            i7 = 0;
        } else {
            kVar.f362o.setText(kVar.f363p);
            Drawable drawable = kVar.f365r;
            if (drawable != null) {
                drawable.setBounds(0, 0, i16, i16);
                kVar.f362o.setCompoundDrawables(kVar.f365r, null, null, null);
            }
            kVar.f362o.setVisibility(0);
            i7 = 1;
        }
        Button button2 = (Button) viewGroupB3.findViewById(R.id.button2);
        kVar.f366s = button2;
        button2.setOnClickListener(b0Var);
        if (TextUtils.isEmpty(kVar.f367t) && kVar.f369v == null) {
            kVar.f366s.setVisibility(8);
        } else {
            kVar.f366s.setText(kVar.f367t);
            Drawable drawable2 = kVar.f369v;
            if (drawable2 != null) {
                drawable2.setBounds(0, 0, i16, i16);
                kVar.f366s.setCompoundDrawables(kVar.f369v, null, null, null);
            }
            kVar.f366s.setVisibility(0);
            i7 |= 2;
        }
        Button button3 = (Button) viewGroupB3.findViewById(R.id.button3);
        kVar.f370w = button3;
        button3.setOnClickListener(b0Var);
        if (TextUtils.isEmpty(kVar.f371x) && kVar.f373z == null) {
            kVar.f370w.setVisibility(8);
            view = null;
        } else {
            kVar.f370w.setText(kVar.f371x);
            Drawable drawable3 = kVar.f373z;
            if (drawable3 != null) {
                drawable3.setBounds(0, 0, i16, i16);
                view = null;
                kVar.f370w.setCompoundDrawables(kVar.f373z, null, null, null);
            } else {
                view = null;
            }
            kVar.f370w.setVisibility(0);
            i7 |= 4;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R$attr.alertDialogCenterButtons, typedValue, true);
        if (typedValue.data == 0) {
            i10 = 2;
        } else if (i7 == 1) {
            Button button4 = kVar.f362o;
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button4.getLayoutParams();
            layoutParams.gravity = 1;
            layoutParams.weight = 0.5f;
            button4.setLayoutParams(layoutParams);
            i10 = 2;
        } else {
            i10 = 2;
            if (i7 == 2) {
                Button button5 = kVar.f366s;
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) button5.getLayoutParams();
                layoutParams2.gravity = 1;
                layoutParams2.weight = 0.5f;
                button5.setLayoutParams(layoutParams2);
            } else if (i7 == c5) {
                Button button6 = kVar.f370w;
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) button6.getLayoutParams();
                layoutParams3.gravity = 1;
                layoutParams3.weight = 0.5f;
                button6.setLayoutParams(layoutParams3);
            }
        }
        if (i7 == 0) {
            viewGroupB3.setVisibility(8);
        }
        if (kVar.G != null) {
            viewGroupB.addView(kVar.G, 0, new ViewGroup.LayoutParams(-1, -2));
            window.findViewById(R$id.title_template).setVisibility(8);
        } else {
            kVar.D = (ImageView) window.findViewById(R.id.icon);
            if (TextUtils.isEmpty(kVar.f353e) || !kVar.O) {
                window.findViewById(R$id.title_template).setVisibility(8);
                kVar.D.setVisibility(8);
                viewGroupB.setVisibility(8);
            } else {
                TextView textView2 = (TextView) window.findViewById(R$id.alertTitle);
                kVar.E = textView2;
                textView2.setText(kVar.f353e);
                int i17 = kVar.B;
                if (i17 != 0) {
                    kVar.D.setImageResource(i17);
                } else {
                    Drawable drawable4 = kVar.C;
                    if (drawable4 != null) {
                        kVar.D.setImageDrawable(drawable4);
                    } else {
                        kVar.E.setPadding(kVar.D.getPaddingLeft(), kVar.D.getPaddingTop(), kVar.D.getPaddingRight(), kVar.D.getPaddingBottom());
                        kVar.D.setVisibility(8);
                    }
                }
            }
        }
        boolean z11 = viewGroup.getVisibility() != 8;
        int i18 = (viewGroupB == null || viewGroupB.getVisibility() == 8) ? 0 : 1;
        boolean z12 = viewGroupB3.getVisibility() != 8;
        if (!z12 && (viewFindViewById = viewGroupB2.findViewById(R$id.textSpacerNoButtons)) != null) {
            viewFindViewById.setVisibility(0);
        }
        if (i18 != 0) {
            NestedScrollView nestedScrollView2 = kVar.A;
            if (nestedScrollView2 != null) {
                nestedScrollView2.setClipToPadding(true);
            }
            View viewFindViewById9 = (kVar.f354f == null && kVar.f355g == null) ? view : viewGroupB.findViewById(R$id.titleDividerNoCustom);
            i11 = 0;
            if (viewFindViewById9 != null) {
                viewFindViewById9.setVisibility(0);
            }
        } else {
            i11 = 0;
            View viewFindViewById10 = viewGroupB2.findViewById(R$id.textSpacerNoTitle);
            if (viewFindViewById10 != null) {
                viewFindViewById10.setVisibility(0);
            }
        }
        AlertController$RecycleListView alertController$RecycleListView = kVar.f355g;
        if (alertController$RecycleListView != null && (!z12 || i18 == 0)) {
            alertController$RecycleListView.setPadding(alertController$RecycleListView.getPaddingLeft(), i18 != 0 ? alertController$RecycleListView.getPaddingTop() : alertController$RecycleListView.f277a, alertController$RecycleListView.getPaddingRight(), z12 ? alertController$RecycleListView.getPaddingBottom() : alertController$RecycleListView.f278b);
        }
        if (!z11) {
            View view2 = kVar.f355g;
            if (view2 == null) {
                view2 = kVar.A;
            }
            if (view2 != null) {
                int i19 = (z12 ? i10 : i11) | i18;
                View viewFindViewById11 = window.findViewById(R$id.scrollIndicatorUp);
                View viewFindViewById12 = window.findViewById(R$id.scrollIndicatorDown);
                WeakHashMap weakHashMap = i0.o0.f6329a;
                i0.g0.d(view2, i19, 3);
                if (viewFindViewById11 != null) {
                    viewGroupB2.removeView(viewFindViewById11);
                }
                if (viewFindViewById12 != null) {
                    viewGroupB2.removeView(viewFindViewById12);
                }
            }
        }
        AlertController$RecycleListView alertController$RecycleListView2 = kVar.f355g;
        if (alertController$RecycleListView2 == null || (listAdapter = kVar.H) == null) {
            return;
        }
        alertController$RecycleListView2.setAdapter(listAdapter);
        int i20 = kVar.I;
        if (i20 > -1) {
            alertController$RecycleListView2.setItemChecked(i20, true);
            alertController$RecycleListView2.setSelection(i20);
        }
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i7, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f400a.A;
        if (nestedScrollView == null || !nestedScrollView.k(keyEvent)) {
            return super.onKeyDown(i7, keyEvent);
        }
        return true;
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i7, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f400a.A;
        if (nestedScrollView == null || !nestedScrollView.k(keyEvent)) {
            return super.onKeyUp(i7, keyEvent);
        }
        return true;
    }

    @Override // androidx.appcompat.app.n0, android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        k kVar = this.f400a;
        kVar.f353e = charSequence;
        TextView textView = kVar.E;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }
}
