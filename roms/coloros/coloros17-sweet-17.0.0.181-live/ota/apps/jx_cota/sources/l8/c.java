package l8;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.OplusUsageManager;
import android.text.TextUtils;
import android.util.ArrayMap;
import com.oplus.wrapper.os.SystemProperties;
import java.util.ArrayList;
import r8.g0;
import r8.y;
import ra.i;
import v1.h;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f7056a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Bundle f7057b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f7058c;
    public long d;

    public static void b() {
        g0.a("QuerySerialNumber", "QuerySerialNumber.handleQueryFailedResult()");
        if (i.f8717f) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("result", -2);
        OplusUsageManager.getOplusUsageManager().notifySnQueryCompleted(bundle);
        i.f8717f = true;
    }

    public final ArrayMap a() {
        Bundle bundle = this.f7057b;
        Context context = this.f7056a;
        g0.a("QuerySerialNumber", "QuerySerialNumber.buildRequestHeaderMap()");
        ArrayMap arrayMap = new ArrayMap();
        try {
            arrayMap.put("projectCode", SystemProperties.get("ro.boot.prjname", ""));
            arrayMap.put("osVersion", h.g(context));
            arrayMap.put("androidVersion", "Android" + Build.VERSION.RELEASE);
            arrayMap.put("deviceId", h.f(context));
            y.g(context).getClass();
            arrayMap.put("cipherInfo", y.f());
            y yVarG = y.g(context);
            String string = bundle.getString("token");
            yVarG.getClass();
            arrayMap.put("token", y.b(string));
            y yVarG2 = y.g(context);
            String string2 = bundle.getString("pcba");
            yVarG2.getClass();
            arrayMap.put("pcba", y.b(string2));
            return arrayMap;
        } catch (Exception e10) {
            z2.i.a(e10, new StringBuilder(" buildRequestHeaderMap failed:"), "QuerySerialNumber");
            return arrayMap;
        }
    }

    public final void c(n8.c cVar) {
        g0.a("QuerySerialNumber", "QuerySerialNumber.handleQuerySuccessResult()");
        s1.e eVar = new s1.e();
        n8.b bVar = cVar.f7348c;
        eVar.put("cipher", bVar != null ? bVar.f7344a : null);
        n8.b bVar2 = cVar.f7348c;
        eVar.put("iv", bVar2 != null ? bVar2.f7345b : null);
        y yVarG = y.g(this.f7056a);
        String strA = eVar.a();
        yVarG.getClass();
        if (TextUtils.isEmpty(strA)) {
            strA = "";
        } else if (TextUtils.isEmpty("cota")) {
            g0.a("EncrypteUtils", "Unable to encrypt due to lack of parameters");
        } else {
            c2.d dVarA = c2.b.a();
            try {
                try {
                    strA = dVarA.b(strA);
                } catch (Exception e10) {
                    g0.b("EncrypteUtils", "Decryption failed: " + e10.getMessage());
                }
                c2.b.d(dVarA);
            } catch (Throwable th) {
                c2.b.d(dVarA);
                throw th;
            }
        }
        s1.e eVarF = s1.a.f(strA);
        s1.b bVarL = eVarF.l("result");
        ArrayList arrayList = new ArrayList();
        int size = bVarL.f8777i.size();
        for (int i7 = 0; i7 < size; i7++) {
            s1.e eVarK = bVarL.k(i7);
            s1.e eVarM = eVarK.m("component");
            m8.a aVar = new m8.a(Integer.valueOf(eVarM.k(com.heytap.mcssdk.constant.b.f5034b)), eVarM.n("sn"), eVarM.n("desc"));
            Integer numValueOf = Integer.valueOf(eVarK.k("checkResult"));
            n8.a aVar2 = new n8.a();
            aVar2.f7342a = aVar;
            aVar2.f7343b = numValueOf;
            arrayList.add(aVar2);
        }
        eVarF.n("pcba");
        eVarF.n("token");
        g0.a("QuerySerialNumber", "checkStatus:" + Integer.valueOf(eVarF.k("checkStatus")));
        Bundle bundle = new Bundle();
        int size2 = arrayList.size();
        int i10 = 0;
        while (i10 < size2) {
            Object obj = arrayList.get(i10);
            i10++;
            n8.a aVar3 = (n8.a) obj;
            String str = aVar3.f7342a.f7163c;
            StringBuilder sbB = n.f.b(str, ":checkResult is ");
            Integer num = aVar3.f7343b;
            sbB.append(num);
            g0.a("QuerySerialNumber", sbB.toString());
            bundle.putInt(str, num.intValue());
        }
        bundle.putInt("result", 0);
        if (i.f8717f) {
            return;
        }
        OplusUsageManager.getOplusUsageManager().notifySnQueryCompleted(bundle);
        i.f8717f = true;
    }
}
