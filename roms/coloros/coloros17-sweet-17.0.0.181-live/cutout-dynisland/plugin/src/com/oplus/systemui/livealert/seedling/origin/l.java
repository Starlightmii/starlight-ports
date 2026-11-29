package com.oplus.systemui.livealert.seedling.origin;

import android.content.Context;
import android.os.Handler;
import android.os.SystemClock;
import android.util.ArrayMap;
import com.oplus.seedling.sdk.seedling.SeedlingUIData;
import com.oplus.systemui.plugins.livealert.lib.EntryType;
import com.oplus.systemui.plugins.livealert.lib.LiveAlertType;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import pantanal.app.bean.Entrance;
import pantanal.decision.ServiceInfo;

/* JADX INFO: loaded from: classes.dex */
public final class l extends AbstractC0018d {
    public final /* synthetic */ int i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l(Context context, Entrance entrance, InterfaceC0022h interfaceC0022h, int i) {
        super(context, entrance, interfaceC0022h);
        this.i = i;
    }

    public static void h(l lVar, v vVar, SeedlingUIData seedlingUIData) throws JSONException {
        super.f(vVar, seedlingUIData);
    }

    @Override // com.oplus.systemui.livealert.seedling.origin.AbstractC0018d
    public final Pair b(v info) {
        switch (this.i) {
            case 0:
                Intrinsics.checkNotNullParameter(info, "info");
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                Pair pair = new Pair(arrayList, arrayList2);
                if (info.e.getSupportCardSizes().contains(9)) {
                    arrayList.add(9);
                } else if (info.e.getSupportCardSizes().contains(8)) {
                    arrayList.add(8);
                }
                Triple tripleE = AbstractC0018d.e(EntryType.ENTRY_NOTIFICATION, false);
                ArrayMap arrayMap = new ArrayMap();
                arrayMap.put("entranceDrawBackground", 3);
                Boolean bool = Boolean.TRUE;
                arrayMap.put("entranceDrawRadiusAndStroke", bool);
                arrayMap.put("capsuleCoverCameraHole", bool);
                arrayMap.put("maskSensitiveInformation", bool);
                arrayMap.put("setEnableSlidingAbility", bool);
                if (tripleE != null) {
                    arrayMap.put("cornerType", tripleE.d());
                    arrayMap.put("cornerRadius", tripleE.e());
                    arrayMap.put("cornerWeight", tripleE.f());
                }
                arrayList2.add(arrayMap);
                return pair;
            default:
                Intrinsics.checkNotNullParameter(info, "info");
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                Pair pair2 = new Pair(arrayList3, arrayList4);
                boolean zContains = info.e.getSupportCardSizes().contains(7);
                boolean zContains2 = info.e.getSupportCardSizes().contains(9);
                if (info.i() == LiveAlertType.b) {
                    if (zContains) {
                        Triple tripleE2 = AbstractC0018d.e(EntryType.ENTRY_STATUS_BAR, true);
                        arrayList3.add(7);
                        ArrayMap arrayMap2 = new ArrayMap();
                        arrayMap2.put("capsuleCoverCameraHole", Boolean.TRUE);
                        arrayMap2.put("entranceDrawRadiusAndStroke", Boolean.FALSE);
                        arrayMap2.put("entranceDrawBackground", 0);
                        if (com.oplus.systemui.plugins.common.config.a.d()) {
                            arrayMap2.put("capsuleMinWidth", 164);
                            arrayMap2.put("capsuleMaxWidth", 296);
                        }
                        if (tripleE2 != null) {
                            arrayMap2.put("cornerType", tripleE2.d());
                            arrayMap2.put("cornerRadius", tripleE2.e());
                            arrayMap2.put("cornerWeight", tripleE2.f());
                        }
                        arrayList4.add(arrayMap2);
                    }
                    if (zContains2) {
                        Triple tripleE3 = AbstractC0018d.e(EntryType.ENTRY_STATUS_BAR, false);
                        arrayList3.add(9);
                        ArrayMap arrayMap3 = new ArrayMap();
                        arrayMap3.put("capsuleCoverCameraHole", Boolean.TRUE);
                        arrayMap3.put("entranceDrawRadiusAndStroke", Boolean.FALSE);
                        arrayMap3.put("entranceDrawBackground", 3);
                        if (tripleE3 != null) {
                            arrayMap3.put("cornerType", tripleE3.d());
                            arrayMap3.put("cornerRadius", tripleE3.e());
                            arrayMap3.put("cornerWeight", tripleE3.f());
                        }
                        arrayList4.add(arrayMap3);
                    }
                } else {
                    if (zContains) {
                        Triple tripleE4 = AbstractC0018d.e(EntryType.ENTRY_STATUS_BAR, true);
                        ArrayMap arrayMap4 = new ArrayMap();
                        Boolean bool2 = Boolean.TRUE;
                        arrayMap4.put("capsuleCoverCameraHole", bool2);
                        arrayMap4.put("entranceDrawBackground", 1);
                        arrayMap4.put("entranceDrawRadiusAndStroke", bool2);
                        if (tripleE4 != null) {
                            arrayMap4.put("cornerType", tripleE4.d());
                            arrayMap4.put("cornerRadius", tripleE4.e());
                            arrayMap4.put("cornerWeight", tripleE4.f());
                        }
                        if (com.oplus.systemui.plugins.common.config.a.d()) {
                            arrayMap4.put("capsuleMinWidth", 164);
                            arrayMap4.put("capsuleMaxWidth", 296);
                        }
                        arrayList3.add(7);
                        arrayList4.add(arrayMap4);
                    }
                    if (zContains2) {
                        Triple tripleE5 = AbstractC0018d.e(EntryType.ENTRY_STATUS_BAR, false);
                        arrayList3.add(9);
                        ArrayMap arrayMap5 = new ArrayMap();
                        arrayMap5.put("capsuleCoverCameraHole", Boolean.TRUE);
                        arrayMap5.put("entranceDrawRadiusAndStroke", Boolean.FALSE);
                        arrayMap5.put("entranceDrawBackground", 3);
                        if (tripleE5 != null) {
                            arrayMap5.put("cornerType", tripleE5.d());
                            arrayMap5.put("cornerRadius", tripleE5.e());
                            arrayMap5.put("cornerWeight", tripleE5.f());
                        }
                        arrayList4.add(arrayMap5);
                    }
                }
                return pair2;
        }
    }

    @Override // com.oplus.systemui.livealert.seedling.origin.AbstractC0018d
    public final G c(int i, ArrayList serviceInfo) {
        int i2;
        Object obj;
        v vVar;
        int i3;
        Object obj2;
        v vVar2;
        l lVar = this;
        int i4 = i;
        switch (lVar.i) {
            case 0:
                Intrinsics.checkNotNullParameter(serviceInfo, "serviceInfo");
                com.oplus.systemui.plugins.common.util.o.d("Notification", "NotificationDataManager", "create service data", null, 8);
                G g = new G(new ArrayList(), new LinkedHashMap());
                int size = serviceInfo.size();
                int i5 = 0;
                while (i5 < size) {
                    int i6 = i5 + 1;
                    ServiceInfo value = (ServiceInfo) serviceInfo.get(i5);
                    if (value.getSeedlingType() == 1) {
                        if (value.getForceRebuild()) {
                            vVar = null;
                            i2 = i6;
                        } else {
                            ArrayList arrayList = lVar.d.a;
                            int size2 = arrayList.size();
                            int i7 = 0;
                            while (true) {
                                if (i7 < size2) {
                                    obj = arrayList.get(i7);
                                    i7++;
                                    v vVar3 = (v) obj;
                                    if (Intrinsics.areEqual(vVar3.A, value.getServiceId()) && vVar3.b == i4) {
                                        i2 = i6;
                                        if (vVar3.B != value.getTimeStamp() || !Intrinsics.areEqual(vVar3.e.getServiceInstanceId(), value.getServiceInstanceId())) {
                                        }
                                    } else {
                                        i2 = i6;
                                    }
                                    i6 = i2;
                                } else {
                                    i2 = i6;
                                    obj = null;
                                }
                            }
                            vVar = (v) obj;
                        }
                        if (vVar == null) {
                            v vVar4 = new v(value, 16, i4, lVar, EntryType.ENTRY_NOTIFICATION);
                            com.heytap.log.core.bean.c cVar = com.oplus.systemui.plugins.common.track.k.g;
                            com.oplus.systemui.plugins.common.track.k kVarR = cVar.r();
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            String str = vVar4.C;
                            kVarR.j(str, "receiveDataTime", jCurrentTimeMillis);
                            cVar.r().j(str, "sendIntentTime", vVar4.B);
                            g.a(vVar4);
                        } else {
                            Intrinsics.checkNotNullParameter(value, "value");
                            vVar.e = value;
                            vVar.C();
                            g.a(vVar);
                        }
                    } else {
                        i2 = i6;
                    }
                    lVar = this;
                    i4 = i;
                    i5 = i2;
                }
                return g;
            default:
                Intrinsics.checkNotNullParameter(serviceInfo, "serviceInfo");
                com.oplus.systemui.plugins.common.util.o.d("StatusBar", "StatusBarDataManager", "create service data", null, 8);
                G g2 = new G(new ArrayList(), new LinkedHashMap());
                int size3 = serviceInfo.size();
                int i8 = 0;
                while (i8 < size3) {
                    int i9 = i8 + 1;
                    ServiceInfo value2 = (ServiceInfo) serviceInfo.get(i8);
                    if (value2.getForceRebuild()) {
                        vVar2 = null;
                        i3 = i9;
                    } else {
                        ArrayList arrayList2 = lVar.d.a;
                        int size4 = arrayList2.size();
                        int i10 = 0;
                        while (true) {
                            if (i10 < size4) {
                                obj2 = arrayList2.get(i10);
                                i10++;
                                v vVar5 = (v) obj2;
                                if (Intrinsics.areEqual(vVar5.A, value2.getServiceId()) && vVar5.b == i4) {
                                    i3 = i9;
                                    if (vVar5.B != value2.getTimeStamp() || !Intrinsics.areEqual(vVar5.e.getServiceInstanceId(), value2.getServiceInstanceId())) {
                                    }
                                } else {
                                    i3 = i9;
                                }
                                i9 = i3;
                            } else {
                                i3 = i9;
                                obj2 = null;
                            }
                        }
                        vVar2 = (v) obj2;
                    }
                    if (vVar2 == null) {
                        v seedlingDataModel = new v(value2, 8, i4, lVar, EntryType.ENTRY_STATUS_BAR);
                        Intrinsics.checkNotNullParameter(seedlingDataModel, "seedlingDataModel");
                        com.heytap.log.config.a aVar = new com.heytap.log.config.a();
                        aVar.a = seedlingDataModel;
                        aVar.b = new LinkedList();
                        aVar.c = new LinkedList();
                        aVar.d = EmptyList.b;
                        seedlingDataModel.L = aVar;
                        com.heytap.log.core.bean.c cVar2 = com.oplus.systemui.plugins.common.track.k.g;
                        com.oplus.systemui.plugins.common.track.k kVarR2 = cVar2.r();
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        String str2 = seedlingDataModel.C;
                        kVarR2.j(str2, "receiveDataTime", jCurrentTimeMillis2);
                        cVar2.r().j(str2, "sendIntentTime", seedlingDataModel.B);
                        g2.a(seedlingDataModel);
                    } else {
                        Intrinsics.checkNotNullParameter(value2, "value");
                        vVar2.e = value2;
                        vVar2.C();
                        g2.a(vVar2);
                    }
                    i8 = i3;
                }
                return g2;
        }
    }

    @Override // com.oplus.systemui.livealert.seedling.origin.AbstractC0018d
    public void f(v info, SeedlingUIData seedlingUIData) throws JSONException {
        switch (this.i) {
            case 1:
                Intrinsics.checkNotNullParameter(info, "info");
                com.heytap.log.config.a aVar = info.L;
                if (aVar == null) {
                    super.f(info, seedlingUIData);
                } else {
                    com.oplus.systemui.livealert.classic.origin.d dVar = new com.oplus.systemui.livealert.classic.origin.d(this, info, seedlingUIData, 5);
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    String str = ((v) aVar.a).C + "_" + jUptimeMillis;
                    com.oplus.systemui.plugins.common.util.o.t("StatusBar", "SeedlingViewStatusManager", "offerTask: " + str);
                    ((LinkedList) aVar.b).offer(str);
                    long j = ((long) 100) + jUptimeMillis;
                    D runnable = new D(aVar, str, j, dVar);
                    LinkedList linkedList = (LinkedList) aVar.c;
                    if (!linkedList.isEmpty()) {
                        linkedList.offer(runnable);
                    } else {
                        Handler handler = com.oplus.systemui.plugins.common.util.n.a;
                        Intrinsics.checkNotNullParameter(runnable, "runnable");
                        if (!com.oplus.systemui.plugins.common.util.n.a.postAtTime(runnable, j)) {
                            runnable.run();
                        } else {
                            linkedList.offer(runnable);
                        }
                    }
                }
                break;
            default:
                super.f(info, seedlingUIData);
                break;
        }
    }
}
