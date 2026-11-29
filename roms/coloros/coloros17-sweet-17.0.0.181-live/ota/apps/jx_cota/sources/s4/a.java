package s4;

import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.coui.appcompat.edittext.COUICardMultiInputView;

/* JADX INFO: loaded from: classes.dex */
public final class a implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ COUICardMultiInputView f8883b;

    public a(COUICardMultiInputView cOUICardMultiInputView, int i7) {
        this.f8883b = cOUICardMultiInputView;
        this.f8882a = i7;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 1 || action == 3) {
            float x5 = motionEvent.getX();
            int i7 = this.f8882a;
            if (x5 > i7) {
                float x7 = motionEvent.getX();
                COUICardMultiInputView cOUICardMultiInputView = this.f8883b;
                if (x7 < cOUICardMultiInputView.getWidth() - i7) {
                    if (cOUICardMultiInputView.f3213h == null) {
                        cOUICardMultiInputView.f3213h = (InputMethodManager) cOUICardMultiInputView.getContext().getSystemService("input_method");
                    }
                    cOUICardMultiInputView.f3208b.setFocusable(true);
                    cOUICardMultiInputView.f3208b.requestFocus();
                    cOUICardMultiInputView.f3213h.showSoftInput(cOUICardMultiInputView.f3208b, 0);
                }
            }
        }
        return true;
    }
}
