package x4;

import android.view.View;
import android.widget.AbsListView;
import com.coui.appcompat.poplist.COUITouchListView;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class o implements AbsListView.OnScrollListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ COUITouchListView f10586a;

    public o(COUITouchListView cOUITouchListView) {
        this.f10586a = cOUITouchListView;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i7, int i10, int i11) {
        COUITouchListView cOUITouchListView = this.f10586a;
        ArrayList arrayList = cOUITouchListView.f3426o;
        if (arrayList != null) {
            int iIntValue = ((Integer) arrayList.get(i7)).intValue();
            View childAt = absListView.getChildAt(0);
            if (childAt != null) {
                iIntValue = (iIntValue - childAt.getHeight()) - childAt.getTop();
            }
            cOUITouchListView.f3430s = iIntValue;
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i7) {
        p pVar = this.f10586a.f3434w;
        if (pVar.f10590a != i7) {
            if ((i7 == 1 || i7 == 2) && !pVar.f10593e.f3425n) {
                for (Map.Entry entry : pVar.f10591b.entrySet()) {
                    y3.h hVar = (y3.h) entry.getValue();
                    if (hVar.f10770h) {
                        hVar.m();
                        ((View) entry.getKey()).setAlpha(1.0f);
                    }
                }
                pVar.f10592c = true;
            } else {
                pVar.f10592c = false;
            }
            pVar.f10590a = i7;
        }
    }
}
