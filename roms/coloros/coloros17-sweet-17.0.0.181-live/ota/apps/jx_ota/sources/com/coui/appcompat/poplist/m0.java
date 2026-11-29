package com.coui.appcompat.poplist;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.w1;
import com.coui.appcompat.reddot.COUIHintRedDot;
import com.coui.appcompat.uiutil.AnimLevel;
import com.support.appcompat.R$attr;
import com.support.appcompat.R$style;
import com.support.listview.R$drawable;
import com.support.poplist.R$color;
import com.support.poplist.R$dimen;
import com.support.poplist.R$layout;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class m0 extends androidx.recyclerview.widget.t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f4067a;
    public ArrayList c;
    public AdapterView.OnItemClickListener d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f4069e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f4070f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f4071g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f4072h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f4073i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f4074j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f4075k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f4076l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f4077m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f4078n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f4079o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f4080p;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final ColorStateList f4083s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final ColorStateList f4084t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public RecyclerView f4085u;
    public static final Typeface x = Typeface.create("sans-serif-medium", 0);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final ColorDrawable f4065y = new ColorDrawable(0);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int[] f4066z = {R.attr.state_enabled, R.attr.state_selected};
    public static final int[] A = {-16842910};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.appcompat.widget.x f4068b = new androidx.appcompat.widget.x(2);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f4081q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f4082r = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f4086v = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public HashSet f4087w = null;

    public m0(Context context) {
        this.f4067a = context;
        Resources resources = context.getResources();
        this.f4069e = resources.getDimensionPixelSize(R$dimen.coui_popup_list_divider_height);
        this.f4070f = resources.getDimensionPixelSize(R$dimen.coui_popup_list_window_item_padding_top_and_bottom);
        this.f4071g = resources.getDimensionPixelSize(R$dimen.coui_popup_list_window_item_min_height);
        this.f4072h = resources.getDimensionPixelSize(R$dimen.coui_popup_list_default_divider_margin_horizontal);
        this.f4073i = resources.getDimensionPixelSize(R$dimen.coui_popup_list_group_divider_total_height);
        this.f4074j = resources.getDimensionPixelSize(R$dimen.coui_popup_list_window_horizontal_item_min_width);
        this.f4075k = resources.getDimensionPixelSize(R$dimen.coui_popup_list_window_horizontal_item_min_width_with_text);
        resources.getDimensionPixelSize(R$dimen.coui_popup_list_window_horizontal_item_icon_only_width);
        resources.getDimensionPixelSize(R$dimen.coui_popup_list_window_horizontal_item_icon_only_height);
        resources.getDimensionPixelSize(R$dimen.coui_popup_list_window_horizontal_item_text_min_height);
        resources.getDimensionPixelSize(R$dimen.coui_popup_list_window_horizontal_item_icon_only_padding_horizontal);
        this.f4076l = resources.getDimensionPixelSize(R$dimen.coui_popup_list_window_horizontal_item_text_padding_horizontal);
        resources.getDimensionPixelSize(R$dimen.coui_popup_list_window_horizontal_item_text_padding_vertical);
        resources.getDimensionPixelSize(R$dimen.coui_popup_list_window_horizontal_item_icon_only_edge_margin);
        resources.getDimensionPixelSize(R$dimen.coui_popup_list_window_horizontal_item_text_edge_margin);
        resources.getDimensionPixelSize(R$dimen.coui_popup_list_window_horizontal_item_icon_only_spacing_default);
        resources.getDimensionPixelSize(R$dimen.coui_popup_list_window_horizontal_item_text_spacing_default);
        resources.getDimensionPixelSize(R$dimen.coui_popup_list_window_horizontal_item_spacing_min);
        this.f4077m = resources.getDimensionPixelSize(R$dimen.coui_popup_list_window_horizontal_item_icon_size_icon_only);
        this.f4078n = resources.getDimensionPixelSize(R$dimen.coui_popup_list_window_horizontal_item_icon_size_with_text);
        this.f4079o = resources.getDimensionPixelSize(R$dimen.coui_popup_list_window_horizontal_item_icon_title_gap);
        int i9 = R$color.coui_popup_list_window_item_tint_selector;
        AnimLevel animLevel = b3.d.f2616a;
        this.f4083s = context.getResources().getColorStateList(i9, context.getTheme());
        this.f4084t = context.getResources().getColorStateList(R$color.coui_popup_list_window_item_status_icon_tint_selector, context.getTheme());
        a8.e.w(context, R$attr.couiColorError, com.support.appcompat.R$color.coui_color_error);
        this.f4080p = a8.e.w(context, R$attr.couiColorLabelSecondary, com.support.appcompat.R$color.coui_color_secondary_neutral);
    }

    public static void a(m0 m0Var, View view, o0 o0Var, int i9) {
        Context context = m0Var.f4067a;
        if (o0Var == null || !o0Var.a() || o0Var.d == 2 || (view.getBackground() instanceof d0)) {
            if (o0Var != null) {
                o0Var.a();
            }
            if (!(view.getBackground() instanceof s2.a)) {
                s2.a aVar = new s2.a(context, 1);
                aVar.f12927j = true;
                aVar.f12928p = false;
                aVar.e();
                c(aVar, view);
                view.setBackground(aVar);
            }
        } else {
            view.setBackground(new d0(context, null));
        }
        Drawable background = view.getBackground();
        if (background instanceof s2.a) {
            c((s2.a) background, view);
        }
    }

    public static void b(m0 m0Var, ImageView imageView, o0 o0Var) {
        if ((m0Var.f4086v & 1) != 0) {
            imageView.setVisibility(0);
            Drawable drawable = o0Var.f4101g;
            if (drawable == null) {
                drawable = null;
            }
            if ((o0Var.f4099e & 1) != 0) {
                ColorStateList colorStateList = m0Var.f4083s;
                if (drawable != null) {
                    drawable.setTint(f(colorStateList, o0Var, false));
                }
            }
            imageView.setSelected(o0Var.f4103i);
            imageView.setImageDrawable(drawable);
        } else {
            imageView.setVisibility(8);
        }
        imageView.setEnabled(o0Var.f4104j);
    }

    public static void c(s2.a aVar, View view) {
        float f3;
        Context context = view.getContext();
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R$dimen.coui_popup_list_window_mask_margin_horizontal);
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R$dimen.coui_popup_list_window_vertical_mask_radius);
        int width = view.getWidth();
        int height = view.getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        if (height == dimensionPixelSize2 * 2) {
            f3 = 1.0f;
        } else {
            if (s4.a.t() > 37) {
                dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R$dimen.coui_popup_list_window_vertical_mask_radius_16_1);
            }
            f3 = 3.0f;
        }
        RectF rectF = new RectF(dimensionPixelSize, 0, width - dimensionPixelSize, height);
        Path path = new Path();
        u4.d.J(path, rectF, dimensionPixelSize2, f3);
        aVar.f12933v = path;
    }

    public static int f(ColorStateList colorStateList, o0 o0Var, boolean z10) {
        if (!o0Var.f4104j) {
            return colorStateList.getColorForState(A, com.support.appcompat.R$color.coui_color_error);
        }
        int[] iArr = f4066z;
        if ((!z10 || o0Var.d == 0) && !o0Var.f4103i) {
            return colorStateList.getDefaultColor();
        }
        return colorStateList.getColorForState(iArr, com.support.appcompat.R$color.coui_color_error);
    }

    public final int d(int i9) {
        if (g(i9)) {
            return h(i9);
        }
        return -1;
    }

    public final o0 e(int i9) {
        int iH;
        if (this.c != null && g(i9) && (iH = h(i9)) >= 0 && iH < this.c.size()) {
            return (o0) this.c.get(iH);
        }
        return null;
    }

    public final boolean g(int i9) {
        ArrayList arrayList = this.c;
        if (arrayList != null && !arrayList.isEmpty()) {
            HashSet hashSet = this.f4087w;
            if (hashSet != null && !hashSet.isEmpty()) {
                int i10 = 0;
                int i11 = 0;
                for (int i12 = 0; i12 < this.c.size(); i12++) {
                    if (((o0) this.c.get(i12)) != null) {
                        if (this.f4087w.contains(Integer.valueOf(i12)) && i12 > 0) {
                            if (i10 + i11 == i9) {
                                return false;
                            }
                            i11++;
                        }
                        if (i10 + i11 == i9) {
                            return true;
                        }
                        i10++;
                    }
                }
                return false;
            }
            int i13 = 0;
            for (int i14 = 0; i14 < this.c.size(); i14++) {
                if (((o0) this.c.get(i14)) != null) {
                    if (i13 == i9) {
                        return true;
                    }
                    i13++;
                }
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.t0
    public final int getItemCount() {
        ArrayList arrayList = this.c;
        int i9 = 0;
        if (arrayList == null || arrayList.isEmpty()) {
            return 0;
        }
        HashSet hashSet = this.f4087w;
        if (hashSet == null || hashSet.isEmpty()) {
            int i10 = 0;
            while (i9 < this.c.size()) {
                if (((o0) this.c.get(i9)) != null) {
                    i10++;
                }
                i9++;
            }
            return i10;
        }
        int i11 = 0;
        int i12 = 0;
        while (i9 < this.c.size()) {
            if (((o0) this.c.get(i9)) != null) {
                if (this.f4087w.contains(Integer.valueOf(i9)) && i9 > 0) {
                    i12++;
                }
                i11++;
            }
            i9++;
        }
        return i11 + i12;
    }

    @Override // androidx.recyclerview.widget.t0
    public final int getItemViewType(int i9) {
        if (this.c == null) {
            Log.w("MixedPopupListAdapter", "getItemViewType: position=" + i9 + ", list is null");
            return 1;
        }
        if (!g(i9)) {
            return 4;
        }
        int iH = h(i9);
        if (iH < this.c.size()) {
            if (((o0) this.c.get(iH)) == null) {
                Log.w("MixedPopupListAdapter", "getItemViewType: position=" + i9 + ", item is null");
            }
            return 1;
        }
        Log.w("MixedPopupListAdapter", "getItemViewType: position=" + i9 + ", dataIndex=" + iH + " out of bounds");
        return 1;
    }

    public final int h(int i9) {
        ArrayList arrayList = this.c;
        if (arrayList != null && !arrayList.isEmpty()) {
            HashSet hashSet = this.f4087w;
            int i10 = 0;
            if (hashSet != null && !hashSet.isEmpty()) {
                int i11 = 0;
                int i12 = 0;
                while (i10 < this.c.size()) {
                    if (((o0) this.c.get(i10)) != null) {
                        if (this.f4087w.contains(Integer.valueOf(i10)) && i10 > 0) {
                            if (i11 + i12 == i9) {
                                return -1;
                            }
                            i12++;
                        }
                        if (i11 + i12 == i9) {
                            return i10;
                        }
                        i11++;
                    }
                    i10++;
                }
                return -1;
            }
            int i13 = 0;
            while (i10 < this.c.size()) {
                if (((o0) this.c.get(i10)) != null) {
                    if (i13 == i9) {
                        return i10;
                    }
                    i13++;
                }
                i10++;
            }
        }
        return -1;
    }

    @Override // androidx.recyclerview.widget.t0
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        this.f4085u = recyclerView;
    }

    @Override // androidx.recyclerview.widget.t0
    public final void onBindViewHolder(w1 w1Var, int i9) {
        int i10;
        if (this.c == null) {
            Log.w("MixedPopupListAdapter", "onBindViewHolder: position=" + i9 + ", list is null");
            return;
        }
        if (w1Var instanceof h0) {
            getItemViewType(i9);
            h0 h0Var = (h0) w1Var;
            View view = h0Var.itemView;
            WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
            androidx.core.view.e0.s(view, 2);
            h0Var.itemView.setForceDarkAllowed(false);
            m0 m0Var = h0Var.f4009a;
            int i11 = m0Var.f4073i;
            int i12 = (i11 - m0Var.f4069e) / 2;
            int i13 = m0Var.f4072h;
            h0Var.itemView.setLayoutParams(new androidx.recyclerview.widget.f1(-1, i11));
            h0Var.itemView.setBackground(new InsetDrawable((Drawable) new ColorDrawable(a8.e.v(R$attr.couiColorDivider, m0Var.f4067a)), i13, i12, i13, i12));
            h0Var.itemView.setFocusable(false);
            h0Var.itemView.setClickable(false);
            return;
        }
        if (!g(i9)) {
            Log.w("MixedPopupListAdapter", "onBindViewHolder: position=" + i9 + " is not a data index");
            return;
        }
        final int iH = h(i9);
        if (iH < 0 || iH >= this.c.size()) {
            Log.w("MixedPopupListAdapter", "onBindViewHolder: position=" + i9 + ", dataIndex=" + iH + " out of bounds");
            return;
        }
        final o0 o0Var = (o0) this.c.get(iH);
        if (o0Var == null) {
            Log.w("MixedPopupListAdapter", "onBindViewHolder: position=" + i9 + ", item is null");
            return;
        }
        if (w1Var instanceof k0) {
            k0 k0Var = (k0) w1Var;
            k0Var.c = o0Var;
            k0Var.d = iH;
            k0Var.f4030e = !TextUtils.isEmpty(o0Var.f4102h);
            View view2 = k0Var.itemView;
            j0 j0Var = k0Var.f4031f;
            view2.removeOnLayoutChangeListener(j0Var);
            k0Var.itemView.addOnLayoutChangeListener(j0Var);
            boolean z10 = k0Var.f4030e;
            TextView textView = k0Var.f4029b;
            m0 m0Var2 = k0Var.f4032g;
            if (z10) {
                m0Var2.getClass();
                textView.setTextAppearance(R$style.couiTextBodyXS);
            }
            if (z10) {
                ArrayList<o0> arrayList = m0Var2.c;
                if (arrayList == null || textView == null) {
                    Math.max(m0Var2.f4074j, m0Var2.f4075k);
                } else {
                    for (o0 o0Var2 : arrayList) {
                    }
                    int iCeil = (int) Math.ceil(0.0f);
                    int i14 = m0Var2.f4076l * 2;
                    Math.max(Math.max(m0Var2.f4074j, m0Var2.f4075k), Math.max(iCeil + i14, i14 + m0Var2.f4078n));
                }
            }
            if (k0Var.itemView != null) {
                ArrayList arrayList2 = m0Var2.c;
                if (arrayList2 != null && iH >= 0 && iH < arrayList2.size()) {
                    for (int i15 = 0; i15 < m0Var2.c.size(); i15++) {
                    }
                }
            } else {
                m0Var2.getClass();
            }
            ImageView imageView = k0Var.f4028a;
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            int i16 = z10 ? m0Var2.f4078n : m0Var2.f4077m;
            layoutParams.width = i16;
            layoutParams.height = i16;
            imageView.setLayoutParams(layoutParams);
            b(m0Var2, imageView, o0Var);
            if (z10) {
                if (!m0Var2.f4081q) {
                    m0Var2.f4081q = true;
                }
                textView.setTextAppearance(R$style.couiTextBodyXS);
                textView.setText(o0Var.f4102h);
                if (!TextUtils.isEmpty(null)) {
                    textView.setContentDescription(null);
                }
                textView.setMinLines(1);
                textView.setMaxLines(2);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                if ((o0Var.f4099e & 2) != 0) {
                    textView.setTextColor(f(m0Var2.f4083s, o0Var, false));
                }
                textView.setSelected(o0Var.f4103i);
                textView.setEnabled(o0Var.f4104j);
                textView.setVisibility(0);
                ViewGroup.LayoutParams layoutParams2 = textView.getLayoutParams();
                if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                    ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = m0Var2.f4079o;
                }
            } else {
                textView.setVisibility(8);
            }
            k0Var.itemView.setEnabled(o0Var.f4104j);
        } else if (w1Var instanceof i0) {
            i0 i0Var = (i0) w1Var;
            i0Var.getClass();
            String str = o0Var.f4102h;
            TextView textView2 = i0Var.f4013a;
            textView2.setText(str);
            if (!TextUtils.isEmpty(null)) {
                textView2.setContentDescription(null);
            }
            if (i0Var.f4014b.f4082r) {
                textView2.setTextSize(1, 12.0f);
            } else {
                v2.a.b(textView2, 5);
            }
            i0Var.itemView.setClickable(false);
        } else if (w1Var instanceof g0) {
            g0 g0Var = (g0) w1Var;
            g0Var.getClass();
            Log.e("MixedPopupListAdapter", "CustomViewHolder: customItemView is null for MENU_ITEM_TYPE_CUSTOM item");
            FrameLayout frameLayout = g0Var.f4004a;
            frameLayout.removeAllViews();
            frameLayout.setEnabled(o0Var.f4104j);
        } else if (w1Var instanceof l0) {
            l0 l0Var = (l0) w1Var;
            l0Var.f4038h = o0Var;
            l0Var.f4039i = iH;
            View view3 = l0Var.itemView;
            j0 j0Var2 = l0Var.f4040j;
            view3.removeOnLayoutChangeListener(j0Var2);
            l0Var.itemView.addOnLayoutChangeListener(j0Var2);
            View view4 = l0Var.itemView;
            m0 m0Var3 = l0Var.f4041k;
            if (view4 == null) {
                m0Var3.getClass();
            } else {
                view4.setMinimumHeight(m0Var3.f4071g);
                view4.setPadding(view4.getPaddingStart(), m0Var3.f4070f, view4.getPaddingEnd(), m0Var3.f4070f);
            }
            b(m0Var3, l0Var.f4033a, o0Var);
            boolean zIsEmpty = TextUtils.isEmpty(null);
            int i17 = R$style.couiTextBodyL;
            TextView textView3 = l0Var.f4034b;
            textView3.setTextAppearance(i17);
            if (o0Var.d == 2 && iH == 0) {
                textView3.setTypeface(x);
            } else {
                textView3.setTypeface(null);
            }
            textView3.setText(o0Var.f4102h);
            if (!TextUtils.isEmpty(null)) {
                textView3.setContentDescription(null);
            }
            if (m0Var3.f4082r) {
                textView3.setTextSize(1, 16.0f);
            } else {
                v2.a.b(textView3, 5);
            }
            if (zIsEmpty) {
                textView3.setMaxLines(3);
            } else {
                textView3.setMaxLines(2);
            }
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            textView3.setEllipsize(truncateAt);
            if ((o0Var.f4099e & 2) != 0) {
                textView3.setTextColor(f(m0Var3.f4083s, o0Var, false));
            }
            textView3.setSelected(o0Var.f4103i);
            textView3.setEnabled(o0Var.f4104j);
            boolean zIsEmpty2 = TextUtils.isEmpty(null);
            TextView textView4 = l0Var.c;
            if (zIsEmpty2) {
                textView4.setVisibility(8);
            } else {
                textView4.setVisibility(0);
                textView4.setTextAppearance(R$style.couiTextBodyXS);
                textView4.setText((CharSequence) null);
                if (m0Var3.f4082r) {
                    textView4.setTextSize(1, 12.0f);
                }
                textView4.setTextColor(m0Var3.f4080p);
                textView4.setMaxLines(2);
                textView4.setEllipsize(truncateAt);
                if (!TextUtils.isEmpty(null)) {
                    textView4.setContentDescription(null);
                }
            }
            boolean z11 = o0Var.c != -1;
            boolean z12 = o0Var.a() || o0Var.f4103i;
            Space space = l0Var.d;
            if (z11 || z12) {
                i10 = 8;
                space.setVisibility(4);
                Space space2 = l0Var.f4036f;
                if (z11 && z12) {
                    space2.setVisibility(4);
                } else {
                    space2.setVisibility(8);
                }
            } else {
                i10 = 8;
                space.setVisibility(8);
            }
            boolean z13 = o0Var.f4104j;
            LinearLayout linearLayout = l0Var.f4035e;
            if (z13) {
                linearLayout.setVisibility(0);
            } else {
                linearLayout.setVisibility(i10);
            }
            linearLayout.removeAllViews();
            int i18 = o0Var.c;
            Context context = m0Var3.f4067a;
            if (i18 == 0) {
                COUIHintRedDot cOUIHintRedDot = new COUIHintRedDot(context, null, com.support.reddot.R$style.Widget_COUI_COUIHintRedDot_Small);
                if (TextUtils.isEmpty(null)) {
                    cOUIHintRedDot.setPointNumber(o0Var.f4100f);
                    int i19 = o0Var.f4100f;
                    if (i19 == -1) {
                        cOUIHintRedDot.setPointMode(0);
                    } else if (i19 != 0) {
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
            boolean zA = o0Var.a();
            CheckBox checkBox = l0Var.f4037g;
            if (zA || o0Var.f4103i) {
                checkBox.setVisibility(0);
                Drawable drawableA = f4065y;
                if (o0Var.a()) {
                    Resources resources = context.getResources();
                    int i20 = R$drawable.coui_list_expandable_indicator;
                    Resources.Theme theme = context.getTheme();
                    ThreadLocal threadLocal = t.m.f13107a;
                    drawableA = t.h.a(resources, i20, theme);
                    ColorStateList colorStateList = m0Var3.f4084t;
                    if (drawableA != null) {
                        drawableA.setTint(f(colorStateList, o0Var, true));
                    }
                } else {
                    if (o0Var.f4103i) {
                        Resources resources2 = context.getResources();
                        int i21 = com.support.poplist.R$drawable.coui_menu_ic_checkbox;
                        Resources.Theme theme2 = context.getTheme();
                        ThreadLocal threadLocal2 = t.m.f13107a;
                        drawableA = t.h.a(resources2, i21, theme2);
                    }
                    if ((o0Var.f4099e & 4) != 0) {
                        ColorStateList colorStateList2 = m0Var3.f4084t;
                        if (drawableA != null) {
                            drawableA.setTint(f(colorStateList2, o0Var, true));
                        }
                    }
                }
                checkBox.setButtonDrawable(drawableA);
                checkBox.setChecked(o0Var.f4103i);
            } else {
                checkBox.setVisibility(8);
            }
            checkBox.setEnabled(o0Var.f4104j);
            l0Var.itemView.setEnabled(o0Var.f4104j);
        }
        w1Var.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.coui.appcompat.poplist.e0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view5) {
                AdapterView.OnItemClickListener onItemClickListener = this.f3974a.d;
                if (onItemClickListener != null) {
                    onItemClickListener.onItemClick(null, view5, iH, o0Var.f4097a);
                }
            }
        });
        if (o0Var.a()) {
            w1Var.itemView.setOnLongClickListener(null);
            w1Var.itemView.setOnTouchListener(null);
        } else {
            w1Var.itemView.setOnLongClickListener(null);
            w1Var.itemView.setOnTouchListener(null);
        }
        if ((w1Var instanceof k0) || (w1Var instanceof l0) || (w1Var instanceof i0) || (w1Var instanceof g0)) {
            w1Var.itemView.setAccessibilityDelegate(new f0(this, iH));
        }
    }

    @Override // androidx.recyclerview.widget.t0
    public final w1 onCreateViewHolder(ViewGroup viewGroup, int i9) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f4067a);
        if (i9 == 0) {
            return new k0(this, layoutInflaterFrom.inflate(R$layout.coui_popup_list_window_horizontal_item, viewGroup, false));
        }
        if (i9 == 2) {
            return new i0(this, layoutInflaterFrom.inflate(R$layout.coui_popup_list_window_header_item, viewGroup, false));
        }
        if (i9 == 3 || i9 == 4) {
            View view = new View(viewGroup.getContext());
            view.setLayoutParams(new androidx.recyclerview.widget.f1(-1, -2));
            return new h0(this, view);
        }
        if (i9 != 5) {
            return new l0(this, layoutInflaterFrom.inflate(R$layout.coui_popup_list_window_item, viewGroup, false));
        }
        FrameLayout frameLayout = new FrameLayout(viewGroup.getContext());
        frameLayout.setLayoutParams(new androidx.recyclerview.widget.f1(-1, -2));
        return new g0(frameLayout);
    }

    @Override // androidx.recyclerview.widget.t0
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        super.onDetachedFromRecyclerView(recyclerView);
        if (this.f4085u == recyclerView) {
            this.f4085u = null;
        }
    }

    @Override // androidx.recyclerview.widget.t0
    public final void onViewRecycled(w1 w1Var) {
        if (w1Var instanceof k0) {
            k0 k0Var = (k0) w1Var;
            k0Var.itemView.removeOnLayoutChangeListener(k0Var.f4031f);
        } else if (w1Var instanceof l0) {
            l0 l0Var = (l0) w1Var;
            l0Var.itemView.removeOnLayoutChangeListener(l0Var.f4040j);
        }
    }
}
