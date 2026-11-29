package androidx.core.view;

import android.view.View;
import com.oplus.systemui.plugins.r8.E2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    public static final E2 a(View view) {
        ViewKt$allViews$1 block = new ViewKt$allViews$1(view, null);
        Intrinsics.checkNotNullParameter(block, "block");
        return new E2(block);
    }
}
