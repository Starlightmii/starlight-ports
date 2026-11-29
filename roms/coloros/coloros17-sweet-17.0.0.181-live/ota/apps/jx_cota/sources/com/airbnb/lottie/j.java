package com.airbnb.lottie;

import android.graphics.Bitmap;
import android.graphics.Rect;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public HashMap f2816c;
    public HashMap d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f2817e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public HashMap f2818f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ArrayList f2819g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public l.m f2820h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public l.e f2821i;
    public ArrayList j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Rect f2822k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f2823l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f2824m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f2825n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e0 f2814a = new e0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashSet f2815b = new HashSet();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f2826o = 0;

    public final void a(String str) {
        q1.b.b(str);
        this.f2815b.add(str);
    }

    public final float b() {
        return (long) (((this.f2824m - this.f2823l) / this.f2825n) * 1000.0f);
    }

    public final Map c() {
        float fC = q1.g.c();
        if (fC != this.f2817e) {
            this.f2817e = fC;
            for (Map.Entry entry : this.d.entrySet()) {
                HashMap map = this.d;
                String str = (String) entry.getKey();
                y yVar = (y) entry.getValue();
                float f2 = this.f2817e / fC;
                int i7 = (int) (yVar.f2885a * f2);
                int i10 = (int) (yVar.f2886b * f2);
                y yVar2 = new y(yVar.f2887c, i7, i10, yVar.d, yVar.f2888e);
                Bitmap bitmap = yVar.f2889f;
                if (bitmap != null) {
                    yVar2.f2889f = Bitmap.createScaledBitmap(bitmap, i7, i10, true);
                }
                map.put(str, yVar2);
            }
        }
        return this.d;
    }

    public final j1.h d(String str) {
        int size = this.f2819g.size();
        for (int i7 = 0; i7 < size; i7++) {
            j1.h hVar = (j1.h) this.f2819g.get(i7);
            String str2 = hVar.f6437a;
            if (str2.equalsIgnoreCase(str) || (str2.endsWith(StringUtils.CR) && str2.substring(0, str2.length() - 1).equalsIgnoreCase(str))) {
                return hVar;
            }
        }
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LottieComposition:\n");
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            sb.append(((m1.e) obj).a("\t"));
        }
        return sb.toString();
    }
}
