package com.oplus.systemui.plugins.seedling.plugin.process;

import android.os.Bundle;
import com.android.systemui.plugins.statusbar.SeedlingPlugin;
import com.oplus.systemui.plugins.baseservice.g;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.seedling.common.share.a;
import com.oplus.systemui.plugins.seedling.state.q;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class ChangeListenerManager extends a {
    public static final Companion Companion = new Companion(null);
    public static final boolean ENABLE_COORD_ANIMATION = true;
    private static final String TAG = "ChangeListenerManager";
    private static volatile ChangeListenerManager instance;
    private final PlaceHolderState keyguardPlaceHolderState;
    private final PlaceHolderState placeHolderState;
    private final Map<Integer, Integer> widthMap;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ChangeListenerManager getInstance() {
            ChangeListenerManager changeListenerManager;
            ChangeListenerManager changeListenerManager2 = ChangeListenerManager.instance;
            if (changeListenerManager2 != null) {
                return changeListenerManager2;
            }
            synchronized (this) {
                changeListenerManager = ChangeListenerManager.instance;
                if (changeListenerManager == null) {
                    changeListenerManager = new ChangeListenerManager(null);
                    ChangeListenerManager.instance = changeListenerManager;
                }
            }
            return changeListenerManager;
        }

        private Companion() {
        }
    }

    public /* synthetic */ ChangeListenerManager(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private final PlaceHolderState placeHolderStateOf(int i) {
        return i == 0 ? this.placeHolderState : this.keyguardPlaceHolderState;
    }

    private final void updatePlaceHolderState(PlaceHolderState placeHolderState, String str, int i) {
        placeHolderState.setReason(str);
        placeHolderState.setNotifyWidth(i);
    }

    public final void dump(PrintWriter pw) {
        Intrinsics.checkNotNullParameter(pw, "pw");
        pw.println("ChangeListenerManager  state: ");
        pw.println("\t widthMap=" + this.widthMap);
        pw.println("\t placeHolderState=" + this.placeHolderState);
        pw.println("\t keyguardPlaceHolderState=" + this.keyguardPlaceHolderState);
    }

    public final int getPlaceHolderRawWidth(int i) {
        Integer num = this.widthMap.get(Integer.valueOf(i));
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public final void notifyAnimationCancel(StatusBarAnimationData animationData) {
        Intrinsics.checkNotNullParameter(animationData, "animationData");
        Bundle bundle = animationData.toBundle();
        Iterator<T> it = getCallbacks().iterator();
        while (it.hasNext()) {
            ((SeedlingPlugin.ChangeListener) it.next()).onChangeCancel(bundle);
        }
    }

    public final void notifyAnimationEnd(StatusBarAnimationData animationData) {
        Intrinsics.checkNotNullParameter(animationData, "animationData");
        Bundle bundle = animationData.toBundle();
        Iterator<T> it = getCallbacks().iterator();
        while (it.hasNext()) {
            ((SeedlingPlugin.ChangeListener) it.next()).onChangeEnd(bundle);
        }
    }

    public final void notifyAnimationPrepare(StatusBarAnimationData animationData) {
        Intrinsics.checkNotNullParameter(animationData, "animationData");
        g gVar = q.i.D().c;
        if (gVar.c || gVar.e) {
            o.t("StatusBar", TAG, " StatusBarAnimationData durations set 0");
            long[] durations = animationData.getDurations();
            int length = durations.length;
            Intrinsics.checkNotNullParameter(durations, "<this>");
            Arrays.fill(durations, 0, length, 0L);
        }
        Bundle bundle = animationData.toBundle();
        Iterator<T> it = getCallbacks().iterator();
        while (it.hasNext()) {
            ((SeedlingPlugin.ChangeListener) it.next()).onPreChange(bundle);
        }
    }

    public final void notifyAnimationStart(StatusBarAnimationData animationData) {
        Intrinsics.checkNotNullParameter(animationData, "animationData");
        Bundle bundle = animationData.toBundle();
        Iterator<T> it = getCallbacks().iterator();
        while (it.hasNext()) {
            ((SeedlingPlugin.ChangeListener) it.next()).onChangeStart(bundle);
        }
    }

    public final void notifyHiddenStatusIconList(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Iterator<T> it = getCallbacks().iterator();
        while (it.hasNext()) {
            ((SeedlingPlugin.ChangeListener) it.next()).onPreChange(bundle);
        }
    }

    public final void notifyPlaceHolderWidth(int i, int i2, String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (this.widthMap.get(Integer.valueOf(i)) == null) {
            return;
        }
        this.widthMap.put(Integer.valueOf(i), Integer.valueOf(i2));
        Integer num = this.widthMap.get(3);
        int iIntValue = num != null ? num.intValue() : 0;
        if (i == 0 || i == 1) {
            if (i2 < iIntValue) {
                i2 = iIntValue;
            }
            notifyPlaceHolderWidth(placeHolderStateOf(i), reason, i2);
            return;
        }
        Integer num2 = this.widthMap.get(1);
        int iIntValue2 = num2 != null ? num2.intValue() : 0;
        if (iIntValue >= iIntValue2) {
            iIntValue2 = iIntValue;
        }
        notifyPlaceHolderWidth(this.keyguardPlaceHolderState, reason, iIntValue2);
        Integer num3 = this.widthMap.get(0);
        int iIntValue3 = num3 != null ? num3.intValue() : 0;
        if (iIntValue < iIntValue3) {
            iIntValue = iIntValue3;
        }
        notifyPlaceHolderWidth(this.placeHolderState, reason, iIntValue);
    }

    public final void onDestroy() {
        getCallbacks().clear();
    }

    private ChangeListenerManager() {
        this.widthMap = kotlin.collections.a.K(new Pair(0, 0), new Pair(1, 0), new Pair(3, 0));
        this.placeHolderState = new PlaceHolderState(0, null, 0, 6, null);
        this.keyguardPlaceHolderState = new PlaceHolderState(1, null, 0, 6, null);
    }

    private final void notifyPlaceHolderWidth(PlaceHolderState placeHolderState, String str, int i) {
        updatePlaceHolderState(placeHolderState, str, i);
        Bundle bundle = new StatusBarPlaceHolderData(i, placeHolderState.getLocation()).toBundle();
        Iterator<T> it = getCallbacks().iterator();
        while (it.hasNext()) {
            ((SeedlingPlugin.ChangeListener) it.next()).onPreChange(bundle);
        }
        o.t("StatusBar", TAG, "notifyPlaceHolderWidth notifyState=" + placeHolderState);
    }
}
