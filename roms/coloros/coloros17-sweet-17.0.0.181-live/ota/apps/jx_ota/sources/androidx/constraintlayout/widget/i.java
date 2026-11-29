package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.SparseArray;
import com.heytap.msp.okipc.Constants;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f1248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1249b = -1;
    public int c = -1;
    public final SparseArray d = new SparseArray();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SparseArray f1250e = new SparseArray();

    /* JADX WARN: Code duplicated, block: B:32:0x0075  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public i(Context context, ConstraintLayout constraintLayout, int i9) {
        byte b4;
        this.f1248a = constraintLayout;
        XmlResourceParser xml = context.getResources().getXml(i9);
        try {
            g gVar = null;
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    switch (name.hashCode()) {
                        case -1349929691:
                            if (name.equals("ConstraintSet")) {
                                b4 = 4;
                            } else {
                                b4 = -1;
                            }
                            break;
                        case 80204913:
                            if (name.equals("State")) {
                                b4 = 2;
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
                        case 1657696882:
                            if (name.equals("layoutDescription")) {
                                b4 = 0;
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
                            gVar = new g(context, xml);
                            this.d.put(gVar.f1242a, gVar);
                        } else if (b4 == 3) {
                            h hVar = new h(context, xml);
                            if (gVar != null) {
                                gVar.f1243b.add(hVar);
                            }
                        } else if (b4 != 4) {
                            Log.v("ConstraintLayoutStates", "unknown tag " + name);
                        } else {
                            a(context, xml);
                        }
                    }
                }
            }
        } catch (IOException e3) {
            e3.printStackTrace();
        } catch (XmlPullParserException e10) {
            e10.printStackTrace();
        }
    }

    public final void a(Context context, XmlResourceParser xmlResourceParser) {
        o oVar = new o();
        int attributeCount = xmlResourceParser.getAttributeCount();
        for (int i9 = 0; i9 < attributeCount; i9++) {
            if (Constants.ID.equals(xmlResourceParser.getAttributeName(i9))) {
                String attributeValue = xmlResourceParser.getAttributeValue(i9);
                int identifier = attributeValue.contains("/") ? context.getResources().getIdentifier(attributeValue.substring(attributeValue.indexOf(47) + 1), Constants.ID, context.getPackageName()) : -1;
                if (identifier == -1) {
                    if (attributeValue.length() > 1) {
                        identifier = Integer.parseInt(attributeValue.substring(1));
                    } else {
                        Log.e("ConstraintLayoutStates", "error in parsing id");
                    }
                }
                oVar.j(context, xmlResourceParser);
                this.f1250e.put(identifier, oVar);
                return;
            }
        }
    }

    public final void b(float f3, float f10, int i9) {
        int i10 = this.f1249b;
        SparseArray sparseArray = this.d;
        int i11 = 0;
        ConstraintLayout constraintLayout = this.f1248a;
        if (i10 == i9) {
            g gVar = i9 == -1 ? (g) sparseArray.valueAt(0) : (g) sparseArray.get(i10);
            int i12 = this.c;
            if (i12 == -1 || !((h) gVar.f1243b.get(i12)).a(f3, f10)) {
                while (true) {
                    ArrayList arrayList = gVar.f1243b;
                    if (i11 >= arrayList.size()) {
                        i11 = -1;
                        break;
                    } else if (((h) arrayList.get(i11)).a(f3, f10)) {
                        break;
                    } else {
                        i11++;
                    }
                }
                if (this.c == i11) {
                    return;
                }
                ArrayList arrayList2 = gVar.f1243b;
                o oVar = i11 == -1 ? null : ((h) arrayList2.get(i11)).f1247f;
                if (i11 != -1) {
                    int i13 = ((h) arrayList2.get(i11)).f1246e;
                }
                if (oVar == null) {
                    return;
                }
                this.c = i11;
                oVar.b(constraintLayout);
                return;
            }
            return;
        }
        this.f1249b = i9;
        g gVar2 = (g) sparseArray.get(i9);
        while (true) {
            ArrayList arrayList3 = gVar2.f1243b;
            if (i11 >= arrayList3.size()) {
                i11 = -1;
                break;
            } else if (((h) arrayList3.get(i11)).a(f3, f10)) {
                break;
            } else {
                i11++;
            }
        }
        ArrayList arrayList4 = gVar2.f1243b;
        o oVar2 = i11 == -1 ? gVar2.d : ((h) arrayList4.get(i11)).f1247f;
        if (i11 != -1) {
            int i14 = ((h) arrayList4.get(i11)).f1246e;
        }
        if (oVar2 != null) {
            this.c = i11;
            oVar2.b(constraintLayout);
            return;
        }
        Log.v("ConstraintLayoutStates", "NO Constraint set found ! id=" + i9 + ", dim =" + f3 + ", " + f10);
    }
}
