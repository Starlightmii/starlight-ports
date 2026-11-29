package z6;

import android.view.ViewGroup;
import com.coui.appcompat.list.COUIListView;
import com.google.android.setupdesign.view.BottomScrollView;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13782a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f13783b;

    public /* synthetic */ a(ViewGroup viewGroup, int i9) {
        this.f13782a = i9;
        this.f13783b = viewGroup;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup = this.f13783b;
        switch (this.f13782a) {
            case 0:
                int i9 = BottomScrollView.c;
                ((BottomScrollView) viewGroup).getClass();
                break;
            default:
                COUIListView cOUIListView = (COUIListView) viewGroup;
                if (!cOUIListView.mUpScroll) {
                    cOUIListView.a(cOUIListView.getLastVisiblePosition() + 1, cOUIListView.getPaddingBottom());
                } else {
                    cOUIListView.setSelectionFromTop(cOUIListView.getFirstVisiblePosition() - 1, -cOUIListView.getPaddingTop());
                }
                break;
        }
    }
}
