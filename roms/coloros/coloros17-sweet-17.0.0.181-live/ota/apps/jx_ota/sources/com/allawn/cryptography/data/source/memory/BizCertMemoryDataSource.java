package com.allawn.cryptography.data.source.memory;

import com.allawn.cryptography.entity.BizPublicKeyConfig;
import com.allawn.cryptography.exception.BizDataNotFoundException;
import com.allawn.cryptography.keymanager.entity.ApplicationKeyPairs;
import com.allawn.cryptography.keymanager.entity.UpgradeCertResponse;
import com.allawn.cryptography.util.SceneUtil;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public class BizCertMemoryDataSource {
    private final Map<String, UpgradeCertResponse> mUpgradeCertResponseMap;
    private final Object mUpgradeDateLock = new Object();
    private final Object mCertResponseLock = new Object();
    private final Object mLocalBizKeyPairsLock = new Object();
    private final Map<String, ApplicationKeyPairs> mApplicationKeyPairsMap = new ConcurrentHashMap();
    private final Map<String, BizPublicKeyConfig> mHardcodedPublicKeyResponseMap = new ConcurrentHashMap();
    private long mBizUpgradeTime = -1;

    public BizCertMemoryDataSource(Set<String> set) {
        this.mUpgradeCertResponseMap = SceneUtil.createUpgradeCertResponseMap(set);
    }

    public void clearUpgradeCertResponse(String str) {
        synchronized (this.mCertResponseLock) {
            try {
                if (this.mUpgradeCertResponseMap.containsKey(str)) {
                    this.mUpgradeCertResponseMap.put(str, new UpgradeCertResponse());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public long getBizUpgradeTime() {
        long j2;
        synchronized (this.mUpgradeDateLock) {
            j2 = this.mBizUpgradeTime;
        }
        return j2;
    }

    public synchronized BizPublicKeyConfig getHardcodedPublicKey(String str) {
        return this.mHardcodedPublicKeyResponseMap.get(str);
    }

    public ApplicationKeyPairs getLocalBizKeyPairs(String str) {
        synchronized (this.mLocalBizKeyPairsLock) {
            try {
                if (!this.mApplicationKeyPairsMap.containsKey(str)) {
                    return null;
                }
                return this.mApplicationKeyPairsMap.get(str);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Set<String> getLocalBizKeyPairsMapKeySet() {
        Set<String> setKeySet;
        synchronized (this.mLocalBizKeyPairsLock) {
            setKeySet = this.mApplicationKeyPairsMap.keySet();
        }
        return setKeySet;
    }

    public UpgradeCertResponse getUpgradeCertResponse(String str) throws BizDataNotFoundException {
        UpgradeCertResponse upgradeCertResponse;
        synchronized (this.mCertResponseLock) {
            try {
                if (!this.mUpgradeCertResponseMap.containsKey(str)) {
                    throw new BizDataNotFoundException("please specify the correct biz name but not " + str);
                }
                upgradeCertResponse = this.mUpgradeCertResponseMap.get(str);
            } catch (Throwable th) {
                throw th;
            }
        }
        return upgradeCertResponse;
    }

    public synchronized boolean hasSetHardcodedPublicKey(String str) {
        return this.mHardcodedPublicKeyResponseMap.containsKey(str);
    }

    public void removeLocalBizKeyPairs(String str) {
        synchronized (this.mLocalBizKeyPairsLock) {
            this.mApplicationKeyPairsMap.remove(str);
        }
    }

    public void setBizUpgradeTime(long j2) {
        synchronized (this.mUpgradeDateLock) {
            this.mBizUpgradeTime = j2;
        }
    }

    public synchronized void setHardcodedPublicKey(String str, BizPublicKeyConfig bizPublicKeyConfig) {
        this.mHardcodedPublicKeyResponseMap.put(str, bizPublicKeyConfig);
    }

    public synchronized void setLocalBizKeyPairs(String str, ApplicationKeyPairs applicationKeyPairs) {
        synchronized (this.mLocalBizKeyPairsLock) {
            this.mApplicationKeyPairsMap.put(str, applicationKeyPairs);
        }
    }
}
