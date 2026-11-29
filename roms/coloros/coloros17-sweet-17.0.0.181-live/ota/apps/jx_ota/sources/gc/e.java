package gc;

import android.text.TextUtils;
import com.oplus.thirdkit.listener.IQueryListener;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends IQueryListener.Stub {
    @Override // com.oplus.thirdkit.listener.IQueryListener
    public final void onDataReady(String str) {
        l.c("CompatibilitySearch", "onDataReady value = " + str);
        if (TextUtils.isEmpty(str)) {
            l.c("CompatibilitySearch", "No data returned");
        } else {
            ic.f.f9938f.u(str, "compability_search_result_incompatible_app");
        }
    }
}
