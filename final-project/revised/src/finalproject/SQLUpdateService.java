package finalproject;
import java.io.ObjectOutputStream;

/**
 * Handles update requests.
 * @author Alamgir
 */
public class SQLUpdateService extends Service {

    public SQLUpdateService(String command, ObjectOutputStream output)
    {
        super(command, output);
    }

    /**
     * Errors are thrown to ProcessSQL, which sends them to the client
     */
    @Override
    public void doWork() throws Exception
    {
        //split command into 7 parts, one more than insert because of the id
        String[] commandArray = command.split("\\|", 7);
        Song s = new Song(Integer.parseInt(commandArray[1]), Protocol.decode(commandArray[2]),
                Protocol.decode(commandArray[3]), Protocol.decode(commandArray[4]),
                Integer.parseInt(commandArray[5]), Integer.parseInt(commandArray[6]));

        if (new SongDAO().updateSongById(s) > 0)
        {
            reply("Song updated successfully");
        }
        else
        {
            reply(Protocol.ERROR + "Song not found");
        }
    }
}
