package androidx.window.layout;

import android.graphics.Rect;
import androidx.window.core.Bounds;
import androidx.window.core.SpecificationComputer;
import androidx.window.sidecar.SidecarDeviceState;
import androidx.window.sidecar.SidecarDisplayFeature;
import androidx.window.sidecar.SidecarWindowLayoutInfo;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ka.i;
import x9.t;

/* JADX INFO: loaded from: classes.dex */
public final class SidecarAdapter {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Companion f2390b = new Companion(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f2391c = "SidecarAdapter";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SpecificationComputer.VerificationMode f2392a;

    public static final class Companion {
        public /* synthetic */ Companion(int i7) {
            this();
        }

        public static int a(SidecarDeviceState sidecarDeviceState) {
            i.e(sidecarDeviceState, "sidecarDeviceState");
            try {
                try {
                    return sidecarDeviceState.posture;
                } catch (NoSuchFieldError unused) {
                    Object objInvoke = SidecarDeviceState.class.getMethod("getPosture", null).invoke(sidecarDeviceState, null);
                    if (objInvoke != null) {
                        return ((Integer) objInvoke).intValue();
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
                }
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused2) {
                return 0;
            }
        }

        public static int b(SidecarDeviceState sidecarDeviceState) {
            i.e(sidecarDeviceState, "sidecarDeviceState");
            int iA = a(sidecarDeviceState);
            if (iA < 0 || iA > 4) {
                return 0;
            }
            return iA;
        }

        public static List c(SidecarWindowLayoutInfo sidecarWindowLayoutInfo) {
            t tVar = t.f10713a;
            i.e(sidecarWindowLayoutInfo, "info");
            try {
                try {
                    List list = sidecarWindowLayoutInfo.displayFeatures;
                    return list == null ? tVar : list;
                } catch (NoSuchFieldError unused) {
                    Object objInvoke = SidecarWindowLayoutInfo.class.getMethod("getDisplayFeatures", null).invoke(sidecarWindowLayoutInfo, null);
                    if (objInvoke != null) {
                        return (List) objInvoke;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<androidx.window.sidecar.SidecarDisplayFeature>");
                }
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused2) {
            }
        }

        public static void d(SidecarDeviceState sidecarDeviceState, int i7) {
            try {
                try {
                    sidecarDeviceState.posture = i7;
                } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                }
            } catch (NoSuchFieldError unused2) {
                SidecarDeviceState.class.getMethod("setPosture", Integer.TYPE).invoke(sidecarDeviceState, Integer.valueOf(i7));
            }
        }

        private Companion() {
        }
    }

    public SidecarAdapter() {
        this(0);
    }

    public static boolean a(SidecarDisplayFeature sidecarDisplayFeature, SidecarDisplayFeature sidecarDisplayFeature2) {
        if (i.a(sidecarDisplayFeature, sidecarDisplayFeature2)) {
            return true;
        }
        if (sidecarDisplayFeature == null || sidecarDisplayFeature2 == null || sidecarDisplayFeature.getType() != sidecarDisplayFeature2.getType()) {
            return false;
        }
        return i.a(sidecarDisplayFeature.getRect(), sidecarDisplayFeature2.getRect());
    }

    public static boolean b(List list, List list2) {
        if (list == list2) {
            return true;
        }
        if (list.size() == list2.size()) {
            int size = list.size();
            for (int i7 = 0; i7 < size; i7++) {
                if (a((SidecarDisplayFeature) list.get(i7), (SidecarDisplayFeature) list2.get(i7))) {
                }
            }
            return true;
        }
        return false;
    }

    public final WindowLayoutInfo c(SidecarWindowLayoutInfo sidecarWindowLayoutInfo, SidecarDeviceState sidecarDeviceState) {
        if (sidecarWindowLayoutInfo == null) {
            return new WindowLayoutInfo(t.f10713a);
        }
        SidecarDeviceState sidecarDeviceState2 = new SidecarDeviceState();
        f2390b.getClass();
        Companion.d(sidecarDeviceState2, Companion.b(sidecarDeviceState));
        return new WindowLayoutInfo(d(Companion.c(sidecarWindowLayoutInfo), sidecarDeviceState2));
    }

    public final ArrayList d(List list, SidecarDeviceState sidecarDeviceState) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            HardwareFoldingFeature hardwareFoldingFeatureE = e((SidecarDisplayFeature) it.next(), sidecarDeviceState);
            if (hardwareFoldingFeatureE != null) {
                arrayList.add(hardwareFoldingFeatureE);
            }
        }
        return arrayList;
    }

    public final HardwareFoldingFeature e(SidecarDisplayFeature sidecarDisplayFeature, SidecarDeviceState sidecarDeviceState) {
        HardwareFoldingFeature.Type type;
        FoldingFeature.State state;
        i.e(sidecarDisplayFeature, "feature");
        SpecificationComputer.Companion companion = SpecificationComputer.f2330a;
        String str = f2391c;
        i.d(str, "TAG");
        SidecarDisplayFeature sidecarDisplayFeature2 = (SidecarDisplayFeature) SpecificationComputer.Companion.a(companion, sidecarDisplayFeature, str, this.f2392a).c("Type must be either TYPE_FOLD or TYPE_HINGE", SidecarAdapter$translate$checkedFeature$1.f2393a).c("Feature bounds must not be 0", SidecarAdapter$translate$checkedFeature$2.f2394a).c("TYPE_FOLD must have 0 area", SidecarAdapter$translate$checkedFeature$3.f2395a).c("Feature be pinned to either left or top", SidecarAdapter$translate$checkedFeature$4.f2396a).a();
        if (sidecarDisplayFeature2 == null) {
            return null;
        }
        int type2 = sidecarDisplayFeature2.getType();
        if (type2 == 1) {
            HardwareFoldingFeature.Type.f2381b.getClass();
            type = HardwareFoldingFeature.Type.f2382c;
        } else {
            if (type2 != 2) {
                return null;
            }
            HardwareFoldingFeature.Type.f2381b.getClass();
            type = HardwareFoldingFeature.Type.d;
        }
        f2390b.getClass();
        int iB = Companion.b(sidecarDeviceState);
        if (iB == 0 || iB == 1) {
            return null;
        }
        if (iB == 2) {
            state = FoldingFeature.State.f2376c;
        } else {
            if (iB != 3 && iB == 4) {
                return null;
            }
            state = FoldingFeature.State.f2375b;
        }
        Rect rect = sidecarDisplayFeature.getRect();
        i.d(rect, "feature.rect");
        return new HardwareFoldingFeature(new Bounds(rect), type, state);
    }

    public SidecarAdapter(int i7) {
        this.f2392a = SpecificationComputer.VerificationMode.f2331a;
    }
}
