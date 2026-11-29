package com.oplus.systemui.plugins.r8;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.rj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC0517rj {
    public static int a(float f, float f2, float f3) {
        return Math.round((f + f2) * f3);
    }

    public static int b(int i, int i2, String str) {
        return (str.hashCode() + i) * i2;
    }

    public static int c(long j, int i, int i2) {
        return (Long.hashCode(j) + i) * i2;
    }

    public static int d(CharSequence charSequence, String str, Function1 function1, String str2) {
        Intrinsics.checkNotNullParameter(charSequence, str);
        Intrinsics.checkNotNullParameter(function1, str2);
        return charSequence.length();
    }

    public static com.oplus.systemui.plugins.seedling.statemachine.animation.f e(com.oplus.systemui.plugins.seedling.statemachine.animation.f fVar, com.oplus.systemui.plugins.seedling.engine.statemachineengine.q qVar, String str, String str2) {
        fVar.a();
        com.oplus.systemui.plugins.seedling.statemachine.animation.f fVar2 = new com.oplus.systemui.plugins.seedling.statemachine.animation.f(qVar);
        Intrinsics.checkNotNullParameter(str, str2);
        return fVar2;
    }

    public static Object f(CharSequence charSequence, int i, Function1 function1) {
        return function1.invoke(Character.valueOf(charSequence.charAt(i)));
    }

    public static String g(int i, int i2, String str, String str2) {
        return str + i + str2 + i2;
    }

    public static String h(int i, String str) {
        return str + i;
    }

    public static String i(RecyclerView recyclerView, StringBuilder sb) {
        sb.append(recyclerView.exceptionLabel());
        return sb.toString();
    }

    public static String j(String str, boolean z) {
        return str + z;
    }

    public static String k(StringBuilder sb, int i, int i2, String str) {
        sb.append(i);
        sb.append(str);
        sb.append(i2);
        return sb.toString();
    }

    public static StringBuilder l(int i, String str, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i);
        sb.append(str2);
        return sb;
    }

    public static StringBuilder m(String str, String str2, String str3, String str4, String str5) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        sb.append(str5);
        return sb;
    }

    public static StringBuilder n(String str, boolean z, String str2, boolean z2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(z);
        sb.append(str2);
        sb.append(z2);
        sb.append(str3);
        return sb;
    }

    public static void o(String str, com.oplus.systemui.plugins.seedling.statemachine.animation.f fVar, String str2, String str3) {
        fVar.b(AbstractC0594uc.D(str));
        Intrinsics.checkNotNullParameter(str2, str3);
    }
}
