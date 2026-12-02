package org.adsp.patterns.behavioral.observer;

public interface Observable {
  void notifyObservers();

  void register(Observer obs);

}
