package com.heytap.mcssdk.g;

import android.content.Context;
import com.heytap.mcssdk.utils.StatUtil;
import f7.b;
import f7.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class a {
    public static boolean a(Context context, String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new c(context.getPackageName(), str));
        return StatUtil.statisticMessage(context, arrayList);
    }

    public static boolean a(Context context, String str, b bVar) {
        ArrayList arrayList = new ArrayList();
        String packageName = context.getPackageName();
        arrayList.add(bVar == null ? new c(packageName, str) : new c(bVar.f5701v, packageName, bVar.E, bVar.f5692m, str, null, bVar.f5699t, bVar.f5700u));
        return StatUtil.statisticMessage(context, arrayList);
    }

    public static boolean a(Context context, List<String> list) {
        ArrayList arrayList = new ArrayList();
        String packageName = context.getPackageName();
        if (list != null && list.size() != 0) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new c(packageName, it.next()));
            }
        }
        return StatUtil.statisticMessage(context, arrayList);
    }
}
