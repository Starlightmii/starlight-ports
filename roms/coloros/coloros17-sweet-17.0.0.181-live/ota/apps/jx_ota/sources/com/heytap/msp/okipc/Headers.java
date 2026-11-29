package com.heytap.msp.okipc;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public class Headers {
    private TreeMap<String, String> headers;

    public Headers(Bundle bundle) {
        this.headers = new TreeMap<>();
        if (bundle == null) {
            return;
        }
        for (String str : bundle.keySet()) {
            this.headers.put(str, bundle.getString(str));
        }
    }

    public void add(String str, String str2) {
        this.headers.put(str, str2);
    }

    public void addAll(Headers headers) {
        this.headers.putAll(headers.headers);
    }

    public void addUnsafeNonAscii(String str, String str2) {
    }

    public Bundle asBundle() {
        Bundle bundle = new Bundle();
        for (Map.Entry<String, String> entry : this.headers.entrySet()) {
            bundle.putString(entry.getKey(), entry.getValue());
        }
        return bundle;
    }

    public String header(String str) {
        return this.headers.get(str);
    }

    public int size() {
        return this.headers.size();
    }

    public List<Header> toList() {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, String> entry : this.headers.entrySet()) {
            arrayList.add(new Header(entry.getKey(), entry.getValue()));
        }
        return arrayList;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("[");
        boolean z10 = true;
        for (Map.Entry<String, String> entry : this.headers.entrySet()) {
            if (!z10) {
                sb2.append(", ");
            }
            sb2.append(entry.getKey());
            sb2.append(":");
            sb2.append(entry.getValue());
            z10 = false;
        }
        sb2.append("]");
        return sb2.toString();
    }

    public Headers() {
        this.headers = new TreeMap<>();
    }

    public Headers(Headers headers) {
        TreeMap<String, String> treeMap = new TreeMap<>();
        this.headers = treeMap;
        treeMap.putAll(headers.headers);
    }
}
