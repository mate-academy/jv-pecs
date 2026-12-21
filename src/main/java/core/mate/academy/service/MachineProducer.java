package core.mate.academy.service;

import core.mate.academy.model.Machine;
import java.util.List;

public interface MachineProducer<T extends Machine> {
    /**
     * Creates 2-3 models, adds them to the list, and returns it.
     *
     * @return the list of models
     */
    List<T> get();
}
