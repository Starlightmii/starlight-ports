package com.oplus.systemui.plugins.r8;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.BlendMode;
import android.graphics.Paint;
import android.graphics.Shader;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.Editable;
import android.text.Selection;
import android.text.TextPaint;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.Xml;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AbsSeekBar;
import android.widget.EditText;
import androidx.appcompat.widget.AppCompatTextView;
import com.coe.expr.ExpressionException;
import com.coe.expr.internal.TokenType;
import com.oplus.drs.statistics.comm.sender.SendResult$Code;
import com.oplus.seedling.sdk.seedling.SeedlingUIData;
import com.oplus.vfxsdk.common.AnimLine;
import com.oplus.vfxsdk.common.Animator;
import com.oplus.vfxsdk.common.UniformType;
import com.oplus.vfxsdk.naive.coe.engine.BaseRenderer;
import java.io.EOFException;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.MathContext;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SpreadBuilder;
import kotlin.text.Typography;
import okio.ByteString;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.x1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0667x1 implements InterfaceC0622vc, X1, Qa, InterfaceC0260ic, InterfaceC0132dn {
    public static final int[] e = {R.attr.indeterminateDrawable, R.attr.progressDrawable};
    public static C0667x1 f;
    public final /* synthetic */ int b;
    public Object c;
    public Object d;

    public /* synthetic */ C0667x1(int i, Object obj, Object obj2) {
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    public static String e(Class cls) {
        int modifiers = cls.getModifiers();
        if (Modifier.isInterface(modifiers)) {
            return "Interfaces can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Interface name: ".concat(cls.getName());
        }
        if (Modifier.isAbstract(modifiers)) {
            return "Abstract classes can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Class name: ".concat(cls.getName());
        }
        return null;
    }

    public static boolean h(Editable editable, KeyEvent keyEvent, boolean z) {
        Io[] ioArr;
        if (KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (ioArr = (Io[]) editable.getSpans(selectionStart, selectionEnd, Io.class)) != null && ioArr.length > 0) {
                for (Io io : ioArr) {
                    int spanStart = editable.getSpanStart(io);
                    int spanEnd = editable.getSpanEnd(io);
                    if ((z && spanStart == selectionStart) || ((!z && spanEnd == selectionStart) || (selectionStart > spanStart && selectionStart < spanEnd))) {
                        editable.delete(spanStart, spanEnd);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003a A[Catch: IOException -> 0x007d, TryCatch #1 {IOException -> 0x007d, blocks: (B:2:0x0000, B:3:0x000a, B:5:0x000d, B:7:0x001e, B:9:0x0026, B:21:0x0046, B:19:0x003a, B:20:0x003d, B:23:0x004b, B:24:0x004e, B:25:0x0056, B:26:0x005c, B:28:0x0065, B:29:0x006a, B:30:0x006b), top: B:37:0x0000, inners: #0 }] */
    public static C0667x1 s(String... strArr) {
        String str;
        try {
            ByteString[] byteStringArr = new ByteString[strArr.length];
            okio.a aVar = new okio.a();
            for (int i = 0; i < strArr.length; i++) {
                String str2 = strArr[i];
                String[] strArr2 = com.airbnb.lottie.parser.moshi.a.f;
                aVar.F(34);
                int length = str2.length();
                int i2 = 0;
                for (int i3 = 0; i3 < length; i3++) {
                    char cCharAt = str2.charAt(i3);
                    if (cCharAt < 128) {
                        str = strArr2[cCharAt];
                        if (str != null) {
                            if (i2 < i3) {
                                aVar.H(i2, i3, str2);
                            }
                            aVar.H(0, str.length(), str);
                            i2 = i3 + 1;
                        }
                    } else {
                        if (cCharAt == 8232) {
                            str = "\\u2028";
                        } else if (cCharAt == 8233) {
                            str = "\\u2029";
                        }
                        if (i2 < i3) {
                            aVar.H(i2, i3, str2);
                        }
                        aVar.H(0, str.length(), str);
                        i2 = i3 + 1;
                    }
                }
                if (i2 < length) {
                    aVar.H(i2, length, str2);
                }
                aVar.F(34);
                aVar.p();
                try {
                    byteStringArr[i] = new ByteString(aVar.A(aVar.c));
                } catch (EOFException e2) {
                    throw new AssertionError(e2);
                }
            }
            return new C0667x1(14, (String[]) strArr.clone(), Fh.b(byteStringArr));
        } catch (IOException e3) {
            throw new AssertionError(e3);
        }
    }

    public void A(boolean z) {
        L9 l9 = (L9) ((C0667x1) ((Vg) this.d).c).d;
        if (l9.d != z) {
            if (l9.c != null) {
                C0675x9 c0675x9A = C0675x9.a();
                K9 k9 = l9.c;
                c0675x9A.getClass();
                AbstractC0510rc.e(k9, "initCallback cannot be null");
                ReentrantReadWriteLock reentrantReadWriteLock = c0675x9A.a;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    c0675x9A.b.remove(k9);
                    reentrantReadWriteLock.writeLock().unlock();
                } catch (Throwable th) {
                    reentrantReadWriteLock.writeLock().unlock();
                    throw th;
                }
            }
            l9.d = z;
            if (z) {
                L9.a(l9.b, C0675x9.a().b());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Drawable B(Drawable drawable, boolean z) {
        if (drawable instanceof br) {
            ((cr) ((br) drawable)).getClass();
        } else {
            if (drawable instanceof LayerDrawable) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                int numberOfLayers = layerDrawable.getNumberOfLayers();
                Drawable[] drawableArr = new Drawable[numberOfLayers];
                for (int i = 0; i < numberOfLayers; i++) {
                    int id = layerDrawable.getId(i);
                    drawableArr[i] = B(layerDrawable.getDrawable(i), id == 16908301 || id == 16908303);
                }
                LayerDrawable layerDrawable2 = new LayerDrawable(drawableArr);
                for (int i2 = 0; i2 < numberOfLayers; i2++) {
                    layerDrawable2.setId(i2, layerDrawable.getId(i2));
                    layerDrawable2.setLayerGravity(i2, layerDrawable.getLayerGravity(i2));
                    layerDrawable2.setLayerWidth(i2, layerDrawable.getLayerWidth(i2));
                    layerDrawable2.setLayerHeight(i2, layerDrawable.getLayerHeight(i2));
                    layerDrawable2.setLayerInsetLeft(i2, layerDrawable.getLayerInsetLeft(i2));
                    layerDrawable2.setLayerInsetRight(i2, layerDrawable.getLayerInsetRight(i2));
                    layerDrawable2.setLayerInsetTop(i2, layerDrawable.getLayerInsetTop(i2));
                    layerDrawable2.setLayerInsetBottom(i2, layerDrawable.getLayerInsetBottom(i2));
                    layerDrawable2.setLayerInsetStart(i2, layerDrawable.getLayerInsetStart(i2));
                    layerDrawable2.setLayerInsetEnd(i2, layerDrawable.getLayerInsetEnd(i2));
                }
                return layerDrawable2;
            }
            if (drawable instanceof BitmapDrawable) {
                BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
                Bitmap bitmap = bitmapDrawable.getBitmap();
                if (((Bitmap) this.d) == null) {
                    this.d = bitmap;
                }
                ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f}, null, null));
                shapeDrawable.getPaint().setShader(new BitmapShader(bitmap, Shader.TileMode.REPEAT, Shader.TileMode.CLAMP));
                shapeDrawable.getPaint().setColorFilter(bitmapDrawable.getPaint().getColorFilter());
                return z ? new ClipDrawable(shapeDrawable, 3, 1) : shapeDrawable;
            }
        }
        return drawable;
    }

    @Override // com.oplus.systemui.plugins.r8.X1
    public void a(int i) {
        super/*android.widget.TextView*/.setLastBaselineToBottomHeight(i);
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0132dn
    public void b(InterfaceC0104cn interfaceC0104cn) {
        Object[] objArr = (Object[]) this.d;
        if (objArr == null) {
            return;
        }
        int length = objArr.length;
        int i = 0;
        while (i < length) {
            Object obj = objArr[i];
            i++;
            if (obj == null) {
                interfaceC0104cn.n(i);
            } else if (obj instanceof byte[]) {
                interfaceC0104cn.v(i, (byte[]) obj);
            } else if (obj instanceof Float) {
                interfaceC0104cn.j(((Float) obj).floatValue(), i);
            } else if (obj instanceof Double) {
                interfaceC0104cn.j(((Double) obj).doubleValue(), i);
            } else if (obj instanceof Long) {
                interfaceC0104cn.s(i, ((Long) obj).longValue());
            } else if (obj instanceof Integer) {
                interfaceC0104cn.s(i, ((Integer) obj).intValue());
            } else if (obj instanceof Short) {
                interfaceC0104cn.s(i, ((Short) obj).shortValue());
            } else if (obj instanceof Byte) {
                interfaceC0104cn.s(i, ((Byte) obj).byteValue());
            } else if (obj instanceof String) {
                interfaceC0104cn.h(i, (String) obj);
            } else {
                if (!(obj instanceof Boolean)) {
                    throw new IllegalArgumentException("Cannot bind " + obj + " at index " + i + " Supported types: null, byte[], float, double, long, int, short, byte, string");
                }
                interfaceC0104cn.s(i, ((Boolean) obj).booleanValue() ? 1L : 0L);
            }
        }
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0622vc
    public void c(C0142e6 c0142e6, String str, Float f2, int i) {
        switch (this.b) {
            case 1:
                AbstractC0594uc.J(this, str, f2);
                break;
            default:
                AbstractC0594uc.J(this, str, f2);
                break;
        }
    }

    @Override // com.oplus.systemui.plugins.r8.X1
    public void d(int i) {
        super/*android.widget.TextView*/.setFirstBaselineToTopHeight(i);
    }

    public boolean equals(Object obj) {
        switch (this.b) {
            case 18:
                if (!(obj instanceof Kh)) {
                    return false;
                }
                ((Kh) obj).getClass();
                if (((String) this.c) != null) {
                    throw null;
                }
                if (((String) this.d) == null) {
                    return true;
                }
                throw null;
            default:
                return super.equals(obj);
        }
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0622vc
    public void f(Object value, String key) {
        switch (this.b) {
            case 1:
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(value, "value");
                ((C0142e6) this.c).a(((AnimLine) this.d).getIndex(), value);
                break;
            default:
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(value, "value");
                UniformType uniformType = ((C0142e6) this.c).b;
                UniformType uniformType2 = UniformType.b;
                com.oplus.vfxsdk.rsview.a aVar = (com.oplus.vfxsdk.rsview.a) this.d;
                if (uniformType == uniformType2 || uniformType == UniformType.c || uniformType == UniformType.d || uniformType == UniformType.e) {
                    SpreadBuilder spreadBuilder = new SpreadBuilder(2);
                    spreadBuilder.add(Boolean.TRUE);
                    float[] fArr = (float[]) value;
                    ArrayList arrayList = new ArrayList(fArr.length);
                    for (float f2 : fArr) {
                        Intrinsics.checkNotNull(Float.valueOf(f2), "null cannot be cast to non-null type kotlin.Any");
                        arrayList.add(Float.valueOf(f2));
                    }
                    spreadBuilder.addSpread(arrayList.toArray(new Object[0]));
                    aVar.j(key, spreadBuilder.toArray(new Object[spreadBuilder.size()]));
                } else {
                    aVar.j(key, Boolean.TRUE, value);
                }
                break;
        }
    }

    public void g(String name, String expression) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(expression, "expression");
        AbstractC0397na expr = y(expression);
        C0222h2 c0222h2 = (C0222h2) this.c;
        c0222h2.getClass();
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(expr, "expr");
        String lowerCase = name.toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase()");
        Intrinsics.checkNotNullParameter(expr, "expr");
        BigDecimal bigDecimalA = expr.a(c0222h2);
        LinkedHashMap linkedHashMap = (LinkedHashMap) c0222h2.c;
        Pair pair = new Pair(lowerCase, bigDecimalA);
        linkedHashMap.put(pair.c(), pair.d());
    }

    public int hashCode() {
        switch (this.b) {
            case 18:
                String str = (String) this.c;
                int iHashCode = str == null ? 0 : str.hashCode();
                String str2 = (String) this.d;
                return iHashCode ^ (str2 != null ? str2.hashCode() : 0);
            default:
                return super.hashCode();
        }
    }

    /* JADX WARN: Code duplicated, block: B:57:0x012b  */
    public InterfaceC0348lh i(Go go) {
        InterfaceC0348lh c0248i0;
        String str;
        InterfaceC0348lh h7;
        Map map = (Map) this.c;
        Type type = go.b;
        if (map.get(type) != null) {
            throw new ClassCastException();
        }
        Class cls = go.a;
        if (map.get(cls) != null) {
            throw new ClassCastException();
        }
        P3 p3 = null;
        if (EnumSet.class.isAssignableFrom(cls)) {
            c0248i0 = new Wg(8, type);
        } else {
            c0248i0 = cls == EnumMap.class ? new C0248i0(6, type) : null;
        }
        if (c0248i0 != null) {
            return c0248i0;
        }
        Hc.l((List) this.d);
        if (Modifier.isAbstract(cls.getModifiers())) {
            h7 = null;
        } else {
            try {
                Constructor declaredConstructor = cls.getDeclaredConstructor(null);
                AbstractC0510rc abstractC0510rc = AbstractC0601uj.a;
                try {
                    declaredConstructor.setAccessible(true);
                    str = null;
                } catch (Exception e2) {
                    str = "Failed making constructor '" + AbstractC0601uj.b(declaredConstructor) + "' accessible; either increase its visibility or write a custom InstanceCreator or TypeAdapter for its declaring type: " + e2.getMessage();
                }
                h7 = str != null ? new H7(str, 1) : new Wg(9, declaredConstructor);
            } catch (NoSuchMethodException unused) {
                h7 = null;
            }
        }
        if (h7 != null) {
            return h7;
        }
        if (Collection.class.isAssignableFrom(cls)) {
            if (SortedSet.class.isAssignableFrom(cls)) {
                p3 = new P3(21);
            } else if (Set.class.isAssignableFrom(cls)) {
                p3 = new P3(22);
            } else {
                p3 = Queue.class.isAssignableFrom(cls) ? new P3(23) : new P3(24);
            }
        } else if (Map.class.isAssignableFrom(cls)) {
            if (ConcurrentNavigableMap.class.isAssignableFrom(cls)) {
                p3 = new P3(25);
            } else if (ConcurrentMap.class.isAssignableFrom(cls)) {
                p3 = new P3(26);
            } else if (SortedMap.class.isAssignableFrom(cls)) {
                p3 = new P3(27);
            } else if (type instanceof ParameterizedType) {
                Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
                Objects.requireNonNull(type2);
                Type typeA = com.google.gson.internal.a.a(type2);
                Class clsE = com.google.gson.internal.a.e(typeA);
                typeA.hashCode();
                if (String.class.isAssignableFrom(clsE)) {
                    p3 = new P3(29);
                } else {
                    p3 = new P3(28);
                }
            } else {
                p3 = new P3(29);
            }
        }
        if (p3 != null) {
            return p3;
        }
        String strE = e(cls);
        return strE != null ? new H7(strE, 0) : new C0248i0(5, cls);
    }

    public KeyListener j(KeyListener keyListener) {
        if (keyListener instanceof NumberKeyListener) {
            return keyListener;
        }
        ((C0667x1) ((Vg) this.d).c).getClass();
        if (keyListener instanceof F9) {
            return keyListener;
        }
        if (keyListener == null) {
            return null;
        }
        return keyListener instanceof NumberKeyListener ? keyListener : new F9(keyListener);
    }

    public Object k(Af af) {
        return (Yl) this.d;
    }

    @Override // com.oplus.systemui.plugins.r8.Qa
    public Object l(Ra ra, Continuation continuation) {
        Object objL = ((kotlinx.coroutines.flow.internal.c) this.c).l(new kotlinx.coroutines.flow.f(new Ref.BooleanRef(), ra, (Function2) this.d), continuation);
        return objL == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL : Unit.a;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0132dn
    public String m() {
        return (String) this.c;
    }

    public Object p(float f2, float f3, Object obj, Object obj2, float f4, float f5, float f6) {
        Af af = (Af) this.c;
        af.a = f2;
        af.b = f3;
        af.c = obj;
        af.d = obj2;
        af.e = f4;
        af.f = f5;
        af.g = f6;
        return k(af);
    }

    public boolean q(CharSequence charSequence, int i, int i2, G9 g9) {
        if (g9.c == 0) {
            C0590u8 c0590u8 = (C0590u8) this.d;
            Bg bgB = g9.b();
            int iA = bgB.a(8);
            if (iA != 0) {
                ((ByteBuffer) bgB.e).getShort(iA + bgB.b);
            }
            c0590u8.getClass();
            ThreadLocal threadLocal = C0590u8.b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i < i2) {
                sb.append(charSequence.charAt(i));
                i++;
            }
            TextPaint textPaint = c0590u8.a;
            String string = sb.toString();
            int i3 = Jh.a;
            g9.c = Hh.a(textPaint, string) ? 2 : 1;
        }
        return g9.c == 2;
    }

    public void r(AttributeSet attributeSet, int i) {
        switch (this.b) {
            case 0:
                AbsSeekBar absSeekBar = (AbsSeekBar) this.c;
                C0222h2 c0222h2L = C0222h2.l(absSeekBar.getContext(), attributeSet, e, i);
                Drawable drawableH = c0222h2L.h(0);
                if (drawableH != null) {
                    if (drawableH instanceof AnimationDrawable) {
                        AnimationDrawable animationDrawable = (AnimationDrawable) drawableH;
                        int numberOfFrames = animationDrawable.getNumberOfFrames();
                        AnimationDrawable animationDrawable2 = new AnimationDrawable();
                        animationDrawable2.setOneShot(animationDrawable.isOneShot());
                        for (int i2 = 0; i2 < numberOfFrames; i2++) {
                            Drawable drawableB = B(animationDrawable.getFrame(i2), true);
                            drawableB.setLevel(10000);
                            animationDrawable2.addFrame(drawableB, animationDrawable.getDuration(i2));
                        }
                        animationDrawable2.setLevel(10000);
                        drawableH = animationDrawable2;
                    }
                    absSeekBar.setIndeterminateDrawable(drawableH);
                }
                Drawable drawableH2 = c0222h2L.h(1);
                if (drawableH2 != null) {
                    absSeekBar.setProgressDrawable(B(drawableH2, false));
                }
                c0222h2L.n();
                return;
            default:
                TypedArray typedArrayObtainStyledAttributes = ((EditText) this.c).getContext().obtainStyledAttributes(attributeSet, AbstractC0239hj.i, i, 0);
                try {
                    boolean z = true;
                    if (typedArrayObtainStyledAttributes.hasValue(14)) {
                        z = typedArrayObtainStyledAttributes.getBoolean(14, true);
                        break;
                    }
                    typedArrayObtainStyledAttributes.recycle();
                    A(z);
                    return;
                } catch (Throwable th) {
                    typedArrayObtainStyledAttributes.recycle();
                    throw th;
                }
        }
    }

    public C9 t(InputConnection inputConnection, EditorInfo editorInfo) {
        Vg vg = (Vg) this.d;
        if (inputConnection == null) {
            vg.getClass();
            inputConnection = null;
        } else {
            C0667x1 c0667x1 = (C0667x1) vg.c;
            c0667x1.getClass();
            if (!(inputConnection instanceof C9)) {
                inputConnection = new C9((EditText) c0667x1.c, inputConnection, editorInfo);
            }
        }
        return (C9) inputConnection;
    }

    public String toString() {
        switch (this.b) {
            case 9:
                return ((Map) this.c).toString();
            case 18:
                StringBuilder sb = new StringBuilder("Pair{");
                sb.append(this.c);
                sb.append(" ");
                sb.append(this.d);
                sb.append("}");
                return sb.toString();
            case 21:
                return "SendResult{code=" + ((SendResult$Code) this.c) + ", msg=" + ((String) this.d) + '}';
            default:
                return super.toString();
        }
    }

    public void u(AbstractC0387n0 abstractC0387n0) {
        R7 r7 = (R7) this.c;
        ((ActionMode.Callback) r7.b).onDestroyActionMode(r7.e(abstractC0387n0));
        LayoutInflaterFactory2C0332l1 layoutInflaterFactory2C0332l1 = (LayoutInflaterFactory2C0332l1) this.d;
        if (layoutInflaterFactory2C0332l1.p != null) {
            layoutInflaterFactory2C0332l1.g.getDecorView().removeCallbacks(layoutInflaterFactory2C0332l1.q);
        }
        if (layoutInflaterFactory2C0332l1.o != null) {
            C0524rq c0524rq = layoutInflaterFactory2C0332l1.r;
            if (c0524rq != null) {
                c0524rq.b();
            }
            C0524rq c0524rqA = Yp.a(layoutInflaterFactory2C0332l1.o);
            c0524rqA.a(0.0f);
            layoutInflaterFactory2C0332l1.r = c0524rqA;
            c0524rqA.d(new C0082c1(2, this));
        }
        layoutInflaterFactory2C0332l1.n = null;
        ViewGroup viewGroup = layoutInflaterFactory2C0332l1.u;
        WeakHashMap weakHashMap = Yp.a;
        Op.c(viewGroup);
        layoutInflaterFactory2C0332l1.y();
    }

    public boolean w(AbstractC0387n0 abstractC0387n0, MenuC0069bg menuC0069bg) {
        ViewGroup viewGroup = ((LayoutInflaterFactory2C0332l1) this.d).u;
        WeakHashMap weakHashMap = Yp.a;
        Op.c(viewGroup);
        R7 r7 = (R7) this.c;
        Vm vmE = r7.e(abstractC0387n0);
        Xl xl = (Xl) r7.d;
        Menu menuC0682xg = (Menu) xl.get(menuC0069bg);
        if (menuC0682xg == null) {
            menuC0682xg = new MenuC0682xg((Context) r7.a, menuC0069bg);
            xl.put(menuC0069bg, menuC0682xg);
        }
        return ((ActionMode.Callback) r7.b).onPrepareActionMode(vmE, menuC0682xg);
    }

    public void x(C0147eb c0147eb) {
        int i = c0147eb.b;
        Handler handler = (Handler) this.d;
        Vg vg = (Vg) this.c;
        if (i != 0) {
            handler.post(new M2(vg, i));
        } else {
            handler.post(new RunnableC0192g0(1, vg, c0147eb.a, false));
        }
    }

    public AbstractC0397na y(String str) {
        C0435ok c0435ok = new C0435ok(str, (MathContext) ((C0222h2) this.c).b);
        while (true) {
            int i = c0435ok.c;
            String str2 = (String) c0435ok.d;
            if (i >= str2.length()) {
                ArrayList arrayList = (ArrayList) c0435ok.f;
                TokenType tokenType = TokenType.w;
                arrayList.add(new Jn(tokenType, "", null));
                C0071bi c0071bi = new C0071bi(arrayList);
                AbstractC0397na abstractC0397naC = c0071bi.c();
                if (((Jn) arrayList.get(c0071bi.b)).a == tokenType) {
                    return abstractC0397naC;
                }
                throw new ExpressionException("Expected end of expression, found '" + ((Jn) arrayList.get(c0071bi.b)).b + '\'');
            }
            c0435ok.b = c0435ok.c;
            char c = c0435ok.c();
            if (c != ' ' && c != '\r' && c != '\t') {
                if (c == '+') {
                    c0435ok.b(TokenType.b, null);
                } else if (c == '-') {
                    c0435ok.b(TokenType.c, null);
                } else if (c == '*') {
                    c0435ok.b(TokenType.d, null);
                } else if (c == '/') {
                    c0435ok.b(TokenType.e, null);
                } else if (c == '%') {
                    c0435ok.b(TokenType.f, null);
                } else if (c == '^') {
                    c0435ok.b(TokenType.g, null);
                } else if (c == 8730) {
                    c0435ok.b(TokenType.h, null);
                } else if (c == '=') {
                    c0435ok.b(c0435ok.f('=') ? TokenType.j : TokenType.i, null);
                } else if (c == '!') {
                    if (!c0435ok.f('=')) {
                        AbstractC0594uc.a(c);
                        throw null;
                    }
                    c0435ok.b(TokenType.k, null);
                } else if (c == '>') {
                    c0435ok.b(c0435ok.f('=') ? TokenType.m : TokenType.l, null);
                } else if (c == '<') {
                    c0435ok.b(c0435ok.f('=') ? TokenType.o : TokenType.n, null);
                } else if (c == '|') {
                    if (!c0435ok.f('|')) {
                        AbstractC0594uc.a(c);
                        throw null;
                    }
                    c0435ok.b(TokenType.p, null);
                } else if (c == '&') {
                    if (!c0435ok.f(Typography.amp)) {
                        AbstractC0594uc.a(c);
                        throw null;
                    }
                    c0435ok.b(TokenType.q, null);
                } else if (c == ',') {
                    c0435ok.b(TokenType.r, null);
                } else if (c == '(') {
                    c0435ok.b(TokenType.s, null);
                } else if (c == ')') {
                    c0435ok.b(TokenType.t, null);
                } else if (C0435ok.d(c)) {
                    while (C0435ok.d(c0435ok.g())) {
                        c0435ok.c();
                    }
                    char cG = c0435ok.g();
                    int i2 = c0435ok.c;
                    if (C0435ok.e(cG, i2 > 0 ? str2.charAt(i2 - 1) : (char) 0, c0435ok.c + 1 >= str2.length() ? (char) 0 : str2.charAt(c0435ok.c + 1))) {
                        c0435ok.c();
                        while (true) {
                            char cG2 = c0435ok.g();
                            int i3 = c0435ok.c;
                            if (!C0435ok.e(cG2, i3 > 0 ? str2.charAt(i3 - 1) : (char) 0, c0435ok.c + 1 >= str2.length() ? (char) 0 : str2.charAt(c0435ok.c + 1))) {
                                break;
                            }
                            c0435ok.c();
                        }
                    }
                    String strSubstring = str2.substring(c0435ok.b, c0435ok.c);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                    c0435ok.b(TokenType.u, new BigDecimal(strSubstring, (MathContext) c0435ok.e));
                } else {
                    if (('a' > c || c >= '{') && (('A' > c || c >= '[') && c != '_')) {
                        AbstractC0594uc.a(c);
                        throw null;
                    }
                    while (true) {
                        char cG3 = c0435ok.g();
                        if (('a' > cG3 || cG3 >= '{') && !(('A' <= cG3 && cG3 < '[') || cG3 == '_' || C0435ok.d(cG3))) {
                            break;
                        }
                        c0435ok.c();
                    }
                    c0435ok.b(TokenType.v, null);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:60:0x00ed  */
    public void z(Context context, XmlResourceParser xmlResourceParser) {
        D7 d7 = new D7();
        int attributeCount = xmlResourceParser.getAttributeCount();
        for (int i = 0; i < attributeCount; i++) {
            if ("id".equals(xmlResourceParser.getAttributeName(i))) {
                String attributeValue = xmlResourceParser.getAttributeValue(i);
                int identifier = attributeValue.contains("/") ? context.getResources().getIdentifier(attributeValue.substring(attributeValue.indexOf(47) + 1), "id", context.getPackageName()) : -1;
                if (identifier == -1) {
                    if (attributeValue.length() > 1) {
                        identifier = Integer.parseInt(attributeValue.substring(1));
                    } else {
                        Log.e("ConstraintLayoutStates", "error in parsing id");
                    }
                }
                try {
                    int eventType = xmlResourceParser.getEventType();
                    C0701y7 c0701y7K = null;
                    while (eventType != 1) {
                        if (eventType == 0) {
                            xmlResourceParser.getName();
                        } else if (eventType == 2) {
                            switch (xmlResourceParser.getName()) {
                                case "Constraint":
                                    c0701y7K = D7.k(context, Xml.asAttributeSet(xmlResourceParser));
                                    break;
                                case "Guideline":
                                    c0701y7K = D7.k(context, Xml.asAttributeSet(xmlResourceParser));
                                    c0701y7K.d.a = true;
                                    break;
                                case "Barrier":
                                    c0701y7K = D7.k(context, Xml.asAttributeSet(xmlResourceParser));
                                    c0701y7K.d.c0 = 1;
                                    break;
                                case "PropertySet":
                                    if (c0701y7K == null) {
                                        throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                    }
                                    c0701y7K.b.a(context, Xml.asAttributeSet(xmlResourceParser));
                                    break;
                                    break;
                                case "Transform":
                                    if (c0701y7K == null) {
                                        throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                    }
                                    c0701y7K.e.a(context, Xml.asAttributeSet(xmlResourceParser));
                                    break;
                                    break;
                                case "Layout":
                                    if (c0701y7K == null) {
                                        throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                    }
                                    c0701y7K.d.a(context, Xml.asAttributeSet(xmlResourceParser));
                                    break;
                                    break;
                                case "Motion":
                                    if (c0701y7K == null) {
                                        throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                    }
                                    c0701y7K.c.a(context, Xml.asAttributeSet(xmlResourceParser));
                                    break;
                                    break;
                                case "CustomAttribute":
                                    if (c0701y7K == null) {
                                        throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                    }
                                    C0505r7.a(context, xmlResourceParser, c0701y7K.f);
                                    break;
                                    break;
                            }
                        } else if (eventType != 3) {
                            continue;
                        } else {
                            String name = xmlResourceParser.getName();
                            if ("ConstraintSet".equals(name)) {
                                ((SparseArray) this.d).put(identifier, d7);
                                return;
                            } else if (name.equalsIgnoreCase("Constraint")) {
                                d7.c.put(Integer.valueOf(c0701y7K.a), c0701y7K);
                                c0701y7K = null;
                            }
                        }
                        eventType = xmlResourceParser.next();
                    }
                } catch (IOException e2) {
                    e2.printStackTrace();
                } catch (XmlPullParserException e3) {
                    e3.printStackTrace();
                }
                ((SparseArray) this.d).put(identifier, d7);
                return;
            }
        }
    }

    public /* synthetic */ C0667x1(int i, boolean z) {
        this.b = i;
    }

    public C0667x1(Yl yl) {
        this.b = 16;
        this.c = new Af();
        this.d = yl;
    }

    public C0667x1(AbsSeekBar absSeekBar) {
        this.b = 0;
        this.c = absSeekBar;
    }

    public C0667x1(EditText editText, int i) {
        this.b = i;
        switch (i) {
            case 10:
                this.c = editText;
                L9 l9 = new L9(editText);
                this.d = l9;
                editText.addTextChangedListener(l9);
                if (B9.b == null) {
                    synchronized (B9.a) {
                        try {
                            if (B9.b == null) {
                                B9 b9 = new B9();
                                try {
                                    B9.c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, B9.class.getClassLoader());
                                    break;
                                } catch (Throwable unused) {
                                }
                                B9.b = b9;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                }
                editText.setEditableFactory(B9.b);
                return;
            default:
                this.c = editText;
                this.d = new Vg(editText);
                return;
        }
    }

    public C0667x1(int i) {
        this.b = i;
        switch (i) {
            case 7:
                C0394n7 c0394n7 = new C0394n7();
                this.c = c0394n7;
                Paint paint = new Paint(1);
                paint.setShader(c0394n7.a);
                paint.setBlendMode(BlendMode.SCREEN);
                this.d = paint;
                break;
            case SeedlingUIData.REMIND_LEVEL_STRONG_LONG /* 12 */:
                C0222h2 c0222h2 = new C0222h2();
                this.c = c0222h2;
                this.d = new HashMap();
                Intrinsics.checkNotNullParameter("pi", "name");
                g("pi", String.valueOf(3.141592653589793d));
                Intrinsics.checkNotNullParameter("e", "name");
                g("e", String.valueOf(2.718281828459045d));
                c0222h2.a("abs", new C0425oa(10));
                c0222h2.a("acos", new C0425oa(21));
                c0222h2.a("acosh", new C0425oa(24));
                c0222h2.a("asin", new C0425oa(25));
                c0222h2.a("asinh", new C0425oa(26));
                c0222h2.a("atan", new C0425oa(27));
                c0222h2.a("atanh", new C0425oa(28));
                c0222h2.a("cbrt", new C0481qa(1));
                c0222h2.a("ceil", new C0481qa(0));
                c0222h2.a("cos", new C0425oa(0));
                c0222h2.a("cosh", new C0425oa(1));
                c0222h2.a("exp", new C0425oa(2));
                c0222h2.a("expm1", new C0425oa(3));
                c0222h2.a("floor", new C0425oa(4));
                c0222h2.a("ln", new C0425oa(5));
                c0222h2.a("log10", new C0425oa(6));
                c0222h2.a("log2", new C0425oa(7));
                c0222h2.a("log1p", new C0425oa(8));
                c0222h2.a("not", new C0425oa(9));
                c0222h2.a("round", new C0425oa(11));
                c0222h2.a("sign", new C0425oa(12));
                c0222h2.a("sin", new C0425oa(13));
                c0222h2.a("sinh", new C0425oa(14));
                c0222h2.a("sqrt", new C0425oa(15));
                c0222h2.a("tan", new C0425oa(16));
                c0222h2.a("tanh", new C0425oa(17));
                c0222h2.a("trunc", new C0425oa(18));
                c0222h2.a("sum", new C0425oa(19));
                c0222h2.a("min", new C0425oa(20));
                c0222h2.a("max", new C0425oa(22));
                c0222h2.a("if", new C0425oa(23));
                c0222h2.a("random", new C0453pa(this));
                break;
            case 16:
                this.c = new Af();
                this.d = null;
                break;
            case 17:
                this.c = new defpackage.c();
                this.d = new defpackage.c();
                break;
            default:
                HandlerThread handlerThread = new HandlerThread("COUIAudioWorkHandler", -16);
                this.c = handlerThread;
                handlerThread.start();
                break;
        }
    }

    public C0667x1(CopyOnWriteArrayList layers, HashMap playMap, Map notifiers) {
        this.b = 15;
        Intrinsics.checkNotNullParameter(layers, "layers");
        Intrinsics.checkNotNullParameter(playMap, "playMap");
        Intrinsics.checkNotNullParameter(notifiers, "notifiers");
        this.c = playMap;
        this.d = notifiers;
        Iterator it = layers.iterator();
        while (it.hasNext()) {
            HashMap<String, Animator> animators = ((BaseRenderer) it.next()).getAnimators();
            if (animators != null) {
                for (Map.Entry<String, Animator> entry : animators.entrySet()) {
                    ((HashMap) this.c).put(Integer.valueOf(entry.getValue().getData().getId()), entry.getValue());
                }
            }
        }
    }

    public C0667x1(R7 r7, C0730z8 c0730z8, C0590u8 c0590u8) {
        this.b = 11;
        this.c = r7;
        this.d = c0590u8;
    }

    public C0667x1(com.oplus.systemui.livealert.seedling.origin.x xVar) {
        this.b = 19;
        this.d = new ArrayDeque();
        this.c = xVar;
        int i = AbstractC0557t3.a;
        AbstractC0488qh.a(new com.oplus.systemui.livealert.seedling.origin.x(13, this));
    }

    public C0667x1(AppCompatTextView appCompatTextView) {
        this.b = 4;
        this.d = appCompatTextView;
        this.b = 4;
        this.c = appCompatTextView;
    }

    public C0667x1(LayoutInflaterFactory2C0332l1 layoutInflaterFactory2C0332l1, R7 r7) {
        this.b = 2;
        this.d = layoutInflaterFactory2C0332l1;
        this.c = r7;
    }
}
