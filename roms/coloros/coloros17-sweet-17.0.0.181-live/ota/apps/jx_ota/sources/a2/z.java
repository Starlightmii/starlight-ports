package a2;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.coui.appcompat.edittext.COUIInputView;
import com.coui.appcompat.uiutil.AnimLevel;

/* JADX INFO: loaded from: classes.dex */
public final class z implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f137a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ COUIInputView f138b;

    public /* synthetic */ z(COUIInputView cOUIInputView, int i9) {
        this.f137a = i9;
        this.f138b = cOUIInputView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        COUIInputView cOUIInputView = this.f138b;
        switch (this.f137a) {
            case 0:
                cOUIInputView.f3583f.setPaddingRelative(0, cOUIInputView.getEdittextPaddingTop(), cOUIInputView.getEdittextPaddingEnd(), cOUIInputView.getEdittextPaddingBottom());
                TextView textView = cOUIInputView.f3591t;
                textView.setPaddingRelative(textView.getPaddingStart(), cOUIInputView.getTitlePaddingTop(), cOUIInputView.f3591t.getPaddingEnd(), cOUIInputView.f3591t.getPaddingBottom());
                int edittextPaddingTop = (cOUIInputView.getEdittextPaddingTop() - cOUIInputView.getEdittextPaddingBottom()) / 2;
                View view = cOUIInputView.f3580a;
                AnimLevel animLevel = b3.d.f2616a;
                if (view != null) {
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = edittextPaddingTop;
                        view.setLayoutParams(layoutParams);
                    }
                }
                break;
            default:
                cOUIInputView.B.setVisibility(0);
                break;
        }
    }
}
