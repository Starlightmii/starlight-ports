package x4;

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
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.b1;
import androidx.recyclerview.widget.s1;
import com.coui.appcompat.reddot.COUIHintRedDot;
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
public final class d0 extends androidx.recyclerview.widget.p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f10495a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList f10497c;
    public AdapterView.OnItemClickListener d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f10498e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f10499f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f10500g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f10501h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f10502i;
    public final int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f10503k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f10504l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f10505m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f10506n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f10507o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f10508p;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final ColorStateList f10511s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final ColorStateList f10512t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public RecyclerView f10513u;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final Typeface f10492x = Typeface.create("sans-serif-medium", 0);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final ColorDrawable f10493y = new ColorDrawable(0);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int[] f10494z = {R.attr.state_enabled, R.attr.state_selected};
    public static final int[] A = {-16842910};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.appcompat.widget.z f10496b = new androidx.appcompat.widget.z(2);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f10509q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f10510r = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f10514v = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public HashSet f10515w = null;

    public d0(Context context) {
        this.f10495a = context;
        Resources resources = context.getResources();
        this.f10498e = resources.getDimensionPixelSize(R$dimen.coui_popup_list_divider_height);
        this.f10499f = resources.getDimensionPixelSize(R$dimen.coui_popup_list_window_item_padding_top_and_bottom);
        this.f10500g = resources.getDimensionPixelSize(R$dimen.coui_popup_list_window_item_min_height);
        this.f10501h = resources.getDimensionPixelSize(R$dimen.coui_popup_list_default_divider_margin_horizontal);
        this.f10502i = resources.getDimensionPixelSize(R$dimen.coui_popup_list_group_divider_total_height);
        this.j = resources.getDimensionPixelSize(R$dimen.coui_popup_list_window_horizontal_item_min_width);
        this.f10503k = resources.getDimensionPixelSize(R$dimen.coui_popup_list_window_horizontal_item_min_width_with_text);
        resources.getDimensionPixelSize(R$dimen.coui_popup_list_window_horizontal_item_icon_only_width);
        resources.getDimensionPixelSize(R$dimen.coui_popup_list_window_horizontal_item_icon_only_height);
        resources.getDimensionPixelSize(R$dimen.coui_popup_list_window_horizontal_item_text_min_height);
        resources.getDimensionPixelSize(R$dimen.coui_popup_list_window_horizontal_item_icon_only_padding_horizontal);
        this.f10504l = resources.getDimensionPixelSize(R$dimen.coui_popup_list_window_horizontal_item_text_padding_horizontal);
        resources.getDimensionPixelSize(R$dimen.coui_popup_list_window_horizontal_item_text_padding_vertical);
        resources.getDimensionPixelSize(R$dimen.coui_popup_list_window_horizontal_item_icon_only_edge_margin);
        resources.getDimensionPixelSize(R$dimen.coui_popup_list_window_horizontal_item_text_edge_margin);
        resources.getDimensionPixelSize(R$dimen.coui_popup_list_window_horizontal_item_icon_only_spacing_default);
        resources.getDimensionPixelSize(R$dimen.coui_popup_list_window_horizontal_item_text_spacing_default);
        resources.getDimensionPixelSize(R$dimen.coui_popup_list_window_horizontal_item_spacing_min);
        this.f10505m = resources.getDimensionPixelSize(R$dimen.coui_popup_list_window_horizontal_item_icon_size_icon_only);
        this.f10506n = resources.getDimensionPixelSize(R$dimen.coui_popup_list_window_horizontal_item_icon_size_with_text);
        this.f10507o = resources.getDimensionPixelSize(R$dimen.coui_popup_list_window_horizontal_item_icon_title_gap);
        this.f10511s = context.getResources().getColorStateList(R$color.coui_popup_list_window_item_tint_selector, context.getTheme());
        this.f10512t = context.getResources().getColorStateList(R$color.coui_popup_list_window_item_status_icon_tint_selector, context.getTheme());
        x1.j.e(context, R$attr.couiColorError, com.support.appcompat.R$color.coui_color_error);
        this.f10508p = x1.j.e(context, R$attr.couiColorLabelSecondary, com.support.appcompat.R$color.coui_color_secondary_neutral);
    }

    public static void a(d0 d0Var, ImageView imageView, f0 f0Var) {
        if ((d0Var.f10514v & 1) != 0) {
            imageView.setVisibility(0);
            Drawable drawable = f0Var.f10533g;
            if (drawable == null) {
                drawable = null;
            }
            if ((f0Var.f10531e & 1) != 0) {
                ColorStateList colorStateList = d0Var.f10511s;
                if (drawable != null) {
                    drawable.setTint(e(colorStateList, f0Var, false));
                }
            }
            imageView.setSelected(f0Var.f10535i);
            imageView.setImageDrawable(drawable);
        } else {
            imageView.setVisibility(8);
        }
        imageView.setEnabled(f0Var.j);
    }

    public static void b(d0 d0Var, View view, f0 f0Var) {
        Context context = d0Var.f10495a;
        if (f0Var == null || !f0Var.a() || f0Var.d == 2 || (view.getBackground() instanceof x)) {
            if (f0Var != null) {
                f0Var.a();
            }
            if (!(view.getBackground() instanceof l5.a)) {
                l5.a aVar = new l5.a(context, 1);
                aVar.j = true;
                aVar.f6959k = false;
                aVar.e();
                c(aVar, view);
                view.setBackground(aVar);
            }
        } else {
            view.setBackground(new x(context, null));
        }
        Drawable background = view.getBackground();
        if (background instanceof l5.a) {
            c((l5.a) background, view);
        }
    }

    public static void c(l5.a aVar, View view) {
        float f2;
        Context context = view.getContext();
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R$dimen.coui_popup_list_window_mask_margin_horizontal);
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R$dimen.coui_popup_list_window_vertical_mask_radius);
        int width = view.getWidth();
        int height = view.getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        if (height == dimensionPixelSize2 * 2) {
            f2 = 1.0f;
        } else {
            if (pa.d.l() > 37) {
                dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R$dimen.coui_popup_list_window_vertical_mask_radius_16_1);
            }
            f2 = 3.0f;
        }
        float f10 = f2;
        RectF rectF = new RectF(dimensionPixelSize, 0, width - dimensionPixelSize, height);
        Path path = new Path();
        b5.b.c(path, rectF, dimensionPixelSize2, f10, true, true);
        aVar.f6964p = path;
    }

    public static int e(ColorStateList colorStateList, f0 f0Var, boolean z10) {
        if (!f0Var.j) {
            return colorStateList.getColorForState(A, com.support.appcompat.R$color.coui_color_error);
        }
        int[] iArr = f10494z;
        if ((!z10 || f0Var.d == 0) && !f0Var.f10535i) {
            return colorStateList.getDefaultColor();
        }
        return colorStateList.getColorForState(iArr, com.support.appcompat.R$color.coui_color_error);
    }

    public final f0 d(int i7) {
        int iG;
        if (this.f10497c != null && f(i7) && (iG = g(i7)) >= 0 && iG < this.f10497c.size()) {
            return (f0) this.f10497c.get(iG);
        }
        return null;
    }

    public final boolean f(int i7) {
        ArrayList arrayList = this.f10497c;
        if (arrayList != null && !arrayList.isEmpty()) {
            HashSet hashSet = this.f10515w;
            if (hashSet == null || hashSet.isEmpty()) {
                int i10 = 0;
                for (int i11 = 0; i11 < this.f10497c.size(); i11++) {
                    if (((f0) this.f10497c.get(i11)) != null) {
                        if (i10 == i7) {
                            return true;
                        }
                        i10++;
                    }
                }
            } else {
                int i12 = 0;
                int i13 = 0;
                for (int i14 = 0; i14 < this.f10497c.size(); i14++) {
                    if (((f0) this.f10497c.get(i14)) != null) {
                        if (this.f10515w.contains(Integer.valueOf(i14)) && i14 > 0) {
                            if (i12 + i13 == i7) {
                                break;
                            }
                            i13++;
                        }
                        if (i12 + i13 == i7) {
                            return true;
                        }
                        i12++;
                    }
                }
            }
        }
        return false;
    }

    public final int g(int i7) {
        ArrayList arrayList = this.f10497c;
        if (arrayList == null || arrayList.isEmpty()) {
            return -1;
        }
        HashSet hashSet = this.f10515w;
        int i10 = 0;
        if (hashSet == null || hashSet.isEmpty()) {
            int i11 = 0;
            while (i10 < this.f10497c.size()) {
                if (((f0) this.f10497c.get(i10)) != null) {
                    if (i11 == i7) {
                        return i10;
                    }
                    i11++;
                }
                i10++;
            }
            return -1;
        }
        int i12 = 0;
        int i13 = 0;
        while (i10 < this.f10497c.size()) {
            if (((f0) this.f10497c.get(i10)) != null) {
                if (this.f10515w.contains(Integer.valueOf(i10)) && i10 > 0) {
                    if (i12 + i13 == i7) {
                        return -1;
                    }
                    i13++;
                }
                if (i12 + i13 == i7) {
                    return i10;
                }
                i12++;
            }
            i10++;
        }
        return -1;
    }

    @Override // androidx.recyclerview.widget.p0
    public final int getItemCount() {
        ArrayList arrayList = this.f10497c;
        int i7 = 0;
        if (arrayList == null || arrayList.isEmpty()) {
            return 0;
        }
        HashSet hashSet = this.f10515w;
        if (hashSet == null || hashSet.isEmpty()) {
            int i10 = 0;
            while (i7 < this.f10497c.size()) {
                if (((f0) this.f10497c.get(i7)) != null) {
                    i10++;
                }
                i7++;
            }
            return i10;
        }
        int i11 = 0;
        int i12 = 0;
        while (i7 < this.f10497c.size()) {
            if (((f0) this.f10497c.get(i7)) != null) {
                if (this.f10515w.contains(Integer.valueOf(i7)) && i7 > 0) {
                    i12++;
                }
                i11++;
            }
            i7++;
        }
        return i11 + i12;
    }

    @Override // androidx.recyclerview.widget.p0
    public final int getItemViewType(int i7) {
        if (this.f10497c == null) {
            Log.w("MixedPopupListAdapter", "getItemViewType: position=" + i7 + ", list is null");
            return 1;
        }
        if (!f(i7)) {
            return 4;
        }
        int iG = g(i7);
        if (iG < this.f10497c.size()) {
            if (((f0) this.f10497c.get(iG)) == null) {
                Log.w("MixedPopupListAdapter", "getItemViewType: position=" + i7 + ", item is null");
            }
            return 1;
        }
        Log.w("MixedPopupListAdapter", "getItemViewType: position=" + i7 + ", dataIndex=" + iG + " out of bounds");
        return 1;
    }

    @Override // androidx.recyclerview.widget.p0
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        this.f10513u = recyclerView;
    }

    @Override // androidx.recyclerview.widget.p0
    public final void onBindViewHolder(s1 s1Var, int i7) {
        int i10;
        if (this.f10497c == null) {
            Log.w("MixedPopupListAdapter", "onBindViewHolder: position=" + i7 + ", list is null");
            return;
        }
        if (s1Var instanceof z) {
            getItemViewType(i7);
            z zVar = (z) s1Var;
            View view = zVar.itemView;
            WeakHashMap weakHashMap = i0.o0.f6329a;
            view.setImportantForAccessibility(2);
            zVar.itemView.setForceDarkAllowed(false);
            d0 d0Var = zVar.f10696a;
            int i11 = d0Var.f10502i;
            int i12 = (i11 - d0Var.f10498e) / 2;
            int i13 = d0Var.f10501h;
            zVar.itemView.setLayoutParams(new b1(-1, i11));
            zVar.itemView.setBackground(new InsetDrawable((Drawable) new ColorDrawable(x1.j.d(d0Var.f10495a, R$attr.couiColorDivider)), i13, i12, i13, i12));
            zVar.itemView.setFocusable(false);
            zVar.itemView.setClickable(false);
            return;
        }
        if (!f(i7)) {
            Log.w("MixedPopupListAdapter", "onBindViewHolder: position=" + i7 + " is not a data index");
            return;
        }
        int iG = g(i7);
        if (iG < 0 || iG >= this.f10497c.size()) {
            Log.w("MixedPopupListAdapter", "onBindViewHolder: position=" + i7 + ", dataIndex=" + iG + " out of bounds");
            return;
        }
        f0 f0Var = (f0) this.f10497c.get(iG);
        if (f0Var == null) {
            Log.w("MixedPopupListAdapter", "onBindViewHolder: position=" + i7 + ", item is null");
            return;
        }
        if (s1Var instanceof b0) {
            b0 b0Var = (b0) s1Var;
            b0Var.f10477c = f0Var;
            boolean zIsEmpty = TextUtils.isEmpty(f0Var.f10534h);
            b0Var.d = !zIsEmpty;
            TextView textView = b0Var.f10476b;
            d0 d0Var2 = b0Var.f10478e;
            if (!zIsEmpty) {
                d0Var2.getClass();
                textView.setTextAppearance(R$style.couiTextBodyXS);
            }
            if (!zIsEmpty) {
                ArrayList arrayList = d0Var2.f10497c;
                if (arrayList == null || textView == null) {
                    Math.max(d0Var2.j, d0Var2.f10503k);
                } else {
                    int size = arrayList.size();
                    int i14 = 0;
                    while (i14 < size) {
                        Object obj = arrayList.get(i14);
                        i14++;
                    }
                    int iCeil = (int) Math.ceil(0.0f);
                    int i15 = d0Var2.f10504l * 2;
                    Math.max(Math.max(d0Var2.j, d0Var2.f10503k), Math.max(iCeil + i15, i15 + d0Var2.f10506n));
                }
            }
            if (b0Var.itemView != null) {
                ArrayList arrayList2 = d0Var2.f10497c;
                if (arrayList2 != null && iG >= 0 && iG < arrayList2.size()) {
                    for (int i16 = 0; i16 < d0Var2.f10497c.size(); i16++) {
                    }
                }
            } else {
                d0Var2.getClass();
            }
            ImageView imageView = b0Var.f10475a;
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            int i17 = !zIsEmpty ? d0Var2.f10506n : d0Var2.f10505m;
            layoutParams.width = i17;
            layoutParams.height = i17;
            imageView.setLayoutParams(layoutParams);
            a(d0Var2, imageView, f0Var);
            if (zIsEmpty) {
                textView.setVisibility(8);
            } else {
                if (!d0Var2.f10509q) {
                    d0Var2.f10509q = true;
                }
                textView.setTextAppearance(R$style.couiTextBodyXS);
                textView.setText(f0Var.f10534h);
                if (!TextUtils.isEmpty(null)) {
                    textView.setContentDescription(null);
                }
                textView.setMinLines(1);
                textView.setMaxLines(2);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                if ((f0Var.f10531e & 2) != 0) {
                    textView.setTextColor(e(d0Var2.f10511s, f0Var, false));
                }
                textView.setSelected(f0Var.f10535i);
                textView.setEnabled(f0Var.j);
                textView.setVisibility(0);
                ViewGroup.LayoutParams layoutParams2 = textView.getLayoutParams();
                if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                    ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = d0Var2.f10507o;
                }
            }
            b0Var.itemView.setEnabled(f0Var.j);
        } else if (s1Var instanceof a0) {
            a0 a0Var = (a0) s1Var;
            a0Var.getClass();
            String str = f0Var.f10534h;
            TextView textView2 = a0Var.f10458a;
            textView2.setText(str);
            if (!TextUtils.isEmpty(null)) {
                textView2.setContentDescription(null);
            }
            if (a0Var.f10459b.f10510r) {
                textView2.setTextSize(1, 12.0f);
            } else {
                q5.a.b(textView2, 5);
            }
            a0Var.itemView.setClickable(false);
        } else if (s1Var instanceof c0) {
            c0 c0Var = (c0) s1Var;
            c0Var.f10487h = f0Var;
            View view2 = c0Var.itemView;
            d0 d0Var3 = c0Var.f10488i;
            if (view2 == null) {
                d0Var3.getClass();
            } else {
                view2.setMinimumHeight(d0Var3.f10500g);
                view2.setPadding(view2.getPaddingStart(), d0Var3.f10499f, view2.getPaddingEnd(), d0Var3.f10499f);
            }
            a(d0Var3, c0Var.f10481a, f0Var);
            boolean zIsEmpty2 = TextUtils.isEmpty(null);
            int i18 = R$style.couiTextBodyL;
            TextView textView3 = c0Var.f10482b;
            textView3.setTextAppearance(i18);
            if (f0Var.d == 2 && iG == 0) {
                textView3.setTypeface(f10492x);
            } else {
                textView3.setTypeface(null);
            }
            textView3.setText(f0Var.f10534h);
            if (!TextUtils.isEmpty(null)) {
                textView3.setContentDescription(null);
            }
            if (d0Var3.f10510r) {
                textView3.setTextSize(1, 16.0f);
            } else {
                q5.a.b(textView3, 5);
            }
            if (zIsEmpty2) {
                textView3.setMaxLines(3);
            } else {
                textView3.setMaxLines(2);
            }
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            textView3.setEllipsize(truncateAt);
            if ((f0Var.f10531e & 2) != 0) {
                textView3.setTextColor(e(d0Var3.f10511s, f0Var, false));
            }
            textView3.setSelected(f0Var.f10535i);
            textView3.setEnabled(f0Var.j);
            boolean zIsEmpty3 = TextUtils.isEmpty(null);
            TextView textView4 = c0Var.f10483c;
            if (zIsEmpty3) {
                textView4.setVisibility(8);
            } else {
                textView4.setVisibility(0);
                textView4.setTextAppearance(R$style.couiTextBodyXS);
                textView4.setText((CharSequence) null);
                if (d0Var3.f10510r) {
                    textView4.setTextSize(1, 12.0f);
                }
                textView4.setTextColor(d0Var3.f10508p);
                textView4.setMaxLines(2);
                textView4.setEllipsize(truncateAt);
                if (!TextUtils.isEmpty(null)) {
                    textView4.setContentDescription(null);
                }
            }
            boolean z10 = f0Var.f10530c != -1;
            boolean z11 = f0Var.a() || f0Var.f10535i;
            Space space = c0Var.d;
            if (z10 || z11) {
                i10 = 8;
                space.setVisibility(4);
                Space space2 = c0Var.f10485f;
                if (z10 && z11) {
                    space2.setVisibility(4);
                } else {
                    space2.setVisibility(8);
                }
            } else {
                i10 = 8;
                space.setVisibility(8);
            }
            boolean z12 = f0Var.j;
            LinearLayout linearLayout = c0Var.f10484e;
            if (z12) {
                linearLayout.setVisibility(0);
            } else {
                linearLayout.setVisibility(i10);
            }
            linearLayout.removeAllViews();
            int i19 = f0Var.f10530c;
            Context context = d0Var3.f10495a;
            if (i19 == 0) {
                COUIHintRedDot cOUIHintRedDot = new COUIHintRedDot(context, null, com.support.reddot.R$style.Widget_COUI_COUIHintRedDot_Small);
                if (TextUtils.isEmpty(null)) {
                    cOUIHintRedDot.setPointNumber(f0Var.f10532f);
                    int i20 = f0Var.f10532f;
                    if (i20 == -1) {
                        cOUIHintRedDot.setPointMode(0);
                    } else if (i20 != 0) {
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
            boolean zA = f0Var.a();
            CheckBox checkBox = c0Var.f10486g;
            if (zA || f0Var.f10535i) {
                checkBox.setVisibility(0);
                Drawable drawableA = f10493y;
                if (f0Var.a()) {
                    Resources resources = context.getResources();
                    int i21 = R$drawable.coui_list_expandable_indicator;
                    Resources.Theme theme = context.getTheme();
                    ThreadLocal threadLocal = z.n.f10869a;
                    drawableA = z.h.a(resources, i21, theme);
                    ColorStateList colorStateList = d0Var3.f10512t;
                    if (drawableA != null) {
                        drawableA.setTint(e(colorStateList, f0Var, true));
                    }
                } else {
                    if (f0Var.f10535i) {
                        Resources resources2 = context.getResources();
                        int i22 = com.support.poplist.R$drawable.coui_menu_ic_checkbox;
                        Resources.Theme theme2 = context.getTheme();
                        ThreadLocal threadLocal2 = z.n.f10869a;
                        drawableA = z.h.a(resources2, i22, theme2);
                    }
                    if ((f0Var.f10531e & 4) != 0) {
                        ColorStateList colorStateList2 = d0Var3.f10512t;
                        if (drawableA != null) {
                            drawableA.setTint(e(colorStateList2, f0Var, true));
                        }
                    }
                }
                checkBox.setButtonDrawable(drawableA);
                checkBox.setChecked(f0Var.f10535i);
            } else {
                checkBox.setVisibility(8);
            }
            checkBox.setEnabled(f0Var.j);
            c0Var.itemView.setEnabled(f0Var.j);
        }
        s1Var.itemView.setOnClickListener(new f8.f(this, f0Var, iG));
        s1Var.itemView.setOnLongClickListener(null);
        if ((s1Var instanceof b0) || (s1Var instanceof c0) || (s1Var instanceof a0)) {
            s1Var.itemView.setAccessibilityDelegate(new y(this, iG));
        }
    }

    @Override // androidx.recyclerview.widget.p0
    public final s1 onCreateViewHolder(ViewGroup viewGroup, int i7) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f10495a);
        if (i7 == 0) {
            return new b0(this, layoutInflaterFrom.inflate(R$layout.coui_popup_list_window_horizontal_item, viewGroup, false));
        }
        if (i7 == 2) {
            return new a0(this, layoutInflaterFrom.inflate(R$layout.coui_popup_list_window_header_item, viewGroup, false));
        }
        if (i7 != 3 && i7 != 4) {
            return new c0(this, layoutInflaterFrom.inflate(R$layout.coui_popup_list_window_item, viewGroup, false));
        }
        View view = new View(viewGroup.getContext());
        view.setLayoutParams(new b1(-1, -2));
        return new z(this, view);
    }

    @Override // androidx.recyclerview.widget.p0
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        super.onDetachedFromRecyclerView(recyclerView);
        if (this.f10513u == recyclerView) {
            this.f10513u = null;
        }
    }
}
