package com.oplus.systemui.plugins.seedling.data.interactor;

import com.oplus.systemui.plugins.baseservice.keyguard.LockNtfMode;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i implements com.oplus.systemui.plugins.common.util.d {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ com.oplus.systemui.plugins.livealert.lib.h b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;

    public /* synthetic */ i(com.oplus.systemui.plugins.livealert.lib.h hVar, LockNtfMode lockNtfMode, boolean z, boolean z2) {
        this.b = hVar;
        this.e = lockNtfMode;
        this.c = z;
        this.d = z2;
    }

    @Override // com.oplus.systemui.plugins.common.util.d
    public final String b() {
        switch (this.a) {
            case 0:
                com.oplus.systemui.plugins.livealert.lib.m mVar = (com.oplus.systemui.plugins.livealert.lib.m) this.e;
                return "onQSExpandedChanged: " + mVar.k() + " " + this.b.d() + " key = " + mVar.getKey() + " shouldBlockViewUpdate = " + this.c + ", isExpanded = " + this.d;
            default:
                return "onQSExpandedChanged: " + this.b.d() + " lockNtfMode=" + ((LockNtfMode) this.e) + " shouldBlockViewUpdate = " + this.c + ", isExpanded = " + this.d;
        }
    }

    public /* synthetic */ i(com.oplus.systemui.plugins.livealert.lib.m mVar, com.oplus.systemui.plugins.livealert.lib.h hVar, boolean z, boolean z2) {
        this.e = mVar;
        this.b = hVar;
        this.c = z;
        this.d = z2;
    }
}
