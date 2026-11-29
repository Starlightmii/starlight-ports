package com.oplus.ota.util;

import com.oplus.settingstilelib.application.SwitchesProvider;
import hd.r;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class OTAEnhancedSwitchProvider extends SwitchesProvider {
    @Override // com.oplus.settingstilelib.application.SwitchesProvider
    public final ArrayList a() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new r(getContext()));
        return arrayList;
    }
}
