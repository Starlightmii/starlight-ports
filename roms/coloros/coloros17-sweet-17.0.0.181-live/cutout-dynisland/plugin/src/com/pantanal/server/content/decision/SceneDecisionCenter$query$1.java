package com.pantanal.server.content.decision;

import android.content.Context;
import com.oplus.systemui.plugins.r8.AbstractC0510rc;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.Hc;
import com.oplus.systemui.plugins.r8.I6;
import com.oplus.systemui.plugins.r8.InterfaceC0172f8;
import com.oplus.systemui.plugins.r8.InterfaceC0518rk;
import com.oplus.systemui.plugins.r8.L6;
import com.oplus.systemui.plugins.r8.Uo;
import com.oplus.systemui.plugins.r8.Ze;
import com.oplus.utrace.lib.PackageNames;
import com.oplus.utrace.sdk.UTraceContext;
import com.pantanal.server.content.recommendlist.SceneInfo;
import com.pantanal.server.content.recommendlist.ServiceInfo;
import com.pantanal.server.content.utils.UTraceUtils$ErrorType;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import pantanal.app.bean.CardViewInfoKt;

/* JADX INFO: loaded from: classes2.dex */
@DebugMetadata(c = "com.pantanal.server.content.decision.SceneDecisionCenter$query$1", f = "SceneDecisionCenter.kt", i = {}, l = {296}, m = "invokeSuspend", n = {}, s = {})
final class SceneDecisionCenter$query$1 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
    final /* synthetic */ Integer $entranceType;
    final /* synthetic */ UTraceContext $uTraceContext;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SceneDecisionCenter$query$1(UTraceContext uTraceContext, Integer num, Continuation continuation) {
        super(2, continuation);
        this.$uTraceContext = uTraceContext;
        this.$entranceType = num;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SceneDecisionCenter$query$1(this.$uTraceContext, this.$entranceType, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
        return ((SceneDecisionCenter$query$1) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x011a  */
    /* JADX WARN: Code duplicated, block: B:42:0x013b A[LOOP:0: B:40:0x0135->B:42:0x013b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:45:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:47:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:50:0x01c0 A[LOOP:1: B:48:0x01ba->B:50:0x01c0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:51:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:54:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:57:0x0203 A[LOOP:2: B:55:0x01fd->B:57:0x0203, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:58:0x0225  */
    /* JADX WARN: Code duplicated, block: B:59:0x022c  */
    /* JADX WARN: Code duplicated, block: B:61:0x0244  */
    /* JADX WARN: Code duplicated, block: B:74:0x0300  */
    /* JADX WARN: Code duplicated, block: B:77:0x0322  */
    /* JADX WARN: Code duplicated, block: B:90:0x03d9  */
    /* JADX WARN: Instruction removed from duplicated block: B:90:0x03d9, please report this as an issue */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        boolean zAreEqual;
        Object objA;
        Object obj2;
        List<ServiceInfo> listS0;
        JSONArray jSONArray;
        JSONArray jSONArray2;
        JSONArray jSONArray3;
        Integer num;
        int iIntValue;
        UTraceContext uTraceContext;
        int i;
        UTraceContext uTraceContext2;
        int i2 = 1;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.b.b(obj);
            b bVar = b.a;
            c cVarF = b.f();
            UTraceContext uTraceContext3 = this.$uTraceContext;
            cVarF.getClass();
            ArrayList arrayListB = c.b(uTraceContext3);
            Hc.v("SceneDecisionCenter", arrayListB, "query", "serviceInfoListFromUMS");
            if (arrayListB.isEmpty()) {
                try {
                    String packageName = com.pantanal.server.content.sdk.a.c.h().getPackageName();
                    Ze.a("SceneDecisionCenter", Intrinsics.stringPlus("isLauncherBreenoEntry: currentProcessName:", packageName));
                    zAreEqual = Intrinsics.areEqual(packageName, PackageNames.LAUNCHER);
                } catch (Exception e) {
                    Ze.c("SceneDecisionCenter", Intrinsics.stringPlus("isLauncherBreenoEntry: e.msg:", e.getMessage()));
                    zAreEqual = false;
                }
                if (zAreEqual) {
                    b bVar2 = b.a;
                    this.label = 1;
                    objA = b.a(bVar2, this);
                    if (objA == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                jSONArray = new JSONArray();
                jSONArray2 = new JSONArray();
                jSONArray3 = new JSONArray();
                for (ServiceInfo serviceInfo : listS0) {
                    jSONArray.put(serviceInfo.getServiceId());
                    jSONArray2.put(serviceInfo.getSceneId());
                    jSONArray3.put(serviceInfo.getServiceInstanceId());
                }
                Map mapJ = kotlin.collections.a.J(new Pair("service_id", jSONArray.toString()), new Pair("scene_id", jSONArray2.toString()), new Pair(CardViewInfoKt.OBSERVE_KEY_SERVICE_INSTANCE_ID, jSONArray3.toString()));
                Ze.e("SceneDecisionCenter", Intrinsics.stringPlus("scene query : ", mapJ));
                Uo.a(this.$uTraceContext, mapJ);
                b bVar3 = b.a;
                b.e().clear();
                b.e().addAll(listS0);
                num = this.$entranceType;
                if (num == null) {
                    uTraceContext2 = this.$uTraceContext;
                    if (b.c().isEmpty()) {
                        Ze.g("SceneDecisionCenter", "[notifyAllObservers] register entrance is null!");
                    } else {
                        for (Map.Entry entry : b.c().entrySet()) {
                            ((InterfaceC0518rk) entry.getValue()).onListChanged(b.g(((Number) entry.getKey()).intValue(), b.e(), false, uTraceContext2), uTraceContext2);
                        }
                    }
                    if (b.d().isEmpty()) {
                        Ze.g("SceneDecisionCenter", "[notifyAllObservers] multi instance register entrance is null!");
                    } else {
                        for (Map.Entry entry2 : b.d().entrySet()) {
                            ((InterfaceC0518rk) entry2.getValue()).onListChanged(b.g(((Number) entry2.getKey()).intValue(), b.e(), true, uTraceContext2), uTraceContext2);
                        }
                    }
                } else {
                    iIntValue = num.intValue();
                    uTraceContext = this.$uTraceContext;
                    String str = ", serviceList:";
                    if (!b.c().isEmpty() || b.c().get(num) == null) {
                        StringBuilder sb = new StringBuilder("[notifyObserversByEntranceType] entrance(");
                        i = iIntValue;
                        sb.append(i);
                        sb.append(") can not found!");
                        Ze.g("SceneDecisionCenter", sb.toString());
                    } else {
                        ArrayList arrayListH = b.h(iIntValue, b.e(), false, 12);
                        int size = arrayListH.size();
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj3 = arrayListH.get(i4);
                            i4 += i2;
                            SceneInfo sceneInfo = (SceneInfo) obj3;
                            StringBuilder sbL = AbstractC0517rj.l(iIntValue, "notifyObserversByEntrance(", "), sceneId:");
                            int i5 = iIntValue;
                            sbL.append(sceneInfo.getSceneId());
                            sbL.append(", serviceList size:");
                            sbL.append(sceneInfo.getServiceList().size());
                            sbL.append(", serviceList:");
                            List<ServiceInfo> serviceList = sceneInfo.getServiceList();
                            ArrayList arrayList = new ArrayList(I6.W(serviceList));
                            for (ServiceInfo serviceInfo2 : serviceList) {
                                arrayList.add(serviceInfo2.getSceneId() + '|' + serviceInfo2.getServiceId() + '|' + serviceInfo2.getSupportEntrance());
                                size = size;
                                i4 = i4;
                            }
                            sbL.append(arrayList);
                            Ze.b("SceneDecisionCenter", sbL.toString());
                            iIntValue = i5;
                            i2 = 1;
                        }
                        int i6 = iIntValue;
                        InterfaceC0518rk interfaceC0518rk = (InterfaceC0518rk) b.c().get(num);
                        if (interfaceC0518rk != null) {
                            interfaceC0518rk.onListChanged(arrayListH, uTraceContext);
                        }
                        i = i6;
                    }
                    if (!b.d().isEmpty() || b.d().get(num) == null) {
                        Ze.g("SceneDecisionCenter", "[notifyObserversByEntranceType] multi instance entrance(" + i + ") can not found!");
                        Uo.f(uTraceContext, UTraceUtils$ErrorType.d, com.heytap.log.a.e(i, "multi instance entrance(", ") can not found!"), 9310024);
                    } else {
                        int i7 = 1;
                        ArrayList arrayListH2 = b.h(i, b.e(), true, 8);
                        int size2 = arrayListH2.size();
                        int i8 = 0;
                        while (i8 < size2) {
                            Object obj4 = arrayListH2.get(i8);
                            int i9 = i8 + i7;
                            SceneInfo sceneInfo2 = (SceneInfo) obj4;
                            StringBuilder sbL2 = AbstractC0517rj.l(i, "notifyObserversByEntrance multi instance(", "), sceneId:");
                            sbL2.append(sceneInfo2.getSceneId());
                            sbL2.append(", serviceList size:");
                            sbL2.append(sceneInfo2.getServiceList().size());
                            sbL2.append(str);
                            List<ServiceInfo> serviceList2 = sceneInfo2.getServiceList();
                            ArrayList arrayList2 = new ArrayList(I6.W(serviceList2));
                            for (ServiceInfo serviceInfo3 : serviceList2) {
                                arrayList2.add(serviceInfo3.getSceneId() + '|' + serviceInfo3.getServiceId() + '|' + serviceInfo3.getSupportEntrance());
                                str = str;
                                i9 = i9;
                            }
                            sbL2.append(arrayList2);
                            Ze.b("SceneDecisionCenter", sbL2.toString());
                            i8 = i9;
                            i7 = 1;
                        }
                        InterfaceC0518rk interfaceC0518rk2 = (InterfaceC0518rk) b.d().get(num);
                        if (interfaceC0518rk2 != null) {
                            interfaceC0518rk2.onListChanged(arrayListH2, uTraceContext);
                        }
                    }
                }
                Uo.e(this.$uTraceContext);
                return Unit.a;
            }
            Ze.e("SceneDecisionCenter", "get decision from ums");
            int size3 = arrayListB.size();
            int i10 = 0;
            do {
                if (i10 >= size3) {
                    obj2 = null;
                    break;
                }
                obj2 = arrayListB.get(i10);
                i10++;
            } while (!Intrinsics.areEqual(((ServiceInfo) obj2).getServiceId(), "536877566"));
            listS0 = arrayListB;
            if (((ServiceInfo) obj2) != null) {
                Ze.e("SceneDecisionCenter", "call updateOsVersion if needed");
                b bVar4 = b.a;
                Context contextH = com.pantanal.server.content.sdk.a.c.h();
                String str2 = (String) AbstractC0510rc.g(contextH, "OS_SERVICE_TIME_VERSION", "");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(',');
                sb2.append(com.pantanal.server.content.utils.b.b());
                String string = sb2.toString();
                Ze.e("SceneDecisionCenter", "update os version");
                Ze.e("SceneDecisionCenter", Intrinsics.stringPlus("shouldUpdateVersion sp info:", str2));
                if (str2 == null || str2.length() == 0) {
                    Ze.e("SceneDecisionCenter", "shouldUpdateVersion store sp");
                    AbstractC0510rc.x(contextH, "OS_SERVICE_TIME_VERSION", string, 8);
                    listS0 = arrayListB;
                } else {
                    try {
                        listS0 = arrayListB;
                        if (Integer.parseInt((String) StringsKt.D(str2, new String[]{","}, 0, 6).get(1)) != com.pantanal.server.content.utils.b.b()) {
                            Ze.e("SceneDecisionCenter", "shouldUpdateVersion store sp");
                            AbstractC0510rc.x(contextH, "OS_SERVICE_TIME_VERSION", string, 8);
                            listS0 = arrayListB;
                        }
                    } catch (Exception unused) {
                    }
                }
            }
            jSONArray = new JSONArray();
            jSONArray2 = new JSONArray();
            jSONArray3 = new JSONArray();
            while (r9.hasNext()) {
                jSONArray.put(serviceInfo.getServiceId());
                jSONArray2.put(serviceInfo.getSceneId());
                jSONArray3.put(serviceInfo.getServiceInstanceId());
            }
            Map mapJ2 = kotlin.collections.a.J(new Pair("service_id", jSONArray.toString()), new Pair("scene_id", jSONArray2.toString()), new Pair(CardViewInfoKt.OBSERVE_KEY_SERVICE_INSTANCE_ID, jSONArray3.toString()));
            Ze.e("SceneDecisionCenter", Intrinsics.stringPlus("scene query : ", mapJ2));
            Uo.a(this.$uTraceContext, mapJ2);
            b bVar5 = b.a;
            b.e().clear();
            b.e().addAll(listS0);
            num = this.$entranceType;
            if (num == null) {
                uTraceContext2 = this.$uTraceContext;
                if (b.c().isEmpty()) {
                    while (r3.hasNext()) {
                        ((InterfaceC0518rk) entry.getValue()).onListChanged(b.g(((Number) entry.getKey()).intValue(), b.e(), false, uTraceContext2), uTraceContext2);
                    }
                } else {
                    Ze.g("SceneDecisionCenter", "[notifyAllObservers] register entrance is null!");
                }
                if (b.d().isEmpty()) {
                    while (r3.hasNext()) {
                        ((InterfaceC0518rk) entry2.getValue()).onListChanged(b.g(((Number) entry2.getKey()).intValue(), b.e(), true, uTraceContext2), uTraceContext2);
                    }
                } else {
                    Ze.g("SceneDecisionCenter", "[notifyAllObservers] multi instance register entrance is null!");
                }
            } else {
                iIntValue = num.intValue();
                uTraceContext = this.$uTraceContext;
                String str3 = ", serviceList:";
                if (b.c().isEmpty()) {
                    StringBuilder sb3 = new StringBuilder("[notifyObserversByEntranceType] entrance(");
                    i = iIntValue;
                    sb3.append(i);
                    sb3.append(") can not found!");
                    Ze.g("SceneDecisionCenter", sb3.toString());
                } else {
                    StringBuilder sb4 = new StringBuilder("[notifyObserversByEntranceType] entrance(");
                    i = iIntValue;
                    sb4.append(i);
                    sb4.append(") can not found!");
                    Ze.g("SceneDecisionCenter", sb4.toString());
                }
                if (b.d().isEmpty()) {
                    Ze.g("SceneDecisionCenter", "[notifyObserversByEntranceType] multi instance entrance(" + i + ") can not found!");
                    Uo.f(uTraceContext, UTraceUtils$ErrorType.d, com.heytap.log.a.e(i, "multi instance entrance(", ") can not found!"), 9310024);
                } else {
                    Ze.g("SceneDecisionCenter", "[notifyObserversByEntranceType] multi instance entrance(" + i + ") can not found!");
                    Uo.f(uTraceContext, UTraceUtils$ErrorType.d, com.heytap.log.a.e(i, "multi instance entrance(", ") can not found!"), 9310024);
                }
            }
            Uo.e(this.$uTraceContext);
            return Unit.a;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.b.b(obj);
        objA = obj;
        List list = (List) objA;
        Hc.v("SceneDecisionCenter", list, "query", "presetCardList");
        listS0 = list.isEmpty() ? L6.s0(list) : TypeIntrinsics.asMutableList(list);
        jSONArray = new JSONArray();
        jSONArray2 = new JSONArray();
        jSONArray3 = new JSONArray();
        while (r9.hasNext()) {
            jSONArray.put(serviceInfo.getServiceId());
            jSONArray2.put(serviceInfo.getSceneId());
            jSONArray3.put(serviceInfo.getServiceInstanceId());
        }
        Map mapJ3 = kotlin.collections.a.J(new Pair("service_id", jSONArray.toString()), new Pair("scene_id", jSONArray2.toString()), new Pair(CardViewInfoKt.OBSERVE_KEY_SERVICE_INSTANCE_ID, jSONArray3.toString()));
        Ze.e("SceneDecisionCenter", Intrinsics.stringPlus("scene query : ", mapJ3));
        Uo.a(this.$uTraceContext, mapJ3);
        b bVar6 = b.a;
        b.e().clear();
        b.e().addAll(listS0);
        num = this.$entranceType;
        if (num == null) {
            uTraceContext2 = this.$uTraceContext;
            if (b.c().isEmpty()) {
                while (r3.hasNext()) {
                    ((InterfaceC0518rk) entry.getValue()).onListChanged(b.g(((Number) entry.getKey()).intValue(), b.e(), false, uTraceContext2), uTraceContext2);
                }
            } else {
                Ze.g("SceneDecisionCenter", "[notifyAllObservers] register entrance is null!");
            }
            if (b.d().isEmpty()) {
                while (r3.hasNext()) {
                    ((InterfaceC0518rk) entry2.getValue()).onListChanged(b.g(((Number) entry2.getKey()).intValue(), b.e(), true, uTraceContext2), uTraceContext2);
                }
            } else {
                Ze.g("SceneDecisionCenter", "[notifyAllObservers] multi instance register entrance is null!");
            }
        } else {
            iIntValue = num.intValue();
            uTraceContext = this.$uTraceContext;
            String str4 = ", serviceList:";
            if (b.c().isEmpty()) {
                StringBuilder sb5 = new StringBuilder("[notifyObserversByEntranceType] entrance(");
                i = iIntValue;
                sb5.append(i);
                sb5.append(") can not found!");
                Ze.g("SceneDecisionCenter", sb5.toString());
            } else {
                StringBuilder sb6 = new StringBuilder("[notifyObserversByEntranceType] entrance(");
                i = iIntValue;
                sb6.append(i);
                sb6.append(") can not found!");
                Ze.g("SceneDecisionCenter", sb6.toString());
            }
            if (b.d().isEmpty()) {
                Ze.g("SceneDecisionCenter", "[notifyObserversByEntranceType] multi instance entrance(" + i + ") can not found!");
                Uo.f(uTraceContext, UTraceUtils$ErrorType.d, com.heytap.log.a.e(i, "multi instance entrance(", ") can not found!"), 9310024);
            } else {
                Ze.g("SceneDecisionCenter", "[notifyObserversByEntranceType] multi instance entrance(" + i + ") can not found!");
                Uo.f(uTraceContext, UTraceUtils$ErrorType.d, com.heytap.log.a.e(i, "multi instance entrance(", ") can not found!"), 9310024);
            }
        }
        Uo.e(this.$uTraceContext);
        return Unit.a;
    }
}
