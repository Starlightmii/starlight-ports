package r8;

import android.content.Context;
import android.os.CountDownTimer;
import com.coui.appcompat.dialog.widget.COUIDialogTitle;
import com.oplus.cota.R;

/* JADX INFO: loaded from: classes.dex */
public final class l extends CountDownTimer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.appcompat.app.m f8571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f8572b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f8573c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(androidx.appcompat.app.m mVar, Context context, String str) {
        super(com.heytap.mcssdk.constant.a.f5014q, 1000L);
        this.f8571a = mVar;
        this.f8572b = context;
        this.f8573c = str;
    }

    @Override // android.os.CountDownTimer
    public final void onFinish() {
        a.W0(this.f8572b);
    }

    @Override // android.os.CountDownTimer
    public final void onTick(long j) {
        COUIDialogTitle cOUIDialogTitle = (COUIDialogTitle) this.f8571a.findViewById(R.id.alertTitle);
        int iRound = (int) Math.round(j / 1000.0d);
        if (iRound == 0) {
            onFinish();
        } else if (cOUIDialogTitle != null) {
            cOUIDialogTitle.setText(this.f8572b.getResources().getQuantityString(R.plurals.oplus_operator_change_message, iRound, this.f8573c, Integer.valueOf(iRound)));
        }
    }
}
