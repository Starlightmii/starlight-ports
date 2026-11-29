package x4;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f10516a;

    public /* synthetic */ e(j jVar) {
        this.f10516a = jVar;
    }

    public boolean a() {
        j jVar = this.f10516a;
        View view = jVar.T;
        if (view == null || !(view instanceof RecyclerView)) {
            return false;
        }
        RecyclerView recyclerView = (RecyclerView) view;
        return (recyclerView.computeVerticalScrollOffset() == jVar.U && recyclerView.computeHorizontalScrollOffset() == jVar.V) ? false : true;
    }
}
