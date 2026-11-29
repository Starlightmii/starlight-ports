package com.google.android.material.datepicker;

import android.view.View;
import androidx.core.view.t0;
import androidx.drawerlayout.widget.DrawerLayout;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class l extends androidx.core.view.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5528a;

    public /* synthetic */ l(int i9) {
        this.f5528a = i9;
    }

    @Override // androidx.core.view.c
    public final void onInitializeAccessibilityNodeInfo(View view, a0.e eVar) {
        switch (this.f5528a) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(view, eVar);
                eVar.f32a.setCollectionInfo(null);
                break;
            case 1:
                super.onInitializeAccessibilityNodeInfo(view, eVar);
                eVar.f32a.setCollectionInfo(null);
                break;
            case 2:
                super.onInitializeAccessibilityNodeInfo(view, eVar);
                int[] iArr = DrawerLayout.H;
                WeakHashMap weakHashMap = t0.f1408a;
                if (androidx.core.view.e0.c(view) == 4 || androidx.core.view.e0.c(view) == 2) {
                    eVar.f32a.setParent(null);
                }
                break;
            default:
                super.onInitializeAccessibilityNodeInfo(view, eVar);
                eVar.h("android.widget.Button");
                break;
        }
    }
}
