package com.oplus.systemui.livealert.seedling.origin;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import com.oplus.seedling.sdk.seedling.ISeedling;
import com.oplus.seedling.sdk.seedling.NewSeedlingCardOptions;
import com.oplus.seedling.sdk.seedling.SeedlingUIData;
import com.oplus.seedling.sdk.statistics.StatisticsTrackUtil;
import com.oplus.systemui.plugins.livealert.lib.EntryType;
import com.oplus.systemui.plugins.livealert.lib.LiveAlertType;
import com.oplus.systemui.plugins.livealert.lib.SourceType;
import com.oplus.systemui.plugins.livealert.lib.ViewSize;
import com.oplus.systemui.plugins.r8.L6;
import com.oplus.wrapper.os.SystemProperties;
import com.oplus.wrapper.os.Trace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import pantanal.app.Card;
import pantanal.app.bean.CardCategory;
import pantanal.app.bean.CardViewInfo;
import pantanal.decision.ServiceInfo;

/* JADX INFO: loaded from: classes.dex */
public final class v implements com.oplus.systemui.plugins.livealert.lib.m {
    public static final long N = SystemProperties.getLong("debug.systemui.capsuletimeout", -1);
    public static final String O;
    public static final String P;
    public static final String Q;
    public static int R;
    public final String A;
    public final long B;
    public final String C;
    public CardViewInfo D;
    public Card E;
    public ISeedling F;
    public SeedlingUIData G;
    public int H;
    public String I;
    public int J;
    public final ArrayList K;
    public com.heytap.log.config.a L;
    public final s M;
    public final int a;
    public final int b;
    public final AbstractC0018d c;
    public final EntryType d;
    public ServiceInfo e;
    public boolean f;
    public boolean g;
    public int h;
    public int i;
    public int j;
    public String k;
    public ArrayList l;
    public int m;
    public Boolean n;
    public boolean o;
    public boolean p;
    public long q;
    public long r;
    public boolean s;
    public String t;
    public String u;
    public int v;
    public int w;
    public final int x;
    public Bundle y;
    public final s z;

    static {
        String str = SystemProperties.get("debug.systemui.servicefrom.testdata", "");
        Intrinsics.checkNotNullExpressionValue(str, "get(...)");
        O = str;
        String str2 = SystemProperties.get("debug.systemui.remindImmersive.testdata", "");
        Intrinsics.checkNotNullExpressionValue(str2, "get(...)");
        P = str2;
        String str3 = SystemProperties.get("debug.systemui.priority.score.testdata", "");
        Intrinsics.checkNotNullExpressionValue(str3, "get(...)");
        Q = str3;
    }

    public v(ServiceInfo serviceInfo, int i, int i2, AbstractC0018d seedlingLoadCallback, EntryType entranceType) {
        Integer num;
        Map<String, Object> extensibleActionMap;
        Intrinsics.checkNotNullParameter(serviceInfo, "serviceInfo");
        Intrinsics.checkNotNullParameter(seedlingLoadCallback, "seedlingLoadCallback");
        Intrinsics.checkNotNullParameter(entranceType, "entranceType");
        this.a = i;
        this.b = i2;
        this.c = seedlingLoadCallback;
        this.d = entranceType;
        this.e = serviceInfo;
        this.f = J();
        this.g = D();
        this.h = I();
        this.i = G();
        this.j = H();
        String strA = A();
        this.k = strA == null ? "" : strA;
        this.l = new ArrayList();
        this.p = serviceInfo.getForceRebuild();
        this.q = SystemClock.uptimeMillis();
        this.r = serviceInfo.getTimeStamp();
        this.u = z();
        this.v = y();
        this.w = B();
        SeedlingUIData seedlingUIData = this.G;
        int iIntValue = 0;
        if (seedlingUIData == null) {
            NewSeedlingCardOptions newSeedlingCardOptions = this.e.getNewSeedlingCardOptions();
            Object obj = (newSeedlingCardOptions == null || (extensibleActionMap = newSeedlingCardOptions.getExtensibleActionMap()) == null) ? null : extensibleActionMap.get("ignoreEntry");
            num = obj instanceof Integer ? (Integer) obj : null;
            if (num != null) {
                iIntValue = num.intValue();
            }
        } else {
            Map<String, Object> extensibleActionMap2 = seedlingUIData.getExtensibleActionMap();
            Object obj2 = extensibleActionMap2 != null ? extensibleActionMap2.get("ignoreEntry") : null;
            num = obj2 instanceof Integer ? (Integer) obj2 : null;
            if (num != null) {
                iIntValue = num.intValue();
            }
        }
        this.x = iIntValue;
        this.z = new s(this);
        String serviceId = serviceInfo.getServiceId();
        this.A = serviceId;
        long timeStamp = serviceInfo.getTimeStamp();
        this.B = timeStamp;
        this.C = serviceId + "|" + serviceInfo.getServiceInstanceId() + "|" + i2 + "|" + timeStamp;
        this.K = new ArrayList();
        this.M = new s(this);
    }

    public final String A() {
        Map<String, Object> extensibleActionMap;
        Map<String, Object> extensibleActionMap2;
        Map<String, Object> extensibleActionMap3;
        NewSeedlingCardOptions newSeedlingCardOptions = this.e.getNewSeedlingCardOptions();
        Object obj = (newSeedlingCardOptions == null || (extensibleActionMap3 = newSeedlingCardOptions.getExtensibleActionMap()) == null) ? null : extensibleActionMap3.get("milestoneMark");
        String str = obj instanceof String ? (String) obj : null;
        SeedlingUIData seedlingUIData = this.G;
        Object obj2 = (seedlingUIData == null || (extensibleActionMap2 = seedlingUIData.getExtensibleActionMap()) == null) ? null : extensibleActionMap2.get("milestoneMark");
        com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "SeedlingDataModel", com.heytap.log.a.h("optionMileStone: ", str, " ", obj2 instanceof String ? (String) obj2 : null), null, 8);
        SeedlingUIData seedlingUIData2 = this.G;
        if (seedlingUIData2 == null) {
            NewSeedlingCardOptions newSeedlingCardOptions2 = this.e.getNewSeedlingCardOptions();
            Object obj3 = (newSeedlingCardOptions2 == null || (extensibleActionMap = newSeedlingCardOptions2.getExtensibleActionMap()) == null) ? null : extensibleActionMap.get("milestoneMark");
            if (obj3 instanceof String) {
                return (String) obj3;
            }
        } else {
            Map<String, Object> extensibleActionMap4 = seedlingUIData2.getExtensibleActionMap();
            Object obj4 = extensibleActionMap4 != null ? extensibleActionMap4.get("milestoneMark") : null;
            if (obj4 instanceof String) {
                return (String) obj4;
            }
        }
        return null;
    }

    public final int B() {
        Map<String, Object> extensibleActionMap;
        SeedlingUIData seedlingUIData = this.G;
        int iIntValue = -1;
        if (seedlingUIData == null) {
            NewSeedlingCardOptions newSeedlingCardOptions = this.e.getNewSeedlingCardOptions();
            Object obj = (newSeedlingCardOptions == null || (extensibleActionMap = newSeedlingCardOptions.getExtensibleActionMap()) == null) ? null : extensibleActionMap.get("requestLockScreenImmersive");
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            if (num != null) {
                iIntValue = num.intValue();
            }
        } else {
            Map<String, Object> extensibleActionMap2 = seedlingUIData.getExtensibleActionMap();
            Object obj2 = extensibleActionMap2 != null ? extensibleActionMap2.get("requestLockScreenImmersive") : null;
            Integer num2 = obj2 instanceof Integer ? (Integer) obj2 : null;
            if (num2 != null) {
                iIntValue = num2.intValue();
            }
        }
        SeedlingUIData seedlingUIData2 = this.G;
        NewSeedlingCardOptions newSeedlingCardOptions2 = this.e.getNewSeedlingCardOptions();
        Map<String, Object> extensibleActionMap3 = newSeedlingCardOptions2 != null ? newSeedlingCardOptions2.getExtensibleActionMap() : null;
        SeedlingUIData seedlingUIData3 = this.G;
        com.oplus.systemui.plugins.common.util.o.d("Origin", "SeedlingDataModel", "getRequestLockScreenImmersive requestValue=" + iIntValue + ", seedlingUIData=" + seedlingUIData2 + ", serviceInfo.newSeedlingCardOptions=" + extensibleActionMap3 + ",seedlingUIData?.extensibleActionMap=" + (seedlingUIData3 != null ? seedlingUIData3.getExtensibleActionMap() : null), null, 8);
        return iIntValue;
    }

    public final synchronized void C() {
        this.y = null;
    }

    public final boolean D() {
        Map<Integer, Boolean> lockScreenShowHostMap;
        Map<Integer, Boolean> lockScreenShowHostMap2;
        NewSeedlingCardOptions newSeedlingCardOptions = this.e.getNewSeedlingCardOptions();
        int i = this.a;
        Boolean bool = (newSeedlingCardOptions == null || (lockScreenShowHostMap2 = newSeedlingCardOptions.getLockScreenShowHostMap()) == null) ? null : lockScreenShowHostMap2.get(Integer.valueOf(i));
        SeedlingUIData seedlingUIData = this.G;
        Boolean bool2 = (seedlingUIData == null || (lockScreenShowHostMap = seedlingUIData.getLockScreenShowHostMap()) == null) ? null : lockScreenShowHostMap.get(Integer.valueOf(i));
        SeedlingUIData seedlingUIData2 = this.G;
        Boolean boolValueOf = seedlingUIData2 != null ? Boolean.valueOf(seedlingUIData2.getShouldShow()) : null;
        if (this.G == null && bool == null && a()) {
            return true;
        }
        if (this.G == null && bool != null) {
            return bool.booleanValue();
        }
        if (bool2 != null) {
            return bool2.booleanValue();
        }
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        return false;
    }

    public final boolean E() {
        NewSeedlingCardOptions newSeedlingCardOptions = this.e.getNewSeedlingCardOptions();
        Boolean boolValueOf = newSeedlingCardOptions != null ? Boolean.valueOf(newSeedlingCardOptions.isMilestone()) : null;
        if (this.G == null && boolValueOf == null && a()) {
            return true;
        }
        SeedlingUIData seedlingUIData = this.G;
        if (seedlingUIData == null && boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        if (seedlingUIData != null) {
            return seedlingUIData.isMilestone();
        }
        return false;
    }

    public final boolean F() {
        Map<String, Object> extensibleActionMap;
        Map<String, Object> extensibleActionMap2;
        SeedlingUIData seedlingUIData = this.G;
        Object obj = null;
        if (seedlingUIData != null) {
            if (seedlingUIData != null && (extensibleActionMap = seedlingUIData.getExtensibleActionMap()) != null) {
                obj = extensibleActionMap.get("overrideTransition");
            }
            return Intrinsics.areEqual(obj, Boolean.TRUE);
        }
        NewSeedlingCardOptions newSeedlingCardOptions = this.e.getNewSeedlingCardOptions();
        if (newSeedlingCardOptions != null && (extensibleActionMap2 = newSeedlingCardOptions.getExtensibleActionMap()) != null) {
            obj = extensibleActionMap2.get("overrideTransition");
        }
        return Intrinsics.areEqual(obj, Boolean.TRUE);
    }

    public final int G() {
        Integer num;
        Map<String, Object> extensibleActionMap;
        int iIntValue = ((Number) x(P, -1, 1, new com.oplus.systemui.livealert.classic.origin.m(6))).intValue();
        if (iIntValue != -1) {
            return iIntValue;
        }
        SeedlingUIData seedlingUIData = this.G;
        if (seedlingUIData == null) {
            NewSeedlingCardOptions newSeedlingCardOptions = this.e.getNewSeedlingCardOptions();
            Object obj = (newSeedlingCardOptions == null || (extensibleActionMap = newSeedlingCardOptions.getExtensibleActionMap()) == null) ? null : extensibleActionMap.get("remindImmersive");
            num = obj instanceof Integer ? (Integer) obj : null;
            if (num != null) {
                return num.intValue();
            }
            return 0;
        }
        Map<String, Object> extensibleActionMap2 = seedlingUIData.getExtensibleActionMap();
        Object obj2 = extensibleActionMap2 != null ? extensibleActionMap2.get("remindImmersive") : null;
        num = obj2 instanceof Integer ? (Integer) obj2 : null;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public final int H() {
        Integer num;
        Map<String, Object> extensibleActionMap;
        int iIntValue = ((Number) x(O, -1, 1, new com.oplus.systemui.livealert.classic.origin.m(5))).intValue();
        if (iIntValue != -1) {
            return iIntValue;
        }
        if (!a()) {
            return 0;
        }
        SeedlingUIData seedlingUIData = this.G;
        if (seedlingUIData == null) {
            NewSeedlingCardOptions newSeedlingCardOptions = this.e.getNewSeedlingCardOptions();
            Object obj = (newSeedlingCardOptions == null || (extensibleActionMap = newSeedlingCardOptions.getExtensibleActionMap()) == null) ? null : extensibleActionMap.get("service_from");
            num = obj instanceof Integer ? (Integer) obj : null;
            if (num != null) {
                return num.intValue();
            }
            return 0;
        }
        Map<String, Object> extensibleActionMap2 = seedlingUIData.getExtensibleActionMap();
        Object obj2 = extensibleActionMap2 != null ? extensibleActionMap2.get("service_from") : null;
        num = obj2 instanceof Integer ? (Integer) obj2 : null;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0038  */
    public final int I() {
        Integer num;
        int iIntValue;
        Map<String, Object> extensibleActionMap;
        Map<String, Object> extensibleActionMap2;
        long j = N;
        if (j != -1) {
            return (int) (j / 60000);
        }
        SeedlingUIData seedlingUIData = this.G;
        if (seedlingUIData == null) {
            NewSeedlingCardOptions newSeedlingCardOptions = this.e.getNewSeedlingCardOptions();
            Object obj = (newSeedlingCardOptions == null || (extensibleActionMap2 = newSeedlingCardOptions.getExtensibleActionMap()) == null) ? null : extensibleActionMap2.get("stateDuration");
            num = obj instanceof Integer ? (Integer) obj : null;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 5;
            }
        } else {
            Object obj2 = (seedlingUIData == null || (extensibleActionMap = seedlingUIData.getExtensibleActionMap()) == null) ? null : extensibleActionMap.get("stateDuration");
            num = obj2 instanceof Integer ? (Integer) obj2 : null;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 5;
            }
        }
        if (iIntValue <= 0) {
            return 5;
        }
        return iIntValue;
    }

    public final boolean J() {
        Map<Integer, Boolean> showHostMap;
        Map<Integer, Boolean> showHostMap2;
        NewSeedlingCardOptions newSeedlingCardOptions = this.e.getNewSeedlingCardOptions();
        int i = this.a;
        Boolean bool = (newSeedlingCardOptions == null || (showHostMap2 = newSeedlingCardOptions.getShowHostMap()) == null) ? null : showHostMap2.get(Integer.valueOf(i));
        SeedlingUIData seedlingUIData = this.G;
        Boolean bool2 = (seedlingUIData == null || (showHostMap = seedlingUIData.getShowHostMap()) == null) ? null : showHostMap.get(Integer.valueOf(i));
        SeedlingUIData seedlingUIData2 = this.G;
        Boolean boolValueOf = seedlingUIData2 != null ? Boolean.valueOf(seedlingUIData2.getShouldShow()) : null;
        if (this.G == null && bool == null && a()) {
            return true;
        }
        if (this.G == null && bool != null) {
            return bool.booleanValue();
        }
        if (bool2 != null) {
            return bool2.booleanValue();
        }
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        return false;
    }

    public final void K() {
        Boolean boolIsRequestShowPanel;
        Map<String, Object> extensibleActionMap;
        Map<String, Object> extensibleActionMap2;
        this.q = SystemClock.uptimeMillis();
        SeedlingUIData seedlingUIData = this.G;
        String dataSourcePkgName = seedlingUIData != null ? seedlingUIData.getDataSourcePkgName() : null;
        NewSeedlingCardOptions newSeedlingCardOptions = this.e.getNewSeedlingCardOptions();
        String dataSourcePkgName2 = newSeedlingCardOptions != null ? newSeedlingCardOptions.getDataSourcePkgName() : null;
        if (TextUtils.isEmpty(dataSourcePkgName) && TextUtils.isEmpty(dataSourcePkgName2)) {
            dataSourcePkgName = this.e.getHostPackage();
        } else if (TextUtils.isEmpty(dataSourcePkgName)) {
            dataSourcePkgName = dataSourcePkgName2;
        }
        this.I = dataSourcePkgName;
        this.o = F();
        NewSeedlingCardOptions newSeedlingCardOptions2 = this.e.getNewSeedlingCardOptions();
        Object obj = (newSeedlingCardOptions2 == null || (extensibleActionMap2 = newSeedlingCardOptions2.getExtensibleActionMap()) == null) ? null : extensibleActionMap2.get("hiddenIconList");
        String str = obj instanceof String ? (String) obj : null;
        SeedlingUIData seedlingUIData2 = this.G;
        Object obj2 = (seedlingUIData2 == null || (extensibleActionMap = seedlingUIData2.getExtensibleActionMap()) == null) ? null : extensibleActionMap.get("hiddenIconList");
        String str2 = obj2 instanceof String ? (String) obj2 : null;
        ArrayList arrayList = new ArrayList();
        int iIntValue = 0;
        if (this.G == null && str != null) {
            arrayList.addAll(StringsKt.D(str, new String[]{","}, 0, 6));
        } else if (str2 != null) {
            arrayList.addAll(StringsKt.D(str2, new String[]{","}, 0, 6));
        }
        com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "SeedlingDataModel", "getHiddenStatusIconList: " + arrayList, null, 8);
        this.l = arrayList;
        String strA = A();
        if (strA == null) {
            strA = "";
        }
        this.k = strA;
        if (E()) {
            SeedlingUIData seedlingUIData3 = this.G;
            if (seedlingUIData3 == null || (boolIsRequestShowPanel = seedlingUIData3.isRequestShowPanel()) == null) {
                NewSeedlingCardOptions newSeedlingCardOptions3 = this.e.getNewSeedlingCardOptions();
                boolIsRequestShowPanel = newSeedlingCardOptions3 != null ? newSeedlingCardOptions3.isRequestShowPanel() : null;
            }
            this.n = boolIsRequestShowPanel;
            NewSeedlingCardOptions newSeedlingCardOptions4 = this.e.getNewSeedlingCardOptions();
            Integer numValueOf = newSeedlingCardOptions4 != null ? Integer.valueOf(newSeedlingCardOptions4.getRemindLevel()) : null;
            SeedlingUIData seedlingUIData4 = this.G;
            if (seedlingUIData4 != null) {
                iIntValue = seedlingUIData4.getRemindLevel();
            } else if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            }
            this.m = iIntValue;
            this.f = J();
            this.g = D();
            this.j = H();
            this.h = I();
            this.i = G();
            this.r = SystemClock.uptimeMillis();
            this.w = B();
            this.u = z();
            this.v = y();
        }
        C();
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final boolean a() {
        return this.e.getServiceCategory() == 2;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final long b() {
        return this.B;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final float c() {
        return ((Number) x(Q, Float.valueOf(this.e.getScore()), 2, new com.oplus.systemui.livealert.classic.origin.m(4))).floatValue();
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final int d() {
        return this.m;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final String e() {
        return this.I;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof v) {
            return Intrinsics.areEqual(this.C, ((v) obj).C);
        }
        com.oplus.systemui.plugins.common.util.o.d("Origin", "SeedlingDataModel", "not seedling info " + (obj != null ? obj.getClass() : null), null, 8);
        return false;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final long f() {
        return this.q;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final int g() {
        return ((Number) x(Q, Integer.valueOf(this.e.getGroupPriority()), 1, new com.oplus.systemui.livealert.classic.origin.m(3))).intValue();
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final String getKey() {
        return this.C;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final SourceType getSourceType() {
        return SourceType.SOURCE_SEEDLING;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final int getUserId() {
        return this.b;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final boolean h() {
        return E();
    }

    public final int hashCode() {
        return this.C.hashCode();
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final LiveAlertType i() {
        return this.e.getSeedlingType() == 2 ? LiveAlertType.b : LiveAlertType.c;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final List j() {
        return L6.r0(this.K);
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final EntryType k() {
        return this.d;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final com.oplus.systemui.plugins.livealert.lib.j l() {
        return this.z;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final boolean m() {
        return !this.K.isEmpty();
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0071 A[PHI: r0
      0x0071: PHI (r0v34 java.lang.Integer) = (r0v21 java.lang.Integer), (r0v36 java.lang.Integer) binds: [B:23:0x0084, B:17:0x006f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final Map n() {
        Map<Integer, Integer> panelActionConfigMap;
        Integer cancelPanelActionConfig;
        int iIntValue;
        Pair pair = new Pair("stateDuration", Integer.valueOf(this.h));
        Pair pair2 = new Pair("remindImmersive", Integer.valueOf(this.i));
        Pair pair3 = new Pair("service_from", Integer.valueOf(this.j));
        Pair pair4 = new Pair("overrideTransition", Boolean.valueOf(this.o));
        Pair pair5 = new Pair("hiddenIconList", this.l);
        SeedlingUIData seedlingUIData = this.G;
        if (seedlingUIData == null || (panelActionConfigMap = seedlingUIData.getPanelActionConfigMap()) == null) {
            NewSeedlingCardOptions newSeedlingCardOptions = this.e.getNewSeedlingCardOptions();
            panelActionConfigMap = newSeedlingCardOptions != null ? newSeedlingCardOptions.getPanelActionConfigMap() : null;
            if (panelActionConfigMap == null) {
                panelActionConfigMap = kotlin.collections.a.E();
            }
        }
        Pair pair6 = new Pair("panelActionConfigMap", panelActionConfigMap);
        SeedlingUIData seedlingUIData2 = this.G;
        if (seedlingUIData2 == null || (cancelPanelActionConfig = seedlingUIData2.getCancelPanelActionConfig()) == null) {
            NewSeedlingCardOptions newSeedlingCardOptions2 = this.e.getNewSeedlingCardOptions();
            cancelPanelActionConfig = newSeedlingCardOptions2 != null ? newSeedlingCardOptions2.getCancelPanelActionConfig() : null;
            if (cancelPanelActionConfig != null) {
                iIntValue = cancelPanelActionConfig.intValue();
            } else {
                iIntValue = 1;
            }
        } else {
            iIntValue = cancelPanelActionConfig.intValue();
        }
        return kotlin.collections.a.K(pair, pair2, pair3, pair4, pair5, pair6, new Pair("cancelPanelActionConfig", Integer.valueOf(iIntValue)), new Pair("liveAlertService", this.u), new Pair("immersiveCardType", Integer.valueOf(this.v)), new Pair("requestLockScreenImmersive", Integer.valueOf(this.w)), new Pair("ignoreEntry", Integer.valueOf(this.x)), new Pair("milestoneMark", this.k));
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final String o() {
        return this.e.getHostPackage();
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final boolean p() {
        return this.p;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final String q() {
        return this.A;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final boolean r() {
        return this.f;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final boolean s() {
        return this.g;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final synchronized Bundle t() {
        CardCategory cardType;
        String des;
        String title;
        Bitmap icon;
        try {
            Bundle bundle = this.y;
            if (bundle != null) {
                return bundle;
            }
            Bundle bundle2 = new Bundle();
            bundle2.putString("serviceTitleName", this.t);
            bundle2.putInt("switchType", this.e.getSwitchType());
            bundle2.putInt("supportEntrance", this.e.getSupportEntrance());
            bundle2.putString("brandCode", this.e.getBrandCode());
            bundle2.putString(StatisticsTrackUtil.KEY_SERVICE_INSTANCE_ID, this.e.getServiceInstanceId());
            Long intentId = this.e.getIntentId();
            if (intentId != null) {
                bundle2.putLong("intentId", intentId.longValue());
            }
            String policy = this.e.getPolicy();
            if (policy != null) {
                bundle2.putString("policy", policy);
            }
            SeedlingUIData seedlingUIData = this.G;
            if (seedlingUIData != null && (icon = seedlingUIData.getIcon()) != null) {
                bundle2.putParcelable("icon", icon);
            }
            SeedlingUIData seedlingUIData2 = this.G;
            if (seedlingUIData2 != null && (title = seedlingUIData2.getTitle()) != null) {
                bundle2.putString("title", title);
            }
            SeedlingUIData seedlingUIData3 = this.G;
            if (seedlingUIData3 != null && (des = seedlingUIData3.getDes()) != null) {
                bundle2.putString("des", des);
            }
            Card card = this.E;
            if (card != null && (cardType = card.getCardType()) != null) {
                bundle2.putInt("cardType", cardType.ordinal());
            }
            this.y = bundle2;
            return bundle2;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final long u() {
        return this.r;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final Boolean v() {
        return this.n;
    }

    public final void w() {
        Object obj;
        Context context;
        ViewSize viewSize;
        com.oplus.systemui.plugins.common.util.o.t("Origin", "SeedlingDataModel", "destroy_" + this.d + ": " + this.C + " " + this.s + ",state: " + this.H + ", card: " + this.E + " ");
        Trace.traceBegin(Trace.TRACE_TAG_VIEW, "destroy");
        com.heytap.log.config.a aVar = this.L;
        if (aVar != null) {
            LinkedList linkedList = (LinkedList) aVar.c;
            D runnable = (D) linkedList.peek();
            if (runnable != null) {
                Handler handler = com.oplus.systemui.plugins.common.util.n.a;
                Intrinsics.checkNotNullParameter(runnable, "runnable");
                com.oplus.systemui.plugins.common.util.n.a.removeCallbacks(runnable);
            }
            linkedList.clear();
            ((LinkedList) aVar.b).clear();
        }
        if (this.s) {
            this.H = 3;
            Card card = this.E;
            if (card != null) {
                card.onHide();
            }
            Card card2 = this.E;
            if (card2 != null) {
                card2.onDestroy();
            }
            Card card3 = this.E;
            if (card3 != null) {
                card3.onUnsubscribe();
            }
        } else {
            boolean z = this.H == 3;
            this.H = 3;
            this.J = 0;
            ArrayList arrayList = this.K;
            if (this.a == 16) {
                int size = arrayList.size();
                int i = 0;
                do {
                    if (i >= size) {
                        obj = null;
                        break;
                    }
                    obj = arrayList.get(i);
                    i++;
                    viewSize = ((F) obj).c;
                    if (viewSize == ViewSize.e) {
                        break;
                    }
                } while (viewSize != ViewSize.d);
                F f = (F) obj;
                if (f != null) {
                    v vVar = f.b;
                    if (vVar.d == EntryType.ENTRY_NOTIFICATION) {
                        com.oplus.systemui.plugins.common.util.o.t("Notification", "SeedlingViewWrapper", "destroy, key=" + vVar.C + ", isShowing=" + f.g);
                        View viewF = f.f(true);
                        if (viewF != null && (context = viewF.getContext()) != null) {
                            f.I(context);
                        }
                        View viewF2 = f.f(true);
                        if (viewF2 != null) {
                            viewF2.removeOnAttachStateChangeListener(f.l);
                        }
                        f.h = false;
                    }
                }
            }
            if (!z) {
                Card card4 = this.E;
                if (card4 != null) {
                    card4.onDestroy();
                }
                Card card5 = this.E;
                if (card5 != null) {
                    card5.onUnsubscribe();
                }
            }
            Card card6 = this.E;
            if (card6 != null) {
                card6.release();
            }
            this.E = null;
            C();
            this.F = null;
            this.G = null;
            C();
            arrayList.clear();
            this.D = null;
        }
        Trace.traceEnd(Trace.TRACE_TAG_VIEW);
    }

    public final Object x(String str, Number number, int i, Function1 function1) {
        Object next;
        List listD;
        if (str.length() > 0) {
            try {
                Iterator it = StringsKt.D(str, new String[]{","}, 0, 6).iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!StringsKt.p((String) next, this.A));
                String str2 = (String) next;
                if (str2 != null && (listD = StringsKt.D(str2, new String[]{":"}, 0, 6)) != null) {
                    List list = listD.size() > i ? listD : null;
                    if (list != null) {
                        return function1.invoke(list.get(i));
                    }
                }
            } catch (Throwable th) {
                kotlin.b.a(th);
            }
        }
        return number;
    }

    public final int y() {
        Integer num;
        Map<String, Object> extensibleActionMap;
        Map<String, Object> extensibleActionMap2;
        SeedlingUIData seedlingUIData = this.G;
        if (seedlingUIData != null) {
            Object obj = (seedlingUIData == null || (extensibleActionMap = seedlingUIData.getExtensibleActionMap()) == null) ? null : extensibleActionMap.get("immersiveCardType");
            num = obj instanceof Integer ? (Integer) obj : null;
            if (num != null) {
                return num.intValue();
            }
            return -1;
        }
        NewSeedlingCardOptions newSeedlingCardOptions = this.e.getNewSeedlingCardOptions();
        Object obj2 = (newSeedlingCardOptions == null || (extensibleActionMap2 = newSeedlingCardOptions.getExtensibleActionMap()) == null) ? null : extensibleActionMap2.get("immersiveCardType");
        num = obj2 instanceof Integer ? (Integer) obj2 : null;
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    public final String z() {
        String str;
        Map<String, Object> extensibleActionMap;
        Map<String, Object> extensibleActionMap2;
        SeedlingUIData seedlingUIData = this.G;
        if (seedlingUIData != null) {
            Object obj = (seedlingUIData == null || (extensibleActionMap = seedlingUIData.getExtensibleActionMap()) == null) ? null : extensibleActionMap.get("liveAlertService");
            str = obj instanceof String ? (String) obj : null;
            return str == null ? "" : str;
        }
        NewSeedlingCardOptions newSeedlingCardOptions = this.e.getNewSeedlingCardOptions();
        Object obj2 = (newSeedlingCardOptions == null || (extensibleActionMap2 = newSeedlingCardOptions.getExtensibleActionMap()) == null) ? null : extensibleActionMap2.get("liveAlertService");
        str = obj2 instanceof String ? (String) obj2 : null;
        return str == null ? "" : str;
    }
}
