package androidx.appcompat.app;

import android.content.Context;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.Log;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes.dex */
public abstract class g0 implements d3.t {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static v5.d f306c;
    public static v5.d d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f307a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f308b;

    public g0(int i7) {
        switch (i7) {
            case 3:
                HandlerThread handlerThreadE = e();
                this.f307a = handlerThreadE;
                handlerThreadE.start();
                break;
            default:
                this.f307a = new ConcurrentHashMap();
                break;
        }
    }

    public static g0 d(int i7) {
        if (1 == i7) {
            if (d == null) {
                d = new v5.d(0);
            }
            return d;
        }
        if (f306c == null) {
            f306c = new v5.d(1);
        }
        return f306c;
    }

    public void a() {
        f0 f0Var = (f0) this.f307a;
        if (f0Var != null) {
            try {
                ((l0) this.f308b).f383i.unregisterReceiver(f0Var);
            } catch (IllegalArgumentException unused) {
            }
            this.f307a = null;
        }
    }

    public abstract IntentFilter b();

    public abstract int c();

    public abstract HandlerThread e();

    public abstract void f();

    public HashMap g(Context context, ArrayList arrayList) {
        return new HashMap();
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00a0  */
    public void h(Context context, String str, String str2) {
        db.h hVar;
        if (str2 == null) {
            return;
        }
        long jF = db.a.f(str) + System.currentTimeMillis();
        if (str.equals("GUID") || str.equals("APID") || !"".equals(str2)) {
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f307a;
            if (!concurrentHashMap.containsKey(str) || (hVar = (db.h) concurrentHashMap.get(str)) == null) {
                hVar = new db.h(str2, jF);
                concurrentHashMap.put(str, hVar);
            } else {
                hVar.f5526a = str2;
                hVar.f5527b = jF;
            }
            if (str.equals("OUID") || str.equals("OUID_STATUS")) {
                return;
            }
            try {
                byte b10 = 0;
                SharedPreferences.Editor editorEdit = context.getSharedPreferences("cache", 0).edit();
                int iHashCode = str.hashCode();
                if (iHashCode != 2015626) {
                    if (iHashCode != 2020431) {
                        if (iHashCode != 2109804) {
                            if (iHashCode == 2199177 && str.equals("GUID")) {
                                b10 = 1;
                            } else {
                                b10 = -1;
                            }
                        } else if (str.equals("DUID")) {
                            b10 = 3;
                        } else {
                            b10 = -1;
                        }
                    } else if (str.equals("AUID")) {
                        b10 = 2;
                    } else {
                        b10 = -1;
                    }
                } else if (!str.equals("APID")) {
                    b10 = -1;
                }
                if (b10 == 0) {
                    db.a.c(editorEdit, hVar, "APID", "APID_TIME", "APID_IV");
                } else if (b10 == 1) {
                    db.a.c(editorEdit, hVar, "GUID", "GUID_TIME", "GUID_IV");
                } else if (b10 == 2) {
                    editorEdit.putString("AUID", hVar.f5526a);
                    editorEdit.putLong("AUID_TIME", hVar.f5527b);
                } else if (b10 == 3) {
                    editorEdit.putString("DUID", hVar.f5526a);
                    editorEdit.putLong("DUID_TIME", hVar.f5527b);
                }
                editorEdit.apply();
            } catch (IllegalStateException e10) {
                com.bumptech.glide.d.t("1019", e10);
            } catch (Exception e11) {
                com.bumptech.glide.d.t("1063", e11);
            }
        }
    }

    public abstract void i(Context context, ArrayList arrayList, boolean z10);

    public boolean j(String str) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f307a;
        return !concurrentHashMap.isEmpty() && concurrentHashMap.containsKey(str);
    }

    public HashMap k(Context context, ArrayList arrayList) {
        String str;
        String str2;
        db.h hVar;
        HashMap mapG = g(context, arrayList);
        if (!arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f307a;
            int i7 = 0;
            if (concurrentHashMap.isEmpty()) {
                ThreadPoolExecutor threadPoolExecutor = db.a.f5509a;
                try {
                    SharedPreferences sharedPreferences = context.getSharedPreferences("cache", 0);
                    db.a.e(sharedPreferences, concurrentHashMap, "GUID", "GUID_TIME", "GUID_IV");
                    db.a.e(sharedPreferences, concurrentHashMap, "APID", "APID_TIME", "APID_IV");
                    db.a.d(sharedPreferences, concurrentHashMap, "DUID", "DUID_TIME");
                    db.a.d(sharedPreferences, concurrentHashMap, "AUID", "AUID_TIME");
                } catch (IllegalStateException e10) {
                    com.bumptech.glide.d.t("1020", e10);
                } catch (Exception e11) {
                    com.bumptech.glide.d.t("1064", e11);
                }
            }
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                int i11 = i10 + 1;
                String str3 = (String) arrayList.get(i10);
                if (!concurrentHashMap.containsKey(str3) || (hVar = (db.h) concurrentHashMap.get(str3)) == null) {
                    str2 = null;
                } else {
                    try {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        long j = hVar.f5527b;
                        if (!(jCurrentTimeMillis < j && Math.abs(j - jCurrentTimeMillis) <= db.a.f(str3))) {
                            ArrayList arrayList3 = new ArrayList();
                            arrayList3.add(str3);
                            db.a.f5509a.execute(new bb.a(this, context, arrayList3));
                        }
                        str2 = hVar.f5526a;
                    } catch (Exception e12) {
                        StringBuilder sb = new StringBuilder("1095: ");
                        sb.append(e12.getMessage() != null ? e12.getMessage() : e12.getLocalizedMessage());
                        Log.e("IDHelper", sb.toString());
                        str2 = null;
                    }
                }
                if (str2 == null) {
                    arrayList2.add(str3);
                }
                i10 = i11;
            }
            if (!arrayList2.isEmpty()) {
                i(context, arrayList2, false);
            }
            int size2 = arrayList.size();
            while (i7 < size2) {
                Object obj = arrayList.get(i7);
                i7++;
                String str4 = (String) obj;
                db.h hVar2 = (db.h) concurrentHashMap.get(str4);
                if (hVar2 == null) {
                    str = str4 == "OUID_STATUS" ? "FALSE" : "";
                } else {
                    if (str4.equals("OUID") || str4.equals("OUID_STATUS")) {
                        concurrentHashMap.remove(str4);
                    }
                    str = hVar2.f5526a;
                }
                mapG.put(str4, str);
            }
        }
        return mapG;
    }

    public boolean l(String str) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f307a;
        if (!concurrentHashMap.isEmpty() && concurrentHashMap.containsKey(str)) {
            try {
                db.h hVar = (db.h) concurrentHashMap.get(str);
                if (hVar != null) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    long j = hVar.f5527b;
                    if (jCurrentTimeMillis < j && Math.abs(j - jCurrentTimeMillis) <= db.a.f(str)) {
                        return true;
                    }
                }
            } catch (Exception e10) {
                StringBuilder sb = new StringBuilder("1094: ");
                sb.append(e10.getMessage() != null ? e10.getMessage() : e10.getLocalizedMessage());
                Log.e("IDHelper", sb.toString());
            }
        }
        return false;
    }

    public void m() {
        a();
        IntentFilter intentFilterB = b();
        if (intentFilterB.countActions() == 0) {
            return;
        }
        if (((f0) this.f307a) == null) {
            this.f307a = new f0(0, this);
        }
        ((l0) this.f308b).f383i.registerReceiver((f0) this.f307a, intentFilterB);
    }

    @Override // d3.t
    public d3.s n(d3.y yVar) {
        Class cls = (Class) this.f308b;
        return new e3.d((Context) this.f307a, yVar.a(File.class, cls), yVar.a(Uri.class, cls), cls);
    }

    public void o(Runnable runnable) {
        if (Looper.myLooper() != null && Looper.myLooper() != Looper.getMainLooper()) {
            throw new RuntimeException("Current thread is not origin thread!");
        }
        if (((Handler) this.f308b) == null) {
            HandlerThread handlerThread = (HandlerThread) this.f307a;
            if (handlerThread.getLooper() != null) {
                this.f308b = new Handler(handlerThread.getLooper());
            }
        }
        ((Handler) this.f308b).post(runnable);
    }

    public g0(Context context, Class cls) {
        this.f307a = context;
        this.f308b = cls;
    }

    public g0(l0 l0Var) {
        this.f308b = l0Var;
    }
}
