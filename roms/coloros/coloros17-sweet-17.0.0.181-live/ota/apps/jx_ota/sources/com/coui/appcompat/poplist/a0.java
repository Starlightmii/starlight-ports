package com.coui.appcompat.poplist;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.text.TextUtils;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import com.coui.appcompat.reddot.COUIHintRedDot;
import com.coui.appcompat.uiutil.AnimLevel;
import com.support.appcompat.R$attr;
import com.support.appcompat.R$style;
import com.support.listview.R$drawable;
import com.support.poplist.R$color;
import com.support.poplist.R$dimen;
import com.support.poplist.R$id;
import com.support.poplist.R$layout;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class a0 extends BaseAdapter {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f3899b;
    public final int c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3900e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f3901f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f3902g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f3903h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f3904i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f3905j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f3906p;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f3909t;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ColorStateList f3912w;
    public final ColorStateList x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public d0 f3913y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int[] f3897z = {R.attr.state_enabled, R.attr.state_selected};
    public static final int[] A = {-16842910};
    public static final ColorDrawable B = new ColorDrawable(0);
    public static final Typeface C = Typeface.create("sans-serif-medium", 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.appcompat.widget.x f3898a = new androidx.appcompat.widget.x(1);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f3907r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f3908s = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public HashSet f3911v = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public List f3910u = null;

    public a0(Context context) {
        this.f3899b = context;
        Resources resources = context.getResources();
        this.c = resources.getDimensionPixelSize(R$dimen.coui_popup_list_divider_height);
        this.d = resources.getDimensionPixelSize(R$dimen.coui_popup_list_group_divider_height);
        this.f3900e = resources.getDimensionPixelSize(R$dimen.coui_popup_list_padding_vertical);
        this.f3901f = resources.getDimensionPixelSize(R$dimen.coui_popup_list_window_item_padding_top_and_bottom);
        this.f3902g = resources.getDimensionPixelSize(R$dimen.coui_popup_list_window_header_item_min_height);
        this.f3903h = resources.getDimensionPixelSize(R$dimen.coui_popup_list_window_item_min_height);
        this.f3904i = resources.getDimensionPixelSize(R$dimen.coui_popup_list_default_divider_margin_start_with_icon);
        this.f3905j = resources.getDimensionPixelSize(R$dimen.coui_popup_list_default_divider_margin_horizontal);
        int i9 = R$color.coui_popup_list_window_item_tint_selector;
        AnimLevel animLevel = b3.d.f2616a;
        this.f3912w = context.getResources().getColorStateList(i9, context.getTheme());
        this.x = context.getResources().getColorStateList(R$color.coui_popup_list_window_item_status_icon_tint_selector, context.getTheme());
        a8.e.w(context, R$attr.couiColorError, com.support.appcompat.R$color.coui_color_error);
        this.f3906p = a8.e.w(context, R$attr.couiColorLabelSecondary, com.support.appcompat.R$color.coui_color_secondary_neutral);
    }

    public static int d(ColorStateList colorStateList, o0 o0Var, boolean z10) {
        if (!o0Var.f4104j) {
            return colorStateList.getColorForState(A, com.support.appcompat.R$color.coui_color_error);
        }
        int[] iArr = f3897z;
        if ((!z10 || o0Var.d == 0) && !o0Var.f4103i) {
            return colorStateList.getDefaultColor();
        }
        return colorStateList.getColorForState(iArr, com.support.appcompat.R$color.coui_color_error);
    }

    public static boolean e(int i9) {
        return i9 % 2 == 0;
    }

    public final void a(View view, int i9) {
        int size = this.f3910u.size();
        int i10 = this.f3903h;
        int i11 = this.f3900e;
        int i12 = this.f3901f;
        if (size == 1) {
            view.setMinimumHeight((i11 * 2) + i10);
            int i13 = i12 + i11;
            view.setPadding(view.getPaddingStart(), i13, view.getPaddingEnd(), i13);
        } else if (i9 == 0) {
            view.setMinimumHeight(i10 + i11);
            view.setPadding(view.getPaddingStart(), i11 + i12, view.getPaddingEnd(), i12);
        } else if (i9 == this.f3910u.size() - 1) {
            view.setMinimumHeight(i10 + i11);
            view.setPadding(view.getPaddingStart(), i12, view.getPaddingEnd(), i11 + i12);
        } else {
            view.setMinimumHeight(i10);
            view.setPadding(view.getPaddingStart(), i12, view.getPaddingEnd(), i12);
        }
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public final boolean areAllItemsEnabled() {
        return false;
    }

    public final void b(View view, o0 o0Var) {
        d0 d0Var;
        boolean zA = o0Var.a();
        Context context = this.f3899b;
        if (zA && o0Var.d != 2 && !(view.getBackground() instanceof d0)) {
            view.setBackground(new d0(context, null));
        } else if (o0Var.a() && o0Var.d == 2 && (d0Var = this.f3913y) != null) {
            view.setBackground(d0Var.x);
        } else if (!(view.getBackground() instanceof s2.a)) {
            s2.a aVar = new s2.a(context, 1);
            aVar.f12927j = false;
            aVar.f12928p = false;
            aVar.e();
            view.setBackground(aVar);
        }
        view.setOnTouchListener(new w(0));
    }

    public final View c(View view, boolean z10) {
        if (view == null) {
            Context context = this.f3899b;
            view = new View(context);
            WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
            androidx.core.view.e0.s(view, 2);
            view.setForceDarkAllowed(false);
            boolean z11 = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1;
            int i9 = this.f3904i;
            int i10 = this.f3905j;
            view.setBackground(new InsetDrawable((Drawable) new ColorDrawable(a8.e.v(R$attr.couiColorDivider, context)), (z11 || z10 || (this.f3907r & 1) == 0) ? i10 : i9, 0, (!z11 || z10 || (this.f3907r & 1) == 0) ? i10 : i9, 0));
            view.setLayoutParams(new ViewGroup.LayoutParams(-1, this.c));
            view.setFocusable(false);
        }
        return view;
    }

    public final void f(int i9) {
        if (i9 <= 0) {
            return;
        }
        int i10 = (i9 - 1) / 2;
        List list = this.f3910u;
        if (list == null || list.isEmpty()) {
            return;
        }
        ((o0) this.f3910u.get(i10)).getClass();
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        List list = this.f3910u;
        if (list == null || list.isEmpty()) {
            return 0;
        }
        return (this.f3910u.size() * 2) - 1;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i9) {
        int i10 = i9 / 2;
        if (i10 >= this.f3910u.size()) {
            return null;
        }
        return this.f3910u.get(i10);
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i9) {
        return i9;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final int getItemViewType(int i9) {
        if (!e(i9)) {
            f(i9);
            HashSet hashSet = this.f3911v;
            if (hashSet == null || !hashSet.contains(Integer.valueOf((i9 + 1) / 2))) {
                return 1;
            }
            f(i9);
            return 2;
        }
        int i10 = i9 / 2;
        List list = this.f3910u;
        if (list == null || list.isEmpty() || i10 >= this.f3910u.size()) {
            return 0;
        }
        ((o0) this.f3910u.get(i10)).getClass();
        return 0;
    }

    @Override // android.widget.Adapter
    public final View getView(int i9, View view, ViewGroup viewGroup) {
        y yVar;
        z zVar;
        View view2;
        View viewC;
        View view3 = view;
        int itemViewType = getItemViewType(i9);
        Context context = this.f3899b;
        if (itemViewType != 0) {
            if (itemViewType != 1 && itemViewType != 2) {
                if (itemViewType != 3 && itemViewType != 4) {
                    if (itemViewType != 5) {
                        Log.e("DefaultAdapter", "View type error!");
                        return null;
                    }
                }
            }
            if (itemViewType != 2) {
                viewC = itemViewType != 5 ? c(view3, false) : c(view3, true);
            } else if (this.f3909t && i9 == 1) {
                viewC = c(view3, false);
            } else {
                if (view3 == null) {
                    view2 = new View(context);
                    WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
                    androidx.core.view.e0.s(view2, 2);
                    view2.setForceDarkAllowed(false);
                    Resources resources = context.getResources();
                    int i10 = R$color.coui_popup_list_group_divider_color;
                    Resources.Theme theme = context.getTheme();
                    ThreadLocal threadLocal = t.m.f13107a;
                    view2.setBackgroundColor(t.i.a(resources, i10, theme));
                    view2.setLayoutParams(new ViewGroup.LayoutParams(-1, this.d));
                } else {
                    view2 = view3;
                }
                viewC = view2;
            }
            viewC.setFocusable(false);
            return viewC;
        }
        if (itemViewType == 3) {
            o0 o0Var = (o0) this.f3910u.get(i9 / 2);
            o0Var.getClass();
            Log.e("DefaultAdapter", "Popup list item custom view is null! Return an empty view.");
            View view4 = new View(viewGroup.getContext());
            if (view3 == null) {
                view4.setClickable(true);
                view3 = view4;
            }
            view3.setAccessibilityDelegate(new x(i9));
            b(view3, o0Var);
            view3.setEnabled(o0Var.f4104j);
            return view4;
        }
        if (itemViewType == 4) {
            int i11 = i9 / 2;
            if (view3 == null || !(view.getTag() instanceof y)) {
                y yVar2 = new y();
                View viewInflate = LayoutInflater.from(context).inflate(R$layout.coui_popup_list_window_header_item, viewGroup, false);
                yVar2.f4145a = (TextView) viewInflate.findViewById(R$id.popup_list_window_header_item_title);
                viewInflate.setClickable(false);
                viewInflate.setTag(yVar2);
                yVar = yVar2;
                view3 = viewInflate;
            } else {
                yVar = (y) view.getTag();
            }
            view3.setAccessibilityDelegate(new x(i9));
            a(view3, i11);
            view3.setMinimumHeight(this.f3902g);
            yVar.f4145a.setText(((o0) this.f3910u.get(i11)).f4102h);
            if (!TextUtils.isEmpty(null)) {
                yVar.f4145a.setContentDescription(null);
            }
            if (this.f3908s) {
                yVar.f4145a.setTextSize(1, 12.0f);
                return view3;
            }
            v2.a.b(yVar.f4145a, 5);
            return view3;
        }
        int i12 = i9 / 2;
        if (view3 == null || !(view.getTag() instanceof z)) {
            z zVar2 = new z();
            View viewInflate2 = LayoutInflater.from(context).inflate(R$layout.coui_popup_list_window_item, viewGroup, false);
            zVar2.f4148a = (ImageView) viewInflate2.findViewById(R$id.popup_list_window_item_icon);
            zVar2.f4149b = (TextView) viewInflate2.findViewById(R$id.popup_list_window_item_title);
            zVar2.c = (TextView) viewInflate2.findViewById(R$id.popup_list_window_item_description);
            zVar2.d = (Space) viewInflate2.findViewById(R$id.popup_list_window_item_title_end_gap);
            zVar2.f4150e = (LinearLayout) viewInflate2.findViewById(R$id.popup_list_window_item_hint_layout);
            zVar2.f4151f = (Space) viewInflate2.findViewById(R$id.popup_list_window_item_hint_end_gap);
            zVar2.f4152g = (CheckBox) viewInflate2.findViewById(R$id.popup_list_window_item_state_icon);
            viewInflate2.setClickable(true);
            CheckBox checkBox = zVar2.f4152g;
            if (checkBox != null) {
                checkBox.setAccessibilityDelegate(this.f3898a);
                zVar2.f4152g.setBackground(null);
            }
            viewInflate2.setTag(zVar2);
            zVar = zVar2;
            view3 = viewInflate2;
        } else {
            zVar = (z) view.getTag();
        }
        view3.setAccessibilityDelegate(new x(i9));
        a(view3, i12);
        o0 o0Var2 = (o0) this.f3910u.get(i12);
        ImageView imageView = zVar.f4148a;
        int i13 = this.f3907r & 1;
        ColorStateList colorStateList = this.f3912w;
        if (i13 != 0) {
            imageView.setVisibility(0);
            Drawable drawable = o0Var2.f4101g;
            if (drawable == null) {
                drawable = null;
            }
            if ((o0Var2.f4099e & 1) != 0 && drawable != null) {
                drawable.setTint(d(colorStateList, o0Var2, false));
            }
            imageView.setSelected(o0Var2.f4103i);
            imageView.setImageDrawable(drawable);
        } else {
            imageView.setVisibility(8);
        }
        imageView.setEnabled(o0Var2.f4104j);
        TextView textView = zVar.f4149b;
        boolean zIsEmpty = TextUtils.isEmpty(null);
        textView.setTextAppearance(R$style.couiTextBodyL);
        if (o0Var2.d == 2 && i9 == 0) {
            textView.setTypeface(C);
        } else {
            textView.setTypeface(null);
        }
        textView.setText(o0Var2.f4102h);
        if (!TextUtils.isEmpty(null)) {
            textView.setContentDescription(null);
        }
        if (this.f3908s) {
            textView.setTextSize(1, 16.0f);
        } else {
            v2.a.b(textView, 5);
        }
        if (zIsEmpty) {
            textView.setMaxLines(3);
        } else {
            textView.setMaxLines(2);
        }
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        if ((o0Var2.f4099e & 2) != 0) {
            textView.setTextColor(d(colorStateList, o0Var2, false));
        }
        textView.setSelected(o0Var2.f4103i);
        textView.setEnabled(o0Var2.f4104j);
        TextView textView2 = zVar.c;
        if (TextUtils.isEmpty(null)) {
            textView2.setVisibility(8);
        } else {
            textView2.setVisibility(0);
            textView2.setTextAppearance(R$style.couiTextBodyXS);
            textView2.setText((CharSequence) null);
            if (this.f3908s) {
                textView2.setTextSize(1, 12.0f);
            }
            textView2.setTextColor(this.f3906p);
            textView2.setMaxLines(2);
            textView2.setEllipsize(truncateAt);
            if (!TextUtils.isEmpty(null)) {
                textView2.setContentDescription(null);
            }
        }
        boolean z10 = o0Var2.c != -1;
        boolean z11 = o0Var2.a() || o0Var2.f4103i;
        if (z10 || z11) {
            zVar.d.setVisibility(4);
            if (z10 && z11) {
                zVar.f4151f.setVisibility(4);
            } else {
                zVar.f4151f.setVisibility(8);
            }
        } else {
            zVar.d.setVisibility(8);
        }
        LinearLayout linearLayout = zVar.f4150e;
        if (o0Var2.f4104j) {
            linearLayout.setVisibility(0);
        } else {
            linearLayout.setVisibility(8);
        }
        linearLayout.removeAllViews();
        if (o0Var2.c == 0) {
            COUIHintRedDot cOUIHintRedDot = new COUIHintRedDot(new ContextThemeWrapper(context, com.support.reddot.R$style.Widget_COUI_COUIHintRedDot_Small));
            if (TextUtils.isEmpty(null)) {
                cOUIHintRedDot.setPointNumber(o0Var2.f4100f);
                int i14 = o0Var2.f4100f;
                if (i14 == -1) {
                    cOUIHintRedDot.setPointMode(0);
                } else if (i14 != 0) {
                    cOUIHintRedDot.setPointMode(2);
                } else {
                    cOUIHintRedDot.setPointMode(1);
                }
            } else {
                cOUIHintRedDot.setPointMode(2);
                cOUIHintRedDot.setPointText(null);
            }
            linearLayout.addView(cOUIHintRedDot, new ViewGroup.LayoutParams(-2, -2));
        }
        CheckBox checkBox2 = zVar.f4152g;
        if (o0Var2.a() || o0Var2.f4103i) {
            checkBox2.setVisibility(0);
            Drawable drawableA = B;
            boolean zA = o0Var2.a();
            ColorStateList colorStateList2 = this.x;
            if (zA) {
                Resources resources2 = context.getResources();
                int i15 = R$drawable.coui_list_expandable_indicator;
                Resources.Theme theme2 = context.getTheme();
                ThreadLocal threadLocal2 = t.m.f13107a;
                drawableA = t.h.a(resources2, i15, theme2);
                if (drawableA != null) {
                    drawableA.setTint(d(colorStateList2, o0Var2, true));
                }
            } else {
                if (o0Var2.f4103i) {
                    Resources resources3 = context.getResources();
                    int i16 = com.support.poplist.R$drawable.coui_menu_ic_checkbox;
                    Resources.Theme theme3 = context.getTheme();
                    ThreadLocal threadLocal3 = t.m.f13107a;
                    drawableA = t.h.a(resources3, i16, theme3);
                }
                if ((o0Var2.f4099e & 4) != 0 && drawableA != null) {
                    drawableA.setTint(d(colorStateList2, o0Var2, true));
                }
            }
            checkBox2.setButtonDrawable(drawableA);
            checkBox2.setChecked(o0Var2.f4103i);
        } else {
            checkBox2.setVisibility(8);
        }
        checkBox2.setEnabled(o0Var2.f4104j);
        view3.setEnabled(o0Var2.f4104j);
        b(view3, o0Var2);
        return view3;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final int getViewTypeCount() {
        return 6;
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public final boolean isEnabled(int i9) {
        return e(i9);
    }
}
