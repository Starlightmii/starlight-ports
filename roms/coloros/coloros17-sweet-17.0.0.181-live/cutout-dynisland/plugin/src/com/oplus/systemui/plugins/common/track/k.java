package com.oplus.systemui.plugins.common.track;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.util.LruCache;
import com.oplus.drs.statistics.OplusTrack;
import com.oplus.pantanal.plugin.PluginFileUtilsKt;
import com.oplus.seedling.sdk.statistics.StatisticsTrackUtil;
import com.oplus.systemui.plugins.common.util.l;
import com.oplus.systemui.plugins.common.util.m;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.r8.H6;
import com.oplus.systemui.plugins.r8.L6;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes.dex */
public final class k {
    public static final com.heytap.log.core.bean.c g = new com.heytap.log.core.bean.c(17);
    public static volatile k h;
    public final Handler a;
    public final LinkedHashMap b;
    public final ConcurrentHashMap c;
    public final ConcurrentHashMap d;
    public final LinkedHashMap e;
    public final LinkedHashMap f;

    public k() {
        HandlerThread handlerThread = new HandlerThread("TrackManager", 1);
        handlerThread.start();
        this.a = new Handler(handlerThread.getLooper());
        this.b = new LinkedHashMap();
        this.c = new ConcurrentHashMap();
        this.d = new ConcurrentHashMap();
        new ConcurrentHashMap();
        this.e = new LinkedHashMap();
        this.f = new LinkedHashMap();
    }

    public final void a(Context context, String seedlingKey) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(seedlingKey, "seedlingKey");
        com.oplus.systemui.plugins.common.util.h hVar = (com.oplus.systemui.plugins.common.util.h) this.c.get(seedlingKey);
        if (hVar == null || hVar.l) {
            return;
        }
        e(context, seedlingKey);
    }

    public final void b(Function0 function0) {
        this.a.post(new c(function0, 0));
    }

    public final void c(final Context context, final int i, final String seedlingKey) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(seedlingKey, "seedlingKey");
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        b(new Function0() { // from class: com.oplus.systemui.plugins.common.track.i
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Object objPutIfAbsent;
                k kVar = this.b;
                kVar.getClass();
                StringBuilder sb = new StringBuilder();
                int i2 = i;
                sb.append(i2);
                sb.append(seedlingKey);
                String string = sb.toString();
                ConcurrentHashMap concurrentHashMap = kVar.d;
                Object hVar = concurrentHashMap.get(string);
                if (hVar == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(string, (hVar = new com.oplus.systemui.plugins.common.util.h()))) != null) {
                    hVar = objPutIfAbsent;
                }
                com.oplus.systemui.plugins.common.util.h hVar2 = (com.oplus.systemui.plugins.common.util.h) hVar;
                long j = jCurrentTimeMillis;
                long j2 = jElapsedRealtime;
                if (i2 == 1) {
                    hVar2.f = j;
                    hVar2.i = j2;
                } else if (i2 == 3) {
                    hVar2.g = j;
                    hVar2.j = j2;
                } else if (i2 == 4) {
                    hVar2.h = j;
                    hVar2.k = j2;
                } else if (i2 == 5) {
                    hVar2.m = j;
                    hVar2.n = j2;
                }
                LinkedHashMap linkedHashMap = kVar.f;
                if (linkedHashMap.get(string) != null) {
                    return Unit.a;
                }
                ArrayList arrayListT = H6.T(0L, 0L);
                Ref.LongRef longRef = new Ref.LongRef();
                longRef.element = j2;
                j jVar = new j(arrayListT, longRef);
                m.e.s(context).a(jVar);
                linkedHashMap.put(string, jVar);
                kVar.e.put(string, arrayListT);
                return Unit.a;
            }
        });
    }

    public final void d(final int i, final Context context, final String eventId, String seedlingKey, final String str) {
        Configuration configuration;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eventId, "eventId");
        Intrinsics.checkNotNullParameter(seedlingKey, "seedlingKey");
        com.oplus.systemui.plugins.livealert.lib.m mVar = (com.oplus.systemui.plugins.livealert.lib.m) this.b.get(seedlingKey);
        if (mVar != null) {
            final String strQ = mVar.q();
            final String strE = mVar.e();
            Resources resources = context.getResources();
            int i2 = 0;
            if (resources != null && (configuration = resources.getConfiguration()) != null && configuration.orientation == 2) {
                i2 = 1;
            }
            final int i3 = i2;
            o.d("Track", "TrackManager", "trackCollect, eventId: ".concat(eventId), null, 8);
            b(new Function0() { // from class: com.oplus.systemui.plugins.common.track.f
                /* JADX WARN: Code duplicated, block: B:69:0x0152  */
                /* JADX WARN: Code duplicated, block: B:72:0x0164  */
                /* JADX WARN: Code duplicated, block: B:75:0x017a  */
                /* JADX WARN: Code duplicated, block: B:76:0x017c  */
                /* JADX WARN: Code duplicated, block: B:79:0x019e  */
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i4;
                    String str2;
                    String str3;
                    String str4;
                    Context context2;
                    OplusTrack oplusTrack;
                    Object objA;
                    Throwable thA;
                    OplusTrack oplusTrack2;
                    Resources resources2;
                    Configuration configuration2;
                    String str5 = eventId;
                    boolean zAreEqual = Intrinsics.areEqual(str5, "seeding_statusbar_state");
                    String serviceId = strQ;
                    String str6 = strE;
                    int i5 = i;
                    String str7 = str;
                    int i6 = 0;
                    if (zAreEqual) {
                        SimpleDateFormat simpleDateFormat = com.oplus.systemui.plugins.common.util.i.a;
                        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
                        HashMap map = new HashMap();
                        map.put(StatisticsTrackUtil.KEY_SERVICE_ID, serviceId);
                        if (str6 == null) {
                            str6 = "";
                        }
                        map.put("businessName", str6);
                        map.put(StatisticsTrackUtil.KEY_STATE, String.valueOf(i5));
                        Context context3 = context;
                        if (context3 != null && (resources2 = context3.getResources()) != null && (configuration2 = resources2.getConfiguration()) != null && configuration2.orientation == 2) {
                            i6 = 1;
                        }
                        map.put("orientation", String.valueOf(i6));
                        if (str7 == null) {
                            str7 = "";
                        }
                        map.put("extra", str7);
                        o.d("Track", "SeedlingStatisticUtil", "collectCapsuleState: " + map, null, 8);
                        Context context4 = com.oplus.systemui.plugins.common.util.i.b;
                        if (context4 != null && (oplusTrack2 = com.oplus.systemui.plugins.common.util.i.c) != null) {
                            oplusTrack2.onCommon(context4, "20082", "seeding_statusbar_state", map);
                        }
                    } else if (Intrinsics.areEqual(str5, "seeding_statusbar_state_milestone")) {
                        SimpleDateFormat simpleDateFormat2 = com.oplus.systemui.plugins.common.util.i.a;
                        HashMap map2 = new HashMap();
                        if (serviceId == null) {
                            serviceId = "";
                        }
                        map2.put(StatisticsTrackUtil.KEY_SERVICE_ID, serviceId);
                        char[] cArr = com.oplus.systemui.plugins.common.util.g.a;
                        if (str6 == null || str6.length() == 0) {
                            i4 = i5;
                            str2 = str7;
                        } else {
                            LruCache lruCache = com.oplus.systemui.plugins.common.util.g.b;
                            Object obj = lruCache.get(str6);
                            CharSequence charSequence = (CharSequence) obj;
                            if (charSequence == null || charSequence.length() == 0) {
                                try {
                                    MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                                    if (messageDigest != null) {
                                        i4 = i5;
                                        try {
                                            Charset UTF_8 = StandardCharsets.UTF_8;
                                            str2 = str7;
                                            try {
                                                Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
                                                byte[] bytes = str6.getBytes(UTF_8);
                                                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                                                byte[] bArrDigest = messageDigest.digest(bytes);
                                                if (bArrDigest != null) {
                                                    if (!(bArrDigest.length == 0)) {
                                                        char[] cArr2 = new char[bArrDigest.length * 2];
                                                        int i7 = 0;
                                                        for (int length = bArrDigest.length; i7 < length; length = length) {
                                                            int i8 = i7;
                                                            byte b = bArrDigest[i8];
                                                            int i9 = i8 * 2;
                                                            char[] cArr3 = com.oplus.systemui.plugins.common.util.g.a;
                                                            cArr2[i9] = cArr3[(b & 255) >>> 4];
                                                            cArr2[i9 + 1] = cArr3[b & 15];
                                                            i7 = i8 + 1;
                                                        }
                                                        String str8 = new String(cArr2);
                                                        lruCache.put(str6, str8);
                                                        str3 = str8;
                                                    }
                                                }
                                                objA = Unit.a;
                                            } catch (Throwable th) {
                                                th = th;
                                                objA = kotlin.b.a(th);
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            str2 = str7;
                                            objA = kotlin.b.a(th);
                                            thA = Result.a(objA);
                                            if (thA != null) {
                                                com.heytap.log.a.q(8, "getSHA256Hash failed ", thA.getMessage(), "Capsule", "SHA256Util");
                                            }
                                            str3 = null;
                                            if (str3 == null) {
                                                str3 = "";
                                            }
                                            map2.put("businessName", str3);
                                            map2.put(StatisticsTrackUtil.KEY_STATE, String.valueOf(i4));
                                            map2.put("orientation", String.valueOf(i3));
                                            if (str2 == null) {
                                                str4 = "";
                                            } else {
                                                str4 = str2;
                                            }
                                            map2.put("extra", str4);
                                            map2.put("milestone", "");
                                            o.d("Track", "SeedlingStatisticUtil", "collectStatusBarStateMilestone: " + map2, null, 8);
                                            context2 = com.oplus.systemui.plugins.common.util.i.b;
                                            if (context2 != null) {
                                                oplusTrack.onCommon(context2, "20082", "seeding_statusbar_state_milestone", map2);
                                            }
                                            return Unit.a;
                                        }
                                    } else {
                                        i4 = i5;
                                        str2 = str7;
                                        objA = null;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    i4 = i5;
                                }
                                thA = Result.a(objA);
                                if (thA != null) {
                                    com.heytap.log.a.q(8, "getSHA256Hash failed ", thA.getMessage(), "Capsule", "SHA256Util");
                                }
                            } else {
                                str3 = (String) obj;
                                i4 = i5;
                                str2 = str7;
                            }
                            if (str3 == null) {
                                str3 = "";
                            }
                            map2.put("businessName", str3);
                            map2.put(StatisticsTrackUtil.KEY_STATE, String.valueOf(i4));
                            map2.put("orientation", String.valueOf(i3));
                            if (str2 == null) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            map2.put("extra", str4);
                            map2.put("milestone", "");
                            o.d("Track", "SeedlingStatisticUtil", "collectStatusBarStateMilestone: " + map2, null, 8);
                            context2 = com.oplus.systemui.plugins.common.util.i.b;
                            if (context2 != null && (oplusTrack = com.oplus.systemui.plugins.common.util.i.c) != null) {
                                oplusTrack.onCommon(context2, "20082", "seeding_statusbar_state_milestone", map2);
                            }
                        }
                        str3 = null;
                        if (str3 == null) {
                            str3 = "";
                        }
                        map2.put("businessName", str3);
                        map2.put(StatisticsTrackUtil.KEY_STATE, String.valueOf(i4));
                        map2.put("orientation", String.valueOf(i3));
                        if (str2 == null) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        map2.put("extra", str4);
                        map2.put("milestone", "");
                        o.d("Track", "SeedlingStatisticUtil", "collectStatusBarStateMilestone: " + map2, null, 8);
                        context2 = com.oplus.systemui.plugins.common.util.i.b;
                        if (context2 != null) {
                            oplusTrack.onCommon(context2, "20082", "seeding_statusbar_state_milestone", map2);
                        }
                    }
                    return Unit.a;
                }
            });
        }
    }

    public final void e(Context context, String seedlingKey) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter("seeding_create", "eventId");
        Intrinsics.checkNotNullParameter(seedlingKey, "seedlingKey");
        com.oplus.systemui.plugins.livealert.lib.m mVar = (com.oplus.systemui.plugins.livealert.lib.m) this.b.get(seedlingKey);
        if (mVar != null) {
            b(new d(this, seedlingKey, mVar, context, mVar.q()));
        }
    }

    public final void f(Context context, String from, String to, List fromServiceIdList, List toServiceIdList) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter("capsule_card_replace", "eventId");
        Intrinsics.checkNotNullParameter(fromServiceIdList, "fromServiceIdList");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(toServiceIdList, "toServiceIdList");
        Intrinsics.checkNotNullParameter(to, "to");
        b(new d(context, from, to, fromServiceIdList, toServiceIdList));
    }

    public final void g(final Context context, String seedlingKey, final ArrayList serviceIds, final boolean z, final int i, final String str, final boolean z2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter("seeding_action", "eventId");
        Intrinsics.checkNotNullParameter(seedlingKey, "seedlingKey");
        Intrinsics.checkNotNullParameter(serviceIds, "serviceIds");
        com.oplus.systemui.plugins.livealert.lib.m mVar = (com.oplus.systemui.plugins.livealert.lib.m) this.b.get(seedlingKey);
        if (mVar != null) {
            final String strQ = mVar.q();
            final long j = mVar.t().getLong("intentId", 0L);
            final String string = mVar.t().getString("policy", "");
            final int i2 = mVar.t().getInt("cardType", 0);
            final String strE = mVar.e();
            final int i3 = context.getResources().getConfiguration().orientation == 2 ? 1 : 0;
            b(new Function0(context, strQ, serviceIds, j, string, i2, z, strE, i, i3, str, z2) { // from class: com.oplus.systemui.plugins.common.track.e
                public final /* synthetic */ String b;
                public final /* synthetic */ ArrayList c;
                public final /* synthetic */ long d;
                public final /* synthetic */ String e;
                public final /* synthetic */ int f;
                public final /* synthetic */ boolean g;
                public final /* synthetic */ String h;
                public final /* synthetic */ int i;
                public final /* synthetic */ int j;
                public final /* synthetic */ String k;
                public final /* synthetic */ boolean l;

                {
                    this.b = strQ;
                    this.c = serviceIds;
                    this.d = j;
                    this.e = string;
                    this.f = i2;
                    this.g = z;
                    this.h = strE;
                    this.i = i;
                    this.j = i3;
                    this.k = str;
                    this.l = z2;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    OplusTrack oplusTrack;
                    if (Intrinsics.areEqual("seeding_action", "seeding_action")) {
                        String strG0 = L6.g0(this.c, ",", null, null, null, 62);
                        Long lValueOf = Long.valueOf(this.d);
                        Integer numValueOf = Integer.valueOf(this.f);
                        SimpleDateFormat simpleDateFormat = com.oplus.systemui.plugins.common.util.i.a;
                        HashMap map = new HashMap();
                        String str2 = this.b;
                        if (str2 == null) {
                            str2 = "";
                        }
                        map.put(StatisticsTrackUtil.KEY_SERVICE_ID, str2);
                        if (strG0 == null) {
                            strG0 = "";
                        }
                        map.put("serviceIds", strG0);
                        String str3 = this.h;
                        if (str3 == null) {
                            str3 = "";
                        }
                        map.put("businessName", str3);
                        map.put("action", String.valueOf(this.i));
                        String string2 = lValueOf.toString();
                        if (string2 == null) {
                            string2 = "";
                        }
                        map.put("intent_id", string2);
                        String str4 = this.e;
                        if (str4 == null) {
                            str4 = "";
                        }
                        map.put("policy", str4);
                        String string3 = numValueOf.toString();
                        if (string3 == null) {
                            string3 = "";
                        }
                        map.put("card_id", string3);
                        boolean z3 = this.g;
                        String str5 = PluginFileUtilsKt.VAL_FORCE_COPY_STATUS_ON;
                        map.put("is_notification", z3 ? "2" : PluginFileUtilsKt.VAL_FORCE_COPY_STATUS_ON);
                        map.put("orientation", String.valueOf(this.j));
                        String str6 = this.k;
                        map.put("extra", str6 != null ? str6 : "");
                        if (!this.l) {
                            str5 = "0";
                        }
                        map.put("isImmersive", str5);
                        o.d("Track", "SeedlingStatisticUtil", "collectCapsuleOperation. eventMap: " + map, null, 8);
                        Context context2 = com.oplus.systemui.plugins.common.util.i.b;
                        if (context2 != null && (oplusTrack = com.oplus.systemui.plugins.common.util.i.c) != null) {
                            oplusTrack.onCommon(context2, "20082", "seeding_action", map);
                        }
                    }
                    return Unit.a;
                }
            });
        }
    }

    public final void h(final Context context, final com.oplus.systemui.plugins.livealert.lib.m seedlingInfo, final int i, final boolean z, final String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(seedlingInfo, "seedlingInfo");
        final String str2 = i + seedlingInfo.getKey();
        LinkedHashMap linkedHashMap = this.f;
        l listener = (l) linkedHashMap.get(str2);
        if (listener != null) {
            m mVarS = m.e.s(context);
            Intrinsics.checkNotNullParameter(listener, "listener");
            mVarS.b.remove(listener);
        }
        LinkedHashMap linkedHashMap2 = this.e;
        final List list = (List) linkedHashMap2.get(str2);
        if (list == null) {
            return;
        }
        linkedHashMap2.remove(str2);
        b(new Function0() { // from class: com.oplus.systemui.plugins.common.track.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                long j;
                long j2;
                OplusTrack oplusTrack;
                k kVar = this.b;
                ConcurrentHashMap concurrentHashMap = kVar.d;
                String str3 = str2;
                com.oplus.systemui.plugins.common.util.h hVar = (com.oplus.systemui.plugins.common.util.h) concurrentHashMap.get(str3);
                if (hVar != null) {
                    int i2 = i;
                    long j3 = 0;
                    if (i2 == 1) {
                        j = hVar.i;
                    } else if (i2 == 3) {
                        j = hVar.j;
                    } else if (i2 != 4) {
                        j = i2 != 5 ? 0L : hVar.n;
                    } else {
                        j = hVar.k;
                    }
                    if (i2 == 1) {
                        j2 = hVar.f;
                    } else if (i2 == 3) {
                        j2 = hVar.g;
                    } else if (i2 != 4) {
                        j2 = i2 != 5 ? 0L : hVar.m;
                    } else {
                        j2 = hVar.h;
                    }
                    kVar.d.remove(str3);
                    long jElapsedRealtime = SystemClock.elapsedRealtime() - j;
                    List list2 = list;
                    int i3 = 0;
                    long jLongValue = (jElapsedRealtime - ((Number) list2.get(0)).longValue()) - ((Number) list2.get(1)).longValue();
                    if (((Number) list2.get(0)).longValue() == 0 && ((Number) list2.get(1)).longValue() == 0) {
                        list2.set(1, Long.valueOf(jElapsedRealtime));
                    } else {
                        m.e.s(context);
                        boolean z2 = m.g;
                        if (z2) {
                            list2.set(1, Long.valueOf(((Number) list2.get(1)).longValue() + jLongValue));
                        } else {
                            if (z2) {
                                throw new NoWhenBranchMatchedException();
                            }
                            list2.set(0, Long.valueOf(((Number) list2.get(0)).longValue() + jLongValue));
                        }
                    }
                    StringBuilder sbL = com.heytap.log.a.l(i2, "mapKey: ", str3, ", state:", ", showTime: ");
                    sbL.append(j2);
                    sbL.append(", keepTime: ");
                    sbL.append(jElapsedRealtime);
                    sbL.append(", screenOnOffList: ");
                    sbL.append(list2);
                    o.B("Track", "TrackManager", sbL.toString(), 8);
                    if (j2 <= 0 || jElapsedRealtime <= 400) {
                        o.B("Track", "TrackManager", "collectCapsuleCardKeepTime failed. showTime: " + j2 + ", keepTime: " + jElapsedRealtime, 8);
                        return Unit.a;
                    }
                    int i4 = 0;
                    for (Object obj : list2) {
                        int i5 = i4 + 1;
                        if (i4 < 0) {
                            H6.V();
                            throw null;
                        }
                        long jLongValue2 = ((Number) obj).longValue();
                        if (jLongValue2 > 400) {
                            com.oplus.systemui.plugins.livealert.lib.m mVar = seedlingInfo;
                            long j4 = mVar.t().getLong("intentId", j3);
                            String string = mVar.t().getString("policy", "");
                            int i6 = mVar.t().getInt("cardType", i3);
                            String serviceId = mVar.q();
                            String strE = mVar.e();
                            Long lValueOf = Long.valueOf(j4);
                            Integer numValueOf = Integer.valueOf(i6);
                            Map mapN = mVar.n();
                            Object obj2 = mapN != null ? mapN.get("service_from") : null;
                            Integer num = obj2 instanceof Integer ? (Integer) obj2 : null;
                            int iIntValue = num != null ? num.intValue() : 0;
                            SimpleDateFormat simpleDateFormat = com.oplus.systemui.plugins.common.util.i.a;
                            Intrinsics.checkNotNullParameter(serviceId, "serviceId");
                            HashMap map = new HashMap();
                            map.put(StatisticsTrackUtil.KEY_SERVICE_ID, serviceId);
                            map.put(StatisticsTrackUtil.KEY_STATE, String.valueOf(i2));
                            map.put("show_time", com.oplus.systemui.plugins.common.util.i.a.format(Long.valueOf(j2)));
                            map.put("keep_time", String.valueOf(jLongValue2));
                            map.put("from", String.valueOf(iIntValue));
                            map.put("businessName", strE == null ? "" : strE);
                            String string2 = lValueOf.toString();
                            if (string2 == null) {
                                string2 = "";
                            }
                            map.put("intent_id", string2);
                            if (string == null) {
                                string = "";
                            }
                            map.put("policy", string);
                            String string3 = numValueOf.toString();
                            if (string3 == null) {
                                string3 = "";
                            }
                            map.put("card_id", string3);
                            map.put("is_notification", z ? "2" : PluginFileUtilsKt.VAL_FORCE_COPY_STATUS_ON);
                            map.put("isScreenOn", String.valueOf(i4));
                            String str4 = str;
                            map.put("extra", str4 != null ? str4 : "");
                            o.d("Track", "SeedlingStatisticUtil", "collectCapsuleCardKeepTime capsule_card_keep: " + map, null, 8);
                            Context context2 = com.oplus.systemui.plugins.common.util.i.b;
                            if (context2 != null && (oplusTrack = com.oplus.systemui.plugins.common.util.i.c) != null) {
                                oplusTrack.onCommon(context2, "20082", "capsule_card_keep", map);
                            }
                        }
                        i4 = i5;
                        j3 = 0;
                        i3 = 0;
                    }
                }
                return Unit.a;
            }
        });
    }

    public final void i(final int i, final int i2, final Context context, final String serviceId, final String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        b(new Function0(i, i2, context, serviceId, str) { // from class: com.oplus.systemui.plugins.common.track.a
            public final /* synthetic */ int b;
            public final /* synthetic */ String c;
            public final /* synthetic */ int d;
            public final /* synthetic */ String e;

            {
                this.c = serviceId;
                this.e = str;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                OplusTrack oplusTrack;
                SimpleDateFormat simpleDateFormat = com.oplus.systemui.plugins.common.util.i.a;
                HashMap map = new HashMap();
                map.put("action", String.valueOf(this.b));
                String str2 = this.c;
                if (str2 == null) {
                    str2 = "";
                }
                map.put(StatisticsTrackUtil.KEY_SERVICE_ID, str2);
                map.put("from", String.valueOf(this.d));
                String str3 = this.e;
                map.put("extra", str3 != null ? str3 : "");
                o.d("Track", "SeedlingStatisticUtil", "collectConfigSeedling: " + map, null, 8);
                Context context2 = com.oplus.systemui.plugins.common.util.i.b;
                if (context2 != null && (oplusTrack = com.oplus.systemui.plugins.common.util.i.c) != null) {
                    oplusTrack.onCommon(context2, "20082", "config_seeding", map);
                }
                return Unit.a;
            }
        });
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void j(String seedlingKey, String timeKey, long j) {
        Object objPutIfAbsent;
        Object obj;
        com.oplus.systemui.plugins.common.util.h hVar;
        Intrinsics.checkNotNullParameter("seeding_create", "eventId");
        Intrinsics.checkNotNullParameter(seedlingKey, "seedlingKey");
        Intrinsics.checkNotNullParameter(timeKey, "timeKey");
        boolean zAreEqual = Intrinsics.areEqual("seeding_create", "seeding_create");
        ConcurrentHashMap concurrentHashMap = this.c;
        if (!zAreEqual) {
            if (Intrinsics.areEqual("seeding_create", "capsule_card_keep")) {
                Object hVar2 = concurrentHashMap.get(seedlingKey);
                if (hVar2 == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(seedlingKey, (hVar2 = new com.oplus.systemui.plugins.common.util.h()))) != null) {
                    hVar2 = objPutIfAbsent;
                }
                com.oplus.systemui.plugins.common.util.h hVar3 = (com.oplus.systemui.plugins.common.util.h) hVar2;
                switch (timeKey.hashCode()) {
                    case -1389554505:
                        if (timeKey.equals("capsuleShowTime")) {
                            hVar3.f = j;
                        }
                        break;
                    case 124955290:
                        if (timeKey.equals("cardShowTime")) {
                            hVar3.g = j;
                            break;
                        }
                        break;
                    case 969601100:
                        if (timeKey.equals("notificationCapsuleShowTime")) {
                            hVar3.m = j;
                            break;
                        }
                        break;
                    case 1861004661:
                        if (timeKey.equals("notificationShowTime")) {
                            hVar3.h = j;
                            break;
                        }
                        break;
                }
            }
            return;
        }
        Object obj2 = concurrentHashMap.get(seedlingKey);
        if (obj2 == null) {
            hVar = new com.oplus.systemui.plugins.common.util.h();
            hVar.l = false;
            Object objPutIfAbsent2 = concurrentHashMap.putIfAbsent(seedlingKey, hVar);
            if (objPutIfAbsent2 != null) {
                obj = obj2;
                obj = hVar;
                obj = objPutIfAbsent2;
            }
        }
        obj = obj2;
        obj = hVar;
        obj = obj2;
        com.oplus.systemui.plugins.common.util.h hVar4 = (com.oplus.systemui.plugins.common.util.h) obj;
        switch (timeKey.hashCode()) {
            case -2089088122:
                if (timeKey.equals("loadFinishTime")) {
                    hVar4.d = j;
                    break;
                }
                break;
            case -280672655:
                if (timeKey.equals("seedlingShowTime") && hVar4.e == 0) {
                    hVar4.e = j;
                }
                break;
            case -164958506:
                if (timeKey.equals("startSeedlingTime")) {
                    hVar4.c = j;
                    break;
                }
                break;
            case -14936678:
                if (timeKey.equals("receiveDataTime")) {
                    hVar4.b = j;
                    break;
                }
                break;
            case 427045169:
                if (timeKey.equals("sendIntentTime")) {
                    hVar4.a = j;
                    break;
                }
                break;
        }
    }
}
