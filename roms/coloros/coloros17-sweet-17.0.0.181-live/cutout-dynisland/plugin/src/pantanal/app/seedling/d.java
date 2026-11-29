package pantanal.app.seedling;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.ArrayMap;
import android.util.LruCache;
import androidx.core.content.FileProvider;
import com.coui.appcompat.vibrateutil.VibrateUtils;
import com.oplus.os.OplusBuild;
import com.oplus.pantanal.log.common.ILog;
import com.oplus.seedling.sdk.manager.ISeedlingManager;
import com.oplus.seedling.sdk.seedling.ISeedling;
import com.oplus.seedling.sdk.seedling.SeedlingIntent;
import com.oplus.systemui.plugins.r8.AbstractC0130dl;
import com.oplus.systemui.plugins.r8.AbstractC0684xi;
import com.oplus.systemui.plugins.r8.C0074bl;
import com.oplus.systemui.plugins.r8.C0161ep;
import com.oplus.systemui.plugins.r8.C0440op;
import com.oplus.systemui.plugins.r8.C0676xa;
import com.oplus.systemui.plugins.r8.C0730z8;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.r8.L6;
import com.oplus.systemui.plugins.r8.Oh;
import com.oplus.systemui.plugins.r8.Rh;
import com.oplus.systemui.plugins.r8.Sk;
import com.oplus.systemui.plugins.r8.Tk;
import com.oplus.systemui.plugins.r8.Ui;
import com.oplus.systemui.plugins.r8.Ze;
import com.oplus.systemui.plugins.r8.Zk;
import com.oplus.systemui.plugins.r8.fr;
import com.pantanal.server.content.upkmanage.entity.UpkEntity;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import pantanal.app.bean.CardViewInfo;
import pantanal.app.bean.CardViewInfoKt;
import pantanal.app.bean.EntranceKt;
import pantanal.decision.IServiceDecision;
import pantanal.decision.ServiceInfo;

/* JADX INFO: loaded from: classes.dex */
public final class d {
    public final CardViewInfo a;
    public final Sk b;
    public final b c;
    public final Tk d;
    public final String e;
    public final IServiceDecision f;
    public final String g;
    public volatile byte[] h;
    public volatile boolean i;
    public volatile boolean j;
    public volatile boolean k;
    public volatile boolean l;
    public volatile boolean m;
    public final CopyOnWriteArrayList n;
    public final InterfaceC0206ge o;
    public final InterfaceC0206ge p;
    public volatile ISeedling q;
    public Function0 r;
    public String s;
    public final c t;

    public d(CardViewInfo cardInfo, Sk loadCallback, b card, Tk tk, String cardUniqueKey, IServiceDecision iServiceDecision) {
        Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
        Intrinsics.checkNotNullParameter(loadCallback, "loadCallback");
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(cardUniqueKey, "cardUniqueKey");
        this.a = cardInfo;
        this.b = loadCallback;
        this.c = card;
        this.d = tk;
        this.e = cardUniqueKey;
        this.f = iServiceDecision;
        this.g = "";
        this.n = new CopyOnWriteArrayList();
        this.o = kotlin.a.b(new Function0<Handler>() { // from class: pantanal.app.seedling.SeedlingEngine$handler$2
            @Override // kotlin.jvm.functions.Function0
            public final Handler invoke() {
                return new Handler(Looper.getMainLooper());
            }
        });
        this.p = kotlin.a.b(new Function0<Runnable>() { // from class: pantanal.app.seedling.SeedlingEngine$delayNotifyTask$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Runnable invoke() {
                return new Zk(this.this$0, 1);
            }
        });
        this.s = "";
        this.g = com.heytap.log.a.g(cardInfo.getServiceId(), "_", CardViewInfoKt.generateUniqueCardKey(cardInfo));
        this.t = new c(this);
    }

    public static final void a(d dVar, int i, String str) {
        dVar.getClass();
        ILog.DefaultImpls.i$default(Oh.b, "SeedCardEngine", dVar.e + ",handleLoadFailed,errorCode = " + i + ",msg= " + str, false, null, false, 0, false, null, 252, null);
        dVar.j = false;
        dVar.k = false;
        dVar.b.onError(i, str);
        dVar.e();
    }

    /* JADX WARN: Code duplicated, block: B:127:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:128:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:133:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:140:0x0409  */
    /* JADX WARN: Code duplicated, block: B:142:0x041b  */
    /* JADX WARN: Code duplicated, block: B:143:0x0424  */
    /* JADX WARN: Code duplicated, block: B:147:0x0482  */
    /* JADX WARN: Code duplicated, block: B:157:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:20:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:97:0x031a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v26, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v30, types: [T, com.oplus.systemui.plugins.r8.op] */
    /* JADX WARN: Type inference failed for: r10v9, types: [T, com.oplus.systemui.plugins.r8.op] */
    public final SeedlingIntent b() {
        int size;
        ServiceInfo serviceInfo;
        ArrayMap<String, Object> extras;
        List<ServiceInfo> cacheRecommendList;
        Object next;
        com.oplus.seedling.sdk.recommendlist.ServiceInfo serviceInfo2;
        Object obj;
        UpkEntity upkEntityE;
        Object objA;
        UpkEntity upkEntityA;
        String filesDirectoryPath;
        Object objPutIfAbsent;
        String strV;
        String strStringPlus;
        C0676xa c0676xaC;
        String canonicalPath;
        Map.Entry entry;
        String path;
        String strSubstring;
        Uri uriBuild;
        String path2;
        String serviceId = this.a.getServiceId();
        CardViewInfo cardViewInfo = this.a;
        if (cardViewInfo.getSize() == 0) {
            Integer num = (Integer) L6.c0(cardViewInfo.getSizeList());
            size = num != null ? num.intValue() : 0;
        } else {
            size = cardViewInfo.getSize();
        }
        int size2 = cardViewInfo.getSize();
        List<Integer> sizeList = cardViewInfo.getSizeList();
        StringBuilder sb = new StringBuilder();
        com.heytap.log.a.y(sb, this.e, ",getCardSize resultSize:", size, ", originSize:");
        sb.append(size2);
        sb.append(", sizeList:");
        sb.append(sizeList);
        ILog.DefaultImpls.v$default(Oh.b, "SeedCardEngine", sb.toString(), false, null, false, 0, false, null, 252, null);
        List<Integer> sizeList2 = this.a.getSizeList();
        String initData = this.a.getInitData();
        boolean allowUIBackground = this.a.getAllowUIBackground();
        long timestamp = this.a.getTimestamp();
        boolean z = !this.a.isRecommend();
        CardViewInfo cardViewInfo2 = this.a;
        if (cardViewInfo2.getExtraData() != null) {
            extras = cardViewInfo2.getExtraData();
        } else {
            ServiceInfo serviceInfo3 = cardViewInfo2.getServiceInfo();
            if ((serviceInfo3 != null ? serviceInfo3.getExtras() : null) != null) {
                ServiceInfo serviceInfo4 = cardViewInfo2.getServiceInfo();
                if (serviceInfo4 != null) {
                    extras = serviceInfo4.getExtras();
                } else {
                    extras = null;
                }
            } else {
                IServiceDecision iServiceDecision = this.f;
                if (iServiceDecision == null || (cacheRecommendList = iServiceDecision.getCacheRecommendList()) == null) {
                    serviceInfo = null;
                } else {
                    Iterator<T> it = cacheRecommendList.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!Intrinsics.areEqual(((ServiceInfo) next).getServiceId(), cardViewInfo2.getServiceId()));
                    serviceInfo = (ServiceInfo) next;
                }
                if ((serviceInfo != null ? serviceInfo.getExtras() : null) != null) {
                    extras = serviceInfo.getExtras();
                } else {
                    extras = null;
                }
            }
        }
        if (extras == null) {
            extras = new ArrayMap<>();
        }
        boolean zIsAbnormal = this.a.isAbnormal();
        boolean zIsEntranceTriggerCardClick = this.a.isEntranceTriggerCardClick();
        ArrayMap<String, Object> extraDataToEngine = this.a.getExtraDataToEngine();
        List<ArrayMap<String, Object>> extraDataToEngineList = this.a.getExtraDataToEngineList();
        ServiceInfo serviceInfo5 = this.a.getServiceInfo();
        if (serviceInfo5 == null) {
            serviceInfo2 = null;
        } else {
            String serviceId2 = serviceInfo5.getServiceId();
            int serviceType = serviceInfo5.getServiceType();
            List<Integer> supportCardSizes = serviceInfo5.getSupportCardSizes();
            float score = serviceInfo5.getScore();
            int supportEntrance = serviceInfo5.getSupportEntrance();
            String initData2 = serviceInfo5.getInitData();
            long timeStamp = serviceInfo5.getTimeStamp();
            long versionCode = serviceInfo5.getVersionCode();
            int iIsParamsSendToSeedling = serviceInfo5.isParamsSendToSeedling();
            boolean cannotReduceRecommend = serviceInfo5.getCannotReduceRecommend();
            boolean forceRebuild = serviceInfo5.getForceRebuild();
            int serviceCategory = serviceInfo5.getServiceCategory();
            int channelType = serviceInfo5.getChannelType();
            int intentCategory = serviceInfo5.getIntentCategory();
            boolean zIsGuaranteedCard = serviceInfo5.isGuaranteedCard();
            int seedlingType = serviceInfo5.getSeedlingType();
            String subdomain = serviceInfo5.getSubdomain();
            if (subdomain == null) {
                subdomain = "";
            }
            serviceInfo2 = new com.oplus.seedling.sdk.recommendlist.ServiceInfo(serviceId2, serviceType, supportCardSizes, score, supportEntrance, initData2, timeStamp, versionCode, iIsParamsSendToSeedling, cannotReduceRecommend, forceRebuild, serviceCategory, channelType, intentCategory, zIsGuaranteedCard, seedlingType, subdomain, serviceInfo5.getHostPackage(), serviceInfo5.getExtras(), null, serviceInfo5.getInstanceId(), serviceInfo5.getNewSeedlingCardOptions(), serviceInfo5.getIntentId(), serviceInfo5.getPolicy(), serviceInfo5.getSizeToCardType(), serviceInfo5.getCloudRemindSwitch(), 0, null, 201850880, null);
        }
        SeedlingIntent seedlingIntent = new SeedlingIntent(serviceId, size, sizeList2, initData, allowUIBackground, timestamp, z, extras, zIsAbnormal, zIsEntranceTriggerCardClick, extraDataToEngine, extraDataToEngineList, serviceInfo2, this.d, this.e);
        CardViewInfo cardViewInfo3 = this.a;
        String cardUiData = cardViewInfo3.getCardUiData();
        if (cardUiData == null || cardUiData.length() == 0) {
            ILog.DefaultImpls.i$default(Oh.b, "SeedCardEngine", "fillCardUiData do nothing!", false, null, false, 0, false, null, 252, null);
        } else {
            ArrayMap<String, Object> extraData = seedlingIntent.getExtraData();
            Object obj2 = extraData != null ? extraData.get(CardViewInfoKt.KEY_CARD_UI_DATA) : null;
            String str = obj2 instanceof String ? (String) obj2 : null;
            if (str == null || str.length() == 0) {
                String cardUiData2 = cardViewInfo3.getCardUiData();
                int length = cardUiData2 != null ? cardUiData2.length() : 0;
                ArrayMap<String, Object> extraData2 = seedlingIntent.getExtraData();
                if (extraData2 == null) {
                    extraData2 = new ArrayMap<>();
                }
                extraData2.put(CardViewInfoKt.KEY_CARD_UI_DATA, "{\"initData\":" + cardViewInfo3.getCardUiData() + "}");
                seedlingIntent.setExtraData(extraData2);
                ILog.DefaultImpls.i$default(Oh.b, "SeedCardEngine", "fillCardUiData done,extraData = " + extraData2 + ",dataLength=" + length, false, null, false, 0, false, null, 252, null);
            } else {
                ILog.DefaultImpls.i$default(Oh.b, "SeedCardEngine", com.heytap.log.a.C("extraData already has value = ", str, ",do nothing!"), false, null, false, 0, false, null, 252, null);
            }
        }
        CardViewInfoKt.getLoadEvent(this.a).a(VibrateUtils.STRENGTH_OFFSET, 40, false);
        Oh oh = Oh.b;
        ILog.DefaultImpls.i$default(oh, "SeedCardEngine", this.e + ",buildSeedCardIntent,thread= " + Thread.currentThread().getName() + ", intent = " + seedlingIntent, false, null, false, 0, false, null, 252, null);
        if (this.a.getEnableQueryUpkPathForEngine()) {
            C0730z8 c0730z8 = com.pantanal.server.content.sdk.a.c;
            c0730z8.j();
            String serviceId3 = seedlingIntent.getServiceId();
            ServiceInfo serviceInfo6 = this.a.getServiceInfo();
            Long lValueOf = serviceInfo6 != null ? Long.valueOf(serviceInfo6.getVersionCode()) : null;
            obj = null;
            Ze.e("StaticSdk", Intrinsics.stringPlus("[intent_trace] staticEntrance_get_intent_trace_context_from_SeedlingSDK is:", null));
            C0161ep c0161ep = com.pantanal.server.content.upkmanage.base.a.f;
            com.pantanal.server.content.upkmanage.base.a aVar = com.pantanal.server.content.upkmanage.base.a.g;
            if (aVar == null) {
                synchronized (c0161ep) {
                    aVar = com.pantanal.server.content.upkmanage.base.a.g;
                    if (aVar == null) {
                        aVar = new com.pantanal.server.content.upkmanage.base.a();
                        com.pantanal.server.content.upkmanage.base.a.g = aVar;
                    }
                }
            }
            Context context = c0730z8.h();
            Intrinsics.checkNotNullParameter(context, "context");
            Ze.e("UpkBusiness", Intrinsics.stringPlus("updateToLatestVersion, serviceId: ", serviceId3));
            if (serviceId3 == null) {
                upkEntityA = null;
            } else {
                String str2 = AbstractC0684xi.a;
                Intrinsics.checkNotNullParameter(serviceId3, "serviceId");
                Ze.e("PresetCardHelper", Intrinsics.stringPlus("isNeedInterceptUPKGet: serviceId: ", serviceId3));
                boolean zContains = serviceId3.length() == 0 ? false : AbstractC0684xi.b.keySet().contains(serviceId3);
                Ze.a("UpkBusiness", Intrinsics.stringPlus("isNeedInterceptUPKGet: ", Boolean.valueOf(zContains)));
                if (zContains) {
                    File fileA = Intrinsics.areEqual(serviceId3, "53687756602") ? com.pantanal.server.content.utils.b.b() >= 34 ? AbstractC0684xi.a(context, serviceId3) : AbstractC0684xi.c(context, serviceId3) : com.pantanal.server.content.utils.b.c() ? AbstractC0684xi.a(context, serviceId3) : AbstractC0684xi.c(context, serviceId3);
                    Intrinsics.checkNotNullParameter(serviceId3, "serviceId");
                    if (fileA == null) {
                        Ze.c("PresetCardHelper", "getUPKHash: upk hash is null");
                    } else {
                        String str3 = (String) AbstractC0684xi.b.get(serviceId3);
                        if (str3 == null || str3.length() == 0) {
                            Ze.a("PresetCardHelper", "getUPKHash:upkName is null");
                        } else {
                            strV = fr.v(fileA);
                        }
                        Intrinsics.checkNotNullParameter(context, "context");
                        strStringPlus = Intrinsics.stringPlus(context.getPackageName(), ".upk.FileProvider");
                        if (fileA == null) {
                            Ze.a("PresetCardHelper", "getUPKFileUri: upk file is null");
                            uriBuild = null;
                        } else {
                            c0676xaC = FileProvider.c(context, strStringPlus);
                            try {
                                canonicalPath = fileA.getCanonicalPath();
                                entry = null;
                                for (Map.Entry entry2 : c0676xaC.b.entrySet()) {
                                    path2 = ((File) entry2.getValue()).getPath();
                                    if (!C0676xa.a(canonicalPath, path2) && (entry == null || path2.length() > ((File) entry.getValue()).getPath().length())) {
                                        entry = entry2;
                                    }
                                }
                                if (entry != null) {
                                    throw new IllegalArgumentException(com.heytap.log.a.B("Failed to find configured root that contains ", canonicalPath));
                                }
                                path = ((File) entry.getValue()).getPath();
                                if (path.endsWith("/")) {
                                    strSubstring = canonicalPath.substring(path.length());
                                } else {
                                    strSubstring = canonicalPath.substring(path.length() + 1);
                                }
                                uriBuild = new Uri.Builder().scheme("content").authority(c0676xaC.a).encodedPath(Uri.encode((String) entry.getKey()) + '/' + Uri.encode(strSubstring, "/")).build();
                            } catch (IOException unused) {
                                throw new IllegalArgumentException("Failed to resolve canonical path for " + fileA);
                            }
                        }
                        StringBuilder sb2 = new StringBuilder("buildNewPhoneSceneUPKEntity: serviceID:");
                        sb2.append(serviceId3);
                        sb2.append("  upkHash:");
                        sb2.append((Object) strV);
                        sb2.append(", upkCopy == null: ");
                        sb2.append(fileA == null);
                        Ze.e("UpkBusiness", sb2.toString());
                        if (serviceId3.length() != 0 || fileA == null || strV == null || strV.length() == 0) {
                            upkEntityA = null;
                        } else {
                            C0440op c0440op = new C0440op();
                            c0440op.b = serviceId3;
                            c0440op.c = strV;
                            c0440op.a = uriBuild;
                            upkEntityA = aVar.a(context, c0440op);
                            Ze.a("UpkBusiness", "buildNewPhoneSceneUPKEntity:upkEntity: " + upkEntityA + ' ');
                        }
                    }
                    strV = null;
                    Intrinsics.checkNotNullParameter(context, "context");
                    strStringPlus = Intrinsics.stringPlus(context.getPackageName(), ".upk.FileProvider");
                    if (fileA == null) {
                        Ze.a("PresetCardHelper", "getUPKFileUri: upk file is null");
                        uriBuild = null;
                    } else {
                        c0676xaC = FileProvider.c(context, strStringPlus);
                        canonicalPath = fileA.getCanonicalPath();
                        entry = null;
                        while (r10.hasNext()) {
                            path2 = ((File) entry2.getValue()).getPath();
                            if (!C0676xa.a(canonicalPath, path2)) {
                            }
                        }
                        if (entry != null) {
                            throw new IllegalArgumentException(com.heytap.log.a.B("Failed to find configured root that contains ", canonicalPath));
                        }
                        path = ((File) entry.getValue()).getPath();
                        if (path.endsWith("/")) {
                            strSubstring = canonicalPath.substring(path.length());
                        } else {
                            strSubstring = canonicalPath.substring(path.length() + 1);
                        }
                        uriBuild = new Uri.Builder().scheme("content").authority(c0676xaC.a).encodedPath(Uri.encode((String) entry.getKey()) + '/' + Uri.encode(strSubstring, "/")).build();
                    }
                    StringBuilder sb3 = new StringBuilder("buildNewPhoneSceneUPKEntity: serviceID:");
                    sb3.append(serviceId3);
                    sb3.append("  upkHash:");
                    sb3.append((Object) strV);
                    sb3.append(", upkCopy == null: ");
                    sb3.append(fileA == null);
                    Ze.e("UpkBusiness", sb3.toString());
                    if (serviceId3.length() != 0) {
                        upkEntityA = null;
                    } else {
                        C0440op c0440op2 = new C0440op();
                        c0440op2.b = serviceId3;
                        c0440op2.c = strV;
                        c0440op2.a = uriBuild;
                        upkEntityA = aVar.a(context, c0440op2);
                        Ze.a("UpkBusiness", "buildNewPhoneSceneUPKEntity:upkEntity: " + upkEntityA + ' ');
                    }
                } else {
                    ConcurrentHashMap concurrentHashMap = aVar.d;
                    Object serviceIdLock = concurrentHashMap.get(serviceId3);
                    if (serviceIdLock == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(serviceId3, (serviceIdLock = new Object()))) != null) {
                        serviceIdLock = objPutIfAbsent;
                    }
                    Intrinsics.checkNotNullExpressionValue(serviceIdLock, "serviceIdLock");
                    synchronized (serviceIdLock) {
                        try {
                            com.pantanal.server.content.upkmanage.protocol.a aVar2 = (com.pantanal.server.content.upkmanage.protocol.a) aVar.b.getValue();
                            aVar2.getClass();
                            Intrinsics.checkNotNullParameter(serviceId3, "serviceId");
                            try {
                                upkEntityE = aVar2.a().e(serviceId3);
                                try {
                                    objA = Unit.a;
                                } catch (Throwable th) {
                                    th = th;
                                    objA = kotlin.b.a(th);
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                upkEntityE = null;
                            }
                            Throwable thA = Result.a(objA);
                            if (thA != null) {
                                Ze.c("UpkDaoRoomImpl", Intrinsics.stringPlus("selectByServiceId exception:", thA.getMessage()));
                            }
                            aVar.a.a(context, upkEntityE);
                            com.pantanal.server.content.decision.a.c.getClass();
                            Long lI = com.pantanal.server.content.decision.a.i(serviceId3);
                            if (lI != null || lValueOf == null) {
                                lValueOf = lI;
                            } else {
                                Ze.e("UpkBusiness", Intrinsics.stringPlus("serviceVersionCode:", lValueOf));
                            }
                            Ref.ObjectRef objectRef = new Ref.ObjectRef();
                            Ui ui = new Ui(serviceId3, lValueOf);
                            if (lValueOf == null || lValueOf.longValue() == 0 || aVar.e.get(ui) == null || upkEntityE == null) {
                                objectRef.element = aVar.b(context, serviceId3, lValueOf);
                            } else if (aVar.e.get(ui) != null) {
                                Ze.a("UpkBusiness", "query upkInfo from local");
                                ?? r10 = aVar.e.get(ui);
                                objectRef.element = r10;
                                if (AbstractC0130dl.a(serviceId3, ((C0440op) r10).c) || upkEntityE.getVersionCode() != ((C0440op) objectRef.element).f) {
                                    objectRef.element = aVar.b(context, serviceId3, lValueOf);
                                }
                            }
                            if (((C0440op) objectRef.element) == null) {
                                Ze.g("UpkBusiness", Intrinsics.stringPlus("upkInfo from ums is null, return db data, upkEntity:", upkEntityE));
                            } else {
                                if (upkEntityE != null && (filesDirectoryPath = upkEntityE.getFilesDirectoryPath()) != null && filesDirectoryPath.length() != 0) {
                                    File file = new File(upkEntityE.getFilesDirectoryPath());
                                    if (file.exists() && file.isDirectory()) {
                                        Ze.b("UpkBusiness", Intrinsics.stringPlus("dir is exist,path:", upkEntityE.getFilesDirectoryPath()));
                                        File[] fileArrListFiles = file.listFiles();
                                        if (fileArrListFiles != null && fileArrListFiles.length != 0) {
                                            if (AbstractC0130dl.a(serviceId3, ((C0440op) objectRef.element).c) || upkEntityE.getVersionCode() != ((C0440op) objectRef.element).f) {
                                                Ze.e("UpkBusiness", "upk is not the newest and compatible, delete it,old code:" + upkEntityE.getVersionCode() + ",new code:" + ((C0440op) objectRef.element).f);
                                                UpkEntity upkEntity = (UpkEntity) com.pantanal.server.content.sdk.a.m.get(serviceId3);
                                                if (upkEntity == null || upkEntity.getUseCount() <= 0) {
                                                    com.pantanal.server.content.upkmanage.protocol.a aVar3 = (com.pantanal.server.content.upkmanage.protocol.a) aVar.b.getValue();
                                                    int versionCode2 = upkEntityE.getVersionCode();
                                                    aVar3.getClass();
                                                    Intrinsics.checkNotNullParameter(serviceId3, "serviceId");
                                                    Ze.a("UpkDaoRoomImpl", Intrinsics.stringPlus("old upk,update db flag 1,serviceId:", serviceId3));
                                                    aVar3.a().d(versionCode2, serviceId3);
                                                }
                                            } else {
                                                Ze.e("UpkBusiness", Intrinsics.stringPlus("upk is the newest filesDirectoryPath: ", upkEntityE.getFilesDirectoryPath()));
                                            }
                                        }
                                    }
                                }
                                Ze.b("UpkBusiness", "file not exist,copy and unzip upk file");
                                upkEntityA = aVar.a(context, (C0440op) objectRef.element);
                                if (upkEntityA == null) {
                                    Ze.g("UpkBusiness", "copyAndUnzipUpk failed, return null");
                                    LruCache lruCache = aVar.e;
                                    String str4 = ((C0440op) objectRef.element).b;
                                    Intrinsics.checkNotNull(str4);
                                    lruCache.remove(new Ui(str4, Long.valueOf(((C0440op) objectRef.element).f)));
                                    upkEntityA = null;
                                } else {
                                    String filesDirectoryPath2 = upkEntityA.getFilesDirectoryPath();
                                    String str5 = ((C0440op) objectRef.element).c;
                                    ConcurrentHashMap concurrentHashMap2 = AbstractC0130dl.a;
                                    synchronized (AbstractC0130dl.class) {
                                        Intrinsics.checkNotNullParameter(serviceId3, "serviceId");
                                        AbstractC0130dl.a.put(serviceId3, str5);
                                    }
                                    Ze.a("UpkBusiness", Intrinsics.stringPlus("newest upk filesDirectoryPath: ", filesDirectoryPath2));
                                }
                            }
                            upkEntityA = upkEntityE;
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                }
            }
            Ze.a("StaticSdk", Intrinsics.stringPlus("upkEntity info:", upkEntityA));
            String strC = com.pantanal.server.content.utils.a.c(upkEntityA);
            ArrayMap<String, Object> extraData3 = seedlingIntent.getExtraData();
            if (extraData3 == null) {
                extraData3 = new ArrayMap<>();
            }
            extraData3.put("upkEntityJson", strC);
            seedlingIntent.setExtraData(extraData3);
            ILog.DefaultImpls.i$default(Oh.b, "SeedCardEngine", "fillUpkEntityInfo,UPK INFO = " + upkEntityA, false, null, false, 0, false, null, 252, null);
        } else {
            ILog.DefaultImpls.i$default(oh, "SeedCardEngine", "fillUpkEntityInfo, not enableQueryUpkPathForEngine", false, null, false, 0, false, null, 252, null);
            obj = null;
        }
        Oh oh2 = Oh.b;
        String str6 = this.e;
        ArrayMap<String, Object> extraData4 = seedlingIntent.getExtraData();
        ILog.DefaultImpls.d$default(oh2, "SeedCardEngine", str6 + ", buildSeedCardIntent upkEntityJson = " + (extraData4 != null ? extraData4.get("upkEntityJson") : obj), false, null, false, 0, false, null, 252, null);
        return seedlingIntent;
    }

    public final void c() {
        if (!this.m) {
            ILog.DefaultImpls.v$default(Oh.b, "SeedCardEngine", com.heytap.log.a.f(this.e, ", checkShouldNotifySuccess, isWaitingCardData is false,do nothing."), false, null, false, 0, false, null, 252, null);
            return;
        }
        Oh oh = Oh.b;
        ILog.DefaultImpls.v$default(oh, "SeedCardEngine", com.heytap.log.a.f(this.e, ", checkShouldNotifySuccess, card data come,do notify load success."), false, null, false, 0, false, null, 252, null);
        this.m = false;
        ((Handler) this.o.getValue()).removeCallbacks((Runnable) this.p.getValue());
        if (this.q != null) {
            Sk sk = this.b;
            ISeedling iSeedling = this.q;
            Intrinsics.checkNotNull(iSeedling);
            sk.onSuccess(iSeedling.getView());
            return;
        }
        ILog.DefaultImpls.i$default(oh, "SeedCardEngine", this.e + ", checkShouldNotifySuccess, iSeedling is null,do nothing,isReleased=" + this.l, false, null, false, 0, false, null, 252, null);
    }

    public final boolean d() {
        if (this.q == null) {
            return true;
        }
        ILog.DefaultImpls.i$default(Oh.b, "SeedCardEngine", com.heytap.log.a.f(this.e, ", checkSeedLingManagerCanStartLoadCard,iSeedling != null,start to doUpdateCardData"), false, null, false, 0, false, null, 252, null);
        f();
        return false;
    }

    public final void e() {
        ILog.DefaultImpls.i$default(Oh.b, "SeedCardEngine", this.e + ",clearPendingTasks begin,pendingTasks size = " + this.n.size(), false, null, false, 0, false, null, 252, null);
        synchronized (this.n) {
            this.n.clear();
            Unit unit = Unit.a;
        }
    }

    public final void f() {
        byte[] bArr;
        Object objA;
        int i = 0;
        if (this.q == null) {
            ILog.DefaultImpls.w$default(Oh.b, "SeedCardEngine", com.heytap.log.a.f(this.e, ",doUpdateCardData failed, iSeedling is null."), false, null, false, 0, false, null, 252, null);
            return;
        }
        if (this.h == null || ((bArr = this.h) != null && bArr.length == 0)) {
            ILog.DefaultImpls.w$default(Oh.b, "SeedCardEngine", com.heytap.log.a.f(this.e, ",doUpdateCardData failed,uiData is empty."), false, null, false, 0, false, null, 252, null);
            return;
        }
        try {
            boolean z = OplusBuild.VERSION.SDK_VERSION >= 33;
            ILog.DefaultImpls.v$default(Oh.b, "OSUtils", "checkIsAboveOSVersion14.1, above T, result=" + z, false, null, false, 0, false, null, 252, null);
            objA = Boolean.valueOf(z);
        } catch (Throwable th) {
            objA = kotlin.b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            ILog.DefaultImpls.e$default(Oh.b, "OSUtils", com.heytap.log.a.B("checkIsAboveOSVersion14.1 error, return false, msg:", thA.getMessage()), false, null, false, 0, false, null, 252, null);
        }
        Boolean bool = Boolean.FALSE;
        if (objA instanceof Result.Failure) {
            objA = bool;
        }
        if (((Boolean) objA).booleanValue()) {
            k();
            return;
        }
        Zk runnable = new Zk(this, i);
        InterfaceC0206ge interfaceC0206ge = com.pantanal.fundation.internal.utils.a.a;
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        if (Intrinsics.areEqual(Looper.getMainLooper(), Looper.myLooper())) {
            runnable.run();
        } else {
            ((Handler) com.pantanal.fundation.internal.utils.a.a.getValue()).post(runnable);
        }
    }

    public final void g(Context context) {
        Rh rh = a.a;
        synchronized (a.class) {
            ISeedlingManager iSeedlingManagerA = a.a(this.a.getEntrance());
            if (iSeedlingManagerA == null) {
                ILog.DefaultImpls.i$default(Oh.b, "SeedCardEngine", this.e + ", obtainDefaultView: seedlingManager is null,maybe initializing,add pending callback and startSeedling later.", false, null, false, 0, false, null, 252, null);
                a.b = this.a.getEnableQueryUpkPathForEngine();
                C0074bl callback = new C0074bl(this, context);
                Intrinsics.checkNotNullParameter(callback, "callback");
                a.f.add(callback);
                return;
            }
            Unit unit = Unit.a;
            SeedlingIntent seedlingIntentB = b();
            ILog.DefaultImpls.i$default(Oh.b, "SeedCardEngine", this.e + ", obtainDefaultView,begin to startSeedling,seedlingIntent = " + seedlingIntentB, true, null, false, 0, false, null, 248, null);
            CardViewInfoKt.getLoadEvent(this.a).a(VibrateUtils.STRENGTH_OFFSET, 50, false);
            if (d()) {
                iSeedlingManagerA.startSeedling(context, seedlingIntentB, this.t);
            }
        }
    }

    public final void h(ConcurrentHashMap concurrentHashMap, boolean z, boolean z2, String str) {
        String str2;
        ServiceInfo serviceInfo;
        if (concurrentHashMap != null) {
            CardViewInfo cardViewInfo = this.a;
            concurrentHashMap.put("service_id", cardViewInfo.getServiceId());
            concurrentHashMap.put(CardViewInfoKt.OBSERVE_KEY_CARD_CREATE_TYPE, String.valueOf(EntranceKt.toCreateType(cardViewInfo.isRecommend())));
            concurrentHashMap.put(CardViewInfoKt.OBSERVE_KEY_CARD_SIZE, String.valueOf(cardViewInfo.getSizeCode()));
            concurrentHashMap.put(CardViewInfoKt.OBSERVE_KEY_CARD_ENTRANCE, String.valueOf(cardViewInfo.getEntrance().getEntranceType()));
            Function0 function0 = this.r;
            String strValueOf = "";
            if (function0 == null || (str2 = (String) ((SeedlingEngine$saveSeedlingData$1) function0).invoke()) == null) {
                str2 = "";
            }
            concurrentHashMap.put(CardViewInfoKt.ACTION_KEY_PAGE_ID, str2);
            String str3 = this.s;
            if (str3 != null && str3.length() != 0) {
                strValueOf = String.valueOf(this.s);
            } else if (cardViewInfo.getServiceInfo() == null || ((serviceInfo = cardViewInfo.getServiceInfo()) != null && serviceInfo.getVersionCode() == 0)) {
                ILog.DefaultImpls.w$default(Oh.b, "SeedCardEngine", "getUpkVersionCode fail engine upkVersion: " + this.s + " , cardInfo.serviceInfo : " + cardViewInfo.getServiceInfo(), false, null, false, 0, false, null, 252, null);
            } else {
                ServiceInfo serviceInfo2 = cardViewInfo.getServiceInfo();
                strValueOf = String.valueOf(serviceInfo2 != null ? Long.valueOf(serviceInfo2.getVersionCode()) : null);
            }
            concurrentHashMap.put(CardViewInfoKt.ACTION_VERSION_CODE, strValueOf);
            if (z) {
                if (z2) {
                    concurrentHashMap.put(CardViewInfoKt.CREATE_BUSINESS_DATA, str);
                } else {
                    concurrentHashMap.put(CardViewInfoKt.CREATE_BUSINESS_DATA, cardViewInfo.getInitData());
                }
            }
        }
    }

    public final void i(byte[] bArr, Context context) {
        byte[] bArr2;
        Intrinsics.checkNotNullParameter(context, "context");
        String str = this.e;
        Integer numValueOf = bArr != null ? Integer.valueOf(bArr.length) : null;
        String str2 = str + ", begin to obtainView or updateData, dataSize = " + numValueOf + ", seedlingIsLoading: " + this.j + ",, isWaitingCardData: " + this.m + ",,iSeedling = " + this.q;
        Oh oh = Oh.b;
        ILog.DefaultImpls.i$default(oh, "SeedCardEngine", str2, true, null, false, 0, false, null, 248, null);
        boolean z = false;
        if (bArr != null) {
            if (!(bArr.length == 0)) {
                this.h = bArr;
            }
        }
        if (this.q != null) {
            if (this.h == null || ((bArr2 = this.h) != null && bArr2.length == 0)) {
                ILog.DefaultImpls.w$default(oh, "SeedCardEngine", com.heytap.log.a.f(this.e, ", obtainView,seedling is not null,but data is null,do nothing."), false, null, false, 0, false, null, 252, null);
                return;
            }
            CardViewInfoKt.getLoadEvent(this.a).j(3);
            f();
            c();
            ILog.DefaultImpls.v$default(oh, "SeedCardEngine", this.e + ", obtainView already loaded,do update data done,data size = " + (bArr != null ? Integer.valueOf(bArr.length) : null), false, null, false, 0, false, null, 252, null);
            return;
        }
        ILog.DefaultImpls.w$default(oh, "SeedCardEngine", com.heytap.log.a.f(this.e, ", obtainView,seedling is null,obtainDefaultView"), false, null, false, 0, false, null, 252, null);
        if (this.j) {
            ILog.DefaultImpls.i$default(oh, "SeedCardEngine", com.heytap.log.a.f(this.e, ",obtainDefaultView already called,startSeedling ing...no need startSeedling again,no need to call again."), false, null, false, 0, false, null, 252, null);
            return;
        }
        CardViewInfoKt.getLoadEvent(this.a).a(VibrateUtils.STRENGTH_OFFSET, 30, false);
        this.j = true;
        if (this.a.getEnableQueryUpkPathForEngine()) {
            InterfaceC0206ge interfaceC0206ge = com.pantanal.fundation.internal.utils.a.a;
            if (Intrinsics.areEqual(Looper.getMainLooper(), Looper.myLooper())) {
                z = true;
            }
        }
        ILog.DefaultImpls.i$default(oh, "SeedCardEngine", this.e + ",begin to obtainDefaultView,needSwitchThread = " + z + ",threadName=" + Thread.currentThread().getName() + ", enableQueryUpkPathForEngine=" + this.a.getEnableQueryUpkPathForEngine(), false, null, false, 0, false, null, 252, null);
        if (!z) {
            g(context);
        } else {
            ILog.DefaultImpls.i$default(oh, "SeedCardEngine", com.heytap.log.a.f(this.e, ",obtainDefaultView on main thread and need fillUpkEntityInfo, switch to background thread"), false, null, false, 0, false, null, 252, null);
            com.pantanal.fundation.internal.utils.a.a(new com.oplus.systemui.livealert.classic.source.d(12, this, context));
        }
    }

    public final void j(Function0 task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (!this.j && this.k) {
            task.invoke();
            return;
        }
        ILog.DefaultImpls.d$default(Oh.b, "SeedCardEngine", this.e + ",runOnSeedlingLoadFinished need add pendingTasks cardName: " + this.g + ", seedlingDefaultViewLoading: " + this.j + ", seedlingLoadFinished: " + this.k, false, null, false, 0, false, null, 252, null);
        synchronized (this.n) {
            this.n.add(task);
        }
    }

    public final void k() {
        ISeedling iSeedling;
        Oh oh = Oh.b;
        String str = this.e;
        byte[] bArr = this.h;
        Integer numValueOf = bArr != null ? Integer.valueOf(bArr.length) : null;
        ILog.DefaultImpls.i$default(oh, "SeedCardEngine", str + ",doUpdateCardData success,startSeedling,onLoadFinished,dataSize = " + numValueOf + ", " + this.q + " seedling.updateData()", false, null, false, 0, false, null, 252, null);
        if (this.h != null) {
            byte[] bArr2 = this.h;
            Intrinsics.checkNotNull(bArr2);
            if (!(bArr2.length == 0) && (iSeedling = this.q) != null) {
                byte[] bArr3 = this.h;
                Intrinsics.checkNotNull(bArr3);
                iSeedling.updateData(bArr3);
            }
        }
        this.h = null;
    }
}
