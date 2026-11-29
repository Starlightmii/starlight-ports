package com.bumptech.glide.manager;

import androidx.lifecycle.d0;
import androidx.lifecycle.t;
import androidx.lifecycle.u;
import androidx.lifecycle.w;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
final class LifecycleLifecycle implements d, t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashSet f2971a = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w f2972b;

    public LifecycleLifecycle(w wVar) {
        this.f2972b = wVar;
        wVar.a(this);
    }

    @Override // com.bumptech.glide.manager.d
    public final void c(e eVar) {
        this.f2971a.add(eVar);
        androidx.lifecycle.n nVar = this.f2972b.d;
        if (nVar == androidx.lifecycle.n.f1715a) {
            eVar.i();
        } else if (nVar.compareTo(androidx.lifecycle.n.d) >= 0) {
            eVar.h();
        } else {
            eVar.b();
        }
    }

    @Override // com.bumptech.glide.manager.d
    public final void d(e eVar) {
        this.f2971a.remove(eVar);
    }

    @d0(androidx.lifecycle.m.ON_DESTROY)
    public void onDestroy(u uVar) {
        ArrayList arrayListE = s3.o.e(this.f2971a);
        int size = arrayListE.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayListE.get(i7);
            i7++;
            ((e) obj).i();
        }
        uVar.getLifecycle().b(this);
    }

    @d0(androidx.lifecycle.m.ON_START)
    public void onStart(u uVar) {
        ArrayList arrayListE = s3.o.e(this.f2971a);
        int size = arrayListE.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayListE.get(i7);
            i7++;
            ((e) obj).h();
        }
    }

    @d0(androidx.lifecycle.m.ON_STOP)
    public void onStop(u uVar) {
        ArrayList arrayListE = s3.o.e(this.f2971a);
        int size = arrayListE.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayListE.get(i7);
            i7++;
            ((e) obj).b();
        }
    }
}
