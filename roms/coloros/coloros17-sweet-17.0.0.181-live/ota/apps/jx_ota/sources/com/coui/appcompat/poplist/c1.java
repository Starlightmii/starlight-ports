package com.coui.appcompat.poplist;

import android.app.Dialog;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.TextView;
import com.coui.appcompat.preference.COUIEditTextPreference;
import com.coui.appcompat.preference.COUIListPreference;
import com.coui.appcompat.preference.COUIMultiSelectListPreference;
import com.coui.appcompat.statement.COUIMaxHeightScrollView;
import com.facebook.rebound.ui.SpringConfiguratorView;
import com.support.dialog.R$id;

/* JADX INFO: loaded from: classes.dex */
public final class c1 implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f3965b;

    public /* synthetic */ c1(Object obj, int i9) {
        this.f3964a = i9;
        this.f3965b = obj;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.f3964a) {
            case 0:
                if (motionEvent.getActionMasked() == 0) {
                    com.oplus.ota.enterprise.download.b bVar = (com.oplus.ota.enterprise.download.b) this.f3965b;
                    ((float[]) bVar.d)[0] = motionEvent.getX();
                    ((float[]) bVar.d)[1] = motionEvent.getY();
                }
                return false;
            case 1:
                if (motionEvent.getActionMasked() != 0) {
                    return false;
                }
                ((COUIEditTextPreference) this.f3965b).f4182g0.set((int) motionEvent.getX(), (int) motionEvent.getY());
                return false;
            case 2:
                if (motionEvent.getActionMasked() != 0) {
                    return false;
                }
                ((COUIListPreference) this.f3965b).f4197j0.set((int) motionEvent.getX(), (int) motionEvent.getY());
                return false;
            case 3:
                if (motionEvent.getActionMasked() != 0) {
                    return false;
                }
                ((COUIMultiSelectListPreference) this.f3965b).f4228h0.set((int) motionEvent.getX(), (int) motionEvent.getY());
                return false;
            case 4:
                int actionMasked = motionEvent.getActionMasked();
                TextView textView = (TextView) this.f3965b;
                int selectionStart = textView.getSelectionStart();
                int selectionEnd = textView.getSelectionEnd();
                int offsetForPosition = textView.getOffsetForPosition(motionEvent.getX(), motionEvent.getY());
                boolean z10 = selectionStart == selectionEnd || offsetForPosition <= selectionStart || offsetForPosition >= selectionEnd;
                if (actionMasked != 0) {
                    if (actionMasked == 1 || actionMasked == 3) {
                        textView.setPressed(false);
                        textView.postInvalidateDelayed(70L);
                    }
                } else if (!z10) {
                    textView.setPressed(true);
                    textView.invalidate();
                }
                return false;
            case 5:
                if (motionEvent.getAction() != 0) {
                    return true;
                }
                l3.b bVar2 = ((SpringConfiguratorView) this.f3965b).c;
                bVar2.b(bVar2.f11335f == 1.0d ? 0.0d : 1.0d);
                return true;
            case 6:
                COUIMaxHeightScrollView cOUIMaxHeightScrollView = (COUIMaxHeightScrollView) this.f3965b;
                return cOUIMaxHeightScrollView.getHeight() < cOUIMaxHeightScrollView.getMaxHeight();
            default:
                View viewFindViewById = view.findViewById(R$id.parentPanel);
                Dialog dialog = (Dialog) this.f3965b;
                if (viewFindViewById == null) {
                    e2.a.c("COUIAlertDialogBuilder", "parentPanel is null; Need to check whether the application has a layout that covers the coui's");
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

    public c1(Dialog dialog) {
        this.f3964a = 7;
        this.f3965b = dialog;
        ViewConfiguration.get(dialog.getContext()).getScaledWindowTouchSlop();
    }
}
