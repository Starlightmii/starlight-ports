package x8;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.oplus.epona.Call$Callback;
import com.oplus.epona.Request;
import com.oplus.epona.Response;
import com.oplus.epona.d;
import com.oplus.epona.provider.ProviderInfo;
import java.util.concurrent.ConcurrentHashMap;
import y8.e;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10697a;

    public /* synthetic */ a(int i7) {
        this.f10697a = i7;
    }

    public final void a(e eVar) {
        d dVar;
        ApplicationInfo applicationInfo;
        String[] strArrSplit;
        int length;
        int i7;
        String string;
        String string2;
        d dVar2 = null;
        switch (this.f10697a) {
            case 0:
                Request request = eVar.f10816c;
                String componentName = request.getComponentName();
                request.getActionName();
                if (((ConcurrentHashMap) com.oplus.epona.a.a().f5320g.f8473b).get(componentName) != null) {
                    throw new ClassCastException();
                }
                eVar.a();
                return;
            case 1:
                Request request2 = eVar.f10816c;
                final String componentName2 = request2.getComponentName();
                final String callerPackageName = request2.getCallerPackageName();
                ProviderInfo providerInfo = (ProviderInfo) ((ConcurrentHashMap) com.oplus.epona.a.a().f5320g.f8474c).get(componentName2);
                if (providerInfo == null) {
                    eVar.a();
                    return;
                }
                final Call$Callback call$Callback = eVar.d;
                try {
                    final String actionName = request2.getActionName();
                    if (eVar.f10817e) {
                        providerInfo.getMethod(actionName).invoke(null, request2, new Call$Callback() { // from class: x8.b
                            @Override // com.oplus.epona.Call$Callback
                            public final void onReceive(Response response) {
                                r9.a.a("Epona->CallProviderInterceptor", "Caller(%s) call component(%s) action(%s) response:(%s)", callerPackageName, componentName2, actionName, response);
                                call$Callback.onReceive(response);
                            }
                        });
                    } else {
                        Response response = (Response) providerInfo.getMethod(actionName).invoke(null, request2);
                        r9.a.a("Epona->CallProviderInterceptor", "Caller(%s) call component(%s) action(%s) response:(%s)", callerPackageName, componentName2, actionName, response);
                        call$Callback.onReceive(response);
                    }
                    return;
                } catch (Exception e10) {
                    r9.a.b("Epona->CallProviderInterceptor", "fail to run static provider with componentName = %s and exception is %s", componentName2, e10.toString());
                    call$Callback.onReceive(Response.a());
                    return;
                }
            case 2:
                r7.b bVar = com.oplus.epona.a.a().f5317c;
                Request request3 = eVar.f10816c;
                IBinder iBinderD = bVar.d(request3.getComponentName());
                a9.b bVar2 = a9.b.f187a;
                if (iBinderD != null) {
                    IInterface iInterfaceQueryLocalInterface = iBinderD.queryLocalInterface("com.oplus.epona.IRemoteTransfer");
                    if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof d)) {
                        com.oplus.epona.c cVar = new com.oplus.epona.c();
                        cVar.f5323a = iBinderD;
                        dVar2 = cVar;
                    } else {
                        dVar = (d) iInterfaceQueryLocalInterface;
                    }
                }
                if (dVar2 == null) {
                    dVar2 = dVar;
                    eVar.a();
                    return;
                }
                dVar2 = dVar;
                Call$Callback call$Callback2 = eVar.d;
                try {
                    if (eVar.f10817e) {
                        dVar2.a(request3, new c(call$Callback2));
                    } else {
                        call$Callback2.onReceive(dVar2.b(request3));
                    }
                    return;
                } catch (RemoteException e11) {
                    r9.a.b("Epona->IPCInterceptor", "fail to call %s#%s and exception is %s", request3.getComponentName(), request3.getActionName(), e11.toString());
                    call$Callback2.onReceive(Response.a());
                    return;
                }
            default:
                String componentName3 = eVar.f10816c.getComponentName();
                if (com.oplus.epona.a.a().f5317c.d(componentName3) != null) {
                    eVar.a();
                    return;
                }
                Context context = com.oplus.epona.a.a().j;
                boolean z10 = false;
                if (context != null) {
                    try {
                        strArrSplit = new String[0];
                        Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
                        if (bundle != null && (string2 = bundle.getString("epona_packages")) != null) {
                            strArrSplit = string2.split("\\|");
                        }
                        while (true) {
                            if (i7 < length) {
                                android.content.pm.ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider(a0.c.n(strArrSplit[i7], ".oplus.epona"), 128);
                                if (providerInfoResolveContentProvider != null) {
                                    applicationInfo = providerInfoResolveContentProvider.applicationInfo;
                                    String[] strArrSplit2 = new String[0];
                                    Bundle bundle2 = applicationInfo.metaData;
                                    if (bundle2 != null && (string = bundle2.getString("epona_components")) != null) {
                                        strArrSplit2 = string.split("\\|");
                                    }
                                    int length2 = strArrSplit2.length;
                                    int i10 = 0;
                                    while (true) {
                                        if (i10 >= length2) {
                                            applicationInfo = null;
                                        } else if (!strArrSplit2[i10].trim().equals(componentName3)) {
                                            i10++;
                                        }
                                    }
                                    if (applicationInfo != null) {
                                    }
                                }
                                i7++;
                            } else {
                                applicationInfo = null;
                            }
                        }
                    } catch (PackageManager.NameNotFoundException unused) {
                        r9.a.b("Epona->AppFinder", "not find application info", new Object[0]);
                        strArrSplit = new String[0];
                    }
                    length = strArrSplit.length;
                    i7 = 0;
                } else {
                    applicationInfo = null;
                }
                Call$Callback call$Callback3 = eVar.d;
                if (applicationInfo == null) {
                    r9.a.a("Epona->LaunchComponentInterceptor", "find component:%s failed", componentName3);
                    call$Callback3.onReceive(Response.a());
                    return;
                }
                Uri uri = Uri.parse("content://" + applicationInfo.packageName + ".oplus.epona");
                Context context2 = com.oplus.epona.a.a().j;
                if (context2 != null) {
                    try {
                        Bundle bundleCall = context2.getContentResolver().call(uri, "launchComponent", (String) null, (Bundle) null);
                        boolean z11 = bundleCall.getBoolean("KEY_LAUNCH_SUCCESS");
                        IBinder binder = bundleCall.getBinder("KEY_REMOTE_TRANSFER");
                        if (z11 && binder != null) {
                            y8.c.b().m(componentName3, binder);
                        }
                        z10 = z11;
                        break;
                    } catch (Exception unused2) {
                    }
                }
                if (z10) {
                    eVar.a();
                    return;
                } else {
                    r9.a.a("Epona->LaunchComponentInterceptor", "launch component:%s failed", componentName3);
                    call$Callback3.onReceive(Response.a());
                    return;
                }
        }
    }
}
