package com.coui.appcompat.poplist;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f4003a;

    public /* synthetic */ g(m mVar) {
        this.f4003a = mVar;
    }

    public boolean a() {
        m mVar = this.f4003a;
        View view = mVar.V;
        if (view == null || !(view instanceof RecyclerView)) {
            return false;
        }
        RecyclerView recyclerView = (RecyclerView) view;
        return (recyclerView.computeVerticalScrollOffset() == mVar.W && recyclerView.computeHorizontalScrollOffset() == mVar.X) ? false : true;
    }
}
