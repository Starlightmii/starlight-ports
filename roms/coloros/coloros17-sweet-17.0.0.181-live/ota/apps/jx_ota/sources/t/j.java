package t;

import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ColorStateList f13103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Configuration f13104b;
    public final int c;

    public j(ColorStateList colorStateList, Configuration configuration, Resources.Theme theme) {
        this.f13103a = colorStateList;
        this.f13104b = configuration;
        this.c = theme == null ? 0 : theme.hashCode();
    }
}
