package com.allawn.cryptography.noiseprotocol.entity;

import com.allawn.cryptography.util.cbor.CborException;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public interface NoiseMessage {
    byte[] toCborByteArray() throws CborException;

    String toJsonString() throws JSONException;
}
