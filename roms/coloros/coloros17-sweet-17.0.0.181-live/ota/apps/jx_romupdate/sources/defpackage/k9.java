package defpackage;

import android.database.DataSetObserver;
import androidx.appcompat.widget.ListPopupWindow;
import androidx.viewpager.widget.PagerTitleStrip;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class k9 extends DataSetObserver {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ k9(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ListPopupWindow listPopupWindow = (ListPopupWindow) obj;
                if (listPopupWindow.y.isShowing()) {
                    listPopupWindow.d();
                }
                break;
            default:
                PagerTitleStrip pagerTitleStrip = (PagerTitleStrip) obj;
                pagerTitleStrip.a.getClass();
                pagerTitleStrip.c(0);
                float f = pagerTitleStrip.f;
                if (f < 0.0f) {
                    f = 0.0f;
                }
                pagerTitleStrip.a.getClass();
                pagerTitleStrip.d(0, f, true);
                break;
        }
    }

    @Override // android.database.DataSetObserver
    public void onInvalidated() {
        switch (this.a) {
            case 0:
                ((ListPopupWindow) this.b).dismiss();
                break;
            default:
                super.onInvalidated();
                break;
        }
    }
}
