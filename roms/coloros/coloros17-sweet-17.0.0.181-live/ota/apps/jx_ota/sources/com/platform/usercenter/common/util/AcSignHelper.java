package com.platform.usercenter.common.util;

import android.text.TextUtils;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public class AcSignHelper {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final String IGNORE_JACO = "$jacocoData";
    private static final String TAG = "AcSignHelper";

    private static ArrayList<String> filterSourceList(Object obj, String str) {
        Object string;
        ArrayList<String> arrayList = new ArrayList<>();
        try {
            ArrayList<Field> arrayList2 = new ArrayList();
            for (Class<?> superclass = obj.getClass(); superclass != Object.class; superclass = superclass.getSuperclass()) {
                arrayList2.addAll(Arrays.asList(superclass.getDeclaredFields()));
            }
            for (Field field : arrayList2) {
                field.setAccessible(true);
                if (field.getAnnotation(AcNoSign.class) == null && (string = field.get(obj)) != null && string != "" && !TextUtils.isEmpty(string.toString())) {
                    if (string instanceof String[]) {
                        string = Arrays.toString((String[]) string);
                    }
                    String name = field.getName();
                    if (TextUtils.isEmpty(str) || !str.equals(name)) {
                        if (!IGNORE_JACO.equals(name)) {
                            arrayList.add(name + "=" + string + "&");
                        }
                    }
                }
            }
        } catch (IllegalAccessException e3) {
            AcLogUtil.e(TAG, "filterSourceList 2" + e3.getMessage());
        } catch (IllegalArgumentException e10) {
            AcLogUtil.e(TAG, "filterSourceList 1" + e10.getMessage());
        }
        return arrayList;
    }

    public static String signWithAnnotation(Object obj) {
        if (obj == null) {
            return null;
        }
        ArrayList<String> arrayListFilterSourceList = filterSourceList(obj, null);
        if (arrayListFilterSourceList.isEmpty()) {
            return null;
        }
        int size = arrayListFilterSourceList.size();
        String[] strArr = (String[]) arrayListFilterSourceList.toArray(new String[size]);
        Arrays.sort(strArr, String.CASE_INSENSITIVE_ORDER);
        StringBuilder sb2 = new StringBuilder();
        for (int i9 = 0; i9 < size; i9++) {
            sb2.append(strArr[i9]);
        }
        return sb2.toString();
    }
}
