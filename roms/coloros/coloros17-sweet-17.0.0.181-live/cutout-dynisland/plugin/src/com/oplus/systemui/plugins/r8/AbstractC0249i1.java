package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.util.Log;
import android.view.MenuItem;
import com.oplus.systemui.plugins.shared.template.page.viewmodel.C0866b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadPoolExecutor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.i1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0249i1 {
    public Object a;
    public Object b;

    public AbstractC0249i1() {
        this.a = new ConcurrentHashMap();
    }

    public void c() {
        com.oplus.systemui.livealert.seedling.origin.q qVar = (com.oplus.systemui.livealert.seedling.origin.q) this.a;
        if (qVar != null) {
            try {
                ((LayoutInflaterFactory2C0332l1) this.b).f.unregisterReceiver(qVar);
            } catch (IllegalArgumentException unused) {
            }
            this.a = null;
        }
    }

    public abstract IntentFilter d();

    public abstract int e();

    public MenuItem f(MenuItem menuItem) {
        if (!(menuItem instanceof Zm)) {
            return menuItem;
        }
        Zm zm = (Zm) menuItem;
        if (((Xl) this.b) == null) {
            this.b = new Xl(0);
        }
        MenuItem menuItem2 = (MenuItem) ((Xl) this.b).get(zm);
        if (menuItem2 != null) {
            return menuItem2;
        }
        MenuItemC0291jg menuItemC0291jg = new MenuItemC0291jg((Context) this.a, zm);
        ((Xl) this.b).put(zm, menuItemC0291jg);
        return menuItemC0291jg;
    }

    public abstract C0294jj g();

    public abstract com.oplus.systemui.plugins.shared.template.section.viewmodel.p h(String str);

    public abstract Lm i();

    public abstract void j();

    public HashMap k(Context context, ArrayList arrayList) {
        String str;
        String str2;
        ArrayList arrayList2 = new ArrayList();
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.a;
        int i = 0;
        if (concurrentHashMap.isEmpty()) {
            ThreadPoolExecutor threadPoolExecutor = jr.a;
            try {
                SharedPreferences sharedPreferences = context.getSharedPreferences("cache", 0);
                jr.e(sharedPreferences, concurrentHashMap, "GUID", "GUID_TIME", "GUID_IV");
                jr.e(sharedPreferences, concurrentHashMap, "APID", "APID_TIME", "APID_IV");
                jr.d(sharedPreferences, concurrentHashMap, "DUID", "DUID_TIME");
                jr.d(sharedPreferences, concurrentHashMap, "AUID", "AUID_TIME");
                jr.d(sharedPreferences, concurrentHashMap, "OUID", "OUID_TIME");
                jr.d(sharedPreferences, concurrentHashMap, "OUID_STATUS", "OUID_STATUS_TIME");
            } catch (IllegalStateException e) {
                StringBuilder sb = new StringBuilder("1020:");
                sb.append(e.getMessage());
                Log.e("IDHelper", sb.toString() != null ? e.getMessage() : e.getLocalizedMessage());
            }
        }
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            String str3 = (String) obj;
            if (concurrentHashMap.containsKey(str3)) {
                vr vrVar = (vr) concurrentHashMap.get(str3);
                vrVar.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j = vrVar.b;
                if (jCurrentTimeMillis >= j || Math.abs(j - jCurrentTimeMillis) > jr.f(str3)) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(str3);
                    jr.a.execute(new Dh(this, context, arrayList3, 4));
                }
                str2 = vrVar.a;
            } else {
                str2 = null;
            }
            if (str2 == null) {
                arrayList2.add(str3);
            }
        }
        if (!arrayList2.isEmpty()) {
            m(context, arrayList2, false);
        }
        HashMap map = new HashMap();
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            String str4 = (String) obj2;
            vr vrVar2 = (vr) concurrentHashMap.get(str4);
            if (vrVar2 == null) {
                str = str4 == "OUID_STATUS" ? "FALSE" : "";
            } else {
                str = vrVar2.a;
            }
            map.put(str4, str);
        }
        return map;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:37:0x0092  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void l(Context context, String str, String str2) {
        vr vrVar;
        long jF = jr.f(str) + System.currentTimeMillis();
        if (str2 == null) {
            return;
        }
        if (str.equals("GUID") || str.equals("APID") || !"".equals(str2)) {
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.a;
            if (concurrentHashMap.containsKey(str)) {
                vrVar = (vr) concurrentHashMap.get(str);
                vrVar.a = str2;
                vrVar.b = jF;
            } else {
                vr vrVar2 = new vr(str2, jF);
                concurrentHashMap.put(str, vrVar2);
                vrVar = vrVar2;
            }
            try {
                byte b = 0;
                SharedPreferences.Editor editorEdit = context.getSharedPreferences("cache", 0).edit();
                switch (str.hashCode()) {
                    case 2015626:
                        if (!str.equals("APID")) {
                            b = -1;
                        }
                        break;
                    case 2020431:
                        if (!str.equals("AUID")) {
                            b = -1;
                        } else {
                            b = 2;
                        }
                        break;
                    case 2109804:
                        if (!str.equals("DUID")) {
                            b = -1;
                        } else {
                            b = 3;
                        }
                        break;
                    case 2199177:
                        if (!str.equals("GUID")) {
                            b = -1;
                        } else {
                            b = 1;
                        }
                        break;
                    case 2437505:
                        if (!str.equals("OUID")) {
                            b = -1;
                        } else {
                            b = 4;
                        }
                        break;
                    case 572132464:
                        if (!str.equals("OUID_STATUS")) {
                            b = -1;
                        } else {
                            b = 5;
                        }
                        break;
                    default:
                        b = -1;
                        break;
                }
                if (b == 0) {
                    jr.c(editorEdit, vrVar, "APID", "APID_TIME", "APID_IV");
                } else if (b == 1) {
                    jr.c(editorEdit, vrVar, "GUID", "GUID_TIME", "GUID_IV");
                } else if (b == 2) {
                    editorEdit.putString("AUID", vrVar.a);
                    editorEdit.putLong("AUID_TIME", vrVar.b);
                } else if (b == 3) {
                    editorEdit.putString("DUID", vrVar.a);
                    editorEdit.putLong("DUID_TIME", vrVar.b);
                } else if (b == 4) {
                    editorEdit.putString("OUID", vrVar.a);
                    editorEdit.putLong("OUID_TIME", vrVar.b);
                } else if (b == 5) {
                    editorEdit.putString("OUID_STATUS", vrVar.a);
                    editorEdit.putLong("OUID_STATUS_TIME", vrVar.b);
                }
                editorEdit.apply();
            } catch (IllegalStateException e) {
                StringBuilder sb = new StringBuilder("1019:");
                sb.append(e.getMessage());
                Log.e("IDHelper", sb.toString() != null ? e.getMessage() : e.getLocalizedMessage());
            }
        }
    }

    public abstract void m(Context context, ArrayList arrayList, boolean z);

    public boolean n(String str) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.a;
        return !concurrentHashMap.isEmpty() && concurrentHashMap.containsKey(str);
    }

    public boolean o(String str) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.a;
        if (concurrentHashMap.isEmpty() || !concurrentHashMap.containsKey(str)) {
            return false;
        }
        vr vrVar = (vr) concurrentHashMap.get(str);
        vrVar.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = vrVar.b;
        return jCurrentTimeMillis < j && Math.abs(j - jCurrentTimeMillis) <= jr.f(str);
    }

    public void p() {
        c();
        IntentFilter intentFilterD = d();
        if (intentFilterD.countActions() == 0) {
            return;
        }
        if (((com.oplus.systemui.livealert.seedling.origin.q) this.a) == null) {
            this.a = new com.oplus.systemui.livealert.seedling.origin.q(2, this);
        }
        ((LayoutInflaterFactory2C0332l1) this.b).f.registerReceiver((com.oplus.systemui.livealert.seedling.origin.q) this.a, intentFilterD);
    }

    public AbstractC0249i1(InterfaceC0172f8 coroutineScope, Lm configFlow) {
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(configFlow, "configFlow");
        this.a = kotlinx.coroutines.flow.c.f(new C0866b(configFlow, 0), coroutineScope, new kotlinx.coroutines.flow.o(), Boolean.valueOf(((com.oplus.systemui.plugins.shared.data.model.h) configFlow.getValue()).c));
        boolean z = false;
        kotlinx.coroutines.flow.c.f(new C0866b(configFlow, 1), coroutineScope, new kotlinx.coroutines.flow.o(), Boolean.valueOf(((com.oplus.systemui.plugins.shared.data.model.h) configFlow.getValue()).g && !((com.oplus.systemui.plugins.shared.data.model.h) configFlow.getValue()).i));
        C0866b c0866b = new C0866b(configFlow, 2);
        kotlinx.coroutines.flow.o oVar = new kotlinx.coroutines.flow.o();
        if (((com.oplus.systemui.plugins.shared.data.model.h) configFlow.getValue()).g && !((com.oplus.systemui.plugins.shared.data.model.h) configFlow.getValue()).i && ((com.oplus.systemui.plugins.shared.data.model.h) configFlow.getValue()).y) {
            z = true;
        }
        this.b = kotlinx.coroutines.flow.c.f(c0866b, coroutineScope, oVar, Boolean.valueOf(z));
    }

    public AbstractC0249i1(Context context) {
        this.a = context;
    }

    public AbstractC0249i1(LayoutInflaterFactory2C0332l1 layoutInflaterFactory2C0332l1) {
        this.b = layoutInflaterFactory2C0332l1;
    }
}
