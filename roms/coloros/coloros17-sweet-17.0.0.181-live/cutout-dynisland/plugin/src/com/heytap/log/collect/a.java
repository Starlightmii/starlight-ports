package com.heytap.log.collect;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.heytap.log.Logger;
import com.heytap.log.log.h;
import com.heytap.log.util.g;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Application.ActivityLifecycleCallbacks {
    public final /* synthetic */ b b;

    public a(b bVar) {
        this.b = bVar;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        b bVar = this.b;
        ArrayList arrayList = (ArrayList) bVar.d;
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        ArrayList arrayList2 = (ArrayList) bVar.d;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            com.heytap.log.collect.auto.b bVar2 = (com.heytap.log.collect.auto.b) obj;
            bVar2.getClass();
            if (com.heytap.log.collect.auto.b.c != null) {
                String simpleName = activity.getClass().getSimpleName();
                g.a(new com.heytap.log.collect.auto.a(bVar2, activity, simpleName));
                bVar2.b = false;
                c cVar = new c("activity_lifecycle", simpleName.concat(" start "), (byte) 4, null, null);
                h hVar = com.heytap.log.collect.auto.b.d;
                if (hVar != null) {
                    hVar.i(cVar);
                } else {
                    com.heytap.log.collect.auto.b.c.B(cVar, 104);
                }
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        b bVar = this.b;
        bVar.b++;
        bVar.a = false;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        b bVar = this.b;
        ArrayList arrayList = (ArrayList) bVar.d;
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        ArrayList arrayList2 = (ArrayList) bVar.d;
        int size = arrayList2.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            Object obj = arrayList2.get(i);
            i++;
            com.heytap.log.collect.auto.b bVar2 = (com.heytap.log.collect.auto.b) obj;
            bVar2.getClass();
            if (com.heytap.log.collect.auto.b.c != null) {
                c cVar = new c("activity_lifecycle", activity.getClass().getSimpleName().concat(" stop "), (byte) 4, null, null);
                h hVar = com.heytap.log.collect.auto.b.d;
                if (hVar != null) {
                    hVar.i(cVar);
                } else {
                    com.heytap.log.collect.auto.b.c.B(cVar, 104);
                }
                bVar2.b = activity.getChangingConfigurations() != 0;
                g.a(new com.heytap.log.collect.auto.a(bVar2));
            }
        }
        int i2 = bVar.b - 1;
        bVar.b = i2;
        Logger logger = (Logger) bVar.c;
        if (logger == null || i2 > 0 || bVar.a) {
            return;
        }
        bVar.a = true;
        logger.c("HLog", "onActivityStopped : flush ...");
        ((Logger) bVar.c).f(false);
    }
}
