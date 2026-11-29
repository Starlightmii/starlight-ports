package com.allawn.cryptography.util.cbor;

import com.allawn.cryptography.util.LogUtil;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class CborMap extends CborObject {
    private static final String TAG = "CborMap";
    private boolean mChunked;
    private final LinkedHashMap<CborObject, CborObject> mMap;

    public CborMap() {
        this(-1L);
    }

    private String checkKey(String str) throws CborException {
        if (str != null) {
            return str;
        }
        throw new CborException("Key must be non-null");
    }

    public boolean containsKey(String str) {
        return this.mMap.containsKey(new CborTextString(str));
    }

    @Override // com.allawn.cryptography.util.cbor.CborObject
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CborMap)) {
            return false;
        }
        CborMap cborMap = (CborMap) obj;
        return this.mChunked == cborMap.isChunked() && this.mMap.equals(cborMap.mMap) && super.equals(obj);
    }

    public CborObject get(String str) throws CborException {
        return this.mMap.get(new CborTextString(checkKey(str)));
    }

    @Override // com.allawn.cryptography.util.cbor.CborObject
    public int hashCode() {
        return Objects.hash(Integer.valueOf(super.hashCode()), Boolean.valueOf(this.mChunked), this.mMap);
    }

    public boolean isChunked() {
        return this.mChunked;
    }

    public Set<CborObject> keySet() {
        return this.mMap.keySet();
    }

    public CborMap put(String str, CborObject cborObject) throws CborException {
        this.mMap.put(new CborTextString(checkKey(str)), cborObject);
        return this;
    }

    public CborObject remove(String str) {
        return this.mMap.remove(new CborTextString(str));
    }

    public CborMap setChunked(boolean z10) {
        this.mChunked = z10;
        return this;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        if (isChunked()) {
            sb2.append("{_ ");
        } else {
            sb2.append("{");
        }
        for (CborObject cborObject : this.mMap.keySet()) {
            sb2.append(cborObject.toString());
            sb2.append(": ");
            sb2.append(this.mMap.get(cborObject).toString());
            sb2.append(", ");
        }
        if (sb2.toString().endsWith(", ")) {
            sb2.setLength(sb2.length() - 2);
        }
        sb2.append("}");
        return sb2.toString();
    }

    public CborMap(long j2) {
        super(5, j2);
        this.mChunked = false;
        this.mMap = new LinkedHashMap<>();
    }

    public boolean containsKey(CborObject cborObject) {
        return this.mMap.containsKey(cborObject);
    }

    public CborObject get(CborObject cborObject) {
        return this.mMap.get(cborObject);
    }

    public CborMap put(CborObject cborObject, CborObject cborObject2) throws CborException {
        this.mMap.put(cborObject, cborObject2);
        return this;
    }

    @Override // com.allawn.cryptography.util.cbor.CborObject
    public Map<Object, Object> toJavaObject() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<CborObject, CborObject> entry : this.mMap.entrySet()) {
            linkedHashMap.put(entry.getKey().toJavaObject(), entry.getValue().toJavaObject());
        }
        return linkedHashMap;
    }

    public CborMap(JSONObject jSONObject) {
        CborObject cborSimpleValue;
        CborObject cborArray;
        this();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (jSONObject.isNull(next)) {
                cborSimpleValue = new CborSimpleValue(CborSimpleValueEnum.NULL);
            } else {
                Object objOpt = jSONObject.opt(next);
                if (objOpt != null) {
                    if (objOpt instanceof JSONArray) {
                        cborArray = new CborArray((JSONArray) objOpt);
                    } else if (objOpt instanceof JSONObject) {
                        cborArray = new CborMap((JSONObject) objOpt);
                    } else {
                        try {
                            cborSimpleValue = CborHelper.createFromJavaObject(objOpt);
                        } catch (CborException e3) {
                            LogUtil.e(TAG, "CborMap analyze error. " + e3);
                        }
                    }
                    cborSimpleValue = cborArray;
                }
            }
            this.mMap.put(new CborTextString(next), cborSimpleValue);
        }
    }

    public CborMap(Map<?, ?> map) throws CborException {
        this();
        for (Map.Entry<?, ?> entry : map.entrySet()) {
            this.mMap.put(CborHelper.createFromJavaObject(entry.getKey()), CborHelper.createFromJavaObject(entry.getValue()));
        }
    }
}
