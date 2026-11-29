package com.coui.component.responsiveui.status;

import androidx.window.layout.DisplayFeature;
import androidx.window.layout.FoldingFeature;
import java.util.List;
import ka.f;
import ka.i;
import x9.t;

/* JADX INFO: loaded from: classes.dex */
public final class WindowFeature {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f4158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f4159b;

    /* JADX WARN: Multi-variable type inference failed */
    public WindowFeature() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WindowFeature copy$default(WindowFeature windowFeature, List list, List list2, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            list = windowFeature.f4158a;
        }
        if ((i7 & 2) != 0) {
            list2 = windowFeature.f4159b;
        }
        return windowFeature.copy(list, list2);
    }

    public final List<DisplayFeature> component1() {
        return this.f4158a;
    }

    public final List<FoldingFeature> component2() {
        return this.f4159b;
    }

    public final WindowFeature copy(List<? extends DisplayFeature> list, List<? extends FoldingFeature> list2) {
        i.e(list, "displayFeatureList");
        i.e(list2, "foldingFeatureList");
        return new WindowFeature(list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WindowFeature)) {
            return false;
        }
        WindowFeature windowFeature = (WindowFeature) obj;
        return i.a(this.f4158a, windowFeature.f4158a) && i.a(this.f4159b, windowFeature.f4159b);
    }

    public final List<DisplayFeature> getDisplayFeatureList() {
        return this.f4158a;
    }

    public final List<FoldingFeature> getFoldingFeatureList() {
        return this.f4159b;
    }

    public int hashCode() {
        return this.f4159b.hashCode() + (this.f4158a.hashCode() * 31);
    }

    public String toString() {
        return "WindowFeature { displayFeature = " + this.f4158a + ", foldingFeature = " + this.f4159b + " }";
    }

    public WindowFeature(List<? extends DisplayFeature> list, List<? extends FoldingFeature> list2) {
        i.e(list, "displayFeatureList");
        i.e(list2, "foldingFeatureList");
        this.f4158a = list;
        this.f4159b = list2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ WindowFeature(List list, List list2, int i7, f fVar) {
        int i10 = i7 & 1;
        t tVar = t.f10713a;
        this(i10 != 0 ? tVar : list, (i7 & 2) != 0 ? tVar : list2);
    }
}
