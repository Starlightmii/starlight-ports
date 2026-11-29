package t;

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
import j1.s;
import java.io.IOException;
import java.lang.reflect.Array;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f13096a = new ThreadLocal();

    /* JADX WARN: Code duplicated, block: B:41:0x00a4  */
    public static ColorStateList a(Resources resources, XmlResourceParser xmlResourceParser, Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        int depth;
        int color;
        float f3;
        int[] iArr;
        boolean z10;
        int iC;
        float f10;
        float f11;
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
        boolean z11 = true;
        int depth2 = xmlResourceParser.getDepth() + 1;
        Object[] objArr = new int[20][];
        int[] iArr2 = new int[20];
        int i9 = 0;
        int i10 = 0;
        while (true) {
            int next2 = xmlResourceParser.next();
            if (next2 == z11 || ((depth = xmlResourceParser.getDepth()) < depth2 && next2 == 3)) {
                break;
            }
            if (next2 == 2 && depth <= depth2 && xmlResourceParser.getName().equals("item")) {
                int[] iArr3 = R$styleable.ColorStateListItem;
                TypedArray typedArrayObtainAttributes = theme == null ? resources.obtainAttributes(attributeSetAsAttributeSet, iArr3) : theme.obtainStyledAttributes(attributeSetAsAttributeSet, iArr3, i9, i9);
                int i11 = R$styleable.ColorStateListItem_android_color;
                int resourceId = typedArrayObtainAttributes.getResourceId(i11, -1);
                if (resourceId != -1) {
                    ThreadLocal threadLocal = f13096a;
                    TypedValue typedValue = (TypedValue) threadLocal.get();
                    if (typedValue == null) {
                        typedValue = new TypedValue();
                        threadLocal.set(typedValue);
                    }
                    resources.getValue(resourceId, typedValue, z11);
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
                if (typedArrayObtainAttributes.hasValue(i13)) {
                    f3 = typedArrayObtainAttributes.getFloat(i13, 1.0f);
                } else {
                    int i14 = R$styleable.ColorStateListItem_alpha;
                    f3 = typedArrayObtainAttributes.hasValue(i14) ? typedArrayObtainAttributes.getFloat(i14, 1.0f) : 1.0f;
                }
                int i15 = R$styleable.ColorStateListItem_android_lStar;
                float f12 = typedArrayObtainAttributes.hasValue(i15) ? typedArrayObtainAttributes.getFloat(i15, -1.0f) : typedArrayObtainAttributes.getFloat(R$styleable.ColorStateListItem_lStar, -1.0f);
                typedArrayObtainAttributes.recycle();
                int attributeCount = attributeSetAsAttributeSet.getAttributeCount();
                int[] iArr4 = new int[attributeCount];
                int i16 = i9;
                for (int i17 = i16; i17 < attributeCount; i17++) {
                    int attributeNameResource = attributeSetAsAttributeSet.getAttributeNameResource(i17);
                    if (attributeNameResource != 16843173 && attributeNameResource != 16843551 && attributeNameResource != R$attr.alpha && attributeNameResource != R$attr.lStar) {
                        int i18 = i16 + 1;
                        if (!attributeSetAsAttributeSet.getAttributeBooleanValue(i17, false)) {
                            attributeNameResource = -attributeNameResource;
                        }
                        iArr4[i16] = attributeNameResource;
                        i16 = i18;
                    }
                }
                int[] iArrTrimStateSet = StateSet.trimStateSet(iArr4, i16);
                float f13 = 0.0f;
                float f14 = 100.0f;
                boolean z12 = f12 >= 0.0f && f12 <= 100.0f;
                if (f3 != 1.0f || z12) {
                    int i19 = o9.e.i((int) ((Color.alpha(color) * f3) + 0.5f), 0, 255);
                    if (z12) {
                        s sVarB = s.b(color);
                        n nVar = n.f13109k;
                        float f15 = sVarB.c;
                        if (f15 >= 1.0d && Math.round(f12) > 0.0d && Math.round(f12) < 100.0d) {
                            float f16 = sVarB.f10339b;
                            float fMin = f16 < 0.0f ? 0.0f : Math.min(360.0f, f16);
                            float f17 = 0.0f;
                            float f18 = f15;
                            s sVar = null;
                            boolean z13 = true;
                            while (true) {
                                if (Math.abs(f17 - f15) < 0.4f) {
                                    iArr = iArrTrimStateSet;
                                    attributeSetAsAttributeSet = attributeSetAsAttributeSet;
                                    depth2 = depth2;
                                    z10 = true;
                                    if (sVar != null) {
                                        iC = sVar.d(nVar);
                                        break;
                                    }
                                    iC = a.c(f12);
                                    break;
                                }
                                float f19 = 1000.0f;
                                float f20 = f13;
                                float f21 = f14;
                                float f22 = 1000.0f;
                                s sVar2 = null;
                                while (true) {
                                    if (Math.abs(f20 - f21) <= 0.01f) {
                                        attributeSetAsAttributeSet = attributeSetAsAttributeSet;
                                        depth2 = depth2;
                                        fMin = fMin;
                                        f14 = f14;
                                        z10 = true;
                                        float f23 = f13;
                                        iArr = iArrTrimStateSet;
                                        f10 = f23;
                                        break;
                                    }
                                    float f24 = ((f21 - f20) / 2.0f) + f20;
                                    int iD = s.c(f24, f18, fMin).d(n.f13109k);
                                    float fD = a.d(Color.red(iD));
                                    float fD2 = a.d(Color.green(iD));
                                    float fD3 = a.d(Color.blue(iD));
                                    z10 = true;
                                    float[] fArr = a.d[1];
                                    f14 = 100.0f;
                                    float f25 = ((fD3 * fArr[2]) + ((fD2 * fArr[1]) + (fD * fArr[0]))) / 100.0f;
                                    float fCbrt = f25 <= 0.008856452f ? f25 * 903.2963f : (((float) Math.cbrt(f25)) * 116.0f) - 16.0f;
                                    float fAbs = Math.abs(f12 - fCbrt);
                                    if (fAbs < 0.2f) {
                                        s sVarB2 = s.b(iD);
                                        s sVarC = s.c(sVarB2.d, sVarB2.c, fMin);
                                        f11 = f24;
                                        float f26 = sVarB2.f10340e - sVarC.f10340e;
                                        fMin = fMin;
                                        float f27 = sVarB2.f10341f - sVarC.f10341f;
                                        float f28 = sVarB2.f10342g - sVarC.f10342g;
                                        double dSqrt = Math.sqrt((f28 * f28) + (f27 * f27) + (f26 * f26));
                                        iArr = iArrTrimStateSet;
                                        float fPow = (float) (Math.pow(dSqrt, 0.63d) * 1.41d);
                                        if (fPow <= 1.0f) {
                                            f22 = fPow;
                                            sVar2 = sVarB2;
                                            f19 = fAbs;
                                        }
                                    } else {
                                        f11 = f24;
                                        fMin = fMin;
                                        iArr = iArrTrimStateSet;
                                    }
                                    f10 = 0.0f;
                                    if (f19 == 0.0f && f22 == 0.0f) {
                                        break;
                                    }
                                    if (fCbrt < f12) {
                                        f20 = f11;
                                    } else {
                                        f21 = f11;
                                    }
                                    f14 = 100.0f;
                                    attributeSetAsAttributeSet = attributeSetAsAttributeSet;
                                    depth2 = depth2;
                                    fMin = fMin;
                                    int[] iArr5 = iArr;
                                    f13 = 0.0f;
                                    iArrTrimStateSet = iArr5;
                                }
                                s sVar3 = sVar2;
                                if (!z13) {
                                    if (sVar3 == null) {
                                        f15 = f18;
                                    } else {
                                        sVar = sVar3;
                                        f17 = f18;
                                    }
                                    f18 = ((f15 - f17) / 2.0f) + f17;
                                } else {
                                    if (sVar3 != null) {
                                        iC = sVar3.d(nVar);
                                        break;
                                    }
                                    f18 = ((f15 - f17) / 2.0f) + f17;
                                    z13 = false;
                                }
                                int[] iArr6 = iArr;
                                f13 = f10;
                                iArrTrimStateSet = iArr6;
                            }
                        } else {
                            iArr = iArrTrimStateSet;
                            attributeSetAsAttributeSet = attributeSetAsAttributeSet;
                            depth2 = depth2;
                            z10 = true;
                            iC = a.c(f12);
                        }
                        color = iC;
                    } else {
                        iArr = iArrTrimStateSet;
                        attributeSetAsAttributeSet = attributeSetAsAttributeSet;
                        depth2 = depth2;
                        z10 = true;
                    }
                    color = (16777215 & color) | (i19 << 24);
                } else {
                    iArr = iArrTrimStateSet;
                    attributeSetAsAttributeSet = attributeSetAsAttributeSet;
                    depth2 = depth2;
                    z10 = true;
                }
                int i20 = i10 + 1;
                if (i20 > iArr2.length) {
                    int[] iArr7 = new int[i10 <= 4 ? 8 : i10 * 2];
                    System.arraycopy(iArr2, 0, iArr7, 0, i10);
                    iArr2 = iArr7;
                }
                iArr2[i10] = color;
                if (i20 > objArr.length) {
                    Object[] objArr2 = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i10 > 4 ? i10 * 2 : 8);
                    System.arraycopy(objArr, 0, objArr2, 0, i10);
                    objArr = objArr2;
                }
                objArr[i10] = iArr;
                objArr = (int[][]) objArr;
                i10 = i20;
                z11 = z10;
                attributeSetAsAttributeSet = attributeSetAsAttributeSet;
                depth2 = depth2;
                i9 = 0;
            } else {
                z11 = z11;
                attributeSetAsAttributeSet = attributeSetAsAttributeSet;
                depth2 = depth2;
                i9 = 0;
            }
        }
        int[] iArr8 = new int[i10];
        int[][] iArr9 = new int[i10][];
        System.arraycopy(iArr2, 0, iArr8, 0, i10);
        System.arraycopy(objArr, 0, iArr9, 0, i10);
        return new ColorStateList(iArr9, iArr8);
    }
}
