package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.emoji2.text.f f1887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1888b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1889c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1890e;

    public d0() {
        d();
    }

    public final void a() {
        this.f1889c = this.d ? this.f1887a.g() : this.f1887a.k();
    }

    public final void b(View view, int i7) {
        if (this.d) {
            int iB = this.f1887a.b(view);
            androidx.emoji2.text.f fVar = this.f1887a;
            this.f1889c = (Integer.MIN_VALUE == fVar.f1380a ? 0 : fVar.l() - fVar.f1380a) + iB;
        } else {
            this.f1889c = this.f1887a.e(view);
        }
        this.f1888b = i7;
    }

    public final void c(View view, int i7) {
        androidx.emoji2.text.f fVar = this.f1887a;
        int iL = Integer.MIN_VALUE == fVar.f1380a ? 0 : fVar.l() - fVar.f1380a;
        if (iL >= 0) {
            b(view, i7);
            return;
        }
        this.f1888b = i7;
        if (!this.d) {
            int iE = this.f1887a.e(view);
            int iK = iE - this.f1887a.k();
            this.f1889c = iE;
            if (iK > 0) {
                int iG = (this.f1887a.g() - Math.min(0, (this.f1887a.g() - iL) - this.f1887a.b(view))) - (this.f1887a.c(view) + iE);
                if (iG < 0) {
                    this.f1889c -= Math.min(iK, -iG);
                    return;
                }
                return;
            }
            return;
        }
        int iG2 = (this.f1887a.g() - iL) - this.f1887a.b(view);
        this.f1889c = this.f1887a.g() - iG2;
        if (iG2 > 0) {
            int iC = this.f1889c - this.f1887a.c(view);
            int iK2 = this.f1887a.k();
            int iMin = iC - (Math.min(this.f1887a.e(view) - iK2, 0) + iK2);
            if (iMin < 0) {
                this.f1889c = Math.min(iG2, -iMin) + this.f1889c;
            }
        }
    }

    public final void d() {
        this.f1888b = -1;
        this.f1889c = Integer.MIN_VALUE;
        this.d = false;
        this.f1890e = false;
    }

    public final String toString() {
        return "AnchorInfo{mPosition=" + this.f1888b + ", mCoordinate=" + this.f1889c + ", mLayoutFromEnd=" + this.d + ", mValid=" + this.f1890e + '}';
    }
}
