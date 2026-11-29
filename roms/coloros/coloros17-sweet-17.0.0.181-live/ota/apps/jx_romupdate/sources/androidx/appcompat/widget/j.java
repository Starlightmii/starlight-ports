package androidx.appcompat.widget;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import defpackage.a6;
import defpackage.ef;
import defpackage.ng;
import defpackage.tg;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class j implements a6 {
    public Toolbar a;
    public int b;
    public View c;
    public Drawable d;
    public Drawable e;
    public Drawable f;
    public boolean g;
    public CharSequence h;
    public CharSequence i;
    public CharSequence j;
    public Window.Callback k;
    public boolean l;
    public b m;
    public int n;
    public Drawable o;

    public final void a(int i) {
        View view;
        Toolbar toolbar = this.a;
        int i2 = this.b ^ i;
        this.b = i;
        if (i2 != 0) {
            if ((i2 & 4) != 0) {
                if ((i & 4) != 0) {
                    c();
                }
                if ((this.b & 4) != 0) {
                    Drawable drawable = this.f;
                    if (drawable == null) {
                        drawable = this.o;
                    }
                    toolbar.u(drawable);
                } else {
                    toolbar.u(null);
                }
            }
            if ((i2 & 3) != 0) {
                d();
            }
            if ((i2 & 8) != 0) {
                if ((i & 8) != 0) {
                    toolbar.w(this.h);
                    toolbar.v(this.i);
                } else {
                    toolbar.w(null);
                    toolbar.v(null);
                }
            }
            if ((i2 & 16) == 0 || (view = this.c) == null) {
                return;
            }
            if ((i & 16) != 0) {
                toolbar.addView(view);
            } else {
                toolbar.removeView(view);
            }
        }
    }

    public final tg b(int i, long j) {
        tg tgVarA = ng.a(this.a);
        tgVarA.a(i == 0 ? 1.0f : 0.0f);
        tgVarA.c(j);
        ef efVar = new ef(0);
        efVar.g = this;
        efVar.f = i;
        efVar.e = false;
        VarHandle.storeStoreFence();
        tgVarA.d(efVar);
        return tgVarA;
    }

    public final void c() {
        if ((this.b & 4) != 0) {
            boolean zIsEmpty = TextUtils.isEmpty(this.j);
            Toolbar toolbar = this.a;
            if (!zIsEmpty) {
                toolbar.t(this.j);
            } else {
                int i = this.n;
                toolbar.t(i != 0 ? toolbar.getContext().getText(i) : null);
            }
        }
    }

    public final void d() {
        Drawable drawable;
        int i = this.b;
        if ((i & 2) == 0) {
            drawable = null;
        } else if ((i & 1) == 0 || (drawable = this.e) == null) {
            drawable = this.d;
        }
        this.a.s(drawable);
    }
}
