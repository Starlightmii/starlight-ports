package com.oplus.systemui.plugins.r8;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class Q2 implements M0 {
    public final /* synthetic */ int a;
    public final Object b;

    public Q2() {
        this.a = 2;
        this.b = new ArrayList();
    }

    @Override // com.oplus.systemui.plugins.r8.M0
    public List b() {
        return (List) this.b;
    }

    @Override // com.oplus.systemui.plugins.r8.M0
    public boolean c() {
        List list = (List) this.b;
        return list.isEmpty() || (list.size() == 1 && ((Xd) list.get(0)).c());
    }

    public void d(com.oplus.systemui.plugins.seedling.state.d observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        ((ArrayList) this.b).add(observer);
    }

    public void e(com.oplus.systemui.plugins.seedling.state.d observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        ((ArrayList) this.b).remove(observer);
    }

    public void f(Bundle res) {
        Intrinsics.checkNotNullParameter(res, "res");
        ArrayList arrayList = (ArrayList) this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((com.oplus.systemui.plugins.seedling.state.d) obj).a(res);
        }
    }

    public String toString() {
        switch (this.a) {
            case 0:
                StringBuilder sb = new StringBuilder();
                List list = (List) this.b;
                if (!list.isEmpty()) {
                    sb.append("values=");
                    sb.append(Arrays.toString(list.toArray()));
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public Q2(List list) {
        this.a = 0;
        this.b = list;
    }

    public Q2(com.oplus.systemui.plugins.seedling.engine.taskengine.c cVar, Object obj) {
        this.a = 1;
        this.b = obj;
    }
}
