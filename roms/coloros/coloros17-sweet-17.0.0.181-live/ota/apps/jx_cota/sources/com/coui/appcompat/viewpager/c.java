package com.coui.appcompat.viewpager;

import androidx.viewpager2.widget.l;

/* JADX INFO: loaded from: classes.dex */
public final class c extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4115a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ COUIViewPager2 f4116b;

    public /* synthetic */ c(COUIViewPager2 cOUIViewPager2, int i7) {
        this.f4115a = i7;
        this.f4116b = cOUIViewPager2;
    }

    @Override // androidx.viewpager2.widget.l
    public void a(int i7) {
        switch (this.f4115a) {
            case 0:
                if (i7 == 0) {
                    this.f4116b.d();
                }
                break;
        }
    }

    @Override // androidx.viewpager2.widget.l
    public final void c(int i7) {
        switch (this.f4115a) {
            case 0:
                COUIViewPager2 cOUIViewPager2 = this.f4116b;
                if (cOUIViewPager2.f4087c != i7) {
                    cOUIViewPager2.f4087c = i7;
                    cOUIViewPager2.f4090g.e();
                }
                break;
            default:
                COUIViewPager2 cOUIViewPager3 = this.f4116b;
                cOUIViewPager3.clearFocus();
                if (cOUIViewPager3.hasFocus()) {
                    cOUIViewPager3.f4088e.requestFocus(2);
                }
                break;
        }
    }
}
