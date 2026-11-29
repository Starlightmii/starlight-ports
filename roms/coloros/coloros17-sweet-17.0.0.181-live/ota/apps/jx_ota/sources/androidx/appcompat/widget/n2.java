package androidx.appcompat.widget;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;

/* JADX INFO: loaded from: classes.dex */
public final class n2 extends BaseAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ScrollingTabContainerView f818a;

    public n2(ScrollingTabContainerView scrollingTabContainerView) {
        this.f818a = scrollingTabContainerView;
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return this.f818a.f637b.getChildCount();
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i9) {
        ((o2) this.f818a.f637b.getChildAt(i9)).getClass();
        return null;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i9) {
        return i9;
    }

    @Override // android.widget.Adapter
    public final View getView(int i9, View view, ViewGroup viewGroup) {
        if (view != null) {
            getItem(i9);
            throw null;
        }
        getItem(i9);
        ScrollingTabContainerView scrollingTabContainerView = this.f818a;
        scrollingTabContainerView.getClass();
        new o2(scrollingTabContainerView, scrollingTabContainerView.getContext());
        throw null;
    }
}
