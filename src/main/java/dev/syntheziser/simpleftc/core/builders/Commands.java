package dev.syntheziser.simpleftc.core.builders;

import dev.syntheziser.simpleftc.core.Mechanism;
import dev.syntheziser.simpleftc.core.Pipeline;
import dev.syntheziser.simpleftc.core.Robot;
import dev.syntheziser.simpleftc.core.builtin.BasicCommand;

import java.util.function.Function;
import java.util.function.Predicate;

public final class Commands {
    public static <R extends Robot<D>, S, D> BasicCommand<R, S, D> of(
            Mechanism<R, S> mechanism,
            Pipeline<D, S> pipeline,
            Function<D, S> initialStateProvider,
            Predicate<D> condition
    ) {
        return new BasicCommand<>(
                mechanism,
                pipeline,
                initialStateProvider,
                condition
        );
    }

    public static <R extends Robot<D>, S, D> BasicCommand<R, S, D> instant(
            Mechanism<R, S> mechanism,
            Pipeline<D, S> pipeline
    )
}
