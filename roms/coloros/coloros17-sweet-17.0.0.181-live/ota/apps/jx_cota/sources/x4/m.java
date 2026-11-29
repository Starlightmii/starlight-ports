package x4;

import android.view.View;
import android.widget.PopupWindow;

/* JADX INFO: loaded from: classes.dex */
public abstract class m extends PopupWindow {
    @Override // android.widget.PopupWindow
    public final void setContentView(View view) {
        super.setContentView(view);
        ((j) this).setBackgroundDrawable(null);
    }
}
