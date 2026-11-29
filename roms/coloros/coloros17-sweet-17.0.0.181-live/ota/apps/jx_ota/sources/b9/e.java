package b9;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Base64;
import androidx.constraintlayout.motion.widget.g;
import com.allawn.cryptography.security.attestation.AttestationProperties;
import com.heytap.nearx.tangramconfig.net.IResponse;
import com.oplus.drs.core.db.service.ConfigPersistException;
import com.oplus.drs.core.db.service.i;
import com.oplus.drs.core.db.service.t;
import com.oplus.drs.core.net.request.ConfigQueryRequest;
import com.oplus.ota.opex.h;
import com.oppo.obus.common.configmetadata.core.entity.AreaConfig;
import com.oppo.obus.common.configmetadata.core.entity.common.MinCommonConfig;
import com.oppo.obus.common.configmetadata.core.entity.event.EventInfo;
import com.oppo.obus.common.configmetadata.core.entity.event.MinAppEventConfig;
import com.oppo.obus.common.configmetadata.core.entity.host.AppHost;
import com.oppo.obus.common.configmetadata.core.entity.host.MinHostConfig;
import com.oppo.obus.common.configmetadata.core.entity.sample.EventSample;
import com.oppo.obus.common.configmetadata.core.entity.sample.MinAppSampleConfig;
import h9.f;
import hd.q;
import hg.k;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.reflect.w;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f2623a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile boolean f2624b = false;
    public volatile boolean c = false;
    public volatile String d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile String f2625e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicBoolean f2626f = new AtomicBoolean(false);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public MinCommonConfig f2627g = new MinCommonConfig();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public MinHostConfig f2628h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final HashMap f2629i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final HashMap f2630j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final HashMap f2631k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final i f2632l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final t f2633m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final w8.b f2634n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final com.google.gson.b f2635o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final q f2636p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final g f2637q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final h f2638r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final HashMap f2639s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final HashMap f2640t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final HashMap f2641u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public d f2642v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final d9.b f2643w;
    public final Object x;

    public e(i iVar, t tVar) {
        HashMap map = new HashMap();
        this.f2629i = map;
        HashMap map2 = new HashMap();
        this.f2630j = map2;
        HashMap map3 = new HashMap();
        this.f2631k = map3;
        com.google.gson.b bVar = new com.google.gson.b();
        this.f2635o = bVar;
        com.oplus.drs.core.rt.c cVar = new com.oplus.drs.core.rt.c(2);
        this.f2639s = new HashMap();
        this.f2640t = new HashMap();
        this.f2641u = new HashMap();
        this.f2643w = new d9.b();
        this.x = new Object();
        this.f2632l = iVar;
        this.f2633m = tVar;
        w8.b bVarA = w8.b.a(q8.a.f12648b, "drs_app_storage");
        this.f2634n = bVarA;
        h hVar = x8.b.f13586f;
        this.f2638r = hVar;
        if (iVar != null) {
            hVar.f8061e = iVar;
        } else {
            hVar.getClass();
        }
        q qVar = new q();
        qVar.f9685b = iVar;
        qVar.c = bVarA;
        qVar.d = bVar;
        qVar.f9686e = cVar;
        qVar.f9687f = map;
        qVar.f9688g = map2;
        qVar.f9689h = map3;
        qVar.f9684a = "sample_snapshots_app_ids";
        qVar.f9690i = "sample_snapshots_item_";
        this.f2636p = qVar;
        ra.a aVar = new ra.a(this);
        g gVar = new g();
        gVar.f1008a = aVar;
        gVar.f1009b = qVar;
        gVar.c = cVar;
        gVar.d = map2;
        gVar.f1010e = bVarA;
        gVar.f1011f = bVar;
        gVar.f1012g = tVar;
        gVar.f1013h = hVar;
        this.f2637q = gVar;
    }

    public static int b(int i9) {
        if (i9 <= 0) {
            return 1;
        }
        return ((int) (i9 / 0.75f)) + 1;
    }

    public static void l() {
        try {
            ra.a aVar = x8.b.f13583a;
            if (aVar != null) {
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) ((w9.a) ((j8.b) aVar.f12797a).f10401b).f13533a;
                int size = concurrentHashMap.size();
                concurrentHashMap.clear();
                if (size > 0) {
                    v8.d.j("DomainHealth", "Config updated, reset all domain health status, count=" + size);
                }
                v8.d.j("ConfigService", "Domain config updated, reset domain health status");
            }
        } catch (Exception e3) {
            v8.d.k("ConfigService", "Failed to notify domain config updated: " + e3.getMessage());
        }
    }

    /* JADX WARN: Code duplicated, block: B:77:0x01d1  */
    public final void a() {
        Set<String> stringSet;
        String strC;
        Map map;
        String strC2 = this.f2634n.c("common_config", null);
        if (strC2 != null && !strC2.isEmpty()) {
            try {
                MinCommonConfig minCommonConfig = (MinCommonConfig) this.f2635o.c(strC2, MinCommonConfig.class);
                if (minCommonConfig != null) {
                    this.f2627g = minCommonConfig;
                } else {
                    v8.d.k("ConfigService", "loadCommonConfigFromSp parsed NULL, keep default commonConfig");
                }
            } catch (Exception e3) {
                v8.d.d(5, "ConfigService", "Failed to load CommonConfig from SP", e3);
            }
        }
        String string = k.r(k.w()).toString();
        i iVar = this.f2632l;
        iVar.getClass();
        f fVar = (f) i.h(new com.oplus.drs.core.db.service.d(iVar, string, 1));
        if (fVar != null) {
            if (fVar.f9614h == null) {
                v8.d.k("ConfigService", "Domain config loaded from DB has null area (legacy data), scheduling immediate compensatory config fetch");
                this.f2624b = true;
            }
            i iVar2 = this.f2632l;
            iVar2.getClass();
            List<f> list = (List) i.h(new com.oplus.drs.core.db.service.d(iVar2, string, 2));
            ArrayList arrayList = new ArrayList(list != null ? list.size() : 0);
            if (list != null) {
                for (f fVar2 : list) {
                    if (fVar2.f9610b != null) {
                        AppHost appHost = new AppHost();
                        appHost.setAppId(fVar2.f9610b);
                        appHost.setBizHost(fVar2.c);
                        appHost.setTechHost(fVar2.d);
                        arrayList.add(appHost);
                    }
                }
            }
            MinHostConfig minHostConfig = new MinHostConfig();
            minHostConfig.setV(Integer.valueOf(fVar.f9611e));
            minHostConfig.setBizHost(fVar.c);
            minHostConfig.setTechHost(fVar.d);
            minHostConfig.setApp(arrayList);
            this.f2628h = minHostConfig;
            this.f2625e = string;
        }
        i iVar3 = this.f2632l;
        iVar3.getClass();
        Map mapEmptyMap = (Map) i.h(new com.oplus.drs.core.db.service.f(iVar3, 0));
        if (mapEmptyMap == null) {
            mapEmptyMap = Collections.emptyMap();
        }
        if (mapEmptyMap == null || mapEmptyMap.isEmpty()) {
            v8.d.e("ConfigService", "No event versions found in database");
        } else {
            for (Map.Entry entry : mapEmptyMap.entrySet()) {
                String str = (String) entry.getKey();
                int iIntValue = ((Integer) entry.getValue()).intValue();
                HashMap map2 = this.f2629i;
                if (!map2.containsKey(str)) {
                    map2.put(str, new a9.a(iIntValue, null));
                }
            }
            v8.d.e("ConfigService", "Restored event versions for " + mapEmptyMap.size() + " appIds from database");
        }
        q qVar = this.f2636p;
        String str2 = qVar.f9684a;
        w8.b bVar = (w8.b) qVar.c;
        SharedPreferences sharedPreferences = bVar.f13530a.f13531a;
        if (sharedPreferences == null) {
            stringSet = null;
        } else {
            try {
                stringSet = sharedPreferences.getStringSet(str2, null);
            } catch (Throwable unused) {
                stringSet = null;
            }
        }
        com.google.gson.b bVar2 = (com.google.gson.b) qVar.d;
        if (stringSet == null || stringSet.isEmpty()) {
            strC = bVar.c("sample_snapshots", null);
            if (strC != null && !strC.isEmpty()) {
                try {
                    map = (Map) bVar2.d(strC, new a().f12770b);
                    if (map != null && !map.isEmpty()) {
                        qVar.u(map);
                        qVar.s(map, null);
                        bVar.g("sample_snapshots");
                        v8.d.e("ConfigService", "Restored sampleSnapshots from SP: " + ((HashMap) qVar.f9689h).size() + " entries");
                    }
                } catch (Exception e10) {
                    v8.d.d(5, "ConfigService", "Failed to load sampleSnapshots from SP", e10);
                }
            }
        } else {
            HashMap map3 = new HashMap(q.f(stringSet.size()));
            for (String str3 : stringSet) {
                if (!TextUtils.isEmpty(str3)) {
                    String strC3 = bVar.c(qVar.e(str3), null);
                    if (!TextUtils.isEmpty(strC3)) {
                        try {
                            c cVar = (c) bVar2.c(strC3, c.class);
                            if (cVar != null) {
                                map3.put(str3, cVar);
                            }
                        } catch (Exception e11) {
                            v8.d.d(5, "ConfigService", "Failed to parse sharded sampleSnapshot, appId=".concat(str3), e11);
                        }
                    }
                }
            }
            if (map3.isEmpty()) {
                strC = bVar.c("sample_snapshots", null);
                if (strC != null) {
                    map = (Map) bVar2.d(strC, new a().f12770b);
                    if (map != null) {
                        qVar.u(map);
                        qVar.s(map, null);
                        bVar.g("sample_snapshots");
                        v8.d.e("ConfigService", "Restored sampleSnapshots from SP: " + ((HashMap) qVar.f9689h).size() + " entries");
                    }
                }
            } else {
                qVar.u(map3);
                v8.d.e("ConfigService", "Restored sharded sampleSnapshots from SP: " + map3.size() + " entries");
            }
        }
        q qVar2 = this.f2636p;
        String strC4 = ((w8.b) qVar2.c).c("sample_versions", null);
        if (strC4 == null || strC4.isEmpty()) {
            return;
        }
        try {
            Map map4 = (Map) ((com.google.gson.b) qVar2.d).d(strC4, new b().f12770b);
            if (map4 == null || map4.isEmpty()) {
                return;
            }
            Iterator it = map4.entrySet().iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                HashMap map5 = (HashMap) qVar2.f9688g;
                if (!zHasNext) {
                    v8.d.e("ConfigService", "Restored sampleVersions from SP: " + map5.size() + " entries");
                    return;
                }
                Map.Entry entry2 = (Map.Entry) it.next();
                if (!map5.containsKey(entry2.getKey())) {
                    map5.put((String) entry2.getKey(), (Integer) entry2.getValue());
                }
            }
        } catch (Exception e12) {
            v8.d.d(5, "ConfigService", "Failed to load sampleVersions from SP", e12);
        }
    }

    public final void c(ArrayList arrayList) throws Exception {
        ArrayList<String> arrayList2 = new ArrayList(arrayList.size());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (this.f2638r.b(str)) {
                arrayList2.add(str);
            }
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        synchronized (this.x) {
            try {
                ArrayList arrayList3 = new ArrayList(arrayList2.size());
                for (String str2 : arrayList2) {
                    if (!this.f2643w.contains(str2)) {
                        arrayList3.add(str2);
                    }
                }
                this.f2643w.addAll(arrayList3);
                if (arrayList3.isEmpty()) {
                    return;
                }
                AreaConfig areaConfigE = x8.b.f13584b.e(ConfigQueryRequest.buildAppIdsRequest(arrayList3));
                if (areaConfigE != null) {
                    p(areaConfigE);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d() {
        MinHostConfig minHostConfig;
        MinCommonConfig minCommonConfig;
        if (this.f2623a.compareAndSet(false, true)) {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                long jB = this.f2634n.b("last_update_config_time", 0L);
                long jB2 = this.f2634n.b("last_failed_config_time", 0L);
                boolean z10 = this.f2628h == null && ((minCommonConfig = this.f2627g) == null || minCommonConfig.getV() == null);
                boolean z11 = this.f2624b || this.c || z10;
                boolean z12 = jCurrentTimeMillis - jB >= 86400000;
                boolean z13 = jB2 > jB && jCurrentTimeMillis - jB2 >= 3600000;
                if (z11) {
                    v8.d.k("ConfigService", "Bypassing 24h gate for forced config refresh, areaMigration=" + this.f2624b + ", regionSwitch=" + this.c + ", noConfig=" + z10);
                } else if (z13) {
                    v8.d.k("ConfigService", "Triggering config retry by failure backoff, lastFailedTime=" + jB2 + ", retryAfterMs=3600000");
                }
                if (jB2 <= jB ? z11 || z12 : z11 || z13) {
                    ArrayList arrayListI = i();
                    HashMap map = new HashMap(b(this.f2629i.size()));
                    for (Map.Entry entry : this.f2629i.entrySet()) {
                        map.put((String) entry.getKey(), Integer.valueOf(((a9.a) entry.getValue()).f173a));
                    }
                    HashMap map2 = new HashMap(b(this.f2630j.size()));
                    map2.putAll(this.f2630j);
                    MinCommonConfig minCommonConfig2 = this.f2627g;
                    x9.a aVarH = x8.b.f13584b.h(ConfigQueryRequest.buildIncrementalRequest(arrayListI, map, map2, (minCommonConfig2 == null || minCommonConfig2.getV() == null) ? 0 : this.f2627g.getV().intValue(), (this.c || (minHostConfig = this.f2628h) == null) ? 0 : minHostConfig.getV().intValue()));
                    AreaConfig areaConfig = aVarH.f13596b;
                    boolean z14 = areaConfig == null || areaConfig.getHost() == null || k.y(areaConfig.getHost());
                    if (areaConfig != null) {
                        p(areaConfig);
                    }
                    if (aVarH.f13595a == 200 && z14) {
                        this.f2624b = false;
                        this.c = false;
                        this.d = null;
                        w8.b bVar = this.f2634n;
                        bVar.e("last_update_config_time", jCurrentTimeMillis);
                        bVar.e("last_failed_config_time", 0L);
                    } else {
                        this.f2634n.e("last_failed_config_time", jCurrentTimeMillis);
                    }
                }
                this.f2623a.set(false);
            } catch (Throwable th) {
                try {
                    v8.d.d(5, "ConfigService", "checkUpdateConfig failed", th);
                    AtomicBoolean atomicBoolean = this.f2623a;
                    boolean z15 = false;
                } finally {
                    this.f2623a.set(false);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:111:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:429:0x0c2a  */
    public final ArrayList e(AreaConfig areaConfig) {
        HashSet hashSet;
        ArrayList<MinAppEventConfig> arrayList;
        nd.b bVar;
        c cVar;
        HashSet<String> hashSet2;
        HashSet hashSet3;
        HashSet hashSet4;
        ArrayList arrayList2;
        ArrayList arrayList3;
        HashSet hashSet5;
        HashMap map;
        i iVar;
        HashMap map2;
        ArrayList arrayList4;
        HashSet hashSet6;
        HashSet hashSet7;
        boolean z10;
        int i9 = 1;
        g gVar = this.f2637q;
        gVar.getClass();
        if (areaConfig == null) {
            return null;
        }
        if (areaConfig.getCommon() != null) {
            ra.a aVar = (ra.a) gVar.f1008a;
            MinCommonConfig common = areaConfig.getCommon();
            e eVar = (e) aVar.f12797a;
            eVar.getClass();
            v8.d.f("ConfigService", "Saving common config: " + common);
            if (common == null) {
                v8.d.k("ConfigService", "setCommonConfig ignored: commonConfig is null");
            } else {
                MinCommonConfig minCommonConfig = eVar.f2627g;
                if (minCommonConfig == null || minCommonConfig.getV() == null || !minCommonConfig.getV().equals(common.getV())) {
                    eVar.f2634n.f("common_config", eVar.f2635o.j(common));
                    eVar.f2627g = common;
                    if (minCommonConfig == null) {
                        Context context = q8.a.f12647a;
                        Random random = com.oplus.drs.core.schduler.d.f7536a;
                        if (context != null) {
                            Context applicationContext = context.getApplicationContext();
                            com.oplus.drs.core.schduler.c cVar2 = com.oplus.drs.core.schduler.d.d;
                            if (applicationContext == null) {
                                cVar2.getClass();
                            } else if (cVar2.f7530g.get()) {
                                cVar2.m(applicationContext, cVar2.c(applicationContext), "reschedule");
                            } else {
                                cVar2.l(applicationContext);
                            }
                            com.oplus.drs.core.schduler.c cVar3 = com.oplus.drs.core.schduler.d.f7538e;
                            if (applicationContext == null) {
                                cVar3.getClass();
                            } else if (cVar3.f7530g.get()) {
                                cVar3.m(applicationContext, cVar3.c(applicationContext), "reschedule");
                            } else {
                                cVar3.l(applicationContext);
                            }
                        }
                    } else {
                        int iIntValue = common.getDrsUploadPeriodMinutes().intValue();
                        int iIntValue2 = minCommonConfig.getDrsUploadPeriodMinutes().intValue();
                        int iIntValue3 = common.getDefaultObusUploadPeriodMinutes().intValue();
                        int iIntValue4 = minCommonConfig.getDefaultObusUploadPeriodMinutes().intValue();
                        int iIntValue5 = common.getPseudoPeriodMinutes().intValue();
                        int iIntValue6 = minCommonConfig.getPseudoPeriodMinutes().intValue();
                        if (iIntValue != iIntValue2 || iIntValue3 != iIntValue4 || iIntValue5 != iIntValue6) {
                            StringBuilder sbT = androidx.view.e.t("Upload period changed, triggering reschedule: drs=", iIntValue2, "->", iIntValue, ", obus=");
                            androidx.view.e.A(sbT, iIntValue4, "->", iIntValue3, ", pseudo=");
                            sbT.append(iIntValue6);
                            sbT.append("->");
                            sbT.append(iIntValue5);
                            v8.d.j("ConfigService", sbT.toString());
                            Context context2 = q8.a.f12647a;
                            Random random2 = com.oplus.drs.core.schduler.d.f7536a;
                            if (context2 != null) {
                                Context applicationContext2 = context2.getApplicationContext();
                                com.oplus.drs.core.schduler.c cVar4 = com.oplus.drs.core.schduler.d.d;
                                if (applicationContext2 == null) {
                                    cVar4.getClass();
                                } else if (cVar4.f7530g.get()) {
                                    cVar4.m(applicationContext2, cVar4.c(applicationContext2), "reschedule");
                                } else {
                                    cVar4.l(applicationContext2);
                                }
                                com.oplus.drs.core.schduler.c cVar5 = com.oplus.drs.core.schduler.d.f7538e;
                                if (applicationContext2 == null) {
                                    cVar5.getClass();
                                } else if (cVar5.f7530g.get()) {
                                    cVar5.m(applicationContext2, cVar5.c(applicationContext2), "reschedule");
                                } else {
                                    cVar5.l(applicationContext2);
                                }
                            }
                        }
                    }
                } else {
                    v8.d.e("ConfigService", "CommonConfig version unchanged (v=" + common.getV() + "), skip persistence");
                }
            }
        }
        if (areaConfig.getHost() != null) {
            ra.a aVar2 = (ra.a) gVar.f1008a;
            MinHostConfig host = areaConfig.getHost();
            e eVar2 = (e) aVar2.f12797a;
            eVar2.getClass();
            v8.d.f("ConfigService", "Saving domain config: " + host);
            if (k.y(host)) {
                String string = k.r(k.w()).toString();
                v8.d.f("ConfigService", "Saving domain config with area: " + string);
                i iVar2 = eVar2.f2632l;
                iVar2.getClass();
                f fVar = (f) i.h(new com.oplus.drs.core.db.service.d(iVar2, string, i9));
                if (fVar == null || fVar.f9611e != host.getV().intValue() || fVar.f9614h == null) {
                    v8.d.f("ConfigService", "Persisting domain config, reason: ".concat(fVar == null ? "no_record" : fVar.f9614h == null ? "area_null_migration" : "version_changed"));
                    ArrayList arrayList5 = new ArrayList();
                    if (k.y(host)) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        f fVar2 = new f();
                        fVar2.f9609a = "GLOBAL";
                        fVar2.f9610b = null;
                        fVar2.c = host.getBizHost();
                        fVar2.d = host.getTechHost();
                        fVar2.f9611e = host.getV().intValue();
                        fVar2.f9612f = 0;
                        fVar2.f9613g = jCurrentTimeMillis;
                        fVar2.f9614h = string;
                        arrayList5.add(fVar2);
                        if (host.getApp() != null && !host.getApp().isEmpty()) {
                            Iterator<AppHost> it = host.getApp().iterator();
                            while (it.hasNext()) {
                                AppHost next = it.next();
                                String appId = next != null ? next.getAppId() : null;
                                if (next == null || appId == null || k.x(appId) || k.x(next.getBizHost()) || k.x(next.getTechHost())) {
                                    v8.d.k("ConvertUtil", "drop invalid app host item");
                                } else {
                                    f fVar3 = new f();
                                    fVar3.f9609a = AttestationProperties.APP;
                                    fVar3.f9610b = String.valueOf(next.getAppId());
                                    fVar3.c = next.getBizHost();
                                    fVar3.d = next.getTechHost();
                                    fVar3.f9611e = host.getV().intValue();
                                    fVar3.f9612f = 0;
                                    fVar3.f9613g = jCurrentTimeMillis;
                                    fVar3.f9614h = string;
                                    arrayList5.add(fVar3);
                                }
                            }
                        }
                    } else {
                        v8.d.k("ConvertUtil", "skip host persist: invalid global host config");
                    }
                    if (arrayList5.isEmpty()) {
                        v8.d.k("ConfigService", "setDomainConfig ignored: no valid hosts to persist");
                    } else {
                        try {
                            i iVar3 = eVar2.f2632l;
                            iVar3.getClass();
                            Integer num = (Integer) i.i(new com.oplus.drs.core.db.service.a(2, iVar3, arrayList5));
                            if ((num == null ? 0 : num.intValue()) <= 0) {
                                v8.d.k("ConfigService", "setDomainConfig ignored: host persist returned 0");
                            } else {
                                eVar2.f2628h = host;
                                eVar2.f2624b = false;
                                eVar2.c = false;
                                eVar2.d = null;
                                eVar2.f2625e = string;
                                eVar2.f2640t.clear();
                                l();
                            }
                        } catch (ConfigPersistException e3) {
                            v8.d.d(5, "ConfigService", "setDomainConfig persist failed", e3);
                        }
                    }
                } else {
                    eVar2.f2628h = host;
                    eVar2.f2624b = false;
                    eVar2.c = false;
                    eVar2.d = null;
                    eVar2.f2625e = string;
                    eVar2.f2640t.clear();
                    l();
                }
            } else {
                v8.d.k("ConfigService", "setDomainConfig ignored: invalid global host config");
            }
        }
        q qVar = (q) gVar.f1009b;
        ArrayList<h9.d> arrayList6 = new ArrayList();
        HashSet hashSet8 = new HashSet();
        HashSet hashSet9 = new HashSet();
        HashSet hashSet10 = new HashSet();
        List<MinAppEventConfig> event = areaConfig.getEvent();
        com.oplus.drs.core.rt.c cVar6 = (com.oplus.drs.core.rt.c) qVar.f9686e;
        int size = event != null ? event.size() : 0;
        ArrayList arrayList7 = new ArrayList(size);
        HashSet hashSet11 = new HashSet(com.oplus.drs.core.rt.c.f(size));
        String str = "/";
        if (event != null) {
            int i10 = 0;
            while (i10 < event.size()) {
                MinAppEventConfig minAppEventConfig = event.get(i10);
                String appId2 = minAppEventConfig == null ? null : minAppEventConfig.getAppId();
                if (!TextUtils.isEmpty(appId2)) {
                    hashSet11.add(appId2);
                }
                StringBuilder sb2 = new StringBuilder("[");
                int i11 = i10 + 1;
                sb2.append(i11);
                sb2.append("/");
                sb2.append(event.size());
                sb2.append("] ");
                androidx.view.e.B(sb2, minAppEventConfig == null ? "null" : "appId=" + minAppEventConfig.getAppId() + ", v=" + minAppEventConfig.getV() + ", raw=" + minAppEventConfig, arrayList7);
                hashSet9 = hashSet9;
                i10 = i11;
                event = event;
            }
            hashSet = hashSet9;
        } else {
            hashSet = hashSet9;
        }
        cVar6.j("event_config", "Saving event rules", arrayList7, hashSet11.isEmpty() ? null : "appIds=" + hashSet11);
        List<MinAppSampleConfig> sample = areaConfig.getSample();
        int size2 = sample != null ? sample.size() : 0;
        ArrayList arrayList8 = new ArrayList(size2);
        HashSet hashSet12 = new HashSet(com.oplus.drs.core.rt.c.f(size2));
        if (sample != null) {
            int i12 = 0;
            while (i12 < sample.size()) {
                MinAppSampleConfig minAppSampleConfig = sample.get(i12);
                String appId3 = minAppSampleConfig == null ? null : minAppSampleConfig.getAppId();
                if (!TextUtils.isEmpty(appId3)) {
                    hashSet12.add(appId3);
                }
                StringBuilder sb3 = new StringBuilder("[");
                i12++;
                sb3.append(i12);
                sb3.append(str);
                String str2 = str;
                sb3.append(sample.size());
                sb3.append("] ");
                androidx.view.e.B(sb3, minAppSampleConfig == null ? "null" : "appId=" + minAppSampleConfig.getAppId() + ", v=" + minAppSampleConfig.getV() + ", raw=" + minAppSampleConfig, arrayList8);
                hashSet8 = hashSet8;
                str = str2;
                sample = sample;
            }
        }
        HashSet hashSet13 = hashSet8;
        cVar6.j("sample_config", "Saving sample rules", arrayList8, hashSet12.isEmpty() ? null : "appIds=" + hashSet12);
        List<MinAppEventConfig> event2 = areaConfig.getEvent();
        if (event2 == null || event2.isEmpty()) {
            arrayList = new ArrayList(0);
        } else {
            arrayList = new ArrayList(event2.size());
            for (MinAppEventConfig minAppEventConfig2 : event2) {
                if (minAppEventConfig2 == null || TextUtils.isEmpty(minAppEventConfig2.getAppId()) || minAppEventConfig2.getEvents() == null || minAppEventConfig2.getEvents().isEmpty()) {
                    v8.d.k("ConfigService", "drop invalid event config item: " + minAppEventConfig2);
                } else {
                    arrayList.add(minAppEventConfig2);
                }
            }
        }
        ArrayList<MinAppSampleConfig> arrayListK = qVar.k(areaConfig.getSample());
        if (arrayList.isEmpty() && arrayListK.isEmpty()) {
            hashSet3 = hashSet10;
            hashSet2 = hashSet;
        } else {
            if (arrayListK.isEmpty()) {
                bVar = new nd.b(0);
            } else {
                bVar = new nd.b(arrayListK.size());
                for (MinAppSampleConfig minAppSampleConfig2 : arrayListK) {
                    if (minAppSampleConfig2 == null || TextUtils.isEmpty(minAppSampleConfig2.getAppId())) {
                        cVar = null;
                    } else {
                        cVar = new c();
                        cVar.c = new HashMap(4);
                        cVar.f2619a = minAppSampleConfig2.getV().intValue();
                        Long sample2 = minAppSampleConfig2.getSample();
                        cVar.f2620b = sample2 != null ? sample2.intValue() : 100000;
                        System.currentTimeMillis();
                        Map<Integer, EventSample> events = minAppSampleConfig2.getEvents();
                        if (events != null) {
                            for (Map.Entry<Integer, EventSample> entry : events.entrySet()) {
                                Integer key = entry.getKey();
                                EventSample value = entry.getValue();
                                if (key != null && value != null && value.getCodes() != null) {
                                    for (Integer num2 : value.getCodes()) {
                                        if (num2 != null) {
                                            cVar.c.put(Long.valueOf(num2.longValue()), key);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    if (cVar != null) {
                        ((HashMap) bVar.f11912a).put(minAppSampleConfig2.getAppId(), cVar);
                    }
                }
            }
            HashSet hashSet14 = new HashSet(q.f(arrayList.size()));
            boolean zIsEmpty = arrayList.isEmpty();
            HashMap map3 = (HashMap) qVar.f9687f;
            if (!zIsEmpty) {
                for (MinAppEventConfig minAppEventConfig3 : arrayList) {
                    String appId4 = minAppEventConfig3.getAppId();
                    a9.a aVar3 = (a9.a) map3.get(appId4);
                    if (aVar3 != null) {
                        if (aVar3.f173a == minAppEventConfig3.getV().intValue()) {
                            hashSet14.add(appId4);
                        }
                    }
                }
            }
            if (!hashSet14.isEmpty()) {
                v8.d.e("ConfigService", "Skipping " + hashSet14.size() + " appIds with unchanged event version: " + hashSet14);
            }
            Iterator it2 = arrayList.iterator();
            while (true) {
                boolean zHasNext = it2.hasNext();
                i iVar4 = (i) qVar.f9685b;
                HashMap map4 = (HashMap) bVar.f11912a;
                if (!zHasNext) {
                    ArrayList<MinAppEventConfig> arrayList9 = arrayList;
                    HashSet hashSet15 = hashSet14;
                    HashMap map5 = map3;
                    hashSet2 = hashSet;
                    HashSet hashSet16 = hashSet13;
                    HashSet<String> hashSet17 = new HashSet(q.f(map4.size()));
                    hashSet17.addAll(map4.keySet());
                    if (!hashSet17.isEmpty()) {
                        hashSet17.removeAll(hashSet16);
                        if (!hashSet17.isEmpty()) {
                            ArrayList<h9.d> arrayList10 = new ArrayList(androidx.core.view.h.j(((com.oplus.nearx.track.internal.db.c) iVar4.f7424a.f1387a).getReadableDatabase(), hashSet17).values());
                            HashMap map6 = new HashMap(q.f(arrayList10.size()));
                            for (h9.d dVar : arrayList10) {
                                if (dVar != null && !TextUtils.isEmpty(dVar.f9597a)) {
                                    List arrayList11 = (List) map6.get(dVar.f9597a);
                                    if (arrayList11 == null) {
                                        arrayList11 = new ArrayList();
                                        map6.put(dVar.f9597a, arrayList11);
                                    }
                                    arrayList11.add(dVar);
                                }
                            }
                            for (String str3 : hashSet17) {
                                List list = (List) map6.get(str3);
                                if (list == null || list.isEmpty()) {
                                    hashSet4 = hashSet10;
                                    v8.d.k("ConfigService", "skip sample-only materialization: appId=" + str3 + " has no existing event rules, treat as protocol violation or no-op");
                                } else {
                                    qVar.c(str3, list, q.d(list), bVar);
                                    try {
                                        h9.e eVar3 = (h9.e) i.i(new com.oplus.drs.core.db.service.a(1, iVar4, list));
                                        if (eVar3 == null) {
                                            eVar3 = new h9.e();
                                        }
                                        arrayList6.addAll(eVar3.f9607a);
                                        iVar4.f(eVar3.f9607a);
                                        if (!eVar3.f9608b.contains(str3)) {
                                            ArrayList arrayList12 = eVar3.f9607a;
                                            if (arrayList12 != null && !TextUtils.isEmpty(str3)) {
                                                Iterator it3 = arrayList12.iterator();
                                                while (true) {
                                                    if (it3.hasNext()) {
                                                        h9.d dVar2 = (h9.d) it3.next();
                                                        if (dVar2 == null || !str3.equals(dVar2.f9597a)) {
                                                            hashSet10 = hashSet10;
                                                        } else {
                                                            hashSet4 = hashSet10;
                                                            try {
                                                                hashSet4.add(str3);
                                                                break;
                                                            } catch (ConfigPersistException e10) {
                                                                e = e10;
                                                                v8.d.d(5, "ConfigService", "applySampleOnlyUpdates failed, appId=" + str3, e);
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        } else if (map4.containsKey(str3)) {
                                            hashSet2.add(str3);
                                        }
                                        hashSet4 = hashSet10;
                                        break;
                                    } catch (ConfigPersistException e11) {
                                        e = e11;
                                        hashSet4 = hashSet10;
                                    }
                                }
                                hashSet10 = hashSet4;
                            }
                        }
                    }
                    hashSet3 = hashSet10;
                    HashSet hashSet18 = new HashSet(q.f(hashSet2.size()));
                    if (!map4.isEmpty() && !hashSet2.isEmpty()) {
                        HashMap map7 = (HashMap) qVar.f9689h;
                        HashMap map8 = new HashMap(q.f(map4.size() + map7.size()));
                        map8.putAll(map7);
                        for (String str4 : hashSet2) {
                            c cVar7 = (c) map4.get(str4);
                            if (cVar7 != null) {
                                map8.put(str4, cVar7);
                                hashSet18.add(str4);
                            }
                        }
                        if (!hashSet18.isEmpty()) {
                            try {
                                HashSet hashSet19 = new HashSet(q.f(map7.size()));
                                hashSet19.addAll(map7.keySet());
                                qVar.s(map8, hashSet19);
                                ((w8.b) qVar.c).g("sample_snapshots");
                                map7.clear();
                                map7.putAll(map8);
                            } catch (Exception e12) {
                                v8.d.d(5, "ConfigService", "commitAppliedSampleSnapshots failed", e12);
                                hashSet18.clear();
                            }
                        }
                    }
                    hashSet2.retainAll(hashSet18);
                    for (MinAppEventConfig minAppEventConfig4 : arrayList9) {
                        HashSet hashSet20 = hashSet15;
                        if (!hashSet20.contains(minAppEventConfig4.getAppId())) {
                            if (hashSet16.contains(minAppEventConfig4.getAppId())) {
                                String appId5 = minAppEventConfig4.getAppId();
                                minAppEventConfig4.getAppId();
                                map5.put(appId5, new a9.a(minAppEventConfig4.getV().intValue(), minAppEventConfig4.getPackages()));
                            } else {
                                v8.d.k("ConfigService", "skip eventInfos.put: appId=" + minAppEventConfig4.getAppId() + ", eventVersion=" + minAppEventConfig4.getV() + " not in appliedEventAppIds");
                            }
                        }
                        hashSet15 = hashSet20;
                    }
                    break;
                }
                MinAppEventConfig minAppEventConfig5 = (MinAppEventConfig) it2.next();
                if (!hashSet14.contains(minAppEventConfig5.getAppId())) {
                    String appId6 = minAppEventConfig5.getAppId();
                    List listE = iVar4.e(appId6);
                    HashMap mapD = q.d(listE);
                    if (minAppEventConfig5.getEvents() == null || minAppEventConfig5.getEvents().isEmpty()) {
                        arrayList2 = arrayList6;
                        arrayList3 = arrayList;
                        hashSet5 = hashSet14;
                        map = map3;
                        iVar = iVar4;
                        map2 = map4;
                        arrayList4 = new ArrayList();
                    } else {
                        arrayList4 = new ArrayList(minAppEventConfig5.getEvents().size());
                        HashMap map9 = map3;
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        map = map9;
                        String strValueOf = String.valueOf(minAppEventConfig5.getAppId());
                        for (EventInfo eventInfo : minAppEventConfig5.getEvents()) {
                            hashSet14 = hashSet14;
                            String group = eventInfo.getGroup();
                            arrayList = arrayList;
                            String name = eventInfo.getName();
                            map4 = map4;
                            iVar4 = iVar4;
                            long jIntValue = eventInfo.getCode().intValue();
                            if (group == null || name == null || jIntValue == 0) {
                                ArrayList arrayList13 = arrayList6;
                                MinAppEventConfig minAppEventConfig6 = minAppEventConfig5;
                                StringBuilder sbL = dc.a.l("skip invalid event: appId=", strValueOf, ", group=", group, ", id=");
                                sbL.append(name);
                                sbL.append(", code=");
                                sbL.append(jIntValue);
                                v8.d.k("ConvertUtil", sbL.toString());
                                minAppEventConfig5 = minAppEventConfig6;
                                arrayList6 = arrayList13;
                                jCurrentTimeMillis2 = jCurrentTimeMillis2;
                            } else {
                                if (jIntValue == 0) {
                                    throw new IllegalArgumentException("eventKeyLong cannot be 0");
                                }
                                ArrayList arrayList14 = arrayList6;
                                h9.d dVar3 = new h9.d();
                                dVar3.f9597a = strValueOf;
                                dVar3.c = group;
                                dVar3.d = name;
                                dVar3.f9598b = jIntValue;
                                dVar3.f9599e = eventInfo.getNetworkType().intValue();
                                dVar3.f9601g = eventInfo.getGrade().intValue();
                                dVar3.f9602h = eventInfo.getUploadType().intValue();
                                dVar3.f9603i = eventInfo.getStatus().intValue();
                                dVar3.f9605k = minAppEventConfig5.getV().intValue();
                                dVar3.f9606l = jCurrentTimeMillis2;
                                dVar3.f9604j = 100000;
                                dVar3.f9600f = 0;
                                arrayList4.add(dVar3);
                                arrayList6 = arrayList14;
                            }
                        }
                        arrayList2 = arrayList6;
                        arrayList3 = arrayList;
                        hashSet5 = hashSet14;
                        iVar = iVar4;
                        map2 = map4;
                    }
                    if (arrayList4.isEmpty()) {
                        v8.d.k("ConfigService", "skip event replace: empty converted rules, appId=" + appId6);
                        hashSet6 = hashSet;
                        hashSet7 = hashSet13;
                        arrayList6 = arrayList2;
                    } else {
                        qVar.c(appId6, arrayList4, mapD, bVar);
                        ArrayList arrayList15 = new ArrayList(arrayList4.size());
                        HashMap mapJ = q.J(listE);
                        for (Map.Entry entry2 : q.J(arrayList4).entrySet()) {
                            h9.d dVar4 = (h9.d) mapJ.get(entry2.getKey());
                            h9.d dVar5 = (h9.d) entry2.getValue();
                            if (dVar4 == null || !dVar4.equals(dVar5)) {
                                arrayList15.add(dVar5);
                            }
                        }
                        try {
                            i iVar5 = iVar;
                            i.i(new com.oplus.drs.core.db.service.e(iVar5, appId6, arrayList4));
                            arrayList6 = arrayList2;
                            try {
                                arrayList6.addAll(arrayList15);
                                hashSet7 = hashSet13;
                                try {
                                    hashSet7.add(appId6);
                                    if (map2.containsKey(appId6)) {
                                        hashSet6 = hashSet;
                                        try {
                                            hashSet6.add(appId6);
                                        } catch (ConfigPersistException e13) {
                                            e = e13;
                                            v8.d.d(5, "ConfigService", "applyEventReplace failed, appId=" + appId6, e);
                                        }
                                    } else {
                                        hashSet6 = hashSet;
                                    }
                                    iVar5.f(arrayList15);
                                } catch (ConfigPersistException e14) {
                                    e = e14;
                                    hashSet6 = hashSet;
                                }
                            } catch (ConfigPersistException e15) {
                                e = e15;
                                hashSet6 = hashSet;
                                hashSet7 = hashSet13;
                            }
                        } catch (ConfigPersistException e16) {
                            e = e16;
                            hashSet6 = hashSet;
                            hashSet7 = hashSet13;
                            arrayList6 = arrayList2;
                        }
                    }
                    hashSet13 = hashSet7;
                    hashSet = hashSet6;
                    it2 = it2;
                    map3 = map;
                    hashSet14 = hashSet5;
                    arrayList = arrayList3;
                }
            }
        }
        com.oplus.drs.core.rt.c cVar8 = (com.oplus.drs.core.rt.c) r19.c;
        int size3 = arrayList6.size();
        ArrayList<String> arrayList16 = new ArrayList(size3);
        HashSet hashSet21 = new HashSet(com.oplus.drs.core.rt.c.f(size3));
        for (int i13 = 0; i13 < arrayList6.size(); i13++) {
            h9.d dVar6 = (h9.d) arrayList6.get(i13);
            if (dVar6 == null) {
                StringBuilder sb4 = new StringBuilder("[");
                sb4.append(i13 + 1);
                sb4.append("/");
                sb4.append(arrayList6.size());
                androidx.view.e.B(sb4, "] null", arrayList16);
            } else {
                if (!TextUtils.isEmpty(dVar6.f9597a)) {
                    hashSet21.add(dVar6.f9597a);
                }
                StringBuilder sb5 = new StringBuilder("[");
                sb5.append(i13 + 1);
                sb5.append("/");
                sb5.append(arrayList6.size());
                sb5.append("] ");
                sb5.append("appId=" + dVar6.f9597a + ", eventKeyLong=" + dVar6.f9598b + ", eventGroup=" + dVar6.c + ", eventId=" + dVar6.d + ", uploadType=" + dVar6.f9602h + ", status=" + dVar6.f9603i + ", sampleRate=" + dVar6.f9604j + ", v=" + dVar6.f9605k);
                arrayList16.add(sb5.toString());
            }
        }
        String str5 = hashSet21.isEmpty() ? null : "appIds=" + hashSet21;
        int size4 = arrayList16.size();
        String strD = com.oplus.drs.core.rt.c.d(arrayList16);
        boolean zQ = cVar8.q("changed_rules", strD);
        StringBuilder sb6 = new StringBuilder("Saving config changedRules summary: count=");
        sb6.append(size4);
        sb6.append(", fingerprint=");
        sb6.append(strD);
        if (!TextUtils.isEmpty(str5)) {
            sb6.append(", ");
            sb6.append(str5);
        }
        if (zQ) {
            sb6.append(", duplicate=true");
        }
        String string2 = sb6.toString();
        String str6 = (String) cVar8.f7520b;
        v8.d.e(str6, string2);
        if (!zQ) {
            if (arrayList16.isEmpty()) {
                v8.d.e(str6, "Saving config changedRules details: empty");
            } else {
                for (String str7 : arrayList16) {
                    if (str7 == null) {
                        str7 = "null";
                    }
                    if (str7.length() <= 900) {
                        v8.d.e(str6, "Saving config changedRules: ".concat(str7));
                    } else {
                        int length = (str7.length() + 899) / IResponse.RESPONSE_CODE_UNKNOWN_HOST;
                        int i14 = 0;
                        while (i14 < length) {
                            int i15 = i14 * IResponse.RESPONSE_CODE_UNKNOWN_HOST;
                            int iMin = Math.min(str7.length(), i15 + IResponse.RESPONSE_CODE_UNKNOWN_HOST);
                            StringBuilder sb7 = new StringBuilder("Saving config changedRules (");
                            i14++;
                            sb7.append(i14);
                            sb7.append("/");
                            sb7.append(length);
                            sb7.append("): ");
                            sb7.append(str7.substring(i15, iMin));
                            v8.d.e(str6, sb7.toString());
                        }
                    }
                }
            }
        }
        if (arrayList6.isEmpty()) {
            z10 = false;
        } else {
            int size5 = arrayList6.size();
            HashSet<String> hashSet22 = new HashSet(size5 <= 0 ? 1 : ((int) (size5 / 0.75f)) + 1);
            for (h9.d dVar7 : arrayList6) {
                if (dVar7 != null && !TextUtils.isEmpty(dVar7.f9597a)) {
                    hashSet22.add(dVar7.f9597a);
                }
            }
            if (hashSet22.isEmpty()) {
                z10 = false;
            } else {
                h hVar = (h) r19.f1013h;
                hVar.getClass();
                if (hashSet22.isEmpty()) {
                    z10 = false;
                } else {
                    long jCurrentTimeMillis3 = System.currentTimeMillis();
                    synchronized (hVar.d) {
                        try {
                            for (String str8 : hashSet22) {
                                if (!TextUtils.isEmpty(str8)) {
                                    hVar.f8059a.remove(str8);
                                    ((w8.b) hVar.f8060b).g(str8 + "_first_seen_ms");
                                    ((ConcurrentHashMap) hVar.c).put(str8, new z8.d(false, 300000 + jCurrentTimeMillis3));
                                }
                            }
                            z10 = false;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    v8.d.j("NoConfigAppState", "clear no-config state and mark has-rules, appIds=" + hashSet22);
                }
            }
        }
        ArrayList<MinAppSampleConfig> arrayListK2 = ((q) r19.f1009b).k(areaConfig.getSample());
        if (!arrayListK2.isEmpty()) {
            for (MinAppSampleConfig minAppSampleConfig3 : arrayListK2) {
                String appId7 = minAppSampleConfig3.getAppId();
                if (hashSet2.contains(appId7)) {
                    Integer num3 = (Integer) ((HashMap) r19.d).get(appId7);
                    if (num3 == null || num3 != minAppSampleConfig3.getV()) {
                        ((HashMap) gVar.d).put(appId7, minAppSampleConfig3.getV());
                        z10 = true;
                    }
                } else {
                    v8.d.k("ConfigService", "skip sampleVersions.put: appId=" + appId7 + " sample snapshot or materialization not fully applied");
                }
            }
            if (z10) {
                r19.b();
            }
        }
        if (((t) r19.f1012g) != null && !arrayList6.isEmpty()) {
            ((t) r19.f1012g).j(arrayList6);
        }
        r19.a(arrayList6, hashSet3);
        return arrayList6;
    }

    public final AreaConfig f(String str) {
        MinAppEventConfig minAppEventConfig;
        ArrayList arrayList;
        MinAppSampleConfig minAppSampleConfig;
        v8.d.e("ConfigService", "Dumping config for appId: " + str);
        v8.d.f("ConfigService", "Current common config: " + this.f2627g);
        v8.d.f("ConfigService", "Current domain config: " + this.f2628h);
        a9.a aVar = (a9.a) this.f2629i.get(str);
        ArrayList arrayList2 = null;
        if (aVar != null) {
            minAppEventConfig = new MinAppEventConfig();
            minAppEventConfig.setAppId(str);
            minAppEventConfig.setV(Integer.valueOf(aVar.f173a));
            minAppEventConfig.setPackages(aVar.f174b);
            minAppEventConfig.setEvents(null);
        } else {
            minAppEventConfig = null;
        }
        if (minAppEventConfig != null) {
            arrayList = new ArrayList(1);
            arrayList.add(minAppEventConfig);
        } else {
            arrayList = null;
        }
        v8.d.e("ConfigService", "Event version for appId: " + arrayList);
        Integer num = (Integer) this.f2630j.get(str);
        if (num != null) {
            minAppSampleConfig = new MinAppSampleConfig();
            minAppSampleConfig.setAppId(str);
            minAppSampleConfig.setV(num);
            minAppSampleConfig.setSample(0L);
            minAppSampleConfig.setEvents(null);
        } else {
            minAppSampleConfig = null;
        }
        if (minAppSampleConfig != null) {
            arrayList2 = new ArrayList(1);
            arrayList2.add(minAppSampleConfig);
        }
        v8.d.e("ConfigService", "Sample version for appId: " + arrayList2);
        AreaConfig areaConfig = new AreaConfig();
        areaConfig.setCommon(this.f2627g);
        areaConfig.setEvent(arrayList);
        areaConfig.setHost(this.f2628h);
        areaConfig.setSample(arrayList2);
        return areaConfig;
    }

    public final x9.a g(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (this.f2632l.g(str)) {
                arrayList2.add(str);
            }
        }
        if (arrayList2.isEmpty()) {
            return null;
        }
        synchronized (this.x) {
            this.f2643w.addAll(arrayList2);
        }
        x9.a aVarH = x8.b.f13584b.h(ConfigQueryRequest.buildAppIdsRequest(arrayList2));
        AreaConfig areaConfig = aVarH.f13596b;
        if (areaConfig != null) {
            p(areaConfig);
        }
        return aVarH;
    }

    public final MinHostConfig h(String str) {
        k(str, null);
        if (this.f2628h == null) {
            i iVar = this.f2632l;
            iVar.getClass();
            f fVar = (f) i.h(new com.oplus.drs.core.db.service.d(iVar, str, 1));
            if (fVar == null) {
                v8.d.f("ConfigService", "No global domain config for area=" + str + " in DB");
                return null;
            }
            MinHostConfig minHostConfig = new MinHostConfig();
            minHostConfig.setApp(null);
            minHostConfig.setV(Integer.valueOf(fVar.f9611e));
            minHostConfig.setBizHost(fVar.c);
            minHostConfig.setTechHost(fVar.d);
            this.f2628h = minHostConfig;
            this.f2625e = str;
        }
        return this.f2628h;
    }

    public final ArrayList i() {
        t tVar = this.f2633m;
        if (!tVar.f7475f) {
            synchronized (tVar.f7474e) {
                try {
                    if (!tVar.f7475f) {
                        List list = (List) t.m(new com.oplus.drs.core.db.service.q(tVar, 0));
                        if (list != null) {
                            tVar.f7474e.addAll(list);
                        }
                        tVar.f7475f = true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return new ArrayList(tVar.f7474e);
    }

    public final int j(String str) {
        c cVar = (c) this.f2631k.get(str);
        if (cVar != null) {
            return cVar.f2619a;
        }
        Integer num = (Integer) this.f2630j.get(str);
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public final void k(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String str3 = this.f2625e;
        if (TextUtils.isEmpty(str3)) {
            this.f2625e = str;
            return;
        }
        if (str.equals(str3)) {
            return;
        }
        this.f2628h = null;
        this.f2640t.clear();
        this.f2625e = str;
        l();
        v8.d.k("ConfigService", "Host caches invalidated for area switch, currentArea=".concat(str));
        i iVar = this.f2632l;
        iVar.getClass();
        f fVar = (f) i.h(new com.oplus.drs.core.db.service.d(iVar, str, 1));
        if (fVar == null || !str.equals(fVar.f9614h)) {
            this.c = true;
            if (!TextUtils.isEmpty(str2)) {
                this.d = str2;
            }
            if (this.f2626f.compareAndSet(false, true)) {
                r8.e.f().submit(new a2.k(this, 12));
            } else {
                v8.d.e("ConfigService", "Immediate region-switch refresh already scheduled, currentArea=".concat(str));
            }
        }
    }

    public final void m() {
        try {
            String string = Settings.System.getString(q8.a.f12648b.getContentResolver(), "drs_debug_link");
            if (string == null || string.isEmpty()) {
                v8.d.j("ConfigService", "No valid debug link read from Settings.System");
                return;
            }
            if (!string.startsWith("drs://")) {
                try {
                    String str = new String(Base64.decode(string, 0));
                    try {
                        v8.d.j("ConfigService", "SUCCESS: Decoded debug link from Base64: ".concat(str));
                        string = str;
                    } catch (Exception unused) {
                        string = str;
                        v8.d.k("ConfigService", "Value in Settings is not drs:// and not valid Base64, using raw value");
                    }
                } catch (Exception unused2) {
                }
            }
            if (!string.startsWith("drs://")) {
                v8.d.k("ConfigService", "Invalid debug link format (no drs:// prefix): ".concat(string));
                return;
            }
            v8.d.j("ConfigService", "Starting to parse debug link...");
            a9.b bVarE = w.E(string);
            if (bVarE == null) {
                v8.d.i("ConfigService", "FAILED: Debug link parse failed: ".concat(string));
                return;
            }
            v8.d.j("ConfigService", "SUCCESS: Debug link parsed successfully!");
            v8.d.j("ConfigService", "Debug mode configuration: " + bVarE);
            q(bVarE);
            v8.d.j("ConfigService", "SUCCESS: Debug mode config written to cache, appId=".concat(bVarE.f175a));
        } catch (Throwable th) {
            v8.d.d(5, "ConfigService", "FAILED: readAndParseDebugSetting encountered unexpected exception", th);
        }
    }

    public final void n() {
        v8.d.j("ConfigService", "========== Start restoring debug mode from Settings.System ==========");
        m();
        if (this.f2642v == null) {
            try {
                this.f2642v = new d(this, new Handler(Looper.getMainLooper()), 0);
                q8.a.f12648b.getContentResolver().registerContentObserver(Settings.System.getUriFor("drs_debug_link"), false, this.f2642v);
                v8.d.j("ConfigService", "SUCCESS: Started observing Settings.System for drs_debug_link");
            } catch (Throwable th) {
                v8.d.d(5, "ConfigService", "FAILED: Failed to register ContentObserver for settings", th);
            }
        }
        v8.d.j("ConfigService", "========== restoreDebugModeFromSetting completed ==========");
    }

    public final void o(String str, String str2, String str3) {
        String str4;
        String str5;
        h9.a aVar = new h9.a(str, str2, str3);
        i iVar = this.f2632l;
        iVar.getClass();
        String str6 = aVar.f9568a;
        if (str6 != null) {
            String str7 = aVar.f9569b;
            ConcurrentHashMap concurrentHashMap = iVar.f7427f;
            if (str7 != null && !str7.isEmpty()) {
                if (str7.isEmpty()) {
                    str5 = str6;
                } else {
                    str5 = str6 + (char) 1 + str7;
                }
                concurrentHashMap.put(str5, aVar);
            }
            concurrentHashMap.put(str6, aVar);
            try {
                r8.e.i(new com.oplus.drs.core.db.service.a(3, iVar, aVar));
            } catch (Exception unused) {
            }
        }
        HashMap map = this.f2639s;
        if (str2 != null && !str2.isEmpty()) {
            if (str2.isEmpty()) {
                str4 = str;
            } else {
                str4 = str + (char) 1 + str2;
            }
            map.put(str4, aVar);
        }
        map.put(str, aVar);
    }

    public final void p(AreaConfig areaConfig) {
        if (areaConfig == null) {
            return;
        }
        String name = Thread.currentThread().getName();
        if (name != null && name.startsWith("DRS-Net-")) {
            e(areaConfig);
            return;
        }
        v8.d.k("ConfigService", "setConfig invoked off net thread (" + Thread.currentThread().getName() + "), dispatching to DRS-Net");
        try {
            ((ThreadPoolExecutor) r8.e.f()).execute(new a5.e(3, this, areaConfig));
        } catch (Throwable th) {
            v8.d.d(5, "ConfigService", "setConfig dispatch to net executor failed", th);
        }
    }

    public final void q(a9.b bVar) {
        String str = bVar.f175a;
        this.f2641u.put(str, bVar);
        try {
            Intent intent = new Intent("com.oplus.framework.network.drs.action.DEBUG_MODE_CHANGED");
            intent.putExtra("extra_debug_mode_app_id", str);
            intent.putExtra("extra_debug_mode_active", true);
            q8.a.f12647a.sendBroadcast(intent);
            v8.d.j("ConfigService", "notifyDebugModeChanged: appId=" + str + ", active=true");
        } catch (Throwable th) {
            v8.d.k("ConfigService", "notifyDebugModeChanged failed: " + th.getMessage());
        }
    }
}
