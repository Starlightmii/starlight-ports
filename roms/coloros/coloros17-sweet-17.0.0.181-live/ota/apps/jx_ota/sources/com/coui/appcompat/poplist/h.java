package com.coui.appcompat.poplist;

import android.graphics.Rect;
import android.view.View;
import android.widget.ImageView;
import com.google.android.material.navigation.NavigationBarItemView;

/* JADX INFO: loaded from: classes.dex */
public final class h implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4008b;

    public /* synthetic */ h(Object obj, int i9) {
        this.f4007a = i9;
        this.f4008b = obj;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        o5.a aVar;
        switch (this.f4007a) {
            case 0:
                boolean z10 = true;
                boolean z11 = (i9 == i13 && i10 == i14 && i11 == i15 && i12 == i16) ? false : true;
                StringBuilder sbT = androidx.view.e.t("PopupWindow anchor layout changed! left:", i9, ",top:", i10, ",right:");
                androidx.view.e.A(sbT, i11, ",bottom:", i12, ",oldLeft:");
                androidx.view.e.A(sbT, i13, ",oldTop:", i14, ",oldRight:");
                androidx.view.e.A(sbT, i15, ",oldBottom:", i16, ",layoutChange:");
                sbT.append(z11);
                e2.a.a("COUIPopupListWindow", sbT.toString());
                if (z11) {
                    m mVar = (m) this.f4008b;
                    mVar.getClass();
                    if (mVar.M) {
                        a1 a1Var = mVar.f4064z;
                        View view2 = mVar.f4050k;
                        a1Var.getClass();
                        if (view2 == null) {
                            e2.a.c("PopupMenuLocateHelper", "Anchor is null!");
                        } else {
                            View rootView = view2.getRootView();
                            Rect rect = a1Var.f3920i;
                            rootView.getWindowVisibleDisplayFrame(rect);
                            int iWidth = rect.width();
                            Rect rect2 = a1Var.f3916e;
                            if (iWidth == rect2.width() && rect.height() == rect2.height()) {
                                z10 = false;
                            } else {
                                e2.a.f("PopupMenuLocateHelper", "Visible bounds changed!");
                            }
                            e2.a.a("PopupMenuLocateHelper", " old content visible bounds = " + rect2 + " new content visible bounds = " + rect);
                            rect2.set(rect);
                        }
                        if (z10) {
                            mVar.dismiss();
                        }
                    }
                }
                break;
            case 1:
                NavigationBarItemView navigationBarItemView = (NavigationBarItemView) this.f4008b;
                if (navigationBarItemView.f5607p.getVisibility() == 0 && (aVar = navigationBarItemView.H) != null) {
                    Rect rect3 = new Rect();
                    ImageView imageView = navigationBarItemView.f5607p;
                    imageView.getDrawingRect(rect3);
                    aVar.setBounds(rect3);
                    aVar.e(imageView, null);
                    break;
                }
                break;
            default:
                n6.a aVar2 = (n6.a) this.f4008b;
                aVar2.getClass();
                int[] iArr = new int[2];
                view.getLocationOnScreen(iArr);
                aVar2.P = iArr[0];
                view.getWindowVisibleDisplayFrame(aVar2.J);
                break;
        }
    }
}
