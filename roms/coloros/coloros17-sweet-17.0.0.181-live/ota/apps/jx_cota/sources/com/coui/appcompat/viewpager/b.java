package com.coui.appcompat.viewpager;

import androidx.emoji2.text.t;
import androidx.viewpager2.widget.j;

/* JADX INFO: loaded from: classes.dex */
public final class b extends j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f4113b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f4114c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(int i7, Object obj) {
        super(1);
        this.f4113b = i7;
        this.f4114c = obj;
    }

    @Override // androidx.recyclerview.widget.r0
    public final void a() {
        switch (this.f4113b) {
            case 0:
                COUIViewPager2 cOUIViewPager2 = (COUIViewPager2) this.f4114c;
                cOUIViewPager2.d = true;
                cOUIViewPager2.f4089f.f2302i = true;
                break;
            default:
                ((t) this.f4114c).e();
                break;
        }
    }
}
