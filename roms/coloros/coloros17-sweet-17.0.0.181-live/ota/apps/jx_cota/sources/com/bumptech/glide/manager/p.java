package com.bumptech.glide.manager;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class p implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set f2994a = Collections.newSetFromMap(new WeakHashMap());

    @Override // com.bumptech.glide.manager.e
    public final void b() {
        ArrayList arrayListE = s3.o.e(this.f2994a);
        int size = arrayListE.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayListE.get(i7);
            i7++;
            ((p3.d) obj).b();
        }
    }

    @Override // com.bumptech.glide.manager.e
    public final void h() {
        ArrayList arrayListE = s3.o.e(this.f2994a);
        int size = arrayListE.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayListE.get(i7);
            i7++;
            ((p3.d) obj).h();
        }
    }

    @Override // com.bumptech.glide.manager.e
    public final void i() {
        ArrayList arrayListE = s3.o.e(this.f2994a);
        int size = arrayListE.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayListE.get(i7);
            i7++;
            ((p3.d) obj).i();
        }
    }
}
