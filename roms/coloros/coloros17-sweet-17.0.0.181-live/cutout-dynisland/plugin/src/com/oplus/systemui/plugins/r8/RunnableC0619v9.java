package com.oplus.systemui.plugins.r8;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.v9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC0619v9 implements Runnable {
    public final /* synthetic */ int b = 1;
    public final int c;
    public final Object d;

    public RunnableC0619v9(int i, C0441oq c0441oq) {
        this.c = i;
        this.d = c0441oq;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                ArrayList arrayList = (ArrayList) this.d;
                int size = arrayList.size();
                int i = 0;
                if (this.c == 1) {
                    while (i < size) {
                        ((AbstractC0591u9) arrayList.get(i)).b();
                        i++;
                    }
                } else {
                    while (i < size) {
                        ((AbstractC0591u9) arrayList.get(i)).a();
                        i++;
                    }
                }
                break;
            default:
                ((C0441oq) this.d).smoothScrollToPosition(this.c);
                break;
        }
    }

    public RunnableC0619v9(List list, int i, Throwable th) {
        AbstractC0510rc.e(list, "initCallbacks cannot be null");
        this.d = new ArrayList(list);
        this.c = i;
    }
}
