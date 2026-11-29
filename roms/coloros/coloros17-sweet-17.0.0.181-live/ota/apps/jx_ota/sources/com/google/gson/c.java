package com.google.gson;

import com.google.gson.internal.Excluder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Excluder f6944a = Excluder.c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LongSerializationPolicy f6945b = LongSerializationPolicy.DEFAULT;
    public final FieldNamingPolicy c = FieldNamingPolicy.IDENTITY;
    public final HashMap d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f6946e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f6947f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f6948g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f6949h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f6950i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f6951j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f6952k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f6953l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ToNumberPolicy f6954m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ToNumberPolicy f6955n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final LinkedList f6956o;

    public c() {
        FieldNamingPolicy fieldNamingPolicy = b.f6932l;
        this.f6949h = 2;
        this.f6950i = 2;
        this.f6951j = true;
        this.f6952k = false;
        this.f6953l = true;
        this.f6954m = b.f6933m;
        this.f6955n = b.f6934n;
        this.f6956o = new LinkedList();
    }

    public final b a() {
        int i9;
        m mVarA;
        m mVarA2;
        ArrayList arrayList = this.f6946e;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f6947f;
        ArrayList arrayList3 = new ArrayList(arrayList2.size() + size + 3);
        arrayList3.addAll(arrayList);
        Collections.reverse(arrayList3);
        ArrayList arrayList4 = new ArrayList(arrayList2);
        Collections.reverse(arrayList4);
        arrayList3.addAll(arrayList4);
        boolean z10 = com.google.gson.internal.sql.b.f7091a;
        com.google.gson.internal.bind.a aVar = com.google.gson.internal.bind.b.f7015b;
        int i10 = this.f6949h;
        if (i10 != 2 && (i9 = this.f6950i) != 2) {
            m mVarA3 = aVar.a(i10, i9);
            if (z10) {
                mVarA = com.google.gson.internal.sql.b.c.a(i10, i9);
                mVarA2 = com.google.gson.internal.sql.b.f7092b.a(i10, i9);
            } else {
                mVarA = null;
                mVarA2 = null;
            }
            arrayList3.add(mVarA3);
            if (z10) {
                arrayList3.add(mVarA);
                arrayList3.add(mVarA2);
            }
        }
        return new b(this.f6944a, this.c, new HashMap(this.d), this.f6948g, this.f6951j, this.f6952k, this.f6953l, this.f6945b, new ArrayList(arrayList), new ArrayList(arrayList2), arrayList3, this.f6954m, this.f6955n, new ArrayList(this.f6956o));
    }
}
