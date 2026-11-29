package p4;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.p0;
import androidx.recyclerview.widget.s1;
import com.support.dialog.R$layout;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class l extends p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f8180a;

    public l(Context context, List list) {
        this.f8180a = new ArrayList(list);
    }

    @Override // androidx.recyclerview.widget.p0
    public final int getItemCount() {
        return this.f8180a.size();
    }

    @Override // androidx.recyclerview.widget.p0
    public final void onBindViewHolder(s1 s1Var, int i7) {
        throw a0.c.i(this.f8180a, i7);
    }

    @Override // androidx.recyclerview.widget.p0
    public final s1 onCreateViewHolder(ViewGroup viewGroup, int i7) {
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.coui_guide_page_item, viewGroup, false);
        k kVar = new k(viewInflate);
        return kVar;
    }
}
