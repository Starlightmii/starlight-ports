package m7;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import com.oplus.anim.u;
import java.util.HashMap;
import u7.c;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final Object d = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f7158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f7159b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f7160c;

    public a(Drawable.Callback callback, String str, HashMap map) {
        if (TextUtils.isEmpty(str) || str.charAt(str.length() - 1) == '/') {
            this.f7159b = str;
        } else {
            this.f7159b = str.concat("/");
        }
        this.f7160c = map;
        if (callback instanceof View) {
            this.f7158a = ((View) callback).getContext().getApplicationContext();
        } else {
            c.b("EffectiveAnimationDrawable must be inside of a view for images to work.");
            this.f7158a = null;
        }
    }

    public final void a(String str, Bitmap bitmap) {
        synchronized (d) {
            c.b("putBitmap key = " + str);
            ((u) this.f7160c.get(str)).d = bitmap;
        }
    }
}
