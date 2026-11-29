package androidx.preference;

import android.R;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.w1;

/* JADX INFO: loaded from: classes.dex */
public final class c0 extends w1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SparseArray f1932a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1933b;
    public boolean c;

    public c0(View view) {
        super(view);
        SparseArray sparseArray = new SparseArray(4);
        this.f1932a = sparseArray;
        sparseArray.put(R.id.title, view.findViewById(R.id.title));
        sparseArray.put(R.id.summary, view.findViewById(R.id.summary));
        sparseArray.put(R.id.icon, view.findViewById(R.id.icon));
        int i9 = R$id.icon_frame;
        sparseArray.put(i9, view.findViewById(i9));
        sparseArray.put(R.id.icon_frame, view.findViewById(R.id.icon_frame));
    }

    public final View c(int i9) {
        SparseArray sparseArray = this.f1932a;
        View view = (View) sparseArray.get(i9);
        if (view != null) {
            return view;
        }
        View viewFindViewById = this.itemView.findViewById(i9);
        if (viewFindViewById != null) {
            sparseArray.put(i9, viewFindViewById);
        }
        return viewFindViewById;
    }
}
