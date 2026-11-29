package q5;

import android.view.View;
import androidx.core.view.f0;
import androidx.core.view.n1;
import androidx.core.view.t0;
import com.google.android.material.internal.ViewUtils;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class a implements ViewUtils.OnApplyWindowInsetsListener {
    @Override // com.google.android.material.internal.ViewUtils.OnApplyWindowInsetsListener
    public final n1 onApplyWindowInsets(View view, n1 n1Var, ViewUtils.RelativePadding relativePadding) {
        relativePadding.bottom = n1Var.a() + relativePadding.bottom;
        WeakHashMap weakHashMap = t0.f1408a;
        boolean z10 = f0.d(view) == 1;
        int iB = n1Var.b();
        int iC = n1Var.c();
        relativePadding.start += z10 ? iC : iB;
        int i9 = relativePadding.end;
        if (!z10) {
            iB = iC;
        }
        relativePadding.end = i9 + iB;
        relativePadding.applyToView(view);
        return n1Var;
    }
}
