package androidx.appcompat.widget;

import android.content.res.TypedArray;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.appcompat.R$styleable;

/* JADX INFO: loaded from: classes.dex */
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f749a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n1.d f750b;

    public h0(TextView textView) {
        this.f749a = textView;
        this.f750b = new n1.d(textView);
    }

    public final InputFilter[] a(InputFilter[] inputFilterArr) {
        return ((z7.d) this.f750b.f7224b).j(inputFilterArr);
    }

    public final void b(AttributeSet attributeSet, int i7) {
        TypedArray typedArrayObtainStyledAttributes = this.f749a.getContext().obtainStyledAttributes(attributeSet, R$styleable.AppCompatTextView, i7, 0);
        try {
            int i10 = R$styleable.AppCompatTextView_emojiCompatEnabled;
            boolean z10 = typedArrayObtainStyledAttributes.hasValue(i10) ? typedArrayObtainStyledAttributes.getBoolean(i10, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            d(z10);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final void c(boolean z10) {
        ((z7.d) this.f750b.f7224b).t(z10);
    }

    public final void d(boolean z10) {
        ((z7.d) this.f750b.f7224b).u(z10);
    }
}
