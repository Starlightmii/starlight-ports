package com.google.android.material.textfield;

import android.view.accessibility.AccessibilityManager;
import com.google.android.material.internal.CheckableImageButton;
import i0.o0;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class l implements AccessibilityManager.TouchExplorationStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f4841a;

    public l(o oVar) {
        this.f4841a = oVar;
    }

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public final void onTouchExplorationStateChanged(boolean z10) {
        o oVar = this.f4841a;
        if (oVar.f4857a.getEditText() == null || o.g(oVar.f4857a.getEditText())) {
            return;
        }
        CheckableImageButton checkableImageButton = oVar.f4859c;
        int i7 = z10 ? 2 : 1;
        WeakHashMap weakHashMap = o0.f6329a;
        checkableImageButton.setImportantForAccessibility(i7);
    }
}
