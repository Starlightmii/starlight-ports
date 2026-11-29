package com.oplus.systemui.livealert.seedling.source;

import android.content.Context;
import com.oplus.systemui.livealert.seedling.origin.C;
import com.oplus.systemui.livealert.seedling.origin.C0015a;
import com.oplus.systemui.livealert.seedling.origin.InterfaceC0022h;
import com.oplus.systemui.livealert.seedling.origin.l;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.livealert.lib.EntryType;
import com.oplus.systemui.plugins.livealert.lib.SourceType;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import pantanal.app.bean.Entrance;

/* JADX INFO: loaded from: classes.dex */
public final class c implements com.oplus.systemui.plugins.livealert.lib.d {
    public l a;
    public l b;
    public C0015a c;
    public final SourceType d = SourceType.SOURCE_SEEDLING;
    public final b e = new b();

    @Override // com.oplus.systemui.plugins.livealert.lib.d
    public final void a(EntryType entryType, com.oplus.systemui.plugins.seedling.data.interactor.e callback) {
        Intrinsics.checkNotNullParameter(entryType, "entryType");
        Intrinsics.checkNotNullParameter(callback, "dataListener");
        int iOrdinal = entryType.ordinal();
        if (iOrdinal == 0) {
            l lVar = this.b;
            if (lVar != null) {
                lVar.g();
            }
            l lVar2 = this.b;
            if (lVar2 != null) {
                Intrinsics.checkNotNullParameter(callback, "callback");
                lVar2.h.remove(callback);
            }
            this.b = null;
            return;
        }
        if (iOrdinal == 1) {
            l lVar3 = this.a;
            if (lVar3 != null) {
                lVar3.g();
            }
            l lVar4 = this.a;
            if (lVar4 != null) {
                Intrinsics.checkNotNullParameter(callback, "callback");
                lVar4.h.remove(callback);
            }
            this.a = null;
            return;
        }
        if (iOrdinal != 2) {
            throw new NoWhenBranchMatchedException();
        }
        o.d("Origin", "SeedlingRepository", "removeDataListener:" + callback, null, 8);
        C0015a c0015a = this.c;
        if (c0015a != null) {
            c0015a.g();
        }
        C0015a c0015a2 = this.c;
        if (c0015a2 != null) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            c0015a2.h.remove(callback);
        }
        C0015a c0015a3 = this.c;
        if (c0015a3 != null) {
            c0015a3.i = false;
        }
        this.c = null;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.d
    public final com.oplus.systemui.plugins.livealert.lib.c b() {
        return this.e;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.d
    public final void c(EntryType entryType, com.oplus.systemui.plugins.seedling.data.interactor.e dataListener) {
        Intrinsics.checkNotNullParameter(entryType, "entryType");
        Intrinsics.checkNotNullParameter(dataListener, "dataListener");
        int iOrdinal = entryType.ordinal();
        com.heytap.log.core.bean.c cVar = com.oplus.systemui.livealert.seedling.common.b.b;
        l lVar = null;
        C0015a c0015a = null;
        l lVar2 = null;
        if (iOrdinal == 0) {
            if (this.b == null) {
                com.oplus.systemui.plugins.livealert.lib.l lVar3 = cVar.m().a;
                if (lVar3 != null) {
                    Context context = lVar3.b;
                    Entrance entryType2 = Entrance.STATUS_BAR;
                    Object obj = C.k;
                    InterfaceC0022h seedlingSdkController = com.heytap.log.core.bean.b.o();
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(entryType2, "entryType");
                    Intrinsics.checkNotNullParameter(seedlingSdkController, "seedlingSdkController");
                    lVar = new l(context, entryType2, seedlingSdkController, 1);
                }
                this.b = lVar;
            }
            l lVar4 = this.b;
            if (lVar4 != null) {
                lVar4.a(dataListener);
                return;
            }
            return;
        }
        if (iOrdinal == 1) {
            if (this.a == null) {
                com.oplus.systemui.plugins.livealert.lib.l lVar5 = cVar.m().a;
                if (lVar5 != null) {
                    Context context2 = lVar5.b;
                    Entrance entryType3 = Entrance.NOTIFICATION;
                    Object obj2 = C.k;
                    InterfaceC0022h seedlingSdkController2 = com.heytap.log.core.bean.b.o();
                    Intrinsics.checkNotNullParameter(context2, "context");
                    Intrinsics.checkNotNullParameter(entryType3, "entryType");
                    Intrinsics.checkNotNullParameter(seedlingSdkController2, "seedlingSdkController");
                    lVar2 = new l(context2, entryType3, seedlingSdkController2, 0);
                }
                this.a = lVar2;
            }
            l lVar6 = this.a;
            if (lVar6 != null) {
                lVar6.a(dataListener);
                return;
            }
            return;
        }
        if (iOrdinal != 2) {
            throw new NoWhenBranchMatchedException();
        }
        if (this.c == null) {
            com.oplus.systemui.plugins.livealert.lib.l lVar7 = cVar.m().a;
            if (lVar7 != null) {
                Context context3 = lVar7.b;
                Entrance entryType4 = Entrance.AOD;
                Object obj3 = C.k;
                InterfaceC0022h seedlingSdkController3 = com.heytap.log.core.bean.b.o();
                Intrinsics.checkNotNullParameter(context3, "context");
                Intrinsics.checkNotNullParameter(entryType4, "entryType");
                Intrinsics.checkNotNullParameter(seedlingSdkController3, "seedlingSdkController");
                c0015a = new C0015a(context3, entryType4, seedlingSdkController3);
            }
            this.c = c0015a;
        }
        C0015a c0015a2 = this.c;
        if (c0015a2 != null) {
            c0015a2.i = true;
        }
        if (c0015a2 != null) {
            c0015a2.a(dataListener);
        }
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.d
    public final SourceType getSourceType() {
        return this.d;
    }
}
