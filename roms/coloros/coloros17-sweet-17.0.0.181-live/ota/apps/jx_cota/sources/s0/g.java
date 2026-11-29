package s0;

import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public final class g extends z7.d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f f8763f;

    public g(TextView textView) {
        this.f8763f = new f(textView);
    }

    @Override // z7.d
    public final InputFilter[] j(InputFilter[] inputFilterArr) {
        return !(androidx.emoji2.text.i.f1383k != null) ? inputFilterArr : this.f8763f.j(inputFilterArr);
    }

    @Override // z7.d
    public final boolean k() {
        return this.f8763f.f8762h;
    }

    @Override // z7.d
    public final void t(boolean z10) {
        if (androidx.emoji2.text.i.f1383k != null) {
            this.f8763f.t(z10);
        }
    }

    @Override // z7.d
    public final void u(boolean z10) {
        boolean z11 = androidx.emoji2.text.i.f1383k != null;
        f fVar = this.f8763f;
        if (z11) {
            fVar.u(z10);
        } else {
            fVar.f8762h = z10;
        }
    }

    @Override // z7.d
    public final TransformationMethod x(TransformationMethod transformationMethod) {
        return !(androidx.emoji2.text.i.f1383k != null) ? transformationMethod : this.f8763f.x(transformationMethod);
    }
}
