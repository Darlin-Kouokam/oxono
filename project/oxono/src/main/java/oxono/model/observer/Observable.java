package oxono.model.observer;

import oxono.model.GameData;

/**
 * The Observable interface should be implemented by any class that wants to allow other objects to observe its state changes.
 * It provides methods to register, remove, and notify observers.
 */
public interface Observable {

    /**
     * Registers an observer to receive updates from this observable.
     *
     * @param observer the observer to be registered
     */
    void registerObserver(Observer observer);

    /**
     * Removes a previously registered observer so that it no longer receives updates.
     *
     * @param observer the observer to be removed
     */
    void removeObserver(Observer observer);

    /**
     * Notifies all registered observers of a state change by passing them the provided data.
     *
     * @param data the data to be passed to the observers
     */
    void notifyObservers(GameData data);
}