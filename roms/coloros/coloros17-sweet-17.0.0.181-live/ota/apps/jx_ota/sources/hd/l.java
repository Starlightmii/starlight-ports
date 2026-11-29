package hd;

import android.content.Context;
import android.content.Intent;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.util.ArrayMap;
import android.view.View;
import com.oplus.ota.R;
import com.oplus.otaui.activity.UpgradeInviteActivity;

/* JADX INFO: loaded from: classes2.dex */
public final class l extends ClickableSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f9675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f9676b;
    public final /* synthetic */ q c;

    public l(q qVar, Context context, String str) {
        this.c = qVar;
        this.f9675a = context;
        this.f9676b = str;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        androidx.appcompat.app.j jVar;
        androidx.appcompat.app.j jVar2;
        if (n8.g.C1(this.f9675a)) {
            Context context = this.f9675a;
            int i9 = UpgradeInviteActivity.T;
            Intent intent = new Intent(context, (Class<?>) UpgradeInviteActivity.class);
            intent.addFlags(268435456);
            context.startActivity(intent);
            ed.a.I(this.f9675a, "100", "install_dialog");
            String str = (String) ic.f.f9938f.l("3,3,3,3,3", "upgrade_show_install_dialog_time_interval");
            int iE = ic.f.f9938f.e(0, "show_install_dialog_count_dcs");
            ArrayMap arrayMap = new ArrayMap();
            arrayMap.put("notification_type", String.valueOf(1));
            arrayMap.put("frequency", str);
            arrayMap.put("dialog_cur_index", String.valueOf(iE));
            arrayMap.put("click_type", String.valueOf(6));
            ed.a.o(this.f9675a, arrayMap);
        } else {
            q qVar = this.c;
            Context context2 = this.f9675a;
            qVar.getClass();
            Intent intentK = n8.g.K(context2, new Intent("com.oplus.ota.MAIN"));
            if (intentK == null) {
                n8.l.c("OTA_NoticeAlertDialog", "entry ui is not exist!!");
            } else {
                Intent intent2 = new Intent(intentK);
                ic.f.f9938f.u("13", "click_query_info_button");
                intent2.setFlags(268435456);
                context2.startActivity(intent2);
            }
            q qVar2 = this.c;
            Context context3 = this.f9675a;
            qVar2.getClass();
            q.L(2, context3);
        }
        if (this.f9676b.equals("download") && (jVar2 = (androidx.appcompat.app.j) this.c.c) != null) {
            jVar2.dismiss();
        }
        if (this.f9676b.equals("install") && (jVar = (androidx.appcompat.app.j) this.c.f9685b) != null) {
            jVar.dismiss();
        }
        this.c.getClass();
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(this.f9675a.getResources().getColor(R.color.color_text_hyperlink));
        textPaint.clearShadowLayer();
    }
}
