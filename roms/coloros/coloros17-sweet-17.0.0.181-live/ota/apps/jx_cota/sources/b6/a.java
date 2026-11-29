package b6;

import android.app.Dialog;
import android.graphics.RectF;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import com.coui.appcompat.statement.COUIMaxHeightScrollView;
import com.facebook.rebound.ui.SpringConfiguratorView;
import com.support.dialog.R$id;

/* JADX INFO: loaded from: classes.dex */
public final class a implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2622a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final KeyEvent.Callback f2623b;

    public /* synthetic */ a(FrameLayout frameLayout, int i7) {
        this.f2622a = i7;
        this.f2623b = frameLayout;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.f2622a) {
            case 0:
                if (motionEvent.getAction() != 0) {
                    return true;
                }
                a6.d dVar = ((SpringConfiguratorView) this.f2623b).f4191c;
                dVar.c(dVar.f112f == 1.0d ? 0.0d : 1.0d);
                return true;
            case 1:
                COUIMaxHeightScrollView cOUIMaxHeightScrollView = (COUIMaxHeightScrollView) this.f2623b;
                return cOUIMaxHeightScrollView.getHeight() < cOUIMaxHeightScrollView.getMaxHeight();
            default:
                View viewFindViewById = view.findViewById(R$id.parentPanel);
                Dialog dialog = (Dialog) this.f2623b;
                if (viewFindViewById == null) {
                    w4.a.b("COUIAlertDialogBuilder", "parentPanel is null; Need to check whether the application has a layout that covers the coui's");
                    return dialog.onTouchEvent(motionEvent);
                }
                if (new RectF(viewFindViewById.getPaddingLeft() + viewFindViewById.getLeft(), viewFindViewById.getPaddingTop() + viewFindViewById.getTop(), viewFindViewById.getRight() - viewFindViewById.getPaddingRight(), viewFindViewById.getBottom() - viewFindViewById.getPaddingBottom()).contains(motionEvent.getX(), motionEvent.getY())) {
                    return false;
                }
                MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                if (motionEvent.getAction() == 1) {
                    motionEventObtain.setAction(4);
                }
                view.performClick();
                boolean zOnTouchEvent = dialog.onTouchEvent(motionEventObtain);
                motionEventObtain.recycle();
                return zOnTouchEvent;
        }
    }

    public a(Dialog dialog) {
        this.f2622a = 2;
        this.f2623b = dialog;
        ViewConfiguration.get(dialog.getContext()).getScaledWindowTouchSlop();
    }
}
