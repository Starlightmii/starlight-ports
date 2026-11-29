package b8;

import androidx.appcompat.app.m;
import java.util.concurrent.CopyOnWriteArrayList;
import r8.e;
import r8.g0;
import r8.p;
import r8.q;
import z2.i;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2634a;

    public /* synthetic */ c(int i7) {
        this.f2634a = i7;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2634a) {
            case 0:
                g0.a("d", "set sHasSuccess false ,we can query ...");
                d.f2635a.set(false);
                break;
            default:
                q qVarB = q.b();
                CopyOnWriteArrayList<p> copyOnWriteArrayList = qVarB.f8607k;
                if (copyOnWriteArrayList != null && !copyOnWriteArrayList.isEmpty()) {
                    g0.a("CotaDialogHelper", "Refreshing theme for " + copyOnWriteArrayList.size() + " dialogs");
                    for (p pVar : copyOnWriteArrayList) {
                        if (pVar != null) {
                            m mVar = pVar.f8589a;
                            if (mVar.isShowing()) {
                                try {
                                    if (pVar.f8590b == null) {
                                        g0.b("CotaDialogHelper", "Context is null, skip refreshing dialog");
                                    } else {
                                        boolean z10 = mVar.getWindow().getAttributes().type == 2038;
                                        mVar.dismiss();
                                        qVarB.f8606i.post(new e(qVarB, pVar, z10, 4));
                                    }
                                } catch (Exception e10) {
                                    i.a(e10, new StringBuilder("Error refreshing dialog theme: "), "CotaDialogHelper");
                                }
                            }
                        }
                    }
                    break;
                }
                break;
        }
    }
}
