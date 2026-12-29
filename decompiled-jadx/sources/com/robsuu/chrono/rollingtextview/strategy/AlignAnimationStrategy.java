package com.robsuu.chrono.rollingtextview.strategy;

import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.UInt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: AlignAnimationStrategy.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001:\u0001\u0018B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004JJ\u0010\u0007\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0004\u0012\u00020\u000b0\b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00102\u0016\u0010\u0011\u001a\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00120\tj\u0002`\u0013H\u0016J\u0018\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0010H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0019"}, d2 = {"Lcom/robsuu/chrono/rollingtextview/strategy/AlignAnimationStrategy;", "Lcom/robsuu/chrono/rollingtextview/strategy/NormalAnimationStrategy;", "alignment", "Lcom/robsuu/chrono/rollingtextview/strategy/AlignAnimationStrategy$TextAlignment;", "(Lcom/robsuu/chrono/rollingtextview/strategy/AlignAnimationStrategy$TextAlignment;)V", "getAlignment", "()Lcom/robsuu/chrono/rollingtextview/strategy/AlignAnimationStrategy$TextAlignment;", "findCharOrder", "Lkotlin/Pair;", "", "", "Lcom/robsuu/chrono/rollingtextview/strategy/Direction;", "sourceText", "", "targetText", "index", "", "charPool", "", "Lcom/robsuu/chrono/rollingtextview/strategy/CharPool;", "getTextRange", "Lkotlin/ranges/IntRange;", "text", "maxLen", "TextAlignment", "codeassist-kotlin"}, k = 1, mv = {1, 6, UInt.MIN_VALUE}, xi = 48)
public class AlignAnimationStrategy extends NormalAnimationStrategy {
    private final TextAlignment alignment;

    /* JADX INFO: compiled from: AlignAnimationStrategy.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/robsuu/chrono/rollingtextview/strategy/AlignAnimationStrategy$TextAlignment;", "", "(Ljava/lang/String;I)V", "Left", "Right", "Center", "codeassist-kotlin"}, k = 1, mv = {1, 6, UInt.MIN_VALUE}, xi = 48)
    public enum TextAlignment {
        Left,
        Right,
        Center
    }

    /* JADX INFO: compiled from: AlignAnimationStrategy.kt */
    @Metadata(k = 3, mv = {1, 6, UInt.MIN_VALUE}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TextAlignment.values().length];
            iArr[TextAlignment.Left.ordinal()] = 1;
            iArr[TextAlignment.Center.ordinal()] = 2;
            iArr[TextAlignment.Right.ordinal()] = 3;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public AlignAnimationStrategy(TextAlignment alignment) {
        Intrinsics.checkNotNullParameter(alignment, "alignment");
        this.alignment = alignment;
    }

    public final TextAlignment getAlignment() {
        return this.alignment;
    }

    @Override // com.robsuu.chrono.rollingtextview.strategy.SimpleCharOrderStrategy, com.robsuu.chrono.rollingtextview.strategy.CharOrderStrategy
    public Pair<List<Character>, Direction> findCharOrder(CharSequence sourceText, CharSequence targetText, int index, List<? extends Collection<Character>> charPool) {
        Intrinsics.checkNotNullParameter(sourceText, "sourceText");
        Intrinsics.checkNotNullParameter(targetText, "targetText");
        Intrinsics.checkNotNullParameter(charPool, "charPool");
        int iMax = Math.max(sourceText.length(), targetText.length());
        IntRange textRange = getTextRange(sourceText, iMax);
        IntRange textRange2 = getTextRange(targetText, iMax);
        return findCharOrder(index <= textRange.getLast() && textRange.getFirst() <= index ? sourceText.charAt(index - textRange.getFirst()) : (char) 0, index <= textRange2.getLast() && textRange2.getFirst() <= index ? targetText.charAt(index - textRange2.getFirst()) : (char) 0, index, charPool);
    }

    private final IntRange getTextRange(CharSequence text, int maxLen) {
        int iRoundToInt;
        int i = WhenMappings.$EnumSwitchMapping$0[this.alignment.ordinal()];
        if (i == 1) {
            iRoundToInt = 0;
        } else if (i == 2) {
            iRoundToInt = MathKt.roundToInt((maxLen - text.length()) / 2.0f);
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            iRoundToInt = maxLen - text.length();
        }
        return RangesKt.until(iRoundToInt, text.length() + iRoundToInt);
    }
}
