package com.bumptech.glide;

import com.bumptech.glide.manager.o;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class k implements com.bumptech.glide.manager.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f2937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l f2938b;

    public k(l lVar, o oVar) {
        this.f2938b = lVar;
        this.f2937a = oVar;
    }

    @Override // com.bumptech.glide.manager.a
    public final void a(boolean z10) {
        if (z10) {
            synchronized (this.f2938b) {
                o oVar = this.f2937a;
                ArrayList arrayListE = s3.o.e((Set) oVar.f2993c);
                int size = arrayListE.size();
                int i7 = 0;
                while (i7 < size) {
                    Object obj = arrayListE.get(i7);
                    i7++;
                    o3.c cVar = (o3.c) obj;
                    if (!cVar.k() && !cVar.d()) {
                        cVar.clear();
                        if (oVar.f2992b) {
                            ((HashSet) oVar.d).add(cVar);
                        } else {
                            cVar.i();
                        }
                    }
                }
            }
        }
    }
}
