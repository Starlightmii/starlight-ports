package com.oplus.thirdkit.sdk.diagnosis;

import android.content.Context;
import android.os.Binder;
import com.google.gson.b;
import com.oplus.thirdkit.sdk.diagnosis.data.AppInfoItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class ThirdkitDiagnosis {
    public static String diagnosis(Context context, String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        return diagnosis(context, arrayList);
    }

    public static List<String> getAllSupportItem(Context context) {
        return DiagnosisManager.getAllSupportItem(context);
    }

    public static boolean isItemSupport(Context context, String str) {
        return DiagnosisManager.isItemSupport(context, str);
    }

    public static String repair(Context context, String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        return repair(context, arrayList);
    }

    public static void diagnosis(Context context, String str, Binder binder) {
        DiagnosisManager.detectByCallback(context, str, binder);
    }

    public static String repair(Context context, List<String> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            DiagnosisManager.repair(context, arrayList, it.next());
        }
        return new b().j(arrayList);
    }

    public static String diagnosis(Context context, List<String> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            DiagnosisManager.detect(context, arrayList, it.next());
        }
        return new b().j(arrayList);
    }

    public static String repair(Context context, String str, AppInfoItem appInfoItem) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        return repair(context, arrayList, appInfoItem);
    }

    public static String diagnosis(Context context, String str, List<AppInfoItem> list) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        return diagnosis(context, arrayList, list);
    }

    public static String repair(Context context, List<String> list, AppInfoItem appInfoItem) {
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            DiagnosisManager.repair(context, arrayList, it.next(), appInfoItem);
        }
        return new b().j(arrayList);
    }

    public static String diagnosis(Context context, List<String> list, List<AppInfoItem> list2) {
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            DiagnosisManager.detect(context, arrayList, it.next(), list2);
        }
        return new b().j(arrayList);
    }
}
