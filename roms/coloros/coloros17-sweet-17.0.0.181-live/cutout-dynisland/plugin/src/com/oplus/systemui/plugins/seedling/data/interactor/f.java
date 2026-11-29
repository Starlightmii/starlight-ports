package com.oplus.systemui.plugins.seedling.data.interactor;

import com.oplus.systemui.plugins.livealert.lib.EntryType;
import com.oplus.systemui.plugins.livealert.lib.ViewSize;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ m c;
    public final /* synthetic */ int d;

    public /* synthetic */ f(m mVar, int i, int i2) {
        this.b = i2;
        this.c = mVar;
        this.d = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                Iterator it = this.c.h.entrySet().iterator();
                while (it.hasNext()) {
                    Iterator it2 = ((List) ((Map.Entry) it.next()).getValue()).iterator();
                    while (it2.hasNext()) {
                        List<Object> listJ = ((com.oplus.systemui.plugins.livealert.lib.m) it2.next()).j();
                        if (listJ != null) {
                            for (Object obj : listJ) {
                                com.oplus.systemui.plugins.livealert.lib.a aVar = obj instanceof com.oplus.systemui.plugins.livealert.lib.a ? (com.oplus.systemui.plugins.livealert.lib.a) obj : null;
                                if (aVar != null) {
                                    aVar.u(this.d);
                                }
                            }
                        }
                    }
                }
                break;
            default:
                List list = (List) this.c.h.get(EntryType.ENTRY_STATUS_BAR);
                if (list != null) {
                    Iterator it3 = list.iterator();
                    while (it3.hasNext()) {
                        List<com.oplus.systemui.plugins.livealert.lib.h> listJ2 = ((com.oplus.systemui.plugins.livealert.lib.m) it3.next()).j();
                        if (listJ2 != null) {
                            for (com.oplus.systemui.plugins.livealert.lib.h hVar : listJ2) {
                                if (hVar.d() == ViewSize.c) {
                                    com.oplus.systemui.plugins.livealert.lib.a aVar2 = hVar instanceof com.oplus.systemui.plugins.livealert.lib.a ? (com.oplus.systemui.plugins.livealert.lib.a) hVar : null;
                                    if (aVar2 != null) {
                                        aVar2.B(this.d != 0);
                                    }
                                }
                            }
                        }
                    }
                }
                break;
        }
    }
}
