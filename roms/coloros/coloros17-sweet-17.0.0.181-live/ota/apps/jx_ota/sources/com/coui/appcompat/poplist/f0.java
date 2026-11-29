package com.coui.appcompat.poplist;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class f0 extends View.AccessibilityDelegate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3980a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m0 f3981b;

    public f0(m0 m0Var, int i9) {
        this.f3981b = m0Var;
        this.f3980a = i9;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0059  */
    @Override // android.view.View.AccessibilityDelegate
    public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
        int i9;
        o0 o0Var;
        boolean z10;
        String string;
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        m0 m0Var = this.f3981b;
        ArrayList arrayList = m0Var.c;
        if (arrayList == null || (i9 = this.f3980a) < 0 || i9 >= arrayList.size() || (o0Var = (o0) m0Var.c.get(i9)) == null) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        String str = !TextUtils.isEmpty(null) ? null : o0Var.f4102h;
        String strH = "";
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        sb2.append(str);
        if (o0Var.f4104j) {
            if (o0Var.c == 0) {
                if (TextUtils.isEmpty(null)) {
                    int i10 = o0Var.f4100f;
                    if (i10 > 0) {
                        strH = dc.a.h(new StringBuilder(" - 有"), o0Var.f4100f, "条新消息");
                    } else if (i10 == 0) {
                        strH = " - 有新消息";
                    }
                } else {
                    strH = " - 有新消息";
                }
                z10 = true;
            } else {
                z10 = false;
            }
            if (o0Var.a()) {
                string = androidx.view.e.p(sb2, strH, " - 按钮 - 已折叠 - 点按两次即可展开");
            } else if (o0Var.a()) {
                if (!z10 || TextUtils.isEmpty(strH)) {
                    sb2.append(" - 点按两次即可激活");
                    string = sb2.toString();
                } else {
                    string = androidx.view.e.p(sb2, strH, " - 点按两次即可激活");
                }
            } else if (o0Var.f4103i) {
                sb2.append(" - 已选中 - 点按两次即可切换");
                string = sb2.toString();
            } else {
                sb2.append(" - 未选中 - 点按两次即可切换");
                string = sb2.toString();
            }
        } else {
            sb2.append(" - 已停用");
            string = sb2.toString();
        }
        if (!TextUtils.isEmpty(string)) {
            accessibilityNodeInfo.setContentDescription(string);
        }
        if (o0Var.a()) {
            accessibilityNodeInfo.setClassName("android.widget.Button");
            accessibilityNodeInfo.setCheckable(false);
            accessibilityNodeInfo.setChecked(false);
        } else if (o0Var.f4103i) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(o0Var.f4103i);
            accessibilityNodeInfo.setClassName("android.widget.CheckBox");
        } else {
            accessibilityNodeInfo.setClassName("android.widget.Button");
            accessibilityNodeInfo.setCheckable(false);
        }
        accessibilityNodeInfo.setEnabled(o0Var.f4104j);
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(View view, int i9, Bundle bundle) {
        ArrayList arrayList;
        int i10;
        o0 o0Var;
        if (i9 != 16) {
            return super.performAccessibilityAction(view, i9, bundle);
        }
        m0 m0Var = this.f3981b;
        if (m0Var.d == null || (arrayList = m0Var.c) == null || (i10 = this.f3980a) < 0 || i10 >= arrayList.size() || (o0Var = (o0) m0Var.c.get(i10)) == null) {
            return false;
        }
        m0Var.d.onItemClick(null, view, this.f3980a, o0Var.f4097a);
        return true;
    }
}
