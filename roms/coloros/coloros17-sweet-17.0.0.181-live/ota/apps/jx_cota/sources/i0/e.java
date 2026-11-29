package i0;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {
    private static final String TAG = "ActionProvider(support)";
    private final Context mContext;
    private c mSubUiVisibilityListener;
    private d mVisibilityListener;

    public e(Context context) {
        this.mContext = context;
    }

    public Context getContext() {
        return this.mContext;
    }

    public abstract boolean hasSubMenu();

    public abstract boolean isVisible();

    public abstract View onCreateActionView(MenuItem menuItem);

    public abstract boolean onPerformDefaultAction();

    public abstract void onPrepareSubMenu(SubMenu subMenu);

    public abstract boolean overridesItemVisibility();

    public void reset() {
        this.mVisibilityListener = null;
        this.mSubUiVisibilityListener = null;
    }

    public void setSubUiVisibilityListener(c cVar) {
        this.mSubUiVisibilityListener = cVar;
    }

    public abstract void setVisibilityListener(d dVar);

    public void subUiVisibilityChanged(boolean z10) {
        c cVar = this.mSubUiVisibilityListener;
        if (cVar != null) {
            ((androidx.appcompat.widget.q) cVar).k(z10);
        }
    }
}
