package com.google.gson;

import com.google.gson.internal.LinkedTreeMap;

/* JADX INFO: loaded from: classes.dex */
public final class h extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedTreeMap f6959a = new LinkedTreeMap(false);

    public final boolean equals(Object obj) {
        return obj == this || ((obj instanceof h) && ((h) obj).f6959a.equals(this.f6959a));
    }

    public final void h(String str, f fVar) {
        if (fVar == null) {
            fVar = g.f6958a;
        }
        this.f6959a.put(str, fVar);
    }

    public final int hashCode() {
        return this.f6959a.hashCode();
    }

    public final void i(Boolean bool, String str) {
        h(str, new i(bool));
    }

    public final void j(String str, Number number) {
        h(str, new i(number));
    }

    public final void k(String str, String str2) {
        h(str, str2 == null ? g.f6958a : new i(str2));
    }
}
