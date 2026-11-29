package f4;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.FragmentManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.util.Log;
import android.util.TypedValue;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.k0;
import com.google.android.gms.base.R$drawable;
import com.google.android.gms.base.R$string;
import com.google.android.gms.common.ErrorDialogFragment;
import com.google.android.gms.common.api.GoogleApiActivity;

/* JADX INFO: loaded from: classes.dex */
public final class a extends b {
    public static final Object c = new Object();
    public static final a d = new a();

    public static AlertDialog e(Activity activity, int i9, i4.f fVar, DialogInterface.OnCancelListener onCancelListener) {
        String string;
        if (i9 == 0) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        activity.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        AlertDialog.Builder builder = "Theme.Dialog.Alert".equals(activity.getResources().getResourceEntryName(typedValue.resourceId)) ? new AlertDialog.Builder(activity, 5) : null;
        if (builder == null) {
            builder = new AlertDialog.Builder(activity);
        }
        builder.setMessage(i4.e.b(i9, activity));
        if (onCancelListener != null) {
            builder.setOnCancelListener(onCancelListener);
        }
        Resources resources = activity.getResources();
        if (i9 == 1) {
            string = resources.getString(R$string.common_google_play_services_install_button);
        } else if (i9 != 2) {
            string = i9 != 3 ? resources.getString(R.string.ok) : resources.getString(R$string.common_google_play_services_enable_button);
        } else {
            string = resources.getString(R$string.common_google_play_services_update_button);
        }
        if (string != null) {
            builder.setPositiveButton(string, fVar);
        }
        String strC = i4.e.c(i9, activity);
        if (strC != null) {
            builder.setTitle(strC);
        }
        Log.w("GoogleApiAvailability", androidx.view.e.f(i9, "Creating dialog for Google Play services availability issue. ConnectionResult="), new IllegalArgumentException());
        return builder.create();
    }

    public static void f(Activity activity, AlertDialog alertDialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (activity instanceof FragmentActivity) {
                k0 k0VarH0 = ((FragmentActivity) activity).h0();
                e eVar = new e();
                i4.l.e(alertDialog, "Cannot display null dialog");
                alertDialog.setOnCancelListener(null);
                alertDialog.setOnDismissListener(null);
                eVar.f8805o0 = alertDialog;
                if (onCancelListener != null) {
                    eVar.f8806p0 = onCancelListener;
                }
                eVar.c0(k0VarH0, str);
                return;
            }
        } catch (NoClassDefFoundError unused) {
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        ErrorDialogFragment errorDialogFragment = new ErrorDialogFragment();
        i4.l.e(alertDialog, "Cannot display null dialog");
        alertDialog.setOnCancelListener(null);
        alertDialog.setOnDismissListener(null);
        errorDialogFragment.f5015a = alertDialog;
        if (onCancelListener != null) {
            errorDialogFragment.f5016b = onCancelListener;
        }
        errorDialogFragment.show(fragmentManager, str);
    }

    public final void d(GoogleApiActivity googleApiActivity, int i9, GoogleApiActivity googleApiActivity2) {
        AlertDialog alertDialogE = e(googleApiActivity, i9, new i4.f(super.a(googleApiActivity, i9, "d"), googleApiActivity, 0), googleApiActivity2);
        if (alertDialogE == null) {
            return;
        }
        f(googleApiActivity, alertDialogE, "GooglePlayServicesErrorDialog", googleApiActivity2);
    }

    public final void g(Context context, int i9, PendingIntent pendingIntent) {
        int i10;
        Log.w("GoogleApiAvailability", androidx.view.e.h(i9, "GMS core API Availability. ConnectionResult=", ", tag=null"), new IllegalArgumentException());
        if (i9 == 18) {
            new f(this, context).sendEmptyMessageDelayed(1, 120000L);
            return;
        }
        if (pendingIntent == null) {
            if (i9 == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
                return;
            }
            return;
        }
        String strE = i9 == 6 ? i4.e.e(context, "common_google_play_services_resolution_required_title") : i4.e.c(i9, context);
        if (strE == null) {
            strE = context.getResources().getString(R$string.common_google_play_services_notification_ticker);
        }
        String strD = (i9 == 6 || i9 == 19) ? i4.e.d(context, "common_google_play_services_resolution_required_text", i4.e.a(context)) : i4.e.b(i9, context);
        Resources resources = context.getResources();
        Object systemService = context.getSystemService("notification");
        i4.l.d(systemService);
        NotificationManager notificationManager = (NotificationManager) systemService;
        q.i iVar = new q.i(context);
        iVar.f12587k = true;
        iVar.f12591o.flags |= 16;
        iVar.f12581e = q.i.b(strE);
        a8.d dVar = new a8.d(16);
        dVar.c = q.i.b(strD);
        iVar.c(dVar);
        if (r4.a.a(context)) {
            iVar.f12591o.icon = context.getApplicationInfo().icon;
            iVar.f12584h = 2;
            if (r4.a.b(context)) {
                iVar.f12580b.add(new q.h(R$drawable.common_full_open_on_phone, pendingIntent, resources.getString(R$string.common_open_on_phone)));
            } else {
                iVar.f12583g = pendingIntent;
            }
        } else {
            iVar.f12591o.icon = R.drawable.stat_sys_warning;
            iVar.f12591o.tickerText = q.i.b(resources.getString(R$string.common_google_play_services_notification_ticker));
            iVar.f12591o.when = System.currentTimeMillis();
            iVar.f12583g = pendingIntent;
            iVar.f12582f = q.i.b(strD);
        }
        synchronized (c) {
        }
        NotificationChannel notificationChannel = notificationManager.getNotificationChannel("com.google.android.gms.availability");
        String string = context.getResources().getString(R$string.common_google_play_services_notification_channel_name);
        if (notificationChannel == null) {
            notificationManager.createNotificationChannel(new NotificationChannel("com.google.android.gms.availability", string, 4));
        } else if (!string.contentEquals(notificationChannel.getName())) {
            notificationChannel.setName(string);
            notificationManager.createNotificationChannel(notificationChannel);
        }
        iVar.f12589m = "com.google.android.gms.availability";
        Notification notificationA = iVar.a();
        if (i9 == 1 || i9 == 2 || i9 == 3) {
            c.f8800a.set(false);
            i10 = 10436;
        } else {
            i10 = 39789;
        }
        notificationManager.notify(i10, notificationA);
    }

    public final void h(Activity activity, g4.f fVar, int i9, DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog alertDialogE = e(activity, i9, new i4.f(super.a(activity, i9, "d"), fVar, 1), onCancelListener);
        if (alertDialogE == null) {
            return;
        }
        f(activity, alertDialogE, "GooglePlayServicesErrorDialog", onCancelListener);
    }
}
