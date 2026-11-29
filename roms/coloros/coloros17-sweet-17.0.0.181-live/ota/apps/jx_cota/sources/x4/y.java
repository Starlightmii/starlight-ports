package x4;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class y extends View.AccessibilityDelegate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10685a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d0 f10686b;

    public y(d0 d0Var, int i7) {
        this.f10686b = d0Var;
        this.f10685a = i7;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x005a  */
    @Override // android.view.View.AccessibilityDelegate
    public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
        int i7;
        f0 f0Var;
        boolean z10;
        String string;
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        d0 d0Var = this.f10686b;
        ArrayList arrayList = d0Var.f10497c;
        if (arrayList == null || (i7 = this.f10685a) < 0 || i7 >= arrayList.size() || (f0Var = (f0) d0Var.f10497c.get(i7)) == null) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        String str = !TextUtils.isEmpty(null) ? null : f0Var.f10534h;
        String strL = "";
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        sb.append(str);
        if (f0Var.j) {
            if (f0Var.f10530c == 0) {
                if (TextUtils.isEmpty(null)) {
                    int i10 = f0Var.f10532f;
                    if (i10 > 0) {
                        strL = okio.a.l(new StringBuilder(" - 有"), f0Var.f10532f, "条新消息");
                    } else if (i10 == 0) {
                        strL = " - 有新消息";
                    }
                } else {
                    strL = " - 有新消息";
                }
                z10 = true;
            } else {
                z10 = false;
            }
            if (f0Var.a()) {
                string = a0.c.q(sb, strL, " - 按钮 - 已折叠 - 点按两次即可展开");
            } else if (f0Var.a()) {
                if (!z10 || TextUtils.isEmpty(strL)) {
                    sb.append(" - 点按两次即可激活");
                    string = sb.toString();
                } else {
                    string = a0.c.q(sb, strL, " - 点按两次即可激活");
                }
            } else if (f0Var.f10535i) {
                sb.append(" - 已选中 - 点按两次即可切换");
                string = sb.toString();
            } else {
                sb.append(" - 未选中 - 点按两次即可切换");
                string = sb.toString();
            }
        } else {
            sb.append(" - 已停用");
            string = sb.toString();
        }
        if (!TextUtils.isEmpty(string)) {
            accessibilityNodeInfo.setContentDescription(string);
        }
        if (f0Var.a()) {
            accessibilityNodeInfo.setClassName("android.widget.Button");
            accessibilityNodeInfo.setCheckable(false);
            accessibilityNodeInfo.setChecked(false);
        } else if (f0Var.f10535i) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(f0Var.f10535i);
            accessibilityNodeInfo.setClassName("android.widget.CheckBox");
        } else {
            accessibilityNodeInfo.setClassName("android.widget.Button");
            accessibilityNodeInfo.setCheckable(false);
        }
        accessibilityNodeInfo.setEnabled(f0Var.j);
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(View view, int i7, Bundle bundle) {
        ArrayList arrayList;
        int i10;
        f0 f0Var;
        super.performAccessibilityAction(view, i7, bundle);
        if (i7 != 16) {
            return true;
        }
        d0 d0Var = this.f10686b;
        if (d0Var.d == null || (arrayList = d0Var.f10497c) == null || (i10 = this.f10685a) < 0 || i10 >= arrayList.size() || (f0Var = (f0) d0Var.f10497c.get(i10)) == null || !f0Var.j) {
            return true;
        }
        d0Var.d.onItemClick(null, view, this.f10685a, f0Var.f10528a);
        return true;
    }
}
