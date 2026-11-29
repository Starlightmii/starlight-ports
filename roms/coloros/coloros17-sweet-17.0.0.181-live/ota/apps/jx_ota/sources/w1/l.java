package w1;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.t0;
import androidx.recyclerview.widget.w1;
import com.support.dialog.R$layout;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class l extends t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f13512a;

    public l(Context context, List list) {
        this.f13512a = new ArrayList(list);
    }

    @Override // androidx.recyclerview.widget.t0
    public final int getItemCount() {
        return this.f13512a.size();
    }

    @Override // androidx.recyclerview.widget.t0
    public final void onBindViewHolder(w1 w1Var, int i9) {
        this.f13512a.get(i9).getClass();
        throw new ClassCastException();
    }

    @Override // androidx.recyclerview.widget.t0
    public final w1 onCreateViewHolder(ViewGroup viewGroup, int i9) {
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.coui_guide_page_item, viewGroup, false);
        k kVar = new k(viewInflate);
        return kVar;
    }
}
