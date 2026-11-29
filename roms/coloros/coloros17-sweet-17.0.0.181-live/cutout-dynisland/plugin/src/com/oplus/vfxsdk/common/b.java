package com.oplus.vfxsdk.common;

import android.animation.TimeInterpolator;
import android.view.animation.PathInterpolator;
import com.oplus.systemui.plugins.r8.AbstractC0423o8;
import com.oplus.systemui.plugins.r8.C0641w3;
import com.oplus.systemui.plugins.r8.C0667x1;
import com.oplus.systemui.plugins.r8.InterfaceC0232hc;
import com.oplus.systemui.plugins.r8.InterfaceC0260ic;
import com.oplus.systemui.plugins.r8.InterfaceC0399nc;
import com.oplus.systemui.plugins.r8.InterfaceC0427oc;
import com.oplus.systemui.plugins.r8.InterfaceC0622vc;
import com.oplus.systemui.plugins.r8.N0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class b {
    public final AnimLine a;
    public float b;
    public float c;
    public float d;
    public final String e;
    public InterfaceC0622vc f;
    public InterfaceC0427oc g;
    public final InterfaceC0232hc[] h;
    public Float i;
    public final float j;
    public final float k;
    public final /* synthetic */ Animator l;

    public b(Animator animator, AnimLine mAnimLine) {
        Intrinsics.checkNotNullParameter(mAnimLine, "mAnimLine");
        this.l = animator;
        this.a = mAnimLine;
        this.b = -1.0f;
        this.c = -1.0f;
        this.e = mAnimLine.getName();
        this.f = mAnimLine.getUpdate();
        this.g = mAnimLine.getPop();
        InterfaceC0232hc[] animKeys = mAnimLine.getAnimKeys();
        this.h = animKeys;
        if (animKeys.length > 1) {
            N0 comparator = new N0(1);
            Intrinsics.checkNotNullParameter(animKeys, "<this>");
            Intrinsics.checkNotNullParameter(comparator, "comparator");
            if (animKeys.length > 1) {
                Arrays.sort(animKeys, comparator);
            }
        }
        Intrinsics.checkNotNullParameter(animKeys, "<this>");
        if (animKeys.length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        this.j = animKeys[0].getTime();
        Intrinsics.checkNotNullParameter(animKeys, "<this>");
        if (animKeys.length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        Intrinsics.checkNotNullParameter(animKeys, "<this>");
        this.k = animKeys[animKeys.length - 1].getTime();
        Intrinsics.checkNotNullParameter(animKeys, "<this>");
        if (animKeys.length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        this.d = animKeys[0].getValue();
    }

    public final float a(InterfaceC0232hc animKey) {
        AnimKey animKey2;
        String expr;
        float fFloatValue;
        Intrinsics.checkNotNullParameter(animKey, "animKey");
        if (!(animKey instanceof AnimKey) || (expr = (animKey2 = (AnimKey) animKey).getExpr()) == null || expr.length() == 0) {
            return animKey.getValue();
        }
        Float f = this.i;
        if (f != null) {
            Intrinsics.checkNotNull(f, "null cannot be cast to non-null type kotlin.Float");
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        C0641w3 coeExpressions = this.l.getCoeExpressions();
        String expr2 = animKey2.getExpr();
        Intrinsics.checkNotNull(expr2);
        animKey.getValue();
        return coeExpressions.a(expr2, fFloatValue).floatValue();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void b(boolean z) {
        InterfaceC0260ic iLinkProxy;
        String custom;
        String custom2;
        Float key = Float.valueOf(this.b);
        InterfaceC0232hc[] interfaceC0232hcArr = this.h;
        Intrinsics.checkNotNullParameter(interfaceC0232hcArr, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Animator$AnimatorLine$seekOnce$index$1 selector = Animator$AnimatorLine$seekOnce$index$1.b;
        Intrinsics.checkNotNullParameter(selector, "selector");
        int length = interfaceC0232hcArr.length - 1;
        int i = 0;
        int i2 = 0;
        while (i2 <= length) {
            int i3 = i2 + length;
            int iCompareTo = key.compareTo((Comparable) selector.invoke(interfaceC0232hcArr[i3]));
            if (iCompareTo >= 0) {
                if (iCompareTo <= 0) {
                    i2 = i3;
                    break;
                }
                i2 = i3 + 1;
            } else {
                length = i3 - 1;
            }
        }
        float interpolation = 0.0f;
        if (this.b == 0.0f) {
            this.c = 0.0f;
        }
        InterfaceC0427oc interfaceC0427oc = this.g;
        String str = this.e;
        AnimLine animLine = this.a;
        Object objK = interfaceC0427oc != null ? interfaceC0427oc.k(animLine.getChannelData(), str, animLine.getIndex()) : null;
        if ((z || i2 <= 0) && (objK instanceof Float)) {
            this.i = Float.valueOf(((Number) objK).floatValue());
            for (InterfaceC0232hc interfaceC0232hc : this.h) {
                interfaceC0232hc.setCacheValue(a(interfaceC0232hc));
            }
        }
        if (animLine.getType() != UniformType.m) {
            if (i2 >= interfaceC0232hcArr.length || this.b >= this.k - 0.001f) {
                Intrinsics.checkNotNullParameter(interfaceC0232hcArr, "<this>");
                if (interfaceC0232hcArr.length == 0) {
                    throw new NoSuchElementException("Array is empty.");
                }
                Intrinsics.checkNotNullParameter(interfaceC0232hcArr, "<this>");
                InterfaceC0232hc interfaceC0232hc2 = interfaceC0232hcArr[interfaceC0232hcArr.length - 1];
                if (interfaceC0232hc2 instanceof AnimKey) {
                    this.d = interfaceC0232hc2.getCacheValue();
                    InterfaceC0622vc interfaceC0622vc = this.f;
                    if (interfaceC0622vc != null) {
                        interfaceC0622vc.c(animLine.getChannelData(), str, Float.valueOf(this.d), animLine.getIndex());
                        return;
                    }
                    return;
                }
                return;
            }
            InterfaceC0232hc interfaceC0232hc3 = interfaceC0232hcArr[i2];
            if (i2 == 0) {
                this.d = interfaceC0232hcArr[0].getCacheValue();
                InterfaceC0622vc interfaceC0622vc2 = this.f;
                if (interfaceC0622vc2 != null) {
                    interfaceC0622vc2.c(animLine.getChannelData(), str, Float.valueOf(this.d), animLine.getIndex());
                    return;
                }
                return;
            }
            if ((interfaceC0232hc3 instanceof AnimKey) && Intrinsics.areEqual(((AnimKey) interfaceC0232hc3).getExpr(), "origin") && this.i != null && !Intrinsics.areEqual((Object) Float.valueOf(interfaceC0232hc3.getValue()), (Object) this.i)) {
                Float f = this.i;
                Intrinsics.checkNotNull(f, "null cannot be cast to non-null type kotlin.Float");
                interfaceC0232hc3.setValue(f.floatValue());
            }
            float cacheValue = interfaceC0232hc3.getCacheValue();
            InterfaceC0232hc interfaceC0232hc4 = interfaceC0232hcArr[i2 - 1];
            Intrinsics.checkNotNull(interfaceC0232hc4, "null cannot be cast to non-null type com.oplus.vfxsdk.common.AnimKey");
            AnimKey animKey = (AnimKey) interfaceC0232hc4;
            float time = animKey.getTime();
            float cacheValue2 = animKey.getCacheValue();
            float time2 = interfaceC0232hc3.getTime() - time;
            String ipol = animKey.getIpol();
            if (Intrinsics.areEqual(ipol, "bezier")) {
                if (animKey.getInterpolator() == null) {
                    animKey.setInterpolator(new PathInterpolator(animKey.getBezier()[0], animKey.getBezier()[1], animKey.getBezier()[2], animKey.getBezier()[3]));
                }
                TimeInterpolator interpolator = animKey.getInterpolator();
                Intrinsics.checkNotNull(interpolator);
                interpolation = interpolator.getInterpolation((this.b - time) / time2);
            } else if (Intrinsics.areEqual(ipol, "spring")) {
                if (animKey.getInterpolator() == null) {
                    animKey.setInterpolator(AbstractC0423o8.o(animKey.getSpring()[0], animKey.getSpring()[1], animKey.getSpring()[2]));
                }
                TimeInterpolator interpolator2 = animKey.getInterpolator();
                Intrinsics.checkNotNull(interpolator2, "null cannot be cast to non-null type <root>.COUISpringAnimation");
                defpackage.a aVar = (defpackage.a) interpolator2;
                if (aVar.b == 100.0f) {
                    aVar.b = 0.0f;
                    float f2 = aVar.e;
                    aVar.c = f2;
                    aVar.e = f2;
                    aVar.a();
                }
                float time3 = this.b - animKey.getTime();
                TimeInterpolator interpolator3 = animKey.getInterpolator();
                Intrinsics.checkNotNull(interpolator3);
                interpolation = interpolator3.getInterpolation(time3 * 1000.0f);
            }
            this.d = com.heytap.log.a.a(cacheValue, cacheValue2, interpolation, cacheValue2);
            InterfaceC0622vc interfaceC0622vc3 = this.f;
            if (interfaceC0622vc3 != null) {
                interfaceC0622vc3.c(animLine.getChannelData(), str, Float.valueOf(this.d), animLine.getIndex());
                return;
            }
            return;
        }
        if (i2 > 0) {
            InterfaceC0232hc interfaceC0232hc5 = interfaceC0232hcArr[i2 - 1];
            if ((interfaceC0232hc5 instanceof EventKey) && interfaceC0232hc5.getTime() >= this.c && interfaceC0232hc5.getTime() <= this.b) {
                EventKey eventKey = (EventKey) interfaceC0232hc5;
                boolean zAreEqual = Intrinsics.areEqual(eventKey.getEventType(), "anim");
                Animator animator = this.l;
                if (zAreEqual) {
                    ArrayList arrayList = new ArrayList();
                    if (animator.getILinkProxy() != null) {
                        Integer[] linkIds = eventKey.getLinkIds();
                        if (linkIds != null) {
                            for (Integer num : linkIds) {
                                InterfaceC0399nc interfaceC0399nc = (InterfaceC0399nc) ((HashMap) ((C0667x1) animator.getILinkProxy()).c).get(Integer.valueOf(num.intValue()));
                                if (interfaceC0399nc != null) {
                                    arrayList.add(interfaceC0399nc);
                                }
                            }
                        }
                        int size = arrayList.size();
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            InterfaceC0399nc interfaceC0399nc2 = (InterfaceC0399nc) obj;
                            String action = eventKey.getAction();
                            if (action != null) {
                                switch (action.hashCode()) {
                                    case -906224877:
                                        if (action.equals("seekTo") && (custom = eventKey.getCustom()) != null && custom.length() != 0) {
                                            interfaceC0399nc2.seekTo(Double.parseDouble(eventKey.getCustom()));
                                        }
                                        break;
                                    case 3443508:
                                        if (action.equals("play")) {
                                            interfaceC0399nc2.play();
                                        }
                                        break;
                                    case 3540994:
                                        if (action.equals("stop")) {
                                            interfaceC0399nc2.stop();
                                        }
                                        break;
                                    case 106440182:
                                        if (action.equals("pause")) {
                                            interfaceC0399nc2.pause();
                                        }
                                        break;
                                    case 109641799:
                                        if (action.equals("speed") && (custom2 = eventKey.getCustom()) != null && custom2.length() != 0) {
                                            interfaceC0399nc2.setSpeed(Float.parseFloat(eventKey.getCustom()));
                                        }
                                        break;
                                }
                            }
                        }
                    }
                } else if (Intrinsics.areEqual(eventKey.getEventType(), "notify") && eventKey.getAction() != null && (iLinkProxy = animator.getILinkProxy()) != null) {
                    String key2 = eventKey.getAction();
                    String custom3 = eventKey.getCustom();
                    Intrinsics.checkNotNullParameter(key2, "key");
                    List list = (List) ((Map) ((C0667x1) iLinkProxy).d).get(key2);
                    if (list != null) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            ((Function1) it.next()).invoke(custom3 == null ? "" : custom3);
                        }
                    }
                }
            }
        }
        this.c = this.b;
    }

    public final void c(double d, boolean z) {
        float f = this.b;
        float f2 = (float) d;
        if (f != f2 || z || f == 0.0f) {
            this.b = f2;
            if (f2 == 0.0f) {
                b(true);
            } else {
                b(z);
            }
        }
    }
}
