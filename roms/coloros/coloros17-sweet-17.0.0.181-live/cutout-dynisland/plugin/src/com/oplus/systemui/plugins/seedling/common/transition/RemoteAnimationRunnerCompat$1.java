package com.oplus.systemui.plugins.seedling.common.transition;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.ArrayMap;
import android.util.Log;
import android.view.SurfaceControl;
import com.oplus.wrapper.app.WindowConfiguration;
import com.oplus.wrapper.view.IRemoteAnimationFinishedCallback;
import com.oplus.wrapper.view.IRemoteAnimationRunner;
import com.oplus.wrapper.view.RemoteAnimationTarget;
import com.oplus.wrapper.view.WindowManager;
import com.oplus.wrapper.window.IRemoteTransition;
import com.oplus.wrapper.window.IRemoteTransitionFinishedCallback;
import com.oplus.wrapper.window.TransitionInfo;
import java.util.function.Predicate;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
class RemoteAnimationRunnerCompat$1 extends IRemoteTransition.Stub {
    public final ArrayMap a = new ArrayMap();
    public final /* synthetic */ IRemoteAnimationRunner b;

    public RemoteAnimationRunnerCompat$1(IRemoteAnimationRunner iRemoteAnimationRunner) {
        this.b = iRemoteAnimationRunner;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x007d  */
    public void mergeAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, IBinder iBinder2, IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback) throws RemoteException {
        m runnable;
        synchronized (this.a) {
            runnable = (m) this.a.remove(iBinder2);
        }
        transaction.close();
        transitionInfo.releaseAllSurfaces();
        if (runnable == null) {
            return;
        }
        int transitionContinuousType = transitionInfo.getTransitionContinuousType();
        StringBuilder sb = new StringBuilder("mergeAnimation with ");
        sb.append(System.identityHashCode(this.b));
        sb.append(", continuousType=");
        sb.append(transitionContinuousType);
        sb.append(", ");
        boolean z = n.a;
        sb.append(z);
        Log.i("RemoteAnimRunnerCompat", sb.toString());
        if (z && transitionContinuousType == 3) {
            StringBuilder sb2 = new StringBuilder("setPending mTransitionLeash: ");
            SurfaceControl surfaceControl = runnable.g;
            sb2.append(surfaceControl);
            Log.i("RemoteAnimRunnerCompat", sb2.toString());
            r rVarT = r.j.t();
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            if (surfaceControl != null) {
                v vVar = (v) rVarT.f.get(surfaceControl);
                if (vVar != null) {
                    vVar.i = runnable;
                } else {
                    vVar = null;
                }
                if (vVar == null) {
                    Log.i("RemoteAnimRunnerCompat", "mergeAnimation interrupt failed, run finish callback");
                    runnable.run();
                }
            } else {
                Log.i("RemoteAnimRunnerCompat", "mergeAnimation interrupt failed, run finish callback");
                runnable.run();
            }
        } else {
            Log.i("RemoteAnimRunnerCompat", "mergeAnimation interrupt failed, run finish callback");
            runnable.run();
        }
        this.b.onAnimationCancelled();
        r.j.t().a();
    }

    public void onTransitionConsumed(IBinder iBinder, boolean z) throws RemoteException {
        Log.i("RemoteAnimRunnerCompat", "onTransitionConsumed with " + System.identityHashCode(this.b) + ", aborted=" + z);
        synchronized (this.a) {
            this.a.remove(iBinder);
        }
        this.b.onAnimationCancelled();
        r.j.t().a();
    }

    /* JADX WARN: Code duplicated, block: B:84:0x029e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public void startAnimation(final IBinder iBinder, TransitionInfo info, SurfaceControl.Transaction t, IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback) throws RemoteException {
        SurfaceControl.Transaction transaction;
        TransitionInfo.Change change;
        k kVar;
        m mVar;
        int i;
        ArrayMap leashMap = new ArrayMap();
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(t, "t");
        Intrinsics.checkNotNullParameter(leashMap, "leashMap");
        RemoteAnimationTarget[] remoteAnimationTargetArrW = com.heytap.log.strategy.f.W(info, t, leashMap, new com.oplus.systemui.livealert.notification.source.e(7, new p()));
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(t, "t");
        Intrinsics.checkNotNullParameter(leashMap, "leashMap");
        final boolean z = true;
        RemoteAnimationTarget[] remoteAnimationTargetArrW2 = com.heytap.log.strategy.f.W(info, t, leashMap, new Predicate() { // from class: com.oplus.systemui.plugins.seedling.common.transition.o
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                TransitionInfo.Change change2 = (TransitionInfo.Change) obj;
                Intrinsics.checkNotNullParameter(change2, "change");
                if (((ComponentName) com.oplus.systemui.plugins.common.util.o.x(change2, "getActivityComponent", null, new Object[0])) == null) {
                    if (!z) {
                        int i2 = x.a;
                        return (change2.getTaskInfo() != null || change2.hasFlags(TransitionInfo.FLAG_IS_WALLPAPER) || change2.hasFlags(TransitionInfo.FLAG_IN_TASK_WITH_EMBEDDED_ACTIVITY)) ? false : true;
                    }
                    int i3 = x.a;
                    if (change2.getTaskInfo() == null && change2.hasFlags(TransitionInfo.FLAG_IS_WALLPAPER) && !change2.hasFlags(TransitionInfo.FLAG_IN_TASK_WITH_EMBEDDED_ACTIVITY)) {
                        return true;
                    }
                }
                return false;
            }
        });
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(t, "t");
        Intrinsics.checkNotNullParameter(leashMap, "leashMap");
        final boolean z2 = false;
        RemoteAnimationTarget[] remoteAnimationTargetArrW3 = com.heytap.log.strategy.f.W(info, t, leashMap, new Predicate() { // from class: com.oplus.systemui.plugins.seedling.common.transition.o
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                TransitionInfo.Change change2 = (TransitionInfo.Change) obj;
                Intrinsics.checkNotNullParameter(change2, "change");
                if (((ComponentName) com.oplus.systemui.plugins.common.util.o.x(change2, "getActivityComponent", null, new Object[0])) == null) {
                    if (!z2) {
                        int i2 = x.a;
                        return (change2.getTaskInfo() != null || change2.hasFlags(TransitionInfo.FLAG_IS_WALLPAPER) || change2.hasFlags(TransitionInfo.FLAG_IN_TASK_WITH_EMBEDDED_ACTIVITY)) ? false : true;
                    }
                    int i3 = x.a;
                    if (change2.getTaskInfo() == null && change2.hasFlags(TransitionInfo.FLAG_IS_WALLPAPER) && !change2.hasFlags(TransitionInfo.FLAG_IN_TASK_WITH_EMBEDDED_ACTIVITY)) {
                        return true;
                    }
                }
                return false;
            }
        });
        int size = info.getChanges().size() - 1;
        int size2 = 0;
        int endRotation = 0;
        boolean zB = false;
        float fWidth = 0.0f;
        float fHeight = 0.0f;
        TransitionInfo.Change change2 = null;
        TransitionInfo.Change change3 = null;
        while (size >= 0) {
            TransitionInfo.Change change4 = (TransitionInfo.Change) info.getChanges().get(size);
            if (leashMap.containsKey(change4.getLeash())) {
                ActivityManager.RunningTaskInfo taskInfo = change4.getTaskInfo();
                int iIntValue = WindowConfiguration.ACTIVITY_TYPE_UNDEFINED;
                i = size;
                if (taskInfo != null) {
                    iIntValue = ((Integer) com.oplus.systemui.plugins.common.util.o.x(new com.oplus.wrapper.app.ActivityManager.RecentTaskInfo.RunningTaskInfo(taskInfo), "getActivityType", null, new Object[0])).intValue();
                }
                if (iIntValue == WindowConfiguration.ACTIVITY_TYPE_HOME) {
                    zB = n.b(change4);
                    change4.getLeash();
                    size2 = info.getChanges().size() - i;
                    change2 = change4;
                } else if ((change4.getFlags() & TransitionInfo.FLAG_IS_WALLPAPER) != 0) {
                    change3 = change4;
                }
                if (change4.getParent() == null && change4.getEndRotation() >= 0 && change4.getEndRotation() != change4.getStartRotation()) {
                    endRotation = change4.getEndRotation() - change4.getStartRotation();
                    fWidth = change4.getEndAbsBounds().width();
                    fHeight = change4.getEndAbsBounds().height();
                }
            } else {
                i = size;
                change2 = change2;
            }
            size = i - 1;
            change2 = change2;
        }
        TransitionInfo.Change change5 = change2;
        k kVar2 = new k();
        k kVar3 = new k();
        if (change5 == null || endRotation == 0 || change5.getParent() == null) {
            transaction = t;
            kVar3 = kVar3;
            endRotation = endRotation;
            change = change5;
        } else {
            TransitionInfo.Change change6 = info.getChange(change5.getParent());
            if (change6 != null) {
                SurfaceControl leash = change6.getLeash();
                transaction = t;
                change = change5;
                kVar2.e(transaction, leash, endRotation, fWidth, fHeight);
            } else {
                transaction = t;
                change = change5;
                Log.e("RemoteAnimRunnerCompat", "Malformed: " + change + " has parent=" + change.getParent() + " but it's not in info.");
            }
            if (kVar2.d() != null) {
                transaction.setLayer(kVar2.d(), size2);
            }
        }
        if (!zB) {
            if (change != null) {
                kVar2.a(transaction, (SurfaceControl) leashMap.get(change.getLeash()));
            }
            TransitionInfo.Change change7 = change3;
            if (change7 != null && endRotation != 0 && change7.getParent() != null) {
                TransitionInfo.Change change8 = info.getChange(change7.getParent());
                if (change8 != null) {
                    k kVar4 = kVar3;
                    kVar4.e(transaction, change8.getLeash(), endRotation, fWidth, fHeight);
                    kVar = kVar4;
                } else {
                    kVar = kVar3;
                    Log.e("RemoteAnimRunnerCompat", "Malformed: " + change7 + " has parent=" + change7.getParent() + " but it's not in info.");
                }
                if (kVar.d() != null) {
                    transaction.setLayer(kVar.d(), -1);
                    kVar.a(transaction, (SurfaceControl) leashMap.get(change7.getLeash()));
                }
            }
            transaction.apply();
            mVar = new m(kVar2, kVar, leashMap, info, iRemoteTransitionFinishedCallback);
            synchronized (this.a) {
                this.a.put(iBinder, mVar);
            }
            final IRemoteAnimationRunner iRemoteAnimationRunner = this.b;
            iRemoteAnimationRunner.onAnimationStart(WindowManager.TRANSIT_OLD_NONE, remoteAnimationTargetArrW, remoteAnimationTargetArrW2, remoteAnimationTargetArrW3, new IRemoteAnimationFinishedCallback() { // from class: com.oplus.systemui.plugins.seedling.common.transition.l
                public final void onAnimationFinished() {
                    m mVar2;
                    RemoteAnimationRunnerCompat$1 remoteAnimationRunnerCompat$1 = this.a;
                    IBinder iBinder2 = iBinder;
                    IRemoteAnimationRunner iRemoteAnimationRunner2 = iRemoteAnimationRunner;
                    synchronized (remoteAnimationRunnerCompat$1.a) {
                        mVar2 = (m) remoteAnimationRunnerCompat$1.a.remove(iBinder2);
                    }
                    Log.i("RemoteAnimRunnerCompat", "onAnimationStart with " + System.identityHashCode(iRemoteAnimationRunner2) + " finishRunnable: " + mVar2);
                    if (mVar2 != null) {
                        mVar2.run();
                    }
                }
            });
        }
        if (kVar2.d() != null) {
            transaction.setLayer(kVar2.d(), info.getChanges().size() * 3);
        }
        for (int size3 = info.getChanges().size() - 1; size3 >= 0; size3--) {
            TransitionInfo.Change change9 = (TransitionInfo.Change) info.getChanges().get(size3);
            SurfaceControl surfaceControl = (SurfaceControl) leashMap.get(change9.getLeash());
            if (surfaceControl != null) {
                int mode = ((TransitionInfo.Change) info.getChanges().get(size3)).getMode();
                if (TransitionInfo.isIndependent(change9, info) && (mode == WindowManager.TRANSIT_CLOSE || mode == WindowManager.TRANSIT_TO_BACK)) {
                    transaction.setLayer(surfaceControl, (info.getChanges().size() * 3) - size3);
                    kVar2.a(transaction, surfaceControl);
                }
            }
        }
        com.oplus.wrapper.view.SurfaceControl.Transaction transaction2 = new com.oplus.wrapper.view.SurfaceControl.Transaction(transaction);
        for (int length = remoteAnimationTargetArrW2.length - 1; length >= 0; length--) {
            transaction2.show(remoteAnimationTargetArrW2[length].getLeash());
            transaction.setAlpha(remoteAnimationTargetArrW2[length].getLeash(), 1.0f);
        }
        kVar2 = kVar2;
        kVar = kVar3;
        transaction.apply();
        mVar = new m(kVar2, kVar, leashMap, info, iRemoteTransitionFinishedCallback);
        synchronized (this.a) {
            this.a.put(iBinder, mVar);
            final IRemoteAnimationRunner iRemoteAnimationRunner2 = this.b;
            iRemoteAnimationRunner2.onAnimationStart(WindowManager.TRANSIT_OLD_NONE, remoteAnimationTargetArrW, remoteAnimationTargetArrW2, remoteAnimationTargetArrW3, new IRemoteAnimationFinishedCallback() { // from class: com.oplus.systemui.plugins.seedling.common.transition.l
                public final void onAnimationFinished() {
                    m mVar2;
                    RemoteAnimationRunnerCompat$1 remoteAnimationRunnerCompat$1 = this.a;
                    IBinder iBinder2 = iBinder;
                    IRemoteAnimationRunner iRemoteAnimationRunner3 = iRemoteAnimationRunner2;
                    synchronized (remoteAnimationRunnerCompat$1.a) {
                        mVar2 = (m) remoteAnimationRunnerCompat$1.a.remove(iBinder2);
                    }
                    Log.i("RemoteAnimRunnerCompat", "onAnimationStart with " + System.identityHashCode(iRemoteAnimationRunner3) + " finishRunnable: " + mVar2);
                    if (mVar2 != null) {
                        mVar2.run();
                    }
                }
            });
        }
    }
}
