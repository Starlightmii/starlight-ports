package com.coui.component.responsiveui.status;

import androidx.window.layout.DisplayFeature;
import androidx.window.layout.FoldingFeature;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ0\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\rR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001c\u0010\r¨\u0006\u001d"}, d2 = {"Lcom/coui/component/responsiveui/status/WindowFeature;", "", "", "Landroidx/window/layout/DisplayFeature;", "displayFeatureList", "Landroidx/window/layout/FoldingFeature;", "foldingFeatureList", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "component1", "()Ljava/util/List;", "component2", "copy", "(Ljava/util/List;Ljava/util/List;)Lcom/coui/component/responsiveui/status/WindowFeature;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "getDisplayFeatureList", "b", "getFoldingFeatureList", "coui-support-responsiveui_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class WindowFeature {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final List displayFeatureList;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public final List foldingFeatureList;

    public WindowFeature() {
        this(null, null, 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WindowFeature copy$default(WindowFeature windowFeature, List list, List list2, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            list = windowFeature.displayFeatureList;
        }
        if ((i9 & 2) != 0) {
            list2 = windowFeature.foldingFeatureList;
        }
        return windowFeature.copy(list, list2);
    }

    public final List<DisplayFeature> component1() {
        return this.displayFeatureList;
    }

    public final List<FoldingFeature> component2() {
        return this.foldingFeatureList;
    }

    public final WindowFeature copy(List<? extends DisplayFeature> displayFeatureList, List<? extends FoldingFeature> foldingFeatureList) {
        j.g(displayFeatureList, "displayFeatureList");
        j.g(foldingFeatureList, "foldingFeatureList");
        return new WindowFeature(displayFeatureList, foldingFeatureList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WindowFeature)) {
            return false;
        }
        WindowFeature windowFeature = (WindowFeature) other;
        return j.b(this.displayFeatureList, windowFeature.displayFeatureList) && j.b(this.foldingFeatureList, windowFeature.foldingFeatureList);
    }

    public final List<DisplayFeature> getDisplayFeatureList() {
        return this.displayFeatureList;
    }

    public final List<FoldingFeature> getFoldingFeatureList() {
        return this.foldingFeatureList;
    }

    public int hashCode() {
        return this.foldingFeatureList.hashCode() + (this.displayFeatureList.hashCode() * 31);
    }

    public String toString() {
        return "WindowFeature { displayFeature = " + this.displayFeatureList + ", foldingFeature = " + this.foldingFeatureList + " }";
    }

    public WindowFeature(List<? extends DisplayFeature> displayFeatureList, List<? extends FoldingFeature> foldingFeatureList) {
        j.g(displayFeatureList, "displayFeatureList");
        j.g(foldingFeatureList, "foldingFeatureList");
        this.displayFeatureList = displayFeatureList;
        this.foldingFeatureList = foldingFeatureList;
    }

    public WindowFeature(List list, List list2, int i9, f fVar) {
        this((i9 & 1) != 0 ? EmptyList.INSTANCE : list, (i9 & 2) != 0 ? EmptyList.INSTANCE : list2);
    }
}
