package f0;

import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.widget.TextView;
import androidx.emoji2.text.j;

/* JADX INFO: loaded from: classes.dex */
public final class g extends u4.d {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final f f8783i;

    public g(TextView textView) {
        this.f8783i = new f(textView);
    }

    @Override // u4.d
    public final boolean P() {
        return this.f8783i.f8782k;
    }

    @Override // u4.d
    public final void b0(boolean z10) {
        if (j.f1558j != null) {
            this.f8783i.b0(z10);
        }
    }

    @Override // u4.d
    public final void c0(boolean z10) {
        boolean z11 = j.f1558j != null;
        f fVar = this.f8783i;
        if (z11) {
            fVar.c0(z10);
        } else {
            fVar.f8782k = z10;
        }
    }

    @Override // u4.d
    public final TransformationMethod d0(TransformationMethod transformationMethod) {
        return !(j.f1558j != null) ? transformationMethod : this.f8783i.d0(transformationMethod);
    }

    @Override // u4.d
    public final InputFilter[] z(InputFilter[] inputFilterArr) {
        return !(j.f1558j != null) ? inputFilterArr : this.f8783i.z(inputFilterArr);
    }
}
