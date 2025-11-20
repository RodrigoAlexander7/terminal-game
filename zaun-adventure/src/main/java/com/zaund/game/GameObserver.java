package com.zaund.game;

/**
 * Observer interface for game events.
 * Observers are notified when game state changes.
 */
public interface GameObserver {
   /**
    * Called when a game event occurs that requires re-rendering
    */
   void onGameStateChanged();
}
