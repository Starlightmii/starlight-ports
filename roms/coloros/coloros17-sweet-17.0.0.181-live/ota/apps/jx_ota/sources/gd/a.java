package gd;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import com.google.android.datatransport.runtime.synchronization.SynchronizationException;
import com.google.android.managementapi.oemsystemupdate.model.SystemUpdate;
import com.oplus.ota.amapi.OtaAmapiOemClientHooks;
import java.util.Objects;
import u3.g;
import v3.c;
import v3.h;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9223a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f9224b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f9225e;

    public /* synthetic */ a(Boolean bool, Context context, String str, int i9) {
        this.c = bool;
        this.d = context;
        this.f9225e = str;
        this.f9224b = i9;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f9223a) {
            case 0:
                boolean zBooleanValue = ((Boolean) this.c).booleanValue();
                Context context = (Context) this.d;
                if (zBooleanValue) {
                    OtaAmapiOemClientHooks.reportSystemUpdateAppliedSyncOnWorkerThread(context);
                    return;
                }
                String str = (String) this.f9225e;
                if (TextUtils.isEmpty(str)) {
                    str = "OTA install failed";
                }
                OtaAmapiOemClientHooks.reportSystemUpdateApplyPreventedSyncOnWorkerThread(context, SystemUpdate.SystemUpdateState.PreventionReason.PreventionReasonType.OEM_PREVENTION, this.f9224b, str);
                return;
            default:
                q3.b bVar = (q3.b) this.d;
                int i9 = this.f9224b;
                Runnable runnable = (Runnable) this.f9225e;
                g gVar = (g) this.c;
                w3.b bVar2 = gVar.f13249f;
                try {
                    try {
                        c cVar = gVar.c;
                        Objects.requireNonNull(cVar);
                        ((h) bVar2).d(new androidx.window.area.c(cVar, 17));
                        NetworkInfo activeNetworkInfo = ((ConnectivityManager) gVar.f13246a.getSystemService("connectivity")).getActiveNetworkInfo();
                        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                            ((h) bVar2).d(new ae.a(i9, gVar, bVar));
                        } else {
                            gVar.a(bVar, i9);
                        }
                        break;
                    } catch (SynchronizationException unused) {
                        gVar.d.a(bVar, i9 + 1, false);
                    }
                    return;
                } finally {
                    runnable.run();
                }
        }
    }

    public /* synthetic */ a(g gVar, q3.b bVar, int i9, Runnable runnable) {
        this.c = gVar;
        this.d = bVar;
        this.f9224b = i9;
        this.f9225e = runnable;
    }
}
