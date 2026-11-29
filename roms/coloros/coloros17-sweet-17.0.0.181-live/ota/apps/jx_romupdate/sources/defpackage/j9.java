package defpackage;

import androidx.appcompat.widget.ListPopupWindow;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class j9 implements Runnable {
    public final /* synthetic */ int a;
    public /* synthetic */ ListPopupWindow b;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                j6 j6Var = this.b.c;
                if (j6Var != null) {
                    j6Var.i = true;
                    j6Var.requestLayout();
                }
                break;
            default:
                ListPopupWindow listPopupWindow = this.b;
                j6 j6Var2 = listPopupWindow.c;
                if (j6Var2 != null) {
                    WeakHashMap weakHashMap = ng.a;
                    if (j6Var2.isAttachedToWindow() && listPopupWindow.c.getCount() > listPopupWindow.c.getChildCount() && listPopupWindow.c.getChildCount() <= listPopupWindow.m) {
                        listPopupWindow.y.setInputMethodMode(2);
                        listPopupWindow.d();
                        break;
                    }
                }
                break;
        }
    }
}
