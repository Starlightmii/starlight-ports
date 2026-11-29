package com.allawn.cryptography.cpace;

import com.allawn.cryptography.entity.CryptoConfig;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class CPaceCryptoConfig implements CryptoConfig {
    private static final String VERSION = "version";
    private final long version;

    public CPaceCryptoConfig(long j2) {
        this.version = j2;
    }

    @Override // com.allawn.cryptography.entity.CryptoConfig
    public JSONObject toJsonObject() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("version", this.version);
        return jSONObject;
    }
}
