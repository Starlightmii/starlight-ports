package com.pantanal.server.content.upkmanage.config;

import com.oplus.systemui.livealert.seedling.origin.p;
import com.oplus.systemui.plugins.r8.AbstractC0200g8;
import com.oplus.systemui.plugins.r8.C0255i7;
import com.oplus.systemui.plugins.r8.Cm;
import com.oplus.systemui.plugins.r8.InterfaceC0172f8;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.r8.W7;
import com.oplus.systemui.plugins.r8.Ze;
import java.util.List;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements InterfaceC0172f8 {
    public final C0255i7 b;
    public final /* synthetic */ W7 c;
    public Cm d;

    public a(C0255i7 serviceDao) {
        Intrinsics.checkNotNullParameter(serviceDao, "serviceDao");
        this.b = serviceDao;
        this.c = AbstractC0200g8.b();
        Ze.a("ConfigCenter", "Decision register user unlock");
        InterfaceC0206ge interfaceC0206ge = com.pantanal.server.content.servicelog.a.a;
        Intrinsics.checkNotNullParameter(this, "ob");
        ((List) com.pantanal.server.content.servicelog.a.a.getValue()).add(this);
        new p(this);
    }

    public final void a() {
        this.d = kotlinx.coroutines.a.d(this, null, new IServiceListCenter$queryAndNotify$1(this, null), 3);
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0172f8
    public final CoroutineContext d() {
        return this.c.b;
    }
}
