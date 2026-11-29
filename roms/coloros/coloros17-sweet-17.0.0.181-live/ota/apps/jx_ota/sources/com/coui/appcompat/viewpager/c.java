package com.coui.appcompat.viewpager;

import androidx.viewpager2.widget.k;

/* JADX INFO: loaded from: classes.dex */
public final class c extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4840a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ COUIViewPager2 f4841b;

    public /* synthetic */ c(COUIViewPager2 cOUIViewPager2, int i9) {
        this.f4840a = i9;
        this.f4841b = cOUIViewPager2;
    }

    @Override // androidx.viewpager2.widget.k
    public void a(int i9) {
        switch (this.f4840a) {
            case 0:
                if (i9 == 0) {
                    this.f4841b.d();
                }
                break;
        }
    }

    @Override // androidx.viewpager2.widget.k
    public final void c(int i9) {
        switch (this.f4840a) {
            case 0:
                COUIViewPager2 cOUIViewPager2 = this.f4841b;
                if (cOUIViewPager2.c != i9) {
                    cOUIViewPager2.c = i9;
                    cOUIViewPager2.f4823g.h();
                }
                break;
            default:
                COUIViewPager2 cOUIViewPager3 = this.f4841b;
                cOUIViewPager3.clearFocus();
                if (cOUIViewPager3.hasFocus()) {
                    cOUIViewPager3.f4821e.requestFocus(2);
                }
                break;
        }
    }
}
