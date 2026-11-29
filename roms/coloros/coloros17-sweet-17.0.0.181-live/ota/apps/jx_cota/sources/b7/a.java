package b7;

import a0.c;
import android.graphics.Rect;
import android.view.View;
import android.widget.ImageView;
import com.google.android.material.navigation.NavigationBarItemView;
import x4.j;
import x4.q0;

/* JADX INFO: loaded from: classes.dex */
public final class a implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2630a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2631b;

    public /* synthetic */ a(int i7, Object obj) {
        this.f2630a = i7;
        this.f2631b = obj;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i7, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        d6.a aVar;
        switch (this.f2630a) {
            case 0:
                b bVar = (b) this.f2631b;
                bVar.getClass();
                int[] iArr = new int[2];
                view.getLocationOnScreen(iArr);
                bVar.J = iArr[0];
                view.getWindowVisibleDisplayFrame(bVar.D);
                break;
            case 1:
                NavigationBarItemView navigationBarItemView = (NavigationBarItemView) this.f2631b;
                ImageView imageView = navigationBarItemView.f4571k;
                if (imageView.getVisibility() == 0 && (aVar = navigationBarItemView.B) != null) {
                    Rect rect = new Rect();
                    imageView.getDrawingRect(rect);
                    aVar.setBounds(rect);
                    aVar.e(imageView, null);
                    break;
                }
                break;
            default:
                boolean z10 = true;
                boolean z11 = (i7 == i13 && i10 == i14 && i11 == i15 && i12 == i16) ? false : true;
                StringBuilder sbR = c.r("PopupWindow anchor layout changed! left:", i7, i10, ",top:", ",right:");
                okio.a.t(sbR, i11, ",bottom:", i12, ",oldLeft:");
                okio.a.t(sbR, i13, ",oldTop:", i14, ",oldRight:");
                okio.a.t(sbR, i15, ",oldBottom:", i16, ",layoutChange:");
                sbR.append(z11);
                w4.a.a("COUIPopupListWindow", sbR.toString());
                if (z11) {
                    j jVar = (j) this.f2631b;
                    jVar.getClass();
                    if (jVar.K) {
                        q0 q0Var = jVar.f10571x;
                        View view2 = jVar.f10557i;
                        q0Var.getClass();
                        if (view2 == null) {
                            w4.a.b("PopupMenuLocateHelper", "Anchor is null!");
                        } else {
                            View rootView = view2.getRootView();
                            Rect rect2 = q0Var.f10600h;
                            rootView.getWindowVisibleDisplayFrame(rect2);
                            int iWidth = rect2.width();
                            Rect rect3 = q0Var.d;
                            if (iWidth == rect3.width() && rect2.height() == rect3.height()) {
                                z10 = false;
                            } else {
                                w4.a.e("PopupMenuLocateHelper", "Visible bounds changed!");
                            }
                            w4.a.a("PopupMenuLocateHelper", " old content visible bounds = " + rect3 + " new content visible bounds = " + rect2);
                            rect3.set(rect2);
                        }
                        if (z10) {
                            jVar.dismiss();
                        }
                    }
                }
                break;
        }
    }
}
