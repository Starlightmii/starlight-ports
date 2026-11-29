package x4;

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
public final class u extends BaseAdapter {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int[] f10632t = {R.attr.state_enabled, R.attr.state_selected};

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int[] f10633u = {-16842910};

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final ColorDrawable f10634v = new ColorDrawable(0);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final Typeface f10635w = Typeface.create("sans-serif-medium", 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f10637b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10638c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f10639e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f10640f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f10641g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f10642h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f10643i;
    public final int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f10644k;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f10647n;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final ColorStateList f10650q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ColorStateList f10651r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public x f10652s;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.appcompat.widget.z f10636a = new androidx.appcompat.widget.z(1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f10645l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f10646m = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public HashSet f10649p = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public List f10648o = null;

    public u(Context context) {
        this.f10637b = context;
        Resources resources = context.getResources();
        this.f10638c = resources.getDimensionPixelSize(R$dimen.coui_popup_list_divider_height);
        this.d = resources.getDimensionPixelSize(R$dimen.coui_popup_list_group_divider_height);
        this.f10639e = resources.getDimensionPixelSize(R$dimen.coui_popup_list_padding_vertical);
        this.f10640f = resources.getDimensionPixelSize(R$dimen.coui_popup_list_window_item_padding_top_and_bottom);
        this.f10641g = resources.getDimensionPixelSize(R$dimen.coui_popup_list_window_header_item_min_height);
        this.f10642h = resources.getDimensionPixelSize(R$dimen.coui_popup_list_window_item_min_height);
        this.f10643i = resources.getDimensionPixelSize(R$dimen.coui_popup_list_default_divider_margin_start_with_icon);
        this.j = resources.getDimensionPixelSize(R$dimen.coui_popup_list_default_divider_margin_horizontal);
        this.f10650q = context.getResources().getColorStateList(R$color.coui_popup_list_window_item_tint_selector, context.getTheme());
        this.f10651r = context.getResources().getColorStateList(R$color.coui_popup_list_window_item_status_icon_tint_selector, context.getTheme());
        x1.j.e(context, R$attr.couiColorError, com.support.appcompat.R$color.coui_color_error);
        this.f10644k = x1.j.e(context, R$attr.couiColorLabelSecondary, com.support.appcompat.R$color.coui_color_secondary_neutral);
    }

    public static int d(ColorStateList colorStateList, f0 f0Var, boolean z10) {
        if (!f0Var.j) {
            return colorStateList.getColorForState(f10633u, com.support.appcompat.R$color.coui_color_error);
        }
        int[] iArr = f10632t;
        if ((!z10 || f0Var.d == 0) && !f0Var.f10535i) {
            return colorStateList.getDefaultColor();
        }
        return colorStateList.getColorForState(iArr, com.support.appcompat.R$color.coui_color_error);
    }

    public final void a(View view, int i7) {
        int size = this.f10648o.size();
        int i10 = this.f10642h;
        int i11 = this.f10639e;
        int i12 = this.f10640f;
        if (size == 1) {
            view.setMinimumHeight((i11 * 2) + i10);
            int i13 = i12 + i11;
            view.setPadding(view.getPaddingStart(), i13, view.getPaddingEnd(), i13);
        } else if (i7 == 0) {
            view.setMinimumHeight(i10 + i11);
            view.setPadding(view.getPaddingStart(), i11 + i12, view.getPaddingEnd(), i12);
        } else if (i7 == this.f10648o.size() - 1) {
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

    public final void b(View view, f0 f0Var) {
        x xVar;
        boolean zA = f0Var.a();
        Context context = this.f10637b;
        if (zA && f0Var.d != 2 && !(view.getBackground() instanceof x)) {
            view.setBackground(new x(context, null));
        } else if (f0Var.a() && f0Var.d == 2 && (xVar = this.f10652s) != null) {
            view.setBackground(xVar.f10682r);
        } else if (!(view.getBackground() instanceof l5.a)) {
            l5.a aVar = new l5.a(context, 1);
            aVar.j = false;
            aVar.f6959k = false;
            aVar.e();
            view.setBackground(aVar);
        }
        view.setOnTouchListener(new q());
    }

    public final View c(View view, boolean z10) {
        if (view == null) {
            Context context = this.f10637b;
            view = new View(context);
            WeakHashMap weakHashMap = i0.o0.f6329a;
            view.setImportantForAccessibility(2);
            view.setForceDarkAllowed(false);
            boolean z11 = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1;
            int i7 = this.f10643i;
            int i10 = this.j;
            view.setBackground(new InsetDrawable((Drawable) new ColorDrawable(x1.j.d(context, R$attr.couiColorDivider)), (z11 || z10 || (this.f10645l & 1) == 0) ? i10 : i7, 0, (!z11 || z10 || (this.f10645l & 1) == 0) ? i10 : i7, 0));
            view.setLayoutParams(new ViewGroup.LayoutParams(-1, this.f10638c));
            view.setFocusable(false);
        }
        return view;
    }

    public final void e(int i7) {
        if (i7 <= 0) {
            return;
        }
        int i10 = (i7 - 1) / 2;
        List list = this.f10648o;
        if (list == null || list.isEmpty()) {
            return;
        }
        ((f0) this.f10648o.get(i10)).getClass();
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        List list = this.f10648o;
        if (list == null || list.isEmpty()) {
            return 0;
        }
        return (this.f10648o.size() * 2) - 1;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i7) {
        int i10 = i7 / 2;
        if (i10 >= this.f10648o.size()) {
            return null;
        }
        return this.f10648o.get(i10);
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i7) {
        return i7;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final int getItemViewType(int i7) {
        if (i7 % 2 == 0) {
            int i10 = i7 / 2;
            List list = this.f10648o;
            if (list != null && !list.isEmpty() && i10 < this.f10648o.size()) {
                ((f0) this.f10648o.get(i10)).getClass();
            }
            return 0;
        }
        e(i7);
        HashSet hashSet = this.f10649p;
        if (hashSet == null || !hashSet.contains(Integer.valueOf((i7 + 1) / 2))) {
            return 1;
        }
        e(i7);
        return 2;
    }

    @Override // android.widget.Adapter
    public final View getView(int i7, View view, ViewGroup viewGroup) {
        s sVar;
        t tVar;
        View view2;
        View viewC;
        View view3 = view;
        int itemViewType = getItemViewType(i7);
        Context context = this.f10637b;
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
            } else if (this.f10647n && i7 == 1) {
                viewC = c(view3, false);
            } else {
                if (view3 == null) {
                    view2 = new View(context);
                    WeakHashMap weakHashMap = i0.o0.f6329a;
                    view2.setImportantForAccessibility(2);
                    view2.setForceDarkAllowed(false);
                    Resources resources = context.getResources();
                    int i10 = R$color.coui_popup_list_group_divider_color;
                    Resources.Theme theme = context.getTheme();
                    ThreadLocal threadLocal = z.n.f10869a;
                    view2.setBackgroundColor(z.i.a(resources, i10, theme));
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
            f0 f0Var = (f0) this.f10648o.get(i7 / 2);
            f0Var.getClass();
            Log.e("DefaultAdapter", "Popup list item custom view is null! Return an empty view.");
            View view4 = new View(viewGroup.getContext());
            if (view3 == null) {
                view4.setClickable(true);
                view3 = view4;
            }
            view3.setAccessibilityDelegate(new r(i7));
            b(view3, f0Var);
            view3.setEnabled(f0Var.j);
            return view4;
        }
        if (itemViewType == 4) {
            int i11 = i7 / 2;
            if (view3 == null || !(view3.getTag() instanceof s)) {
                s sVar2 = new s();
                View viewInflate = LayoutInflater.from(context).inflate(R$layout.coui_popup_list_window_header_item, viewGroup, false);
                sVar2.f10619a = (TextView) viewInflate.findViewById(R$id.popup_list_window_header_item_title);
                viewInflate.setClickable(false);
                viewInflate.setTag(sVar2);
                sVar = sVar2;
                view3 = viewInflate;
            } else {
                sVar = (s) view3.getTag();
            }
            view3.setAccessibilityDelegate(new r(i7));
            a(view3, i11);
            view3.setMinimumHeight(this.f10641g);
            sVar.f10619a.setText(((f0) this.f10648o.get(i11)).f10534h);
            if (!TextUtils.isEmpty(null)) {
                sVar.f10619a.setContentDescription(null);
            }
            if (this.f10646m) {
                sVar.f10619a.setTextSize(1, 12.0f);
                return view3;
            }
            q5.a.b(sVar.f10619a, 5);
            return view3;
        }
        int i12 = i7 / 2;
        if (view3 == null || !(view3.getTag() instanceof t)) {
            t tVar2 = new t();
            View viewInflate2 = LayoutInflater.from(context).inflate(R$layout.coui_popup_list_window_item, viewGroup, false);
            tVar2.f10623a = (ImageView) viewInflate2.findViewById(R$id.popup_list_window_item_icon);
            tVar2.f10624b = (TextView) viewInflate2.findViewById(R$id.popup_list_window_item_title);
            tVar2.f10625c = (TextView) viewInflate2.findViewById(R$id.popup_list_window_item_description);
            tVar2.d = (Space) viewInflate2.findViewById(R$id.popup_list_window_item_title_end_gap);
            tVar2.f10626e = (LinearLayout) viewInflate2.findViewById(R$id.popup_list_window_item_hint_layout);
            tVar2.f10627f = (Space) viewInflate2.findViewById(R$id.popup_list_window_item_hint_end_gap);
            tVar2.f10628g = (CheckBox) viewInflate2.findViewById(R$id.popup_list_window_item_state_icon);
            viewInflate2.setClickable(true);
            CheckBox checkBox = tVar2.f10628g;
            if (checkBox != null) {
                checkBox.setAccessibilityDelegate(this.f10636a);
                tVar2.f10628g.setBackground(null);
            }
            viewInflate2.setTag(tVar2);
            tVar = tVar2;
            view3 = viewInflate2;
        } else {
            tVar = (t) view3.getTag();
        }
        view3.setAccessibilityDelegate(new r(i7));
        a(view3, i12);
        f0 f0Var2 = (f0) this.f10648o.get(i12);
        ImageView imageView = tVar.f10623a;
        int i13 = this.f10645l & 1;
        ColorStateList colorStateList = this.f10650q;
        if (i13 != 0) {
            imageView.setVisibility(0);
            Drawable drawable = f0Var2.f10533g;
            if (drawable == null) {
                drawable = null;
            }
            if ((f0Var2.f10531e & 1) != 0 && drawable != null) {
                drawable.setTint(d(colorStateList, f0Var2, false));
            }
            imageView.setSelected(f0Var2.f10535i);
            imageView.setImageDrawable(drawable);
        } else {
            imageView.setVisibility(8);
        }
        imageView.setEnabled(f0Var2.j);
        TextView textView = tVar.f10624b;
        boolean zIsEmpty = TextUtils.isEmpty(null);
        textView.setTextAppearance(R$style.couiTextBodyL);
        if (f0Var2.d == 2 && i7 == 0) {
            textView.setTypeface(f10635w);
        } else {
            textView.setTypeface(null);
        }
        textView.setText(f0Var2.f10534h);
        if (!TextUtils.isEmpty(null)) {
            textView.setContentDescription(null);
        }
        if (this.f10646m) {
            textView.setTextSize(1, 16.0f);
        } else {
            q5.a.b(textView, 5);
        }
        if (zIsEmpty) {
            textView.setMaxLines(3);
        } else {
            textView.setMaxLines(2);
        }
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        if ((f0Var2.f10531e & 2) != 0) {
            textView.setTextColor(d(colorStateList, f0Var2, false));
        }
        textView.setSelected(f0Var2.f10535i);
        textView.setEnabled(f0Var2.j);
        TextView textView2 = tVar.f10625c;
        if (TextUtils.isEmpty(null)) {
            textView2.setVisibility(8);
        } else {
            textView2.setVisibility(0);
            textView2.setTextAppearance(R$style.couiTextBodyXS);
            textView2.setText((CharSequence) null);
            if (this.f10646m) {
                textView2.setTextSize(1, 12.0f);
            }
            textView2.setTextColor(this.f10644k);
            textView2.setMaxLines(2);
            textView2.setEllipsize(truncateAt);
            if (!TextUtils.isEmpty(null)) {
                textView2.setContentDescription(null);
            }
        }
        boolean z10 = f0Var2.f10530c != -1;
        boolean z11 = f0Var2.a() || f0Var2.f10535i;
        if (z10 || z11) {
            tVar.d.setVisibility(4);
            if (z10 && z11) {
                tVar.f10627f.setVisibility(4);
            } else {
                tVar.f10627f.setVisibility(8);
            }
        } else {
            tVar.d.setVisibility(8);
        }
        LinearLayout linearLayout = tVar.f10626e;
        if (f0Var2.j) {
            linearLayout.setVisibility(0);
        } else {
            linearLayout.setVisibility(8);
        }
        linearLayout.removeAllViews();
        if (f0Var2.f10530c == 0) {
            COUIHintRedDot cOUIHintRedDot = new COUIHintRedDot(new ContextThemeWrapper(context, com.support.reddot.R$style.Widget_COUI_COUIHintRedDot_Small));
            if (TextUtils.isEmpty(null)) {
                cOUIHintRedDot.setPointNumber(f0Var2.f10532f);
                int i14 = f0Var2.f10532f;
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
        CheckBox checkBox2 = tVar.f10628g;
        if (f0Var2.a() || f0Var2.f10535i) {
            checkBox2.setVisibility(0);
            Drawable drawableA = f10634v;
            boolean zA = f0Var2.a();
            ColorStateList colorStateList2 = this.f10651r;
            if (zA) {
                Resources resources2 = context.getResources();
                int i15 = R$drawable.coui_list_expandable_indicator;
                Resources.Theme theme2 = context.getTheme();
                ThreadLocal threadLocal2 = z.n.f10869a;
                drawableA = z.h.a(resources2, i15, theme2);
                if (drawableA != null) {
                    drawableA.setTint(d(colorStateList2, f0Var2, true));
                }
            } else {
                if (f0Var2.f10535i) {
                    Resources resources3 = context.getResources();
                    int i16 = com.support.poplist.R$drawable.coui_menu_ic_checkbox;
                    Resources.Theme theme3 = context.getTheme();
                    ThreadLocal threadLocal3 = z.n.f10869a;
                    drawableA = z.h.a(resources3, i16, theme3);
                }
                if ((f0Var2.f10531e & 4) != 0 && drawableA != null) {
                    drawableA.setTint(d(colorStateList2, f0Var2, true));
                }
            }
            checkBox2.setButtonDrawable(drawableA);
            checkBox2.setChecked(f0Var2.f10535i);
        } else {
            checkBox2.setVisibility(8);
        }
        checkBox2.setEnabled(f0Var2.j);
        view3.setEnabled(f0Var2.j);
        b(view3, f0Var2);
        return view3;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final int getViewTypeCount() {
        return 6;
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public final boolean isEnabled(int i7) {
        return i7 % 2 == 0;
    }
}
