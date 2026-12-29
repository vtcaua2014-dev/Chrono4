package com.robsuu.chrono.rollingtextview.strategy;

import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.UInt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SameDirectionStrategy.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\f\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006JJ\u0010\u0007\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0004\u0012\u00020\u00030\b2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0016\u0010\u0010\u001a\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00110\tj\u0002`\u0012H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/robsuu/chrono/rollingtextview/strategy/SameDirectionStrategy;", "Lcom/robsuu/chrono/rollingtextview/strategy/SimpleCharOrderStrategy;", "direction", "Lcom/robsuu/chrono/rollingtextview/strategy/Direction;", "otherStrategy", "Lcom/robsuu/chrono/rollingtextview/strategy/CharOrderStrategy;", "(Lcom/robsuu/chrono/rollingtextview/strategy/Direction;Lcom/robsuu/chrono/rollingtextview/strategy/CharOrderStrategy;)V", "findCharOrder", "Lkotlin/Pair;", "", "", "sourceText", "", "targetText", "index", "", "charPool", "", "Lcom/robsuu/chrono/rollingtextview/strategy/CharPool;", "codeassist-kotlin"}, k = 1, mv = {1, 6, UInt.MIN_VALUE}, xi = 48)
public final class SameDirectionStrategy extends SimpleCharOrderStrategy {
    private final Direction direction;
    private final CharOrderStrategy otherStrategy;

    public /* synthetic */ SameDirectionStrategy(Direction direction, CharOrderStrategy charOrderStrategy, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(direction, (i & 2) != 0 ? Strategy.NormalAnimation() : charOrderStrategy);
    }

    public SameDirectionStrategy(Direction direction, CharOrderStrategy otherStrategy) {
        Intrinsics.checkNotNullParameter(direction, "direction");
        Intrinsics.checkNotNullParameter(otherStrategy, "otherStrategy");
        this.direction = direction;
        this.otherStrategy = otherStrategy;
    }

    @Override // com.robsuu.chrono.rollingtextview.strategy.SimpleCharOrderStrategy, com.robsuu.chrono.rollingtextview.strategy.CharOrderStrategy
    public Pair<List<Character>, Direction> findCharOrder(CharSequence sourceText, CharSequence targetText, int index, List<? extends Collection<Character>> charPool) {
        Intrinsics.checkNotNullParameter(sourceText, "sourceText");
        Intrinsics.checkNotNullParameter(targetText, "targetText");
        Intrinsics.checkNotNullParameter(charPool, "charPool");
        return TuplesKt.to(this.otherStrategy.findCharOrder(sourceText, targetText, index, charPool).getFirst(), this.direction);
    }
}
