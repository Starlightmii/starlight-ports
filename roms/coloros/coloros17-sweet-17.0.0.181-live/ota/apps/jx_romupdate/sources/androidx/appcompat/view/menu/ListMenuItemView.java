package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.annotation.RestrictTo;
import defpackage.ac;
import defpackage.ba;
import defpackage.cf;
import defpackage.da;
import defpackage.ng;
import defpackage.pa;
import java.util.WeakHashMap;
import org.apache.commons.compress.harmony.unpack200.IcTuple;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class ListMenuItemView extends LinearLayout implements pa, AbsListView.SelectionBoundsAdjuster {
    public da a;
    public ImageView b;
    public RadioButton c;
    public TextView d;
    public CheckBox e;
    public TextView f;
    public ImageView g;
    public ImageView h;
    public LinearLayout i;
    public final Drawable j;
    public final int k;
    public final Context l;
    public boolean m;
    public final Drawable n;
    public final boolean o;
    public LayoutInflater p;
    public boolean q;

    public ListMenuItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        cf cfVarE = cf.e(getContext(), attributeSet, ac.s, i);
        this.j = cfVarE.b(5);
        TypedArray typedArray = cfVarE.b;
        this.k = typedArray.getResourceId(1, -1);
        this.m = typedArray.getBoolean(7, false);
        this.l = context;
        this.n = cfVarE.b(8);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{R.attr.divider}, com.oplus.romupdate.R.attr.dropDownListViewStyle, 0);
        this.o = typedArrayObtainStyledAttributes.hasValue(0);
        cfVarE.f();
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX WARN: Code duplicated, block: B:65:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:76:0x010e  */
    /* JADX WARN: Code duplicated, block: B:79:0x0113  */
    @Override // defpackage.pa
    public final void a(da daVar) {
        CompoundButton compoundButton;
        View view;
        boolean z;
        int i;
        ImageView imageView;
        String string;
        boolean z2;
        this.a = daVar;
        boolean zIsVisible = daVar.isVisible();
        ba baVar = daVar.n;
        setVisibility(zIsVisible ? 0 : 8);
        CharSequence charSequence = daVar.e;
        TextView textView = this.d;
        if (charSequence != null) {
            textView.setText(charSequence);
            if (this.d.getVisibility() != 0) {
                this.d.setVisibility(0);
            }
        } else if (textView.getVisibility() != 8) {
            this.d.setVisibility(8);
        }
        boolean zIsCheckable = daVar.isCheckable();
        if (zIsCheckable || this.c != null || this.e != null) {
            if ((this.a.x & 4) != 0) {
                if (this.c == null) {
                    if (this.p == null) {
                        this.p = LayoutInflater.from(getContext());
                    }
                    RadioButton radioButton = (RadioButton) this.p.inflate(com.oplus.romupdate.R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                    this.c = radioButton;
                    LinearLayout linearLayout = this.i;
                    if (linearLayout != null) {
                        linearLayout.addView(radioButton, -1);
                    } else {
                        addView(radioButton, -1);
                    }
                }
                compoundButton = this.c;
                view = this.e;
            } else {
                if (this.e == null) {
                    if (this.p == null) {
                        this.p = LayoutInflater.from(getContext());
                    }
                    CheckBox checkBox = (CheckBox) this.p.inflate(com.oplus.romupdate.R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                    this.e = checkBox;
                    LinearLayout linearLayout2 = this.i;
                    if (linearLayout2 != null) {
                        linearLayout2.addView(checkBox, -1);
                    } else {
                        addView(checkBox, -1);
                    }
                }
                compoundButton = this.e;
                view = this.c;
            }
            if (zIsCheckable) {
                compoundButton.setChecked(this.a.isChecked());
                if (compoundButton.getVisibility() != 0) {
                    compoundButton.setVisibility(0);
                }
                if (view != null && view.getVisibility() != 8) {
                    view.setVisibility(8);
                }
            } else {
                CheckBox checkBox2 = this.e;
                if (checkBox2 != null) {
                    checkBox2.setVisibility(8);
                }
                RadioButton radioButton2 = this.c;
                if (radioButton2 != null) {
                    radioButton2.setVisibility(8);
                }
            }
        }
        if (baVar.o()) {
            if ((baVar.n() ? daVar.j : daVar.h) != 0) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        baVar.n();
        if (z) {
            da daVar2 = this.a;
            ba baVar2 = daVar2.n;
            if (baVar2.o()) {
                if ((baVar2.n() ? daVar2.j : daVar2.h) != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            } else {
                z2 = false;
            }
            if (z2) {
                i = 0;
            } else {
                i = 8;
            }
        } else {
            i = 8;
        }
        if (i == 0) {
            TextView textView2 = this.f;
            da daVar3 = this.a;
            ba baVar3 = daVar3.n;
            Context context = baVar3.a;
            char c = baVar3.n() ? daVar3.j : daVar3.h;
            if (c == 0) {
                string = "";
            } else {
                Resources resources = context.getResources();
                StringBuilder sb = new StringBuilder();
                if (ViewConfiguration.get(context).hasPermanentMenuKey()) {
                    sb.append(resources.getString(com.oplus.romupdate.R.string.abc_prepend_shortcut_label));
                }
                int i2 = baVar3.n() ? daVar3.k : daVar3.i;
                da.c(sb, i2, IcTuple.NESTED_CLASS_FLAG, resources.getString(com.oplus.romupdate.R.string.abc_menu_meta_shortcut_label));
                da.c(sb, i2, 4096, resources.getString(com.oplus.romupdate.R.string.abc_menu_ctrl_shortcut_label));
                da.c(sb, i2, 2, resources.getString(com.oplus.romupdate.R.string.abc_menu_alt_shortcut_label));
                da.c(sb, i2, 1, resources.getString(com.oplus.romupdate.R.string.abc_menu_shift_shortcut_label));
                da.c(sb, i2, 4, resources.getString(com.oplus.romupdate.R.string.abc_menu_sym_shortcut_label));
                da.c(sb, i2, 8, resources.getString(com.oplus.romupdate.R.string.abc_menu_function_shortcut_label));
                if (c == '\b') {
                    sb.append(resources.getString(com.oplus.romupdate.R.string.abc_menu_delete_shortcut_label));
                } else if (c == '\n') {
                    sb.append(resources.getString(com.oplus.romupdate.R.string.abc_menu_enter_shortcut_label));
                } else if (c != ' ') {
                    sb.append(c);
                } else {
                    sb.append(resources.getString(com.oplus.romupdate.R.string.abc_menu_space_shortcut_label));
                }
                string = sb.toString();
            }
            textView2.setText(string);
        }
        if (this.f.getVisibility() != i) {
            this.f.setVisibility(i);
        }
        Drawable icon = daVar.getIcon();
        ba baVar4 = this.a.n;
        boolean z3 = this.q;
        if ((z3 || this.m) && ((imageView = this.b) != null || icon != null || this.m)) {
            if (imageView == null) {
                if (this.p == null) {
                    this.p = LayoutInflater.from(getContext());
                }
                ImageView imageView2 = (ImageView) this.p.inflate(com.oplus.romupdate.R.layout.abc_list_menu_item_icon, (ViewGroup) this, false);
                this.b = imageView2;
                LinearLayout linearLayout3 = this.i;
                if (linearLayout3 != null) {
                    linearLayout3.addView(imageView2, 0);
                } else {
                    addView(imageView2, 0);
                }
            }
            if (icon != null || this.m) {
                ImageView imageView3 = this.b;
                if (!z3) {
                    icon = null;
                }
                imageView3.setImageDrawable(icon);
                if (this.b.getVisibility() != 0) {
                    this.b.setVisibility(0);
                }
            } else {
                this.b.setVisibility(8);
            }
        }
        setEnabled(daVar.isEnabled());
        boolean zHasSubMenu = daVar.hasSubMenu();
        ImageView imageView4 = this.g;
        if (imageView4 != null) {
            imageView4.setVisibility(zHasSubMenu ? 0 : 8);
        }
        setContentDescription(daVar.q);
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public final void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.h;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.h.getLayoutParams();
        rect.top = this.h.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin + rect.top;
    }

    @Override // defpackage.pa
    public final da c() {
        return this.a;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        WeakHashMap weakHashMap = ng.a;
        setBackground(this.j);
        TextView textView = (TextView) findViewById(com.oplus.romupdate.R.id.title);
        this.d = textView;
        int i = this.k;
        if (i != -1) {
            textView.setTextAppearance(this.l, i);
        }
        this.f = (TextView) findViewById(com.oplus.romupdate.R.id.shortcut);
        ImageView imageView = (ImageView) findViewById(com.oplus.romupdate.R.id.submenuarrow);
        this.g = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.n);
        }
        this.h = (ImageView) findViewById(com.oplus.romupdate.R.id.group_divider);
        this.i = (LinearLayout) findViewById(com.oplus.romupdate.R.id.content);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.b != null && this.m) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.b.getLayoutParams();
            int i3 = layoutParams.height;
            if (i3 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i3;
            }
        }
        super.onMeasure(i, i2);
    }

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.oplus.romupdate.R.attr.listMenuViewStyle);
    }
}
