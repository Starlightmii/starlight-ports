package com.google.gson.internal;

import java.io.IOException;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class Excluder implements com.google.gson.m, Cloneable {
    public static final Excluder c = new Excluder();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f6961a = Collections.emptyList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f6962b = Collections.emptyList();

    public static boolean d(Class cls) {
        return !Enum.class.isAssignableFrom(cls) && (cls.getModifiers() & 8) == 0 && (cls.isAnonymousClass() || cls.isLocalClass());
    }

    @Override // com.google.gson.m
    public final com.google.gson.l b(final com.google.gson.b bVar, final r7.a aVar) {
        final boolean z10;
        final boolean z11;
        boolean zD = d(aVar.f12769a);
        if (zD) {
            z10 = true;
        } else {
            c(true);
            z10 = false;
        }
        if (zD) {
            z11 = true;
        } else {
            c(false);
            z11 = false;
        }
        if (z10 || z11) {
            return new com.google.gson.l() { // from class: com.google.gson.internal.Excluder.1

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public com.google.gson.l f6963a;

                @Override // com.google.gson.l
                public final Object b(s7.b bVar2) throws IOException {
                    if (z11) {
                        bVar2.D();
                        return null;
                    }
                    com.google.gson.l lVarH = this.f6963a;
                    if (lVarH == null) {
                        lVarH = bVar.h(Excluder.this, aVar);
                        this.f6963a = lVarH;
                    }
                    return lVarH.b(bVar2);
                }

                @Override // com.google.gson.l
                public final void c(s7.c cVar, Object obj) throws IOException {
                    if (z10) {
                        cVar.i();
                        return;
                    }
                    com.google.gson.l lVarH = this.f6963a;
                    if (lVarH == null) {
                        lVarH = bVar.h(Excluder.this, aVar);
                        this.f6963a = lVarH;
                    }
                    lVarH.c(cVar, obj);
                }
            };
        }
        return null;
    }

    public final void c(boolean z10) {
        Iterator it = (z10 ? this.f6961a : this.f6962b).iterator();
        if (it.hasNext()) {
            throw androidx.view.e.e(it);
        }
    }

    public final Object clone() {
        try {
            return (Excluder) super.clone();
        } catch (CloneNotSupportedException e3) {
            throw new AssertionError(e3);
        }
    }
}
