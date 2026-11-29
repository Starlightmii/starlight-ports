package com.google.android.material.datepicker;

import android.view.View;
import androidx.drawerlayout.widget.DrawerLayout;
import i0.o0;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class m extends i0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4461a;

    public /* synthetic */ m(int i7) {
        this.f4461a = i7;
    }

    @Override // i0.b
    public final void onInitializeAccessibilityNodeInfo(View view, j0.g gVar) {
        switch (this.f4461a) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(view, gVar);
                gVar.f6407a.setCollectionInfo(null);
                break;
            case 1:
                super.onInitializeAccessibilityNodeInfo(view, gVar);
                gVar.f6407a.setCollectionInfo(null);
                break;
            case 2:
                super.onInitializeAccessibilityNodeInfo(view, gVar);
                int[] iArr = DrawerLayout.B;
                WeakHashMap weakHashMap = o0.f6329a;
                if (view.getImportantForAccessibility() == 4 || view.getImportantForAccessibility() == 2) {
                    gVar.f6407a.setParent(null);
                }
                break;
            default:
                super.onInitializeAccessibilityNodeInfo(view, gVar);
                gVar.i("android.widget.Button");
                break;
        }
    }
}
