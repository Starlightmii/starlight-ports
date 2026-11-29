package com.allawn.cryptography.data.source.memory;

import com.allawn.cryptography.data.source.SceneDataDataSource;
import com.allawn.cryptography.entity.SceneData;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public class SceneDataMemoryDataSource implements SceneDataDataSource {
    private final Object mLock = new Object();
    private final Map<String, SceneData> mSceneDataWithBizMap = new ConcurrentHashMap();

    @Override // com.allawn.cryptography.data.source.SceneDataDataSource
    public void addSceneData(String str, SceneData sceneData) {
        synchronized (this.mLock) {
            this.mSceneDataWithBizMap.put(str + sceneData.getScene(), sceneData);
        }
    }

    @Override // com.allawn.cryptography.data.source.SceneDataDataSource
    public void clearSceneData() {
        synchronized (this.mLock) {
            this.mSceneDataWithBizMap.clear();
        }
    }

    @Override // com.allawn.cryptography.data.source.SceneDataDataSource
    public SceneData getSceneData(String str, String str2) {
        synchronized (this.mLock) {
            try {
                if (!this.mSceneDataWithBizMap.containsKey(str + str2)) {
                    return null;
                }
                return this.mSceneDataWithBizMap.get(str + str2);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.allawn.cryptography.data.source.SceneDataDataSource
    public void removeSceneData(String str, SceneData sceneData) {
        synchronized (this.mLock) {
            try {
                if (this.mSceneDataWithBizMap.containsKey(str + sceneData.getScene())) {
                    if (this.mSceneDataWithBizMap.get(str + sceneData.getScene()) == sceneData) {
                        this.mSceneDataWithBizMap.remove(str + sceneData.getScene());
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
