package com.coui.appcompat.itemview;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.b0;
import com.coui.appcompat.imageview.COUIRoundImageView;
import com.coui.appcompat.preference.COUICustomListSelectedLinearLayout;
import com.coui.appcompat.reddot.COUIHintRedDot;
import com.support.preference.R$dimen;
import com.support.preference.R$id;
import com.support.preference.R$layout;
import com.support.preference.R$styleable;

/* JADX INFO: loaded from: classes.dex */
public class COUIBaseListItemView extends RelativeLayout implements b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f3366a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f3367b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final COUIRoundImageView f3368c;
    public final COUIHintRedDot d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextView f3369e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextView f3370f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final COUIHintRedDot f3371g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final COUIRoundImageView f3372h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextView f3373i;
    public final ViewGroup j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f3374k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f3375l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f3376m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f3377n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f3378o;

    public COUIBaseListItemView(Context context) {
        this(context, null);
    }

    public static void a(View view, boolean z10) {
        view.setEnabled(z10);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                a(viewGroup.getChildAt(childCount), z10);
            }
        }
    }

    private void setIconMarginDependOnImageView(boolean z10) {
        View view = this.f3367b;
        if (view instanceof COUICustomListSelectedLinearLayout) {
            ((COUICustomListSelectedLinearLayout) view).setIconMarginDependOnImageView(z10);
        }
    }

    public final void b(int i7, int i10, boolean z10, boolean z11) {
        COUIRoundImageView cOUIRoundImageView = this.f3368c;
        if (z11) {
            cOUIRoundImageView.setHasBorder(z10);
            cOUIRoundImageView.setBorderRectRadius(0);
            cOUIRoundImageView.setType(i10);
            return;
        }
        Drawable drawable = cOUIRoundImageView.getDrawable();
        if (drawable != null && i7 == 14) {
            i7 = drawable.getIntrinsicHeight() / 6;
            Resources resources = getContext().getResources();
            int i11 = R$dimen.coui_preference_icon_min_radius;
            if (i7 < resources.getDimensionPixelOffset(i11)) {
                i7 = getContext().getResources().getDimensionPixelOffset(i11);
            } else {
                Resources resources2 = getContext().getResources();
                int i12 = R$dimen.coui_preference_icon_max_radius;
                if (i7 > resources2.getDimensionPixelOffset(i12)) {
                    i7 = getContext().getResources().getDimensionPixelOffset(i12);
                }
            }
        }
        cOUIRoundImageView.setHasBorder(z10);
        cOUIRoundImageView.setBorderRectRadius(i7);
        cOUIRoundImageView.setType(i10);
    }

    public ImageView getAssignIconView() {
        return this.f3372h;
    }

    public ImageView getIconView() {
        return this.f3368c;
    }

    @Override // androidx.recyclerview.widget.b0
    public boolean getItemEnabled() {
        return this.f3376m;
    }

    public final View getRootItemView() {
        return this.f3367b;
    }

    public final void setAssignIcon(Drawable drawable) {
        COUIRoundImageView cOUIRoundImageView = this.f3372h;
        if (cOUIRoundImageView != null) {
            if (drawable == null) {
                cOUIRoundImageView.setVisibility(8);
            } else {
                cOUIRoundImageView.setImageDrawable(drawable);
                cOUIRoundImageView.setVisibility(0);
            }
        }
    }

    public void setAssignRedDotMode(int i7) {
        COUIHintRedDot cOUIHintRedDot = this.f3371g;
        if (cOUIHintRedDot != null) {
            if (i7 == 0) {
                cOUIHintRedDot.setVisibility(8);
                return;
            }
            cOUIHintRedDot.f3685a = true;
            cOUIHintRedDot.setVisibility(0);
            cOUIHintRedDot.setPointMode(i7);
            cOUIHintRedDot.invalidate();
        }
    }

    public final void setAssignment(CharSequence charSequence) {
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        TextView textView = this.f3373i;
        if (zIsEmpty) {
            textView.setVisibility(8);
        } else {
            textView.setText(charSequence);
            textView.setVisibility(0);
        }
    }

    public void setAssignmentColor(int i7) {
        if (i7 != 0) {
            this.f3373i.setTextColor(i7);
        }
    }

    public void setClickableStyle(int i7) {
        View view = this.f3367b;
        if (i7 == 1) {
            view.setClickable(false);
        } else {
            if (i7 != 2) {
                return;
            }
            view.setClickable(true);
        }
    }

    public void setCustomIconRadius(boolean z10) {
        this.f3374k = z10;
        b(this.f3377n, this.f3378o, this.f3375l, z10);
    }

    @Deprecated
    public final void setEnable(boolean z10) {
        a(this, z10);
    }

    public final void setIcon(Drawable drawable) {
        COUIRoundImageView cOUIRoundImageView = this.f3368c;
        if (drawable == null) {
            cOUIRoundImageView.setVisibility(8);
        } else {
            cOUIRoundImageView.setImageDrawable(drawable);
            cOUIRoundImageView.setVisibility(0);
        }
    }

    public void setIconBorderRadius(int i7) {
        this.f3377n = i7;
        b(i7, this.f3378o, this.f3375l, this.f3374k);
    }

    public void setIconHasBorder(boolean z10) {
        this.f3375l = z10;
        b(this.f3377n, this.f3378o, z10, this.f3374k);
    }

    public void setIconRedDotMode(int i7) {
        COUIHintRedDot cOUIHintRedDot = this.d;
        if (i7 == 0) {
            cOUIHintRedDot.setVisibility(8);
            return;
        }
        cOUIHintRedDot.f3685a = true;
        cOUIHintRedDot.setVisibility(0);
        cOUIHintRedDot.setPointMode(i7);
        cOUIHintRedDot.invalidate();
    }

    public void setIconStyle(int i7) {
        if (i7 == 0 || i7 == 1) {
            this.f3378o = i7;
            b(this.f3377n, i7, this.f3375l, this.f3374k);
        }
    }

    public final void setItemBackground(Drawable drawable) {
        this.f3367b.setBackground(drawable);
    }

    public void setItemEnabled(boolean z10) {
        if (this.f3376m != z10) {
            this.f3376m = z10;
            a(this, z10);
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f3367b.setOnClickListener(onClickListener);
    }

    public void setPaddingEnd(int i7) {
        View view = this.f3367b;
        view.setPaddingRelative(view.getPaddingStart(), view.getPaddingTop(), i7, view.getPaddingBottom());
    }

    public void setPaddingStart(int i7) {
        View view = this.f3367b;
        view.setPaddingRelative(i7, view.getPaddingTop(), view.getPaddingEnd(), view.getPaddingBottom());
    }

    public final void setSummary(CharSequence charSequence) {
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        TextView textView = this.f3370f;
        if (zIsEmpty) {
            textView.setVisibility(8);
        } else {
            textView.setText(charSequence);
            textView.setVisibility(0);
        }
    }

    public void setSummaryColor(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.f3370f.setTextColor(colorStateList);
        }
    }

    public final void setTitle(CharSequence charSequence) {
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        TextView textView = this.f3369e;
        if (zIsEmpty) {
            textView.setVisibility(8);
        } else {
            textView.setText(charSequence);
            textView.setVisibility(0);
        }
    }

    public void setTitleColor(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.f3369e.setTextColor(colorStateList);
        }
    }

    public final void setWidgetView(int i7) {
        ViewGroup viewGroup = this.j;
        if (viewGroup != null) {
            if (i7 == 0) {
                viewGroup.setVisibility(8);
                return;
            }
            viewGroup.setVisibility(0);
            viewGroup.removeAllViews();
            View.inflate(this.f3366a, i7, viewGroup);
        }
    }

    public COUIBaseListItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUIBaseListItemView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7, 0);
        this.f3376m = true;
        this.f3377n = 14;
        this.f3378o = 1;
        this.f3366a = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIBaseListItemView, i7, 0);
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIBaseListItemView_assignInRightAsMainLayout, true);
        boolean z11 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIBaseListItemView_iconMarginDependOnImageView, false);
        this.f3376m = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIBaseListItemView_itemEnabled, true);
        CharSequence text = typedArrayObtainStyledAttributes.getText(R$styleable.COUIBaseListItemView_title);
        CharSequence text2 = typedArrayObtainStyledAttributes.getText(R$styleable.COUIBaseListItemView_summary);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R$styleable.COUIBaseListItemView_icon);
        CharSequence text3 = typedArrayObtainStyledAttributes.getText(R$styleable.COUIBaseListItemView_assignment);
        Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(R$styleable.COUIBaseListItemView_assignmentIcon);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.COUIBaseListItemView_widgetLayout, 0);
        typedArrayObtainStyledAttributes.recycle();
        View viewInflate = View.inflate(context, z10 ? R$layout.coui_preference_assignment_in_right : R$layout.coui_preference, this);
        View viewFindViewById = viewInflate.findViewById(R$id.coui_preference);
        this.f3367b = viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R$id.img_layout);
        this.f3368c = (COUIRoundImageView) viewInflate.findViewById(R.id.icon);
        this.d = (COUIHintRedDot) viewInflate.findViewById(R$id.img_red_dot);
        this.f3369e = (TextView) viewInflate.findViewById(R.id.title);
        this.f3370f = (TextView) viewInflate.findViewById(R.id.summary);
        this.f3371g = (COUIHintRedDot) viewInflate.findViewById(R$id.assignment_red_dot);
        this.f3372h = (COUIRoundImageView) viewInflate.findViewById(R$id.assignment_icon);
        this.f3373i = (TextView) viewInflate.findViewById(R$id.assignment);
        this.j = (ViewGroup) viewInflate.findViewById(R.id.widget_frame);
        viewFindViewById.setClickable(true);
        setIconMarginDependOnImageView(z11);
        viewFindViewById2.setVisibility(0);
        setTitle(text);
        setSummary(text2);
        setIcon(drawable);
        setAssignment(text3);
        setAssignIcon(drawable2);
        setWidgetView(resourceId);
        b(this.f3377n, this.f3378o, this.f3375l, this.f3374k);
        a(this, this.f3376m);
    }

    public void setWidgetView(View view) {
        ViewGroup viewGroup = this.j;
        if (viewGroup != null) {
            if (view != null) {
                viewGroup.setVisibility(0);
                viewGroup.removeAllViews();
                viewGroup.addView(view);
                return;
            }
            viewGroup.setVisibility(8);
        }
    }
}
