package androidx.appcompat.widget;

import android.content.res.TypedArray;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.appcompat.R$styleable;

/* JADX INFO: loaded from: classes.dex */
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f752a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final nd.b f753b;

    public f0(TextView textView) {
        this.f752a = textView;
        nd.b bVar = new nd.b();
        bVar.f11912a = new f0.g(textView);
        this.f753b = bVar;
    }

    public final InputFilter[] a(InputFilter[] inputFilterArr) {
        return ((u4.d) this.f753b.f11912a).z(inputFilterArr);
    }

    public final void b(AttributeSet attributeSet, int i9) {
        TypedArray typedArrayObtainStyledAttributes = this.f752a.getContext().obtainStyledAttributes(attributeSet, R$styleable.AppCompatTextView, i9, 0);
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
        ((u4.d) this.f753b.f11912a).b0(z10);
    }

    public final void d(boolean z10) {
        ((u4.d) this.f753b.f11912a).c0(z10);
    }
}
