package com.robsuu.chrono.rollingtextview;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import com.robsuu.chrono.rollingtextview.strategy.CharOrderStrategy;
import com.robsuu.chrono.rollingtextview.strategy.Strategy;
import kotlin.Metadata;
import kotlin.UInt;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: RollingTextView.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0019\n\u0002\b\r\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u001c\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0016\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u000e\u0010E\u001a\u00020F2\u0006\u0010G\u001a\u00020HJ\u0019\u0010I\u001a\u00020F2\f\u0010J\u001a\b\u0012\u0004\u0012\u00020L0K¢\u0006\u0002\u0010MJ\u000e\u0010I\u001a\u00020F2\u0006\u0010J\u001a\u000200J\u0014\u0010I\u001a\u00020F2\f\u0010J\u001a\b\u0012\u0004\u0012\u00020L0NJ\b\u0010O\u001a\u00020CH\u0002J\b\u0010P\u001a\u00020\u0007H\u0002J\b\u0010Q\u001a\u00020\u0007H\u0002J\b\u0010R\u001a\u00020\u0007H\u0016J\u0006\u0010S\u001a\u000200J\u0006\u0010T\u001a\u00020UJ\u0010\u0010V\u001a\u00020F2\u0006\u0010W\u001a\u00020XH\u0014J\u0018\u0010Y\u001a\u00020F2\u0006\u0010Z\u001a\u00020\u00072\u0006\u0010[\u001a\u00020\u0007H\u0014J(\u0010\\\u001a\u00020F2\u0006\u0010]\u001a\u00020\u00072\u0006\u0010^\u001a\u00020\u00072\u0006\u0010_\u001a\u00020\u00072\u0006\u0010`\u001a\u00020\u0007H\u0014J\b\u0010a\u001a\u00020FH\u0002J\u0010\u0010b\u001a\u00020F2\u0006\u0010W\u001a\u00020XH\u0002J\u000e\u0010c\u001a\u00020F2\u0006\u0010G\u001a\u00020HJ\u000e\u0010d\u001a\u00020F2\u0006\u0010e\u001a\u000200J\u0016\u0010d\u001a\u00020F2\u0006\u0010e\u001a\u0002002\u0006\u0010f\u001a\u00020CJ\u000e\u0010g\u001a\u00020F2\u0006\u0010h\u001a\u00020UJ\u0016\u0010g\u001a\u00020F2\u0006\u0010i\u001a\u00020\u00072\u0006\u0010j\u001a\u00020UR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0015\u001a\n \u0017*\u0004\u0018\u00010\u00160\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u001b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u0011\u0010!\u001a\u00020\"8F¢\u0006\u0006\u001a\u0004\b#\u0010$R\u001a\u0010%\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u000e\u0010*\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010,\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00078F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b-\u0010'\"\u0004\b.\u0010)R\u000e\u0010/\u001a\u000200X\u0082\u000e¢\u0006\u0002\n\u0000R$\u00102\u001a\u00020\u00072\u0006\u00101\u001a\u00020\u0007@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010'\"\u0004\b4\u0010)R\u000e\u00105\u001a\u000206X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u000208X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010;\u001a\u0004\u0018\u00010:2\b\u0010\u001a\u001a\u0004\u0018\u00010:8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u000e\u0010@\u001a\u00020AX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020CX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020CX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006k"}, d2 = {"Lcom/robsuu/chrono/rollingtextview/RollingTextView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "animationDuration", "", "getAnimationDuration", "()J", "setAnimationDuration", "(J)V", "animationInterpolator", "Landroid/view/animation/Interpolator;", "getAnimationInterpolator", "()Landroid/view/animation/Interpolator;", "setAnimationInterpolator", "(Landroid/view/animation/Interpolator;)V", "animator", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "charOrderManager", "Lcom/robsuu/chrono/rollingtextview/CharOrderManager;", "value", "Lcom/robsuu/chrono/rollingtextview/strategy/CharOrderStrategy;", "charStrategy", "getCharStrategy", "()Lcom/robsuu/chrono/rollingtextview/strategy/CharOrderStrategy;", "setCharStrategy", "(Lcom/robsuu/chrono/rollingtextview/strategy/CharOrderStrategy;)V", "currentText", "", "getCurrentText", "()[C", "gravity", "getGravity", "()I", "setGravity", "(I)V", "lastMeasuredDesiredHeight", "lastMeasuredDesiredWidth", "letterSpacingExtra", "getLetterSpacingExtra", "setLetterSpacingExtra", "targetText", "", "color", "textColor", "getTextColor", "setTextColor", "textManager", "Lcom/robsuu/chrono/rollingtextview/TextManager;", "textPaint", "Landroid/graphics/Paint;", "textStyle", "Landroid/graphics/Typeface;", "typeface", "getTypeface", "()Landroid/graphics/Typeface;", "setTypeface", "(Landroid/graphics/Typeface;)V", "viewBounds", "Landroid/graphics/Rect;", "viewHeightLargerThanTextHeight", "", "viewWidthLargerThanTextWidth", "addAnimatorListener", "", "listener", "Landroid/animation/Animator$AnimatorListener;", "addCharOrder", "orderList", "", "", "([Ljava/lang/Character;)V", "", "checkForReLayout", "computeDesiredHeight", "computeDesiredWidth", "getBaseline", "getText", "getTextSize", "", "onDraw", "canvas", "Landroid/graphics/Canvas;", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "onSizeChanged", "width", "height", "oldw", "oldh", "onTextPaintMeasurementChanged", "realignAndClipCanvasForGravity", "removeAnimatorListener", "setText", "text", "animate", "setTextSize", "textSize", "unit", "size", "codeassist-kotlin"}, k = 1, mv = {1, 6, UInt.MIN_VALUE}, xi = 48)
public class RollingTextView extends View {
    private long animationDuration;
    private Interpolator animationInterpolator;
    private ValueAnimator animator;
    private final CharOrderManager charOrderManager;
    private int gravity;
    private int lastMeasuredDesiredHeight;
    private int lastMeasuredDesiredWidth;
    private CharSequence targetText;
    private int textColor;
    private final TextManager textManager;
    private final Paint textPaint;
    private int textStyle;
    private final Rect viewBounds;
    private boolean viewHeightLargerThanTextHeight;
    private boolean viewWidthLargerThanTextWidth;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RollingTextView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RollingTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ RollingTextView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RollingTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        this.textPaint = paint;
        CharOrderManager charOrderManager = new CharOrderManager();
        this.charOrderManager = charOrderManager;
        this.textManager = new TextManager(paint, charOrderManager);
        this.animator = ValueAnimator.ofFloat(1.0f);
        this.viewBounds = new Rect();
        this.targetText = "";
        this.animationDuration = 750L;
        this.gravity = 8388613;
        paint.setAntiAlias(true);
        setTextSize(0, TypedValue.applyDimension(2, 12.0f, context.getResources().getDisplayMetrics()));
        setText("", false);
        this.animator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.robsuu.chrono.rollingtextview.RollingTextView$$ExternalSyntheticLambda0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                RollingTextView.m7_init_$lambda0(this.f$0, valueAnimator);
            }
        });
        this.animator.addListener(new AnimatorListenerAdapter() { // from class: com.robsuu.chrono.rollingtextview.RollingTextView.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                RollingTextView.this.textManager.onAnimationEnd();
            }
        });
        this.animationInterpolator = new LinearInterpolator();
        this.textColor = -16777216;
    }

    public final long getAnimationDuration() {
        return this.animationDuration;
    }

    public final void setAnimationDuration(long j) {
        this.animationDuration = j;
    }

    public final int getGravity() {
        return this.gravity;
    }

    public final void setGravity(int i) {
        this.gravity = i;
    }

    public final void setTypeface(Typeface typeface) {
        Paint paint = this.textPaint;
        int i = this.textStyle;
        if (i == 1) {
            typeface = Typeface.create(typeface, 1);
        } else if (i == 2) {
            typeface = Typeface.create(typeface, 2);
        } else if (i == 3) {
            typeface = Typeface.create(typeface, 3);
        }
        paint.setTypeface(typeface);
        onTextPaintMeasurementChanged();
    }

    public final Typeface getTypeface() {
        return this.textPaint.getTypeface();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: _init_$lambda-0, reason: not valid java name */
    public static final void m7_init_$lambda0(RollingTextView this$0, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.textManager.updateAnimation(valueAnimator.getAnimatedFraction());
        this$0.checkForReLayout();
        this$0.invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        canvas.save();
        realignAndClipCanvasForGravity(canvas);
        canvas.translate(0.0f, this.textManager.getTextBaseline());
        this.textManager.draw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        this.lastMeasuredDesiredWidth = computeDesiredWidth();
        this.lastMeasuredDesiredHeight = computeDesiredHeight();
        setMeasuredDimension(View.resolveSize(this.lastMeasuredDesiredWidth, widthMeasureSpec), View.resolveSize(this.lastMeasuredDesiredHeight, heightMeasureSpec));
    }

    @Override // android.view.View
    protected void onSizeChanged(int width, int height, int oldw, int oldh) {
        super.onSizeChanged(width, height, oldw, oldh);
        this.viewBounds.set(getPaddingLeft(), getPaddingTop(), width - getPaddingRight(), height - getPaddingBottom());
        this.viewWidthLargerThanTextWidth = this.viewBounds.width() > computeDesiredWidth();
        this.viewHeightLargerThanTextHeight = this.viewBounds.height() > computeDesiredHeight();
    }

    private final boolean checkForReLayout() {
        boolean z = this.lastMeasuredDesiredWidth != computeDesiredWidth();
        boolean z2 = this.lastMeasuredDesiredHeight != computeDesiredHeight();
        if (!z && !z2) {
            return false;
        }
        requestLayout();
        return true;
    }

    private final int computeDesiredWidth() {
        return ((int) this.textManager.getCurrentTextWidth()) + getPaddingLeft() + getPaddingRight();
    }

    private final int computeDesiredHeight() {
        return ((int) this.textManager.getTextHeight()) + getPaddingTop() + getPaddingBottom();
    }

    private final void realignAndClipCanvasForGravity(Canvas canvas) {
        float currentTextWidth = this.textManager.getCurrentTextWidth();
        float textHeight = this.textManager.getTextHeight();
        int iWidth = this.viewBounds.width();
        int iHeight = this.viewBounds.height();
        float f = this.viewBounds.left;
        float f2 = this.viewBounds.top;
        if (this.viewWidthLargerThanTextWidth) {
            if ((this.gravity & 1) == 1) {
                f = this.viewBounds.left + ((iWidth - currentTextWidth) / 2.0f);
            }
            if ((this.gravity & 8388613) == 8388613) {
                f = this.viewBounds.left + (iWidth - currentTextWidth);
            }
        }
        if (this.viewHeightLargerThanTextHeight) {
            if ((this.gravity & 16) == 16) {
                f2 = ((iHeight - textHeight) / 2.0f) + this.viewBounds.top;
            }
            if ((this.gravity & 80) == 80) {
                f2 = this.viewBounds.top + (iHeight - textHeight);
            }
        }
        canvas.translate(f, f2);
        canvas.clipRect(0.0f, 0.0f, currentTextWidth, textHeight);
    }

    private final void onTextPaintMeasurementChanged() {
        this.textManager.updateFontMetrics();
        checkForReLayout();
        invalidate();
    }

    public final Interpolator getAnimationInterpolator() {
        return this.animationInterpolator;
    }

    public final void setAnimationInterpolator(Interpolator interpolator) {
        Intrinsics.checkNotNullParameter(interpolator, "<set-?>");
        this.animationInterpolator = interpolator;
    }

    public final void setText(CharSequence text) {
        Intrinsics.checkNotNullParameter(text, "text");
        setText(text, !(this.targetText.length() == 0));
    }

    /* JADX INFO: renamed from: getText, reason: from getter */
    public final CharSequence getTargetText() {
        return this.targetText;
    }

    public final void setText(CharSequence text, boolean animate) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.targetText = text;
        if (animate) {
            this.textManager.setText(text);
            final ValueAnimator valueAnimator = this.animator;
            if (valueAnimator.isRunning()) {
                valueAnimator.cancel();
            }
            valueAnimator.setDuration(getAnimationDuration());
            valueAnimator.setInterpolator(getAnimationInterpolator());
            post(new Runnable() { // from class: com.robsuu.chrono.rollingtextview.RollingTextView$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    valueAnimator.start();
                }
            });
            return;
        }
        CharOrderStrategy charStrategy = getCharStrategy();
        setCharStrategy(Strategy.NoAnimation());
        this.textManager.setText(text);
        setCharStrategy(charStrategy);
        this.textManager.onAnimationEnd();
        checkForReLayout();
        invalidate();
    }

    public final char[] getCurrentText() {
        return this.textManager.getCurrentText();
    }

    public final void setTextSize(float textSize) {
        setTextSize(2, textSize);
    }

    public final float getTextSize() {
        return this.textPaint.getTextSize();
    }

    public final void setTextSize(int unit, float size) {
        this.textPaint.setTextSize(TypedValue.applyDimension(unit, size, getContext().getResources().getDisplayMetrics()));
        onTextPaintMeasurementChanged();
    }

    public final int getTextColor() {
        return this.textColor;
    }

    public final void setTextColor(int i) {
        if (this.textColor != i) {
            this.textColor = i;
            this.textPaint.setColor(i);
            invalidate();
        }
    }

    public final void setLetterSpacingExtra(int i) {
        this.textManager.setLetterSpacingExtra(i);
    }

    public final int getLetterSpacingExtra() {
        return this.textManager.getLetterSpacingExtra();
    }

    @Override // android.view.View
    public int getBaseline() {
        Paint.FontMetrics fontMetrics = this.textPaint.getFontMetrics();
        float f = 2;
        return (int) ((this.textManager.getTextHeight() / f) + (((fontMetrics.descent - fontMetrics.ascent) / f) - fontMetrics.descent));
    }

    public final void setCharStrategy(CharOrderStrategy value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.charOrderManager.setCharStrategy(value);
    }

    public final CharOrderStrategy getCharStrategy() {
        return this.charOrderManager.getCharStrategy();
    }

    public final void addAnimatorListener(Animator.AnimatorListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.animator.addListener(listener);
    }

    public final void removeAnimatorListener(Animator.AnimatorListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.animator.removeListener(listener);
    }

    public final void addCharOrder(CharSequence orderList) {
        Intrinsics.checkNotNullParameter(orderList, "orderList");
        this.charOrderManager.addCharOrder(StringsKt.asIterable(orderList));
    }

    public final void addCharOrder(Iterable<Character> orderList) {
        Intrinsics.checkNotNullParameter(orderList, "orderList");
        this.charOrderManager.addCharOrder(orderList);
    }

    public final void addCharOrder(Character[] orderList) {
        Intrinsics.checkNotNullParameter(orderList, "orderList");
        this.charOrderManager.addCharOrder(ArraysKt.asIterable(orderList));
    }
}
