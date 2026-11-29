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
import androidx.recyclerview.widget.f0;
import com.coui.appcompat.imageview.COUIRoundImageView;
import com.coui.appcompat.preference.COUICustomListSelectedLinearLayout;
import com.coui.appcompat.reddot.COUIHintRedDot;
import com.support.preference.R$dimen;
import com.support.preference.R$id;
import com.support.preference.R$layout;
import com.support.preference.R$styleable;

/* JADX INFO: loaded from: classes.dex */
public class COUIBaseListItemView extends RelativeLayout implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f3762a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f3763b;
    public final COUIRoundImageView c;
    public final COUIHintRedDot d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextView f3764e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextView f3765f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final COUIHintRedDot f3766g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final COUIRoundImageView f3767h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextView f3768i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ViewGroup f3769j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f3770p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f3771r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f3772s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f3773t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f3774u;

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
        View view = this.f3763b;
        if (view instanceof COUICustomListSelectedLinearLayout) {
            ((COUICustomListSelectedLinearLayout) view).setIconMarginDependOnImageView(z10);
        }
    }

    public final void b(int i9, int i10, boolean z10, boolean z11) {
        COUIRoundImageView cOUIRoundImageView = this.c;
        if (z11) {
            cOUIRoundImageView.setHasBorder(z10);
            cOUIRoundImageView.setBorderRectRadius(0);
            cOUIRoundImageView.setType(i10);
            return;
        }
        Drawable drawable = cOUIRoundImageView.getDrawable();
        if (drawable != null && i9 == 14) {
            i9 = drawable.getIntrinsicHeight() / 6;
            Resources resources = getContext().getResources();
            int i11 = R$dimen.coui_preference_icon_min_radius;
            if (i9 < resources.getDimensionPixelOffset(i11)) {
                i9 = getContext().getResources().getDimensionPixelOffset(i11);
            } else {
                Resources resources2 = getContext().getResources();
                int i12 = R$dimen.coui_preference_icon_max_radius;
                if (i9 > resources2.getDimensionPixelOffset(i12)) {
                    i9 = getContext().getResources().getDimensionPixelOffset(i12);
                }
            }
        }
        cOUIRoundImageView.setHasBorder(z10);
        cOUIRoundImageView.setBorderRectRadius(i9);
        cOUIRoundImageView.setType(i10);
    }

    public ImageView getAssignIconView() {
        return this.f3767h;
    }

    public ImageView getIconView() {
        return this.c;
    }

    @Override // androidx.recyclerview.widget.f0
    public boolean getItemEnabled() {
        return this.f3772s;
    }

    public final View getRootItemView() {
        return this.f3763b;
    }

    public final void setAssignIcon(Drawable drawable) {
        COUIRoundImageView cOUIRoundImageView = this.f3767h;
        if (cOUIRoundImageView != null) {
            if (drawable == null) {
                cOUIRoundImageView.setVisibility(8);
            } else {
                cOUIRoundImageView.setImageDrawable(drawable);
                cOUIRoundImageView.setVisibility(0);
            }
        }
    }

    public void setAssignRedDotMode(int i9) {
        COUIHintRedDot cOUIHintRedDot = this.f3766g;
        if (cOUIHintRedDot != null) {
            if (i9 == 0) {
                cOUIHintRedDot.setVisibility(8);
                return;
            }
            cOUIHintRedDot.f4502a = true;
            cOUIHintRedDot.setVisibility(0);
            cOUIHintRedDot.setPointMode(i9);
            cOUIHintRedDot.invalidate();
        }
    }

    public final void setAssignment(CharSequence charSequence) {
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        TextView textView = this.f3768i;
        if (zIsEmpty) {
            textView.setVisibility(8);
        } else {
            textView.setText(charSequence);
            textView.setVisibility(0);
        }
    }

    public void setAssignmentColor(int i9) {
        if (i9 != 0) {
            this.f3768i.setTextColor(i9);
        }
    }

    public void setClickableStyle(int i9) {
        View view = this.f3763b;
        if (i9 == 1) {
            view.setClickable(false);
        } else {
            if (i9 != 2) {
                return;
            }
            view.setClickable(true);
        }
    }

    public void setCustomIconRadius(boolean z10) {
        this.f3770p = z10;
        b(this.f3773t, this.f3774u, this.f3771r, z10);
    }

    @Deprecated
    public final void setEnable(boolean z10) {
        a(this, z10);
    }

    public final void setIcon(Drawable drawable) {
        COUIRoundImageView cOUIRoundImageView = this.c;
        if (drawable == null) {
            cOUIRoundImageView.setVisibility(8);
        } else {
            cOUIRoundImageView.setImageDrawable(drawable);
            cOUIRoundImageView.setVisibility(0);
        }
    }

    public void setIconBorderRadius(int i9) {
        this.f3773t = i9;
        b(i9, this.f3774u, this.f3771r, this.f3770p);
    }

    public void setIconHasBorder(boolean z10) {
        this.f3771r = z10;
        b(this.f3773t, this.f3774u, z10, this.f3770p);
    }

    public void setIconRedDotMode(int i9) {
        COUIHintRedDot cOUIHintRedDot = this.d;
        if (i9 == 0) {
            cOUIHintRedDot.setVisibility(8);
            return;
        }
        cOUIHintRedDot.f4502a = true;
        cOUIHintRedDot.setVisibility(0);
        cOUIHintRedDot.setPointMode(i9);
        cOUIHintRedDot.invalidate();
    }

    public void setIconStyle(int i9) {
        if (i9 == 0 || i9 == 1) {
            this.f3774u = i9;
            b(this.f3773t, i9, this.f3771r, this.f3770p);
        }
    }

    public final void setItemBackground(Drawable drawable) {
        this.f3763b.setBackground(drawable);
    }

    public void setItemEnabled(boolean z10) {
        if (this.f3772s != z10) {
            this.f3772s = z10;
            a(this, z10);
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f3763b.setOnClickListener(onClickListener);
    }

    public void setPaddingEnd(int i9) {
        View view = this.f3763b;
        view.setPaddingRelative(view.getPaddingStart(), view.getPaddingTop(), i9, view.getPaddingBottom());
    }

    public void setPaddingStart(int i9) {
        View view = this.f3763b;
        view.setPaddingRelative(i9, view.getPaddingTop(), view.getPaddingEnd(), view.getPaddingBottom());
    }

    public final void setSummary(CharSequence charSequence) {
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        TextView textView = this.f3765f;
        if (zIsEmpty) {
            textView.setVisibility(8);
        } else {
            textView.setText(charSequence);
            textView.setVisibility(0);
        }
    }

    public void setSummaryColor(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.f3765f.setTextColor(colorStateList);
        }
    }

    public final void setTitle(CharSequence charSequence) {
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        TextView textView = this.f3764e;
        if (zIsEmpty) {
            textView.setVisibility(8);
        } else {
            textView.setText(charSequence);
            textView.setVisibility(0);
        }
    }

    public void setTitleColor(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.f3764e.setTextColor(colorStateList);
        }
    }

    public final void setWidgetView(int i9) {
        ViewGroup viewGroup = this.f3769j;
        if (viewGroup != null) {
            if (i9 == 0) {
                viewGroup.setVisibility(8);
                return;
            }
            viewGroup.setVisibility(0);
            viewGroup.removeAllViews();
            View.inflate(this.f3762a, i9, viewGroup);
        }
    }

    public COUIBaseListItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUIBaseListItemView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9, 0);
        this.f3772s = true;
        this.f3773t = 14;
        this.f3774u = 1;
        this.f3762a = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIBaseListItemView, i9, 0);
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIBaseListItemView_assignInRightAsMainLayout, true);
        boolean z11 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIBaseListItemView_iconMarginDependOnImageView, false);
        this.f3772s = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIBaseListItemView_itemEnabled, true);
        CharSequence text = typedArrayObtainStyledAttributes.getText(R$styleable.COUIBaseListItemView_title);
        CharSequence text2 = typedArrayObtainStyledAttributes.getText(R$styleable.COUIBaseListItemView_summary);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R$styleable.COUIBaseListItemView_icon);
        CharSequence text3 = typedArrayObtainStyledAttributes.getText(R$styleable.COUIBaseListItemView_assignment);
        Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(R$styleable.COUIBaseListItemView_assignmentIcon);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.COUIBaseListItemView_widgetLayout, 0);
        typedArrayObtainStyledAttributes.recycle();
        View viewInflate = View.inflate(context, z10 ? R$layout.coui_preference_assignment_in_right : R$layout.coui_preference, this);
        View viewFindViewById = viewInflate.findViewById(R$id.coui_preference);
        this.f3763b = viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R$id.img_layout);
        this.c = (COUIRoundImageView) viewInflate.findViewById(R.id.icon);
        this.d = (COUIHintRedDot) viewInflate.findViewById(R$id.img_red_dot);
        this.f3764e = (TextView) viewInflate.findViewById(R.id.title);
        this.f3765f = (TextView) viewInflate.findViewById(R.id.summary);
        this.f3766g = (COUIHintRedDot) viewInflate.findViewById(R$id.assignment_red_dot);
        this.f3767h = (COUIRoundImageView) viewInflate.findViewById(R$id.assignment_icon);
        this.f3768i = (TextView) viewInflate.findViewById(R$id.assignment);
        this.f3769j = (ViewGroup) viewInflate.findViewById(R.id.widget_frame);
        viewFindViewById.setClickable(true);
        setIconMarginDependOnImageView(z11);
        viewFindViewById2.setVisibility(0);
        setTitle(text);
        setSummary(text2);
        setIcon(drawable);
        setAssignment(text3);
        setAssignIcon(drawable2);
        setWidgetView(resourceId);
        b(this.f3773t, this.f3774u, this.f3771r, this.f3770p);
        a(this, this.f3772s);
    }

    public void setWidgetView(View view) {
        ViewGroup viewGroup = this.f3769j;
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
