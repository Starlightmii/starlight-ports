package com.google.crypto.tink.shaded.protobuf;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class e1 {
    public static final e1 c = new e1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f6819b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f6818a = new u(1);

    public final l1 a(Class cls) {
        x0 x0VarX;
        l1 l1Var;
        y0 y0Var;
        Class cls2;
        l0.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.f6819b;
        l1 l1Var2 = (l1) concurrentHashMap.get(cls);
        if (l1Var2 != null) {
            return l1Var2;
        }
        u uVar = this.f6818a;
        uVar.getClass();
        Class cls3 = m1.f6842a;
        if (!f0.class.isAssignableFrom(cls) && (cls2 = m1.f6842a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
        g1 g1VarA = ((s0) uVar.f6883a).a(cls);
        if ((g1VarA.d & 2) == 2) {
            boolean zIsAssignableFrom = f0.class.isAssignableFrom(cls);
            w0 w0Var = g1VarA.f6823a;
            if (zIsAssignableFrom) {
                y0Var = new y0(m1.d, z.f6915a, w0Var);
            } else {
                n1 n1Var = m1.f6843b;
                y yVar = z.f6916b;
                if (yVar == null) {
                    throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                }
                y0Var = new y0(n1Var, yVar, w0Var);
            }
            l1Var = y0Var;
        } else {
            if (f0.class.isAssignableFrom(cls)) {
                x0VarX = g1VarA.d() == ProtoSyntax.PROTO2 ? x0.x(g1VarA, a1.f6807b, q0.f6869b, m1.d, z.f6915a, u0.f6885b) : x0.x(g1VarA, a1.f6807b, q0.f6869b, m1.d, null, u0.f6885b);
            } else if (g1VarA.d() == ProtoSyntax.PROTO2) {
                z0 z0Var = a1.f6806a;
                o0 o0Var = q0.f6868a;
                n1 n1Var2 = m1.f6843b;
                y yVar2 = z.f6916b;
                if (yVar2 == null) {
                    throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                }
                x0VarX = x0.x(g1VarA, z0Var, o0Var, n1Var2, yVar2, u0.f6884a);
            } else {
                x0VarX = x0.x(g1VarA, a1.f6806a, q0.f6868a, m1.c, null, u0.f6884a);
            }
            l1Var = x0VarX;
        }
        l1 l1Var3 = (l1) concurrentHashMap.putIfAbsent(cls, l1Var);
        return l1Var3 != null ? l1Var3 : l1Var;
    }
}
