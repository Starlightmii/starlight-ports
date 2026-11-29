package com.google.android.material.textfield;

import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.Spinner;

/* JADX INFO: loaded from: classes.dex */
public final class i extends t {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m f5827b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(m mVar, TextInputLayout textInputLayout) {
        super(textInputLayout);
        this.f5827b = mVar;
    }

    @Override // com.google.android.material.textfield.t, androidx.core.view.c
    public final void onInitializeAccessibilityNodeInfo(View view, a0.e eVar) {
        super.onInitializeAccessibilityNodeInfo(view, eVar);
        if (!m.g(this.f5827b.f5845a.getEditText())) {
            eVar.h(Spinner.class.getName());
        }
        AccessibilityNodeInfo accessibilityNodeInfo = eVar.f32a;
        if (accessibilityNodeInfo.isShowingHintText()) {
            accessibilityNodeInfo.setHintText(null);
        }
    }

    @Override // androidx.core.view.c
    public final void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(view, accessibilityEvent);
        m mVar = this.f5827b;
        EditText editText = mVar.f5845a.getEditText();
        if (!(editText instanceof AutoCompleteTextView)) {
            throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
        }
        AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText;
        if (accessibilityEvent.getEventType() == 1 && mVar.f5842o.isEnabled() && !m.g(mVar.f5845a.getEditText())) {
            m.d(mVar, autoCompleteTextView);
            mVar.f5837j = true;
            mVar.f5839l = System.currentTimeMillis();
        }
    }
}
