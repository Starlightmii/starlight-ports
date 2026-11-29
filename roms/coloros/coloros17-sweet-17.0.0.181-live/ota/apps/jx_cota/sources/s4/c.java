package s4;

import com.coui.appcompat.edittext.COUICardMultiInputView;
import com.coui.appcompat.edittext.COUIEditText;
import com.support.appcompat.R$attr;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8886a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ COUICardMultiInputView f8887b;

    public /* synthetic */ c(COUICardMultiInputView cOUICardMultiInputView, int i7) {
        this.f8886a = i7;
        this.f8887b = cOUICardMultiInputView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8886a) {
            case 0:
                COUICardMultiInputView cOUICardMultiInputView = this.f8887b;
                COUIEditText cOUIEditText = cOUICardMultiInputView.f3208b;
                cOUIEditText.setPadding(cOUIEditText.getPaddingLeft(), cOUICardMultiInputView.f3208b.getPaddingTop(), cOUICardMultiInputView.f3208b.getPaddingRight(), cOUICardMultiInputView.f3210e.getMeasuredHeight());
                break;
            default:
                COUICardMultiInputView cOUICardMultiInputView2 = this.f8887b;
                if (cOUICardMultiInputView2.f3216l) {
                    COUICardMultiInputView.f(cOUICardMultiInputView2, cOUICardMultiInputView2.f3215k, x1.j.d(cOUICardMultiInputView2.getContext(), R$attr.couiColorHintNeutral));
                    cOUICardMultiInputView2.f3216l = false;
                }
                break;
        }
    }
}
