package com.robsuu.chrono.rollingtextview.strategy;

import com.robsuu.chrono.rollingtextview.NextProgress;
import com.robsuu.chrono.rollingtextview.PreviousProgress;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.UInt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CharOrderStrategy.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u001e\n\u0002\u0010\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u001c\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J0\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0016\u0010\t\u001a\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\nj\u0002`\rH\u0016JJ\u0010\u000e\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\n\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00142\u0016\u0010\t\u001a\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\nj\u0002`\rH\u0016JB\u0010\u000e\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\n\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00142\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0016H\u0016JJ\u0010\u000e\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\n\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00142\u0016\u0010\t\u001a\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\nj\u0002`\rH\u0016J.\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u00142\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\f0\nH\u0016J4\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u00142\u0012\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\n0\n2\u0006\u0010!\u001a\u00020\u0014H\u0016¨\u0006\""}, d2 = {"Lcom/robsuu/chrono/rollingtextview/strategy/SimpleCharOrderStrategy;", "Lcom/robsuu/chrono/rollingtextview/strategy/CharOrderStrategy;", "()V", "afterCompute", "", "beforeCompute", "sourceText", "", "targetText", "charPool", "", "", "", "Lcom/robsuu/chrono/rollingtextview/strategy/CharPool;", "findCharOrder", "Lkotlin/Pair;", "Lcom/robsuu/chrono/rollingtextview/strategy/Direction;", "sourceChar", "targetChar", "index", "", "order", "", "getFactor", "", "previousProgress", "Lcom/robsuu/chrono/rollingtextview/PreviousProgress;", "size", "charList", "nextProgress", "Lcom/robsuu/chrono/rollingtextview/NextProgress;", "columnIndex", "columns", "charIndex", "codeassist-kotlin"}, k = 1, mv = {1, 6, UInt.MIN_VALUE}, xi = 48)
public abstract class SimpleCharOrderStrategy implements CharOrderStrategy {
    @Override // com.robsuu.chrono.rollingtextview.strategy.CharOrderStrategy
    public void afterCompute() {
    }

    @Override // com.robsuu.chrono.rollingtextview.strategy.CharOrderStrategy
    public void beforeCompute(CharSequence sourceText, CharSequence targetText, List<? extends Collection<Character>> charPool) {
        Intrinsics.checkNotNullParameter(sourceText, "sourceText");
        Intrinsics.checkNotNullParameter(targetText, "targetText");
        Intrinsics.checkNotNullParameter(charPool, "charPool");
    }

    public double getFactor(PreviousProgress previousProgress, int index, int size, List<Character> charList) {
        Intrinsics.checkNotNullParameter(previousProgress, "previousProgress");
        Intrinsics.checkNotNullParameter(charList, "charList");
        return 1.0d;
    }

    @Override // com.robsuu.chrono.rollingtextview.strategy.CharOrderStrategy
    public NextProgress nextProgress(PreviousProgress previousProgress, int columnIndex, List<? extends List<Character>> columns, int charIndex) {
        Intrinsics.checkNotNullParameter(previousProgress, "previousProgress");
        Intrinsics.checkNotNullParameter(columns, "columns");
        int size = columns.size();
        List<Character> list = columns.get(columnIndex);
        double factor = getFactor(previousProgress, columnIndex, size, list);
        double size2 = ((double) (list.size() - 1)) * previousProgress.getProgress();
        int i = (int) size2;
        double d = 1.0d / factor;
        double d2 = 1.0d - factor;
        double d3 = size2 - ((double) i);
        return new NextProgress(i, d3 >= d2 ? (d3 * d) - (d2 * d) : 0.0d, previousProgress.getProgress());
    }

    @Override // com.robsuu.chrono.rollingtextview.strategy.CharOrderStrategy
    public Pair<List<Character>, Direction> findCharOrder(CharSequence sourceText, CharSequence targetText, int index, List<? extends Collection<Character>> charPool) {
        Intrinsics.checkNotNullParameter(sourceText, "sourceText");
        Intrinsics.checkNotNullParameter(targetText, "targetText");
        Intrinsics.checkNotNullParameter(charPool, "charPool");
        int iMax = Math.max(sourceText.length(), targetText.length());
        int length = iMax - sourceText.length();
        int length2 = iMax - targetText.length();
        return findCharOrder(index >= length ? sourceText.charAt(index - length) : (char) 0, index >= length2 ? targetText.charAt(index - length2) : (char) 0, index, charPool);
    }

    public Pair<List<Character>, Direction> findCharOrder(char sourceChar, char targetChar, int index, List<? extends Collection<Character>> charPool) {
        Object next;
        Intrinsics.checkNotNullParameter(charPool, "charPool");
        Iterator<T> it = charPool.iterator();
        while (it.hasNext()) {
            next = it.next();
            Collection collection = (Collection) next;
            if (collection.contains(Character.valueOf(sourceChar)) && collection.contains(Character.valueOf(targetChar))) {
                return findCharOrder(sourceChar, targetChar, index, (Collection) next);
            }
        }
        next = null;
        return findCharOrder(sourceChar, targetChar, index, (Collection) next);
    }

    public Pair<List<Character>, Direction> findCharOrder(char sourceChar, char targetChar, int index, Iterable<Character> order) {
        return TuplesKt.to(CollectionsKt.listOf((Object[]) new Character[]{Character.valueOf(sourceChar), Character.valueOf(targetChar)}), Direction.SCROLL_DOWN);
    }
}
