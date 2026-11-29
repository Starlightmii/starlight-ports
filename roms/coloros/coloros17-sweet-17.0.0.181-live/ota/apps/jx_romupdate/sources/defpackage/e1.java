package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
import androidx.appcompat.widget.ActivityChooserView;
import androidx.appcompat.widget.AppCompatSpinner;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class e1 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ int a;
    public /* synthetic */ Object b;

    public /* synthetic */ e1(int i) {
        this.a = i;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        switch (this.a) {
            case 0:
                ActivityChooserView activityChooserView = (ActivityChooserView) this.b;
                if (activityChooserView.b().y.isShowing()) {
                    if (!activityChooserView.isShown()) {
                        activityChooserView.b().dismiss();
                    } else {
                        activityChooserView.b().d();
                    }
                }
                break;
            case 1:
                AppCompatSpinner appCompatSpinner = (AppCompatSpinner) this.b;
                w2 w2Var = appCompatSpinner.f;
                if (!w2Var.b()) {
                    w2Var.l(appCompatSpinner.getTextDirection(), appCompatSpinner.getTextAlignment());
                }
                ViewTreeObserver viewTreeObserver = appCompatSpinner.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeOnGlobalLayoutListener(this);
                }
                break;
            case 2:
                v2 v2Var = (v2) this.b;
                AppCompatSpinner appCompatSpinner2 = v2Var.D;
                WeakHashMap weakHashMap = ng.a;
                if (appCompatSpinner2.isAttachedToWindow() && appCompatSpinner2.getGlobalVisibleRect(v2Var.B)) {
                    v2Var.q();
                    v2Var.d();
                } else {
                    v2Var.dismiss();
                }
                break;
            case 3:
                t4 t4Var = (t4) this.b;
                ArrayList arrayList = t4Var.h;
                if (t4Var.b() && arrayList.size() > 0) {
                    int i = 0;
                    if (!((s4) arrayList.get(0)).a.x) {
                        View view = t4Var.o;
                        if (view != null && view.isShown()) {
                            int size = arrayList.size();
                            while (i < size) {
                                Object obj = arrayList.get(i);
                                i++;
                                ((s4) obj).a.d();
                            }
                        } else {
                            t4Var.dismiss();
                        }
                    }
                    break;
                }
                break;
            default:
                fe feVar = (fe) this.b;
                ma maVar = feVar.h;
                if (feVar.b() && !maVar.x) {
                    View view2 = feVar.m;
                    if (view2 != null && view2.isShown()) {
                        maVar.d();
                    } else {
                        feVar.dismiss();
                    }
                    break;
                }
                break;
        }
    }
}
