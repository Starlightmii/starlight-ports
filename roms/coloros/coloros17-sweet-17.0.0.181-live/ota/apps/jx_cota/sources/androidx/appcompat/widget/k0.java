package androidx.appcompat.widget;

import android.R;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Shader;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AbsSeekBar;
import android.widget.EditText;
import androidx.appcompat.R$styleable;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes.dex */
public class k0 {
    public static final int[] d = {R.attr.indeterminateDrawable, R.attr.progressDrawable};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f777a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f778b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f779c;

    public k0(AbsSeekBar absSeekBar) {
        this.f778b = absSeekBar;
    }

    public KeyListener a(KeyListener keyListener) {
        if (keyListener instanceof NumberKeyListener) {
            return keyListener;
        }
        ((r8.y) ((n1.c) this.f779c).f7222b).getClass();
        if (keyListener instanceof s0.e) {
            return keyListener;
        }
        if (keyListener == null) {
            return null;
        }
        return keyListener instanceof NumberKeyListener ? keyListener : new s0.e(keyListener);
    }

    public void b(AttributeSet attributeSet, int i7) {
        switch (this.f777a) {
            case 0:
                AbsSeekBar absSeekBar = (AbsSeekBar) this.f778b;
                l3 l3VarF = l3.f(absSeekBar.getContext(), attributeSet, d, i7, 0);
                Drawable drawableC = l3VarF.c(0);
                if (drawableC != null) {
                    if (drawableC instanceof AnimationDrawable) {
                        AnimationDrawable animationDrawable = (AnimationDrawable) drawableC;
                        int numberOfFrames = animationDrawable.getNumberOfFrames();
                        AnimationDrawable animationDrawable2 = new AnimationDrawable();
                        animationDrawable2.setOneShot(animationDrawable.isOneShot());
                        for (int i10 = 0; i10 < numberOfFrames; i10++) {
                            Drawable drawableE = e(animationDrawable.getFrame(i10), true);
                            drawableE.setLevel(10000);
                            animationDrawable2.addFrame(drawableE, animationDrawable.getDuration(i10));
                        }
                        animationDrawable2.setLevel(10000);
                        drawableC = animationDrawable2;
                    }
                    absSeekBar.setIndeterminateDrawable(drawableC);
                }
                Drawable drawableC2 = l3VarF.c(1);
                if (drawableC2 != null) {
                    absSeekBar.setProgressDrawable(e(drawableC2, false));
                }
                l3VarF.g();
                return;
            default:
                TypedArray typedArrayObtainStyledAttributes = ((EditText) this.f778b).getContext().obtainStyledAttributes(attributeSet, R$styleable.AppCompatTextView, i7, 0);
                try {
                    int i11 = R$styleable.AppCompatTextView_emojiCompatEnabled;
                    boolean z10 = true;
                    if (typedArrayObtainStyledAttributes.hasValue(i11)) {
                        z10 = typedArrayObtainStyledAttributes.getBoolean(i11, true);
                        break;
                    }
                    typedArrayObtainStyledAttributes.recycle();
                    d(z10);
                    return;
                } catch (Throwable th) {
                    typedArrayObtainStyledAttributes.recycle();
                    throw th;
                }
        }
    }

    public s0.b c(InputConnection inputConnection, EditorInfo editorInfo) {
        n1.c cVar = (n1.c) this.f779c;
        if (inputConnection == null) {
            cVar.getClass();
            inputConnection = null;
        } else {
            r8.y yVar = (r8.y) cVar.f7222b;
            yVar.getClass();
            if (!(inputConnection instanceof s0.b)) {
                inputConnection = new s0.b((EditText) yVar.f8691b, inputConnection, editorInfo);
            }
        }
        return (s0.b) inputConnection;
    }

    public void d(boolean z10) {
        s0.h hVar = (s0.h) ((r8.y) ((n1.c) this.f779c).f7222b).f8692c;
        if (hVar.f8766c != z10) {
            if (hVar.f8765b != null) {
                androidx.emoji2.text.i iVarA = androidx.emoji2.text.i.a();
                g3 g3Var = hVar.f8765b;
                iVarA.getClass();
                x1.d.f(g3Var, "initCallback cannot be null");
                ReentrantReadWriteLock reentrantReadWriteLock = iVarA.f1384a;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    iVarA.f1385b.remove(g3Var);
                    reentrantReadWriteLock.writeLock().unlock();
                } catch (Throwable th) {
                    reentrantReadWriteLock.writeLock().unlock();
                    throw th;
                }
            }
            hVar.f8766c = z10;
            if (z10) {
                s0.h.a(hVar.f8764a, androidx.emoji2.text.i.a().b());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Drawable e(Drawable drawable, boolean z10) {
        if (drawable instanceof b0.d) {
            ((b0.e) ((b0.d) drawable)).getClass();
        } else {
            if (drawable instanceof LayerDrawable) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                int numberOfLayers = layerDrawable.getNumberOfLayers();
                Drawable[] drawableArr = new Drawable[numberOfLayers];
                for (int i7 = 0; i7 < numberOfLayers; i7++) {
                    int id = layerDrawable.getId(i7);
                    drawableArr[i7] = e(layerDrawable.getDrawable(i7), id == 16908301 || id == 16908303);
                }
                LayerDrawable layerDrawable2 = new LayerDrawable(drawableArr);
                for (int i10 = 0; i10 < numberOfLayers; i10++) {
                    layerDrawable2.setId(i10, layerDrawable.getId(i10));
                    layerDrawable2.setLayerGravity(i10, layerDrawable.getLayerGravity(i10));
                    layerDrawable2.setLayerWidth(i10, layerDrawable.getLayerWidth(i10));
                    layerDrawable2.setLayerHeight(i10, layerDrawable.getLayerHeight(i10));
                    layerDrawable2.setLayerInsetLeft(i10, layerDrawable.getLayerInsetLeft(i10));
                    layerDrawable2.setLayerInsetRight(i10, layerDrawable.getLayerInsetRight(i10));
                    layerDrawable2.setLayerInsetTop(i10, layerDrawable.getLayerInsetTop(i10));
                    layerDrawable2.setLayerInsetBottom(i10, layerDrawable.getLayerInsetBottom(i10));
                    layerDrawable2.setLayerInsetStart(i10, layerDrawable.getLayerInsetStart(i10));
                    layerDrawable2.setLayerInsetEnd(i10, layerDrawable.getLayerInsetEnd(i10));
                }
                return layerDrawable2;
            }
            if (drawable instanceof BitmapDrawable) {
                BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
                Bitmap bitmap = bitmapDrawable.getBitmap();
                if (((Bitmap) this.f779c) == null) {
                    this.f779c = bitmap;
                }
                ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f}, null, null));
                shapeDrawable.getPaint().setShader(new BitmapShader(bitmap, Shader.TileMode.REPEAT, Shader.TileMode.CLAMP));
                shapeDrawable.getPaint().setColorFilter(bitmapDrawable.getPaint().getColorFilter());
                return z10 ? new ClipDrawable(shapeDrawable, 3, 1) : shapeDrawable;
            }
        }
        return drawable;
    }

    public k0(EditText editText) {
        this.f778b = editText;
        this.f779c = new n1.c(editText);
    }
}
