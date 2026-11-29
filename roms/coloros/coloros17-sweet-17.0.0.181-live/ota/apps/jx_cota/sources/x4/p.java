package x4;

import android.util.Log;
import android.view.View;
import com.coui.appcompat.poplist.COUITouchListView;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10590a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f10591b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f10592c = false;
    public boolean d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ COUITouchListView f10593e;

    public p(COUITouchListView cOUITouchListView) {
        this.f10593e = cOUITouchListView;
    }

    public final void a(int i7, boolean z10) {
        COUITouchListView cOUITouchListView = this.f10593e;
        int i10 = cOUITouchListView.f3420h;
        if (i10 != -1 && COUITouchListView.b(cOUITouchListView.getChildAt(i10 - cOUITouchListView.getFirstVisiblePosition()))) {
            float f2 = z10 ? 1.0f : 0.0f;
            int i11 = cOUITouchListView.f3420h;
            if (i11 > 0 && (!z10 || i7 != -2)) {
                b(f2, (i11 - 1) - cOUITouchListView.getFirstVisiblePosition());
            }
            if (cOUITouchListView.f3420h < cOUITouchListView.getCount() - 1) {
                if (z10 && i7 == 2) {
                    return;
                }
                b(f2, (cOUITouchListView.f3420h + 1) - cOUITouchListView.getFirstVisiblePosition());
            }
        }
    }

    public final void b(float f2, int i7) {
        COUITouchListView cOUITouchListView = this.f10593e;
        View childAt = cOUITouchListView.getChildAt(i7);
        if (childAt == null || this.f10592c || this.d || childAt.getAlpha() == f2) {
            return;
        }
        int firstVisiblePosition = cOUITouchListView.getFirstVisiblePosition() + i7;
        if (firstVisiblePosition < 0 || firstVisiblePosition >= cOUITouchListView.getAdapter().getCount()) {
            Log.e("COUITouchListView", "startDividerAnimation adapterPosition in error range！,getAdapter().getCount():" + cOUITouchListView.getAdapter().getCount() + ",position:" + i7 + ",getFirstVisiblePosition():" + cOUITouchListView.getFirstVisiblePosition());
            return;
        }
        if (cOUITouchListView.getAdapter().getItemViewType(firstVisiblePosition) == 2) {
            return;
        }
        HashMap map = this.f10591b;
        y3.h hVar = (y3.h) map.get(childAt);
        if (hVar == null) {
            hVar = new y3.h(new q0.h());
            y3.i iVar = new y3.i();
            iVar.a(0.0f);
            iVar.b(0.25f);
            hVar.f10778y = iVar;
            hVar.h(0.002f);
            hVar.b(new f5.e(childAt, 1));
            hVar.j(1.0f);
            map.put(childAt, hVar);
        }
        hVar.k(f2);
    }
}
