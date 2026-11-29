package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.content.DialogInterface;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.view.SurfaceControlViewHost;
import com.oplus.seedling.sdk.statistics.StatisticsTrackUtil;
import com.oplus.utrace.hlog.HLogFilesCollector;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.s0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class HandlerC0526s0 extends Handler {
    public final /* synthetic */ int a = 0;
    public Object b;

    public /* synthetic */ HandlerC0526s0() {
    }

    @Override // android.os.Handler
    public final void handleMessage(Message msg) {
        com.oplus.systemui.plugins.seedling.notification.surface.b bVar;
        CopyOnWriteArraySet copyOnWriteArraySet;
        Bundle bundle;
        CopyOnWriteArraySet<com.oplus.systemui.plugins.seedling.notification.surface.e> copyOnWriteArraySet2;
        String str;
        Bundle bundle2;
        ServiceConnection serviceConnection;
        switch (this.a) {
            case 0:
                int i = msg.what;
                if (i == -3 || i == -2 || i == -1) {
                    ((DialogInterface.OnClickListener) msg.obj).onClick((DialogInterface) ((WeakReference) this.b).get(), msg.what);
                    return;
                } else {
                    if (i != 1) {
                        return;
                    }
                    ((DialogInterface) msg.obj).dismiss();
                    return;
                }
            case 1:
                Intrinsics.checkNotNullParameter(msg, "msg");
                com.oplus.systemui.plugins.common.util.o.d("Notification", "IntentMessenger", "[MsgReceiver.handleMessage] msg.what=" + msg.what + ", data: " + msg.getData(), null, 8);
                WeakReference weakReference = (WeakReference) this.b;
                com.oplus.systemui.plugins.seedling.notification.surface.b bVar2 = (com.oplus.systemui.plugins.seedling.notification.surface.b) weakReference.get();
                if ((bVar2 != null ? bVar2.g : null) == null) {
                    com.oplus.systemui.plugins.common.util.o.d("Notification", "IntentMessenger", "[MsgReceiver.handleMessage] ignore, disconnected", null, 8);
                    return;
                }
                Bundle data = msg.getData();
                switch (msg.what) {
                    case 21:
                        Intrinsics.checkNotNull(data);
                        int i2 = data.getInt(StatisticsTrackUtil.KEY_STATE, 1);
                        Bundle bundle3 = data.getBundle("extra");
                        String string = (bundle3 == null || (bundle = bundle3.getBundle("livealert.immersive.card")) == null) ? null : bundle.getString("cardKey");
                        Bundle bundle4 = bundle3 != null ? bundle3.getBundle("livealert.immersive.observer") : null;
                        boolean z = bundle4 != null ? bundle4.getBoolean("lifecycle", true) : true;
                        boolean z2 = bundle4 != null ? bundle4.getBoolean("anim", false) : false;
                        StringBuilder sbL = com.heytap.log.a.l(i2, "[processBindHost] cardKey:", string, ", state:", ", extra=");
                        sbL.append(bundle3);
                        com.oplus.systemui.plugins.common.util.o.d("Notification", "IntentMessenger", sbL.toString(), null, 8);
                        SurfaceControlViewHost.SurfacePackage surfacePackage = (SurfaceControlViewHost.SurfacePackage) data.getParcelable("SurfacePackage", SurfaceControlViewHost.SurfacePackage.class);
                        if (surfacePackage == null || (bVar = (com.oplus.systemui.plugins.seedling.notification.surface.b) weakReference.get()) == null || (copyOnWriteArraySet = bVar.e) == null) {
                            return;
                        }
                        Iterator it = copyOnWriteArraySet.iterator();
                        while (it.hasNext()) {
                            com.oplus.systemui.plugins.seedling.notification.surface.e eVar = (com.oplus.systemui.plugins.seedling.notification.surface.e) it.next();
                            eVar.getClass();
                            Intrinsics.checkNotNullParameter(surfacePackage, "surfacePackage");
                            Iterator it2 = it;
                            com.oplus.systemui.plugins.common.util.o.d("Notification", "SurfaceViewProxy", "[onBindHost] state=" + i2 + ", cardKey=" + string + ", surfacePackage=" + surfacePackage, null, 8);
                            com.oplus.systemui.plugins.seedling.notification.surface.viewholder.i iVarB = eVar.b(string);
                            if (iVarB != null) {
                                iVarB.f = z;
                                iVarB.g = z2;
                                iVarB.m.setChildSurfacePackage(surfacePackage);
                                iVarB.r(false);
                                boolean z3 = iVarB.i;
                                StringBuilder sb = new StringBuilder("[onBindResult] key=");
                                com.heytap.log.a.y(sb, iVarB.b, ", state=", i2, ", surfacePackage=");
                                sb.append(surfacePackage);
                                sb.append(", expectedToShow=");
                                sb.append(z3);
                                com.oplus.systemui.plugins.common.util.o.d("Notification", "BaseSurfaceViewHolder", sb.toString(), null, 8);
                                if (iVarB.i) {
                                    if (i2 == 1) {
                                        iVarB.c(true);
                                        iVarB.f(true);
                                    } else {
                                        iVarB.d();
                                    }
                                }
                                it = it2;
                            }
                            it = it2;
                        }
                        return;
                    case 22:
                        Intrinsics.checkNotNull(data);
                        com.oplus.systemui.plugins.common.util.o.d("Notification", "IntentMessenger", "[processRequest] request:" + data.getInt("request") + ", extra:" + data.getBundle("extra"), null, 8);
                        return;
                    case 23:
                        Intrinsics.checkNotNull(data);
                        int i3 = data.getInt(StatisticsTrackUtil.KEY_STATE, 1);
                        Bundle bundle5 = data.getBundle("extra");
                        String string2 = (bundle5 == null || (bundle2 = bundle5.getBundle("livealert.immersive.card")) == null) ? null : bundle2.getString("cardKey");
                        Bundle bundle6 = bundle5 != null ? bundle5.getBundle("livealert.result") : null;
                        Integer numValueOf = bundle6 != null ? Integer.valueOf(bundle6.getInt(HLogFilesCollector.KEY_UPLOAD_FILE_RESULT_RESULT_CODE)) : null;
                        Integer numValueOf2 = bundle6 != null ? Integer.valueOf(bundle6.getInt("errCode")) : null;
                        String string3 = bundle6 != null ? bundle6.getString("errMsg") : null;
                        String str2 = "BaseSurfaceViewHolder";
                        StringBuilder sbL2 = com.heytap.log.a.l(i3, "[processClientStateChanged] cardKey:", string2, ", state:", ", extra:");
                        sbL2.append(bundle5);
                        sbL2.append(", resultBundle=");
                        sbL2.append(bundle6);
                        sbL2.append(", result=");
                        sbL2.append(numValueOf);
                        sbL2.append(", errCode=");
                        sbL2.append(numValueOf2);
                        sbL2.append(", errMsg=");
                        sbL2.append(string3);
                        com.oplus.systemui.plugins.common.util.o.d("Notification", "IntentMessenger", sbL2.toString(), null, 8);
                        com.oplus.systemui.plugins.seedling.notification.surface.b bVar3 = (com.oplus.systemui.plugins.seedling.notification.surface.b) weakReference.get();
                        if (bVar3 == null || (copyOnWriteArraySet2 = bVar3.e) == null) {
                            return;
                        }
                        for (com.oplus.systemui.plugins.seedling.notification.surface.e eVar2 : copyOnWriteArraySet2) {
                            eVar2.getClass();
                            com.oplus.systemui.plugins.common.util.o.d("Notification", "SurfaceViewProxy", "[onClientStateChanged] state=" + i3 + ", cardKey=" + string2, null, 8);
                            com.oplus.systemui.plugins.seedling.notification.surface.viewholder.i iVarB2 = eVar2.b(string2);
                            if (iVarB2 == null) {
                                str = str2;
                            } else {
                                boolean z4 = iVarB2.i;
                                StringBuilder sb2 = new StringBuilder("[onClientStateChanged] key=");
                                com.heytap.log.a.y(sb2, iVarB2.b, ", state=", i3, ", expectedToShow=");
                                sb2.append(z4);
                                str = str2;
                                com.oplus.systemui.plugins.common.util.o.d("Notification", str, sb2.toString(), null, 8);
                                if (iVarB2.i) {
                                    if (i3 == 1) {
                                        iVarB2.c(true);
                                        iVarB2.f(true);
                                    } else {
                                        iVarB2.d();
                                    }
                                }
                            }
                            str2 = str;
                        }
                        return;
                    default:
                        return;
                }
            default:
                super.handleMessage(msg);
                String string4 = msg.getData().getString("IdType");
                int i4 = msg.what;
                if (i4 == 1) {
                    if (((rr) this.b).a == null) {
                        Log.e("IDHelper", ((rr) this.b).b + " 1009");
                        return;
                    }
                    try {
                        String strC = ((rr) this.b).c(string4);
                        rr rrVar = (rr) this.b;
                        Context context = rrVar.h;
                        switch (rrVar.j) {
                            case 0:
                                kr.q().l(context, string4, strC);
                                break;
                            case 1:
                                qr.q().l(context, string4, strC);
                                break;
                            default:
                                qr.q().l(context, string4, strC);
                                break;
                        }
                        synchronized (((rr) this.b).d) {
                            try {
                                ((rr) this.b).d.notify();
                            } catch (Throwable th) {
                                throw th;
                            }
                            break;
                        }
                        return;
                    } catch (RemoteException unused) {
                        Log.e("IDHelper", "1005");
                        return;
                    }
                }
                if (i4 == 2) {
                    rr rrVar2 = (rr) this.b;
                    synchronized (rrVar2) {
                        try {
                            try {
                                if (rrVar2.a != null) {
                                    Context context2 = rrVar2.h;
                                    if (context2 != null && (serviceConnection = rrVar2.e) != null) {
                                        context2.unbindService(serviceConnection);
                                    }
                                    rrVar2.a = null;
                                }
                            } catch (Exception unused2) {
                                Log.e("IDHelper", "1010");
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                        break;
                    }
                    return;
                }
                if (i4 != 3) {
                    return;
                }
                if (((rr) this.b).a == null) {
                    Log.e("IDHelper", ((rr) this.b).b + " 1009");
                    return;
                }
                try {
                    ((rr) this.b).c(string4);
                    synchronized (((rr) this.b).d) {
                        try {
                            ((rr) this.b).d.notify();
                        } catch (Throwable th3) {
                            throw th3;
                        }
                        break;
                    }
                    return;
                } catch (RemoteException unused3) {
                    Log.e("IDHelper", "1005");
                    return;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC0526s0(rr rrVar, Looper looper) {
        super(looper);
        this.b = rrVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC0526s0(WeakReference myHost) {
        super(Looper.getMainLooper());
        Intrinsics.checkNotNullParameter(myHost, "myHost");
        this.b = myHost;
    }
}
