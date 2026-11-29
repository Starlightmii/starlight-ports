package y7;

import android.net.Uri;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ArrayList f10801a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ArrayList f10802b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ArrayList f10803c = new ArrayList();
    public static final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f10804e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f10805f;

    static {
        Uri.parse("content://com.oplus.customize.coreapp.configmanager.configprovider.AppFeatureProvider").buildUpon().appendPath("app_feature").build();
        d = 2;
        f10804e = 2;
        f10805f = 2;
    }
}
