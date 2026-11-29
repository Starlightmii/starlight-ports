package com.oplus.systemui.plugins.seedling.plugin.process;

import android.os.Bundle;
import com.heytap.log.core.bean.b;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.seedling.data.interactor.n;
import com.oplus.systemui.plugins.seedling.state.h;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class HiddenStatusIconManager {
    public static final Companion Companion = new Companion(null);
    private static final String HIDDEN_ICON_LIST = "hiddenIconList";
    private static final String TAG = "HiddenStatusIconManager";
    private static volatile HiddenStatusIconManager instance;
    private final ConcurrentHashMap<String, ArrayList<String>> seedingInfoHiddenIconsMap = new ConcurrentHashMap<>();

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final HiddenStatusIconManager getInstance() {
            HiddenStatusIconManager hiddenStatusIconManager;
            HiddenStatusIconManager hiddenStatusIconManager2 = HiddenStatusIconManager.instance;
            if (hiddenStatusIconManager2 != null) {
                return hiddenStatusIconManager2;
            }
            synchronized (this) {
                hiddenStatusIconManager = HiddenStatusIconManager.instance;
                if (hiddenStatusIconManager == null) {
                    hiddenStatusIconManager = new HiddenStatusIconManager();
                    HiddenStatusIconManager.instance = hiddenStatusIconManager;
                }
            }
            return hiddenStatusIconManager;
        }

        private Companion() {
        }
    }

    private final boolean canHiddenStatusIcon(n nVar) {
        Object obj = h.j;
        h hVarP = b.p();
        String serviceId = nVar.a.q();
        hVarP.getClass();
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        String[] strArr = hVarP.e;
        if (strArr == null) {
            Intrinsics.throwUninitializedPropertyAccessException("supportHiddenStatusIconList");
            strArr = null;
        }
        for (String str : strArr) {
            if (Intrinsics.areEqual(str, serviceId)) {
                return true;
            }
        }
        return false;
    }

    private final ArrayList<String> getHiddenIconForServiceID(String str) {
        return this.seedingInfoHiddenIconsMap.get(str);
    }

    public final void notifyHideStatusBarIcon(boolean z, String str) {
        ArrayList<String> hiddenIconForServiceID = (!z || str == null || str.length() == 0) ? null : getHiddenIconForServiceID(str);
        o.d("Origin", TAG, "notifyHideStatusBarIcon: isNeedHiddenIcon: " + z + ", key:" + str + ", hiddenIcons: " + hiddenIconForServiceID, null, 8);
        Bundle bundle = new Bundle();
        bundle.putStringArrayList(HIDDEN_ICON_LIST, hiddenIconForServiceID);
        ChangeListenerManager.Companion.getInstance().notifyHiddenStatusIconList(bundle);
    }

    public final void updateHiddenIconList(List<n> modelList) {
        Intrinsics.checkNotNullParameter(modelList, "modelList");
        this.seedingInfoHiddenIconsMap.clear();
        for (n nVar : modelList) {
            if (canHiddenStatusIcon(nVar)) {
                ConcurrentHashMap<String, ArrayList<String>> concurrentHashMap = this.seedingInfoHiddenIconsMap;
                String key = nVar.a.getKey();
                Map mapN = nVar.a.n();
                Object obj = mapN != null ? mapN.get(HIDDEN_ICON_LIST) : null;
                ArrayList<String> arrayList = obj instanceof ArrayList ? (ArrayList) obj : null;
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                concurrentHashMap.put(key, arrayList);
                o.d("Origin", TAG, "updateHiddenIconList: hiddenIcons: " + this.seedingInfoHiddenIconsMap, null, 8);
            }
        }
    }
}
