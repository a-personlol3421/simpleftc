package dev.syntheziser.simpleftc.core;

public interface Mechanism<R extends Robot<?>, S> {
    void execute(R robot, S state);
}
