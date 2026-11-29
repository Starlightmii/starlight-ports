package com.opos.process.bridge.provider;

import androidx.view.e;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class StringUtil {
    public static <E> String arrayToString(E[] eArr) {
        return arrayToString(eArr, ",");
    }

    public static <E> String listToString(List<E> list) {
        return listToString(list, ",");
    }

    public static <K, V> String mapToString(Map<K, V> map) {
        if (map == null || map.isEmpty()) {
            return "";
        }
        StringBuilder sbS = e.s("{");
        for (K k3 : map.keySet()) {
            sbS.append(k3);
            sbS.append(":");
            sbS.append(map.get(k3));
            sbS.append(",");
        }
        sbS.deleteCharAt(sbS.lastIndexOf(","));
        sbS.append("}");
        return sbS.toString();
    }

    public static <E> String arrayToString(E[] eArr, String str) {
        if (eArr == null || eArr.length == 0) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder("[");
        for (int i9 = 0; i9 < eArr.length; i9++) {
            sb2.append(eArr[i9].toString());
            if (i9 < eArr.length - 1) {
                sb2.append(str);
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

    public static <E> String listToString(List<E> list, String str) {
        if (list == null || list.isEmpty()) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder("[");
        for (int i9 = 0; i9 < list.size(); i9++) {
            sb2.append(list.get(i9) != null ? list.get(i9).toString() : "");
            if (i9 < list.size() - 1) {
                sb2.append(str);
            }
        }
        sb2.append("]");
        return sb2.toString();
    }
}
