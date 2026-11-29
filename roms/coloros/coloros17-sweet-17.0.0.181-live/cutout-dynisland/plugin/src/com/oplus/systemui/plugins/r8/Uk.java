package com.oplus.systemui.plugins.r8;

import android.graphics.Bitmap;
import com.oplus.pantanal.log.common.ILog;
import com.oplus.seedling.sdk.callback.ParseDataByEngineCallback;
import com.oplus.seedling.sdk.seedling.EngineRawData;
import com.oplus.seedling.sdk.seedling.EngineTreeNodeData;
import com.oplus.seedling.sdk.seedling.RemoteViewUIData;
import com.oplus.seedling.sdk.seedling.SeedlingUIData;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import pantanal.app.bean.PantanalUIData;

/* JADX INFO: loaded from: classes2.dex */
public final class Uk implements ParseDataByEngineCallback {
    public final /* synthetic */ PantanalUIData a;
    public final /* synthetic */ pantanal.app.seedling.b b;

    public Uk(PantanalUIData pantanalUIData, pantanal.app.seedling.b bVar) {
        this.a = pantanalUIData;
        this.b = bVar;
    }

    @Override // com.oplus.seedling.sdk.callback.ParseDataByEngineCallback
    public final void onFailed(int i, String errorMsg) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Oh oh = Oh.b;
        pantanal.app.seedling.b bVar = this.b;
        ILog.DefaultImpls.i$default(oh, "SeedlingCard", bVar.h + ",parseDataByEngine onFailed.errorCode=" + i, false, null, false, 0, false, null, 252, null);
        bVar.g(this.a);
    }

    @Override // com.oplus.seedling.sdk.callback.ParseDataByEngineCallback
    public final void onSuccess(SeedlingUIData seedlingUIData) {
        SeedlingUIData seedlingUIDataCopy$default;
        Intrinsics.checkNotNullParameter(seedlingUIData, "seedlingUIData");
        PantanalUIData pantanalUIData = this.a;
        SeedlingUIData seedlingUIData2 = pantanalUIData.getSeedlingUIData();
        if (seedlingUIData2 != null) {
            Bitmap icon = seedlingUIData.getIcon();
            String title = seedlingUIData.getTitle();
            String des = seedlingUIData.getDes();
            String category = seedlingUIData.getCategory();
            EngineTreeNodeData rootNode = seedlingUIData.getRootNode();
            Map<String, EngineRawData> rawDataMap = seedlingUIData.getRawDataMap();
            RemoteViewUIData remoteViewUIData = seedlingUIData.getRemoteViewUIData();
            seedlingUIDataCopy$default = SeedlingUIData.copy$default(seedlingUIData2, icon, title, des, false, 0, false, null, seedlingUIData.getInteractionData(), seedlingUIData.getVoiceContent(), null, null, null, null, false, null, null, null, null, 0, false, null, null, null, category, rootNode, rawDataMap, remoteViewUIData, 8388216, null);
        } else {
            seedlingUIDataCopy$default = null;
        }
        pantanalUIData.setSeedlingUIData(seedlingUIDataCopy$default);
        Oh oh = Oh.b;
        pantanal.app.seedling.b bVar = this.b;
        ILog.DefaultImpls.i$default(oh, "SeedlingCard", com.heytap.log.a.f(bVar.h, ",parseDataByEngine onSuccess"), false, null, false, 0, false, null, 252, null);
        bVar.g(pantanalUIData);
    }
}
