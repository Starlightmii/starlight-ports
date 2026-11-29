package androidx.appcompat.app;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import android.util.Xml;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.constraintlayout.widget.R$styleable;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.oplus.graphics.OplusPathAdapter;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class i implements a0.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f476a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f477b;

    public /* synthetic */ i(Object obj, int i9) {
        this.f477b = obj;
        this.f476a = i9;
    }

    public j a() {
        ListAdapter gVar;
        e eVar = (e) this.f477b;
        j jVar = new j(eVar.f399a, this.f476a);
        View view = eVar.f402f;
        h hVar = jVar.f480e;
        if (view != null) {
            hVar.f472y = view;
        } else {
            CharSequence charSequence = eVar.f401e;
            if (charSequence != null) {
                hVar.d = charSequence;
                TextView textView = hVar.f471w;
                if (textView != null) {
                    textView.setText(charSequence);
                }
            }
            Drawable drawable = eVar.d;
            if (drawable != null) {
                hVar.f469u = drawable;
                hVar.f468t = 0;
                ImageView imageView = hVar.f470v;
                if (imageView != null) {
                    imageView.setVisibility(0);
                    hVar.f470v.setImageDrawable(drawable);
                }
            }
            int i9 = eVar.c;
            if (i9 != 0) {
                hVar.f469u = null;
                hVar.f468t = i9;
                ImageView imageView2 = hVar.f470v;
                if (imageView2 != null) {
                    if (i9 != 0) {
                        imageView2.setVisibility(0);
                        hVar.f470v.setImageResource(hVar.f468t);
                    } else {
                        imageView2.setVisibility(8);
                    }
                }
            }
        }
        CharSequence charSequence2 = eVar.f403g;
        if (charSequence2 != null) {
            hVar.f453e = charSequence2;
            TextView textView2 = hVar.x;
            if (textView2 != null) {
                textView2.setText(charSequence2);
            }
        }
        CharSequence charSequence3 = eVar.f404h;
        if (charSequence3 != null) {
            hVar.c(-1, charSequence3, eVar.f405i);
        }
        CharSequence charSequence4 = eVar.f406j;
        if (charSequence4 != null) {
            hVar.c(-2, charSequence4, eVar.f407k);
        }
        CharSequence charSequence5 = eVar.f408l;
        if (charSequence5 != null) {
            hVar.c(-3, charSequence5, eVar.f409m);
        }
        if (eVar.f413q != null || eVar.f414r != null) {
            AlertController$RecycleListView alertController$RecycleListView = (AlertController$RecycleListView) eVar.f400b.inflate(hVar.C, (ViewGroup) null);
            boolean z10 = eVar.f419w;
            ContextThemeWrapper contextThemeWrapper = eVar.f399a;
            if (z10) {
                gVar = new b(eVar, contextThemeWrapper, hVar.D, eVar.f413q, alertController$RecycleListView);
            } else {
                int i10 = eVar.x ? hVar.E : hVar.F;
                gVar = eVar.f414r;
                if (gVar == null) {
                    gVar = new g(contextThemeWrapper, i10, R.id.text1, eVar.f413q);
                }
            }
            hVar.f473z = gVar;
            hVar.A = eVar.f420y;
            if (eVar.f415s != null) {
                alertController$RecycleListView.setOnItemClickListener(new c(eVar, hVar));
            } else if (eVar.f421z != null) {
                alertController$RecycleListView.setOnItemClickListener(new d(eVar, alertController$RecycleListView, hVar));
            }
            if (eVar.x) {
                alertController$RecycleListView.setChoiceMode(1);
            } else if (eVar.f419w) {
                alertController$RecycleListView.setChoiceMode(2);
            }
            hVar.f454f = alertController$RecycleListView;
        }
        View view2 = eVar.f417u;
        if (view2 != null) {
            hVar.f455g = view2;
            hVar.f456h = 0;
            hVar.f457i = false;
        } else {
            int i11 = eVar.f416t;
            if (i11 != 0) {
                hVar.f455g = null;
                hVar.f456h = i11;
                hVar.f457i = false;
            }
        }
        jVar.setCancelable(eVar.f410n);
        if (eVar.f410n) {
            jVar.setCanceledOnTouchOutside(true);
        }
        jVar.setOnCancelListener(null);
        jVar.setOnDismissListener(eVar.f411o);
        DialogInterface.OnKeyListener onKeyListener = eVar.f412p;
        if (onKeyListener != null) {
            jVar.setOnKeyListener(onKeyListener);
        }
        return jVar;
    }

    public lc.a b() {
        return (lc.a) this.f477b;
    }

    public boolean c() {
        return this.f476a < ((ArrayList) this.f477b).size();
    }

    public void d() {
        TypedValue typedValue = new TypedValue();
        e eVar = (e) this.f477b;
        eVar.f399a.getTheme().resolveAttribute(R.attr.alertDialogIcon, typedValue, true);
        eVar.c = typedValue.resourceId;
    }

    public void e(int i9, DialogInterface.OnClickListener onClickListener) {
        e eVar = (e) this.f477b;
        eVar.f406j = eVar.f399a.getText(i9);
        eVar.f407k = onClickListener;
    }

    public void f(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        e eVar = (e) this.f477b;
        eVar.f406j = charSequence;
        eVar.f407k = onClickListener;
    }

    public void g(int i9, DialogInterface.OnClickListener onClickListener) {
        e eVar = (e) this.f477b;
        eVar.f404h = eVar.f399a.getText(i9);
        eVar.f405i = onClickListener;
    }

    public void h(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        e eVar = (e) this.f477b;
        eVar.f404h = charSequence;
        eVar.f405i = onClickListener;
    }

    public void i(View view) {
        e eVar = (e) this.f477b;
        eVar.f417u = view;
        eVar.f416t = 0;
    }

    public int j(int i9) {
        int i10;
        float f3 = -1;
        SparseArray sparseArray = (SparseArray) this.f477b;
        int i11 = 0;
        if (-1 == i9) {
            androidx.constraintlayout.widget.r rVar = i9 == -1 ? (androidx.constraintlayout.widget.r) sparseArray.valueAt(0) : (androidx.constraintlayout.widget.r) sparseArray.get(-1);
            if (rVar == null) {
                return -1;
            }
            while (true) {
                ArrayList arrayList = rVar.f1324b;
                if (i11 >= arrayList.size()) {
                    i11 = -1;
                    break;
                }
                if (((androidx.constraintlayout.widget.s) arrayList.get(i11)).a(f3, f3)) {
                    break;
                }
                i11++;
            }
            if (-1 == i11) {
                return -1;
            }
            i10 = i11 == -1 ? rVar.c : ((androidx.constraintlayout.widget.s) rVar.f1324b.get(i11)).f1327e;
        } else {
            androidx.constraintlayout.widget.r rVar2 = (androidx.constraintlayout.widget.r) sparseArray.get(i9);
            if (rVar2 == null) {
                return -1;
            }
            while (true) {
                ArrayList arrayList2 = rVar2.f1324b;
                if (i11 >= arrayList2.size()) {
                    i11 = -1;
                    break;
                }
                if (((androidx.constraintlayout.widget.s) arrayList2.get(i11)).a(f3, f3)) {
                    break;
                }
                i11++;
            }
            i10 = i11 == -1 ? rVar2.c : ((androidx.constraintlayout.widget.s) rVar2.f1324b.get(i11)).f1327e;
        }
        return i10;
    }

    @Override // a0.r
    public boolean perform(View view, a0.j jVar) {
        ((BottomSheetBehavior) this.f477b).i(this.f476a);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x008f  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public i(Context context, XmlResourceParser xmlResourceParser) {
        byte b4;
        this.f476a = -1;
        this.f477b = new SparseArray();
        new SparseArray();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), R$styleable.StateSet);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i9 = 0; i9 < indexCount; i9++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i9);
            if (index == R$styleable.StateSet_defaultState) {
                this.f476a = typedArrayObtainStyledAttributes.getResourceId(index, this.f476a);
            }
        }
        try {
            int eventType = xmlResourceParser.getEventType();
            androidx.constraintlayout.widget.r rVar = null;
            while (eventType != 1) {
                if (eventType == 0) {
                    xmlResourceParser.getName();
                } else if (eventType == 2) {
                    String name = xmlResourceParser.getName();
                    switch (name.hashCode()) {
                        case 80204913:
                            if (name.equals("State")) {
                                b4 = 2;
                            } else {
                                b4 = -1;
                            }
                            break;
                        case 1301459538:
                            if (name.equals("LayoutDescription")) {
                                b4 = 0;
                            } else {
                                b4 = -1;
                            }
                            break;
                        case 1382829617:
                            if (name.equals("StateSet")) {
                                b4 = 1;
                            } else {
                                b4 = -1;
                            }
                            break;
                        case 1901439077:
                            if (name.equals("Variant")) {
                                b4 = 3;
                            } else {
                                b4 = -1;
                            }
                            break;
                        default:
                            b4 = -1;
                            break;
                    }
                    if (b4 != 0 && b4 != 1) {
                        if (b4 == 2) {
                            rVar = new androidx.constraintlayout.widget.r(context, xmlResourceParser);
                            ((SparseArray) this.f477b).put(rVar.f1323a, rVar);
                        } else if (b4 != 3) {
                            Log.v("ConstraintLayoutStates", "unknown tag " + name);
                        } else {
                            androidx.constraintlayout.widget.s sVar = new androidx.constraintlayout.widget.s(context, xmlResourceParser);
                            if (rVar != null) {
                                rVar.f1324b.add(sVar);
                            }
                        }
                    }
                } else if (eventType == 3 && "StateSet".equals(xmlResourceParser.getName())) {
                    return;
                }
                eventType = xmlResourceParser.next();
            }
        } catch (IOException e3) {
            e3.printStackTrace();
        } catch (XmlPullParserException e10) {
            e10.printStackTrace();
        }
    }

    public i(Context context) {
        int iH = j.h(0, context);
        this.f477b = new e(new ContextThemeWrapper(context, j.h(iH, context)));
        this.f476a = iH;
    }

    public i(int i9, y.h[] hVarArr) {
        this.f476a = i9;
        this.f477b = hVarArr;
    }

    public i(Path path) {
        this.f477b = null;
        int iT = o9.e.t();
        this.f476a = iT;
        if (iT == 1) {
            this.f477b = new OplusPathAdapter(path, iT);
        }
    }
}
