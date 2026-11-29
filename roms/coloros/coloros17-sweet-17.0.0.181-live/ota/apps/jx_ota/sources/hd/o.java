package hd;

import android.content.Context;
import android.content.DialogInterface;
import android.widget.Toast;
import com.oplus.ota.R;

/* JADX INFO: loaded from: classes2.dex */
public final class o implements DialogInterface.OnDismissListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f9680a;

    public o(Context context) {
        this.f9680a = context;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Toast.makeText(this.f9680a, R.string.device_will_update_at_night_msg, 0).show();
    }
}
