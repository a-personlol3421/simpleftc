package dev.syntheziser.simpleftc.core.builders;

import dev.syntheziser.simpleftc.core.Pipeline;

import java.util.function.Function;
import java.util.function.Predicate;

public class PipelineBuilder<D, S> {
    private Pipeline<D, S> pipeline;
    private Function<D, S> stateSupplier;

    public static <D, S> PipelineBuilder<D, S> create(
            Function<D, S> stateSupplier
    ) {
        return new PipelineBuilder<>(stateSupplier);
    }

    private PipelineBuilder(
            Function<D, S> stateSupplier
    ) {
        this.stateSupplier = stateSupplier;
    }

    public PipelineBuilder<D, S> then(Pipeline<D, S> pipeline) {
        final Pipeline<D, S> currentPipeline = this.pipeline;
        this.pipeline = (d, s) -> pipeline.evaluate(d, currentPipeline.evaluate(d, s));

        return this;
    }

    public PipelineBuilder<D, S> thenIf(Pipeline<D, S> pipeline, Predicate<D> condition) {

    }
}
