package com.oplus.systemui.plugins.shared.data.parse;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class k implements com.oplus.systemui.plugins.common.util.d {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;

    public /* synthetic */ k(String str, int i) {
        this.a = i;
        this.b = str;
    }

    @Override // com.oplus.systemui.plugins.common.util.d
    public final String b() {
        switch (this.a) {
            case 0:
                return com.heytap.log.a.B("CAPSULE-parse capsule json: ", com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e.m(this.b));
            case 1:
                return com.heytap.log.a.B("CAPSULE-parse capsule from card json: ", com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e.m(this.b));
            default:
                return com.heytap.log.a.B("CARD-parse card json: ", com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e.m(this.b));
        }
    }
}
