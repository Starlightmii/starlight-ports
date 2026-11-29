package defpackage;

import android.content.Context;
import androidx.appcompat.widget.ListPopupWindow;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class ma extends ListPopupWindow {
    public g0 z;

    @Override // androidx.appcompat.widget.ListPopupWindow
    public final j6 a(Context context, boolean z) {
        la laVar = new la(context, z);
        if (1 == context.getResources().getConfiguration().getLayoutDirection()) {
            laVar.n = 21;
            laVar.o = 22;
        } else {
            laVar.n = 22;
            laVar.o = 21;
        }
        VarHandle.storeStoreFence();
        laVar.p = this;
        return laVar;
    }
}
