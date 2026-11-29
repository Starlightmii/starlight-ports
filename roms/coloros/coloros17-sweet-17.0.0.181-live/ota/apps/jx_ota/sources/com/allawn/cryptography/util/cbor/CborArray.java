package com.allawn.cryptography.util.cbor;

import com.allawn.cryptography.util.LogUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class CborArray extends CborObject {
    private static final String TAG = "CborArray";
    private final ArrayList<CborObject> mArrayList;
    private boolean mChunked;

    public CborArray() {
        this(-1L);
    }

    public CborArray add(CborObject cborObject) {
        this.mArrayList.add(cborObject);
        return this;
    }

    public void clear() {
        this.mArrayList.clear();
    }

    @Override // com.allawn.cryptography.util.cbor.CborObject
    public boolean equals(Object obj) {
        if (!(obj instanceof CborArray)) {
            return false;
        }
        CborArray cborArray = (CborArray) obj;
        return this.mChunked == cborArray.mChunked && super.equals(obj) && this.mArrayList.equals(cborArray.mArrayList);
    }

    public List<CborObject> getArrayList() {
        return this.mArrayList;
    }

    @Override // com.allawn.cryptography.util.cbor.CborObject
    public int hashCode() {
        return Objects.hash(Integer.valueOf(super.hashCode()), Boolean.valueOf(this.mChunked), this.mArrayList);
    }

    public boolean isChunked() {
        return this.mChunked;
    }

    public boolean isEmpty() {
        return this.mArrayList.isEmpty();
    }

    public CborArray remove(CborObject cborObject) {
        this.mArrayList.remove(cborObject);
        return this;
    }

    public CborArray setChunked(boolean z10) {
        this.mChunked = z10;
        return this;
    }

    public int size() {
        return this.mArrayList.size();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("[");
        if (isChunked()) {
            sb2.append("_ ");
        }
        sb2.append(Arrays.toString(this.mArrayList.toArray()).substring(1));
        return sb2.toString();
    }

    public CborArray(long j2) {
        super(4, j2);
        this.mChunked = false;
        this.mArrayList = new ArrayList<>();
    }

    @Override // com.allawn.cryptography.util.cbor.CborObject
    public List<Object> toJavaObject() {
        ArrayList arrayList = new ArrayList();
        Iterator<CborObject> it = this.mArrayList.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().toJavaObject());
        }
        return arrayList;
    }

    public CborArray(JSONArray jSONArray) {
        CborObject cborObjectCreateFromJavaObject;
        CborObject cborMap;
        this();
        for (int i9 = 0; i9 < jSONArray.length(); i9++) {
            if (jSONArray.isNull(i9)) {
                cborObjectCreateFromJavaObject = new CborSimpleValue(CborSimpleValueEnum.NULL);
            } else {
                Object objOpt = jSONArray.opt(i9);
                if (objOpt instanceof JSONArray) {
                    cborMap = new CborArray((JSONArray) objOpt);
                } else if (objOpt instanceof JSONObject) {
                    cborMap = new CborMap((JSONObject) objOpt);
                } else {
                    try {
                        cborObjectCreateFromJavaObject = CborHelper.createFromJavaObject(objOpt);
                    } catch (CborException e3) {
                        LogUtil.e(TAG, "CborArray analyze error. " + e3);
                    }
                }
                cborObjectCreateFromJavaObject = cborMap;
            }
            this.mArrayList.add(cborObjectCreateFromJavaObject);
        }
    }

    public CborArray(Object[] objArr) throws CborException {
        this();
        for (Object obj : objArr) {
            this.mArrayList.add(CborHelper.createFromJavaObject(obj));
        }
    }
}
