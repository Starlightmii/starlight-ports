package com.allawn.cryptography.data.source;

import com.allawn.cryptography.entity.SceneData;

/* JADX INFO: loaded from: classes.dex */
public interface SceneDataDataSource {
    void addSceneData(String str, SceneData sceneData);

    void clearSceneData();

    SceneData getSceneData(String str, String str2);

    void removeSceneData(String str, SceneData sceneData);
}
