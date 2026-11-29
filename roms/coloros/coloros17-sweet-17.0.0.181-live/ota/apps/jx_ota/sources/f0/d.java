package f0;

import android.text.InputFilter;
import android.text.Spanned;
import android.widget.TextView;
import androidx.emoji2.text.j;

/* JADX INFO: loaded from: classes.dex */
public final class d implements InputFilter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f8776a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c f8777b;

    public d(TextView textView) {
        this.f8776a = textView;
    }

    @Override // android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i9, int i10, Spanned spanned, int i11, int i12) {
        TextView textView = this.f8776a;
        if (textView.isInEditMode()) {
            return charSequence;
        }
        int iB = j.a().b();
        if (iB != 0) {
            if (iB == 1) {
                if ((i12 == 0 && i11 == 0 && spanned.length() == 0 && charSequence == textView.getText()) || charSequence == null) {
                    return charSequence;
                }
                if (i9 != 0 || i10 != charSequence.length()) {
                    charSequence = charSequence.subSequence(i9, i10);
                }
                return j.a().e(charSequence, 0, charSequence.length());
            }
            if (iB != 3) {
                return charSequence;
            }
        }
        j jVarA = j.a();
        if (this.f8777b == null) {
            this.f8777b = new c(textView, this);
        }
        jVarA.f(this.f8777b);
        return charSequence;
    }
}
