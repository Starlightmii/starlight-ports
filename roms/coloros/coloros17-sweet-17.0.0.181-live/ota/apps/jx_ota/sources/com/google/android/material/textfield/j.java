package com.google.android.material.textfield;

import android.view.accessibility.AccessibilityManager;
import androidx.core.view.e0;
import androidx.core.view.t0;
import com.google.android.material.internal.CheckableImageButton;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class j implements AccessibilityManager.TouchExplorationStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f5828a;

    public j(m mVar) {
        this.f5828a = mVar;
    }

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public final void onTouchExplorationStateChanged(boolean z10) {
        m mVar = this.f5828a;
        if (mVar.f5845a.getEditText() == null || m.g(mVar.f5845a.getEditText())) {
            return;
        }
        CheckableImageButton checkableImageButton = mVar.c;
        int i9 = z10 ? 2 : 1;
        WeakHashMap weakHashMap = t0.f1408a;
        e0.s(checkableImageButton, i9);
    }
}
