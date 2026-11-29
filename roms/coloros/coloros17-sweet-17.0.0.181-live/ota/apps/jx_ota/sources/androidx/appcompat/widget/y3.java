package androidx.appcompat.widget;

import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$string;
import androidx.appcompat.R$styleable;

/* JADX INFO: loaded from: classes.dex */
public final class y3 implements j1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Toolbar f899a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f900b;
    public final View c;
    public Drawable d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Drawable f901e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Drawable f902f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f903g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public CharSequence f904h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final CharSequence f905i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final CharSequence f906j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Window.Callback f907k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f908l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public o f909m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f910n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Drawable f911o;

    public y3(Toolbar toolbar, boolean z10) {
        int i9;
        Drawable drawable;
        int i10 = R$string.abc_action_bar_up_description;
        this.f910n = 0;
        this.f899a = toolbar;
        this.f904h = toolbar.getTitle();
        this.f905i = toolbar.getSubtitle();
        this.f903g = this.f904h != null;
        this.f902f = toolbar.getNavigationIcon();
        n3 n3VarF = n3.f(toolbar.getContext(), null, R$styleable.ActionBar, R$attr.actionBarStyle, 0);
        this.f911o = n3VarF.b(R$styleable.ActionBar_homeAsUpIndicator);
        if (z10) {
            int i11 = R$styleable.ActionBar_title;
            TypedArray typedArray = n3VarF.f820b;
            CharSequence text = typedArray.getText(i11);
            if (!TextUtils.isEmpty(text)) {
                this.f903g = true;
                this.f904h = text;
                if ((this.f900b & 8) != 0) {
                    Toolbar toolbar2 = this.f899a;
                    toolbar2.setTitle(text);
                    if (this.f903g) {
                        androidx.core.view.t0.k(toolbar2.getRootView(), text);
                    }
                }
            }
            CharSequence text2 = typedArray.getText(R$styleable.ActionBar_subtitle);
            if (!TextUtils.isEmpty(text2)) {
                this.f905i = text2;
                if ((this.f900b & 8) != 0) {
                    toolbar.setSubtitle(text2);
                }
            }
            Drawable drawableB = n3VarF.b(R$styleable.ActionBar_logo);
            if (drawableB != null) {
                this.f901e = drawableB;
                c();
            }
            Drawable drawableB2 = n3VarF.b(R$styleable.ActionBar_icon);
            if (drawableB2 != null) {
                this.d = drawableB2;
                c();
            }
            if (this.f902f == null && (drawable = this.f911o) != null) {
                this.f902f = drawable;
                int i12 = this.f900b & 4;
                Toolbar toolbar3 = this.f899a;
                if (i12 != 0) {
                    toolbar3.setNavigationIcon(drawable);
                } else {
                    toolbar3.setNavigationIcon((Drawable) null);
                }
            }
            a(typedArray.getInt(R$styleable.ActionBar_displayOptions, 0));
            int resourceId = typedArray.getResourceId(R$styleable.ActionBar_customNavigationLayout, 0);
            if (resourceId != 0) {
                View viewInflate = LayoutInflater.from(toolbar.getContext()).inflate(resourceId, (ViewGroup) toolbar, false);
                View view = this.c;
                if (view != null && (this.f900b & 16) != 0) {
                    toolbar.removeView(view);
                }
                this.c = viewInflate;
                if (viewInflate != null && (this.f900b & 16) != 0) {
                    toolbar.addView(viewInflate);
                }
                a(this.f900b | 16);
            }
            int layoutDimension = typedArray.getLayoutDimension(R$styleable.ActionBar_height, 0);
            if (layoutDimension > 0) {
                ViewGroup.LayoutParams layoutParams = toolbar.getLayoutParams();
                layoutParams.height = layoutDimension;
                toolbar.setLayoutParams(layoutParams);
            }
            int dimensionPixelOffset = typedArray.getDimensionPixelOffset(R$styleable.ActionBar_contentInsetStart, -1);
            int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(R$styleable.ActionBar_contentInsetEnd, -1);
            if (dimensionPixelOffset >= 0 || dimensionPixelOffset2 >= 0) {
                toolbar.setContentInsetsRelative(Math.max(dimensionPixelOffset, 0), Math.max(dimensionPixelOffset2, 0));
            }
            int resourceId2 = typedArray.getResourceId(R$styleable.ActionBar_titleTextStyle, 0);
            if (resourceId2 != 0) {
                toolbar.setTitleTextAppearance(toolbar.getContext(), resourceId2);
            }
            int resourceId3 = typedArray.getResourceId(R$styleable.ActionBar_subtitleTextStyle, 0);
            if (resourceId3 != 0) {
                toolbar.setSubtitleTextAppearance(toolbar.getContext(), resourceId3);
            }
            int resourceId4 = typedArray.getResourceId(R$styleable.ActionBar_popupTheme, 0);
            if (resourceId4 != 0) {
                toolbar.setPopupTheme(resourceId4);
            }
        } else {
            if (toolbar.getNavigationIcon() != null) {
                this.f911o = toolbar.getNavigationIcon();
                i9 = 15;
            } else {
                i9 = 11;
            }
            this.f900b = i9;
        }
        n3VarF.g();
        if (i10 != this.f910n) {
            this.f910n = i10;
            if (TextUtils.isEmpty(toolbar.getNavigationContentDescription())) {
                int i13 = this.f910n;
                this.f906j = i13 != 0 ? toolbar.getContext().getString(i13) : null;
                b();
            }
        }
        this.f906j = toolbar.getNavigationContentDescription();
        toolbar.setNavigationOnClickListener(new w3(this));
    }

    public final void a(int i9) {
        View view;
        int i10 = this.f900b ^ i9;
        this.f900b = i9;
        if (i10 != 0) {
            if ((i10 & 4) != 0) {
                if ((i9 & 4) != 0) {
                    b();
                }
                int i11 = this.f900b & 4;
                Toolbar toolbar = this.f899a;
                if (i11 != 0) {
                    Drawable drawable = this.f902f;
                    if (drawable == null) {
                        drawable = this.f911o;
                    }
                    toolbar.setNavigationIcon(drawable);
                } else {
                    toolbar.setNavigationIcon((Drawable) null);
                }
            }
            if ((i10 & 3) != 0) {
                c();
            }
            int i12 = i10 & 8;
            Toolbar toolbar2 = this.f899a;
            if (i12 != 0) {
                if ((i9 & 8) != 0) {
                    toolbar2.setTitle(this.f904h);
                    toolbar2.setSubtitle(this.f905i);
                } else {
                    toolbar2.setTitle((CharSequence) null);
                    toolbar2.setSubtitle((CharSequence) null);
                }
            }
            if ((i10 & 16) == 0 || (view = this.c) == null) {
                return;
            }
            if ((i9 & 16) != 0) {
                toolbar2.addView(view);
            } else {
                toolbar2.removeView(view);
            }
        }
    }

    public final void b() {
        if ((this.f900b & 4) != 0) {
            boolean zIsEmpty = TextUtils.isEmpty(this.f906j);
            Toolbar toolbar = this.f899a;
            if (zIsEmpty) {
                toolbar.setNavigationContentDescription(this.f910n);
            } else {
                toolbar.setNavigationContentDescription(this.f906j);
            }
        }
    }

    public final void c() {
        Drawable drawable;
        int i9 = this.f900b;
        if ((i9 & 2) == 0) {
            drawable = null;
        } else if ((i9 & 1) == 0 || (drawable = this.f901e) == null) {
            drawable = this.d;
        }
        this.f899a.setLogo(drawable);
    }
}
