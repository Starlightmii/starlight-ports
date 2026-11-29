package com.oplus.systemui.plugins.seedling.data.interactor;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements com.oplus.systemui.plugins.common.util.d {
    public final /* synthetic */ int a;
    public final /* synthetic */ List b;
    public final /* synthetic */ List c;

    public /* synthetic */ d(List list, List list2, int i) {
        this.a = i;
        this.b = list;
        this.c = list2;
    }

    @Override // com.oplus.systemui.plugins.common.util.d
    public final String b() {
        switch (this.a) {
            case 0:
                return "EntryDataListener,onDataRemoved originData:" + this.b + " data:" + this.c;
            default:
                return "EntryDataListener,onDataPosted originData:" + this.b + " data:" + this.c;
        }
    }
}
