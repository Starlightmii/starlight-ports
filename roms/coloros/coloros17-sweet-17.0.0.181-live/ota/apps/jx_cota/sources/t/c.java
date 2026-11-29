package t;

import android.content.Context;
import android.util.AttributeSet;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9154a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9155b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f9156c = null;
    public HashMap d;

    public static float f(Number number) {
        return number instanceof Float ? ((Float) number).floatValue() : Float.parseFloat(number.toString());
    }

    public abstract void a(HashMap map);

    public abstract c b();

    public abstract void c(HashSet hashSet);

    public abstract void d(Context context, AttributeSet attributeSet);

    public void e(HashMap map) {
    }
}
