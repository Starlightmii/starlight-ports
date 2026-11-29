package a2;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import com.coui.appcompat.edittext.COUICardMultiInputView;
import com.support.appcompat.R$attr;

/* JADX INFO: loaded from: classes.dex */
public final class b implements TextWatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ COUICardMultiInputView f43b;

    public /* synthetic */ b(COUICardMultiInputView cOUICardMultiInputView, int i9) {
        this.f42a = i9;
        this.f43b = cOUICardMultiInputView;
    }

    private final void a(Editable editable) {
    }

    private final void b(int i9, int i10, int i11, CharSequence charSequence) {
    }

    private final void c(int i9, int i10, int i11, CharSequence charSequence) {
    }

    private final void d(int i9, int i10, int i11, CharSequence charSequence) {
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        switch (this.f42a) {
            case 0:
                break;
            default:
                int length = editable.length();
                COUICardMultiInputView cOUICardMultiInputView = this.f43b;
                if (length >= cOUICardMultiInputView.f3518g) {
                    cOUICardMultiInputView.f3516e.setText(cOUICardMultiInputView.f3518g + "/" + cOUICardMultiInputView.f3518g);
                    int i9 = cOUICardMultiInputView.f3518g;
                    if (length > i9) {
                        cOUICardMultiInputView.f3515b.setText(editable.subSequence(0, i9));
                    }
                    COUICardMultiInputView.e(cOUICardMultiInputView, cOUICardMultiInputView.f3522p, a8.e.v(R$attr.couiColorError, cOUICardMultiInputView.getContext()));
                    cOUICardMultiInputView.f3515b.removeCallbacks(cOUICardMultiInputView.f3525t);
                    cOUICardMultiInputView.f3515b.postDelayed(cOUICardMultiInputView.f3525t, 1000L);
                    cOUICardMultiInputView.f3523r = true;
                } else {
                    cOUICardMultiInputView.f3516e.setText(length + "/" + cOUICardMultiInputView.f3518g);
                    if (cOUICardMultiInputView.f3523r) {
                        COUICardMultiInputView.e(cOUICardMultiInputView, cOUICardMultiInputView.f3522p, a8.e.v(R$attr.couiColorHintNeutral, cOUICardMultiInputView.getContext()));
                        cOUICardMultiInputView.f3515b.removeCallbacks(cOUICardMultiInputView.f3525t);
                    }
                    cOUICardMultiInputView.f3523r = false;
                }
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i9, int i10, int i11) {
        int i12 = this.f42a;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i9, int i10, int i11) {
        switch (this.f42a) {
            case 0:
                boolean zIsEmpty = TextUtils.isEmpty(charSequence);
                COUICardMultiInputView cOUICardMultiInputView = this.f43b;
                if (!zIsEmpty) {
                    cOUICardMultiInputView.f3515b.setMaxLines(5);
                    cOUICardMultiInputView.f3515b.setEllipsize(null);
                } else {
                    cOUICardMultiInputView.f3515b.setMaxLines(3);
                    cOUICardMultiInputView.f3515b.setEllipsize(TextUtils.TruncateAt.END);
                }
                break;
        }
    }
}
