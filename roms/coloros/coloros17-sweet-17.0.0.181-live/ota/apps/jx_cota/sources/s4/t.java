package s4;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.coui.appcompat.edittext.COUIInputView;

/* JADX INFO: loaded from: classes.dex */
public final class t implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8962a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ COUIInputView f8963b;

    public /* synthetic */ t(COUIInputView cOUIInputView, int i7) {
        this.f8962a = i7;
        this.f8963b = cOUIInputView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8962a) {
            case 0:
                COUIInputView cOUIInputView = this.f8963b;
                cOUIInputView.f3283f.setPaddingRelative(0, cOUIInputView.getEdittextPaddingTop(), cOUIInputView.getEdittextPaddingEnd(), cOUIInputView.getEdittextPaddingBottom());
                TextView textView = cOUIInputView.f3290n;
                textView.setPaddingRelative(textView.getPaddingStart(), cOUIInputView.getTitlePaddingTop(), cOUIInputView.f3290n.getPaddingEnd(), cOUIInputView.f3290n.getPaddingBottom());
                int edittextPaddingTop = (cOUIInputView.getEdittextPaddingTop() - cOUIInputView.getEdittextPaddingBottom()) / 2;
                View view = cOUIInputView.f3279a;
                if (view != null) {
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = edittextPaddingTop;
                        view.setLayoutParams(layoutParams);
                    }
                }
                break;
            default:
                this.f8963b.f3298v.setVisibility(0);
                break;
        }
    }
}
