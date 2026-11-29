package com.google.android.material.textfield;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.widget.ImageView;
import com.coui.appcompat.button.COUILoadingButton;
import com.coui.appcompat.edittext.COUICodeInputView;
import com.coui.appcompat.edittext.COUIEditText;
import com.coui.appcompat.edittext.COUIInputView;
import com.coui.appcompat.searchview.COUISearchViewAnimate;
import com.coui.appcompat.searchview.SearchBarBackgroundView;
import com.support.appcompat.R$attr;
import com.support.toolbar.R$string;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class a implements TextWatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4819a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4820b;

    public /* synthetic */ a(int i7, Object obj) {
        this.f4819a = i7;
        this.f4820b = obj;
    }

    private final void a(Editable editable) {
    }

    private final void b(int i7, int i10, int i11, CharSequence charSequence) {
    }

    private final void c(int i7, int i10, int i11, CharSequence charSequence) {
    }

    private final void d(int i7, int i10, int i11, CharSequence charSequence) {
    }

    private final void e(int i7, int i10, int i11, CharSequence charSequence) {
    }

    private final void f(int i7, int i10, int i11, CharSequence charSequence) {
    }

    private final void g(int i7, int i10, int i11, CharSequence charSequence) {
    }

    private final void h(int i7, int i10, int i11, CharSequence charSequence) {
    }

    private final void i(int i7, int i10, int i11, CharSequence charSequence) {
    }

    private final void j(int i7, int i10, int i11, CharSequence charSequence) {
    }

    private final void k(int i7, int i10, int i11, CharSequence charSequence) {
    }

    private final void l(int i7, int i10, int i11, CharSequence charSequence) {
    }

    private final void m(int i7, int i10, int i11, CharSequence charSequence) {
    }

    private final void n(int i7, int i10, int i11, CharSequence charSequence) {
    }

    private final void o(int i7, int i10, int i11, CharSequence charSequence) {
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        Object obj = this.f4820b;
        switch (this.f4819a) {
            case 0:
                g gVar = (g) obj;
                if (gVar.f4857a.getSuffixText() == null) {
                    gVar.e(g.d(gVar));
                    break;
                }
                break;
            case 1:
                TextInputLayout textInputLayout = (TextInputLayout) obj;
                textInputLayout.t(!textInputLayout.H0, false);
                if (textInputLayout.f4785l) {
                    textInputLayout.m(editable.length());
                }
                if (textInputLayout.f4799s) {
                    textInputLayout.u(editable.length());
                }
                break;
            case 2:
                COUISearchViewAnimate cOUISearchViewAnimate = (COUISearchViewAnimate) obj;
                if (!"".contentEquals(editable)) {
                    cOUISearchViewAnimate.f3857s.setVisibility(8);
                    cOUISearchViewAnimate.f3858t.setVisibility(8);
                } else {
                    cOUISearchViewAnimate.f3857s.setVisibility(0);
                    cOUISearchViewAnimate.f3858t.setVisibility(0);
                }
                break;
            case 3:
                SearchBarBackgroundView searchBarBackgroundView = (SearchBarBackgroundView) obj;
                if (!TextUtils.isEmpty(editable)) {
                    SearchBarBackgroundView.i(searchBarBackgroundView.f3884u, false);
                    SearchBarBackgroundView.i(searchBarBackgroundView.f3885v, false);
                    SearchBarBackgroundView.i(searchBarBackgroundView.f3886w, true);
                    ImageView imageView = searchBarBackgroundView.f3884u;
                    if (imageView != null) {
                        imageView.setTranslationX(0.0f);
                    }
                    ImageView imageView2 = searchBarBackgroundView.f3885v;
                    if (imageView2 != null) {
                        imageView2.setTranslationX(0.0f);
                    }
                } else {
                    SearchBarBackgroundView.i(searchBarBackgroundView.f3884u, true);
                    SearchBarBackgroundView.i(searchBarBackgroundView.f3885v, true);
                    SearchBarBackgroundView.i(searchBarBackgroundView.f3886w, false);
                }
                break;
            case 4:
                break;
            case 5:
                if (editable != null && editable.length() > 0) {
                    COUICodeInputView cOUICodeInputView = (COUICodeInputView) obj;
                    cOUICodeInputView.d.setText("");
                    if (cOUICodeInputView.f3221c.size() < cOUICodeInputView.f3219a) {
                        String strTrim = editable.toString().trim();
                        if (strTrim.length() > 1) {
                            int length = strTrim.length();
                            int i7 = cOUICodeInputView.f3219a;
                            if (length > i7) {
                                strTrim = strTrim.substring(0, i7);
                            }
                            cOUICodeInputView.f3221c = new ArrayList(Arrays.asList(strTrim.split("")));
                        } else {
                            cOUICodeInputView.f3221c.add(strTrim);
                        }
                    }
                    COUICodeInputView.a(cOUICodeInputView);
                    break;
                }
                break;
            case 6:
                COUIEditText cOUIEditText = (COUIEditText) obj;
                boolean zHasFocus = cOUIEditText.hasFocus();
                int i10 = COUIEditText.f3240r0;
                cOUIEditText.g(zHasFocus);
                break;
            case 7:
                s4.s sVar = (s4.s) obj;
                sVar.c(false, false, false);
                COUIEditText cOUIEditText2 = sVar.f8944a;
                Editable text = cOUIEditText2.getText();
                sVar.f8960s = cOUIEditText2.getPaint().measureText(text, 0, text.length());
                break;
            default:
                COUIInputView cOUIInputView = (COUIInputView) obj;
                if (cOUIInputView.f3281c && cOUIInputView.d > 0) {
                    s4.x xVar = cOUIInputView.f3284g;
                    if (xVar != null) {
                        ((a9.a) xVar).e(editable);
                    } else {
                        int length2 = editable.length();
                        if (length2 < cOUIInputView.d) {
                            cOUIInputView.f3280b.setText(length2 + "/" + cOUIInputView.d);
                            cOUIInputView.f3280b.setTextColor(x1.j.d(cOUIInputView.getContext(), R$attr.couiColorHintNeutral));
                        } else {
                            cOUIInputView.f3280b.setText(cOUIInputView.d + "/" + cOUIInputView.d);
                            cOUIInputView.f3280b.setTextColor(x1.j.d(cOUIInputView.getContext(), R$attr.couiColorError));
                            int i11 = cOUIInputView.d;
                            if (length2 > i11) {
                                cOUIInputView.f3283f.setText(editable.subSequence(0, i11));
                            }
                        }
                    }
                }
                COUIInputView.f(cOUIInputView, cOUIInputView.hasFocus());
                cOUIInputView.t(true);
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i7, int i10, int i11) {
        int i12 = 0;
        Object obj = this.f4820b;
        switch (this.f4819a) {
            case 3:
                SearchBarBackgroundView searchBarBackgroundView = (SearchBarBackgroundView) obj;
                if (searchBarBackgroundView.f3886w == null) {
                    Resources resources = searchBarBackgroundView.getResources();
                    int i13 = searchBarBackgroundView.E;
                    Resources.Theme theme = searchBarBackgroundView.getContext().getTheme();
                    ThreadLocal threadLocal = z.n.f10869a;
                    Drawable drawableA = z.h.a(resources, i13, theme);
                    if (drawableA != null) {
                        ImageView imageViewB = searchBarBackgroundView.b(drawableA, true, true, searchBarBackgroundView.A / 2);
                        searchBarBackgroundView.f3886w = imageViewB;
                        imageViewB.setContentDescription(searchBarBackgroundView.getResources().getString(R$string.coui_search_clear_button_description));
                        ImageView imageView = searchBarBackgroundView.f3886w;
                        int i14 = searchBarBackgroundView.A;
                        if (imageView != null) {
                            imageView.setImageDrawable(drawableA);
                            imageView.setClickable(true);
                            int intrinsicWidth = (i14 - drawableA.getIntrinsicWidth()) / 2;
                            imageView.setPadding(intrinsicWidth, 0, intrinsicWidth, 0);
                        }
                        SearchBarBackgroundView.i(searchBarBackgroundView.f3886w, false);
                        searchBarBackgroundView.f3886w.setOnClickListener(new f5.n(i12, searchBarBackgroundView));
                    }
                    break;
                }
                break;
            case 7:
                s4.s sVar = (s4.s) obj;
                if (sVar.f8961t <= 0.0f) {
                    sVar.f8961t = sVar.f8944a.getHeight();
                }
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i7, int i10, int i11) {
        switch (this.f4819a) {
            case 0:
            case 1:
            case 2:
            case 3:
                break;
            case 4:
                COUILoadingButton cOUILoadingButton = (COUILoadingButton) this.f4820b;
                if (cOUILoadingButton.U == 1 && !charSequence.toString().equals("")) {
                    cOUILoadingButton.V = charSequence.toString();
                    cOUILoadingButton.setText("");
                    break;
                }
                break;
            case 5:
            case 6:
            case 7:
                break;
            default:
                COUIInputView cOUIInputView = (COUIInputView) this.f4820b;
                if (cOUIInputView.p() && cOUIInputView.f3297u) {
                    cOUIInputView.h(charSequence);
                    break;
                }
                break;
        }
    }
}
