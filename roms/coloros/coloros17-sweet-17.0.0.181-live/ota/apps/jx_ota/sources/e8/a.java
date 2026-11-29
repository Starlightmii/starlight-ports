package e8;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import com.oplus.anim.y;
import java.util.HashMap;
import l8.c;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final Object d = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f8706a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f8707b;
    public final HashMap c;

    public a(Drawable.Callback callback, String str, HashMap map) {
        if (TextUtils.isEmpty(str) || str.charAt(str.length() - 1) == '/') {
            this.f8707b = str;
        } else {
            this.f8707b = str.concat("/");
        }
        this.c = map;
        if (callback instanceof View) {
            this.f8706a = ((View) callback).getContext().getApplicationContext();
        } else {
            c.b("EffectiveAnimationDrawable must be inside of a view for images to work.");
            this.f8706a = null;
        }
    }

    public final void a(String str, Bitmap bitmap) {
        synchronized (d) {
            c.b("putBitmap key = " + str);
            ((y) this.c.get(str)).d = bitmap;
        }
    }
}
