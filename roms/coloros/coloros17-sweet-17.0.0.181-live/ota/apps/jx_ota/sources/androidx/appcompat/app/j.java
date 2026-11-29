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
public final class j extends h0 implements DialogInterface {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h f480e;

    public j(ContextThemeWrapper contextThemeWrapper, int i9) {
        super(contextThemeWrapper, h(i9, contextThemeWrapper));
        this.f480e = new h(getContext(), this, getWindow());
    }

    public static int h(int i9, Context context) {
        if (((i9 >>> 24) & 255) >= 1) {
            return i9;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R$attr.alertDialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    public final Button g(int i9) {
        h hVar = this.f480e;
        if (i9 == -3) {
            return hVar.f464p;
        }
        if (i9 == -2) {
            return hVar.f461m;
        }
        if (i9 == -1) {
            return hVar.f458j;
        }
        hVar.getClass();
        return null;
    }

    @Override // androidx.appcompat.app.h0, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        int i9;
        int i10;
        ListAdapter listAdapter;
        View viewFindViewById;
        super.onCreate(bundle);
        h hVar = this.f480e;
        hVar.f452b.setContentView(hVar.B);
        int i11 = R$id.parentPanel;
        Window window = hVar.c;
        View viewFindViewById2 = window.findViewById(i11);
        int i12 = R$id.topPanel;
        View viewFindViewById3 = viewFindViewById2.findViewById(i12);
        int i13 = R$id.contentPanel;
        View viewFindViewById4 = viewFindViewById2.findViewById(i13);
        int i14 = R$id.buttonPanel;
        View viewFindViewById5 = viewFindViewById2.findViewById(i14);
        ViewGroup viewGroup = (ViewGroup) viewFindViewById2.findViewById(R$id.customPanel);
        View viewInflate = hVar.f455g;
        Context context = hVar.f451a;
        if (viewInflate == null) {
            viewInflate = hVar.f456h != 0 ? LayoutInflater.from(context).inflate(hVar.f456h, viewGroup, false) : null;
        }
        boolean z10 = viewInflate != null;
        if (!z10 || !h.a(viewInflate)) {
            window.setFlags(131072, 131072);
        }
        if (z10) {
            FrameLayout frameLayout = (FrameLayout) window.findViewById(R$id.custom);
            frameLayout.addView(viewInflate, new ViewGroup.LayoutParams(-1, -1));
            if (hVar.f457i) {
                frameLayout.setPadding(0, 0, 0, 0);
            }
            if (hVar.f454f != null) {
                ((LinearLayout.LayoutParams) ((v1) viewGroup.getLayoutParams())).weight = 0.0f;
            }
        } else {
            viewGroup.setVisibility(8);
        }
        View viewFindViewById6 = viewGroup.findViewById(i12);
        View viewFindViewById7 = viewGroup.findViewById(i13);
        View viewFindViewById8 = viewGroup.findViewById(i14);
        ViewGroup viewGroupB = h.b(viewFindViewById6, viewFindViewById3);
        ViewGroup viewGroupB2 = h.b(viewFindViewById7, viewFindViewById4);
        ViewGroup viewGroupB3 = h.b(viewFindViewById8, viewFindViewById5);
        NestedScrollView nestedScrollView = (NestedScrollView) window.findViewById(R$id.scrollView);
        hVar.f467s = nestedScrollView;
        nestedScrollView.setFocusable(false);
        hVar.f467s.setNestedScrollingEnabled(false);
        TextView textView = (TextView) viewGroupB2.findViewById(R.id.message);
        hVar.x = textView;
        if (textView != null) {
            CharSequence charSequence = hVar.f453e;
            if (charSequence != null) {
                textView.setText(charSequence);
            } else {
                textView.setVisibility(8);
                hVar.f467s.removeView(hVar.x);
                if (hVar.f454f != null) {
                    ViewGroup viewGroup2 = (ViewGroup) hVar.f467s.getParent();
                    int iIndexOfChild = viewGroup2.indexOfChild(hVar.f467s);
                    viewGroup2.removeViewAt(iIndexOfChild);
                    viewGroup2.addView(hVar.f454f, iIndexOfChild, new ViewGroup.LayoutParams(-1, -1));
                } else {
                    viewGroupB2.setVisibility(8);
                }
            }
        }
        Button button = (Button) viewGroupB3.findViewById(R.id.button1);
        hVar.f458j = button;
        a2.a0 a0Var = hVar.I;
        button.setOnClickListener(a0Var);
        if (TextUtils.isEmpty(hVar.f459k)) {
            hVar.f458j.setVisibility(8);
            i9 = 0;
        } else {
            hVar.f458j.setText(hVar.f459k);
            hVar.f458j.setVisibility(0);
            i9 = 1;
        }
        Button button2 = (Button) viewGroupB3.findViewById(R.id.button2);
        hVar.f461m = button2;
        button2.setOnClickListener(a0Var);
        if (TextUtils.isEmpty(hVar.f462n)) {
            hVar.f461m.setVisibility(8);
        } else {
            hVar.f461m.setText(hVar.f462n);
            hVar.f461m.setVisibility(0);
            i9 |= 2;
        }
        Button button3 = (Button) viewGroupB3.findViewById(R.id.button3);
        hVar.f464p = button3;
        button3.setOnClickListener(a0Var);
        if (TextUtils.isEmpty(hVar.f465q)) {
            hVar.f464p.setVisibility(8);
        } else {
            hVar.f464p.setText(hVar.f465q);
            hVar.f464p.setVisibility(0);
            i9 |= 4;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R$attr.alertDialogCenterButtons, typedValue, true);
        if (typedValue.data == 0) {
            i10 = 2;
        } else if (i9 == 1) {
            Button button4 = hVar.f458j;
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button4.getLayoutParams();
            layoutParams.gravity = 1;
            layoutParams.weight = 0.5f;
            button4.setLayoutParams(layoutParams);
            i10 = 2;
        } else {
            i10 = 2;
            if (i9 == 2) {
                Button button5 = hVar.f461m;
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) button5.getLayoutParams();
                layoutParams2.gravity = 1;
                layoutParams2.weight = 0.5f;
                button5.setLayoutParams(layoutParams2);
            } else if (i9 == 4) {
                Button button6 = hVar.f464p;
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) button6.getLayoutParams();
                layoutParams3.gravity = 1;
                layoutParams3.weight = 0.5f;
                button6.setLayoutParams(layoutParams3);
            }
        }
        if (i9 == 0) {
            viewGroupB3.setVisibility(8);
        }
        if (hVar.f472y != null) {
            viewGroupB.addView(hVar.f472y, 0, new ViewGroup.LayoutParams(-1, -2));
            window.findViewById(R$id.title_template).setVisibility(8);
        } else {
            hVar.f470v = (ImageView) window.findViewById(R.id.icon);
            if (TextUtils.isEmpty(hVar.d) || !hVar.G) {
                window.findViewById(R$id.title_template).setVisibility(8);
                hVar.f470v.setVisibility(8);
                viewGroupB.setVisibility(8);
            } else {
                TextView textView2 = (TextView) window.findViewById(R$id.alertTitle);
                hVar.f471w = textView2;
                textView2.setText(hVar.d);
                int i15 = hVar.f468t;
                if (i15 != 0) {
                    hVar.f470v.setImageResource(i15);
                } else {
                    Drawable drawable = hVar.f469u;
                    if (drawable != null) {
                        hVar.f470v.setImageDrawable(drawable);
                    } else {
                        hVar.f471w.setPadding(hVar.f470v.getPaddingLeft(), hVar.f470v.getPaddingTop(), hVar.f470v.getPaddingRight(), hVar.f470v.getPaddingBottom());
                        hVar.f470v.setVisibility(8);
                    }
                }
            }
        }
        boolean z11 = viewGroup.getVisibility() != 8;
        int i16 = (viewGroupB == null || viewGroupB.getVisibility() == 8) ? 0 : 1;
        boolean z12 = viewGroupB3.getVisibility() != 8;
        if (!z12 && (viewFindViewById = viewGroupB2.findViewById(R$id.textSpacerNoButtons)) != null) {
            viewFindViewById.setVisibility(0);
        }
        if (i16 != 0) {
            NestedScrollView nestedScrollView2 = hVar.f467s;
            if (nestedScrollView2 != null) {
                nestedScrollView2.setClipToPadding(true);
            }
            View viewFindViewById9 = (hVar.f453e == null && hVar.f454f == null) ? null : viewGroupB.findViewById(R$id.titleDividerNoCustom);
            if (viewFindViewById9 != null) {
                viewFindViewById9.setVisibility(0);
            }
        } else {
            View viewFindViewById10 = viewGroupB2.findViewById(R$id.textSpacerNoTitle);
            if (viewFindViewById10 != null) {
                viewFindViewById10.setVisibility(0);
            }
        }
        AlertController$RecycleListView alertController$RecycleListView = hVar.f454f;
        if (alertController$RecycleListView != null) {
            alertController$RecycleListView.getClass();
            if (!z12 || i16 == 0) {
                alertController$RecycleListView.setPadding(alertController$RecycleListView.getPaddingLeft(), i16 != 0 ? alertController$RecycleListView.getPaddingTop() : alertController$RecycleListView.f371a, alertController$RecycleListView.getPaddingRight(), z12 ? alertController$RecycleListView.getPaddingBottom() : alertController$RecycleListView.f372b);
            }
        }
        if (!z11) {
            View view = hVar.f454f;
            if (view == null) {
                view = hVar.f467s;
            }
            if (view != null) {
                if (!z12) {
                    i10 = 0;
                }
                View viewFindViewById11 = window.findViewById(R$id.scrollIndicatorUp);
                View viewFindViewById12 = window.findViewById(R$id.scrollIndicatorDown);
                WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
                androidx.core.view.l0.d(view, i16 | i10, 3);
                if (viewFindViewById11 != null) {
                    viewGroupB2.removeView(viewFindViewById11);
                }
                if (viewFindViewById12 != null) {
                    viewGroupB2.removeView(viewFindViewById12);
                }
            }
        }
        AlertController$RecycleListView alertController$RecycleListView2 = hVar.f454f;
        if (alertController$RecycleListView2 == null || (listAdapter = hVar.f473z) == null) {
            return;
        }
        alertController$RecycleListView2.setAdapter(listAdapter);
        int i17 = hVar.A;
        if (i17 > -1) {
            alertController$RecycleListView2.setItemChecked(i17, true);
            alertController$RecycleListView2.setSelection(i17);
        }
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i9, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f480e.f467s;
        if (nestedScrollView == null || !nestedScrollView.h(keyEvent)) {
            return super.onKeyDown(i9, keyEvent);
        }
        return true;
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i9, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f480e.f467s;
        if (nestedScrollView == null || !nestedScrollView.h(keyEvent)) {
            return super.onKeyUp(i9, keyEvent);
        }
        return true;
    }

    @Override // androidx.appcompat.app.h0, android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        h hVar = this.f480e;
        hVar.d = charSequence;
        TextView textView = hVar.f471w;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }
}
