package pantanal.app.seedling;

import android.content.Context;
import com.oplus.pantanal.log.common.ILog;
import com.oplus.seedling.sdk.SeedlingSdk;
import com.oplus.seedling.sdk.manager.ISeedlingManager;
import com.oplus.systemui.plugins.r8.C0102cl;
import com.oplus.systemui.plugins.r8.C0213gl;
import com.oplus.systemui.plugins.r8.Oh;
import com.oplus.systemui.plugins.r8.Qk;
import com.oplus.systemui.plugins.r8.Rh;
import com.oplus.systemui.plugins.r8.S9;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import pantanal.app.ILaunchInterceptorV2;
import pantanal.app.bean.Configuration;
import pantanal.app.bean.Entrance;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static Rh a;
    public static boolean b;
    public static volatile WeakReference c;
    public static Context d;
    public static Entrance e = Entrance.UNKNOWN;
    public static final CopyOnWriteArrayList f = new CopyOnWriteArrayList();
    public static final ConcurrentHashMap g = new ConcurrentHashMap();
    public static volatile boolean h;
    public static Configuration i;
    public static final Object j;
    public static final Object k;
    public static final Qk l;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.d;
        j = kotlin.a.a(lazyThreadSafetyMode, new Function0<C0213gl>() { // from class: pantanal.app.seedling.SeedlingCardClient$seedlingStatusMonitor$2
            @Override // kotlin.jvm.functions.Function0
            public final C0213gl invoke() {
                return new C0213gl();
            }
        });
        k = kotlin.a.a(lazyThreadSafetyMode, new Function0<S9>() { // from class: pantanal.app.seedling.SeedlingCardClient$entranceActivityStarter$2
            @Override // kotlin.jvm.functions.Function0
            public final S9 invoke() {
                return new S9();
            }
        });
        l = new Qk();
    }

    public static ISeedlingManager a(Entrance entrance) {
        Map<Entrance, ILaunchInterceptorV2> launchInterceptorMap;
        Intrinsics.checkNotNullParameter(entrance, "entrance");
        if (!h) {
            ILog.DefaultImpls.w$default(Oh.b, "SeedCardClient", "getSeedingManagerByEntrance return null,step1, not init or initing,entrance=" + entrance, false, null, false, 0, false, null, 252, null);
            return null;
        }
        ConcurrentHashMap concurrentHashMap = g;
        if (concurrentHashMap.containsKey(Integer.valueOf(entrance.getEntranceType()))) {
            ISeedlingManager iSeedlingManager = (ISeedlingManager) concurrentHashMap.get(Integer.valueOf(entrance.getEntranceType()));
            ILog.DefaultImpls.i$default(Oh.b, "SeedCardClient", "getSeedingManagerByEntrance" + entrance + " in cache,just return,seedlingManager = " + iSeedlingManager, false, null, false, 0, false, null, 252, null);
            return iSeedlingManager;
        }
        ISeedlingManager iSeedlingManagerGainSeedlingManager = SeedlingSdk.INSTANCE.gainSeedlingManager(entrance.getEntranceType());
        if (iSeedlingManagerGainSeedlingManager == null) {
            ILog.DefaultImpls.w$default(Oh.b, "SeedCardClient", "getSeedingManagerByEntrance,SeedlingSdk.gainSeedlingManager return null,step2, not init or initializing,entrance=" + entrance, false, null, false, 0, false, null, 252, null);
            return null;
        }
        Configuration configuration = i;
        ILaunchInterceptorV2 iLaunchInterceptorV2 = (configuration == null || (launchInterceptorMap = configuration.getLaunchInterceptorMap()) == null) ? null : launchInterceptorMap.get(entrance);
        Configuration configuration2 = i;
        boolean enableV2Callback = configuration2 != null ? configuration2.getEnableV2Callback() : false;
        if (iLaunchInterceptorV2 == null) {
            Configuration configuration3 = i;
            ILog.DefaultImpls.w$default(Oh.b, "SeedCardClient", "getSeedingManagerByEntrance,launch interceptor of " + entrance + " is null,not set interceptor,interceptorMap =" + (configuration3 != null ? configuration3.getLaunchInterceptorMap() : null), false, null, false, 0, false, null, 252, null);
        }
        iSeedlingManagerGainSeedlingManager.interceptStartActivity(new C0102cl(iLaunchInterceptorV2, enableV2Callback));
        concurrentHashMap.put(Integer.valueOf(entrance.getEntranceType()), iSeedlingManagerGainSeedlingManager);
        ILog.DefaultImpls.w$default(Oh.b, "SeedCardClient", "getSeedingManagerByEntrance，save seedlingManager:[" + iSeedlingManagerGainSeedlingManager + "] of " + entrance + " to cache,seedlingManagerMap = " + concurrentHashMap, false, null, false, 0, false, null, 252, null);
        return iSeedlingManagerGainSeedlingManager;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.oplus.systemui.plugins.r8.ge, java.lang.Object] */
    public static C0213gl b() {
        return (C0213gl) j.getValue();
    }

    public static void c() {
        ILog.DefaultImpls.i$default(Oh.b, "SeedCardClient", "begin seedling engine release.", false, null, false, 0, false, null, 252, null);
        f.clear();
        g.clear();
        SeedlingSdk.INSTANCE.release();
        b().a = false;
        b().getClass();
        b().b = false;
        b().getClass();
        a = null;
        WeakReference weakReference = c;
        if (weakReference != null) {
            weakReference.clear();
        }
        c = null;
    }
}
