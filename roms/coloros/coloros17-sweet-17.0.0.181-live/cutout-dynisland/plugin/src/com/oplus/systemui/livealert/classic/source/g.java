package com.oplus.systemui.livealert.classic.source;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import com.oplus.systemui.plugins.common.util.n;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.livealert.lib.ViewSize;
import com.oplus.systemui.plugins.livealert.lib.l;
import com.oplus.systemui.plugins.livealert.lib.m;
import com.oplus.systemui.plugins.shared.api.LiveAlertStyle;
import com.oplus.systemui.plugins.shared.template.wrapper.impl.u;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class g implements com.oplus.systemui.plugins.livealert.lib.b {
    public final /* synthetic */ int b;
    public final /* synthetic */ m c;
    public final /* synthetic */ Bundle d;

    public /* synthetic */ g(m mVar, Bundle bundle, int i) {
        this.b = i;
        this.c = mVar;
        this.d = bundle;
    }

    private final void a() {
    }

    private final void d() {
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.b
    public final void b(com.oplus.systemui.livealert.seedling.source.g callback) {
        com.oplus.systemui.plugins.shared.api.d dVar;
        com.oplus.systemui.plugins.shared.api.d dVar2;
        com.oplus.systemui.plugins.shared.api.d dVar3;
        int i = 8;
        switch (this.b) {
            case 0:
                Intrinsics.checkNotNullParameter(callback, "callback");
                l lVar = com.oplus.systemui.livealert.classic.common.c.b.i().a;
                if (lVar != null) {
                    m mVar = this.c;
                    Bundle bundle = this.d;
                    Context context = lVar.b;
                    com.oplus.systemui.livealert.classic.origin.e eVar = (com.oplus.systemui.livealert.classic.origin.e) mVar;
                    eVar.getClass();
                    com.oplus.systemui.plugins.shared.api.d dVar4 = eVar.b;
                    dVar = dVar4 != null ? dVar4 : null;
                    if (dVar == null) {
                        o.B("Template", "DefaultViewBuilder", "no data: " + eVar.n, 8);
                        callback.invoke(Boolean.FALSE);
                        return;
                    }
                    ArrayList arrayList = (ArrayList) new com.oplus.systemui.livealert.classic.origin.b(eVar).b();
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        ViewSize viewSize = (ViewSize) obj;
                        Bundle bundle2 = new Bundle(bundle);
                        bundle2.putBoolean("drawRadius", bundle.getBoolean("drawRadius") && viewSize == ViewSize.e);
                        bundle2.putString("cardStyle", new com.oplus.systemui.livealert.classic.origin.b(eVar).a(viewSize));
                        Context hostContext = lVar.a;
                        Object obj2 = com.oplus.systemui.livealert.classic.common.b.c;
                        Handler workHandler = com.heytap.log.strategy.f.w().a();
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(hostContext, "hostContext");
                        Intrinsics.checkNotNullParameter(workHandler, "workHandler");
                        u uVarT = new com.heytap.log.appender.a(context, hostContext, workHandler, i).t(LiveAlertStyle.valueOf(new com.oplus.systemui.livealert.classic.origin.b(eVar).a(viewSize)), dVar, bundle2);
                        if (uVarT != null) {
                            com.oplus.systemui.livealert.classic.origin.o viewWrapper = new com.oplus.systemui.livealert.classic.origin.o(eVar, uVarT, viewSize);
                            synchronized (eVar) {
                                try {
                                    Intrinsics.checkNotNullParameter(viewWrapper, "viewWrapper");
                                    if (eVar.h) {
                                        n.a(new com.oplus.systemui.livealert.classic.origin.h(false, (Object) viewWrapper, 0));
                                    } else {
                                        if (eVar.j.isEmpty()) {
                                            com.oplus.systemui.livealert.classic.origin.e eVar2 = eVar.l.b;
                                            if (com.oplus.systemui.livealert.classic.origin.e.w(eVar2).length() != 0) {
                                                com.heytap.log.strategy.f.w().a().post(new com.oplus.systemui.livealert.classic.origin.c(eVar2, 3));
                                            }
                                        }
                                        eVar.j.add(viewWrapper);
                                        if (eVar.q && !viewWrapper.h && (dVar2 = viewWrapper.b.b) != null) {
                                            viewWrapper.c.o(dVar2);
                                        }
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                        i = 8;
                    }
                }
                callback.invoke(Boolean.TRUE);
                return;
            default:
                Intrinsics.checkNotNullParameter(callback, "callback");
                l lVar2 = com.oplus.systemui.livealert.notification.common.b.b.k().a;
                if (lVar2 != null) {
                    m mVar2 = this.c;
                    Bundle bundle3 = this.d;
                    Context context2 = lVar2.b;
                    com.oplus.systemui.livealert.notification.origin.d dVar5 = (com.oplus.systemui.livealert.notification.origin.d) mVar2;
                    dVar5.getClass();
                    com.oplus.systemui.plugins.shared.api.d dVar6 = dVar5.b;
                    dVar = dVar6 != null ? dVar6 : null;
                    if (dVar == null) {
                        o.B("Template", "NotificationViewBuilder", "no data: " + dVar5.n, 8);
                        callback.invoke(Boolean.FALSE);
                        return;
                    }
                    ArrayList arrayList2 = (ArrayList) new com.oplus.systemui.livealert.notification.origin.b(dVar5).b();
                    int size2 = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size2) {
                        Object obj3 = arrayList2.get(i3);
                        i3++;
                        ViewSize viewSize2 = (ViewSize) obj3;
                        Bundle bundle4 = new Bundle(bundle3);
                        bundle4.putBoolean("drawRadius", bundle3.getBoolean("drawRadius") && viewSize2 == ViewSize.e);
                        bundle4.putString("cardStyle", new com.oplus.systemui.livealert.notification.origin.b(dVar5).a(viewSize2));
                        Context hostContext2 = lVar2.a;
                        Object obj4 = com.oplus.systemui.livealert.notification.common.a.c;
                        Handler workHandler2 = com.heytap.log.core.bean.b.n().a();
                        Intrinsics.checkNotNullParameter(context2, "context");
                        Intrinsics.checkNotNullParameter(hostContext2, "hostContext");
                        Intrinsics.checkNotNullParameter(workHandler2, "workHandler");
                        u uVarT2 = new com.heytap.log.appender.a(context2, hostContext2, workHandler2, i).t(LiveAlertStyle.valueOf(new com.oplus.systemui.livealert.notification.origin.b(dVar5).a(viewSize2)), dVar, bundle4);
                        if (uVarT2 != null) {
                            com.oplus.systemui.livealert.notification.origin.e viewWrapper2 = new com.oplus.systemui.livealert.notification.origin.e(dVar5, uVarT2, viewSize2);
                            synchronized (dVar5) {
                                try {
                                    Intrinsics.checkNotNullParameter(viewWrapper2, "viewWrapper");
                                    if (dVar5.h) {
                                        n.a(new com.oplus.systemui.livealert.classic.origin.h(false, (Object) viewWrapper2, 1));
                                    } else {
                                        if (dVar5.j.isEmpty()) {
                                            com.oplus.systemui.livealert.notification.origin.d dVar7 = dVar5.l.b;
                                            if (com.oplus.systemui.livealert.notification.origin.d.w(dVar7).length() != 0) {
                                                com.heytap.log.core.bean.b.n().a().post(new com.oplus.systemui.livealert.notification.origin.c(dVar7, 3));
                                            }
                                        }
                                        dVar5.j.add(viewWrapper2);
                                        if (dVar5.p && (dVar3 = viewWrapper2.b.b) != null) {
                                            viewWrapper2.c.o(dVar3);
                                        }
                                    }
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                        }
                    }
                }
                callback.invoke(Boolean.TRUE);
                return;
        }
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.b
    public final boolean c() {
        switch (this.b) {
        }
        return false;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.b
    public final void cancel() {
        int i = this.b;
    }
}
