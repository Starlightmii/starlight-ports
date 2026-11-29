package be;

import android.net.Uri;
import android.provider.BaseColumns;
import kotlin.reflect.w;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b implements BaseColumns {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Uri f2651a;

    static {
        StringBuilder sbA = w.a("content://");
        sbA.append(c.f2652a);
        sbA.append("/update_info");
        f2651a = Uri.parse(sbA.toString());
    }
}
