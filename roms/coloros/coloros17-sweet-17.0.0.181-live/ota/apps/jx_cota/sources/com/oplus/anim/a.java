package com.oplus.anim;

import android.graphics.Rect;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public HashMap f5134c;
    public HashMap d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public HashMap f5135e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ArrayList f5136f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public l.m f5137g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public l.e f5138h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ArrayList f5139i;
    public Rect j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f5140k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f5141l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f5142m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y f5132a = new y();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashSet f5133b = new HashSet();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f5143n = 0;

    public final void a(String str) {
        u7.c.b(str);
        this.f5133b.add(str);
    }

    public final float b() {
        return (long) (((this.f5141l - this.f5140k) / this.f5142m) * 1000.0f);
    }

    public final n7.h c(String str) {
        int size = this.f5136f.size();
        for (int i7 = 0; i7 < size; i7++) {
            n7.h hVar = (n7.h) this.f5136f.get(i7);
            String str2 = hVar.f7339a;
            if (str2.equalsIgnoreCase(str) || (u7.f.f(str2, StringUtils.CR) && str2.substring(0, str2.length() - 1).equalsIgnoreCase(str))) {
                return hVar;
            }
        }
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EffectiveAnimationComposition:\n");
        ArrayList arrayList = this.f5139i;
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            sb.append(((q7.e) obj).a("\t"));
        }
        return sb.toString();
    }
}
