package com.bumptech.glide.manager;

import android.content.Context;
import android.net.ConnectivityManager;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f2973a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.bumptech.glide.k f2974b;

    public c(Context context, com.bumptech.glide.k kVar) {
        this.f2973a = context.getApplicationContext();
        this.f2974b = kVar;
    }

    @Override // com.bumptech.glide.manager.e
    public final void b() {
        o oVarB = o.b(this.f2973a);
        com.bumptech.glide.k kVar = this.f2974b;
        synchronized (oVarB) {
            ((HashSet) oVarB.d).remove(kVar);
            if (oVarB.f2992b && ((HashSet) oVarB.d).isEmpty()) {
                n nVar = (n) oVarB.f2993c;
                ((ConnectivityManager) ((a.a) nVar.f2989c).get()).unregisterNetworkCallback((m) nVar.d);
                oVarB.f2992b = false;
            }
        }
    }

    @Override // com.bumptech.glide.manager.e
    public final void h() {
        o oVarB = o.b(this.f2973a);
        com.bumptech.glide.k kVar = this.f2974b;
        synchronized (oVarB) {
            ((HashSet) oVarB.d).add(kVar);
            oVarB.c();
        }
    }

    @Override // com.bumptech.glide.manager.e
    public final void i() {
    }
}
