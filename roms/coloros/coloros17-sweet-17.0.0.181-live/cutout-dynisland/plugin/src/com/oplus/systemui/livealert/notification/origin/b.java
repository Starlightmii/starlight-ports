package com.oplus.systemui.livealert.notification.origin;

import com.oplus.systemui.plugins.livealert.lib.EntryType;
import com.oplus.systemui.plugins.livealert.lib.ViewSize;
import com.oplus.systemui.plugins.livealert.lib.j;
import com.oplus.systemui.plugins.shared.api.LiveAlertStyle;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class b implements j {
    public final /* synthetic */ d b;

    public /* synthetic */ b(d dVar) {
        this.b = dVar;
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
            liveAlertStyle = (iOrdinal == 4 && com.oplus.systemui.livealert.notification.common.c.a[entryType.ordinal()] == 2) ? LiveAlertStyle.h : LiveAlertStyle.b;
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
        d dVar = this.b;
        if (dVar.a.getNotification().getSmallIcon() != null) {
            int iOrdinal = dVar.c.ordinal();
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
                if (Intrinsics.areEqual(dVar.o.get("immersiveCardType"), (Object) 2) && !com.oplus.systemui.plugins.common.config.a.b()) {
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
        d dVar = this.b;
        if (d.w(dVar).length() == 0) {
            return;
        }
        Object obj = com.oplus.systemui.livealert.notification.common.a.c;
        com.heytap.log.core.bean.b.n().a().post(new com.oplus.systemui.livealert.classic.origin.d(dVar, oldSize, newSize, 1));
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.j
    public void onHide() {
        d dVar = this.b;
        dVar.i = false;
        if (dVar.h) {
            dVar.x();
        }
        if (d.w(dVar).length() == 0) {
            return;
        }
        Object obj = com.oplus.systemui.livealert.notification.common.a.c;
        com.heytap.log.core.bean.b.n().a().post(new c(dVar, 2));
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.j
    public void onShow() {
        int i = 1;
        d dVar = this.b;
        dVar.i = true;
        if (d.w(dVar).length() == 0) {
            return;
        }
        Object obj = com.oplus.systemui.livealert.notification.common.a.c;
        com.heytap.log.core.bean.b.n().a().post(new c(dVar, i));
    }
}
