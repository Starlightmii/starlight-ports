package t;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.Xml;
import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.R$styleable;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9169a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9172e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g f9173f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.constraintlayout.widget.i f9174g;
    public int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f9177k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Context f9181o;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9170b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f9171c = false;
    public int d = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f9175h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f9176i = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f9178l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f9179m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f9180n = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f9182p = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f9183q = -1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f9184r = -1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f9185s = -1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f9186t = -1;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f9187u = -1;

    /* JADX WARN: Code duplicated, block: B:31:0x007e  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public d0(Context context, XmlResourceParser xmlResourceParser) {
        byte b10;
        this.f9181o = context;
        try {
            int eventType = xmlResourceParser.getEventType();
            while (eventType != 1) {
                if (eventType == 2) {
                    String name = xmlResourceParser.getName();
                    switch (name.hashCode()) {
                        case -1962203927:
                            if (!name.equals("ConstraintOverride")) {
                                b10 = -1;
                            } else {
                                b10 = 2;
                            }
                            break;
                        case -1239391468:
                            if (!name.equals("KeyFrameSet")) {
                                b10 = -1;
                            } else {
                                b10 = 1;
                            }
                            break;
                        case 61998586:
                            if (!name.equals("ViewTransition")) {
                                b10 = -1;
                            } else {
                                b10 = 0;
                            }
                            break;
                        case 366511058:
                            if (!name.equals("CustomMethod")) {
                                b10 = -1;
                            } else {
                                b10 = 4;
                            }
                            break;
                        case 1791837707:
                            if (!name.equals("CustomAttribute")) {
                                b10 = -1;
                            } else {
                                b10 = 3;
                            }
                            break;
                        default:
                            b10 = -1;
                            break;
                    }
                    if (b10 == 0) {
                        b(context, xmlResourceParser);
                    } else if (b10 == 1) {
                        this.f9173f = new g(context, xmlResourceParser);
                    } else if (b10 == 2) {
                        this.f9174g = androidx.constraintlayout.widget.n.d(context, xmlResourceParser);
                    } else if (b10 == 3 || b10 == 4) {
                        androidx.constraintlayout.widget.a.d(context, xmlResourceParser, this.f9174g.f1134g);
                    } else {
                        Log.e("ViewTransition", pa.d.h() + " unknown tag " + name);
                        StringBuilder sb = new StringBuilder();
                        sb.append(".xml:");
                        sb.append(xmlResourceParser.getLineNumber());
                        Log.e("ViewTransition", sb.toString());
                    }
                } else if (eventType == 3 && "ViewTransition".equals(xmlResourceParser.getName())) {
                    return;
                }
                eventType = xmlResourceParser.next();
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        } catch (XmlPullParserException e11) {
            e11.printStackTrace();
        }
    }

    public final boolean a(View view) {
        String str;
        if (view == null) {
            return false;
        }
        if (this.j == -1 && this.f9177k == null) {
            return false;
        }
        int i7 = this.f9184r;
        boolean z10 = i7 == -1 || view.getTag(i7) != null;
        int i10 = this.f9185s;
        boolean z11 = i10 == -1 || view.getTag(i10) == null;
        if (z10 && z11) {
            if (view.getId() == this.j) {
                return true;
            }
            if (this.f9177k != null && (view.getLayoutParams() instanceof androidx.constraintlayout.widget.c) && (str = ((androidx.constraintlayout.widget.c) view.getLayoutParams()).constraintTag) != null && str.matches(this.f9177k)) {
                return true;
            }
        }
        return false;
    }

    public final void b(Context context, XmlResourceParser xmlResourceParser) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), R$styleable.ViewTransition);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i7 = 0; i7 < indexCount; i7++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i7);
            if (index == R$styleable.ViewTransition_android_id) {
                this.f9169a = typedArrayObtainStyledAttributes.getResourceId(index, this.f9169a);
            } else if (index == R$styleable.ViewTransition_motionTarget) {
                if (MotionLayout.f963p0) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.j);
                    this.j = resourceId;
                    if (resourceId == -1) {
                        this.f9177k = typedArrayObtainStyledAttributes.getString(index);
                    }
                } else if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                    this.f9177k = typedArrayObtainStyledAttributes.getString(index);
                } else {
                    this.j = typedArrayObtainStyledAttributes.getResourceId(index, this.j);
                }
            } else if (index == R$styleable.ViewTransition_onStateTransition) {
                this.f9170b = typedArrayObtainStyledAttributes.getInt(index, this.f9170b);
            } else if (index == R$styleable.ViewTransition_transitionDisable) {
                this.f9171c = typedArrayObtainStyledAttributes.getBoolean(index, this.f9171c);
            } else if (index == R$styleable.ViewTransition_pathMotionArc) {
                this.d = typedArrayObtainStyledAttributes.getInt(index, this.d);
            } else if (index == R$styleable.ViewTransition_duration) {
                this.f9175h = typedArrayObtainStyledAttributes.getInt(index, this.f9175h);
            } else if (index == R$styleable.ViewTransition_upDuration) {
                this.f9176i = typedArrayObtainStyledAttributes.getInt(index, this.f9176i);
            } else if (index == R$styleable.ViewTransition_viewTransitionMode) {
                this.f9172e = typedArrayObtainStyledAttributes.getInt(index, this.f9172e);
            } else if (index == R$styleable.ViewTransition_motionInterpolator) {
                int i10 = typedArrayObtainStyledAttributes.peekValue(index).type;
                if (i10 == 1) {
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                    this.f9180n = resourceId2;
                    if (resourceId2 != -1) {
                        this.f9178l = -2;
                    }
                } else if (i10 == 3) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.f9179m = string;
                    if (string == null || string.indexOf("/") <= 0) {
                        this.f9178l = -1;
                    } else {
                        this.f9180n = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                        this.f9178l = -2;
                    }
                } else {
                    this.f9178l = typedArrayObtainStyledAttributes.getInteger(index, this.f9178l);
                }
            } else if (index == R$styleable.ViewTransition_setsTag) {
                this.f9182p = typedArrayObtainStyledAttributes.getResourceId(index, this.f9182p);
            } else if (index == R$styleable.ViewTransition_clearsTag) {
                this.f9183q = typedArrayObtainStyledAttributes.getResourceId(index, this.f9183q);
            } else if (index == R$styleable.ViewTransition_ifTagSet) {
                this.f9184r = typedArrayObtainStyledAttributes.getResourceId(index, this.f9184r);
            } else if (index == R$styleable.ViewTransition_ifTagNotSet) {
                this.f9185s = typedArrayObtainStyledAttributes.getResourceId(index, this.f9185s);
            } else if (index == R$styleable.ViewTransition_SharedValueId) {
                this.f9187u = typedArrayObtainStyledAttributes.getResourceId(index, this.f9187u);
            } else if (index == R$styleable.ViewTransition_SharedValue) {
                this.f9186t = typedArrayObtainStyledAttributes.getInteger(index, this.f9186t);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final String toString() {
        return "ViewTransition(" + pa.d.j(this.f9181o, this.f9169a) + ")";
    }
}
