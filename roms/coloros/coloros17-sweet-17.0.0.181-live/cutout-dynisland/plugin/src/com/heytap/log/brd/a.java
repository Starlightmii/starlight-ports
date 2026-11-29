package com.heytap.log.brd;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import com.android.systemui.plugins.statusbar.SeedlingPlugin;
import com.heytap.log.Logger;
import com.heytap.log.collect.auto.d;
import com.heytap.log.log.h;
import com.heytap.log.strategy.e;
import com.heytap.log.util.c;
import com.heytap.log.util.f;
import com.heytap.log.util.g;
import com.oplus.seedling.sdk.statistics.StatisticsTrackUtil;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.r8.AbstractC0423o8;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.seedling.capsule.i;
import com.oplus.systemui.plugins.seedling.card.animation.s;
import com.oplus.systemui.plugins.seedling.card.animation.t;
import com.oplus.systemui.plugins.seedling.card.animation.u;
import com.oplus.systemui.plugins.seedling.card.animation.w;
import com.oplus.systemui.plugins.seedling.state.m;
import com.oplus.utrace.lib.ConstValuesKt;
import com.oplus.utrace.lib.HLogConst;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Runnable {
    public final /* synthetic */ int b;
    public Object c;
    public Object d;

    @Override // java.lang.Runnable
    public final void run() {
        ConcurrentHashMap concurrentHashMap;
        Logger logger = null;
        HashMap map = null;
        logger = null;
        logger = null;
        int i = 0;
        switch (this.b) {
            case 0:
                Intent intent = (Intent) this.d;
                if (intent != null) {
                    try {
                        String action = intent.getAction();
                        if (TextUtils.isEmpty(action)) {
                            return;
                        }
                        try {
                            Class.forName("com.heytap.log.kit.init.SalvageManager");
                            Log.d("HLog_KitBrdcast", "Kitcast can deal this action : " + action + " pkg : " + ((Context) this.c).getPackageName());
                            if (action.equals("com.heytap.log.brd.action.SYNC_HLOG_TASK")) {
                                String stringExtra = intent.getStringExtra("taskconfig");
                                if (TextUtils.isEmpty(stringExtra)) {
                                    return;
                                }
                                e.e(stringExtra);
                                return;
                            }
                            if (action.equalsIgnoreCase("com.heytap.log.brd.action.HLOG_FLUSH")) {
                                String stringExtra2 = intent.getStringExtra(HLogConst.KEY_BUSINESS);
                                if (TextUtils.isEmpty(stringExtra2)) {
                                    return;
                                }
                                e eVarH = e.h();
                                eVarH.getClass();
                                if (!TextUtils.isEmpty(stringExtra2) && (concurrentHashMap = eVarH.g) != null && concurrentHashMap.containsKey(stringExtra2)) {
                                    logger = (Logger) concurrentHashMap.get(stringExtra2);
                                }
                                if (logger != null) {
                                    logger.f(false);
                                }
                                Log.d("HLog_KitFlush", "ready to flush business : " + stringExtra2);
                                g.a(new com.heytap.log.flush.a(i, stringExtra2));
                                return;
                            }
                            if (action.equalsIgnoreCase("com.heytap.log.brd.action.HLOG_STRATEGY")) {
                                String stringExtra3 = intent.getStringExtra("kitconfig");
                                if (TextUtils.isEmpty(stringExtra3)) {
                                    return;
                                }
                                e.d("doSynKitStrategyConfig : " + stringExtra3);
                                try {
                                    if (!TextUtils.isEmpty(stringExtra3) && e.b() && e.c(stringExtra3) != null) {
                                        f.a().f("strategy_kit", stringExtra3);
                                    }
                                    break;
                                } catch (Throwable unused) {
                                }
                                e eVarH2 = e.h();
                                eVarH2.getClass();
                                eVarH2.a = e.q();
                                return;
                            }
                            return;
                        } catch (ClassNotFoundException e) {
                            Log.d("HLog_KitBrdcast", "Class not found: " + e.getMessage());
                            Log.d("HLog_KitBrdcast", "Kitcast onReceive can not deal this action : " + action);
                            return;
                        }
                    } catch (Throwable unused2) {
                        return;
                    }
                }
                return;
            case 1:
                HashMap map2 = new HashMap();
                map2.put("Model", Build.PRODUCT);
                map2.put("BrandOS_version", c.g());
                map2.put("SDK_version", Build.VERSION.RELEASE);
                map2.put("ROM_version", Build.DISPLAY);
                HashMap map3 = new HashMap();
                try {
                    Method method = Class.forName("android.os.Process").getMethod("readProcLines", String.class, String[].class, long[].class);
                    if (method != null) {
                        long[] jArr = new long[7];
                        jArr[0] = 30;
                        jArr[1] = -30;
                        String str = new String("/proc/meminfo");
                        String[] strArr = c.d;
                        method.invoke(null, str, strArr, jArr);
                        while (i < 7) {
                            map3.put(strArr[i], Long.valueOf(jArr[i]));
                            i++;
                        }
                    }
                    map = map3;
                } catch (ClassNotFoundException | IllegalAccessException | IllegalArgumentException | NoSuchMethodException | SecurityException | InvocationTargetException unused3) {
                }
                map2.put("RAMSize", String.valueOf(map.get("MemTotal:")));
                File dataDirectory = Environment.getDataDirectory();
                map2.put("InternalFreeSpace", String.valueOf((dataDirectory == null ? -1L : dataDirectory.getUsableSpace()) / ConstValuesKt.KB));
                Context context = (Context) this.c;
                map2.put("App_version", com.heytap.log.util.a.c(context));
                map2.put("App_versioncode", String.valueOf(com.heytap.log.util.a.b(context)));
                d dVar = (d) this.d;
                if (((com.oplus.systemui.plugins.baseservice.common.d) dVar.c) != null) {
                    com.heytap.log.collect.c cVar = new com.heytap.log.collect.c("BASE_INFO", "record_base_info", (byte) 4, null, map2);
                    h hVar = (h) dVar.d;
                    if (hVar != null) {
                        hVar.i(cVar);
                        return;
                    } else {
                        ((com.oplus.systemui.plugins.baseservice.common.d) dVar.c).B(cVar, 104);
                        return;
                    }
                }
                return;
            case 2:
                com.heytap.log.nx.http.a aVar = (com.heytap.log.nx.http.a) this.c;
                X509Certificate[] x509CertificateArr = (X509Certificate[]) this.d;
                String strV = com.heytap.log.strategy.f.v(x509CertificateArr[0]);
                if (TextUtils.isEmpty(strV) || !aVar.f.get()) {
                    return;
                }
                ConcurrentHashMap concurrentHashMap2 = aVar.c;
                if (concurrentHashMap2.containsKey(strV)) {
                    return;
                }
                StringBuilder sb = new StringBuilder();
                int length = x509CertificateArr.length;
                while (i < length) {
                    String lowerCase = x509CertificateArr[i].getIssuerDN().getName().toLowerCase();
                    HashMap map4 = aVar.d;
                    for (X509Certificate x509Certificate : map4.keySet()) {
                        if (lowerCase.equals(x509Certificate.getSubjectDN().getName().toLowerCase())) {
                            sb.append((String) map4.get(x509Certificate));
                            sb.append(";");
                        }
                        break;
                    }
                    i++;
                }
                String string = sb.toString();
                if (TextUtils.isEmpty(string)) {
                    return;
                }
                concurrentHashMap2.put(strV, string);
                return;
            case 3:
                Boolean bool = (Boolean) this.d;
                if (bool != null) {
                    boolean zBooleanValue = bool.booleanValue();
                    o.d("Capsule", "CapsulesRepository", AbstractC0517rj.j("NotifyCapsuleStateRunnable hasSystemService:", zBooleanValue), null, 8);
                    i iVarU = i.e.u((Context) this.c);
                    Bundle bundle = new Bundle();
                    bundle.putString(StatisticsTrackUtil.KEY_STATE, "hasCapsule");
                    bundle.putBoolean("has_system", zBooleanValue);
                    SeedlingPlugin.IStub iStub = iVarU.b;
                    if (iStub != null) {
                        iStub.call(bundle);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                ArrayList arrayList = (ArrayList) this.d;
                int size = arrayList.size();
                while (true) {
                    w wVar = (w) this.c;
                    if (i >= size) {
                        arrayList.clear();
                        wVar.g.remove(arrayList);
                        return;
                    }
                    Object obj = arrayList.get(i);
                    i++;
                    u uVar = (u) obj;
                    RecyclerView.ViewHolder viewHolder = uVar.a;
                    View view = viewHolder == null ? null : viewHolder.itemView;
                    RecyclerView.ViewHolder viewHolder2 = uVar.b;
                    View view2 = viewHolder2 != null ? viewHolder2.itemView : null;
                    ArrayList arrayList2 = wVar.k;
                    if (view != null) {
                        ViewPropertyAnimator duration = view.animate().setDuration(wVar.getChangeDuration());
                        arrayList2.add(uVar.a);
                        duration.translationX(uVar.e - uVar.c);
                        duration.translationY(uVar.f - uVar.d);
                        duration.alpha(0.0f).setListener(new s(wVar, uVar, duration, view)).start();
                    }
                    if (view2 != null) {
                        ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
                        arrayList2.add(uVar.b);
                        viewPropertyAnimatorAnimate.translationX(0.0f).translationY(0.0f).setDuration(wVar.getChangeDuration()).alpha(1.0f).setListener(new t(wVar, uVar, viewPropertyAnimatorAnimate, view2)).start();
                    }
                }
                break;
            case 5:
                com.oplus.systemui.plugins.seedling.state.c cVar2 = (com.oplus.systemui.plugins.seedling.state.c) this.c;
                synchronized (this) {
                    if (Intrinsics.areEqual((Pair) this.d, cVar2.c)) {
                        o.d("Base", "AppFrontManager", "ignore front app changed " + ((Pair) this.d), null, 8);
                        return;
                    }
                    o.d("Base", "AppFrontManager", "front App changed " + ((Pair) this.d), null, 8);
                    cVar2.c = (Pair) this.d;
                    Unit unit = Unit.a;
                    ((com.oplus.systemui.plugins.seedling.state.c) this.c).f(AbstractC0423o8.e(new Pair("SCENE", "FRONT_APP")));
                    return;
                }
            default:
                com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e eVar = m.f;
                m.j = ((AtomicInteger) this.d).get() >= 3;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
                com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e eVar2 = m.f;
                eVar2.C();
                o.t("Origin", "OSenseManager", "isMEMHighPressure oldState:" + atomicBoolean + " newState: " + m.h() + " isMEMHighPressure:" + m.j);
                boolean z = atomicBoolean.get();
                eVar2.C();
                if (z != m.h()) {
                    eVar2.C().g(111);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ a(int i, Object obj, Object obj2) {
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    public a(com.oplus.systemui.plugins.seedling.state.c cVar) {
        this.b = 5;
        this.c = cVar;
    }

    public a(b bVar, Intent intent, Context context) {
        this.b = 0;
        this.d = intent;
        this.c = context;
    }

    public a(d dVar, Context context) {
        this.b = 1;
        this.d = dVar;
        this.c = context;
    }

    public a(Context context) {
        this.b = 3;
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = context;
    }
}
