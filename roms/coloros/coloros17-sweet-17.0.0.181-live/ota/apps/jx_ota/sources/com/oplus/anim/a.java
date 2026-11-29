package com.oplus.anim;

import android.graphics.Rect;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public HashMap c;
    public HashMap d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public HashMap f7239e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ArrayList f7240f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public k.k f7241g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public k.e f7242h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ArrayList f7243i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Rect f7244j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f7245k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f7246l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f7247m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f7248n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b0 f7237a = new b0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashSet f7238b = new HashSet();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f7249o = 0;

    public final void a(String str) {
        l8.c.b(str);
        this.f7238b.add(str);
    }

    public final float b() {
        return (long) (((this.f7246l - this.f7245k) / this.f7247m) * 1000.0f);
    }

    public final f8.h c(String str) {
        int size = this.f7240f.size();
        for (int i9 = 0; i9 < size; i9++) {
            f8.h hVar = (f8.h) this.f7240f.get(i9);
            String str2 = hVar.f8884a;
            if (str2.equalsIgnoreCase(str) || (l8.f.f(str2, "\r") && str2.substring(0, str2.length() - 1).equalsIgnoreCase(str))) {
                return hVar;
            }
        }
        return null;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("EffectiveAnimationComposition:\n");
        Iterator it = this.f7243i.iterator();
        while (it.hasNext()) {
            sb2.append(((i8.g) it.next()).a("\t"));
        }
        return sb2.toString();
    }
}
