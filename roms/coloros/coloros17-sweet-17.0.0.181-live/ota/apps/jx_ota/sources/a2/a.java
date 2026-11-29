package a2;

import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.coui.appcompat.edittext.COUICardMultiInputView;

/* JADX INFO: loaded from: classes.dex */
public final class a implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ COUICardMultiInputView f39b;

    public a(COUICardMultiInputView cOUICardMultiInputView, int i9) {
        this.f39b = cOUICardMultiInputView;
        this.f38a = i9;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 1 || action == 3) {
            float x = motionEvent.getX();
            int i9 = this.f38a;
            if (x > i9) {
                float x2 = motionEvent.getX();
                COUICardMultiInputView cOUICardMultiInputView = this.f39b;
                if (x2 < cOUICardMultiInputView.getWidth() - i9) {
                    if (cOUICardMultiInputView.f3519h == null) {
                        cOUICardMultiInputView.f3519h = (InputMethodManager) cOUICardMultiInputView.getContext().getSystemService("input_method");
                    }
                    cOUICardMultiInputView.f3515b.setFocusable(true);
                    cOUICardMultiInputView.f3515b.requestFocus();
                    cOUICardMultiInputView.f3519h.showSoftInput(cOUICardMultiInputView.f3515b, 0);
                }
            }
        }
        return true;
    }
}
