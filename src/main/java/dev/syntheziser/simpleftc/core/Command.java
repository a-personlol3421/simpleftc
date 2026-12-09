package dev.syntheziser.simpleftc.core;

import java.util.Collections;
import java.util.Set;

public interface Command<R extends Robot<D>, D> {
    void execute(R robot);

    boolean isFinished(D data);

    default Set<Mechanism<R, ?>> getRequirements() {
        return Collections.emptySet();
    }
}
