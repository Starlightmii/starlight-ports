package com.oplus.systemui.plugins.seedling.common.transition;

import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import android.view.ViewGroup;
import com.oplus.wrapper.app.ActivityManager;
import com.oplus.wrapper.app.WindowConfiguration;
import com.oplus.wrapper.policy.ScreenDecorationsUtils;
import com.oplus.wrapper.view.IRemoteAnimationFinishedCallback;
import com.oplus.wrapper.view.RemoteAnimationTarget;
import com.oplus.wrapper.view.WindowManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class d {
    public final e a;
    public final com.oplus.systemui.plugins.baseservice.common.d b;
    public final f c;
    public final Context d;
    public final Handler e;
    public boolean f;
    public boolean g;
    public final AtomicBoolean h;
    public final b i;
    public final com.oplus.systemui.livealert.template.origin.a j;

    public d(e controller, com.oplus.systemui.plugins.baseservice.common.d callback, f listener) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = controller;
        this.b = callback;
        this.c = listener;
        this.d = controller.e().getContext();
        this.e = new Handler(Looper.getMainLooper());
        this.h = new AtomicBoolean(false);
        this.i = new b(this, 0);
        this.j = new com.oplus.systemui.livealert.template.origin.a(6);
    }

    public static void a(IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback) {
        try {
            iRemoteAnimationFinishedCallback.onAnimationFinished();
        } catch (RemoteException e) {
            Log.e("ActivityTransitionAnimator", "IRemoteAnimationFinishedCallback.invoke fail. e = " + e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:96:0x024a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v7, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v3 */
    public final void b(RemoteAnimationTarget[] remoteAnimationTargetArr, RemoteAnimationTarget[] remoteAnimationTargetArr2, IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback) {
        RemoteAnimationTarget remoteAnimationTarget;
        RemoteAnimationTarget remoteAnimationTarget2;
        int i;
        ?? r17;
        int i2;
        ?? r15;
        float windowCornerRadius;
        Handler handler = this.e;
        if (handler != null) {
            handler.removeCallbacks(this.i);
            handler.removeCallbacks(this.j);
        }
        boolean z = this.f;
        com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e eVar = r.j;
        Class[] clsArr = null;
        if (z) {
            if (iRemoteAnimationFinishedCallback != null) {
                a(iRemoteAnimationFinishedCallback);
            }
            eVar.t().d(null);
            return;
        }
        if (this.g) {
            eVar.t().a();
            return;
        }
        Log.d("ActivityTransitionAnimator", "Remote animation starts without timeout and not canceled");
        Log.d("ActivityTransitionAnimator", "Remote animation started");
        int i3 = 0;
        if (remoteAnimationTargetArr == null) {
            remoteAnimationTarget = null;
        } else {
            Iterator it = ArrayIteratorKt.iterator(remoteAnimationTargetArr);
            remoteAnimationTarget = null;
            while (it.hasNext()) {
                RemoteAnimationTarget remoteAnimationTarget3 = (RemoteAnimationTarget) it.next();
                Log.d("ActivityTransitionAnimator", "app task =" + remoteAnimationTarget3.getTaskInfo() + " mode = " + remoteAnimationTarget3.getMode() + " app = " + remoteAnimationTarget3);
                if (remoteAnimationTarget3.getMode() == RemoteAnimationTarget.MODE_OPENING || remoteAnimationTarget3.getMode() == RemoteAnimationTarget.MODE_CHANGING) {
                    Integer num = (Integer) com.oplus.systemui.plugins.common.util.o.x(new ActivityManager.RecentTaskInfo.RunningTaskInfo(remoteAnimationTarget3.getTaskInfo()), "getWindowingMode", null, new Object[0]);
                    int iIntValue = num != null ? num.intValue() : 0;
                    if (iIntValue == 100 || iIntValue == WindowConfiguration.WINDOWING_MODE_PINNED) {
                        Log.d("ActivityTransitionAnimator", "ZoomWindow and pip window need not remote animation");
                    } else {
                        Boolean bool = (Boolean) com.oplus.systemui.plugins.common.util.o.x(remoteAnimationTarget3, "hasAnimatingParent", null, new Object[0]);
                        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
                        Boolean bool2 = remoteAnimationTarget != null ? (Boolean) com.oplus.systemui.plugins.common.util.o.x(remoteAnimationTarget, "hasAnimatingParent", null, new Object[0]) : null;
                        if (bool2 != null && (zBooleanValue || !Intrinsics.areEqual(bool2, Boolean.TRUE))) {
                            if (!zBooleanValue) {
                                Rect screenSpaceBounds = remoteAnimationTarget3.getScreenSpaceBounds();
                                Intrinsics.checkNotNullExpressionValue(screenSpaceBounds, "getScreenSpaceBounds(...)");
                                Intrinsics.checkNotNull(remoteAnimationTarget);
                                Rect screenSpaceBounds2 = remoteAnimationTarget.getScreenSpaceBounds();
                                Intrinsics.checkNotNullExpressionValue(screenSpaceBounds2, "getScreenSpaceBounds(...)");
                                if (screenSpaceBounds.height() * screenSpaceBounds.width() > screenSpaceBounds2.height() * screenSpaceBounds2.width()) {
                                }
                            }
                        }
                        remoteAnimationTarget = remoteAnimationTarget3;
                    }
                }
            }
        }
        e eVar2 = this.a;
        boolean z2 = true;
        if (remoteAnimationTarget == null) {
            Log.i("ActivityTransitionAnimator", "Aborting the animation as no window is opening");
            this.h.set(true);
            if (iRemoteAnimationFinishedCallback != null) {
                a(iRemoteAnimationFinishedCallback);
            }
            eVar.t().d(null);
            eVar2.a();
            this.c.a();
            return;
        }
        if (remoteAnimationTargetArr2 == null) {
            remoteAnimationTarget2 = null;
            break;
        }
        int length = remoteAnimationTargetArr2.length;
        int i4 = 0;
        while (true) {
            if (i4 >= length) {
                remoteAnimationTarget2 = null;
                break;
            }
            remoteAnimationTarget2 = remoteAnimationTargetArr2[i4];
            if (remoteAnimationTarget2.getWindowType() == WindowManager.LayoutParams.TYPE_NAVIGATION_BAR) {
                break;
            } else {
                i4++;
            }
        }
        ArrayList arrayList = new ArrayList();
        if (remoteAnimationTargetArr == null) {
            i = 0;
            r17 = 1;
        } else {
            Iterator it2 = ArrayIteratorKt.iterator(remoteAnimationTargetArr);
            while (it2.hasNext()) {
                RemoteAnimationTarget remoteAnimationTarget4 = (RemoteAnimationTarget) it2.next();
                if (remoteAnimationTarget4.getMode() == RemoteAnimationTarget.MODE_CLOSING) {
                    Integer num2 = (Integer) com.oplus.systemui.plugins.common.util.o.x(new ActivityManager.RecentTaskInfo.RunningTaskInfo(remoteAnimationTarget4.getTaskInfo()), "getWindowingMode", clsArr, new Object[i3]);
                    int iIntValue2 = num2 != null ? num2.intValue() : i3;
                    android.app.ActivityManager.RunningTaskInfo taskInfo = remoteAnimationTarget4.getTaskInfo();
                    if (taskInfo != null) {
                        i2 = i3;
                        r15 = taskInfo.isVisible;
                    } else {
                        int i5 = i3;
                        i2 = i5 == true ? 1 : 0;
                        r15 = i5;
                    }
                    boolean z3 = z2;
                    Log.d("ActivityTransitionAnimator", "findCloseTaskIfPossible " + iIntValue2 + " " + r15 + " app task =" + remoteAnimationTarget4.getTaskInfo());
                    if (r15 != 0) {
                        arrayList.add(remoteAnimationTarget4);
                    }
                    i3 = i2;
                    z2 = z3;
                    clsArr = null;
                }
            }
            i = i3;
            r17 = z2;
            Log.d("ActivityTransitionAnimator", "findCloseTaskIfPossible visible task size=" + arrayList.size());
        }
        t tVarD = eVar2.d();
        Rect rect = remoteAnimationTarget.getScreenSpaceBounds();
        Intrinsics.checkNotNullExpressionValue(rect, "getScreenSpaceBounds(...)");
        Intrinsics.checkNotNullParameter(rect, "rect");
        t endState = new t(rect.top, rect.bottom, rect.left, rect.right, 0.0f, 0.0f, 240);
        ViewGroup transitionContainer = eVar2.e();
        Intrinsics.checkNotNullParameter(transitionContainer, "transitionContainer");
        Intrinsics.checkNotNullParameter(endState, "endState");
        int[] iArr = new int[2];
        transitionContainer.getLocationOnScreen(iArr);
        int i6 = endState.a;
        int i7 = iArr[r17];
        if (i6 > i7 || endState.b < transitionContainer.getHeight() + i7) {
            windowCornerRadius = 0.0f;
        } else {
            int i8 = endState.c;
            int i9 = iArr[i];
            if (i8 > i9 || endState.d < transitionContainer.getWidth() + i9) {
                windowCornerRadius = 0.0f;
            } else {
                windowCornerRadius = ScreenDecorationsUtils.getWindowCornerRadius(this.d);
            }
        }
        endState.e = windowCornerRadius;
        endState.f = windowCornerRadius;
        ((r) this.b.c).d(new w(eVar2, remoteAnimationTarget, remoteAnimationTarget2, arrayList, new Pair(tVarD, endState), null, new c(this, iRemoteAnimationFinishedCallback)));
    }
}
