package dev.syntheziser.simpleftc.core;

@FunctionalInterface
public interface Pipeline<D, S> {
    S evaluate(D data, S state);
}
