package dev.syntheziser.simpleftc.core.builtin;

import dev.syntheziser.simpleftc.core.Command;
import dev.syntheziser.simpleftc.core.Mechanism;
import dev.syntheziser.simpleftc.core.Pipeline;
import dev.syntheziser.simpleftc.core.Robot;

import java.util.Collections;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Predicate;

public class BasicCommand<R extends Robot<D>, S, D> implements Command<R, D> {
    private final Mechanism<R, S> mechanism;
    private final Pipeline<D, S> pipeline;
    private final Function<D, S> initialStateProvider;
    private final Predicate<D> condition;

    private final Set<Mechanism<R, ?>> requirements;

    public BasicCommand(
           Mechanism<R, S> mechanism,
           Pipeline<D, S> pipeline,
           Function<D, S> initialStateProvider,
           Predicate<D> condition
    ) {
        this.mechanism = mechanism;
        this.pipeline = pipeline;
        this.initialStateProvider = initialStateProvider;
        this.condition = condition;

        requirements = Collections.singleton(mechanism);
    }

    @Override
    public void execute(R robot) {
        D data = robot.getData();
        S state = pipeline.evaluate(data, initialStateProvider.apply(data));

        mechanism.execute(robot, state);
    }

    @Override
    public boolean isFinished(D data) {
        return condition.test(data);
    }

    @Override
    public Set<Mechanism<R, ?>> getRequirements() {
        return requirements;
    }
}
