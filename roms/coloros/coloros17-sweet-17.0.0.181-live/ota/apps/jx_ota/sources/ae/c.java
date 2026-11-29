package ae;

import android.os.Bundle;
import android.os.RemoteException;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.webkit.WebView;
import com.coui.appcompat.poplist.i;
import com.google.android.setupcompat.ISetupCompatService;
import com.oplus.otaui.activity.EntryActivity;
import com.oplus.otaui.activity.fragment.FragmentBusy;
import com.oplus.sau.common.R$string;
import com.oplusos.sau.aidl.AppUpdateInfo;
import hd.q;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import kd.j;
import kotlin.reflect.w;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f241a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f242b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ c(Object obj, int i9, Object obj2, int i10) {
        this.f241a = i10;
        this.c = obj;
        this.f242b = i9;
        this.d = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c9  */
    @Override // java.lang.Runnable
    public final void run() {
        be.g gVar;
        String str;
        be.g gVar2;
        String str2;
        be.g gVar3;
        Window window;
        WebView webView;
        j jVar;
        int i9 = 4;
        Object obj = this.d;
        Object obj2 = this.c;
        int i10 = this.f242b;
        switch (this.f241a) {
            case 0:
                ce.a aVar = (ce.a) obj2;
                boolean zE = aVar.e();
                String str3 = aVar.f2941h;
                g gVar4 = aVar.c;
                q qVar = null;
                if (zE) {
                    AppUpdateInfo appUpdateInfo = (AppUpdateInfo) gVar4.f251f.get(str3);
                    if (appUpdateInfo != null) {
                        str = appUpdateInfo.f8363r;
                    } else {
                        str = null;
                    }
                } else if (!aVar.d() || (gVar = aVar.d.f2668b) == null) {
                    str = null;
                } else {
                    str = gVar.d;
                }
                if (aVar.e()) {
                    AppUpdateInfo appUpdateInfo2 = (AppUpdateInfo) gVar4.f251f.get(str3);
                    if (appUpdateInfo2 != null) {
                        str2 = appUpdateInfo2.f8364s;
                    } else {
                        str2 = null;
                    }
                } else if (!aVar.d() || (gVar2 = aVar.d.f2668b) == null) {
                    str2 = null;
                } else {
                    str2 = gVar2.f2674e;
                }
                long j2 = -1;
                if (aVar.e()) {
                    AppUpdateInfo appUpdateInfo3 = (AppUpdateInfo) gVar4.f251f.get(str3);
                    if (appUpdateInfo3 != null) {
                        j2 = appUpdateInfo3.f8360i;
                    }
                } else if (aVar.d() && (gVar3 = aVar.d.f2668b) != null) {
                    j2 = gVar3.f2675f;
                }
                String[] strArr = {"B", "KB", "MB", "GB"};
                double d = j2;
                int i11 = 0;
                while (d >= 1024.0d) {
                    d /= 1024.0d;
                    i11++;
                }
                String str4 = (Math.round(d * 10.0d) / 10.0f) + strArr[i11];
                EntryActivity entryActivity = aVar.f2937b;
                q qVarB = aVar.b(entryActivity);
                a8.e.d("SauSelfUpdateAgent", "sauAlertDialog =" + qVarB);
                if (i10 == 0) {
                    AppUpdateInfo appUpdateInfo4 = (AppUpdateInfo) gVar4.f251f.get(str3);
                    if (appUpdateInfo4 != null && (4 & appUpdateInfo4.f8357f) != 0) {
                        qVarB.z(1);
                    }
                    if (aVar.a()) {
                        qVarB.w(8);
                    } else {
                        qVarB.w(9);
                    }
                } else {
                    qVarB.z(2);
                    if (aVar.a()) {
                        qVarB.w(6);
                    } else {
                        qVarB.w(7);
                    }
                }
                qVarB.f9686e = ((EntryActivity) qVarB.f9688g).getString(R$string.sau_dialog_vername) + str;
                qVarB.d = ((EntryActivity) qVarB.f9688g).getString(R$string.sau_dialog_size) + str4;
                qVarB.A(str2);
                String str5 = aVar.f2940g;
                if (str5 != null) {
                    a8.e.d("SauSelfUpdateAgent", "setTitle");
                    ((androidx.appcompat.app.j) qVarB.f9685b).setTitle(str5);
                }
                w1.f fVar = (w1.f) obj;
                qVarB.f9689h = new a(aVar, i10, fVar, qVarB);
                b bVar = new b(aVar, i10, fVar);
                androidx.appcompat.app.j jVar2 = (androidx.appcompat.app.j) qVarB.f9685b;
                if (jVar2 != null) {
                    jVar2.setOnCancelListener(bVar);
                }
                if (entryActivity != null) {
                    qVar = qVarB;
                } else {
                    androidx.appcompat.app.j jVar3 = (androidx.appcompat.app.j) qVarB.f9685b;
                    if (jVar3 != null && (window = jVar3.getWindow()) != null) {
                        int i12 = aVar.f2942i;
                        if (i12 != Integer.MIN_VALUE) {
                            StringBuilder sbA = w.a("this app set a custom windoe-type : ");
                            sbA.append(i12);
                            a8.e.d("SauSelfUpdateAgent", sbA.toString());
                            window.setType(i12);
                        } else {
                            window.setType(2038);
                        }
                        qVar = qVarB;
                    }
                }
                if (qVar != null) {
                    qVar.B();
                }
                break;
            case 1:
                ((i) obj2).f4012b.x((View) obj, i10);
                break;
            case 2:
                Bundle bundle = (Bundle) obj;
                com.google.android.setupcompat.internal.c cVar = (com.google.android.setupcompat.internal.c) obj2;
                cVar.getClass();
                try {
                    ISetupCompatService iSetupCompatServiceA = com.google.android.setupcompat.internal.g.a(cVar.f5937a, cVar.d, TimeUnit.MILLISECONDS);
                    if (iSetupCompatServiceA != null) {
                        iSetupCompatServiceA.logMetric(i10, bundle, Bundle.EMPTY);
                    } else {
                        Log.w("SucServiceInvoker", "logMetric failed since service reference is null. Are the permissions valid?");
                    }
                } catch (RemoteException | InterruptedException | TimeoutException e3) {
                    Log.e("SucServiceInvoker", "Exception occurred while trying to log metric = [" + bundle + "]", e3);
                    return;
                }
                break;
            case 3:
                ((com.oplus.drs.core.rt.b) obj2).b(i10 + 1, (List) obj);
                break;
            default:
                int i13 = FragmentBusy.N;
                int i14 = i10 - 1;
                FragmentBusy fragmentBusy = (FragmentBusy) obj2;
                View view = fragmentBusy.f8266g;
                if (view != null && (webView = fragmentBusy.f8268i) != null && (jVar = (j) obj) != null) {
                    if (i14 > 0) {
                        webView.postOnAnimation(new c(fragmentBusy, i14, jVar, i9));
                    } else {
                        view.post(jVar);
                    }
                    break;
                }
                break;
        }
    }

    public /* synthetic */ c(Object obj, Object obj2, int i9, int i10) {
        this.f241a = i10;
        this.c = obj;
        this.d = obj2;
        this.f242b = i9;
    }
}
