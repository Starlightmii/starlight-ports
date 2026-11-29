package com.google.gson.internal.bind;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class g extends s7.c {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final f f7022v = new f();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final com.google.gson.i f7023w = new com.google.gson.i("closed");

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final ArrayList f7024s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public String f7025t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public com.google.gson.f f7026u;

    public g() {
        super(f7022v);
        this.f7024s = new ArrayList();
        this.f7026u = com.google.gson.g.f6958a;
    }

    @Override // s7.c
    public final void b() {
        com.google.gson.d dVar = new com.google.gson.d();
        u(dVar);
        this.f7024s.add(dVar);
    }

    @Override // s7.c
    public final void c() {
        com.google.gson.h hVar = new com.google.gson.h();
        u(hVar);
        this.f7024s.add(hVar);
    }

    @Override // s7.c, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        ArrayList arrayList = this.f7024s;
        if (!arrayList.isEmpty()) {
            throw new IOException("Incomplete document");
        }
        arrayList.add(f7023w);
    }

    @Override // s7.c
    public final void e() {
        ArrayList arrayList = this.f7024s;
        if (arrayList.isEmpty() || this.f7025t != null) {
            throw new IllegalStateException();
        }
        if (!(t() instanceof com.google.gson.d)) {
            throw new IllegalStateException();
        }
        arrayList.remove(arrayList.size() - 1);
    }

    @Override // s7.c
    public final void f() {
        ArrayList arrayList = this.f7024s;
        if (arrayList.isEmpty() || this.f7025t != null) {
            throw new IllegalStateException();
        }
        if (!(t() instanceof com.google.gson.h)) {
            throw new IllegalStateException();
        }
        arrayList.remove(arrayList.size() - 1);
    }

    @Override // s7.c, java.io.Flushable
    public final void flush() {
    }

    @Override // s7.c
    public final void g(String str) {
        Objects.requireNonNull(str, "name == null");
        if (this.f7024s.isEmpty() || this.f7025t != null) {
            throw new IllegalStateException();
        }
        if (!(t() instanceof com.google.gson.h)) {
            throw new IllegalStateException();
        }
        this.f7025t = str;
    }

    @Override // s7.c
    public final s7.c i() {
        u(com.google.gson.g.f6958a);
        return this;
    }

    @Override // s7.c
    public final void l(double d) {
        if (this.f13031f || !(Double.isNaN(d) || Double.isInfinite(d))) {
            u(new com.google.gson.i(Double.valueOf(d)));
        } else {
            throw new IllegalArgumentException("JSON forbids NaN and infinities: " + d);
        }
    }

    @Override // s7.c
    public final void m(long j2) {
        u(new com.google.gson.i(Long.valueOf(j2)));
    }

    @Override // s7.c
    public final void n(Boolean bool) {
        if (bool == null) {
            u(com.google.gson.g.f6958a);
        } else {
            u(new com.google.gson.i(bool));
        }
    }

    @Override // s7.c
    public final void o(Number number) {
        if (number == null) {
            u(com.google.gson.g.f6958a);
            return;
        }
        if (!this.f13031f) {
            double dDoubleValue = number.doubleValue();
            if (Double.isNaN(dDoubleValue) || Double.isInfinite(dDoubleValue)) {
                throw new IllegalArgumentException("JSON forbids NaN and infinities: " + number);
            }
        }
        u(new com.google.gson.i(number));
    }

    @Override // s7.c
    public final void p(String str) {
        if (str == null) {
            u(com.google.gson.g.f6958a);
        } else {
            u(new com.google.gson.i(str));
        }
    }

    @Override // s7.c
    public final void q(boolean z10) {
        u(new com.google.gson.i(Boolean.valueOf(z10)));
    }

    public final com.google.gson.f s() {
        ArrayList arrayList = this.f7024s;
        if (arrayList.isEmpty()) {
            return this.f7026u;
        }
        throw new IllegalStateException("Expected one JSON element but was " + arrayList);
    }

    public final com.google.gson.f t() {
        ArrayList arrayList = this.f7024s;
        return (com.google.gson.f) arrayList.get(arrayList.size() - 1);
    }

    public final void u(com.google.gson.f fVar) {
        if (this.f7025t != null) {
            if (!(fVar instanceof com.google.gson.g) || this.f13034i) {
                ((com.google.gson.h) t()).h(this.f7025t, fVar);
            }
            this.f7025t = null;
            return;
        }
        if (this.f7024s.isEmpty()) {
            this.f7026u = fVar;
            return;
        }
        com.google.gson.f fVarT = t();
        if (!(fVarT instanceof com.google.gson.d)) {
            throw new IllegalStateException();
        }
        ((com.google.gson.d) fVarT).f6957a.add(fVar);
    }
}
