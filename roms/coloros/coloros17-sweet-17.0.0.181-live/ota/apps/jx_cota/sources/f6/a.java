package f6;

import android.view.View;
import com.google.android.material.internal.ViewUtils;
import i0.i1;
import i0.o0;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class a implements ViewUtils.OnApplyWindowInsetsListener {
    @Override // com.google.android.material.internal.ViewUtils.OnApplyWindowInsetsListener
    public final i1 onApplyWindowInsets(View view, i1 i1Var, ViewUtils.RelativePadding relativePadding) {
        relativePadding.bottom = i1Var.a() + relativePadding.bottom;
        WeakHashMap weakHashMap = o0.f6329a;
        boolean z10 = view.getLayoutDirection() == 1;
        int iB = i1Var.b();
        int iC = i1Var.c();
        relativePadding.start += z10 ? iC : iB;
        int i7 = relativePadding.end;
        if (!z10) {
            iB = iC;
        }
        relativePadding.end = i7 + iB;
        relativePadding.applyToView(view);
        return i1Var;
    }
}
