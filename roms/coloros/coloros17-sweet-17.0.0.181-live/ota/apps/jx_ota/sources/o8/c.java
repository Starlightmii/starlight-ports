package o8;

import android.net.Uri;
import com.oplus.coreapp.appfeature.AppFeatureCache$CACHE_MODE;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ArrayList f12020a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Uri f12021b = Uri.parse("content://com.oplus.customize.coreapp.configmanager.configprovider.AppFeatureProvider").buildUpon().appendPath("app_feature").build();
    public static boolean c = false;
    public static AppFeatureCache$CACHE_MODE d = AppFeatureCache$CACHE_MODE.CACHE_INVAILD;
}
