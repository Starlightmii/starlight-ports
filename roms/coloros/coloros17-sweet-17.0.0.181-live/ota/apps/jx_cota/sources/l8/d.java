package l8;

import android.content.Intent;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.TextView;
import com.support.appcompat.R$attr;
import java.util.ArrayList;
import ka.i;
import r8.g0;
import x1.j;

/* JADX INFO: loaded from: classes.dex */
public final class d extends ClickableSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f7059a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ContextThemeWrapper f7060b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ArrayList f7061c;
    public final /* synthetic */ int d;

    public d(ContextThemeWrapper contextThemeWrapper, ArrayList arrayList, int i7) {
        this.f7061c = arrayList;
        this.d = i7;
        this.f7060b = contextThemeWrapper;
    }

    public final void a(View view) {
        i.e(view, "widget");
        if (view instanceof TextView) {
            ((TextView) view).setHighlightColor(0);
        }
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        i.e(view, "widget");
        a(view);
        e eVar = (e) this.f7061c.get(this.d);
        if (eVar != null) {
            g0.a("QuerySerialNumber", "clicked Privacy Notice, so start activity: com.coloros.bootreg.security.activity.StatementPage");
            Intent intent = new Intent();
            intent.setClassName("com.coloros.bootreg", "com.coloros.bootreg.security.activity.StatementPage");
            intent.addFlags(268435456);
            intent.setAction("com.coloros.bootreg.activity.statementpage");
            eVar.f7062a.startActivity(intent);
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        i.e(textPaint, "ds");
        int iD = j.d(this.f7060b, R$attr.couiColorLink);
        if (this.f7059a) {
            iD = a0.d.f(iD, 77);
        }
        textPaint.setColor(iD);
    }
}
