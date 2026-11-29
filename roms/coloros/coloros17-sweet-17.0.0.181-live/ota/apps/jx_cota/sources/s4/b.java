package s4;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import com.coui.appcompat.edittext.COUICardMultiInputView;
import com.support.appcompat.R$attr;

/* JADX INFO: loaded from: classes.dex */
public final class b implements TextWatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8884a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ COUICardMultiInputView f8885b;

    public /* synthetic */ b(COUICardMultiInputView cOUICardMultiInputView, int i7) {
        this.f8884a = i7;
        this.f8885b = cOUICardMultiInputView;
    }

    private final void a(Editable editable) {
    }

    private final void b(int i7, int i10, int i11, CharSequence charSequence) {
    }

    private final void c(int i7, int i10, int i11, CharSequence charSequence) {
    }

    private final void d(int i7, int i10, int i11, CharSequence charSequence) {
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        switch (this.f8884a) {
            case 0:
                break;
            default:
                int length = editable.length();
                COUICardMultiInputView cOUICardMultiInputView = this.f8885b;
                if (length >= cOUICardMultiInputView.f3212g) {
                    cOUICardMultiInputView.f3210e.setText(cOUICardMultiInputView.f3212g + "/" + cOUICardMultiInputView.f3212g);
                    int i7 = cOUICardMultiInputView.f3212g;
                    if (length > i7) {
                        cOUICardMultiInputView.f3208b.setText(editable.subSequence(0, i7));
                    }
                    COUICardMultiInputView.f(cOUICardMultiInputView, cOUICardMultiInputView.f3215k, x1.j.d(cOUICardMultiInputView.getContext(), R$attr.couiColorError));
                    cOUICardMultiInputView.f3208b.removeCallbacks(cOUICardMultiInputView.f3218n);
                    cOUICardMultiInputView.f3208b.postDelayed(cOUICardMultiInputView.f3218n, 1000L);
                    cOUICardMultiInputView.f3216l = true;
                } else {
                    cOUICardMultiInputView.f3210e.setText(length + "/" + cOUICardMultiInputView.f3212g);
                    if (cOUICardMultiInputView.f3216l) {
                        COUICardMultiInputView.f(cOUICardMultiInputView, cOUICardMultiInputView.f3215k, x1.j.d(cOUICardMultiInputView.getContext(), R$attr.couiColorHintNeutral));
                        cOUICardMultiInputView.f3208b.removeCallbacks(cOUICardMultiInputView.f3218n);
                    }
                    cOUICardMultiInputView.f3216l = false;
                }
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i7, int i10, int i11) {
        int i12 = this.f8884a;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i7, int i10, int i11) {
        switch (this.f8884a) {
            case 0:
                boolean zIsEmpty = TextUtils.isEmpty(charSequence);
                COUICardMultiInputView cOUICardMultiInputView = this.f8885b;
                if (!zIsEmpty) {
                    cOUICardMultiInputView.f3208b.setMaxLines(5);
                    cOUICardMultiInputView.f3208b.setEllipsize(null);
                } else {
                    cOUICardMultiInputView.f3208b.setMaxLines(3);
                    cOUICardMultiInputView.f3208b.setEllipsize(TextUtils.TruncateAt.END);
                }
                break;
        }
    }
}
