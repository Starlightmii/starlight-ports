package a2;

import com.coui.appcompat.edittext.COUICardMultiInputView;
import com.coui.appcompat.edittext.COUIEditText;
import com.support.appcompat.R$attr;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ COUICardMultiInputView f46b;

    public /* synthetic */ c(COUICardMultiInputView cOUICardMultiInputView, int i9) {
        this.f45a = i9;
        this.f46b = cOUICardMultiInputView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f45a) {
            case 0:
                COUICardMultiInputView cOUICardMultiInputView = this.f46b;
                COUIEditText cOUIEditText = cOUICardMultiInputView.f3515b;
                cOUIEditText.setPadding(cOUIEditText.getPaddingLeft(), cOUICardMultiInputView.f3515b.getPaddingTop(), cOUICardMultiInputView.f3515b.getPaddingRight(), cOUICardMultiInputView.f3516e.getMeasuredHeight());
                break;
            default:
                COUICardMultiInputView cOUICardMultiInputView2 = this.f46b;
                if (cOUICardMultiInputView2.f3523r) {
                    COUICardMultiInputView.e(cOUICardMultiInputView2, cOUICardMultiInputView2.f3522p, a8.e.v(R$attr.couiColorHintNeutral, cOUICardMultiInputView2.getContext()));
                    cOUICardMultiInputView2.f3523r = false;
                }
                break;
        }
    }
}
