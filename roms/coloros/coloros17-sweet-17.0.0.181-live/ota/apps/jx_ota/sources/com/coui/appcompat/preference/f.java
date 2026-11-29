package com.coui.appcompat.preference;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.support.appcompat.R$string;

/* JADX INFO: loaded from: classes.dex */
public final class f extends View.AccessibilityDelegate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4311a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4312b;

    public /* synthetic */ f(Object obj, int i9) {
        this.f4311a = i9;
        this.f4312b = obj;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfo info) {
        switch (this.f4311a) {
            case 0:
                kotlin.jvm.internal.j.g(host, "host");
                kotlin.jvm.internal.j.g(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                COUICheckBoxPreference cOUICheckBoxPreference = (COUICheckBoxPreference) this.f4312b;
                String string = cOUICheckBoxPreference.f1886a.getResources().getString(R$string.coui_accessibility_switch);
                kotlin.jvm.internal.j.f(string, "getString(...)");
                String string2 = cOUICheckBoxPreference.f1886a.getResources().getString(R$string.coui_accessibility_select_all);
                kotlin.jvm.internal.j.f(string2, "getString(...)");
                COUICheckBox cOUICheckBox = cOUICheckBoxPreference.Z;
                if (cOUICheckBox != null && cOUICheckBox.getState() == 1) {
                    string = string2;
                }
                info.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, string));
                break;
            default:
                super.onInitializeAccessibilityNodeInfo(host, info);
                EditText editText = ((com.google.android.material.textfield.p) this.f4312b).f5851b.getEditText();
                if (editText != null) {
                    info.setLabeledBy(editText);
                }
                break;
        }
    }
}
