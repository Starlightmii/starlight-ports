package a2;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Log;
import android.widget.ImageView;
import com.coui.appcompat.edittext.COUICodeInputView;
import com.coui.appcompat.edittext.COUIEditText;
import com.coui.appcompat.edittext.COUIInputView;
import com.coui.appcompat.searchview.COUISearchViewAnimate;
import com.coui.appcompat.searchview.SearchBarBackgroundView;
import com.google.android.material.textfield.TextInputLayout;
import com.oplus.otaui.enterprise.ui.VerificationCodeInput;
import com.oplus.otaui.questionnaire.QuestionnaireEntryActivity;
import com.support.appcompat.R$attr;
import com.support.toolbar.R$string;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class h implements TextWatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f71a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f72b;

    public /* synthetic */ h(Object obj, int i9) {
        this.f71a = i9;
        this.f72b = obj;
    }

    private final void a(Editable editable) {
    }

    private final void b(int i9, int i10, int i11, CharSequence charSequence) {
    }

    private final void c(int i9, int i10, int i11, CharSequence charSequence) {
    }

    private final void d(int i9, int i10, int i11, CharSequence charSequence) {
    }

    private final void e(int i9, int i10, int i11, CharSequence charSequence) {
    }

    private final void f(int i9, int i10, int i11, CharSequence charSequence) {
    }

    private final void g(int i9, int i10, int i11, CharSequence charSequence) {
    }

    private final void h(int i9, int i10, int i11, CharSequence charSequence) {
    }

    private final void i(int i9, int i10, int i11, CharSequence charSequence) {
    }

    private final void j(int i9, int i10, int i11, CharSequence charSequence) {
    }

    private final void k(int i9, int i10, int i11, CharSequence charSequence) {
    }

    private final void l(int i9, int i10, int i11, CharSequence charSequence) {
    }

    private final void m(int i9, int i10, int i11, CharSequence charSequence) {
    }

    private final void n(int i9, int i10, int i11, CharSequence charSequence) {
    }

    private final void o(int i9, int i10, int i11, CharSequence charSequence) {
    }

    private final void p(int i9, int i10, int i11, CharSequence charSequence) {
    }

    private final void q(int i9, int i10, int i11, CharSequence charSequence) {
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        Object obj = this.f72b;
        switch (this.f71a) {
            case 0:
                if (editable != null && editable.length() > 0) {
                    COUICodeInputView cOUICodeInputView = (COUICodeInputView) obj;
                    cOUICodeInputView.d.setText("");
                    if (cOUICodeInputView.c.size() < cOUICodeInputView.f3526a) {
                        String strTrim = editable.toString().trim();
                        if (strTrim.length() > 1) {
                            int length = strTrim.length();
                            int i9 = cOUICodeInputView.f3526a;
                            if (length > i9) {
                                strTrim = strTrim.substring(0, i9);
                            }
                            cOUICodeInputView.c = new ArrayList(Arrays.asList(strTrim.split("")));
                        } else {
                            cOUICodeInputView.c.add(strTrim);
                        }
                    }
                    COUICodeInputView.a(cOUICodeInputView);
                    break;
                }
                break;
            case 1:
                COUIEditText cOUIEditText = (COUIEditText) obj;
                boolean zHasFocus = cOUIEditText.hasFocus();
                int i10 = COUIEditText.f3547x0;
                cOUIEditText.g(zHasFocus);
                break;
            case 2:
                w wVar = (w) obj;
                wVar.c(false, false, false);
                COUIEditText cOUIEditText2 = wVar.f115a;
                Editable text = cOUIEditText2.getText();
                wVar.f131s = cOUIEditText2.getPaint().measureText(text, 0, text.length());
                break;
            case 3:
                COUIInputView cOUIInputView = (COUIInputView) obj;
                if (cOUIInputView.c && cOUIInputView.d > 0) {
                    g0 g0Var = cOUIInputView.f3584g;
                    if (g0Var != null) {
                        ((androidx.window.area.c) g0Var).c(editable);
                    } else {
                        int length2 = editable.length();
                        if (length2 < cOUIInputView.d) {
                            cOUIInputView.f3581b.setText(length2 + "/" + cOUIInputView.d);
                            cOUIInputView.f3581b.setTextColor(a8.e.v(R$attr.couiColorHintNeutral, cOUIInputView.getContext()));
                        } else {
                            cOUIInputView.f3581b.setText(cOUIInputView.d + "/" + cOUIInputView.d);
                            cOUIInputView.f3581b.setTextColor(a8.e.v(R$attr.couiColorError, cOUIInputView.getContext()));
                            int i11 = cOUIInputView.d;
                            if (length2 > i11) {
                                cOUIInputView.f3583f.setText(editable.subSequence(0, i11));
                            }
                        }
                    }
                }
                COUIInputView.e(cOUIInputView, cOUIInputView.hasFocus());
                cOUIInputView.s(true);
                break;
            case 4:
                com.google.android.material.textfield.e eVar = (com.google.android.material.textfield.e) obj;
                if (eVar.f5845a.getSuffixText() == null) {
                    eVar.e(com.google.android.material.textfield.e.d(eVar));
                    break;
                }
                break;
            case 5:
                TextInputLayout textInputLayout = (TextInputLayout) obj;
                textInputLayout.t(!textInputLayout.N0, false);
                if (textInputLayout.f5796r) {
                    textInputLayout.m(editable.length());
                }
                if (textInputLayout.f5804y) {
                    textInputLayout.u(editable.length());
                }
                break;
            case 6:
                String string = editable.toString();
                Log.d("VerificationCodeInput", "afterTextChanged:" + string);
                ((VerificationCodeInput) obj).setVerifyCode(string.toUpperCase());
                break;
            case 7:
                COUISearchViewAnimate cOUISearchViewAnimate = (COUISearchViewAnimate) obj;
                if (!"".contentEquals(editable)) {
                    cOUISearchViewAnimate.f4659y.setVisibility(8);
                    cOUISearchViewAnimate.f4660z.setVisibility(8);
                } else {
                    cOUISearchViewAnimate.f4659y.setVisibility(0);
                    cOUISearchViewAnimate.f4660z.setVisibility(0);
                }
                break;
            case 8:
                SearchBarBackgroundView searchBarBackgroundView = (SearchBarBackgroundView) obj;
                if (!TextUtils.isEmpty(editable)) {
                    searchBarBackgroundView.l(searchBarBackgroundView.f4691z, false);
                    searchBarBackgroundView.l(searchBarBackgroundView.A, false);
                    searchBarBackgroundView.l(searchBarBackgroundView.B, true);
                    ImageView imageView = searchBarBackgroundView.f4691z;
                    if (imageView != null) {
                        imageView.setTranslationX(0.0f);
                    }
                    ImageView imageView2 = searchBarBackgroundView.A;
                    if (imageView2 != null) {
                        imageView2.setTranslationX(0.0f);
                    }
                } else {
                    searchBarBackgroundView.l(searchBarBackgroundView.f4691z, true);
                    searchBarBackgroundView.l(searchBarBackgroundView.A, true);
                    searchBarBackgroundView.l(searchBarBackgroundView.B, false);
                }
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i9, int i10, int i11) {
        Object obj = this.f72b;
        switch (this.f71a) {
            case 2:
                w wVar = (w) obj;
                if (wVar.f132t <= 0.0f) {
                    wVar.f132t = wVar.f115a.getHeight();
                }
                break;
            case 8:
                SearchBarBackgroundView searchBarBackgroundView = (SearchBarBackgroundView) obj;
                if (searchBarBackgroundView.B == null) {
                    Resources resources = searchBarBackgroundView.getResources();
                    int i12 = searchBarBackgroundView.J;
                    Resources.Theme theme = searchBarBackgroundView.getContext().getTheme();
                    ThreadLocal threadLocal = t.m.f13107a;
                    Drawable drawableA = t.h.a(resources, i12, theme);
                    if (drawableA != null) {
                        ImageView imageViewB = searchBarBackgroundView.b(drawableA, true, true, searchBarBackgroundView.F / 2);
                        searchBarBackgroundView.B = imageViewB;
                        imageViewB.setContentDescription(searchBarBackgroundView.getResources().getString(R$string.coui_search_clear_button_description));
                        ImageView imageView = searchBarBackgroundView.B;
                        int i13 = searchBarBackgroundView.F;
                        if (imageView != null) {
                            imageView.setImageDrawable(drawableA);
                            imageView.setClickable(true);
                            int intrinsicWidth = (i13 - drawableA.getIntrinsicWidth()) / 2;
                            imageView.setPadding(intrinsicWidth, 0, intrinsicWidth, 0);
                        }
                        searchBarBackgroundView.l(searchBarBackgroundView.B, false);
                        searchBarBackgroundView.B.setOnClickListener(new c2.b(searchBarBackgroundView, 5));
                    }
                    break;
                }
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i9, int i10, int i11) {
        Object obj = this.f72b;
        switch (this.f71a) {
            case 0:
            case 1:
            case 2:
                break;
            case 3:
                COUIInputView cOUIInputView = (COUIInputView) obj;
                if (cOUIInputView.o() && cOUIInputView.A) {
                    cOUIInputView.f(charSequence);
                    break;
                }
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                break;
            default:
                String string = charSequence.toString();
                Pattern pattern = QuestionnaireEntryActivity.f8293f0;
                QuestionnaireEntryActivity questionnaireEntryActivity = (QuestionnaireEntryActivity) obj;
                questionnaireEntryActivity.getClass();
                questionnaireEntryActivity.Z.setVisibility(string.isEmpty() || QuestionnaireEntryActivity.f8293f0.matcher(string).matches() ? 4 : 0);
                questionnaireEntryActivity.u0();
                break;
        }
    }
}
