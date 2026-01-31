import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;

/**
 * Utility class for loading GameData from the JSON file.
 * Uses the Gson library to deserialize JSON into a GameData object.
 */
public final class GameLoader 
{

    /**
     * Private constructor to prevent instantiation.
     */
    private GameLoader() {}

    /**
     * Loads game configuration data from the specified JSON file path.
     *
     * @param path the file system path to the JSON file containing game data
     * @return a GameData instance deserialized from the file
     * @throws IOException if an I/O error occurs while reading the file
     */
    public static GameData load(String path) throws IOException 
    {
        Gson gson = new GsonBuilder().create();

        try (Reader reader = new FileReader(path)) 
        {
            return gson.fromJson(reader, GameData.class);
        }
    }
}
