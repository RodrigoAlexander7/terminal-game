package com.zaund.game;

import java.util.ArrayList;
import java.util.List;

/**
 * Event manager that notifies observers of game state changes.
 * Uses singleton pattern to ensure single event manager per game.
 */
public class GameEventManager {
   private static GameEventManager instance;
   private List<GameObserver> observers;
   
   private GameEventManager() {
      this.observers = new ArrayList<>();
   }
   
   public static GameEventManager getInstance() {
      if (instance == null) {
         instance = new GameEventManager();
      }
      return instance;
   }
   
   public void addObserver(GameObserver observer) {
      if (!observers.contains(observer)) {
         observers.add(observer);
      }
   }
   
   public void removeObserver(GameObserver observer) {
      observers.remove(observer);
   }
   
   public void notifyObservers() {
      for (GameObserver observer : observers) {
         observer.onGameStateChanged();
      }
   }
   
   /**
    * Reset the singleton instance (useful for testing)
    */
   public static void reset() {
      instance = null;
   }
}
