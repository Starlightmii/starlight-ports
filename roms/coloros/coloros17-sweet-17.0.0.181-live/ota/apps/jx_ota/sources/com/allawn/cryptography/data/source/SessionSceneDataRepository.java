package com.allawn.cryptography.data.source;

import com.allawn.cryptography.data.source.memory.SceneDataMemoryDataSource;
import com.allawn.cryptography.entity.SceneData;

/* JADX INFO: loaded from: classes.dex */
public class SessionSceneDataRepository implements SceneDataDataSource {
    private final SceneDataMemoryDataSource mMemoryDataSource = new SceneDataMemoryDataSource();

    @Override // com.allawn.cryptography.data.source.SceneDataDataSource
    public void addSceneData(String str, SceneData sceneData) {
        this.mMemoryDataSource.addSceneData(str, sceneData);
    }

    @Override // com.allawn.cryptography.data.source.SceneDataDataSource
    public void clearSceneData() {
        this.mMemoryDataSource.clearSceneData();
    }

    @Override // com.allawn.cryptography.data.source.SceneDataDataSource
    public SceneData getSceneData(String str, String str2) {
        return this.mMemoryDataSource.getSceneData(str, str2);
    }

    @Override // com.allawn.cryptography.data.source.SceneDataDataSource
    public void removeSceneData(String str, SceneData sceneData) {
        this.mMemoryDataSource.removeSceneData(str, sceneData);
    }
}
