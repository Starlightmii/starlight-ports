package androidx.recyclerview.widget;

import android.graphics.Color;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.r8.AbstractC0029a4;
import com.oplus.systemui.plugins.r8.C0086c5;
import com.oplus.systemui.plugins.r8.C0253i5;
import com.oplus.systemui.plugins.r8.Na;
import com.oplus.systemui.plugins.r8.Y3;
import com.oplus.systemui.plugins.r8.fr;

/* JADX INFO: loaded from: classes.dex */
class COUIRecyclerDividerManager {
    public static float SPRING_BOUNCE = 0.0f;
    public static float SPRING_RESPONSE = 0.15f;
    private Na mAlphaTransition;
    private boolean mClearPressStateOnAnimEnd;
    private int mDividerAlpha;
    private boolean mEnablePressHideDivider;
    private int mInitialTouchY;
    private boolean mIsPress;
    private int mMaxAlpha;
    private int mPressDividerChildIndex = -1;
    private RecyclerView mRecyclerView;
    private C0086c5 mSpringAnimation;
    private int mTouchSlop;

    public COUIRecyclerDividerManager(RecyclerView recyclerView, int i) {
        this.mRecyclerView = recyclerView;
        this.mTouchSlop = i;
        init();
    }

    private void clearPressDividerState() {
        this.mPressDividerChildIndex = -1;
        for (int i = 0; i < this.mRecyclerView.getItemDecorationCount(); i++) {
            RecyclerView.ItemDecoration itemDecorationAt = this.mRecyclerView.getItemDecorationAt(i);
            if (itemDecorationAt instanceof COUIRecyclerView.COUIDividerItemDecoration) {
                COUIRecyclerView.COUIDividerItemDecoration cOUIDividerItemDecoration = (COUIRecyclerView.COUIDividerItemDecoration) itemDecorationAt;
                cOUIDividerItemDecoration.setPressDividerPos(-1);
                cOUIDividerItemDecoration.setPressDividerAlpha(this.mMaxAlpha);
                this.mRecyclerView.invalidate();
            }
        }
    }

    private void ensureSpringAnimation() {
        if (this.mSpringAnimation != null) {
            return;
        }
        this.mSpringAnimation = new C0086c5(this, this.mAlphaTransition);
        C0253i5 c0253i5 = new C0253i5();
        c0253i5.a(SPRING_BOUNCE);
        c0253i5.b(SPRING_RESPONSE);
        C0086c5 c0086c5 = this.mSpringAnimation;
        c0086c5.z = c0253i5;
        c0086c5.a(new Y3() { // from class: androidx.recyclerview.widget.a
            @Override // com.oplus.systemui.plugins.r8.Y3
            public final void a(AbstractC0029a4 abstractC0029a4, boolean z, float f, float f2) {
                this.a.lambda$ensureSpringAnimation$0(abstractC0029a4, z, f, f2);
            }
        });
    }

    private void executeDividerHideAnim(MotionEvent motionEvent) {
        if (isExecuteAnim(motionEvent.getX(), motionEvent.getY())) {
            ensureSpringAnimation();
            this.mSpringAnimation.j(this.mDividerAlpha);
            this.mSpringAnimation.k(0.0f);
        }
    }

    private void executeDividerShowAnim(MotionEvent motionEvent) {
        this.mIsPress = false;
        if (this.mPressDividerChildIndex == -1) {
            clearPressDividerState();
            return;
        }
        ensureSpringAnimation();
        this.mClearPressStateOnAnimEnd = true;
        this.mSpringAnimation.j(this.mDividerAlpha);
        this.mSpringAnimation.k(this.mMaxAlpha);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getDividerAlpha() {
        return this.mDividerAlpha;
    }

    private void init() {
        setEnablePressHideDivider(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private boolean isExecuteAnim(float f, float f2) {
        View viewFindChildViewUnder = this.mRecyclerView.findChildViewUnder(f, f2);
        if (viewFindChildViewUnder == 0) {
            this.mPressDividerChildIndex = -1;
            return false;
        }
        if (!isPressHideDividerEnabledForView(viewFindChildViewUnder)) {
            this.mPressDividerChildIndex = -1;
            return false;
        }
        this.mRecyclerView.getAdapter();
        if (!(viewFindChildViewUnder instanceof ICOUIBaseListItemView)) {
            this.mPressDividerChildIndex = this.mRecyclerView.indexOfChild(viewFindChildViewUnder);
            return true;
        }
        if (((ICOUIBaseListItemView) viewFindChildViewUnder).getItemEnabled()) {
            this.mPressDividerChildIndex = this.mRecyclerView.indexOfChild(viewFindChildViewUnder);
            return true;
        }
        this.mPressDividerChildIndex = -1;
        return false;
    }

    private boolean isPressHideDividerEnabledForView(View view) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$ensureSpringAnimation$0(AbstractC0029a4 abstractC0029a4, boolean z, float f, float f2) {
        if (this.mClearPressStateOnAnimEnd) {
            this.mClearPressStateOnAnimEnd = false;
            clearPressDividerState();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDividerAlpha(float f) {
        this.mDividerAlpha = (int) f;
        setPressDividerAlpha();
    }

    private void setPressDividerAlpha() {
        if (this.mPressDividerChildIndex != -1) {
            for (int i = 0; i < this.mRecyclerView.getItemDecorationCount(); i++) {
                RecyclerView.ItemDecoration itemDecorationAt = this.mRecyclerView.getItemDecorationAt(i);
                if (itemDecorationAt instanceof COUIRecyclerView.COUIDividerItemDecoration) {
                    COUIRecyclerView.COUIDividerItemDecoration cOUIDividerItemDecoration = (COUIRecyclerView.COUIDividerItemDecoration) itemDecorationAt;
                    cOUIDividerItemDecoration.setPressDividerPos(this.mPressDividerChildIndex);
                    cOUIDividerItemDecoration.setPressDividerAlpha(this.mDividerAlpha);
                    this.mRecyclerView.invalidate();
                }
            }
        }
    }

    public void dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.mEnablePressHideDivider) {
            if (motionEvent.getAction() == 0) {
                this.mIsPress = true;
                this.mInitialTouchY = (int) (motionEvent.getY() + 0.5f);
                executeDividerHideAnim(motionEvent);
            } else {
                if (motionEvent.getAction() == 1) {
                    executeDividerShowAnim(motionEvent);
                    return;
                }
                if (motionEvent.getAction() == 3) {
                    executeDividerShowAnim(motionEvent);
                } else if (motionEvent.getAction() == 2 && Math.abs(((int) (motionEvent.getY() + 0.5f)) - this.mInitialTouchY) > this.mTouchSlop && this.mIsPress) {
                    executeDividerShowAnim(motionEvent);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean isDrawDivider(View view, int i) {
        if (this.mEnablePressHideDivider) {
            KeyEvent.Callback childAt = this.mRecyclerView.getChildAt(i + 1);
            if ((childAt instanceof ICOUIDividerDecoration) && !((ICOUIDividerDecoration) childAt).drawDivider()) {
                return false;
            }
            if ((view instanceof ICOUIDividerDecoration) && !((ICOUIDividerDecoration) view).drawDivider()) {
                return false;
            }
        }
        return true;
    }

    public void onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.mIsPress) {
            executeDividerShowAnim(motionEvent);
        }
    }

    public void setEnablePressHideDivider(boolean z) {
        this.mEnablePressHideDivider = z;
        if (z) {
            int iAlpha = Color.alpha(fr.s(this.mRecyclerView.getContext(), R.attr.couiColorDivider));
            this.mMaxAlpha = iAlpha;
            this.mDividerAlpha = iAlpha;
            if (this.mAlphaTransition == null) {
                this.mAlphaTransition = new Na("dividerAlpha") { // from class: androidx.recyclerview.widget.COUIRecyclerDividerManager.1
                    @Override // com.oplus.systemui.plugins.r8.Na
                    public float getValue(COUIRecyclerDividerManager cOUIRecyclerDividerManager) {
                        return cOUIRecyclerDividerManager.getDividerAlpha();
                    }

                    @Override // com.oplus.systemui.plugins.r8.Na
                    public void setValue(COUIRecyclerDividerManager cOUIRecyclerDividerManager, float f) {
                        cOUIRecyclerDividerManager.setDividerAlpha(f);
                    }
                };
            }
            ensureSpringAnimation();
        }
    }
}
