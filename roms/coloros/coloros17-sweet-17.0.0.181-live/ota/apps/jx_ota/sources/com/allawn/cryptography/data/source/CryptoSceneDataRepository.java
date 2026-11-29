package com.allawn.cryptography.data.source;

import android.os.Handler;
import android.os.Looper;
import androidx.emoji2.text.k;
import com.allawn.cryptography.data.source.memory.SceneDataMemoryDataSource;
import com.allawn.cryptography.entity.SceneData;

/* JADX INFO: loaded from: classes.dex */
public class CryptoSceneDataRepository implements SceneDataDataSource {
    private final SceneDataMemoryDataSource mMemoryDataSource = new SceneDataMemoryDataSource();
    private final Handler mExpireHandler = new Handler(Looper.getMainLooper());

    @Override // com.allawn.cryptography.data.source.SceneDataDataSource
    public void addSceneData(String str, SceneData sceneData) {
        this.mMemoryDataSource.addSceneData(str, sceneData);
        this.mExpireHandler.postDelayed(new k(this, 16, str, sceneData), sceneData.getExpireTime());
    }

    @Override // com.allawn.cryptography.data.source.SceneDataDataSource
    public void clearSceneData() {
        this.mMemoryDataSource.clearSceneData();
        this.mExpireHandler.removeCallbacksAndMessages(null);
    }

    @Override // com.allawn.cryptography.data.source.SceneDataDataSource
    public SceneData getSceneData(String str, String str2) {
        return this.mMemoryDataSource.getSceneData(str, str2);
    }

    @Override // com.allawn.cryptography.data.source.SceneDataDataSource
    /* JADX INFO: renamed from: removeSceneData, reason: merged with bridge method [inline-methods] */
    public void lambda$addSceneData$0(String str, SceneData sceneData) {
        this.mMemoryDataSource.lambda$addSceneData$0(str, sceneData);
    }
}
