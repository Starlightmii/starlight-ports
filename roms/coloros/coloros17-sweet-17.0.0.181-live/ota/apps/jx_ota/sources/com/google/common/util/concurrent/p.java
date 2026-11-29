package com.google.common.util.concurrent;

import com.google.common.collect.z4;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public abstract class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c0 f6766a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final m f6767b;

    static {
        z4 z4Var = new z4();
        z4Var.e();
        z4Var.c();
        f6766a = new c0(p.class);
        f6767b = new m();
    }

    public static void a(n nVar) {
        if (nVar.isAcquiredByCurrentThread()) {
            return;
        }
        List list = (List) f6767b.get();
        Objects.requireNonNull(list);
        List list2 = list;
        nVar.getLockGraphNode();
        for (int size = list2.size() - 1; size >= 0; size--) {
            if (list2.get(size) == null) {
                list2.remove(size);
                return;
            }
        }
    }
}
