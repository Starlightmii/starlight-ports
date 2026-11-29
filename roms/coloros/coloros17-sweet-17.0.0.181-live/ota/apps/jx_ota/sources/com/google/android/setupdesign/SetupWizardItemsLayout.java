package com.google.android.setupdesign;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ListAdapter;
import v6.b;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class SetupWizardItemsLayout extends SetupWizardListLayout {
    public SetupWizardItemsLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public SetupWizardItemsLayout(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
    }

    @Override // com.google.android.setupdesign.SetupWizardListLayout
    public b getAdapter() {
        ListAdapter adapter = super.getAdapter();
        if (adapter instanceof b) {
            return (b) adapter;
        }
        return null;
    }
}
