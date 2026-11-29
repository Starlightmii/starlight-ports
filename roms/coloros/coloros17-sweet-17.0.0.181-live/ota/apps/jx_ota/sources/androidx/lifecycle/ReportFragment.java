package androidx.lifecycle;

import android.app.Activity;
import android.app.Fragment;
import android.app.FragmentManager;

/* JADX INFO: loaded from: classes.dex */
public class ReportFragment extends Fragment {
    /* JADX WARN: Multi-variable type inference failed */
    public static void a(Activity activity, Lifecycle$Event lifecycle$Event) {
        if (activity instanceof y) {
            r lifecycle = ((y) activity).getLifecycle();
            if (lifecycle instanceof b0) {
                ((b0) lifecycle).e(lifecycle$Event);
            }
        }
    }

    public static void b(Activity activity) {
        s0.registerIn(activity);
        FragmentManager fragmentManager = activity.getFragmentManager();
        if (fragmentManager.findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag") == null) {
            fragmentManager.beginTransaction().add(new ReportFragment(), "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag").commit();
            fragmentManager.executePendingTransactions();
        }
    }
}
