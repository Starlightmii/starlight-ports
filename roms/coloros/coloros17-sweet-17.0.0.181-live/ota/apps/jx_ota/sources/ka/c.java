package ka;

import android.text.TextUtils;
import com.oplus.drs.base.ChannelMode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicLong f10759a = new AtomicLong(0);

    public static String a(h9.c cVar) {
        if (cVar == null || TextUtils.isEmpty(cVar.f9578e)) {
            return null;
        }
        try {
            String strOptString = new JSONObject(cVar.f9578e).optString("app_version", null);
            if (TextUtils.isEmpty(strOptString)) {
                return null;
            }
            return strOptString;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void b() {
        if (q8.a.c != ChannelMode.STANDALONE) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        AtomicLong atomicLong = f10759a;
        long j2 = atomicLong.get();
        if (jCurrentTimeMillis - j2 >= 3600000 && atomicLong.compareAndSet(j2, jCurrentTimeMillis)) {
            try {
                e eVar = e.f10762g;
                eVar.a();
                eVar.c.post(new d(eVar, 2));
            } catch (Throwable th) {
                v8.d.k("BizTrackDailyStats-Rec", "fallback check failed: " + th.getMessage());
            }
        }
    }

    public static void c(ArrayList arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        try {
            b bVar = b.f10753h;
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                h9.c cVar = (h9.c) it.next();
                if (cVar != null) {
                    String str = cVar.f9582i;
                    if (!TextUtils.isEmpty(str) && !"149700".equals(str)) {
                        Long l4 = (Long) map.get(str);
                        long jLongValue = 1;
                        if (l4 != null) {
                            jLongValue = 1 + l4.longValue();
                        }
                        map.put(str, Long.valueOf(jLongValue));
                        if (!map2.containsKey(str)) {
                            String strA = a(cVar);
                            if (!TextUtils.isEmpty(strA)) {
                                map2.put(str, strA);
                            }
                        }
                    }
                }
            }
            for (Map.Entry entry : map.entrySet()) {
                String str2 = (String) entry.getKey();
                long jLongValue2 = ((Long) entry.getValue()).longValue();
                String str3 = (String) map2.get(entry.getKey());
                bVar.getClass();
                if (jLongValue2 > 0 && str2 != null && !str2.isEmpty()) {
                    long jF = b.f(System.currentTimeMillis());
                    b.b(bVar.f10754a, jF, str2, jLongValue2);
                    bVar.d(str2, jF, str3);
                    bVar.g(jLongValue2);
                }
            }
            b();
        } catch (Throwable th) {
            v8.d.d(5, "BizTrackDailyStats-Rec", "recordCachedAsync failed", th);
        }
    }

    public static void d(String str, ArrayList arrayList) {
        if (arrayList.isEmpty() || TextUtils.isEmpty(str) || "149700".equals(str)) {
            return;
        }
        try {
            Iterator it = arrayList.iterator();
            String strA = null;
            while (it.hasNext()) {
                strA = a((h9.c) it.next());
                if (!TextUtils.isEmpty(strA)) {
                    break;
                }
            }
            b bVar = b.f10753h;
            long size = arrayList.size();
            bVar.getClass();
            if (size > 0 && str != null && !str.isEmpty()) {
                long jF = b.f(System.currentTimeMillis());
                b.b(bVar.f10755b, jF, str, size);
                bVar.d(str, jF, strA);
                bVar.g(size);
            }
            b();
        } catch (Throwable th) {
            v8.d.d(5, "BizTrackDailyStats-Rec", "recordUploadedAsync failed", th);
        }
    }
}
