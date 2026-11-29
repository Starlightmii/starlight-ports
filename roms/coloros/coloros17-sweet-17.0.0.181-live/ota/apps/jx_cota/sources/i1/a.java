package i1;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final Object d = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f6347a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f6348b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f6349c;

    public a(Drawable.Callback callback, String str, Map map) {
        if (TextUtils.isEmpty(str) || str.charAt(str.length() - 1) == '/') {
            this.f6348b = str;
        } else {
            this.f6348b = str.concat("/");
        }
        this.f6349c = map;
        if (callback instanceof View) {
            this.f6347a = ((View) callback).getContext().getApplicationContext();
        } else {
            this.f6347a = null;
        }
    }
}
