package od;

import android.content.Intent;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.oplus.ota.R;
import com.oplus.otaui.questionnaire.QuestionnaireEntryActivity;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends ClickableSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ QuestionnaireEntryActivity f12050a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ QuestionnaireEntryActivity f12051b;

    public a(QuestionnaireEntryActivity questionnaireEntryActivity, QuestionnaireEntryActivity questionnaireEntryActivity2) {
        this.f12051b = questionnaireEntryActivity;
        this.f12050a = questionnaireEntryActivity2;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        QuestionnaireEntryActivity questionnaireEntryActivity = this.f12051b;
        questionnaireEntryActivity.getClass();
        l.c("QuestionnaireEntryActivity", "jumpToPrivacyPolicy");
        Intent intent = new Intent("com.oplus.bootreg.activity.statementpage");
        intent.setPackage("com.coloros.bootreg");
        intent.putExtra("statement_intent_flag", 2);
        intent.setFlags(268435456);
        questionnaireEntryActivity.J.startActivity(intent);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(this.f12050a.getResources().getColor(R.color.color_text_hyperlink, null));
        textPaint.clearShadowLayer();
    }
}
