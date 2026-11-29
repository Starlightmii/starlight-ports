package s0;

import android.graphics.Rect;
import android.text.method.TransformationMethod;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class i implements TransformationMethod {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TransformationMethod f8767a;

    public i(TransformationMethod transformationMethod) {
        this.f8767a = transformationMethod;
    }

    @Override // android.text.method.TransformationMethod
    public final CharSequence getTransformation(CharSequence charSequence, View view) {
        if (view.isInEditMode()) {
            return charSequence;
        }
        TransformationMethod transformationMethod = this.f8767a;
        if (transformationMethod != null) {
            charSequence = transformationMethod.getTransformation(charSequence, view);
        }
        if (charSequence == null || androidx.emoji2.text.i.a().b() != 1) {
            return charSequence;
        }
        androidx.emoji2.text.i iVarA = androidx.emoji2.text.i.a();
        iVarA.getClass();
        return iVarA.e(charSequence, 0, charSequence.length());
    }

    @Override // android.text.method.TransformationMethod
    public final void onFocusChanged(View view, CharSequence charSequence, boolean z10, int i7, Rect rect) {
        TransformationMethod transformationMethod = this.f8767a;
        if (transformationMethod != null) {
            transformationMethod.onFocusChanged(view, charSequence, z10, i7, rect);
        }
    }
}
