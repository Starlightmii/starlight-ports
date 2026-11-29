package x4;

import android.os.Bundle;
import android.view.View;
import android.view.ViewParent;
import com.coui.appcompat.poplist.COUITouchListView;

/* JADX INFO: loaded from: classes.dex */
public final class r extends View.AccessibilityDelegate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10618a;

    public r(int i7) {
        this.f10618a = i7;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(View view, int i7, Bundle bundle) {
        super.performAccessibilityAction(view, i7, bundle);
        if (i7 != 16) {
            return true;
        }
        ViewParent parent = view.getParent();
        if (!(parent instanceof COUITouchListView)) {
            return true;
        }
        COUITouchListView cOUITouchListView = (COUITouchListView) parent;
        int firstVisiblePosition = this.f10618a - cOUITouchListView.getFirstVisiblePosition();
        cOUITouchListView.performItemClick(cOUITouchListView.getChildAt(firstVisiblePosition), firstVisiblePosition, cOUITouchListView.getItemIdAtPosition(firstVisiblePosition));
        return true;
    }
}
