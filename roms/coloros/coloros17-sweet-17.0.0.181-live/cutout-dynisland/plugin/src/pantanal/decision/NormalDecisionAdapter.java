package pantanal.decision;

import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import com.oplus.pantanal.log.common.ILog;
import com.oplus.systemui.plugins.r8.AbstractC0200g8;
import com.oplus.systemui.plugins.r8.AbstractC0212gk;
import com.oplus.systemui.plugins.r8.AbstractC0324kl;
import com.oplus.systemui.plugins.r8.AbstractC0423o8;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.AbstractC0594uc;
import com.oplus.systemui.plugins.r8.C0451p8;
import com.oplus.systemui.plugins.r8.C0687xl;
import com.oplus.systemui.plugins.r8.C0730z8;
import com.oplus.systemui.plugins.r8.H6;
import com.oplus.systemui.plugins.r8.Hc;
import com.oplus.systemui.plugins.r8.I6;
import com.oplus.systemui.plugins.r8.InterfaceC0172f8;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.r8.Nf;
import com.oplus.systemui.plugins.r8.Oh;
import com.oplus.systemui.plugins.r8.R8;
import com.oplus.systemui.plugins.r8.Ze;
import com.oplus.utrace.sdk.UTraceContext;
import com.pantanal.server.content.recommendlist.ListObserver;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Result;
import kotlin.Unit;
import kotlin.a;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.f;
import org.json.JSONException;
import org.json.JSONObject;
import pantanal.app.bean.Entrance;
import pantanal.decision.NormalDecisionAdapter;

/* JADX INFO: loaded from: classes2.dex */
public final class NormalDecisionAdapter {
    public static final Companion Companion = new Companion(null);
    public static final String TAG = "NormalDecisionAdapter";
    private final int entranceType;
    private final boolean isSupportChildThread;
    private final ConcurrentHashMap<Integer, CopyOnWriteArraySet<DecisionObserver>> entranceToOuterObserver = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<Integer, ListObserver> entranceToInnerObserver = new ConcurrentHashMap<>();
    private final InterfaceC0206ge mRecommendList$delegate = a.b(new Function0<CopyOnWriteArrayList<com.pantanal.server.content.recommendlist.ServiceInfo>>() { // from class: pantanal.decision.NormalDecisionAdapter$mRecommendList$2
        @Override // kotlin.jvm.functions.Function0
        public final CopyOnWriteArrayList<com.pantanal.server.content.recommendlist.ServiceInfo> invoke() {
            return new CopyOnWriteArrayList<>();
        }
    });

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: pantanal.decision.NormalDecisionAdapter$launchSingleThread$1, reason: invalid class name */
    @DebugMetadata(c = "pantanal.decision.NormalDecisionAdapter$launchSingleThread$1", f = "NormalDecisionAdapter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Unit> $block;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Function0<Unit> function0, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$block = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$block, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            b.b(obj);
            this.$block.invoke();
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: pantanal.decision.NormalDecisionAdapter$notifyOutMainThreadObserverList$1, reason: invalid class name and case insensitive filesystem */
    @DebugMetadata(c = "pantanal.decision.NormalDecisionAdapter$notifyOutMainThreadObserverList$1", f = "NormalDecisionAdapter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C09451 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<ServiceInfo> $dataList;
        final /* synthetic */ CopyOnWriteArraySet<DecisionObserver> $observers;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C09451(CopyOnWriteArraySet<DecisionObserver> copyOnWriteArraySet, List<ServiceInfo> list, Continuation<? super C09451> continuation) {
            super(2, continuation);
            this.$observers = copyOnWriteArraySet;
            this.$dataList = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C09451(this.$observers, this.$dataList, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
            return ((C09451) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            b.b(obj);
            AbstractC0212gk.a("panta:sdk:DecisionCenter.notifyObservers");
            CopyOnWriteArraySet<DecisionObserver> copyOnWriteArraySet = this.$observers;
            List<ServiceInfo> list = this.$dataList;
            Iterator<T> it = copyOnWriteArraySet.iterator();
            while (it.hasNext()) {
                ((DecisionObserver) it.next()).onListChanged(list);
            }
            AbstractC0212gk.b();
            return Unit.a;
        }
    }

    public NormalDecisionAdapter(int i, boolean z) {
        this.entranceType = i;
        this.isSupportChildThread = z;
    }

    private final void addObserver(ConcurrentHashMap<Integer, CopyOnWriteArraySet<DecisionObserver>> concurrentHashMap, int i, DecisionObserver decisionObserver) {
        CopyOnWriteArraySet<DecisionObserver> copyOnWriteArraySet = concurrentHashMap.get(Integer.valueOf(i));
        if (copyOnWriteArraySet == null) {
            copyOnWriteArraySet = new CopyOnWriteArraySet<>();
            concurrentHashMap.put(Integer.valueOf(i), copyOnWriteArraySet);
        }
        copyOnWriteArraySet.add(decisionObserver);
        ILog.DefaultImpls.i$default(Oh.b, TAG, AbstractC0517rj.g(i, copyOnWriteArraySet.size(), "addObserver, entranceType = ", ", observer count:"), false, null, false, 0, false, null, 252, null);
    }

    private final String getEntranceName() {
        return Entrance.Companion.findByType(this.entranceType).toString();
    }

    private final CopyOnWriteArrayList<com.pantanal.server.content.recommendlist.ServiceInfo> getMRecommendList() {
        return (CopyOnWriteArrayList) this.mRecommendList$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Set<Integer> getRegisteredEntrance() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Set<Integer> setKeySet = this.entranceToInnerObserver.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "entranceToInnerObserver.keys");
        for (Integer key : setKeySet) {
            if (this.entranceToInnerObserver.get(key) != null) {
                Intrinsics.checkNotNullExpressionValue(key, "key");
                linkedHashSet.add(key);
            }
        }
        return linkedHashSet;
    }

    private final void launchSingleThread(Function0<Unit> function0) {
        kotlinx.coroutines.a.d(AbstractC0200g8.a((f) com.pantanal.fundation.internal.thread.a.c.getValue()), null, new AnonymousClass1(function0, null), 3);
    }

    private final void notifyAllObservers(List<com.pantanal.server.content.recommendlist.ServiceInfo> list) throws JSONException {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        copyOnWriteArrayList.addAll(list);
        ILog.DefaultImpls.i$default(Oh.b, TAG, "notifyAllObservers, receive changed from static sdk,step2,observers = " + this.entranceToInnerObserver, false, null, false, 0, false, null, 252, null);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Set<Integer> setKeySet = this.entranceToInnerObserver.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "entranceToInnerObserver.keys");
        for (Integer entranceType : setKeySet) {
            Entrance.Companion companion = Entrance.Companion;
            Intrinsics.checkNotNullExpressionValue(entranceType, "entranceType");
            Entrance entranceFindByType = companion.findByType(entranceType.intValue());
            CopyOnWriteArraySet<DecisionObserver> copyOnWriteArraySet = this.entranceToOuterObserver.get(entranceType);
            linkedHashMap.put(entranceFindByType, DecisionHelper.INSTANCE.getServiceIds(DecisionHelper.filterStaticServiceList$default(entranceType.intValue(), copyOnWriteArrayList, copyOnWriteArraySet != null ? Integer.valueOf(copyOnWriteArraySet.size()) : null, null, 8, null)).toString());
        }
        Set<Integer> setKeySet2 = this.entranceToInnerObserver.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet2, "entranceToInnerObserver.keys");
        for (Integer entranceType2 : setKeySet2) {
            JSONObject jSONObject = new JSONObject();
            Intrinsics.checkNotNullExpressionValue(entranceType2, "entranceType");
            List<com.pantanal.server.content.recommendlist.ServiceInfo> listFilterStaticServiceListByEntrance = DecisionHelper.filterStaticServiceListByEntrance(copyOnWriteArrayList, entranceType2.intValue(), jSONObject);
            ArrayList arrayList = new ArrayList();
            if (jSONObject.length() > 0) {
                arrayList.add(arrayList.toString());
            }
            notifyOutObserver(listFilterStaticServiceListByEntrance, arrayList);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyObserver(List<com.pantanal.server.content.recommendlist.ServiceInfo> list) {
        try {
            updateRecommendList(list);
            notifyAllObservers(list);
            Unit unit = Unit.a;
        } catch (Throwable th) {
            b.a(th);
        }
        if (list.isEmpty()) {
            ILog.DefaultImpls.w$default(Oh.b, TAG, "list from static sdk is empty!", false, null, false, 0, false, null, 252, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyObserversByEntranceType(int i) {
        Entrance entranceFindByType = Entrance.Companion.findByType(i);
        ILog.DefaultImpls.i$default(Oh.b, TAG, "notifyObserversByEntranceType entrance:" + entranceFindByType + " begin", false, null, false, 0, false, null, 252, null);
        CopyOnWriteArraySet<DecisionObserver> copyOnWriteArraySet = this.entranceToOuterObserver.get(Integer.valueOf(i));
        notifyOutObserver$default(this, DecisionHelper.filterStaticServiceList$default(i, getMRecommendList(), copyOnWriteArraySet != null ? Integer.valueOf(copyOnWriteArraySet.size()) : null, null, 8, null), null, 2, null);
    }

    private final void notifyOutMainThreadObserverList(CopyOnWriteArraySet<DecisionObserver> copyOnWriteArraySet, List<ServiceInfo> list) {
        R8 r8 = R8.a;
        kotlinx.coroutines.a.d(AbstractC0200g8.a(Nf.a), null, new C09451(copyOnWriteArraySet, list, null), 3);
    }

    private final void notifyOutObserver(List<com.pantanal.server.content.recommendlist.ServiceInfo> list, List<String> list2) {
        ArrayList arrayList = new ArrayList(I6.W(list));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(DecisionHelper.toDecisionServiceInfo$default((com.pantanal.server.content.recommendlist.ServiceInfo) it.next(), this.entranceType, (Function2) null, 2, (Object) null));
        }
        String entranceName = getEntranceName();
        CopyOnWriteArraySet<DecisionObserver> copyOnWriteArraySet = this.entranceToOuterObserver.get(Integer.valueOf(this.entranceType));
        if (copyOnWriteArraySet != null) {
            C0687xl.n(com.pantanal.fundation.internal.track.a.f.i().d(this.entranceType), list2, copyOnWriteArraySet.size(), 1);
            int size = arrayList.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                int i3 = i + 1;
                if (i < 0) {
                    H6.V();
                    throw null;
                }
                int size2 = arrayList.size();
                StringBuilder sbL = com.heytap.log.a.l(i, "notifyOutObserver entranceType:", entranceName, ", finally to entrance serviceInfo, index:", ", totalSize:");
                sbL.append(size2);
                sbL.append(", info:");
                sbL.append((ServiceInfo) obj);
                ILog.DefaultImpls.i$default(Oh.b, TAG, sbL.toString(), false, null, false, 0, false, null, 252, null);
                i = i3;
            }
            if (this.isSupportChildThread) {
                Iterator<T> it2 = copyOnWriteArraySet.iterator();
                while (it2.hasNext()) {
                    ((DecisionObserver) it2.next()).onListChanged(arrayList);
                }
            } else {
                notifyOutMainThreadObserverList(copyOnWriteArraySet, arrayList);
            }
        }
        Oh oh = Oh.b;
        int i4 = this.entranceType;
        int size3 = copyOnWriteArraySet != null ? copyOnWriteArraySet.size() : 0;
        int size4 = list.size();
        StringBuilder sbN = com.heytap.log.a.n("notifyOutObserver done, entranceType:", i4, size3, ",total observer count = ", ", total service size = ");
        sbN.append(size4);
        ILog.DefaultImpls.i$default(oh, TAG, sbN.toString(), false, null, false, 0, false, null, 252, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void notifyOutObserver$default(NormalDecisionAdapter normalDecisionAdapter, List list, List list2, int i, Object obj) {
        if ((i & 2) != 0) {
            list2 = null;
        }
        normalDecisionAdapter.notifyOutObserver(list, list2);
    }

    private final void queryAndNotify(final int i) {
        com.pantanal.fundation.internal.track.a.f.i().d(this.entranceType).k(1);
        launchSingleThread(new Function0<Unit>() { // from class: pantanal.decision.NormalDecisionAdapter.queryAndNotify.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Set registeredEntrance = NormalDecisionAdapter.this.getRegisteredEntrance();
                Oh oh = Oh.b;
                ILog.DefaultImpls.i$default(oh, NormalDecisionAdapter.TAG, "queryAndNotify, registeredEntrances = " + registeredEntrance + ",recomdType = " + i, true, null, false, 0, false, null, 248, null);
                Set entranceType = AbstractC0594uc.w(Integer.valueOf(NormalDecisionAdapter.this.entranceType));
                com.pantanal.server.content.sdk.a aVarJ = com.pantanal.server.content.sdk.a.c.j();
                int i2 = i;
                Intrinsics.checkNotNullParameter(entranceType, "entranceType");
                Ze.e("StaticSdk", Intrinsics.stringPlus("getCurRecommendList ", Integer.valueOf(i2)));
                List listA = aVarJ.a(entranceType, i2, false);
                StringBuilder sbN = com.heytap.log.a.n("queryAndNotify from static sdk end,recomdType = ", i, listA.size(), ",list size = ", ",entranceSet=");
                sbN.append(entranceType);
                ILog.DefaultImpls.i$default(oh, NormalDecisionAdapter.TAG, sbN.toString(), true, null, false, 0, false, null, 248, null);
                com.pantanal.fundation.internal.track.a.f.i().d(NormalDecisionAdapter.this.entranceType).k(2);
                NormalDecisionAdapter.this.updateRecommendList(listA);
                NormalDecisionAdapter normalDecisionAdapter = NormalDecisionAdapter.this;
                normalDecisionAdapter.notifyObserversByEntranceType(normalDecisionAdapter.entranceType);
            }
        });
    }

    public static /* synthetic */ void queryAndNotify$default(NormalDecisionAdapter normalDecisionAdapter, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 3;
        }
        normalDecisionAdapter.queryAndNotify(i);
    }

    private final void registerInstanceObserverToStaticSdk(int i) {
        final String entranceName = getEntranceName();
        com.pantanal.fundation.internal.track.a.f.i().d(this.entranceType).h(11);
        Oh oh = Oh.b;
        ILog.DefaultImpls.i$default(oh, TAG, AbstractC0517rj.g(i, this.entranceType, "registerInstanceObserverToStaticSdk, recomdType = ", ",entrance = "), true, null, false, 0, false, null, 248, null);
        ListObserver listObserver = new ListObserver() { // from class: com.oplus.systemui.plugins.r8.bh
            @Override // com.pantanal.server.content.recommendlist.ListObserver
            public final void onListChanged(List list, UTraceContext uTraceContext) {
                NormalDecisionAdapter.registerInstanceObserverToStaticSdk$lambda$5(entranceName, this, list, uTraceContext);
            }
        };
        com.pantanal.server.content.sdk.a.c.j().d(this.entranceType, i, false, listObserver);
        this.entranceToInnerObserver.put(Integer.valueOf(this.entranceType), listObserver);
        ILog.DefaultImpls.i$default(oh, TAG, "registerInstanceObserverToStaticSdk done,entrance=" + entranceName, false, null, false, 0, false, null, 252, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerInstanceObserverToStaticSdk$lambda$5(String entrance, final NormalDecisionAdapter this$0, final List newList, UTraceContext uTraceContext) {
        Intrinsics.checkNotNullParameter(entrance, "$entrance");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(newList, "newList");
        String sensitiveMessageOfServiceList = DecisionHelper.getSensitiveMessageOfServiceList(newList);
        List<com.pantanal.server.content.recommendlist.ServiceInfo> simplifyServiceList = DecisionHelper.getSimplifyServiceList(newList);
        ILog.DefaultImpls.i$default(Oh.b, TAG, "registerInstanceObserverToStaticSdk, " + entrance + " receive new list from staic sdk,list  = " + simplifyServiceList, true, sensitiveMessageOfServiceList, false, 0, false, null, 240, null);
        C0687xl c0687xlD = com.pantanal.fundation.internal.track.a.f.i().d(this$0.entranceType);
        if (c0687xlD.c.isEmpty()) {
            c0687xlD.i("ums_notity");
        }
        c0687xlD.h(31);
        this$0.launchSingleThread(new Function0<Unit>() { // from class: pantanal.decision.NormalDecisionAdapter$registerInstanceObserverToStaticSdk$staticObserver$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.this$0.notifyObserver(newList);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateRecommendList(List<com.pantanal.server.content.recommendlist.ServiceInfo> list) {
        getMRecommendList().clear();
        getMRecommendList().addAll(list);
    }

    public final List<ServiceInfo> queryCacheRecommendList() {
        List listFilterStaticServiceListByEntrance$default = DecisionHelper.filterStaticServiceListByEntrance$default(getMRecommendList(), this.entranceType, null, 4, null);
        ArrayList arrayList = new ArrayList(I6.W(listFilterStaticServiceListByEntrance$default));
        Iterator it = listFilterStaticServiceListByEntrance$default.iterator();
        while (it.hasNext()) {
            arrayList.add(DecisionHelper.toDecisionServiceInfo$default((com.pantanal.server.content.recommendlist.ServiceInfo) it.next(), this.entranceType, (Function2) null, 2, (Object) null));
        }
        return arrayList;
    }

    public final List<ServiceInfo> queryCurRecommendList(int i) {
        Set entranceType = AbstractC0594uc.w(Integer.valueOf(this.entranceType));
        com.pantanal.server.content.sdk.a aVarJ = com.pantanal.server.content.sdk.a.c.j();
        Intrinsics.checkNotNullParameter(entranceType, "entranceType");
        Ze.e("StaticSdk", Intrinsics.stringPlus("getCurRecommendList ", Integer.valueOf(i)));
        List listA = aVarJ.a(entranceType, i, false);
        Oh oh = Oh.b;
        StringBuilder sbN = com.heytap.log.a.n("getCurrentList from static sdk end,recomdType = ", i, listA.size(), ",list size = ", ",entranceSet= ");
        sbN.append(entranceType);
        ILog.DefaultImpls.i$default(oh, TAG, sbN.toString(), true, null, false, 0, false, null, 248, null);
        List listFilterStaticServiceListByEntrance$default = DecisionHelper.filterStaticServiceListByEntrance$default(listA, this.entranceType, null, 4, null);
        ArrayList arrayList = new ArrayList(I6.W(listFilterStaticServiceListByEntrance$default));
        Iterator it = listFilterStaticServiceListByEntrance$default.iterator();
        while (it.hasNext()) {
            arrayList.add(DecisionHelper.toDecisionServiceInfo$default((com.pantanal.server.content.recommendlist.ServiceInfo) it.next(), this.entranceType, (Function2) null, 2, (Object) null));
        }
        return arrayList;
    }

    public final List<ServiceInfo> queryDecisionAllData() {
        Object objA;
        Cursor cursor;
        Unit unit;
        Object objA2;
        ILog.DefaultImpls.i$default(Oh.b, TAG, "getAllList begin", true, null, false, 0, false, null, 248, null);
        C0730z8 c0730z8 = com.pantanal.server.content.sdk.a.c;
        c0730z8.j();
        com.pantanal.server.content.decision.a.c.getClass();
        com.pantanal.server.content.decision.a.c().getClass();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        try {
            ContentResolver contentResolver = c0730z8.h().getContentResolver();
            Uri uri = C0451p8.c;
            ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = contentResolver.acquireUnstableContentProviderClient(uri);
            if (contentProviderClientAcquireUnstableContentProviderClient == null) {
                cursor = null;
            } else {
                try {
                    Ze.e("DecisionDao", "getAllDecisionData query.");
                    Cursor cursorQuery = contentProviderClientAcquireUnstableContentProviderClient.query(uri, null, null, null, null);
                    AbstractC0324kl.n(contentProviderClientAcquireUnstableContentProviderClient, null);
                    cursor = cursorQuery;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        AbstractC0324kl.n(contentProviderClientAcquireUnstableContentProviderClient, th);
                        throw th2;
                    }
                }
            }
            if (cursor == null) {
                unit = null;
            } else {
                while (cursor.moveToNext()) {
                    try {
                        try {
                            com.pantanal.server.content.recommendlist.ServiceInfo serviceInfoG = Hc.g(cursor);
                            Ze.a("DecisionDao", Intrinsics.stringPlus("[queryAll] serviceInfo:", serviceInfoG));
                            objA2 = Boolean.valueOf(arrayList.add(serviceInfoG));
                        } catch (Throwable th3) {
                            objA2 = b.a(th3);
                        }
                        Throwable thA = Result.a(objA2);
                        if (thA != null) {
                            Ze.d("DecisionDao", "queryAll: get item from cursor error, abandon this item", thA);
                        }
                    } catch (Throwable th4) {
                        try {
                            throw th4;
                        } catch (Throwable th5) {
                            AbstractC0423o8.g(cursor, th4);
                            throw th5;
                        }
                    }
                }
                Unit unit2 = Unit.a;
                cursor.close();
                unit = Unit.a;
            }
            if (unit == null) {
                Ze.c("DecisionDao", "queryAll: the cursor is null");
            }
            Ze.a("DecisionDao", Intrinsics.stringPlus("queryAll finished, list size： ", Integer.valueOf(arrayList.size())));
            ArrayList arrayList2 = new ArrayList(I6.W(arrayList));
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                arrayList2.add(((com.pantanal.server.content.recommendlist.ServiceInfo) obj).getServiceId());
            }
            Ze.e("DecisionDao", Intrinsics.stringPlus("queryAll from ums, serviceInfo: ", arrayList2));
            objA = Unit.a;
        } catch (Throwable th6) {
            objA = b.a(th6);
        }
        Throwable thA2 = Result.a(objA);
        if (thA2 != null) {
            Ze.c("DecisionDao", Intrinsics.stringPlus("queryAll error: ", thA2));
        }
        ILog.DefaultImpls.i$default(Oh.b, TAG, AbstractC0517rj.h(arrayList.size(), "getAllList from static sdk end,list size = "), true, null, false, 0, false, null, 248, null);
        ArrayList arrayList3 = new ArrayList(I6.W(arrayList));
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            arrayList3.add(DecisionHelper.toDecisionServiceInfo$default((com.pantanal.server.content.recommendlist.ServiceInfo) obj2, this.entranceType, (Function2) null, 2, (Object) null));
        }
        ILog.DefaultImpls.i$default(Oh.b, TAG, AbstractC0517rj.h(arrayList3.size(), "queryDecisionAllData, list size = "), true, null, false, 0, false, null, 248, null);
        return arrayList3;
    }

    public final void registerDecisionListCallback(DecisionObserver observer, int i) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        String entranceName = getEntranceName();
        Oh oh = Oh.b;
        ILog.DefaultImpls.i$default(oh, TAG, com.heytap.log.a.B("registerDecisionListCallback begin,entrance=", entranceName), false, null, false, 0, false, null, 252, null);
        addObserver(this.entranceToOuterObserver, this.entranceType, observer);
        com.pantanal.fundation.internal.track.a.f.i().d(this.entranceType).l(this.entranceToOuterObserver.size(), i, "register");
        if (this.entranceToInnerObserver.containsKey(Integer.valueOf(this.entranceType))) {
            queryAndNotify(i);
            ILog.DefaultImpls.i$default(oh, TAG, com.heytap.log.a.C("registerDecisionListCallback,already register to staticSdk,entrance=", entranceName, ",no more do it again."), false, null, false, 0, false, null, 252, null);
        } else {
            registerInstanceObserverToStaticSdk(i);
        }
        CopyOnWriteArraySet<DecisionObserver> copyOnWriteArraySet = this.entranceToOuterObserver.get(Integer.valueOf(this.entranceType));
        ILog.DefaultImpls.i$default(oh, TAG, "registerDecisionListCallback,entrance=" + entranceName + ",register size = " + (copyOnWriteArraySet != null ? Integer.valueOf(copyOnWriteArraySet.size()) : null), false, null, false, 0, false, null, 252, null);
        ILog.DefaultImpls.i$default(oh, TAG, com.heytap.log.a.B("registerDecisionListCallback done,entrance=", entranceName), false, null, false, 0, false, null, 252, null);
    }

    public final void unregisterAllDecisionListCallback(int i) {
        Oh oh = Oh.b;
        int i2 = this.entranceType;
        CopyOnWriteArraySet<DecisionObserver> copyOnWriteArraySet = this.entranceToOuterObserver.get(Integer.valueOf(i2));
        Integer numValueOf = copyOnWriteArraySet != null ? Integer.valueOf(copyOnWriteArraySet.size()) : null;
        StringBuilder sbN = com.heytap.log.a.n("unregisterAllDecisionListCallback, entranceType= ", i2, i, " ， recmdType= ", ",entranceToOuterObserver size = ");
        sbN.append(numValueOf);
        ILog.DefaultImpls.w$default(oh, TAG, sbN.toString(), false, null, false, 0, false, null, 252, null);
        this.entranceToOuterObserver.remove(Integer.valueOf(this.entranceType));
        this.entranceToInnerObserver.remove(Integer.valueOf(this.entranceType));
        com.pantanal.server.content.sdk.a.c.j().e(this.entranceType, i, false);
    }

    public final void unregisterDecisionListCallback(DecisionObserver observer, int i) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        Oh oh = Oh.b;
        ILog.DefaultImpls.w$default(oh, TAG, AbstractC0517rj.g(this.entranceType, this.entranceToOuterObserver.size(), "unregisterDecisionListCallback begin,entranceType = ", " ,observer size= "), false, null, false, 0, false, null, 252, null);
        CopyOnWriteArraySet<DecisionObserver> copyOnWriteArraySet = this.entranceToOuterObserver.get(Integer.valueOf(this.entranceType));
        if (copyOnWriteArraySet != null) {
            copyOnWriteArraySet.remove(observer);
        }
        CopyOnWriteArraySet<DecisionObserver> copyOnWriteArraySet2 = this.entranceToOuterObserver.get(Integer.valueOf(this.entranceType));
        if (copyOnWriteArraySet2 == null || copyOnWriteArraySet2.isEmpty()) {
            this.entranceToInnerObserver.remove(Integer.valueOf(this.entranceType));
            this.entranceToOuterObserver.remove(Integer.valueOf(this.entranceType));
            com.pantanal.server.content.sdk.a.c.j().e(this.entranceType, i, false);
        }
        ILog.DefaultImpls.w$default(oh, TAG, AbstractC0517rj.g(this.entranceType, this.entranceToOuterObserver.size(), "unregisterDecisionListCallback end,entranceType = ", " ,observer size= "), false, null, false, 0, false, null, 252, null);
        com.pantanal.fundation.internal.track.a.f.i().d(this.entranceType).o(Integer.valueOf(this.entranceToInnerObserver.size()), i, "unregister");
    }
}
