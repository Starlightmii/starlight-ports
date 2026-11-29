package androidx.appcompat.widget;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;

/* JADX INFO: loaded from: classes.dex */
public final class w3 implements j1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Toolbar f882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f883b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f884c;
    public Drawable d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Drawable f885e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Drawable f886f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f887g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public CharSequence f888h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public CharSequence f889i;
    public CharSequence j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Window.Callback f890k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f891l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public q f892m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f893n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Drawable f894o;

    public final void a(int i7) {
        View view;
        int i10 = this.f883b ^ i7;
        this.f883b = i7;
        if (i10 != 0) {
            if ((i10 & 4) != 0) {
                if ((i7 & 4) != 0) {
                    b();
                }
                int i11 = this.f883b & 4;
                Toolbar toolbar = this.f882a;
                if (i11 != 0) {
                    Drawable drawable = this.f886f;
                    if (drawable == null) {
                        drawable = this.f894o;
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
            Toolbar toolbar2 = this.f882a;
            if (i12 != 0) {
                if ((i7 & 8) != 0) {
                    toolbar2.setTitle(this.f888h);
                    toolbar2.setSubtitle(this.f889i);
                } else {
                    toolbar2.setTitle((CharSequence) null);
                    toolbar2.setSubtitle((CharSequence) null);
                }
            }
            if ((i10 & 16) == 0 || (view = this.f884c) == null) {
                return;
            }
            if ((i7 & 16) != 0) {
                toolbar2.addView(view);
            } else {
                toolbar2.removeView(view);
            }
        }
    }

    public final void b() {
        if ((this.f883b & 4) != 0) {
            boolean zIsEmpty = TextUtils.isEmpty(this.j);
            Toolbar toolbar = this.f882a;
            if (zIsEmpty) {
                toolbar.setNavigationContentDescription(this.f893n);
            } else {
                toolbar.setNavigationContentDescription(this.j);
            }
        }
    }

    public final void c() {
        Drawable drawable;
        int i7 = this.f883b;
        if ((i7 & 2) == 0) {
            drawable = null;
        } else if ((i7 & 1) == 0 || (drawable = this.f885e) == null) {
            drawable = this.d;
        }
        this.f882a.setLogo(drawable);
    }
}
