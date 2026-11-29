package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.SparseArray;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f1115a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1116b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1117c = -1;
    public final SparseArray d = new SparseArray();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SparseArray f1118e = new SparseArray();

    /* JADX WARN: Code duplicated, block: B:28:0x006e  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public g(Context context, ConstraintLayout constraintLayout, int i7) {
        this.f1115a = constraintLayout;
        XmlResourceParser xml = context.getResources().getXml(i7);
        try {
            int eventType = xml.getEventType();
            e eVar = null;
            while (true) {
                byte b10 = 1;
                if (eventType == 1) {
                    return;
                }
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    switch (name.hashCode()) {
                        case -1349929691:
                            if (!name.equals("ConstraintSet")) {
                                b10 = -1;
                            } else {
                                b10 = 4;
                            }
                            break;
                        case 80204913:
                            if (!name.equals("State")) {
                                b10 = -1;
                            } else {
                                b10 = 2;
                            }
                            break;
                        case 1382829617:
                            if (!name.equals("StateSet")) {
                                b10 = -1;
                            }
                            break;
                        case 1657696882:
                            if (!name.equals("layoutDescription")) {
                                b10 = -1;
                            } else {
                                b10 = 0;
                            }
                            break;
                        case 1901439077:
                            if (!name.equals("Variant")) {
                                b10 = -1;
                            } else {
                                b10 = 3;
                            }
                            break;
                        default:
                            b10 = -1;
                            break;
                    }
                    if (b10 == 2) {
                        eVar = new e(context, xml);
                        this.d.put(eVar.f1107a, eVar);
                    } else if (b10 == 3) {
                        f fVar = new f(context, xml);
                        if (eVar != null) {
                            eVar.f1108b.add(fVar);
                        }
                    } else if (b10 == 4) {
                        a(context, xml);
                    }
                }
                eventType = xml.next();
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        } catch (XmlPullParserException e11) {
            e11.printStackTrace();
        }
    }

    public final void a(Context context, XmlResourceParser xmlResourceParser) {
        n nVar = new n();
        int attributeCount = xmlResourceParser.getAttributeCount();
        for (int i7 = 0; i7 < attributeCount; i7++) {
            String attributeName = xmlResourceParser.getAttributeName(i7);
            String attributeValue = xmlResourceParser.getAttributeValue(i7);
            if (attributeName != null && attributeValue != null && "id".equals(attributeName)) {
                int identifier = attributeValue.contains("/") ? context.getResources().getIdentifier(attributeValue.substring(attributeValue.indexOf(47) + 1), "id", context.getPackageName()) : -1;
                if (identifier == -1) {
                    if (attributeValue.length() > 1) {
                        identifier = Integer.parseInt(attributeValue.substring(1));
                    } else {
                        Log.e("ConstraintLayoutStates", "error in parsing id");
                    }
                }
                nVar.k(context, xmlResourceParser);
                this.f1118e.put(identifier, nVar);
                return;
            }
        }
    }

    public final void b(float f2, float f10, int i7) {
        int i10 = this.f1116b;
        SparseArray sparseArray = this.d;
        int i11 = 0;
        ConstraintLayout constraintLayout = this.f1115a;
        if (i10 == i7) {
            e eVar = i7 == -1 ? (e) sparseArray.valueAt(0) : (e) sparseArray.get(i10);
            int i12 = this.f1117c;
            if (i12 == -1 || !((f) eVar.f1108b.get(i12)).a(f2, f10)) {
                while (true) {
                    ArrayList arrayList = eVar.f1108b;
                    if (i11 >= arrayList.size()) {
                        i11 = -1;
                        break;
                    } else if (((f) arrayList.get(i11)).a(f2, f10)) {
                        break;
                    } else {
                        i11++;
                    }
                }
                if (this.f1117c == i11) {
                    return;
                }
                ArrayList arrayList2 = eVar.f1108b;
                n nVar = i11 == -1 ? null : ((f) arrayList2.get(i11)).f1114f;
                if (i11 != -1) {
                    int i13 = ((f) arrayList2.get(i11)).f1113e;
                }
                if (nVar == null) {
                    return;
                }
                this.f1117c = i11;
                nVar.b(constraintLayout);
                return;
            }
            return;
        }
        this.f1116b = i7;
        e eVar2 = (e) sparseArray.get(i7);
        while (true) {
            ArrayList arrayList3 = eVar2.f1108b;
            if (i11 >= arrayList3.size()) {
                i11 = -1;
                break;
            } else if (((f) arrayList3.get(i11)).a(f2, f10)) {
                break;
            } else {
                i11++;
            }
        }
        ArrayList arrayList4 = eVar2.f1108b;
        n nVar2 = i11 == -1 ? eVar2.d : ((f) arrayList4.get(i11)).f1114f;
        if (i11 != -1) {
            int i14 = ((f) arrayList4.get(i11)).f1113e;
        }
        if (nVar2 != null) {
            this.f1117c = i11;
            nVar2.b(constraintLayout);
            return;
        }
        Log.v("ConstraintLayoutStates", "NO Constraint set found ! id=" + i7 + ", dim =" + f2 + ", " + f10);
    }
}
