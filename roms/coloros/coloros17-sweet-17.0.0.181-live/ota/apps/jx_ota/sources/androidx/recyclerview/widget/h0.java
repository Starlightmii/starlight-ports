package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.emoji2.text.f f2121a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2122b;
    public int c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2123e;

    public h0() {
        d();
    }

    public final void a() {
        this.c = this.d ? this.f2121a.g() : this.f2121a.k();
    }

    public final void b(View view, int i9) {
        if (this.d) {
            this.c = this.f2121a.m() + this.f2121a.b(view);
        } else {
            this.c = this.f2121a.e(view);
        }
        this.f2122b = i9;
    }

    public final void c(View view, int i9) {
        int iM = this.f2121a.m();
        if (iM >= 0) {
            b(view, i9);
            return;
        }
        this.f2122b = i9;
        if (!this.d) {
            int iE = this.f2121a.e(view);
            int iK = iE - this.f2121a.k();
            this.c = iE;
            if (iK > 0) {
                int iG = (this.f2121a.g() - Math.min(0, (this.f2121a.g() - iM) - this.f2121a.b(view))) - (this.f2121a.c(view) + iE);
                if (iG < 0) {
                    this.c -= Math.min(iK, -iG);
                    return;
                }
                return;
            }
            return;
        }
        int iG2 = (this.f2121a.g() - iM) - this.f2121a.b(view);
        this.c = this.f2121a.g() - iG2;
        if (iG2 > 0) {
            int iC = this.c - this.f2121a.c(view);
            int iK2 = this.f2121a.k();
            int iMin = iC - (Math.min(this.f2121a.e(view) - iK2, 0) + iK2);
            if (iMin < 0) {
                this.c = Math.min(iG2, -iMin) + this.c;
            }
        }
    }

    public final void d() {
        this.f2122b = -1;
        this.c = Integer.MIN_VALUE;
        this.d = false;
        this.f2123e = false;
    }

    public final String toString() {
        return "AnchorInfo{mPosition=" + this.f2122b + ", mCoordinate=" + this.c + ", mLayoutFromEnd=" + this.d + ", mValid=" + this.f2123e + '}';
    }
}
