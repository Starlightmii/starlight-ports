package com.oplus.systemui.livealert.classic.origin;

import com.oplus.systemui.plugins.livealert.lib.EntryType;
import com.oplus.systemui.plugins.livealert.lib.ViewSize;
import com.oplus.systemui.plugins.shared.api.LiveAlertStyle;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class b implements com.oplus.systemui.plugins.livealert.lib.j {
    public final /* synthetic */ e b;

    public /* synthetic */ b(e eVar) {
        this.b = eVar;
    }

    public String a(ViewSize viewSize) {
        LiveAlertStyle liveAlertStyle;
        Intrinsics.checkNotNullParameter(viewSize, "viewSize");
        EntryType entryType = this.b.c;
        Intrinsics.checkNotNullParameter(viewSize, "<this>");
        Intrinsics.checkNotNullParameter(entryType, "entryType");
        int iOrdinal = viewSize.ordinal();
        if (iOrdinal == 1) {
            int iOrdinal2 = entryType.ordinal();
            if (iOrdinal2 != 0) {
                liveAlertStyle = iOrdinal2 != 1 ? LiveAlertStyle.b : LiveAlertStyle.g;
            } else {
                liveAlertStyle = LiveAlertStyle.c;
            }
        } else if (iOrdinal == 2) {
            int iOrdinal3 = entryType.ordinal();
            if (iOrdinal3 != 1) {
                liveAlertStyle = iOrdinal3 != 2 ? LiveAlertStyle.b : LiveAlertStyle.f;
            } else {
                liveAlertStyle = LiveAlertStyle.e;
            }
        } else if (iOrdinal != 3) {
            liveAlertStyle = (iOrdinal == 4 && com.oplus.systemui.livealert.classic.common.d.a[entryType.ordinal()] == 2) ? LiveAlertStyle.h : LiveAlertStyle.b;
        } else {
            int iOrdinal4 = entryType.ordinal();
            if (iOrdinal4 != 0) {
                liveAlertStyle = iOrdinal4 != 1 ? LiveAlertStyle.b : LiveAlertStyle.e;
            } else {
                liveAlertStyle = LiveAlertStyle.d;
            }
        }
        return liveAlertStyle.name();
    }

    public List b() {
        ArrayList arrayList = new ArrayList();
        e eVar = this.b;
        if (eVar.a.getNotification().getSmallIcon() != null) {
            int iOrdinal = eVar.c.ordinal();
            if (iOrdinal == 0) {
                arrayList.add(ViewSize.c);
                arrayList.add(ViewSize.e);
            } else {
                if (iOrdinal != 1) {
                    if (iOrdinal != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    arrayList.add(ViewSize.d);
                    return arrayList;
                }
                arrayList.add(ViewSize.c);
                arrayList.add(ViewSize.e);
                if (Intrinsics.areEqual(eVar.p.get("immersiveCardType"), (Object) 2) && !com.oplus.systemui.plugins.common.config.a.b()) {
                    arrayList.add(ViewSize.f);
                    return arrayList;
                }
            }
        }
        return arrayList;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.j
    public void k(ViewSize oldSize, ViewSize newSize) {
        Intrinsics.checkNotNullParameter(oldSize, "oldSize");
        Intrinsics.checkNotNullParameter(newSize, "newSize");
        e eVar = this.b;
        if (e.w(eVar).length() == 0) {
            return;
        }
        Object obj = com.oplus.systemui.livealert.classic.common.b.c;
        com.heytap.log.strategy.f.w().a().post(new d(eVar, oldSize, newSize, 0));
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.j
    public void onHide() {
        e eVar = this.b;
        eVar.i = false;
        if (eVar.h) {
            eVar.x();
        }
        if (e.w(eVar).length() == 0) {
            return;
        }
        Object obj = com.oplus.systemui.livealert.classic.common.b.c;
        com.heytap.log.strategy.f.w().a().post(new c(eVar, 2));
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.j
    public void onShow() {
        e eVar = this.b;
        eVar.i = true;
        if (e.w(eVar).length() == 0) {
            return;
        }
        Object obj = com.oplus.systemui.livealert.classic.common.b.c;
        com.heytap.log.strategy.f.w().a().post(new c(eVar, 1));
    }
}
