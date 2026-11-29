package z;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Color;
import android.util.AttributeSet;
import android.util.StateSet;
import android.util.TypedValue;
import android.util.Xml;
import androidx.core.R$attr;
import androidx.core.R$styleable;
import java.io.IOException;
import java.lang.reflect.Array;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f10853a = new ThreadLocal();

    /* JADX WARN: Code duplicated, block: B:41:0x00a4  */
    public static ColorStateList a(Resources resources, XmlResourceParser xmlResourceParser, Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        int depth;
        int color;
        float f2;
        int iC;
        resources = resources;
        theme = theme;
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlResourceParser);
        do {
            next = xmlResourceParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        String name = xmlResourceParser.getName();
        if (!name.equals("selector")) {
            throw new XmlPullParserException(xmlResourceParser.getPositionDescription() + ": invalid color state list tag " + name);
        }
        boolean z10 = true;
        int depth2 = xmlResourceParser.getDepth() + 1;
        Object[] objArr = new int[20][];
        int[] iArr = new int[20];
        int i7 = 0;
        int i10 = 0;
        while (true) {
            int next2 = xmlResourceParser.next();
            if (next2 == z10 || ((depth = xmlResourceParser.getDepth()) < depth2 && next2 == 3)) {
                break;
            }
            if (next2 == 2 && depth <= depth2 && xmlResourceParser.getName().equals("item")) {
                int[] iArr2 = R$styleable.ColorStateListItem;
                TypedArray typedArrayObtainAttributes = theme == null ? resources.obtainAttributes(attributeSetAsAttributeSet, iArr2) : theme.obtainStyledAttributes(attributeSetAsAttributeSet, iArr2, i7, i7);
                int i11 = R$styleable.ColorStateListItem_android_color;
                int resourceId = typedArrayObtainAttributes.getResourceId(i11, -1);
                if (resourceId != -1) {
                    ThreadLocal threadLocal = f10853a;
                    TypedValue typedValue = (TypedValue) threadLocal.get();
                    if (typedValue == null) {
                        typedValue = new TypedValue();
                        threadLocal.set(typedValue);
                    }
                    resources.getValue(resourceId, typedValue, z10);
                    int i12 = typedValue.type;
                    if (i12 < 28 || i12 > 31) {
                        try {
                            color = a(resources, resources.getXml(resourceId), theme).getDefaultColor();
                        } catch (Exception unused) {
                            color = typedArrayObtainAttributes.getColor(R$styleable.ColorStateListItem_android_color, -65281);
                        }
                    } else {
                        color = typedArrayObtainAttributes.getColor(i11, -65281);
                    }
                } else {
                    color = typedArrayObtainAttributes.getColor(i11, -65281);
                }
                int i13 = R$styleable.ColorStateListItem_android_alpha;
                float f10 = 1.0f;
                if (typedArrayObtainAttributes.hasValue(i13)) {
                    f2 = typedArrayObtainAttributes.getFloat(i13, 1.0f);
                } else {
                    int i14 = R$styleable.ColorStateListItem_alpha;
                    f2 = typedArrayObtainAttributes.hasValue(i14) ? typedArrayObtainAttributes.getFloat(i14, 1.0f) : 1.0f;
                }
                int i15 = R$styleable.ColorStateListItem_android_lStar;
                boolean z11 = z10;
                float f11 = typedArrayObtainAttributes.hasValue(i15) ? typedArrayObtainAttributes.getFloat(i15, -1.0f) : typedArrayObtainAttributes.getFloat(R$styleable.ColorStateListItem_lStar, -1.0f);
                typedArrayObtainAttributes.recycle();
                int attributeCount = attributeSetAsAttributeSet.getAttributeCount();
                int[] iArr3 = new int[attributeCount];
                int i16 = i7;
                int i17 = i16;
                while (i16 < attributeCount) {
                    float f12 = f10;
                    int attributeNameResource = attributeSetAsAttributeSet.getAttributeNameResource(i16);
                    if (attributeNameResource != 16843173 && attributeNameResource != 16843551 && attributeNameResource != R$attr.alpha && attributeNameResource != R$attr.lStar) {
                        int i18 = i17 + 1;
                        if (!attributeSetAsAttributeSet.getAttributeBooleanValue(i16, false)) {
                            attributeNameResource = -attributeNameResource;
                        }
                        iArr3[i17] = attributeNameResource;
                        i17 = i18;
                    }
                    i16++;
                    f10 = f12;
                }
                float f13 = f10;
                int[] iArrTrimStateSet = StateSet.trimStateSet(iArr3, i17);
                float f14 = 100.0f;
                Object[] objArr2 = (f11 < 0.0f || f11 > 100.0f) ? null : z11 ? 1 : 0;
                if (f2 == f13 && objArr2 == null) {
                    iArrTrimStateSet = iArrTrimStateSet;
                    attributeSetAsAttributeSet = attributeSetAsAttributeSet;
                    depth2 = depth2;
                } else {
                    int iF = t2.d.f((int) ((Color.alpha(color) * f2) + 0.5f), 0, 255);
                    if (objArr2 != null) {
                        o.n nVarB = o.n.b(color);
                        o oVar = o.f10872k;
                        float f15 = nVarB.f7433b;
                        if (f15 >= 1.0d && Math.round(f11) > 0.0d && Math.round(f11) < 100.0d) {
                            float f16 = nVarB.f7432a;
                            float fMin = f16 < 0.0f ? 0.0f : Math.min(360.0f, f16);
                            float f17 = 0.0f;
                            float f18 = f15;
                            Object[] objArr3 = z11 ? 1 : 0;
                            o.n nVar = null;
                            while (true) {
                                if (Math.abs(f17 - f15) < 0.4f) {
                                    iArrTrimStateSet = iArrTrimStateSet;
                                    attributeSetAsAttributeSet = attributeSetAsAttributeSet;
                                    depth2 = depth2;
                                    if (nVar != null) {
                                        iC = nVar.d(oVar);
                                        break;
                                    }
                                    iC = a.c(f11);
                                    break;
                                }
                                float f19 = 1000.0f;
                                float f20 = f14;
                                float f21 = 0.0f;
                                float f22 = 1000.0f;
                                o.n nVar2 = null;
                                while (true) {
                                    if (Math.abs(f21 - f20) <= 0.01f) {
                                        iArrTrimStateSet = iArrTrimStateSet;
                                        attributeSetAsAttributeSet = attributeSetAsAttributeSet;
                                        depth2 = depth2;
                                        f14 = f14;
                                        break;
                                    }
                                    f14 = f14;
                                    float f23 = ((f20 - f21) / 2.0f) + f21;
                                    iArrTrimStateSet = iArrTrimStateSet;
                                    int iD = o.n.c(f23, f18, fMin).d(o.f10872k);
                                    float fD = a.d(Color.red(iD));
                                    float fD2 = a.d(Color.green(iD));
                                    float fD3 = a.d(Color.blue(iD));
                                    float[] fArr = a.d[z11 ? 1 : 0];
                                    float f24 = ((fD3 * fArr[2]) + ((fD2 * fArr[z11 ? 1 : 0]) + (fD * fArr[0]))) / f14;
                                    float fCbrt = f24 <= 0.008856452f ? f24 * 903.2963f : (((float) Math.cbrt(f24)) * 116.0f) - 16.0f;
                                    float fAbs = Math.abs(f11 - fCbrt);
                                    if (fAbs < 0.2f) {
                                        o.n nVarB2 = o.n.b(iD);
                                        attributeSetAsAttributeSet = attributeSetAsAttributeSet;
                                        o.n nVarC = o.n.c(nVarB2.f7434c, nVarB2.f7433b, fMin);
                                        float f25 = nVarB2.d - nVarC.d;
                                        float f26 = nVarB2.f7435e - nVarC.f7435e;
                                        float f27 = nVarB2.f7436f - nVarC.f7436f;
                                        depth2 = depth2;
                                        float fPow = (float) (Math.pow(Math.sqrt((f27 * f27) + (f26 * f26) + (f25 * f25)), 0.63d) * 1.41d);
                                        if (fPow <= f13) {
                                            f22 = fPow;
                                            f19 = fAbs;
                                            nVar2 = nVarB2;
                                        }
                                    } else {
                                        attributeSetAsAttributeSet = attributeSetAsAttributeSet;
                                        depth2 = depth2;
                                    }
                                    if (f19 == 0.0f && f22 == 0.0f) {
                                        break;
                                    }
                                    if (fCbrt < f11) {
                                        f21 = f23;
                                    } else {
                                        f20 = f23;
                                    }
                                    f14 = f14;
                                    iArrTrimStateSet = iArrTrimStateSet;
                                    attributeSetAsAttributeSet = attributeSetAsAttributeSet;
                                    depth2 = depth2;
                                }
                                o.n nVar3 = nVar2;
                                if (objArr3 == null) {
                                    if (nVar3 == null) {
                                        f15 = f18;
                                    } else {
                                        nVar = nVar3;
                                        f17 = f18;
                                    }
                                    f18 = ((f15 - f17) / 2.0f) + f17;
                                } else {
                                    if (nVar3 != null) {
                                        iC = nVar3.d(oVar);
                                        break;
                                    }
                                    f18 = ((f15 - f17) / 2.0f) + f17;
                                    objArr3 = null;
                                }
                            }
                        } else {
                            iArrTrimStateSet = iArrTrimStateSet;
                            attributeSetAsAttributeSet = attributeSetAsAttributeSet;
                            depth2 = depth2;
                            iC = a.c(f11);
                        }
                        color = iC;
                    } else {
                        iArrTrimStateSet = iArrTrimStateSet;
                        attributeSetAsAttributeSet = attributeSetAsAttributeSet;
                        depth2 = depth2;
                    }
                    color = (16777215 & color) | (iF << 24);
                }
                int i19 = i10 + 1;
                if (i19 > iArr.length) {
                    int[] iArr4 = new int[i10 <= 4 ? 8 : i10 * 2];
                    System.arraycopy(iArr, 0, iArr4, 0, i10);
                    iArr = iArr4;
                }
                iArr[i10] = color;
                if (i19 > objArr.length) {
                    Object[] objArr4 = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i10 > 4 ? i10 * 2 : 8);
                    System.arraycopy(objArr, 0, objArr4, 0, i10);
                    objArr = objArr4;
                }
                objArr[i10] = iArrTrimStateSet;
                objArr = (int[][]) objArr;
                i10 = i19;
                z10 = z11 ? 1 : 0;
                attributeSetAsAttributeSet = attributeSetAsAttributeSet;
                depth2 = depth2;
                i7 = 0;
            } else {
                AttributeSet attributeSet = attributeSetAsAttributeSet;
                int i20 = depth2;
                z10 = z10 ? 1 : 0;
                attributeSetAsAttributeSet = attributeSet;
                depth2 = i20;
                i7 = 0;
            }
        }
        int[] iArr5 = new int[i10];
        int[][] iArr6 = new int[i10][];
        System.arraycopy(iArr, 0, iArr5, 0, i10);
        System.arraycopy(objArr, 0, iArr6, 0, i10);
        return new ColorStateList(iArr6, iArr5);
    }
}
