package com.oplus.systemui.plugins.seedling.common.transition;

import android.app.ActivityManager;
import android.graphics.Rect;
import android.os.RemoteException;
import android.util.ArrayMap;
import android.util.Log;
import android.view.SurfaceControl;
import com.oplus.graphics.OplusBlurManager;
import com.oplus.graphics.OplusBlurParam;
import com.oplus.wrapper.app.WindowConfiguration;
import com.oplus.wrapper.window.IRemoteTransitionFinishedCallback;
import com.oplus.wrapper.window.TransitionInfo;
import com.oplus.wrapper.window.WindowContainerTransaction;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class m implements Runnable {
    public final k b;
    public final k c;
    public final ArrayMap d;
    public final TransitionInfo e;
    public final SurfaceControl f;
    public final SurfaceControl g;
    public IRemoteTransitionFinishedCallback h;

    public m(k kVar, k kVar2, ArrayMap arrayMap, TransitionInfo transitionInfo, IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback) {
        SurfaceControl leash;
        this.b = kVar;
        this.c = kVar2;
        this.d = arrayMap;
        this.e = transitionInfo;
        this.h = iRemoteTransitionFinishedCallback;
        Iterator it = transitionInfo.getChanges().iterator();
        while (true) {
            leash = null;
            if (!it.hasNext()) {
                break;
            }
            TransitionInfo.Change change = (TransitionInfo.Change) it.next();
            if (n.b(change)) {
                ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
                if ((taskInfo != null ? ((Integer) com.oplus.systemui.plugins.common.util.o.x(taskInfo, "getActivityType", null, new Object[0])).intValue() : WindowConfiguration.ACTIVITY_TYPE_UNDEFINED) != WindowConfiguration.ACTIVITY_TYPE_HOME) {
                    leash = change.getLeash();
                    break;
                }
            }
        }
        this.f = leash;
        SurfaceControl surfaceControl = (SurfaceControl) arrayMap.get(leash);
        this.g = surfaceControl;
        Log.i("RemoteAnimRunnerCompat", "task leash: " + leash + ", transition leash: " + surfaceControl);
    }

    public static void a(WindowContainerTransaction windowContainerTransaction) {
        if (com.oplus.systemui.plugins.common.config.b.d.q().a) {
            Log.i("RemoteAnimRunnerCompat", "wct remote interrupted: " + windowContainerTransaction.getRemoteInterrupt());
            Log.i("RemoteAnimRunnerCompat", "wct window rect: " + windowContainerTransaction.getRectF());
            Log.i("RemoteAnimRunnerCompat", "wct window weight: " + windowContainerTransaction.getWeight());
            Log.i("RemoteAnimRunnerCompat", "wct window alpha: " + windowContainerTransaction.getAlpha());
            Log.i("RemoteAnimRunnerCompat", "wct window crop: " + windowContainerTransaction.getWindowCrop());
            Log.i("RemoteAnimRunnerCompat", "wct window blur scale: " + windowContainerTransaction.getScaleValue());
            Log.i("RemoteAnimRunnerCompat", "wct window radius/contentRadius: " + windowContainerTransaction.getRadius() + "/" + windowContainerTransaction.getContentRadius());
        }
    }

    public final void b(v vVar, WindowContainerTransaction windowContainerTransaction, SurfaceControl.Transaction transaction) {
        Float f;
        boolean zBooleanValue = ((Boolean) j.f.getValue()).booleanValue();
        OplusBlurParam oplusBlurParam = vVar.f;
        if (zBooleanValue && oplusBlurParam != null && (f = (Float) com.oplus.systemui.plugins.common.util.o.e(oplusBlurParam, "mZoomFactor")) != null) {
            windowContainerTransaction.setScaleValue(f.floatValue());
        }
        windowContainerTransaction.setRemoteInterrupt(true);
        windowContainerTransaction.setRectF(vVar.a);
        windowContainerTransaction.setRadius(vVar.b);
        windowContainerTransaction.setWeight(vVar.c);
        windowContainerTransaction.setAlpha(vVar.d);
        Rect rect = vVar.h;
        windowContainerTransaction.setWindowCrop(rect);
        windowContainerTransaction.setContentRadius(vVar.e);
        com.oplus.wrapper.view.SurfaceControl.Transaction transaction2 = new com.oplus.wrapper.view.SurfaceControl.Transaction(transaction);
        float f2 = vVar.d;
        SurfaceControl surfaceControl = this.f;
        transaction.setAlpha(surfaceControl, f2);
        transaction.setCrop(surfaceControl, rect);
        transaction2.setMatrix(surfaceControl, vVar.g, new float[9]);
        transaction2.setSmoothCornerRadius(surfaceControl, vVar.b, vVar.c);
        Float fValueOf = Float.valueOf(vVar.e);
        if (!zBooleanValue || oplusBlurParam == null) {
            return;
        }
        OplusBlurManager.setBackgroundBlurRadius(transaction, surfaceControl, fValueOf.intValue(), oplusBlurParam);
    }

    @Override // java.lang.Runnable
    public final void run() {
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        com.oplus.systemui.plugins.common.util.o.x(this.b.a, "cleanUp", new Class[]{SurfaceControl.Transaction.class}, transaction);
        com.oplus.systemui.plugins.common.util.o.x(this.c.a, "cleanUp", new Class[]{SurfaceControl.Transaction.class}, transaction);
        this.e.releaseAllSurfaces();
        this.d.clear();
        try {
            try {
                IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback = this.h;
                if (iRemoteTransitionFinishedCallback != null) {
                    iRemoteTransitionFinishedCallback.onTransitionFinished((WindowContainerTransaction) null, transaction);
                    Log.i("RemoteAnimRunnerCompat", "notifyAnimationFinished#1 done");
                } else {
                    Log.d("RemoteAnimRunnerCompat", "do not call again");
                }
                transaction.close();
            } catch (Throwable th) {
                try {
                    transaction.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (RemoteException e) {
            Log.e("RemoteAnimRunnerCompat", "Failed to call app controlled animation finished callback", e);
        }
    }
}
