package com.oplus.seedling.sdk.manager;

import com.oplus.seedling.sdk.seedling.ISeedling;
import com.oplus.seedling.sdk.seedling.SeedlingUIData;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface DataSetCallBack {
    void onReceiveData(ISeedling iSeedling, SeedlingUIData seedlingUIData);

    void onSeedlingSetChanged(List<? extends ISeedling> list);
}
