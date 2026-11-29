package com.oplus.systemui.plugins.seedling.state;

import android.app.ActivityManager;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ c c;
    public final /* synthetic */ List d;

    public /* synthetic */ b(c cVar, List list, int i) {
        this.b = i;
        this.c = cVar;
        this.d = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Iterator it = this.d.iterator();
                while (it.hasNext()) {
                    linkedHashSet.add(Integer.valueOf(((ActivityManager.RunningTaskInfo) it.next()).taskId));
                }
                this.c.g(linkedHashSet);
                break;
            default:
                LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                Iterator it2 = this.d.iterator();
                while (it2.hasNext()) {
                    linkedHashSet2.add(Integer.valueOf(((ActivityManager.RunningTaskInfo) it2.next()).taskId));
                }
                this.c.g(linkedHashSet2);
                break;
        }
    }
}
