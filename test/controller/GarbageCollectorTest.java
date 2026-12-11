package controller;

import model.type.IntType;
import model.type.RefType;
import model.value.IntValue;
import model.value.RefValue;
import model.value.Value;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GarbageCollectorTest {

    private static Value ref(int address) {
        return new RefValue(address, new RefType(new IntType()));
    }

    private static Set<Integer> survivors(List<Value> roots, Map<Integer, Value> heap) {
        return GarbageCollector.collect(roots, heap).keySet();
    }

    @Test
    void keepsCellsReachedThroughAChainOfReferences() {
        Map<Integer, Value> heap = Map.of(1, ref(2), 2, ref(3), 3, new IntValue(7));
        assertEquals(Set.of(1, 2, 3), survivors(List.of(ref(1)), heap));
    }

    @Test
    void freesAWholeUnreachableChainInOnePass() {
        Map<Integer, Value> heap = Map.of(1, new IntValue(5), 2, ref(3), 3, ref(4), 4, new IntValue(7));
        assertEquals(Set.of(1), survivors(List.of(ref(1)), heap));
    }

    @Test
    void freesAnUnreachableCycle() {
        Map<Integer, Value> heap = Map.of(1, ref(2), 2, ref(1), 3, new IntValue(7));
        assertEquals(Set.of(3), survivors(List.of(ref(3)), heap));
    }

    @Test
    void keepsAReachableCycleAndTerminates() {
        Map<Integer, Value> heap = Map.of(1, ref(2), 2, ref(1));
        assertEquals(Set.of(1, 2), survivors(List.of(ref(1)), heap));
    }

    @Test
    void usesTheRootsOfEveryProgram() {
        Map<Integer, Value> heap = Map.of(1, new IntValue(1), 2, new IntValue(2), 3, new IntValue(3));
        assertEquals(Set.of(1, 3), survivors(List.of(ref(1), new IntValue(2), ref(3)), heap));
    }

    @Test
    void ignoresTheNullReference() {
        Map<Integer, Value> heap = Map.of(1, new IntValue(1));
        assertEquals(Set.of(), survivors(List.of(ref(0)), heap));
    }
}
