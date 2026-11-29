package com.allawn.cryptography.digitalenvelope.entity;

import com.allawn.cryptography.entity.CryptoConfig;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class RsaCryptoConfig implements CryptoConfig {
    private static final String NEGOTIATION_VERSION = "certVersion";
    private static final String PROTECTED_KEY = "protectedKey";
    private static final String VERSION = "version";
    private final long certVersion;
    private final String protectedKey;
    private final long version;

    public RsaCryptoConfig(String str, long j2, long j3) {
        this.protectedKey = str;
        this.version = j2;
        this.certVersion = j3;
    }

    public long getNegotiationVersion() {
        return this.certVersion;
    }

    @Override // com.allawn.cryptography.entity.CryptoConfig
    public JSONObject toJsonObject() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("protectedKey", this.protectedKey);
        jSONObject.put("version", this.version);
        jSONObject.put(NEGOTIATION_VERSION, this.certVersion);
        return jSONObject;
    }
}
