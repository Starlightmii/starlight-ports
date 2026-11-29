package com.google.android.material.textfield;

import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.Spinner;

/* JADX INFO: loaded from: classes.dex */
public final class k extends w {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f4840b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(o oVar, TextInputLayout textInputLayout) {
        super(textInputLayout);
        this.f4840b = oVar;
    }

    @Override // com.google.android.material.textfield.w, i0.b
    public final void onInitializeAccessibilityNodeInfo(View view, j0.g gVar) {
        super.onInitializeAccessibilityNodeInfo(view, gVar);
        if (!o.g(this.f4840b.f4857a.getEditText())) {
            gVar.i(Spinner.class.getName());
        }
        AccessibilityNodeInfo accessibilityNodeInfo = gVar.f6407a;
        if (accessibilityNodeInfo.isShowingHintText()) {
            accessibilityNodeInfo.setHintText(null);
        }
    }

    @Override // i0.b
    public final void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(view, accessibilityEvent);
        o oVar = this.f4840b;
        EditText editText = oVar.f4857a.getEditText();
        if (!(editText instanceof AutoCompleteTextView)) {
            throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
        }
        AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText;
        if (accessibilityEvent.getEventType() == 1 && oVar.f4854o.isEnabled() && !o.g(oVar.f4857a.getEditText())) {
            o.d(oVar, autoCompleteTextView);
            oVar.j = true;
            oVar.f4851l = System.currentTimeMillis();
        }
    }
}
