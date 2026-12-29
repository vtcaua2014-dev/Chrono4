package com.robsuu.chrono.rollingtextview.strategy;

import com.robsuu.chrono.rollingtextview.NextProgress;
import com.robsuu.chrono.rollingtextview.PreviousProgress;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.UInt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CharOrderStrategy.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u001e\n\u0002\u0010\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J0\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0016\u0010\b\u001a\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\tj\u0002`\fH\u0016JJ\u0010\r\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\t\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00112\u0016\u0010\b\u001a\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\tj\u0002`\fH&J4\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00112\u0012\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\t0\t2\u0006\u0010\u0018\u001a\u00020\u0011H&¨\u0006\u0019"}, d2 = {"Lcom/robsuu/chrono/rollingtextview/strategy/CharOrderStrategy;", "", "afterCompute", "", "beforeCompute", "sourceText", "", "targetText", "charPool", "", "", "", "Lcom/robsuu/chrono/rollingtextview/strategy/CharPool;", "findCharOrder", "Lkotlin/Pair;", "Lcom/robsuu/chrono/rollingtextview/strategy/Direction;", "index", "", "nextProgress", "Lcom/robsuu/chrono/rollingtextview/NextProgress;", "previousProgress", "Lcom/robsuu/chrono/rollingtextview/PreviousProgress;", "columnIndex", "columns", "charIndex", "codeassist-kotlin"}, k = 1, mv = {1, 6, UInt.MIN_VALUE}, xi = 48)
public interface CharOrderStrategy {

    /* JADX INFO: compiled from: CharOrderStrategy.kt */
    @Metadata(k = 3, mv = {1, 6, UInt.MIN_VALUE}, xi = 48)
    public static final class DefaultImpls {
        public static void afterCompute(CharOrderStrategy charOrderStrategy) {
            Intrinsics.checkNotNullParameter(charOrderStrategy, "this");
        }

        public static void beforeCompute(CharOrderStrategy charOrderStrategy, CharSequence sourceText, CharSequence targetText, List<? extends Collection<Character>> charPool) {
            Intrinsics.checkNotNullParameter(charOrderStrategy, "this");
            Intrinsics.checkNotNullParameter(sourceText, "sourceText");
            Intrinsics.checkNotNullParameter(targetText, "targetText");
            Intrinsics.checkNotNullParameter(charPool, "charPool");
        }
    }

    void afterCompute();

    void beforeCompute(CharSequence sourceText, CharSequence targetText, List<? extends Collection<Character>> charPool);

    Pair<List<Character>, Direction> findCharOrder(CharSequence sourceText, CharSequence targetText, int index, List<? extends Collection<Character>> charPool);

    NextProgress nextProgress(PreviousProgress previousProgress, int columnIndex, List<? extends List<Character>> columns, int charIndex);
}
