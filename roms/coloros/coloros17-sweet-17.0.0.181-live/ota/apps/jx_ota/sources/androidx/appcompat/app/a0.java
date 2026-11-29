package androidx.appcompat.app;

import android.content.Context;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.Log;
import android.util.Pair;
import androidx.fragment.app.w0;
import com.platform.usercenter.tools.device.OpenIDHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes.dex */
public abstract class a0 {
    public static b3.b c;
    public static b3.b d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f376a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f377b;

    public a0(int i9) {
        switch (i9) {
            case 3:
                this.f376a = new ConcurrentHashMap();
                break;
            default:
                HandlerThread handlerThreadF = f();
                this.f376a = handlerThreadF;
                handlerThreadF.start();
                break;
        }
    }

    public static a0 e(int i9) {
        if (1 == i9) {
            if (d == null) {
                d = new b3.b(0);
            }
            return d;
        }
        if (c == null) {
            c = new b3.b(1);
        }
        return c;
    }

    public void a() {
        z zVar = (z) this.f376a;
        if (zVar != null) {
            try {
                ((f0) this.f377b).f436i.unregisterReceiver(zVar);
            } catch (IllegalArgumentException unused) {
            }
            this.f376a = null;
        }
    }

    public void b() {
        w0 w0Var = (w0) this.f376a;
        HashSet hashSet = w0Var.f1780e;
        if (hashSet.remove((androidx.core.os.b) this.f377b) && hashSet.isEmpty()) {
            w0Var.b();
        }
    }

    public abstract IntentFilter c();

    public abstract int d();

    public abstract HandlerThread f();

    public abstract void g();

    public HashMap h(Context context, ArrayList arrayList) {
        return new HashMap();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0027  */
    /* JADX WARN: Code duplicated, block: B:80:0x0103  */
    public void i(Context context, String str, String str2) {
        long j2;
        gh.g gVar;
        byte b4 = 0;
        if (str2 == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ThreadPoolExecutor threadPoolExecutor = gh.a.f9339a;
        str.getClass();
        switch (str) {
            case "APID":
            case "GUID":
                j2 = 259200000;
                break;
            case "AUID":
                j2 = 604800000;
                break;
            case "DUID":
                j2 = 86400000;
                break;
            case "OUID":
            case "OUID_STATUS":
                j2 = 7200000;
                break;
            default:
                j2 = 0;
                break;
        }
        long j3 = jCurrentTimeMillis + j2;
        if (str.equals(OpenIDHelper.GUID) || str.equals(OpenIDHelper.APID) || !"".equals(str2)) {
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f376a;
            if (!concurrentHashMap.containsKey(str) || (gVar = (gh.g) concurrentHashMap.get(str)) == null) {
                gVar = new gh.g(str2, j3);
                concurrentHashMap.put(str, gVar);
            } else {
                gVar.f9354a = str2;
                gVar.f9355b = j3;
            }
            if (str.equals(OpenIDHelper.OUID) || str.equals("OUID_STATUS")) {
                return;
            }
            try {
                SharedPreferences.Editor editorEdit = context.getSharedPreferences("cache", 0).edit();
                int iHashCode = str.hashCode();
                if (iHashCode != 2015626) {
                    if (iHashCode != 2020431) {
                        if (iHashCode != 2109804) {
                            if (iHashCode == 2199177 && str.equals(OpenIDHelper.GUID)) {
                                b4 = 1;
                            } else {
                                b4 = -1;
                            }
                        } else if (str.equals(OpenIDHelper.DUID)) {
                            b4 = 3;
                        } else {
                            b4 = -1;
                        }
                    } else if (str.equals(OpenIDHelper.AUID)) {
                        b4 = 2;
                    } else {
                        b4 = -1;
                    }
                } else if (!str.equals(OpenIDHelper.APID)) {
                    b4 = -1;
                }
                if (b4 == 0) {
                    Pair pairD0 = re.c.d0(gh.a.d("U3RkSWRBcHBLZXk="), gVar.f9354a.getBytes());
                    if (pairD0 != null) {
                        editorEdit.putString(OpenIDHelper.APID, (String) pairD0.first);
                        editorEdit.putLong("APID_TIME", gVar.f9355b);
                        editorEdit.putString("APID_IV", (String) pairD0.second);
                    }
                } else if (b4 == 1) {
                    Pair pairD1 = re.c.d0(gh.a.d("U3RkSWRBcHBLZXk="), gVar.f9354a.getBytes());
                    if (pairD1 != null) {
                        editorEdit.putString(OpenIDHelper.GUID, (String) pairD1.first);
                        editorEdit.putLong("GUID_TIME", gVar.f9355b);
                        editorEdit.putString("GUID_IV", (String) pairD1.second);
                    }
                } else if (b4 == 2) {
                    editorEdit.putString(OpenIDHelper.AUID, gVar.f9354a);
                    editorEdit.putLong("AUID_TIME", gVar.f9355b);
                } else if (b4 == 3) {
                    editorEdit.putString(OpenIDHelper.DUID, gVar.f9354a);
                    editorEdit.putLong("DUID_TIME", gVar.f9355b);
                }
                editorEdit.apply();
            } catch (IllegalStateException e3) {
                s4.a.N("1019", e3);
            } catch (Exception e10) {
                s4.a.N("1063", e10);
            }
        }
    }

    public abstract void j(Context context, ArrayList arrayList, boolean z10);

    public boolean k(String str) {
        long j2;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f376a;
        if (!concurrentHashMap.isEmpty() && concurrentHashMap.containsKey(str)) {
            try {
                gh.g gVar = (gh.g) concurrentHashMap.get(str);
                if (gVar != null) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    long j3 = gVar.f9355b;
                    if (jCurrentTimeMillis < j3) {
                        long jAbs = Math.abs(j3 - jCurrentTimeMillis);
                        ThreadPoolExecutor threadPoolExecutor = gh.a.f9339a;
                        str.getClass();
                        switch (str) {
                            case "APID":
                            case "GUID":
                                j2 = 259200000;
                                break;
                            case "AUID":
                                j2 = 604800000;
                                break;
                            case "DUID":
                                j2 = 86400000;
                                break;
                            case "OUID":
                            case "OUID_STATUS":
                                j2 = 7200000;
                                break;
                            default:
                                j2 = 0;
                                break;
                        }
                        if (jAbs <= j2) {
                            return true;
                        }
                    }
                }
                return false;
            } catch (Exception e3) {
                StringBuilder sb2 = new StringBuilder("1094: ");
                sb2.append(e3.getMessage() != null ? e3.getMessage() : e3.getLocalizedMessage());
                Log.e("IDHelper", sb2.toString());
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:109:0x0190  */
    /* JADX WARN: Code duplicated, block: B:110:0x0195  */
    /* JADX WARN: Code duplicated, block: B:114:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:118:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:122:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:124:0x01d7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:125:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:127:0x01de  */
    /* JADX WARN: Code duplicated, block: B:128:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:130:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:132:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:153:0x01ab A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:55:0x00da  */
    public HashMap l(Context context, ArrayList arrayList) {
        HashMap map;
        Iterator it;
        Object obj;
        Iterator it2;
        String str;
        gh.g gVar;
        String str2;
        String str3;
        Object obj2;
        Iterator it3;
        String str4;
        gh.g gVar2;
        String localizedMessage;
        long j2;
        ArrayList arrayList2;
        HashMap mapH = h(context, arrayList);
        if (arrayList.isEmpty()) {
            return mapH;
        }
        ArrayList arrayList3 = new ArrayList();
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f376a;
        boolean zIsEmpty = concurrentHashMap.isEmpty();
        Object obj3 = OpenIDHelper.OUID;
        if (zIsEmpty) {
            ThreadPoolExecutor threadPoolExecutor = gh.a.f9339a;
            try {
                SharedPreferences sharedPreferences = context.getSharedPreferences("cache", 0);
                gh.a.f(sharedPreferences, concurrentHashMap, OpenIDHelper.GUID, "GUID_TIME", "GUID_IV");
                gh.a.f(sharedPreferences, concurrentHashMap, OpenIDHelper.APID, "APID_TIME", "APID_IV");
                if (concurrentHashMap.containsKey(OpenIDHelper.DUID)) {
                    map = mapH;
                } else {
                    try {
                        String string = sharedPreferences.getString(OpenIDHelper.DUID, null);
                        map = mapH;
                        try {
                            long j3 = sharedPreferences.getLong("DUID_TIME", 0L);
                            if (string != null && j3 != 0) {
                                concurrentHashMap.put(OpenIDHelper.DUID, new gh.g(string, j3));
                            }
                        } catch (IllegalStateException e3) {
                            e = e3;
                            s4.a.N("1020", e);
                            it = arrayList.iterator();
                            while (it.hasNext()) {
                                str3 = (String) it.next();
                                if (concurrentHashMap.containsKey(str3)) {
                                    obj2 = obj3;
                                    it3 = it;
                                    str4 = null;
                                } else {
                                    obj2 = obj3;
                                    it3 = it;
                                    str4 = null;
                                }
                                if (str4 == null) {
                                    arrayList3.add(str3);
                                }
                                it = it3;
                                obj3 = obj2;
                            }
                            obj = obj3;
                            if (!arrayList3.isEmpty()) {
                                j(context, arrayList3, false);
                            }
                            it2 = arrayList.iterator();
                            while (it2.hasNext()) {
                                str = (String) it2.next();
                                gVar = (gh.g) concurrentHashMap.get(str);
                                if (gVar != null) {
                                    if (str.equals(obj)) {
                                        concurrentHashMap.remove(str);
                                    } else {
                                        concurrentHashMap.remove(str);
                                    }
                                    str2 = gVar.f9354a;
                                } else if (str == "OUID_STATUS") {
                                    str2 = "FALSE";
                                } else {
                                    str2 = "";
                                }
                                HashMap map2 = map;
                                map2.put(str, str2);
                                map = map2;
                            }
                            return map;
                        } catch (Exception e10) {
                            e = e10;
                            s4.a.N("1064", e);
                            it = arrayList.iterator();
                            while (it.hasNext()) {
                                str3 = (String) it.next();
                                if (concurrentHashMap.containsKey(str3)) {
                                    obj2 = obj3;
                                    it3 = it;
                                    str4 = null;
                                } else {
                                    obj2 = obj3;
                                    it3 = it;
                                    str4 = null;
                                }
                                if (str4 == null) {
                                    arrayList3.add(str3);
                                }
                                it = it3;
                                obj3 = obj2;
                            }
                            obj = obj3;
                            if (!arrayList3.isEmpty()) {
                                j(context, arrayList3, false);
                            }
                            it2 = arrayList.iterator();
                            while (it2.hasNext()) {
                                str = (String) it2.next();
                                gVar = (gh.g) concurrentHashMap.get(str);
                                if (gVar != null) {
                                    if (str.equals(obj)) {
                                        concurrentHashMap.remove(str);
                                    } else {
                                        concurrentHashMap.remove(str);
                                    }
                                    str2 = gVar.f9354a;
                                } else if (str == "OUID_STATUS") {
                                    str2 = "FALSE";
                                } else {
                                    str2 = "";
                                }
                                HashMap map3 = map;
                                map3.put(str, str2);
                                map = map3;
                            }
                            return map;
                        }
                    } catch (IllegalStateException e11) {
                        e = e11;
                        map = mapH;
                        s4.a.N("1020", e);
                        it = arrayList.iterator();
                        while (it.hasNext()) {
                            str3 = (String) it.next();
                            if (concurrentHashMap.containsKey(str3)) {
                                obj2 = obj3;
                                it3 = it;
                                str4 = null;
                            } else {
                                obj2 = obj3;
                                it3 = it;
                                str4 = null;
                            }
                            if (str4 == null) {
                                arrayList3.add(str3);
                            }
                            it = it3;
                            obj3 = obj2;
                        }
                        obj = obj3;
                        if (!arrayList3.isEmpty()) {
                            j(context, arrayList3, false);
                        }
                        it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            str = (String) it2.next();
                            gVar = (gh.g) concurrentHashMap.get(str);
                            if (gVar != null) {
                                if (str.equals(obj)) {
                                    concurrentHashMap.remove(str);
                                } else {
                                    concurrentHashMap.remove(str);
                                }
                                str2 = gVar.f9354a;
                            } else if (str == "OUID_STATUS") {
                                str2 = "FALSE";
                            } else {
                                str2 = "";
                            }
                            HashMap map4 = map;
                            map4.put(str, str2);
                            map = map4;
                        }
                        return map;
                    } catch (Exception e12) {
                        e = e12;
                        map = mapH;
                        s4.a.N("1064", e);
                        it = arrayList.iterator();
                        while (it.hasNext()) {
                            str3 = (String) it.next();
                            if (concurrentHashMap.containsKey(str3)) {
                                obj2 = obj3;
                                it3 = it;
                                str4 = null;
                            } else {
                                obj2 = obj3;
                                it3 = it;
                                str4 = null;
                            }
                            if (str4 == null) {
                                arrayList3.add(str3);
                            }
                            it = it3;
                            obj3 = obj2;
                        }
                        obj = obj3;
                        if (!arrayList3.isEmpty()) {
                            j(context, arrayList3, false);
                        }
                        it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            str = (String) it2.next();
                            gVar = (gh.g) concurrentHashMap.get(str);
                            if (gVar != null) {
                                if (str.equals(obj)) {
                                    concurrentHashMap.remove(str);
                                } else {
                                    concurrentHashMap.remove(str);
                                }
                                str2 = gVar.f9354a;
                            } else if (str == "OUID_STATUS") {
                                str2 = "FALSE";
                            } else {
                                str2 = "";
                            }
                            HashMap map5 = map;
                            map5.put(str, str2);
                            map = map5;
                        }
                        return map;
                    }
                }
                if (!concurrentHashMap.containsKey(OpenIDHelper.AUID)) {
                    String string2 = sharedPreferences.getString(OpenIDHelper.AUID, null);
                    try {
                        long j4 = sharedPreferences.getLong("AUID_TIME", 0L);
                        if (string2 != null && j4 != 0) {
                            concurrentHashMap.put(OpenIDHelper.AUID, new gh.g(string2, j4));
                        }
                    } catch (IllegalStateException e13) {
                        e = e13;
                        s4.a.N("1020", e);
                    } catch (Exception e14) {
                        e = e14;
                        s4.a.N("1064", e);
                    }
                }
            } catch (IllegalStateException e15) {
                e = e15;
                map = mapH;
            } catch (Exception e16) {
                e = e16;
                map = mapH;
            }
        } else {
            map = mapH;
        }
        it = arrayList.iterator();
        while (it.hasNext()) {
            str3 = (String) it.next();
            if (concurrentHashMap.containsKey(str3) || (gVar2 = (gh.g) concurrentHashMap.get(str3)) == null) {
                obj2 = obj3;
                it3 = it;
            } else {
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    long j10 = gVar2.f9355b;
                    try {
                        try {
                            if (jCurrentTimeMillis >= j10) {
                                obj2 = obj3;
                            } else {
                                long jAbs = Math.abs(j10 - jCurrentTimeMillis);
                                ThreadPoolExecutor threadPoolExecutor2 = gh.a.f9339a;
                                str3.getClass();
                                byte b4 = -1;
                                switch (str3.hashCode()) {
                                    case 2015626:
                                        obj2 = obj3;
                                        if (str3.equals(OpenIDHelper.APID)) {
                                            b4 = 0;
                                        }
                                        break;
                                    case 2020431:
                                        obj2 = obj3;
                                        if (str3.equals(OpenIDHelper.AUID)) {
                                            b4 = 1;
                                        }
                                        break;
                                    case 2109804:
                                        obj2 = obj3;
                                        if (str3.equals(OpenIDHelper.DUID)) {
                                            b4 = 2;
                                        }
                                        break;
                                    case 2199177:
                                        obj2 = obj3;
                                        if (str3.equals(OpenIDHelper.GUID)) {
                                            b4 = 3;
                                        }
                                        break;
                                    case 2437505:
                                        obj2 = obj3;
                                        if (str3.equals(obj2)) {
                                            b4 = 4;
                                        }
                                        break;
                                    case 572132464:
                                        if (str3.equals("OUID_STATUS")) {
                                            b4 = 5;
                                            break;
                                        }
                                    default:
                                        obj2 = obj3;
                                        break;
                                }
                                switch (b4) {
                                    case 0:
                                    case 3:
                                        j2 = 259200000;
                                        break;
                                    case 1:
                                        j2 = 604800000;
                                        break;
                                    case 2:
                                        j2 = 86400000;
                                        break;
                                    case 4:
                                    case 5:
                                        j2 = 7200000;
                                        break;
                                    default:
                                        j2 = 0;
                                        break;
                                }
                                if (jAbs <= j2) {
                                    it3 = it;
                                }
                                str4 = gVar2.f9354a;
                                if (str4 == null) {
                                    arrayList3.add(str3);
                                }
                                it = it3;
                                obj3 = obj2;
                            }
                            gh.a.f9339a.execute(new ab.f(this, 4, context, arrayList2));
                            str4 = gVar2.f9354a;
                        } catch (Exception e17) {
                            e = e17;
                            StringBuilder sb2 = new StringBuilder("1095: ");
                            if (e.getMessage() != null) {
                                localizedMessage = e.getMessage();
                            } else {
                                localizedMessage = e.getLocalizedMessage();
                            }
                            sb2.append(localizedMessage);
                            Log.e("IDHelper", sb2.toString());
                            str4 = null;
                        }
                        arrayList2 = new ArrayList();
                        arrayList2.add(str3);
                        it3 = it;
                    } catch (Exception e18) {
                        e = e18;
                        it3 = it;
                        StringBuilder sb3 = new StringBuilder("1095: ");
                        if (e.getMessage() != null) {
                            localizedMessage = e.getMessage();
                        } else {
                            localizedMessage = e.getLocalizedMessage();
                        }
                        sb3.append(localizedMessage);
                        Log.e("IDHelper", sb3.toString());
                        str4 = null;
                        if (str4 == null) {
                            arrayList3.add(str3);
                        }
                        it = it3;
                        obj3 = obj2;
                    }
                } catch (Exception e19) {
                    e = e19;
                    obj2 = obj3;
                }
                if (str4 == null) {
                    arrayList3.add(str3);
                }
                it = it3;
                obj3 = obj2;
            }
            str4 = null;
            if (str4 == null) {
                arrayList3.add(str3);
            }
            it = it3;
            obj3 = obj2;
        }
        obj = obj3;
        if (!arrayList3.isEmpty()) {
            j(context, arrayList3, false);
        }
        it2 = arrayList.iterator();
        while (it2.hasNext()) {
            str = (String) it2.next();
            gVar = (gh.g) concurrentHashMap.get(str);
            if (gVar != null) {
                if (str.equals(obj) || str.equals("OUID_STATUS")) {
                    concurrentHashMap.remove(str);
                }
                str2 = gVar.f9354a;
            } else if (str == "OUID_STATUS") {
                str2 = "FALSE";
            } else {
                str2 = "";
            }
            HashMap map6 = map;
            map6.put(str, str2);
            map = map6;
        }
        return map;
    }

    public void m() {
        a();
        IntentFilter intentFilterC = c();
        if (intentFilterC.countActions() == 0) {
            return;
        }
        if (((z) this.f376a) == null) {
            this.f376a = new z(this, 0);
        }
        ((f0) this.f377b).f436i.registerReceiver((z) this.f376a, intentFilterC);
    }

    public void n(Runnable runnable) {
        if (Looper.myLooper() != null && Looper.myLooper() != Looper.getMainLooper()) {
            throw new RuntimeException("Current thread is not origin thread!");
        }
        if (((Handler) this.f377b) == null) {
            HandlerThread handlerThread = (HandlerThread) this.f376a;
            if (handlerThread.getLooper() != null) {
                this.f377b = new Handler(handlerThread.getLooper());
            }
        }
        ((Handler) this.f377b).post(runnable);
    }

    public a0(w0 w0Var, androidx.core.os.b bVar) {
        this.f376a = w0Var;
        this.f377b = bVar;
    }

    public a0(f0 f0Var) {
        this.f377b = f0Var;
    }
}
