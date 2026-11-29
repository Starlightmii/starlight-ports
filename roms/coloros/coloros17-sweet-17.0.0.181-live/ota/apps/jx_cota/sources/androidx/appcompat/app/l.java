package androidx.appcompat.app;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.SimpleCursorAdapter;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public class l {
    private final h P;
    private final int mTheme;

    public l(Context context) {
        this(context, m.resolveDialogTheme(context, 0));
    }

    public m create() {
        k kVar;
        ListAdapter simpleCursorAdapter;
        m mVar = new m(this.P.f309a, this.mTheme);
        h hVar = this.P;
        View view = hVar.f313f;
        k kVar2 = mVar.f400a;
        if (view != null) {
            kVar2.G = view;
        } else {
            CharSequence charSequence = hVar.f312e;
            if (charSequence != null) {
                kVar2.f353e = charSequence;
                TextView textView = kVar2.E;
                if (textView != null) {
                    textView.setText(charSequence);
                }
            }
            Drawable drawable = hVar.d;
            if (drawable != null) {
                kVar2.C = drawable;
                kVar2.B = 0;
                ImageView imageView = kVar2.D;
                if (imageView != null) {
                    imageView.setVisibility(0);
                    kVar2.D.setImageDrawable(drawable);
                }
            }
            int i7 = hVar.f311c;
            if (i7 != 0) {
                kVar2.C = null;
                kVar2.B = i7;
                ImageView imageView2 = kVar2.D;
                if (imageView2 != null) {
                    if (i7 != 0) {
                        imageView2.setVisibility(0);
                        kVar2.D.setImageResource(kVar2.B);
                    } else {
                        imageView2.setVisibility(8);
                    }
                }
            }
        }
        CharSequence charSequence2 = hVar.f314g;
        if (charSequence2 != null) {
            kVar2.f354f = charSequence2;
            TextView textView2 = kVar2.F;
            if (textView2 != null) {
                textView2.setText(charSequence2);
            }
        }
        CharSequence charSequence3 = hVar.f315h;
        if (charSequence3 != null || hVar.f316i != null) {
            kVar2.c(-1, charSequence3, hVar.j, hVar.f316i);
        }
        CharSequence charSequence4 = hVar.f317k;
        if (charSequence4 != null || hVar.f318l != null) {
            kVar2.c(-2, charSequence4, hVar.f319m, hVar.f318l);
        }
        CharSequence charSequence5 = hVar.f320n;
        if (charSequence5 != null || hVar.f321o != null) {
            kVar2.c(-3, charSequence5, hVar.f322p, hVar.f321o);
        }
        if (hVar.f327u == null && hVar.I == null && hVar.f328v == null) {
            kVar = kVar2;
        } else {
            AlertController$RecycleListView alertController$RecycleListView = (AlertController$RecycleListView) hVar.f310b.inflate(kVar2.K, (ViewGroup) null);
            boolean z10 = hVar.E;
            ContextThemeWrapper contextThemeWrapper = hVar.f309a;
            if (!z10) {
                kVar = kVar2;
                int i10 = hVar.F ? kVar.M : kVar.N;
                if (hVar.I != null) {
                    simpleCursorAdapter = new SimpleCursorAdapter(contextThemeWrapper, i10, hVar.I, new String[]{hVar.J}, new int[]{R.id.text1});
                } else {
                    ListAdapter jVar = hVar.f328v;
                    if (jVar == null) {
                        jVar = new j(contextThemeWrapper, i10, R.id.text1, hVar.f327u);
                    }
                    simpleCursorAdapter = jVar;
                }
            } else if (hVar.I == null) {
                simpleCursorAdapter = new d(hVar, contextThemeWrapper, kVar2.L, hVar.f327u, alertController$RecycleListView);
                alertController$RecycleListView = alertController$RecycleListView;
                kVar = kVar2;
            } else {
                kVar = kVar2;
                simpleCursorAdapter = new e(hVar, contextThemeWrapper, hVar.I, alertController$RecycleListView, kVar);
            }
            kVar.H = simpleCursorAdapter;
            kVar.I = hVar.G;
            if (hVar.f329w != null) {
                alertController$RecycleListView.setOnItemClickListener(new f(hVar, kVar));
            } else if (hVar.H != null) {
                alertController$RecycleListView.setOnItemClickListener(new g(hVar, alertController$RecycleListView, kVar));
            }
            AdapterView.OnItemSelectedListener onItemSelectedListener = hVar.L;
            if (onItemSelectedListener != null) {
                alertController$RecycleListView.setOnItemSelectedListener(onItemSelectedListener);
            }
            if (hVar.F) {
                alertController$RecycleListView.setChoiceMode(1);
            } else if (hVar.E) {
                alertController$RecycleListView.setChoiceMode(2);
            }
            kVar.f355g = alertController$RecycleListView;
        }
        View view2 = hVar.f331y;
        if (view2 == null) {
            int i11 = hVar.f330x;
            if (i11 != 0) {
                kVar.f356h = null;
                kVar.f357i = i11;
                kVar.f361n = false;
            }
        } else if (hVar.D) {
            int i12 = hVar.f332z;
            int i13 = hVar.A;
            int i14 = hVar.B;
            int i15 = hVar.C;
            kVar.f356h = view2;
            kVar.f357i = 0;
            kVar.f361n = true;
            kVar.j = i12;
            kVar.f358k = i13;
            kVar.f359l = i14;
            kVar.f360m = i15;
        } else {
            kVar.f356h = view2;
            kVar.f357i = 0;
            kVar.f361n = false;
        }
        mVar.setCancelable(this.P.f323q);
        if (this.P.f323q) {
            mVar.setCanceledOnTouchOutside(true);
        }
        mVar.setOnCancelListener(this.P.f324r);
        mVar.setOnDismissListener(this.P.f325s);
        DialogInterface.OnKeyListener onKeyListener = this.P.f326t;
        if (onKeyListener != null) {
            mVar.setOnKeyListener(onKeyListener);
        }
        return mVar;
    }

    public Context getContext() {
        return this.P.f309a;
    }

    public l setAdapter(ListAdapter listAdapter, DialogInterface.OnClickListener onClickListener) {
        h hVar = this.P;
        hVar.f328v = listAdapter;
        hVar.f329w = onClickListener;
        return this;
    }

    public l setCancelable(boolean z10) {
        this.P.f323q = z10;
        return this;
    }

    public l setCursor(Cursor cursor, DialogInterface.OnClickListener onClickListener, String str) {
        h hVar = this.P;
        hVar.I = cursor;
        hVar.J = str;
        hVar.f329w = onClickListener;
        return this;
    }

    public l setCustomTitle(View view) {
        this.P.f313f = view;
        return this;
    }

    public l setIcon(int i7) {
        this.P.f311c = i7;
        return this;
    }

    public l setIconAttribute(int i7) {
        TypedValue typedValue = new TypedValue();
        this.P.f309a.getTheme().resolveAttribute(i7, typedValue, true);
        this.P.f311c = typedValue.resourceId;
        return this;
    }

    @Deprecated
    public l setInverseBackgroundForced(boolean z10) {
        this.P.getClass();
        return this;
    }

    public l setItems(int i7, DialogInterface.OnClickListener onClickListener) {
        h hVar = this.P;
        hVar.f327u = hVar.f309a.getResources().getTextArray(i7);
        this.P.f329w = onClickListener;
        return this;
    }

    public l setMessage(int i7) {
        h hVar = this.P;
        hVar.f314g = hVar.f309a.getText(i7);
        return this;
    }

    public l setMultiChoiceItems(Cursor cursor, String str, String str2, DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
        h hVar = this.P;
        hVar.I = cursor;
        hVar.H = onMultiChoiceClickListener;
        hVar.K = str;
        hVar.J = str2;
        hVar.E = true;
        return this;
    }

    public l setNegativeButton(int i7, DialogInterface.OnClickListener onClickListener) {
        h hVar = this.P;
        hVar.f317k = hVar.f309a.getText(i7);
        this.P.f319m = onClickListener;
        return this;
    }

    public l setNegativeButtonIcon(Drawable drawable) {
        this.P.f318l = drawable;
        return this;
    }

    public l setNeutralButton(int i7, DialogInterface.OnClickListener onClickListener) {
        h hVar = this.P;
        hVar.f320n = hVar.f309a.getText(i7);
        this.P.f322p = onClickListener;
        return this;
    }

    public l setNeutralButtonIcon(Drawable drawable) {
        this.P.f321o = drawable;
        return this;
    }

    public l setOnCancelListener(DialogInterface.OnCancelListener onCancelListener) {
        this.P.f324r = onCancelListener;
        return this;
    }

    public l setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        this.P.f325s = onDismissListener;
        return this;
    }

    public l setOnItemSelectedListener(AdapterView.OnItemSelectedListener onItemSelectedListener) {
        this.P.L = onItemSelectedListener;
        return this;
    }

    public l setOnKeyListener(DialogInterface.OnKeyListener onKeyListener) {
        this.P.f326t = onKeyListener;
        return this;
    }

    public l setPositiveButton(int i7, DialogInterface.OnClickListener onClickListener) {
        h hVar = this.P;
        hVar.f315h = hVar.f309a.getText(i7);
        this.P.j = onClickListener;
        return this;
    }

    public l setPositiveButtonIcon(Drawable drawable) {
        this.P.f316i = drawable;
        return this;
    }

    public l setRecycleOnMeasureEnabled(boolean z10) {
        this.P.getClass();
        return this;
    }

    public l setSingleChoiceItems(Cursor cursor, int i7, String str, DialogInterface.OnClickListener onClickListener) {
        h hVar = this.P;
        hVar.I = cursor;
        hVar.f329w = onClickListener;
        hVar.G = i7;
        hVar.J = str;
        hVar.F = true;
        return this;
    }

    public l setTitle(int i7) {
        h hVar = this.P;
        hVar.f312e = hVar.f309a.getText(i7);
        return this;
    }

    public l setView(int i7) {
        h hVar = this.P;
        hVar.f331y = null;
        hVar.f330x = i7;
        hVar.D = false;
        return this;
    }

    public m show() {
        m mVarCreate = create();
        mVarCreate.show();
        return mVarCreate;
    }

    public l(Context context, int i7) {
        this.P = new h(new ContextThemeWrapper(context, m.resolveDialogTheme(context, i7)));
        this.mTheme = i7;
    }

    public l setIcon(Drawable drawable) {
        this.P.d = drawable;
        return this;
    }

    public l setMessage(CharSequence charSequence) {
        this.P.f314g = charSequence;
        return this;
    }

    public l setTitle(CharSequence charSequence) {
        this.P.f312e = charSequence;
        return this;
    }

    public l setItems(CharSequence[] charSequenceArr, DialogInterface.OnClickListener onClickListener) {
        h hVar = this.P;
        hVar.f327u = charSequenceArr;
        hVar.f329w = onClickListener;
        return this;
    }

    public l setNegativeButton(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        h hVar = this.P;
        hVar.f317k = charSequence;
        hVar.f319m = onClickListener;
        return this;
    }

    public l setNeutralButton(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        h hVar = this.P;
        hVar.f320n = charSequence;
        hVar.f322p = onClickListener;
        return this;
    }

    public l setPositiveButton(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        h hVar = this.P;
        hVar.f315h = charSequence;
        hVar.j = onClickListener;
        return this;
    }

    public l setView(View view) {
        h hVar = this.P;
        hVar.f331y = view;
        hVar.f330x = 0;
        hVar.D = false;
        return this;
    }

    public l setSingleChoiceItems(ListAdapter listAdapter, int i7, DialogInterface.OnClickListener onClickListener) {
        h hVar = this.P;
        hVar.f328v = listAdapter;
        hVar.f329w = onClickListener;
        hVar.G = i7;
        hVar.F = true;
        return this;
    }

    @Deprecated
    public l setView(View view, int i7, int i10, int i11, int i12) {
        h hVar = this.P;
        hVar.f331y = view;
        hVar.f330x = 0;
        hVar.D = true;
        hVar.f332z = i7;
        hVar.A = i10;
        hVar.B = i11;
        hVar.C = i12;
        return this;
    }
}
