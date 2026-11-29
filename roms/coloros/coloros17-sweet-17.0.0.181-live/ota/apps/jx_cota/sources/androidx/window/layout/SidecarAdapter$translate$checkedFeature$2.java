package androidx.window.layout;

import androidx.window.sidecar.SidecarDisplayFeature;
import ja.l;
import ka.i;
import ka.j;

/* JADX INFO: loaded from: classes.dex */
final class SidecarAdapter$translate$checkedFeature$2 extends j implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SidecarAdapter$translate$checkedFeature$2 f2394a = new SidecarAdapter$translate$checkedFeature$2();

    public SidecarAdapter$translate$checkedFeature$2() {
        super(1);
    }

    @Override // ja.l
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Boolean invoke(SidecarDisplayFeature sidecarDisplayFeature) {
        i.e(sidecarDisplayFeature, "$this$require");
        return Boolean.valueOf((sidecarDisplayFeature.getRect().width() == 0 && sidecarDisplayFeature.getRect().height() == 0) ? false : true);
    }
}
