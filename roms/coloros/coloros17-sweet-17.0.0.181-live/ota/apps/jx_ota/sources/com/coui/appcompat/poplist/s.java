package com.coui.appcompat.poplist;

import android.view.View;
import com.coui.appcompat.searchview.COUISearchBar;

/* JADX INFO: loaded from: classes.dex */
public final class s implements g1.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4109a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f4110b;

    public /* synthetic */ s(View view, int i9) {
        this.f4109a = i9;
        this.f4110b = view;
    }

    @Override // g1.g
    public final void a(g1.h hVar, float f3, float f10) {
        View view = this.f4110b;
        switch (this.f4109a) {
            case 0:
                view.setAlpha(f3);
                break;
            default:
                float f11 = f3 / 1000.0f;
                String[] strArr = COUISearchBar.B0;
                COUISearchBar cOUISearchBar = (COUISearchBar) view;
                cOUISearchBar.getClass();
                if (cOUISearchBar.f4606i0) {
                    cOUISearchBar.D(f11);
                }
                COUISearchBar.w(cOUISearchBar, f11);
                float f12 = 1.0f - f11;
                cOUISearchBar.setToolBarAlpha(f12);
                cOUISearchBar.setToolBarScale(f12);
                break;
        }
    }
}
