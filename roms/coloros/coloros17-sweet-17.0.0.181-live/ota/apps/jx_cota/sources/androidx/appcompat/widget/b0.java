package androidx.appcompat.widget;

import android.view.View;
import android.widget.AdapterView;
import android.widget.PopupWindow;

/* JADX INFO: loaded from: classes.dex */
public final class b0 implements AdapterView.OnItemClickListener, View.OnClickListener, View.OnLongClickListener, PopupWindow.OnDismissListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ActivityChooserView f659a;

    public b0(ActivityChooserView activityChooserView) {
        this.f659a = activityChooserView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ActivityChooserView activityChooserView = this.f659a;
        a0 a0Var = activityChooserView.f513a;
        if (view == activityChooserView.f517f) {
            activityChooserView.a();
            a0Var.getClass();
            throw null;
        }
        if (view != activityChooserView.d) {
            throw new IllegalArgumentException();
        }
        a0Var.getClass();
        throw new IllegalStateException("No data model. Did you call #setDataModel?");
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        ActivityChooserView activityChooserView = this.f659a;
        PopupWindow.OnDismissListener onDismissListener = activityChooserView.j;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
        i0.e eVar = activityChooserView.f518g;
        if (eVar != null) {
            eVar.subUiVisibilityChanged(false);
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i7, long j) {
        ((a0) adapterView.getAdapter()).getClass();
        ActivityChooserView activityChooserView = this.f659a;
        activityChooserView.a();
        activityChooserView.f513a.getClass();
        throw null;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        ActivityChooserView activityChooserView = this.f659a;
        if (view != activityChooserView.f517f) {
            throw new IllegalArgumentException();
        }
        activityChooserView.f513a.getClass();
        throw null;
    }
}
