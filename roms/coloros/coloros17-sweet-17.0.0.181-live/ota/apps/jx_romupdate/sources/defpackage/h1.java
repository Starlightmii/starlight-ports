package defpackage;

import android.view.View;
import android.widget.AdapterView;
import android.widget.PopupWindow;
import androidx.appcompat.widget.ActivityChooserView;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class h1 implements AdapterView.OnItemClickListener, View.OnClickListener, View.OnLongClickListener, PopupWindow.OnDismissListener {
    public /* synthetic */ ActivityChooserView a;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ActivityChooserView activityChooserView = this.a;
        g1 g1Var = activityChooserView.a;
        if (view == activityChooserView.e) {
            activityChooserView.a();
            g1Var.getClass();
            throw null;
        }
        if (view != activityChooserView.d) {
            throw new IllegalArgumentException();
        }
        g1Var.getClass();
        throw new IllegalStateException("No data model. Did you call #setDataModel?");
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        ((g1) adapterView.getAdapter()).getClass();
        ActivityChooserView activityChooserView = this.a;
        activityChooserView.a();
        activityChooserView.a.getClass();
        throw null;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        ActivityChooserView activityChooserView = this.a;
        if (view != activityChooserView.e) {
            throw new IllegalArgumentException();
        }
        activityChooserView.a.getClass();
        throw null;
    }
}
