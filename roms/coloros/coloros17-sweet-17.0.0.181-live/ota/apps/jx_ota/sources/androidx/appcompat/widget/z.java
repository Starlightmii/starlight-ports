package androidx.appcompat.widget;

import android.view.View;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.PopupWindow;

/* JADX INFO: loaded from: classes.dex */
public final class z implements AdapterView.OnItemClickListener, View.OnClickListener, View.OnLongClickListener, PopupWindow.OnDismissListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ActivityChooserView f912a;

    public z(ActivityChooserView activityChooserView) {
        this.f912a = activityChooserView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ActivityChooserView activityChooserView = this.f912a;
        FrameLayout frameLayout = activityChooserView.f589f;
        y yVar = activityChooserView.f586a;
        if (view == frameLayout) {
            activityChooserView.a();
            yVar.getClass();
            throw null;
        }
        if (view != activityChooserView.d) {
            throw new IllegalArgumentException();
        }
        yVar.getClass();
        throw new IllegalStateException("No data model. Did you call #setDataModel?");
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        ActivityChooserView activityChooserView = this.f912a;
        PopupWindow.OnDismissListener onDismissListener = activityChooserView.f593j;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
        androidx.core.view.f fVar = activityChooserView.f590g;
        if (fVar != null) {
            fVar.subUiVisibilityChanged(false);
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i9, long j2) {
        ((y) adapterView.getAdapter()).getClass();
        ActivityChooserView activityChooserView = this.f912a;
        activityChooserView.a();
        activityChooserView.f586a.getClass();
        throw null;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        ActivityChooserView activityChooserView = this.f912a;
        if (view != activityChooserView.f589f) {
            throw new IllegalArgumentException();
        }
        activityChooserView.f586a.getClass();
        throw null;
    }
}
