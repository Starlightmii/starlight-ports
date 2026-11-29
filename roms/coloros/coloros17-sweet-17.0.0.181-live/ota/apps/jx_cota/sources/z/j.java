package z;

import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ColorStateList f10862a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Configuration f10863b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10864c;

    public j(ColorStateList colorStateList, Configuration configuration, Resources.Theme theme) {
        this.f10862a = colorStateList;
        this.f10863b = configuration;
        this.f10864c = theme == null ? 0 : theme.hashCode();
    }
}
