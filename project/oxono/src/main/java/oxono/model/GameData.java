package oxono.model;

import java.util.HashMap;

/**
 * The GameData class represents the data associated with a game event.
 * It contains an event and a map of key-value pairs representing additional data.
 */
public class GameData {
    private OxonoEvent event;
    private HashMap<String, Object> datas;

    /**
     * Constructs a GameData instance with the specified event.
     *
     * @param event the event associated with this game data
     */
    public GameData(OxonoEvent event) {
        this.event = event;
        this.datas = new HashMap<>();
    }

    /**
     * Gets the event associated with this game data.
     *
     * @return the event associated with this game data
     */
    public OxonoEvent getEvent() {
        return event;
    }

    /**
     * Adds a key-value pair to the data map.
     *
     * @param key the key for the data
     * @param value the value for the data
     * @return this GameData instance
     */
    public GameData addData(String key, Object value) {
        datas.put(key, value);
        return this;
    }

    /**
     * Gets the data associated with the specified key.
     *
     * @param key the key for the data
     * @param <T> the type of the data
     * @return the data associated with the specified key
     */
    public <T> T getData(String key) {
        return (T) datas.get(key);
    }
}