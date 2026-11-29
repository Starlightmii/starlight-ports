package n8;

import android.graphics.Typeface;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Typeface f11867a = new Typeface.Builder("/system/fonts/Roboto-Regular.ttf").build();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ArrayList f11868b = new ArrayList(Arrays.asList("OPPO Sans", "One Sans"));
    public static final ArrayList c;
    public static final ArrayList d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ArrayList f11869e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ArrayList f11870f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ArrayList f11871g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ArrayList f11872h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final ArrayList f11873i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final ArrayList f11874j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final List f11875k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final ArrayList f11876l;

    static {
        ArrayList arrayList = new ArrayList();
        c = arrayList;
        arrayList.add("notifyManualDownloadInstall");
        arrayList.add("dialogManualDownloadInstall");
        arrayList.add("upgradeInviteManualDownloadInstall");
        arrayList.add("UIManualDownloadInstall");
        ArrayList arrayList2 = new ArrayList();
        d = arrayList2;
        arrayList2.add("notification_install_tonight");
        arrayList2.add("notification_install");
        arrayList2.add("global_dialog_install");
        arrayList2.add("global_dialog_install_delay");
        arrayList2.add("ui_install");
        arrayList2.add("upgrade_invite_install");
        ArrayList arrayList3 = new ArrayList();
        f11869e = arrayList3;
        arrayList3.add("compatibilityDialogDownload");
        arrayList3.add("passwordPageDownload");
        f11870f = new ArrayList(Arrays.asList("update_beta", "dev_beta", "beta"));
        f11871g = new ArrayList(Arrays.asList("update_alpha", "internal_alpha", "dev_alpha", "alpha"));
        ArrayList arrayList4 = new ArrayList();
        f11872h = arrayList4;
        arrayList4.add(1);
        arrayList4.add(2);
        arrayList4.add(3);
        arrayList4.add(4);
        arrayList4.add(5);
        arrayList4.add(6);
        arrayList4.add(7);
        arrayList4.add(8);
        arrayList4.add(9);
        arrayList4.add(10);
        arrayList4.add(34);
        arrayList4.add(11);
        arrayList4.add(12);
        arrayList4.add(13);
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(2);
        arrayList5.add(4);
        arrayList5.add(5);
        ArrayList arrayList6 = new ArrayList();
        f11873i = arrayList6;
        arrayList6.add(6);
        arrayList6.add(12);
        arrayList6.add(7);
        arrayList6.add(30);
        ArrayList arrayList7 = new ArrayList();
        f11874j = arrayList7;
        arrayList7.add(1);
        arrayList7.add(4);
        arrayList7.add(5);
        arrayList7.add(7);
        arrayList7.add(30);
        f11875k = Collections.unmodifiableList(Arrays.asList(8, 9, 11, 34));
        ArrayList arrayList8 = new ArrayList();
        f11876l = arrayList8;
        arrayList8.add(-3);
        arrayList8.add(5);
        arrayList8.add(4);
    }
}
