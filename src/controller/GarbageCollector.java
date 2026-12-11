package controller;

import model.value.RefValue;
import model.value.Value;

import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;

/**
 * Tracing garbage collector for the shared heap.
 *
 * Starts from the addresses held in the symbol tables (the roots) and follows references through
 * the heap. Only cells reached this way survive, so unreachable chains and cycles are freed in a
 * single pass.
 */
public final class GarbageCollector {

    private GarbageCollector() {
    }

    /** Returns the part of the heap that can be reached from the root values. */
    public static Map<Integer, Value> collect(Collection<Value> roots, Map<Integer, Value> heap) {
        Map<Integer, Value> live = new HashMap<>();
        Deque<Value> toVisit = new ArrayDeque<>(roots);

        while (!toVisit.isEmpty()) {
            if (!(toVisit.pop() instanceof RefValue ref)) {
                continue;
            }
            int address = ref.getAddress();
            Value target = heap.get(address);
            // Address 0 is the null reference, so it has no cell in the heap.
            if (target != null && live.putIfAbsent(address, target) == null) {
                toVisit.push(target);
            }
        }
        return live;
    }
}
